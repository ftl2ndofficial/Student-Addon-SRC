package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;

public class ItemSwap extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Integer> swapSlot = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("swap-slot")).description("Slot to swap to when attacking.")).defaultValue(1)).min(0).max(8).build()
      );

   public ItemSwap() {
      super(AddonTemplate.Student_pvp, "item-swap", "Swaps to a slot when attacking, works with Kill Aura.");
   }

   @EventHandler
   private void onAttackEntity(AttackEntityEvent event) {
      if (this.mc.player != null) {
         int oldSlot = this.mc.player.method_31548().getSelectedSlot();
         int targetSlot = (Integer)this.swapSlot.get();
         if (oldSlot != targetSlot) {
            this.mc.player.method_31548().setSelectedSlot(targetSlot);
            this.mc.interactionManager.attackEntity(this.mc.player, event.entity);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            this.mc.player.method_31548().setSelectedSlot(oldSlot);
         }
      }
   }
}
