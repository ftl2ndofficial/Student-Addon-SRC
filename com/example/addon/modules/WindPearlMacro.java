package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class WindPearlMacro extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Integer> delayTicks = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("delay")).description("Delay in ticks between pearl throw and wind charge.")).defaultValue(8))
            .min(1)
            .sliderMax(20)
            .build()
      );
   private int tickCounter = 0;
   private boolean active = false;

   public WindPearlMacro() {
      super(AddonTemplate.Student_pvp, "Wind-Pearl-Macro", "Throws an ender pearl then uses a wind charge after a delay.");
   }

   public void onActivate() {
      if (this.mc.player == null) {
         this.toggle();
      } else {
         int pearlSlot = this.findSlot(Items.ENDER_PEARL);
         if (pearlSlot == -1) {
            this.toggle();
         } else {
            InvUtils.swap(pearlSlot, true);
            this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            InvUtils.swapBack();
            this.active = true;
            this.tickCounter = 0;
         }
      }
   }

   public void onDeactivate() {
      this.active = false;
      this.tickCounter = 0;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.active && this.mc.player != null) {
         this.tickCounter++;
         if (this.tickCounter >= (Integer)this.delayTicks.get()) {
            int windSlot = this.findSlot(Items.WIND_CHARGE);
            if (windSlot == -1) {
               this.toggle();
            } else {
               InvUtils.swap(windSlot, true);
               this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
               this.mc.player.method_6104(Hand.MAIN_HAND);
               InvUtils.swapBack();
               this.toggle();
            }
         }
      }
   }

   private int findSlot(Item item) {
      for (int i = 0; i < 9; i++) {
         if (this.mc.player.method_31548().method_5438(i).isOf(item)) {
            return i;
         }
      }

      return -1;
   }
}
