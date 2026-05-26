package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.Packet;

public class HighPing extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Boolean> loopMode = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("loop-mode")).description("Lag")).defaultValue(false)).build());
   private final Setting<Double> loopLagSeconds = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                     .name("loop-lag-seconds"))
                  .description("Lag"))
               .defaultValue(1.0)
               .min(0.1)
               .sliderMin(0.1)
               .sliderMax(10.0)
               .visible(this.loopMode::get))
            .build()
      );
   private final Setting<Double> loopNormalSeconds = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                     .name("loop-normal-seconds"))
                  .description("Lag"))
               .defaultValue(1.0)
               .min(0.1)
               .sliderMin(0.1)
               .sliderMax(10.0)
               .visible(this.loopMode::get))
            .build()
      );
   private boolean lagging = true;
   private double tickCounter = 0.0;
   private final List<Packet<?>> storedPackets = new ArrayList<>();

   public HighPing() {
      super(AddonTemplate.Student_pvp, "High Ping", "Fake high ping.");
   }

   public void onActivate() {
      this.lagging = true;
      this.tickCounter = 0.0;
      this.storedPackets.clear();
   }

   public void onDeactivate() {
      this.flushPackets();
      this.storedPackets.clear();
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null) {
         if ((Boolean)this.loopMode.get()) {
            this.tickCounter++;
            double lagTicks = (Double)this.loopLagSeconds.get() * 20.0;
            double normalTicks = (Double)this.loopNormalSeconds.get() * 20.0;
            if (this.lagging && this.tickCounter >= lagTicks) {
               this.lagging = false;
               this.tickCounter = 0.0;
               this.flushPackets();
            }

            if (!this.lagging && this.tickCounter >= normalTicks) {
               this.lagging = true;
               this.tickCounter = 0.0;
            }
         }
      }
   }

   @EventHandler
   private void onPacketSend(Send event) {
      if (this.lagging) {
         this.storedPackets.add(event.packet);
         event.cancel();
      }
   }

   private void flushPackets() {
      if (this.mc.getNetworkHandler() != null) {
         for (Packet<?> packet : this.storedPackets) {
            this.mc.getNetworkHandler().method_52787(packet);
         }

         this.storedPackets.clear();
      }
   }
}
