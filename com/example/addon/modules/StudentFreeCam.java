package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.ChunkOcclusionEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.input.Input;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3d;

public class StudentFreeCam extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Double> speed = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("speed")).description("Tốc độ di chuyển camera")).defaultValue(1.0).min(0.1).sliderMax(5.0).build());
   public final Vector3d pos = new Vector3d();
   public final Vector3d prevPos = new Vector3d();
   public float yaw;
   public float pitch;
   public float prevYaw;
   public float prevPitch;
   private boolean forward;
   private boolean backward;
   private boolean left;
   private boolean right;
   private boolean up;
   private boolean down;

   public StudentFreeCam() {
      super(AddonTemplate.Student_esp, "Student-Free-Cam", "Smooth freecam.");
   }

   public void onActivate() {
      if (this.mc.player != null) {
         Vec3d eyePos = this.mc.player.method_33571();
         this.pos.set(eyePos.x, eyePos.y, eyePos.z);
         this.prevPos.set(this.pos);
         this.yaw = this.mc.player.method_36454();
         this.pitch = this.mc.player.method_36455();
         this.prevYaw = this.yaw;
         this.prevPitch = this.pitch;
         this.forward = this.backward = this.left = this.right = this.up = this.down = false;
      }
   }

   public void onDeactivate() {
      this.forward = this.backward = this.left = this.right = this.up = this.down = false;
      this.mc.options.forwardKey.setPressed(false);
      this.mc.options.backKey.setPressed(false);
      this.mc.options.leftKey.setPressed(false);
      this.mc.options.rightKey.setPressed(false);
      this.mc.options.jumpKey.setPressed(false);
      this.mc.options.sneakKey.setPressed(false);
   }

   public void changeLookDirection(double dx, double dy) {
      double s = (Double)this.mc.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
      double multiplier = s * s * s * 8.0;
      this.yaw += (float)(dx * multiplier * 0.15);
      this.pitch += (float)(dy * multiplier * 0.15);
      this.pitch = MathHelper.clamp(this.pitch, -90.0F, 90.0F);
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null) {
         this.prevPos.set(this.pos);
         this.prevYaw = this.yaw;
         this.prevPitch = this.pitch;
         this.forward = Input.isPressed(this.mc.options.forwardKey);
         this.backward = Input.isPressed(this.mc.options.backKey);
         this.left = Input.isPressed(this.mc.options.leftKey);
         this.right = Input.isPressed(this.mc.options.rightKey);
         this.up = Input.isPressed(this.mc.options.jumpKey);
         this.down = Input.isPressed(this.mc.options.sneakKey);
         this.mc.options.forwardKey.setPressed(false);
         this.mc.options.backKey.setPressed(false);
         this.mc.options.leftKey.setPressed(false);
         this.mc.options.rightKey.setPressed(false);
         this.mc.options.jumpKey.setPressed(false);
         this.mc.options.sneakKey.setPressed(false);
         Vec3d fwd = Vec3d.fromPolar(0.0F, this.yaw);
         Vec3d side = Vec3d.fromPolar(0.0F, this.yaw + 90.0F);
         double s = (Double)this.speed.get() * (Input.isPressed(this.mc.options.sprintKey) ? 2.0 : 1.0) * 0.2;
         double x = 0.0;
         double y = 0.0;
         double z = 0.0;
         if (this.forward) {
            x += fwd.x * s;
            z += fwd.z * s;
         }

         if (this.backward) {
            x -= fwd.x * s;
            z -= fwd.z * s;
         }

         if (this.right) {
            x += side.x * s;
            z += side.z * s;
         }

         if (this.left) {
            x -= side.x * s;
            z -= side.z * s;
         }

         if (this.up) {
            y += s;
         }

         if (this.down) {
            y -= s;
         }

         this.pos.add(x, y, z);
      }
   }

   @EventHandler
   private void onChunkOcclusion(ChunkOcclusionEvent event) {
      event.cancel();
   }

   public double getX(float t) {
      return MathHelper.lerp(t, this.prevPos.x, this.pos.x);
   }

   public double getY(float t) {
      return MathHelper.lerp(t, this.prevPos.y, this.pos.y);
   }

   public double getZ(float t) {
      return MathHelper.lerp(t, this.prevPos.z, this.pos.z);
   }

   public float getYaw(float t) {
      return MathHelper.lerpAngleDegrees(t, this.prevYaw, this.yaw);
   }

   public float getPitch(float t) {
      return MathHelper.lerp(t, this.prevPitch, this.pitch);
   }
}
