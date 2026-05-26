package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class AutoJoin extends Module {
   private final SettingGroup sg = this.settings.getDefaultGroup();
   private final Setting<Integer> targetSlot = this.sg
      .add(((Builder)((Builder)((Builder)new Builder().name("target-slot")).description("Slot")).defaultValue(22)).min(0).sliderMax(53).build());
   private int timer = 0;
   private int stage = 0;
   private int limeClickCount = 0;

   public AutoJoin() {
      super(AddonTemplate.Student, "Auto-Join", "Only for Student");
   }

   public void onActivate() {
      this.timer = 20;
      this.stage = 0;
      this.limeClickCount = 0;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.timer > 0) {
            this.timer--;
         } else if (this.stage == 0) {
            int clockSlot = -1;

            for (int i = 0; i < 9; i++) {
               if (this.mc.player.method_31548().method_5438(i).isOf(Items.CLOCK)) {
                  clockSlot = i;
                  break;
               }
            }

            if (clockSlot == -1) {
               FindItemResult result = InvUtils.find(new Item[]{Items.CLOCK});
               if (result.found()) {
                  InvUtils.move().from(result.slot()).toHotbar(0);
                  int var8 = false;
                  this.timer = 2;
               }
            } else {
               int prev = this.mc.player.method_31548().getSelectedSlot();
               this.mc.player.method_31548().setSelectedSlot(clockSlot);
               this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(clockSlot));
               this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
               this.mc.player.method_6104(Hand.MAIN_HAND);
               this.mc.player.method_31548().setSelectedSlot(prev);
               this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(prev));
               this.stage = 1;
               this.timer = 20;
            }
         } else if (this.stage == 1) {
            if (this.mc.currentScreen instanceof GenericContainerScreen screen) {
               GenericContainerScreenHandler var11 = (GenericContainerScreenHandler)screen.method_17577();
               boolean found = false;

               for (int i = 0; i < var11.field_7761.size(); i++) {
                  if (((Slot)var11.field_7761.get(i)).getStack().isOf(Items.LIME_STAINED_GLASS_PANE)) {
                     this.mc.interactionManager.clickSlot(var11.field_7763, i, 0, SlotActionType.PICKUP, this.mc.player);
                     found = true;
                     this.timer = 2;
                     return;
                  }
               }

               if (!found) {
                  this.limeClickCount++;
                  if (this.limeClickCount < 3) {
                     this.timer = 10;
                     return;
                  }

                  this.stage = 2;
                  this.timer = 2;
                  this.limeClickCount = 0;
               }
            }
         } else {
            if (this.stage == 2) {
               if (!(this.mc.currentScreen instanceof GenericContainerScreen screen)) {
                  return;
               }

               GenericContainerScreenHandler var9 = (GenericContainerScreenHandler)screen.method_17577();
               this.mc.interactionManager.clickSlot(var9.field_7763, (Integer)this.targetSlot.get(), 0, SlotActionType.PICKUP, this.mc.player);
               this.stage = 0;
               this.timer = 100;
               this.limeClickCount = 0;
            }
         }
      }
   }
}
