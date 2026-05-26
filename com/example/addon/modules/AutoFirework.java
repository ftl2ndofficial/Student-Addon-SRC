package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.lang.reflect.Field;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;

public class AutoFirework extends Module {
   private final SettingGroup sg = this.settings.getDefaultGroup();
   private final Setting<Integer> delay = this.sg
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("delay-ticks")).description("Thời gian giữa mỗi lần dùng firework (ticks).")).defaultValue(20))
            .min(1)
            .sliderMax(5000)
            .build()
      );
   private final Setting<Integer> hotbarSlot = this.sg
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("hotbar-slot")).description("Slot hotbar để giữ firework (1-9).")).defaultValue(1))
            .min(1)
            .max(9)
            .build()
      );
   private int tickCounter = 0;

   public AutoFirework() {
      super(AddonTemplate.Student, "Auto Firework", "Auto refill and use firework rockets.");
   }

   public void onActivate() {
      this.tickCounter = 0;
   }

   private int getSelectedSlot() {
      try {
         Field f = this.mc.player.method_31548().getClass().getDeclaredField("selectedSlot");
         f.setAccessible(true);
         return (Integer)f.get(this.mc.player.method_31548());
      } catch (Exception e) {
         e.printStackTrace();
         return 0;
      }
   }

   private void setSelectedSlot(int slot) {
      try {
         Field f = this.mc.player.method_31548().getClass().getDeclaredField("selectedSlot");
         f.setAccessible(true);
         f.set(this.mc.player.method_31548(), slot);
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.mc.player.method_6128()) {
            int slot = (Integer)this.hotbarSlot.get() - 1;
            if (!this.mc.player.method_31548().method_5438(slot).isOf(Items.FIREWORK_ROCKET)) {
               FindItemResult result = InvUtils.find(new Item[]{Items.FIREWORK_ROCKET});
               if (result.found()) {
                  InvUtils.move().from(result.slot()).toHotbar(slot);
               }
            } else {
               this.tickCounter++;
               if (this.tickCounter >= (Integer)this.delay.get()) {
                  this.tickCounter = 0;
                  int prevSlot = this.getSelectedSlot();
                  this.setSelectedSlot(slot);
                  this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(slot));
                  this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
                  this.mc.player.method_6104(Hand.MAIN_HAND);
                  this.setSelectedSlot(prevSlot);
                  this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(prevSlot));
               }
            }
         }
      }
   }
}
