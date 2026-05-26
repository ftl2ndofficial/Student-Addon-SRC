package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class AutoSell extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<List<Item>> items = this.sgGeneral.add(((Builder)((Builder)new Builder().name("items")).description("Item list")).build());
   private final Setting<Integer> delay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("delay"))
                  .description(""))
               .defaultValue(5))
            .min(1)
            .sliderMax(40)
            .build()
      );
   private int stage = 0;
   private int timer = 0;

   public AutoSell() {
      super(AddonTemplate.Student, "Auto Sell", "");
   }

   public void onActivate() {
      this.stage = 0;
      this.timer = 0;
      if (this.mc.player != null) {
         this.mc.player.networkHandler.sendChatCommand("sell");
      }
   }

   public void onDeactivate() {
      this.stage = 0;
      this.timer = 0;
   }

   private boolean hasItemsInInventory() {
      if (this.mc.player == null) {
         return false;
      }

      for (int i = 0; i < this.mc.player.method_31548().method_5439(); i++) {
         ItemStack stack = this.mc.player.method_31548().method_5438(i);
         if (((List)this.items.get()).contains(stack.getItem())) {
            return true;
         }
      }

      return false;
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.timer > 0) {
            this.timer--;
         } else if (this.mc.currentScreen instanceof GenericContainerScreen screen) {
            GenericContainerScreenHandler var9 = (GenericContainerScreenHandler)screen.method_17577();
            if (this.stage == 0) {
               if (!this.hasItemsInInventory()) {
                  this.mc.player.method_7346();
                  this.toggle();
                  return;
               }

               int guiSize = var9.field_7761.size() - this.mc.player.method_31548().method_5439();
               int emptySlots = 0;

               for (int i = 0; i < guiSize; i++) {
                  if (((Slot)var9.field_7761.get(i)).getStack().isEmpty()) {
                     emptySlots++;
                  }
               }

               if (emptySlots == 0) {
                  this.mc.player.method_7346();
                  this.toggle();
                  return;
               }

               boolean moved = false;

               for (int i = guiSize; i < var9.field_7761.size(); i++) {
                  Slot slot = (Slot)var9.field_7761.get(i);
                  if (((List)this.items.get()).contains(slot.getStack().getItem())) {
                     this.mc.interactionManager.clickSlot(var9.field_7763, i, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                     moved = true;
                     this.timer = (Integer)this.delay.get();
                  }
               }

               if (!moved) {
                  this.mc.player.method_7346();
                  this.toggle();
               }
            }
         }
      }
   }
}
