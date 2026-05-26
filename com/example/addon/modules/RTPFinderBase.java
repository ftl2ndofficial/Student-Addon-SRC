package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import meteordevelopment.meteorclient.events.game.ReceiveMessageEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;

public class RTPFinderBase extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final SettingGroup sgWebhook = this.settings.createGroup("Webhook");
   private final SettingGroup sgSound = this.settings.createGroup("Sound");
   private final Setting<RTPFinderBase.WorldType> world = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("world")).defaultValue(RTPFinderBase.WorldType.Overworld)).build());
   private final Setting<Boolean> baseFinder = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("base-finder"))
                  .defaultValue(false))
               .visible(() -> this.world.get() == RTPFinderBase.WorldType.Overworld))
            .build()
      );
   private final Setting<Integer> depth = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("depth"))
                     .description("Y level đào xuống khi dùng #goto"))
                  .defaultValue(30))
               .min(-64)
               .sliderMin(-64)
               .sliderMax(320)
               .visible(() -> this.world.get() == RTPFinderBase.WorldType.Overworld && (Boolean)this.baseFinder.get()))
            .build()
      );
   private final Setting<Integer> spamDelay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("spam-delay"))
               .defaultValue(40))
            .min(10)
            .build()
      );
   private final Setting<Integer> containerLimit = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("container-limit"))
               .defaultValue(10))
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
   private final Setting<String> webhookUrl = this.sgWebhook
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                     .name("webhook-url"))
                  .description("Discord Webhook URL"))
               .defaultValue(""))
            .build()
      );
   private final Setting<Boolean> webhookEnabled = this.sgWebhook
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("enable-webhook"))
               .defaultValue(true))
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
   private RTPFinderBase.State state = RTPFinderBase.State.WAIT_GUI;
   private boolean baseFound = false;
   private int serverCooldown = 0;
   private int rtpWaitTimer = 0;
   private int waitTimer = 0;
   private int loopTimer = 0;

   public RTPFinderBase() {
      super(AddonTemplate.Student_esp, "RTP Finder Base", "RTP and mine down to find base.");
   }

   public void onActivate() {
      if (this.mc.player != null && this.mc.world != null) {
         this.baseFound = false;
         this.serverCooldown = 0;
         this.rtpWaitTimer = 0;
         this.waitTimer = 0;
         this.loopTimer = 0;
         this.scanForBase();
         if (!this.baseFound) {
            this.sendRtp();
         }
      }
   }

   public void onDeactivate() {
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (!this.baseFound) {
            switch (this.state) {
               case WAIT_COOLDOWN:
                  if (this.serverCooldown > 0) {
                     this.serverCooldown--;
                  } else {
                     this.sendRtp();
                  }
                  break;
               case WAIT_GUI:
                  this.rtpWaitTimer++;
                  if (this.mc.player.field_7512 instanceof GenericContainerScreenHandler) {
                     this.state = RTPFinderBase.State.STEAL;
                     this.rtpWaitTimer = 0;
                     return;
                  }

                  if (this.rtpWaitTimer >= 100) {
                     this.rtpWaitTimer = 0;
                     this.sendRtp();
                  }
                  break;
               case STEAL:
                  if (this.mc.player.field_7512 instanceof GenericContainerScreenHandler handler) {
                     this.stealBlock(handler);
                  } else {
                     this.sendRtp();
                  }
                  break;
               case WAIT_AFTER:
                  this.waitTimer++;
                  this.loopTimer++;
                  this.scanForBase();
                  if (this.baseFound) {
                     return;
                  }

                  if (this.waitTimer >= 200) {
                     this.afterWait();
                     this.state = RTPFinderBase.State.GOTO;
                  }

                  if (this.loopTimer >= 1300) {
                     this.resetAndRtp();
                  }
                  break;
               case GOTO:
                  this.loopTimer++;
                  this.scanForBase();
                  if (this.baseFound) {
                     return;
                  }

                  if (this.loopTimer >= 1300) {
                     this.resetAndRtp();
                  }
            }
         }
      }
   }

   @EventHandler
   private void onMessage(ReceiveMessageEvent event) {
      String msg = event.getMessage().getString();
      if (msg.contains("Vui lòng chờ")) {
         try {
            String[] parts = msg.split(" ");

            for (int i = 0; i < parts.length; i++) {
               if (parts[i].equals("chờ") && i + 1 < parts.length) {
                  int seconds = Integer.parseInt(parts[i + 1]);
                  this.serverCooldown = seconds * 20 + 20;
                  this.state = RTPFinderBase.State.WAIT_COOLDOWN;
                  break;
               }
            }
         } catch (Exception var6) {
         }
      }
   }

   private void sendRtp() {
      this.state = RTPFinderBase.State.WAIT_GUI;
      this.rtpWaitTimer = 0;
      this.mc.player.networkHandler.sendChatCommand("rtp");
   }

   private void resetAndRtp() {
      if (!this.baseFound) {
         this.waitTimer = 0;
         this.loopTimer = 0;
         this.mc.getNetworkHandler().sendChatMessage("#stop");
         this.sendRtp();
      }
   }

   private void stealBlock(GenericContainerScreenHandler handler) {
      for (int i = 0; i < handler.getInventory().size(); i++) {
         ItemStack stack = handler.getInventory().getStack(i);
         if (!stack.isEmpty()) {
            boolean match = this.world.get() == RTPFinderBase.WorldType.Overworld && stack.isOf(Items.GRASS_BLOCK)
               || this.world.get() == RTPFinderBase.WorldType.Nether && stack.isOf(Items.NETHERRACK)
               || this.world.get() == RTPFinderBase.WorldType.End && stack.isOf(Items.END_STONE);
            if (match) {
               this.mc.interactionManager.clickSlot(handler.field_7763, i, 0, SlotActionType.QUICK_MOVE, this.mc.player);
               this.waitTimer = 0;
               this.loopTimer = 0;
               this.state = RTPFinderBase.State.WAIT_AFTER;
               break;
            }
         }
      }
   }

   private void afterWait() {
      if (this.world.get() == RTPFinderBase.WorldType.Overworld && (Boolean)this.baseFinder.get()) {
         this.mc.getNetworkHandler().sendChatMessage("#goto " + this.depth.get());
      }
   }

   private void scanForBase() {
      int px = this.mc.player.method_24515().method_10263() >> 4;
      int pz = this.mc.player.method_24515().method_10260() >> 4;
      int radius = 6;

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

   private void foundBase() {
      if (!this.baseFound) {
         this.baseFound = true;
         int x = this.mc.player.method_24515().method_10263();
         int y = this.mc.player.method_24515().method_10264();
         int z = this.mc.player.method_24515().method_10260();
         String server = this.mc.getCurrentServerEntry() != null ? this.mc.getCurrentServerEntry().address : "Unknown";
         String playerName = this.mc.player.method_5477().getString();
         this.info("§a§lBase Found! X: %d Y: %d Z: %d", new Object[]{x, y, z});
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
      WAIT_COOLDOWN,
      WAIT_GUI,
      STEAL,
      WAIT_AFTER,
      GOTO;
   }

   public enum WorldType {
      Overworld,
      Nether,
      End;
   }
}
