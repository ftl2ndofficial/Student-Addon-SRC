package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.KeybindSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class KeyPearl extends Module {
   private final Setting<Keybind> key = this.settings
      .getDefaultGroup()
      .add(((Builder)((Builder)new Builder().name("throw-key")).description("Throw pearl from inventory.")).build());
   private boolean pressed;

   public KeyPearl() {
      super(AddonTemplate.Student_pvp, "key-pear", "Throw pearl even if not in hotbar.");
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (((Keybind)this.key.get()).isPressed()) {
            if (!this.pressed) {
               this.throwPearl();
               this.pressed = true;
            }
         } else {
            this.pressed = false;
         }
      }
   }

   private void throwPearl() {
      FindItemResult pearl = InvUtils.find(new Item[]{Items.ENDER_PEARL});
      if (pearl.found()) {
         int prevSlot = this.mc.player.method_31548().getSelectedSlot();
         if (pearl.slot() >= 9) {
            InvUtils.move().from(pearl.slot()).toHotbar(prevSlot);
         } else {
            InvUtils.swap(pearl.slot(), false);
         }

         this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
         InvUtils.swap(prevSlot, false);
      }
   }
}
