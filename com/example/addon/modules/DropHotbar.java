package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class DropHotbar extends Module {
   private final SettingGroup sg = this.settings.getDefaultGroup();
   private final Setting<Item> item = this.sg
      .add(((Builder)((Builder)((Builder)new Builder().name("item")).description("Item to drop.")).defaultValue(Items.DIRT)).build());
   private final Setting<Boolean> autoRefill = this.sg
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-refill"))
                  .description("Automatically refill from inventory."))
               .defaultValue(true))
            .build()
      );

   public DropHotbar() {
      super(AddonTemplate.Student, "Drop Hotbar", "Auto switch & drop selected item.");
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null) {
         Item target = (Item)this.item.get();
         if (target != null && target != Items.AIR) {
            int hotbarSlot = this.findItemInHotbar(target);
            if (hotbarSlot == -1 && (Boolean)this.autoRefill.get()) {
               int invSlot = this.findItemInInventory(target);
               if (invSlot != -1) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, invSlot, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                  return;
               }
            }

            if (hotbarSlot != -1) {
               this.mc.player.method_31548().setSelectedSlot(hotbarSlot);
               if (!this.mc.player.method_6047().isEmpty()) {
                  this.mc.player.dropSelectedItem(true);
               }
            }
         }
      }
   }

   private int findItemInHotbar(Item item) {
      for (int i = 0; i < 9; i++) {
         if (this.mc.player.method_31548().method_5438(i).isOf(item)) {
            return i;
         }
      }

      return -1;
   }

   private int findItemInInventory(Item item) {
      for (int i = 9; i < this.mc.player.method_31548().method_5439(); i++) {
         if (this.mc.player.method_31548().method_5438(i).isOf(item)) {
            return i;
         }
      }

      return -1;
   }
}
