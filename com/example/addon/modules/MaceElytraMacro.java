package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class MaceElytraMacro extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Double> range = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("range")).description("Range to detect entities.")).defaultValue(4.0).min(1.0).sliderMax(10.0).build());
   private final Setting<Integer> reEquipDelay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("re-equip-delay"))
                  .description("Ticks to wait before re-equipping elytra after attack."))
               .defaultValue(5))
            .min(0)
            .sliderMax(40)
            .build()
      );
   private final Setting<List<Item>> attackItems = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                  .name("attack-items"))
               .description("Items to use for attacking (uses first match found in hotbar)."))
            .defaultValue(new Item[]{Items.MACE})
            .build()
      );
   private final Setting<Set<EntityType<?>>> entities = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)new meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder()
                  .name("entities"))
               .description("Entities to target."))
            .defaultValue(new EntityType[]{EntityType.PLAYER})
            .build()
      );
   private int state = 0;
   private int timer = 0;
   private Entity attackTarget = null;

   public MaceElytraMacro() {
      super(AddonTemplate.Student_pvp, "Mace-Elytra-Macro", "Support pvp mace with elytra");
   }

   public void onActivate() {
      this.state = 0;
      this.timer = 0;
      this.attackTarget = null;
   }

   public void onDeactivate() {
      this.state = 0;
      this.timer = 0;
      this.attackTarget = null;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null) {
         if (this.timer > 0) {
            this.timer--;
         } else {
            switch (this.state) {
               case 0:
                  if (!this.mc.player.method_6128()) {
                     return;
                  }

                  Entity target = this.findTarget();
                  if (target == null) {
                     return;
                  }

                  this.attackTarget = target;
                  int chestplateSlot = this.findChestplateInInventory();
                  if (chestplateSlot == -1) {
                     return;
                  }

                  PlayerScreenHandler handler = this.mc.player.field_7498;
                  this.mc.interactionManager.clickSlot(handler.field_7763, chestplateSlot, 0, SlotActionType.PICKUP, this.mc.player);
                  this.mc.interactionManager.clickSlot(handler.field_7763, 6, 0, SlotActionType.PICKUP, this.mc.player);
                  this.mc.interactionManager.clickSlot(handler.field_7763, chestplateSlot, 0, SlotActionType.PICKUP, this.mc.player);
                  this.state = 1;
                  this.timer = 2;
                  break;
               case 1:
                  int attackSlot = this.findAttackItemInHotbar();
                  if (attackSlot != -1) {
                     this.mc.player.method_31548().setSelectedSlot(attackSlot);
                  }

                  if (this.attackTarget != null && !this.attackTarget.method_31481()) {
                     this.mc.interactionManager.attackEntity(this.mc.player, this.attackTarget);
                     this.mc.player.method_6104(Hand.MAIN_HAND);
                  }

                  this.state = 2;
                  this.timer = (Integer)this.reEquipDelay.get();
                  break;
               case 2:
                  int elytraSlot = this.findElytraInInventory();
                  if (elytraSlot != -1) {
                     PlayerScreenHandler handler = this.mc.player.field_7498;
                     this.mc.interactionManager.clickSlot(handler.field_7763, elytraSlot, 0, SlotActionType.PICKUP, this.mc.player);
                     this.mc.interactionManager.clickSlot(handler.field_7763, 6, 0, SlotActionType.PICKUP, this.mc.player);
                     this.mc.interactionManager.clickSlot(handler.field_7763, elytraSlot, 0, SlotActionType.PICKUP, this.mc.player);
                  }

                  this.attackTarget = null;
                  this.state = 0;
            }
         }
      }
   }

   private Entity findTarget() {
      double r = (Double)this.range.get();
      Entity closest = null;
      double closestDist = Double.MAX_VALUE;

      for (Entity e : this.mc.world.getEntities()) {
         if (e != this.mc.player && e instanceof LivingEntity living && !living.isDead() && ((Set)this.entities.get()).contains(e.getType())) {
            double dist = this.mc.player.method_5739(e);
            if (dist <= r && dist < closestDist) {
               closestDist = dist;
               closest = e;
            }
         }
      }

      return closest;
   }

   private int findAttackItemInHotbar() {
      for (Item item : (List)this.attackItems.get()) {
         for (int i = 0; i < 9; i++) {
            if (this.mc.player.method_31548().method_5438(i).getItem() == item) {
               return i;
            }
         }
      }

      return -1;
   }

   private int findChestplateInInventory() {
      for (int i = 0; i < 9; i++) {
         ItemStack stack = this.mc.player.method_31548().method_5438(i);
         if (this.isChestplate(stack.getItem())) {
            return i + 36;
         }
      }

      for (int i = 9; i < 36; i++) {
         ItemStack stack = this.mc.player.method_31548().method_5438(i);
         if (this.isChestplate(stack.getItem())) {
            return i;
         }
      }

      return -1;
   }

   private int findElytraInInventory() {
      for (int i = 0; i < 9; i++) {
         ItemStack stack = this.mc.player.method_31548().method_5438(i);
         if (stack.getItem() == Items.ELYTRA) {
            return i + 36;
         }
      }

      for (int i = 9; i < 36; i++) {
         ItemStack stack = this.mc.player.method_31548().method_5438(i);
         if (stack.getItem() == Items.ELYTRA) {
            return i;
         }
      }

      return -1;
   }

   private boolean isChestplate(Item item) {
      return item == Items.NETHERITE_CHESTPLATE
         || item == Items.DIAMOND_CHESTPLATE
         || item == Items.IRON_CHESTPLATE
         || item == Items.GOLDEN_CHESTPLATE
         || item == Items.CHAINMAIL_CHESTPLATE
         || item == Items.LEATHER_CHESTPLATE;
   }
}
