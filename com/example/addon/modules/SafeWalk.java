package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.BlockPos;

public class SafeWalk extends Module {
   public SafeWalk() {
      super(AddonTemplate.Student, "Safe Walk", "Sneaks when near edge of block.");
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.mc.player.method_24828()) {
            this.mc.player.method_5660(this.isNearEdge());
            this.mc.options.sneakKey.setPressed(this.isNearEdge());
         }
      }
   }

   public void onDeactivate() {
      if (this.mc.player != null) {
         this.mc.player.method_5660(false);
         this.mc.options.sneakKey.setPressed(false);
      }
   }

   private boolean isNearEdge() {
      double x = this.mc.player.method_23317();
      double y = this.mc.player.method_23318();
      double z = this.mc.player.method_23321();
      double[] offsets = new double[]{1.0E-7, -1.0E-7};

      for (double ox : offsets) {
         for (double oz : offsets) {
            BlockPos below = BlockPos.ofFloored(x + ox, y - 0.5, z + oz);
            if (this.mc.world.method_8320(below).method_26215()) {
               return true;
            }
         }
      }

      return false;
   }
}
