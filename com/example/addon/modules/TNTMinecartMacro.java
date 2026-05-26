package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class TNTMinecartMacro extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Double> range = this.sgGeneral.add(((Builder)new Builder().name("range")).defaultValue(10.0).min(1.0).sliderMax(30.0).build());
   private boolean wasBowCharging = false;
   private int chargeTime = 0;
   private BlockPos shootTargetPos = null;
   private boolean isPlacing = false;
   private int placeDelay = 0;
   private BlockPos targetPos = null;
   private int savedSlot;

   public TNTMinecartMacro() {
      super(AddonTemplate.Student_pvp, "tnt-minecart-macro", "Auto places rail and TNT minecart where arrow will land");
   }

   public void onActivate() {
      this.isPlacing = false;
      this.placeDelay = 0;
      this.targetPos = null;
      this.wasBowCharging = false;
      this.chargeTime = 0;
      this.shootTargetPos = null;
   }

   public void onDeactivate() {
      this.isPlacing = false;
      this.placeDelay = 0;
      this.wasBowCharging = false;
      this.chargeTime = 0;
      this.shootTargetPos = null;
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.world != null) {
         this.tickShootDetect();
         if (this.isPlacing) {
            if (this.placeDelay < 2) {
               this.placeDelay++;
            } else {
               this.tickAutoPlace();
               this.placeDelay = 0;
            }
         }
      }
   }

   private void tickShootDetect() {
      if (!this.isHoldingBow()) {
         this.wasBowCharging = false;
         this.chargeTime = 0;
      } else {
         boolean isCharging = this.mc.options.useKey.isPressed();
         if (isCharging) {
            this.wasBowCharging = true;
            this.chargeTime++;
         }

         if (this.wasBowCharging && !isCharging && !this.isPlacing && this.mc.player.method_6014() == 0) {
            this.shootTargetPos = this.simulateArrowLanding(this.chargeTime);
            if (this.shootTargetPos != null && this.find(Items.TNT_MINECART) != -1 && (this.find(Items.RAIL) != -1 || this.find(Items.POWERED_RAIL) != -1)) {
               this.targetPos = this.shootTargetPos;
               this.savedSlot = this.mc.player.method_31548().getSelectedSlot();
               this.isPlacing = true;
            }

            this.wasBowCharging = false;
            this.chargeTime = 0;
            this.shootTargetPos = null;
         }
      }
   }

   private void tickAutoPlace() {
      if (this.targetPos == null) {
         this.restoreAndIdle();
      } else {
         int railSlot = this.find(Items.POWERED_RAIL) != -1 ? this.find(Items.POWERED_RAIL) : this.find(Items.RAIL);
         int tntSlot = this.find(Items.TNT_MINECART);
         if (railSlot != -1 && tntSlot != -1) {
            BlockPos below = this.targetPos.down();
            if (this.mc.world.method_8320(below).method_26215()) {
               this.restoreAndIdle();
            } else {
               float[] angles = this.calcAngles(Vec3d.ofCenter(below).add(0.0, 0.5, 0.0));
               float yaw = angles[0];
               float pitch = angles[1];
               this.mc.player.networkHandler.method_52787(new LookAndOnGround(yaw, pitch, this.mc.player.method_24828(), this.mc.player.field_5976));
               this.mc.player.method_31548().setSelectedSlot(railSlot);
               this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(railSlot));
               BlockHitResult railHit = new BlockHitResult(Vec3d.ofCenter(below).add(0.0, 0.5, 0.0), Direction.UP, below, false);
               this.mc.player.networkHandler.method_52787(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, railHit, 0));
               this.mc.player.method_6104(Hand.MAIN_HAND);
               this.mc.player.method_31548().setSelectedSlot(tntSlot);
               this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(tntSlot));
               BlockHitResult tntHit = new BlockHitResult(Vec3d.ofCenter(this.targetPos).add(0.0, 0.5, 0.0), Direction.UP, this.targetPos, false);
               this.mc.player.networkHandler.method_52787(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, tntHit, 0));
               this.mc.player.method_6104(Hand.MAIN_HAND);
               this.mc
                  .player
                  .networkHandler
                  .method_52787(
                     new LookAndOnGround(this.mc.player.method_36454(), this.mc.player.method_36455(), this.mc.player.method_24828(), this.mc.player.field_5976)
                  );
               this.restoreAndIdle();
            }
         } else {
            this.restoreAndIdle();
         }
      }
   }

   private float[] calcAngles(Vec3d target) {
      double dx = target.x - this.mc.player.method_23317();
      double dy = target.y - this.mc.player.method_23320();
      double dz = target.z - this.mc.player.method_23321();
      double dist = Math.sqrt(dx * dx + dz * dz);
      float yaw = (float)Math.toDegrees(MathHelper.atan2(dz, dx)) - 90.0F;
      float pitch = (float)(-Math.toDegrees(MathHelper.atan2(dy, dist)));
      return new float[]{yaw, pitch};
   }

   private BlockPos simulateArrowLanding(int chargeTime) {
      if (this.mc.player != null && this.mc.world != null) {
         float power = chargeTime / 20.0F;
         if (power > 1.0F) {
            power = 1.0F;
         }

         double speed = (power * power + power * 2.0F) / 3.0F * 3.0F;
         float yaw = this.mc.player.method_36454();
         float pitch = this.mc.player.method_36455();
         double radYaw = Math.toRadians(yaw);
         double radPitch = Math.toRadians(pitch);
         double vx = -Math.sin(radYaw) * Math.cos(radPitch) * speed;
         double vy = -Math.sin(radPitch) * speed;
         double vz = Math.cos(radYaw) * Math.cos(radPitch) * speed;
         double x = this.mc.player.method_23317();
         double y = this.mc.player.method_23320() - 0.1;
         double z = this.mc.player.method_23321();

         for (int tick = 0; tick < 500; tick++) {
            for (int sub = 0; sub < 4; sub++) {
               double nx = x + vx / 4.0;
               double ny = y + vy / 4.0;
               double nz = z + vz / 4.0;
               Vec3d from = new Vec3d(x, y, z);
               Vec3d to = new Vec3d(nx, ny, nz);
               BlockHitResult hit = this.mc.world.method_17742(new RaycastContext(from, to, ShapeType.COLLIDER, FluidHandling.NONE, this.mc.player));
               if (hit.method_17783() == Type.BLOCK) {
                  BlockPos landed = hit.getBlockPos();
                  if (landed.method_10264() <= this.mc.world.method_31607()) {
                     return null;
                  }

                  return landed.up();
               }

               x = nx;
               y = ny;
               z = nz;
               if (y < this.mc.world.method_31607()) {
                  return null;
               }
            }

            vy -= 0.05;
            vx *= 0.99;
            vy *= 0.99;
            vz *= 0.99;
         }

         return null;
      } else {
         return null;
      }
   }

   private void restoreAndIdle() {
      if (this.mc.player != null) {
         this.mc.player.method_31548().setSelectedSlot(this.savedSlot);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(this.savedSlot));
      }

      this.isPlacing = false;
      this.targetPos = null;
   }

   private boolean isHoldingBow() {
      return this.mc.player.method_6047().getItem() == Items.BOW;
   }

   private int find(Item item) {
      for (int i = 0; i < 9; i++) {
         if (this.mc.player.method_31548().method_5438(i).getItem() == item) {
            return i;
         }
      }

      return -1;
   }
}
