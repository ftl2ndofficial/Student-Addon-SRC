package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

public class EntityAlert extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Set<EntityType<?>>> entities = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("entities")).description("Entity Notifier")).defaultValue(new EntityType[]{EntityType.PLAYER}).build());
   private final Setting<List<String>> whitelist = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                  .name("whitelist"))
               .description("White List"))
            .build()
      );
   private final Setting<EntityAlert.AlertSound> sound = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("sound"))
                  .description("Sound Notifier"))
               .defaultValue(EntityAlert.AlertSound.ANVIL))
            .build()
      );
   private long lastSoundTime = 0L;
   private static final long COOLDOWN_MS = 500L;

   public EntityAlert() {
      super(AddonTemplate.Student, "entity-notifier", "Alert when entity appears.");
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.world != null && this.mc.player != null) {
         long now = System.currentTimeMillis();
         if (now - this.lastSoundTime >= 500L) {
            for (Entity e : this.mc.world.getEntities()) {
               if (e != this.mc.player && ((Set)this.entities.get()).contains(e.getType())) {
                  if (e instanceof PlayerEntity player) {
                     String name = player.method_5477().getString();
                     if (((List)this.whitelist.get()).contains(name)) {
                        continue;
                     }

                     this.sendChat("Player found: " + name);
                  } else {
                     String mobName = e.getType().getName().getString();
                     this.sendChat("Mob found: " + mobName);
                  }

                  this.mc.player.method_5783(((EntityAlert.AlertSound)this.sound.get()).sound, 1.0F, 1.0F);
                  this.lastSoundTime = now;
                  break;
               }
            }
         }
      }
   }

   private void sendChat(String message) {
      this.mc.player.method_7353(Text.literal(message), false);
   }

   public enum AlertSound {
      ANVIL(SoundEvents.BLOCK_ANVIL_LAND),
      XP(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP),
      WITHER(SoundEvents.ENTITY_WITHER_SPAWN),
      DRAGON(SoundEvents.ENTITY_ENDER_DRAGON_GROWL),
      BELL(SoundEvents.BLOCK_BELL_USE),
      EXPLODE(SoundEvents.ENTITY_CREEPER_PRIMED);

      public final SoundEvent sound;

      AlertSound(SoundEvent sound) {
         this.sound = sound;
      }
   }
}
