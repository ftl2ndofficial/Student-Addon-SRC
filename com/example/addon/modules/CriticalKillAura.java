package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;

public class CriticalKillAura extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Double> range = this.sgGeneral.add(((Builder)new Builder().name("range")).defaultValue(4.0).min(1.0).max(6.0).build());
   private final Setting<CriticalKillAura.TargetMode> targetMode = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("target-mode"))
                  .description("choose target"))
               .defaultValue(CriticalKillAura.TargetMode.Closest))
            .build()
      );
   private final Setting<Set<EntityType<?>>> targets = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)new meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder()
                  .name("targets"))
               .description("Entities to attack."))
            .defaultValue(new EntityType[]{EntityType.PLAYER})
            .build()
      );
   private final Setting<Boolean> autoJump = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-jump"))
                  .description("auto jump to attack critical"))
               .defaultValue(true))
            .build()
      );
   private boolean wasInAir = false;
   private int attackCooldown = 0;

   public CriticalKillAura() {
      super(AddonTemplate.Student_pvp, "critical-kill-aura", "");
   }

   public void onDeactivate() {
      this.wasInAir = false;
      this.attackCooldown = 0;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.attackCooldown > 0) {
            this.attackCooldown--;
         } else {
            LivingEntity target = this.getTarget();
            if (target != null) {
               if (this.mc.player.method_24828()) {
                  if ((Boolean)this.autoJump.get()) {
                     this.mc.player.method_6043();
                  }

                  this.wasInAir = false;
               } else {
                  if (!this.mc.player.method_24828()) {
                     this.wasInAir = true;
                  }

                  double velY = this.mc.player.method_18798().y;
                  double height = this.mc.player.method_23318() - Math.floor(this.mc.player.method_23318());
                  if (this.wasInAir && velY < 0.0 && height >= 0.3 && height <= 0.5) {
                     this.mc.interactionManager.attackEntity(this.mc.player, target);
                     this.mc.player.method_6104(this.mc.player.method_6058());
                     this.attackCooldown = 5;
                     this.wasInAir = false;
                  }
               }
            }
         }
      }
   }

   private LivingEntity getTarget() {
      LivingEntity best = null;
      double bestValue = 0.0;

      for (Entity entity : this.mc.world.getEntities()) {
         if (entity instanceof LivingEntity living && entity != this.mc.player && entity.isAlive()) {
            double distance = this.mc.player.method_5739(entity);
            if (!(distance > (Double)this.range.get()) && ((Set)this.targets.get()).contains(entity.getType())) {
               double value = switch ((CriticalKillAura.TargetMode)this.targetMode.get()) {
                  case Closest -> -distance;
                  case Farthest -> distance;
                  case LowestHealth -> -living.getHealth();
                  case HighestHealth -> living.getHealth();
               };
               if (best == null || value > bestValue) {
                  bestValue = value;
                  best = living;
               }
            }
         }
      }

      return best;
   }

   public enum TargetMode {
      Closest,
      Farthest,
      LowestHealth,
      HighestHealth;
   }
}
