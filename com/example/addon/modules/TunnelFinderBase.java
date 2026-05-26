package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;

public class TunnelFinderBase extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final SettingGroup sgWebhook = this.settings.createGroup("Webhook");
   private final SettingGroup sgSound = this.settings.createGroup("Sound");
   private final Setting<Integer> targetY = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("target-y")).description("Y level gửi #goto")).defaultValue(-60))
            .min(-64)
            .sliderMin(-64)
            .sliderMax(320)
            .build()
      );
   private final Setting<Integer> containerLimit = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("container-limit")).description("Số container tối thiểu để coi là base")).defaultValue(10))
            .min(1)
            .sliderMax(100)
            .build()
      );
   private final Setting<List<Block>> targetBlocks = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
               .name("target-blocks"))
            .defaultValue(new Block[]{Blocks.CHEST, Blocks.BARREL, Blocks.SHULKER_BOX})
            .build()
      );
   private final Setting<Integer> scanRadius = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("scan-radius")).description("Bán kính chunk scan tìm base")).defaultValue(6))
            .min(1)
            .sliderMax(20)
            .build()
      );
   private final Setting<Boolean> webhookEnabled = this.sgWebhook
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("enable-webhook"))
               .defaultValue(true))
            .build()
      );
   private final Setting<String> webhookUrl = this.sgWebhook
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                     .name("webhook-url"))
                  .description("Discord Webhook URL"))
               .defaultValue(""))
            .build()
      );
   private final Setting<Boolean> disconnectOnFound = this.sgWebhook
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("disconnect-on-found"))
                  .description("Tự out game khi phát hiện base"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Double> volume = this.sgSound
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder().name("volume"))
            .defaultValue(1.0)
            .min(0.0)
            .max(5.0)
            .build()
      );
   private TunnelFinderBase.State state = TunnelFinderBase.State.GOTO;
   private boolean baseFound = false;
   private int waitTimer = 0;

   public TunnelFinderBase() {
      super(AddonTemplate.Student_esp, "TunnelFinderBase", "Goto Y level, tunnel, and find base.");
   }

   public void onActivate() {
      if (this.mc.player != null && this.mc.world != null) {
         this.baseFound = false;
         this.waitTimer = 0;
         this.state = TunnelFinderBase.State.GOTO;
         this.mc.getNetworkHandler().sendChatMessage("#goto " + this.targetY.get());
         this.state = TunnelFinderBase.State.WAIT_Y;
      }
   }

   public void onDeactivate() {
      this.mc.getNetworkHandler().sendChatMessage("#stop");
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (!this.baseFound) {
            switch (this.state) {
               case WAIT_Y:
                  int currentY = this.mc.player.method_24515().method_10264();
                  if (currentY <= (Integer)this.targetY.get() + 2) {
                     this.mc.getNetworkHandler().sendChatMessage("#tunnel");
                     this.waitTimer = 0;
                     this.state = TunnelFinderBase.State.TUNNEL;
                  }

                  this.waitTimer++;
                  if (this.waitTimer >= 600) {
                     this.waitTimer = 0;
                     this.mc.getNetworkHandler().sendChatMessage("#goto " + this.targetY.get());
                  }
                  break;
               case TUNNEL:
                  this.waitTimer++;
                  if (this.waitTimer >= 20) {
                     this.waitTimer = 0;
                     this.state = TunnelFinderBase.State.SCANNING;
                  }
                  break;
               case SCANNING:
                  this.scanForBase();
            }
         }
      }
   }

   private void scanForBase() {
      if (this.mc.player != null && this.mc.world != null) {
         int px = this.mc.player.method_24515().method_10263() >> 4;
         int pz = this.mc.player.method_24515().method_10260() >> 4;
         int radius = (Integer)this.scanRadius.get();

         for (int x = px - radius; x <= px + radius; x++) {
            for (int z = pz - radius; z <= pz + radius; z++) {
               if (this.mc.world.method_8393(x, z)) {
                  WorldChunk chunk = this.mc.world.method_8497(x, z);
                  int containerCount = 0;

                  for (BlockEntity be : chunk.getBlockEntities().values()) {
                     BlockPos pos = be.getPos();
                     Block block = this.mc.world.method_8320(pos).method_26204();
                     if (((List)this.targetBlocks.get()).contains(block)) {
                        containerCount++;
                     }
                  }

                  if (containerCount >= (Integer)this.containerLimit.get()) {
                     this.foundBase();
                     return;
                  }
               }
            }
         }
      }
   }

   private void foundBase() {
      if (!this.baseFound) {
         this.baseFound = true;
         int x = this.mc.player.method_24515().method_10263();
         int y = this.mc.player.method_24515().method_10264();
         int z = this.mc.player.method_24515().method_10260();
         String server = this.mc.getCurrentServerEntry() != null ? this.mc.getCurrentServerEntry().address : "Unknown";
         String playerName = this.mc.player.method_5477().getString();
         this.info("§a§lBase Found! X: %d Y: %d Z: %d", new Object[]{x, y, z});
         this.mc.getNetworkHandler().sendChatMessage("#stop");
         this.mc
            .world
            .method_8396(
               this.mc.player,
               this.mc.player.method_24515(),
               SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,
               SoundCategory.MASTER,
               ((Double)this.volume.get()).floatValue(),
               1.0F
            );
         if ((Boolean)this.webhookEnabled.get() && !((String)this.webhookUrl.get()).isEmpty()) {
            this.sendWebhook(playerName, server, x, y, z);
         }

         if ((Boolean)this.disconnectOnFound.get()) {
            this.mc.execute(() -> {
               if (this.mc.getNetworkHandler() != null) {
                  this.mc.getNetworkHandler().getConnection().disconnect(Text.literal("Base found - auto disconnect"));
               }
            });
         }

         this.toggle();
      }
   }

   private void sendWebhook(String player, String server, int x, int y, int z) {
      String json = String.format(
         "{\n  \"embeds\": [{\n    \"title\": \"\ud83c\udfe0 Base Found!\",\n    \"color\": 65280,\n    \"fields\": [\n      {\"name\": \"Player\", \"value\": \"%s\", \"inline\": true},\n      {\"name\": \"Server\", \"value\": \"%s\", \"inline\": true},\n      {\"name\": \"Coordinates\", \"value\": \"X: %d Y: %d Z: %d\", \"inline\": false}\n    ]\n  }]\n}\n",
         player,
         server,
         x,
         y,
         z
      );
      Thread.ofVirtual()
         .start(
            () -> {
               try {
                  HttpClient client = HttpClient.newHttpClient();
                  HttpRequest request = HttpRequest.newBuilder()
                     .uri(URI.create((String)this.webhookUrl.get()))
                     .header("Content-Type", "application/json")
                     .POST(BodyPublishers.ofString(json))
                     .build();
                  client.send(request, BodyHandlers.ofString());
               } catch (Exception e) {
                  e.printStackTrace();
               }
            }
         );
   }

   private enum State {
      GOTO,
      WAIT_Y,
      TUNNEL,
      SCANNING;
   }
}
