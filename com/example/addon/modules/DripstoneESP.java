package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ColorSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class DripstoneESP extends Module {
   private final SettingGroup sgStalactite = this.settings.createGroup("Stalactite ESP");
   private final SettingGroup sgStalagmite = this.settings.createGroup("Stalagmite ESP");
   private final SettingGroup sgThreading = this.settings.createGroup("Threading");
   private final SettingGroup sgNotifications = this.settings.createGroup("Notifications");
   private final Setting<SettingColor> stalactiteColor = this.sgStalactite
      .add(((Builder)new Builder().name("esp-color")).defaultValue(new SettingColor(128, 128, 128, 100)).build());
   private final Setting<ShapeMode> stalactiteShapeMode = this.sgStalactite
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("shape-mode"))
               .defaultValue(ShapeMode.Both))
            .build()
      );
   private final Setting<Boolean> stalactiteTracers = this.sgStalactite
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("tracers"))
               .defaultValue(true))
            .build()
      );
   private final Setting<SettingColor> stalactiteTracerColor = this.sgStalactite
      .add(
         ((Builder)((Builder)new Builder().name("tracer-color")).defaultValue(new SettingColor(128, 128, 128, 200)).visible(this.stalactiteTracers::get))
            .build()
      );
   private final Setting<Integer> stalactiteMinLength = this.sgStalactite
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("min-length"))
               .defaultValue(4))
            .min(4)
            .max(16)
            .build()
      );
   private final Setting<SettingColor> stalagmiteColor = this.sgStalagmite
      .add(((Builder)new Builder().name("esp-color")).defaultValue(new SettingColor(160, 160, 160, 100)).build());
   private final Setting<ShapeMode> stalagmiteShapeMode = this.sgStalagmite
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("shape-mode"))
               .defaultValue(ShapeMode.Both))
            .build()
      );
   private final Setting<Boolean> stalagmiteTracers = this.sgStalagmite
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("tracers"))
               .defaultValue(true))
            .build()
      );
   private final Setting<SettingColor> stalagmiteTracerColor = this.sgStalagmite
      .add(
         ((Builder)((Builder)new Builder().name("tracer-color")).defaultValue(new SettingColor(160, 160, 160, 200)).visible(this.stalagmiteTracers::get))
            .build()
      );
   private final Setting<Integer> stalagmiteMinLength = this.sgStalagmite
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("min-length"))
               .defaultValue(8))
            .min(4)
            .max(16)
            .build()
      );
   private final Setting<Boolean> showNotifications = this.sgNotifications
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("notifications"))
               .defaultValue(true))
            .build()
      );
   private final Setting<DripstoneESP.Mode> notificationMode = this.sgNotifications
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("notification-mode"))
                  .defaultValue(DripstoneESP.Mode.Both))
               .visible(this.showNotifications::get))
            .build()
      );
   private final Setting<Integer> notificationLengthThreshold = this.sgNotifications
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("notification-length"))
                  .defaultValue(8))
               .min(4)
               .max(20)
               .visible(this.showNotifications::get))
            .build()
      );
   private final Setting<Boolean> useThreading = this.sgThreading
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("enable-threading"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> threadPoolSize = this.sgThreading
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("thread-pool-size"))
                  .defaultValue(2))
               .min(1)
               .max(8)
               .visible(this.useThreading::get))
            .build()
      );
   private final Set<BlockPos> longStalactiteBottoms = ConcurrentHashMap.newKeySet();
   private final Set<BlockPos> longStalagmiteTops = ConcurrentHashMap.newKeySet();
   private ExecutorService threadPool;

   public DripstoneESP() {
      super(AddonTemplate.Student_esp, "DripstoneESP", "ESP for long dripstones with tracers and threading.");
   }

   public void onActivate() {
      if ((Boolean)this.useThreading.get()) {
         this.threadPool = Executors.newFixedThreadPool((Integer)this.threadPoolSize.get());
      }

      this.longStalactiteBottoms.clear();
      this.longStalagmiteTops.clear();

      for (Chunk chunk : Utils.chunks()) {
         if (chunk instanceof WorldChunk wc) {
            if ((Boolean)this.useThreading.get()) {
               this.threadPool.submit(() -> this.scanChunk(wc));
            } else {
               this.scanChunk(wc);
            }
         }
      }
   }

   public void onDeactivate() {
      if (this.threadPool != null) {
         this.threadPool.shutdown();
         this.threadPool = null;
      }

      this.longStalactiteBottoms.clear();
      this.longStalagmiteTops.clear();
   }

   @EventHandler
   private void onChunkLoad(ChunkDataEvent event) {
      if ((Boolean)this.useThreading.get() && this.threadPool != null) {
         this.threadPool.submit(() -> this.scanChunk(event.chunk()));
      } else {
         this.scanChunk(event.chunk());
      }
   }

   @EventHandler
   private void onBlockUpdate(BlockUpdateEvent event) {
      Runnable scanTask = () -> {
         if (event.newState.method_27852(Blocks.POINTED_DRIPSTONE)) {
            for (int dx = -2; dx <= 2; dx++) {
               for (int dz = -2; dz <= 2; dz++) {
                  for (int dy = -16; dy <= 16; dy++) {
                     BlockPos scanPos = event.pos.add(dx, dy, dz);
                     BlockState scanState = this.mc.world.method_8320(scanPos);
                     if (this.isDripstoneTipDown(scanState)) {
                        DripstoneESP.StalactiteInfo info = this.getStalactiteInfo(scanPos);
                        if (info != null && info.length >= (Integer)this.stalactiteMinLength.get() && this.longStalactiteBottoms.add(info.bottomPos)) {
                           this.notifyDripstoneFound("Stalactite", scanPos, info.length);
                        }
                     }

                     if (this.isDripstoneTipUp(scanState)) {
                        DripstoneESP.StalagmiteInfo info = this.getStalagmiteInfo(scanPos);
                        if (info != null && info.length >= (Integer)this.stalagmiteMinLength.get() && this.longStalagmiteTops.add(info.topPos)) {
                           this.notifyDripstoneFound("Stalagmite", scanPos, info.length);
                        }
                     }
                  }
               }
            }
         }
      };
      if ((Boolean)this.useThreading.get() && this.threadPool != null) {
         this.threadPool.submit(scanTask);
      } else {
         scanTask.run();
      }
   }

   @EventHandler
   private void onRender(Render3DEvent event) {
      for (BlockPos pos : this.longStalactiteBottoms) {
         double distSq = this.mc.player.method_33571().squaredDistanceTo(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5);
         if (!(distSq > 10000.0)) {
            Color color = new Color((Color)this.stalactiteColor.get());
            event.renderer.box(pos, color, color, (ShapeMode)this.stalactiteShapeMode.get(), 0);
            if ((Boolean)this.stalactiteTracers.get()) {
               event.renderer
                  .line(
                     RenderUtils.center.x,
                     RenderUtils.center.y,
                     RenderUtils.center.z,
                     pos.method_10263() + 0.5,
                     pos.method_10264() + 0.5,
                     pos.method_10260() + 0.5,
                     (Color)this.stalactiteTracerColor.get()
                  );
            }
         }
      }

      for (BlockPos pos : this.longStalagmiteTops) {
         double distSq = this.mc.player.method_33571().squaredDistanceTo(pos.method_10263() + 0.5, pos.method_10264() + 0.5, pos.method_10260() + 0.5);
         if (!(distSq > 10000.0)) {
            Color color = new Color((Color)this.stalagmiteColor.get());
            event.renderer.box(pos, color, color, (ShapeMode)this.stalagmiteShapeMode.get(), 0);
            if ((Boolean)this.stalagmiteTracers.get()) {
               event.renderer
                  .line(
                     RenderUtils.center.x,
                     RenderUtils.center.y,
                     RenderUtils.center.z,
                     pos.method_10263() + 0.5,
                     pos.method_10264() + 0.5,
                     pos.method_10260() + 0.5,
                     (Color)this.stalagmiteTracerColor.get()
                  );
            }
         }
      }
   }

   private void scanChunk(WorldChunk chunk) {
      int startX = chunk.method_12004().getStartX();
      int startZ = chunk.method_12004().getStartZ();
      int minY = chunk.method_31607();
      int maxY = minY + chunk.method_31605();

      for (int x = startX; x < startX + 16; x++) {
         for (int z = startZ; z < startZ + 16; z++) {
            for (int y = minY; y < maxY; y++) {
               BlockPos pos = new BlockPos(x, y, z);
               BlockState state = chunk.method_8320(pos);
               if (this.isDripstoneTipDown(state)) {
                  DripstoneESP.StalactiteInfo info = this.getStalactiteInfo(pos);
                  if (info != null && info.length >= (Integer)this.stalactiteMinLength.get()) {
                     this.longStalactiteBottoms.add(info.bottomPos);
                  }
               } else if (this.isDripstoneTipUp(state)) {
                  DripstoneESP.StalagmiteInfo info = this.getStalagmiteInfo(pos);
                  if (info != null && info.length >= (Integer)this.stalagmiteMinLength.get()) {
                     this.longStalagmiteTops.add(info.topPos);
                  }
               }
            }
         }
      }
   }

   private boolean isDripstoneTipDown(BlockState state) {
      return state.method_27852(Blocks.POINTED_DRIPSTONE)
         && state.method_28498(Properties.VERTICAL_DIRECTION)
         && state.method_11654(Properties.VERTICAL_DIRECTION) == Direction.DOWN;
   }

   private boolean isDripstoneTipUp(BlockState state) {
      return state.method_27852(Blocks.POINTED_DRIPSTONE)
         && state.method_28498(Properties.VERTICAL_DIRECTION)
         && state.method_11654(Properties.VERTICAL_DIRECTION) == Direction.UP;
   }

   private DripstoneESP.StalactiteInfo getStalactiteInfo(BlockPos tipPos) {
      if (this.mc.world == null) {
         return null;
      }

      int length = 0;
      BlockPos current = tipPos;
      BlockPos bottom = tipPos;

      while (current.method_10264() >= this.mc.world.method_31607() && this.isDripstoneTipDown(this.mc.world.method_8320(current))) {
         length++;
         bottom = current;
         current = current.down();
      }

      return length > 0 ? new DripstoneESP.StalactiteInfo(length, bottom) : null;
   }

   private DripstoneESP.StalagmiteInfo getStalagmiteInfo(BlockPos tipPos) {
      if (this.mc.world == null) {
         return null;
      }

      int length = 0;
      BlockPos current = tipPos;
      BlockPos top = tipPos;

      while (current.method_10264() < 320 && this.isDripstoneTipUp(this.mc.world.method_8320(current))) {
         length++;
         top = current;
         current = current.up();
      }

      return length > 0 ? new DripstoneESP.StalagmiteInfo(length, top) : null;
   }

   private void notifyDripstoneFound(String type, BlockPos pos, int length) {
      if ((Boolean)this.showNotifications.get() && length >= (Integer)this.notificationLengthThreshold.get()) {
         String msg = String.format("%s found at [%d, %d, %d] (len: %d)", type, pos.method_10263(), pos.method_10264(), pos.method_10260(), length);
         String subText = type + " (" + length + ")";
         if (this.notificationMode.get() == DripstoneESP.Mode.Chat || this.notificationMode.get() == DripstoneESP.Mode.Both) {
            this.info("(highlight)%s", new Object[]{msg});
         }

         if (this.notificationMode.get() == DripstoneESP.Mode.Toast || this.notificationMode.get() == DripstoneESP.Mode.Both) {
            this.mc
               .getToastManager()
               .add(new meteordevelopment.meteorclient.utils.render.MeteorToast.Builder("DripstoneESP").text(subText).icon(Items.POINTED_DRIPSTONE).build());
         }
      }
   }

   public enum Mode {
      Chat,
      Toast,
      Both;
   }

   private static class StalactiteInfo {
      final int length;
      final BlockPos bottomPos;

      StalactiteInfo(int length, BlockPos bottomPos) {
         this.length = length;
         this.bottomPos = bottomPos;
      }
   }

   private static class StalagmiteInfo {
      final int length;
      final BlockPos topPos;

      StalagmiteInfo(int length, BlockPos topPos) {
         this.length = length;
         this.topPos = topPos;
      }
   }
}
