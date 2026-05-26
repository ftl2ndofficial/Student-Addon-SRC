package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class SpawnerProtect extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Integer> spawnerRange = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("spawner-range")).description("Phạm vi quét spawner xung quanh player.")).defaultValue(16))
            .range(1, 50)
            .sliderRange(1, 50)
            .build()
      );
   private final Setting<Integer> playerRange = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("player-range")).description("Khoảng cách tối đa từ spawner để detect người lạ.")).defaultValue(32))
            .range(1, 100)
            .sliderRange(1, 100)
            .build()
      );
   private final Setting<Boolean> autoDisconnect = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("auto-disconnect"))
               .defaultValue(true))
            .build()
      );
   private final Setting<List<String>> whitelist = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                  .name("whitelist"))
               .description("Players allowed nearby."))
            .build()
      );
   private final Setting<Double> lootRange = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("loot-range"))
               .description("Phạm vi nhặt item (blocks)."))
            .defaultValue(6.0)
            .range(1.0, 20.0)
            .sliderRange(1.0, 20.0)
            .build()
      );
   private final Setting<List<Item>> storeItems = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                  .name("store-items"))
               .description("Only these items will be moved into Ender Chest."))
            .build()
      );
   private SpawnerProtect.State state = SpawnerProtect.State.IDLE;
   private final List<BlockPos> spawners = new ArrayList<>();
   private int index = 0;
   private int emptyConfirmTicks = 0;
   private static final int CONFIRM_TICKS_REQUIRED = 5;
   private long lootTimer = 0L;
   private BlockPos enderChestPos = null;

   public SpawnerProtect() {
      super(AddonTemplate.Student_esp, "spawner-protect", "");
   }

   public void onActivate() {
      this.state = SpawnerProtect.State.IDLE;
      this.spawners.clear();
      this.index = 0;
      this.emptyConfirmTicks = 0;
      this.enderChestPos = null;
   }

   public void onDeactivate() {
      this.stopAll();
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.state == SpawnerProtect.State.IDLE) {
            if (!this.hasUnknownPlayerNearSpawner()) {
               return;
            }

            if (this.mc.currentScreen != null) {
               this.mc.player.closeScreen();
            }

            this.state = SpawnerProtect.State.SCAN;
         }

         switch (this.state) {
            case SCAN:
               this.scan();
               break;
            case MINING:
               this.mine();
               break;
            case LOOT:
               this.loot();
               break;
            case STORE:
               this.store();
         }
      }
   }

   private boolean hasUnknownPlayerNearSpawner() {
      if (this.mc.player != null && this.mc.world != null) {
         int r = (Integer)this.spawnerRange.get();
         BlockPos center = this.mc.player.method_24515();
         BlockPos nearestSpawner = null;
         double minDist = Double.MAX_VALUE;

         for (BlockPos pos : BlockPos.iterate(center.add(-r, -r, -r), center.add(r, r, r))) {
            if (this.mc.world.getChunkManager().method_12123(pos.method_10263() >> 4, pos.method_10260() >> 4)
               && this.mc.world.method_8320(pos).method_26204() == Blocks.SPAWNER) {
               double d = pos.method_10262(center);
               if (d < minDist) {
                  minDist = d;
                  nearestSpawner = pos.toImmutable();
               }
            }
         }

         if (nearestSpawner == null) {
            return false;
         }

         double pr = ((Integer)this.playerRange.get()).intValue();
         double rangeSquared = pr * pr;
         BlockPos checkCenter = nearestSpawner;

         for (PlayerEntity player : this.mc.world.method_18456()) {
            if (player != this.mc.player) {
               String name = player.getGameProfile().name();
               if (!((List)this.whitelist.get()).contains(name) && player.method_24515().method_10262(checkCenter) <= rangeSquared) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void scan() {
      this.spawners.clear();
      this.index = 0;
      this.enderChestPos = null;
      BlockPos center = this.mc.player.method_24515();
      int r = (Integer)this.spawnerRange.get();

      for (BlockPos pos : BlockPos.iterate(center.add(-r, -r, -r), center.add(r, r, r))) {
         if (this.mc.world.getChunkManager().method_12123(pos.method_10263() >> 4, pos.method_10260() >> 4)) {
            if (this.mc.world.method_8320(pos).method_26204() == Blocks.SPAWNER) {
               this.spawners.add(pos.toImmutable());
            }

            if (this.mc.world.method_8320(pos).method_26204() == Blocks.ENDER_CHEST) {
               this.enderChestPos = pos.toImmutable();
            }
         }
      }

      this.spawners.sort(Comparator.comparingDouble(posx -> posx.method_19770(this.mc.player.method_73189())));
      if (!this.spawners.isEmpty()) {
         this.emptyConfirmTicks = 0;
         this.state = SpawnerProtect.State.MINING;
      }
   }

   private void mine() {
      if (this.index >= this.spawners.size()) {
         this.scan();
         if (this.spawners.isEmpty()) {
            this.emptyConfirmTicks++;
            if (this.emptyConfirmTicks >= 5) {
               this.stopMove();
               this.mc.options.sneakKey.setPressed(false);
               this.lootTimer = System.currentTimeMillis();
               this.state = SpawnerProtect.State.LOOT;
            }
         } else {
            this.emptyConfirmTicks = 0;
            this.index = 0;
         }
      } else {
         BlockPos target = this.spawners.get(this.index);
         if (!this.mc.world.method_22340(target)) {
            this.index++;
         } else if (this.mc.player.method_5707(Vec3d.ofCenter(target)) > 20.0) {
            this.moveTo(target);
         } else {
            this.mc.options.sneakKey.setPressed(true);
            this.switchPickaxe();
            this.lookAt(target);
            BlockHitResult hit = this.mc
               .world
               .method_17742(new RaycastContext(this.mc.player.method_33571(), Vec3d.ofCenter(target), ShapeType.OUTLINE, FluidHandling.NONE, this.mc.player));
            if (hit != null && hit.method_17783() == Type.BLOCK && hit.getBlockPos().equals(target)) {
               this.mc.interactionManager.updateBlockBreakingProgress(target, hit.getSide());
               this.mc.player.method_6104(Hand.MAIN_HAND);
            }

            if (this.mc.world.method_8320(target).method_26215()) {
               this.index++;
               this.stopMove();
            }
         }
      }
   }

   private void loot() {
      double range = (Double)this.lootRange.get();
      ItemEntity nearest = null;
      double closest = 999.0;

      for (Entity e : this.mc.world.getEntities()) {
         if (e instanceof ItemEntity item) {
            double d = new Vec3d(item.method_23317(), item.method_23318(), item.method_23321()).distanceTo(this.mc.player.method_73189());
            if (d < range && d < closest) {
               closest = d;
               nearest = item;
            }
         }
      }

      if (nearest != null) {
         this.lookAt(nearest.method_24515());
         this.mc.options.forwardKey.setPressed(true);
         this.lootTimer = System.currentTimeMillis();
      } else {
         this.stopMove();
         if (System.currentTimeMillis() - this.lootTimer > 500L) {
            this.state = SpawnerProtect.State.STORE;
         }
      }
   }

   private void store() {
      if (this.enderChestPos == null) {
         this.finish();
      } else if (this.mc.player.method_5707(Vec3d.ofCenter(this.enderChestPos)) > 16.0) {
         this.moveTo(this.enderChestPos);
      } else {
         this.lookAt(this.enderChestPos);
         this.stopMove();
         if (!(this.mc.player.field_7512 instanceof GenericContainerScreenHandler handler)) {
            this.mc
               .interactionManager
               .interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(this.enderChestPos), Direction.UP, this.enderChestPos, false));
         } else {
            int containerSlots = handler.getRows() * 9;

            for (int i = containerSlots; i < handler.field_7761.size(); i++) {
               if (handler.method_7611(i).hasStack()) {
                  ItemStack stack = handler.method_7611(i).getStack();
                  if (((List)this.storeItems.get()).contains(stack.getItem())) {
                     this.mc.interactionManager.clickSlot(handler.field_7763, i, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                     return;
                  }
               }
            }

            this.mc.player.closeScreen();
            this.finish();
         }
      }
   }

   private void finish() {
      if ((Boolean)this.autoDisconnect.get()) {
         this.mc.player.networkHandler.getConnection().disconnect(Text.literal("SpawnerProtect"));
      }

      this.toggle();
   }

   private void switchPickaxe() {
      for (int i = 0; i < 9; i++) {
         ItemStack stack = this.mc.player.method_31548().method_5438(i);
         if (stack.isIn(ItemTags.PICKAXES)) {
            this.mc.player.method_31548().setSelectedSlot(i);
            break;
         }
      }
   }

   private void moveTo(BlockPos pos) {
      this.lookAt(pos);
      this.mc.options.forwardKey.setPressed(true);
   }

   private void stopMove() {
      this.mc.options.forwardKey.setPressed(false);
   }

   private void stopAll() {
      this.stopMove();
      this.mc.options.sneakKey.setPressed(false);
      if (this.mc.interactionManager != null) {
         this.mc.interactionManager.cancelBlockBreaking();
      }
   }

   private void lookAt(BlockPos pos) {
      Vec3d eyes = this.mc.player.method_33571();
      Vec3d target = Vec3d.ofCenter(pos);
      Vec3d diff = target.subtract(eyes);
      double yaw = Math.toDegrees(Math.atan2(-diff.x, diff.z));
      double pitch = Math.toDegrees(-Math.asin(diff.y / diff.length()));
      this.mc.player.method_36456((float)yaw);
      this.mc.player.method_36457((float)pitch);
   }

   private enum State {
      IDLE,
      SCAN,
      MINING,
      LOOT,
      STORE;
   }
}
