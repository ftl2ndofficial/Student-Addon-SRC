package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class SpawnerDropper extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Boolean> clickChest = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("click-chest")).description("Click chest in spawner GUI then drop items inside")).defaultValue(false))
            .build()
      );
   private final Setting<List<Item>> itemsToDrop = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                  .name("items-to-drop"))
               .description("Items to drop from spawner/chest GUI"))
            .defaultValue(new Item[]{Items.BONE, Items.ARROW})
            .build()
      );
   private final Setting<Integer> actionDelaySetting = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("action-delay-ticks"))
                  .description("Delay between each action."))
               .defaultValue(20))
            .min(1)
            .max(200)
            .build()
      );
   private final Setting<Integer> dropDelayTicks = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("drop-delay-ticks"))
                  .description("Ticks between cycles."))
               .defaultValue(6000))
            .min(1)
            .max(72000)
            .build()
      );
   private SpawnerDropper.State currentState = SpawnerDropper.State.SCANNING;
   private int tickCounter = 0;
   private int waitCounter = 0;
   private int cycleTickCounter = 0;
   private BlockPos targetSpawner = null;
   private final List<BlockPos> spawners = new ArrayList<>();
   private int spawnerIndex = 0;
   private float savedYaw = 0.0F;
   private float savedPitch = 0.0F;

   public SpawnerDropper() {
      super(AddonTemplate.Student, "Spawner-Dropper", "Auto drop spawner loot");
   }

   public void onActivate() {
      this.currentState = SpawnerDropper.State.SCANNING;
      this.tickCounter = 0;
      this.waitCounter = 0;
      this.cycleTickCounter = 0;
      this.spawners.clear();
      this.spawnerIndex = 0;
      this.targetSpawner = null;
   }

   public void onDeactivate() {
      if (this.mc.currentScreen != null) {
         this.mc.player.method_7346();
      }
   }

   private float calcYawTo(BlockPos pos) {
      double dx = Vec3d.ofCenter(pos).x - this.mc.player.method_23317();
      double dz = Vec3d.ofCenter(pos).z - this.mc.player.method_23321();
      return (float)Math.toDegrees(Math.atan2(dz, dx)) - 90.0F;
   }

   private float calcPitchTo(BlockPos pos) {
      double dx = Vec3d.ofCenter(pos).x - this.mc.player.method_23317();
      double dy = Vec3d.ofCenter(pos).y - this.mc.player.method_23320();
      double dz = Vec3d.ofCenter(pos).z - this.mc.player.method_23321();
      double hDist = Math.sqrt(dx * dx + dz * dz);
      return (float)(-Math.toDegrees(Math.atan2(dy, hDist)));
   }

   private void sendSilentRotation(float yaw, float pitch) {
      this.mc.player.networkHandler.method_52787(new LookAndOnGround(yaw, pitch, this.mc.player.method_24828(), false));
   }

   private void interactWithBlock(BlockPos pos) {
      Vec3d playerPos = this.mc.player.method_73189();
      Vec3d center = Vec3d.ofCenter(pos);
      double dx = playerPos.x - center.x;
      double dy = playerPos.y - center.y;
      double dz = playerPos.z - center.z;
      double ax = Math.abs(dx);
      double ay = Math.abs(dy);
      double az = Math.abs(dz);
      Direction face;
      if (ay >= ax && ay >= az) {
         face = dy > 0.0 ? Direction.UP : Direction.DOWN;
      } else if (ax >= az) {
         face = dx > 0.0 ? Direction.EAST : Direction.WEST;
      } else {
         face = dz > 0.0 ? Direction.SOUTH : Direction.NORTH;
      }

      BlockHitResult hit = new BlockHitResult(center, face, pos, false);
      this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, hit);
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.world != null) {
         this.tickCounter++;
         this.waitCounter++;
         if (this.currentState == SpawnerDropper.State.WAITING_CYCLE) {
            this.cycleTickCounter++;
            if (this.cycleTickCounter >= (Integer)this.dropDelayTicks.get()) {
               this.currentState = SpawnerDropper.State.SCANNING;
               this.tickCounter = 0;
               this.waitCounter = 0;
               this.cycleTickCounter = 0;
               this.spawners.clear();
               this.spawnerIndex = 0;
               this.targetSpawner = null;
            }
         } else {
            if (this.tickCounter >= (Integer)this.actionDelaySetting.get()) {
               this.executeCurrentState();
               this.tickCounter = 0;
            }
         }
      }
   }

   private void executeCurrentState() {
      switch (this.currentState) {
         case SCANNING:
            this.spawners.clear();
            BlockPos playerPos = this.mc.player.method_24515();
            int radius = 5;

            for (int x = -radius; x <= radius; x++) {
               for (int y = -radius; y <= radius; y++) {
                  for (int z = -radius; z <= radius; z++) {
                     BlockPos pos = playerPos.add(x, y, z);
                     Block block = this.mc.world.method_8320(pos).method_26204();
                     if (block instanceof SpawnerBlock) {
                        this.spawners.add(pos);
                     }
                  }
               }
            }

            if (this.spawners.isEmpty()) {
               this.currentState = SpawnerDropper.State.WAITING_CYCLE;
               this.cycleTickCounter = 0;
               return;
            }

            this.spawnerIndex = 0;
            this.targetSpawner = this.spawners.get(0);
            this.currentState = SpawnerDropper.State.MOVING;
            break;
         case MOVING:
            if (this.targetSpawner == null) {
               this.currentState = SpawnerDropper.State.SCANNING;
               return;
            }

            double dist = this.mc.player.method_73189().distanceTo(Vec3d.ofCenter(this.targetSpawner));
            if (dist <= 4.5) {
               this.savedYaw = this.mc.player.method_36454();
               this.savedPitch = this.mc.player.method_36455();
               this.currentState = SpawnerDropper.State.SILENT_ROTATE;
            }
            break;
         case SILENT_ROTATE:
            if (this.targetSpawner == null) {
               this.currentState = SpawnerDropper.State.SCANNING;
               return;
            }

            this.sendSilentRotation(this.calcYawTo(this.targetSpawner), this.calcPitchTo(this.targetSpawner));
            this.currentState = SpawnerDropper.State.OPENING;
            break;
         case OPENING:
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.sendSilentRotation(this.savedYaw, this.savedPitch);
               this.currentState = SpawnerDropper.State.DROPPING;
               return;
            }

            if (this.targetSpawner != null) {
               this.interactWithBlock(this.targetSpawner);
            }
            break;
         case DROPPING:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen screen)) {
               this.currentState = SpawnerDropper.State.OPENING;
               return;
            }

            ScreenHandler var13 = screen.method_17577();
            String title = screen.method_25440().getString();
            boolean isSpawner = title.contains("spawner")
               || title.contains("Spawner")
               || title.contains("SPAWNER")
               || title.contains("lồng triệu hồi")
               || title.contains("Lồng triệu hồi")
               || title.contains("LỒNG TRIỆU HỒI");
            if (!isSpawner) {
               this.currentState = SpawnerDropper.State.CLOSING_GUI;
               return;
            }

            if (!(Boolean)this.clickChest.get()) {
               for (Slot slot : var13.slots) {
                  if (slot.inventory != this.mc.player.method_31548()
                     && !slot.getStack().isEmpty()
                     && ((List)this.itemsToDrop.get()).contains(slot.getStack().getItem())) {
                     this.mc.interactionManager.clickSlot(var13.syncId, slot.id, 1, SlotActionType.THROW, this.mc.player);
                  }
               }

               this.currentState = SpawnerDropper.State.WAITING_CLOSE;
               this.waitCounter = 0;
            } else {
               for (Slot slot : var13.slots) {
                  if (slot.inventory != this.mc.player.method_31548()) {
                     Item item = slot.getStack().getItem();
                     if (item == Items.CHEST || item == Items.TRAPPED_CHEST || item == Items.BARREL) {
                        this.mc.interactionManager.clickSlot(var13.syncId, slot.id, 0, SlotActionType.PICKUP, this.mc.player);
                        this.currentState = SpawnerDropper.State.CHEST_GUI;
                        return;
                     }
                  }
               }

               this.currentState = SpawnerDropper.State.CLOSING_GUI;
            }
            break;
         case CHEST_GUI:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen screen)) {
               return;
            }

            ScreenHandler handler = screen.method_17577();

            for (Slot slot : handler.slots) {
               if (slot.inventory != this.mc.player.method_31548()
                  && !slot.getStack().isEmpty()
                  && ((List)this.itemsToDrop.get()).contains(slot.getStack().getItem())) {
                  this.mc.interactionManager.clickSlot(handler.syncId, slot.id, 1, SlotActionType.THROW, this.mc.player);
               }
            }

            this.currentState = SpawnerDropper.State.CLOSING_GUI;
            break;
         case WAITING_CLOSE:
            if (this.waitCounter >= 10) {
               this.currentState = SpawnerDropper.State.CLOSING_GUI;
            }
            break;
         case CLOSING_GUI:
            if (this.mc.currentScreen != null) {
               this.mc.player.method_7346();
            }

            this.spawnerIndex++;
            if (this.spawnerIndex < this.spawners.size()) {
               this.targetSpawner = this.spawners.get(this.spawnerIndex);
               this.currentState = SpawnerDropper.State.MOVING;
               this.waitCounter = 0;
            } else {
               this.currentState = SpawnerDropper.State.WAITING_CYCLE;
               this.cycleTickCounter = 0;
            }
      }
   }

   public String getInfoString() {
      if (!this.isActive()) {
         return null;
      } else if (this.currentState == SpawnerDropper.State.WAITING_CYCLE) {
         int remaining = (Integer)this.dropDelayTicks.get() - this.cycleTickCounter;
         return "WAITING | " + remaining + "t";
      } else {
         return this.currentState.name().replace("_", " ");
      }
   }

   private enum State {
      SCANNING,
      MOVING,
      SILENT_ROTATE,
      OPENING,
      DROPPING,
      CHEST_GUI,
      WAITING_CLOSE,
      CLOSING_GUI,
      WAITING_CYCLE;
   }
}
