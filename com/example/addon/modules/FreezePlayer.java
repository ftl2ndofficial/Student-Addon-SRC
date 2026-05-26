package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class FreezePlayer extends Module {
   private double savedX;
   private double savedY;
   private double savedZ;

   public FreezePlayer() {
      super(AddonTemplate.Student_pvp, "Freeze", "Đóng băng nhân vật tại chỗ.");
   }

   public void onActivate() {
      if (this.mc.player != null) {
         this.savedX = this.mc.player.method_23317();
         this.savedY = this.mc.player.method_23318();
         this.savedZ = this.mc.player.method_23321();
      }
   }

   public void onDeactivate() {
      if (this.mc.player != null) {
         this.mc.player.method_18800(0.0, 0.0, 0.0);
      }
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null) {
         this.mc.player.method_18800(0.0, 0.0, 0.0);
         this.mc.player.method_5814(this.savedX, this.savedY, this.savedZ);
      }
   }
}
