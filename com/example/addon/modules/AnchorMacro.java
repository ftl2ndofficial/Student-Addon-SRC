package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import com.example.addon.VersionUtil;
import com.example.addon.utils.glazed.BlockUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class AnchorMacro extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final SettingGroup sgShield = this.settings.createGroup("Shield Block");
   private final Setting<Double> radius = this.sgGeneral
      .add(
         ((Builder)((Builder)new Builder().name("radius")).description("Radius tìm anchor xung quanh player."))
            .defaultValue(4.0)
            .min(1.0)
            .max(10.0)
            .sliderMax(10.0)
            .build()
      );
   private final Setting<Double> switchDelay = this.sgGeneral
      .add(
         ((Builder)((Builder)new Builder().name("switch-delay")).description("Delay (ticks) trước khi switch item."))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Double> glowstoneDelay = this.sgGeneral
      .add(
         ((Builder)((Builder)new Builder().name("glowstone-delay")).description("Delay (ticks) trước khi đặt glowstone."))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Boolean> autoExplode = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-explode"))
                  .description("Tự động kích nổ anchor sau khi charge xong."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Double> explodeDelay = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("explode-delay")).description("Delay (ticks) trước khi kích nổ anchor."))
               .defaultValue(0.0)
               .min(0.0)
               .max(20.0)
               .sliderMax(20.0)
               .visible(this.autoExplode::get))
            .build()
      );
   private final Setting<Boolean> placeAnchor = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("place-anchor"))
                     .description("Tự động đặt lại anchor sau khi nổ và loop tiếp."))
                  .defaultValue(false))
               .visible(this.autoExplode::get))
            .build()
      );
   private final Setting<Double> placeAnchorDelay = this.sgGeneral
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("place-anchor-delay")).description("Delay (ticks) chờ sau khi nổ trước khi đặt lại anchor."))
               .defaultValue(2.0)
               .min(0.0)
               .max(20.0)
               .sliderMax(20.0)
               .visible(() -> (Boolean)this.autoExplode.get() && (Boolean)this.placeAnchor.get()))
            .build()
      );
   private final Setting<Integer> totemSlot = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("totem-slot"))
                  .description("Hotbar slot chứa totem (1-9)."))
               .defaultValue(1))
            .min(1)
            .max(9)
            .build()
      );
   private final Setting<Boolean> autoFillTotem = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-fill-totem"))
                  .description("Tự động chuyển totem vào slot chỉ định nếu trống."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> autoSwingHand = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("auto-swing-hand"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> placeShield = this.sgShield
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("place-shield"))
                  .description("Đặt block chắn giữa player và anchor trước khi charge."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Double> shieldDelay = this.sgShield
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("shield-delay")).description("Delay (ticks) trước khi đặt shield block."))
               .defaultValue(0.0)
               .min(0.0)
               .max(20.0)
               .sliderMax(20.0)
               .visible(this.placeShield::get))
            .build()
      );
   private final Setting<List<Item>> shieldBlocks = this.sgShield
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                     .name("shield-blocks"))
                  .description("Danh sách block dùng làm shield. Tự tìm cái nào có trong hotbar."))
               .defaultValue(new Item[]{Items.OBSIDIAN})
               .visible(this.placeShield::get))
            .build()
      );
   private AnchorMacro.Phase phase = AnchorMacro.Phase.IDLE;
   private int delay = 0;
   private int chargedWait = 0;
   private BlockPos savedAnchorPos = null;

   public AnchorMacro() {
      super(AddonTemplate.Student_pvp, "AnchorMacro", "Tự động scan, charge, nổ và đặt lại respawn anchor. Giữ RMB để kích hoạt.");
   }

   public void onActivate() {
      this.reset();
   }

   public void onDeactivate() {
      this.reset();
   }

   private void reset() {
      this.phase = AnchorMacro.Phase.IDLE;
      this.delay = 0;
      this.chargedWait = 0;
      this.savedAnchorPos = null;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.currentScreen == null) {
         if (!this.isShieldOrFoodActive()) {
            boolean isRMB = GLFW.glfwGetMouseButton(this.mc.getWindow().getHandle(), 1) == 1;
            if (!isRMB) {
               this.reset();
            } else if (this.phase == AnchorMacro.Phase.PLACE_ANCHOR && this.savedAnchorPos != null) {
               this.mc.options.useKey.setPressed(false);
               this.tick(this.makeHitResult(this.savedAnchorPos));
            } else {
               if (this.phase == AnchorMacro.Phase.IDLE || this.savedAnchorPos == null) {
                  BlockPos found = this.findNearestAnchor();
                  if (found == null) {
                     return;
                  }

                  this.savedAnchorPos = found;
               }

               this.mc.options.useKey.setPressed(false);
               this.tick(this.makeHitResult(this.savedAnchorPos));
            }
         }
      }
   }

   private BlockPos findNearestAnchor() {
      Vec3d playerPos = this.mc.player.method_73189();
      int r = (int)Math.ceil((Double)this.radius.get());
      BlockPos origin = this.mc.player.method_24515();
      List<BlockPos> candidates = new ArrayList<>();

      for (int x = -r; x <= r; x++) {
         for (int y = -r; y <= r; y++) {
            for (int z = -r; z <= r; z++) {
               BlockPos pos = origin.add(x, y, z);
               if (this.mc.world.method_8320(pos).method_26204() == Blocks.RESPAWN_ANCHOR
                  && (BlockUtil.isRespawnAnchorUncharged(pos) || BlockUtil.isRespawnAnchorCharged(pos))) {
                  candidates.add(pos);
               }
            }
         }
      }

      return candidates.isEmpty()
         ? null
         : candidates.stream()
            .sorted(
               Comparator.<BlockPos>comparingInt(p -> BlockUtil.isRespawnAnchorCharged(p) ? 1 : 0)
                  .thenComparingDouble(p -> playerPos.squaredDistanceTo(Vec3d.ofCenter(p)))
            )
            .findFirst()
            .orElse(null);
   }

   private int findAnchorItemSlot() {
      for (int slot = 0; slot < 9; slot++) {
         if (this.mc.player.method_31548().method_5438(slot).isOf(Items.RESPAWN_ANCHOR)) {
            return slot;
         }
      }

      return -1;
   }

   private int findShieldBlockSlot() {
      List<Item> allowed = (List<Item>)this.shieldBlocks.get();

      for (int slot = 0; slot < 9; slot++) {
         Item item = this.mc.player.method_31548().method_5438(slot).getItem();
         if (allowed.contains(item) && item instanceof BlockItem) {
            return slot;
         }
      }

      return -1;
   }

   private void tick(BlockHitResult hit) {
      switch (this.phase) {
         case IDLE:
            boolean uncharged = BlockUtil.isRespawnAnchorUncharged(hit.getBlockPos());
            boolean charged = BlockUtil.isRespawnAnchorCharged(hit.getBlockPos());
            if (!uncharged && !charged) {
               return;
            }

            this.phase = this.needsFill() ? AnchorMacro.Phase.FILL_TOTEM : (charged ? AnchorMacro.Phase.SWITCH_TOTEM : AnchorMacro.Phase.PLACE_SHIELD);
            this.tick(hit);
            break;
         case FILL_TOTEM:
            if (!this.needsFill()) {
               this.delay = 0;
               this.phase = BlockUtil.isRespawnAnchorCharged(hit.getBlockPos()) ? AnchorMacro.Phase.SWITCH_TOTEM : AnchorMacro.Phase.PLACE_SHIELD;
               this.tick(hit);
               return;
            }

            FindItemResult totem = InvUtils.find(new Item[]{Items.TOTEM_OF_UNDYING});
            if (!totem.found()) {
               this.delay = 0;
               this.phase = BlockUtil.isRespawnAnchorCharged(hit.getBlockPos()) ? AnchorMacro.Phase.SWITCH_TOTEM : AnchorMacro.Phase.PLACE_SHIELD;
               return;
            }

            int invSlot = totem.slot() < 9 ? totem.slot() + 36 : totem.slot();
            this.mc
               .interactionManager
               .clickSlot(this.mc.player.field_7512.syncId, invSlot, (Integer)this.totemSlot.get() - 1, SlotActionType.SWAP, this.mc.player);
            break;
         case PLACE_SHIELD:
            if (!(Boolean)this.placeShield.get()) {
               this.delay = 0;
               this.phase = AnchorMacro.Phase.SWITCH_GLOW;
               this.tick(hit);
               return;
            }

            if (this.delay++ < Math.round((Double)this.shieldDelay.get())) {
               return;
            }

            this.delay = 0;
            this.doPlaceShield(hit);
            this.phase = AnchorMacro.Phase.SWITCH_GLOW;
            if (Math.round((Double)this.shieldDelay.get()) > 0L) {
               return;
            }

            this.tick(hit);
            break;
         case SWITCH_GLOW:
            if (!this.mc.player.method_6047().isOf(Items.GLOWSTONE)) {
               if (this.delay++ < Math.round((Double)this.switchDelay.get())) {
                  return;
               }

               this.delay = 0;
               FindItemResult glow = InvUtils.findInHotbar(new Item[]{Items.GLOWSTONE});
               if (!glow.found()) {
                  this.reset();
                  return;
               }

               this.sendSlot(glow.slot());
               if (Math.round((Double)this.switchDelay.get()) > 0L) {
                  this.phase = AnchorMacro.Phase.PLACE_GLOW;
                  return;
               }
            }

            this.delay = 0;
            this.phase = AnchorMacro.Phase.PLACE_GLOW;
            this.tick(hit);
            break;
         case PLACE_GLOW:
            if (this.delay++ < Math.round((Double)this.glowstoneDelay.get())) {
               return;
            }

            this.delay = 0;
            BlockUtil.interactWithBlock(hit, true);
            if ((Boolean)this.autoSwingHand.get()) {
               this.mc.player.method_6104(Hand.MAIN_HAND);
            }

            this.chargedWait = 0;
            this.phase = AnchorMacro.Phase.SWITCH_TOTEM;
            break;
         case SWITCH_TOTEM:
            if (!BlockUtil.isRespawnAnchorCharged(hit.getBlockPos())) {
               if (++this.chargedWait > 10) {
                  this.chargedWait = 0;
                  this.reset();
               }

               return;
            }

            this.chargedWait = 0;
            if (this.needsFill() && InvUtils.find(new Item[]{Items.TOTEM_OF_UNDYING}).found()) {
               this.phase = AnchorMacro.Phase.FILL_TOTEM;
               this.tick(hit);
               return;
            }

            int target = (Integer)this.totemSlot.get() - 1;
            if (VersionUtil.getSelectedSlot(this.mc.player) != target) {
               if (this.delay++ < Math.round((Double)this.switchDelay.get())) {
                  return;
               }

               this.delay = 0;
               this.sendSlot(target);
               if (Math.round((Double)this.switchDelay.get()) > 0L) {
                  this.phase = AnchorMacro.Phase.EXPLODE;
                  return;
               }
            }

            this.delay = 0;
            if ((Boolean)this.autoExplode.get()) {
               this.phase = AnchorMacro.Phase.EXPLODE;
               this.tick(hit);
            } else {
               this.reset();
            }
            break;
         case EXPLODE:
            if (!BlockUtil.isRespawnAnchorCharged(hit.getBlockPos())) {
               this.reset();
               return;
            }

            if (this.delay++ < Math.round((Double)this.explodeDelay.get())) {
               return;
            }

            this.delay = 0;
            BlockUtil.interactWithBlock(hit, true);
            if ((Boolean)this.autoSwingHand.get()) {
               this.mc.player.method_6104(Hand.MAIN_HAND);
            }

            this.delay = 0;
            this.chargedWait = 0;
            if ((Boolean)this.placeAnchor.get()) {
               this.phase = AnchorMacro.Phase.PLACE_ANCHOR;
            } else {
               this.savedAnchorPos = null;
               this.phase = AnchorMacro.Phase.IDLE;
            }
            break;
         case PLACE_ANCHOR:
            if (this.mc.world.method_8320(hit.getBlockPos()).method_26204() == Blocks.RESPAWN_ANCHOR) {
               if (++this.chargedWait > 20) {
                  this.chargedWait = 0;
                  this.reset();
               }

               return;
            }

            this.chargedWait = 0;
            if (this.delay++ < Math.round((Double)this.placeAnchorDelay.get())) {
               return;
            }

            this.delay = 0;
            int anchorSlot = this.findAnchorItemSlot();
            if (anchorSlot == -1) {
               this.reset();
               return;
            }

            int prevSlot = VersionUtil.getSelectedSlot(this.mc.player);
            this.sendSlot(anchorSlot);
            BlockUtil.interactWithBlock(hit, true);
            if ((Boolean)this.autoSwingHand.get()) {
               this.mc.player.method_6104(Hand.MAIN_HAND);
            }

            this.sendSlot(prevSlot);
            this.delay = 0;
            this.chargedWait = 0;
            this.phase = AnchorMacro.Phase.IDLE;
            if (Math.round((Double)this.placeAnchorDelay.get()) == 0L) {
               this.tick(hit);
            }
      }
   }

   private void doPlaceShield(BlockHitResult anchorHit) {
      List<BlockPos> shieldPositions = this.getShieldPositions(anchorHit.getBlockPos());
      int shieldSlot = this.findShieldBlockSlot();
      if (shieldSlot != -1) {
         int prevSlot = VersionUtil.getSelectedSlot(this.mc.player);
         this.sendSlot(shieldSlot);
         Direction[] priority = new Direction[]{Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST, Direction.UP};

         for (BlockPos shieldPos : shieldPositions) {
            if (this.mc.world.method_8320(shieldPos).method_45474()) {
               Direction placeDir = null;
               BlockPos neighborPos = null;

               for (Direction dir : priority) {
                  BlockPos candidate = shieldPos.offset(dir);
                  if (!this.mc.world.method_8320(candidate).method_45474()) {
                     placeDir = dir;
                     neighborPos = candidate;
                     break;
                  }
               }

               if (placeDir != null) {
                  Direction hitFace = placeDir.getOpposite();
                  Vec3d hitVec = Vec3d.ofCenter(neighborPos).add(Vec3d.of(hitFace.getVector()).multiply(0.5));
                  BlockHitResult shieldHit = new BlockHitResult(hitVec, hitFace, neighborPos, false);
                  BlockUtil.interactWithBlock(shieldHit, (Boolean)this.autoSwingHand.get());
               }
            }
         }

         this.sendSlot(prevSlot);
      }
   }

   private List<BlockPos> getShieldPositions(BlockPos anchorPos) {
      BlockPos playerPos = this.mc.player.method_24515();
      int dx = anchorPos.method_10263() - playerPos.method_10263();
      int dz = anchorPos.method_10260() - playerPos.method_10260();
      int sx = Integer.compare(dx, 0);
      int sz = Integer.compare(dz, 0);
      List<BlockPos> positions = new ArrayList<>();
      boolean hasX = sx != 0;
      boolean hasZ = sz != 0;
      if (hasX && hasZ) {
         positions.add(anchorPos.add(-sx, 0, 0));
         positions.add(anchorPos.add(0, 0, -sz));
      } else if (hasX) {
         positions.add(anchorPos.add(-sx, 0, 0));
      } else if (hasZ) {
         positions.add(anchorPos.add(0, 0, -sz));
      } else {
         positions.add(anchorPos.add(0, 0, -1));
      }

      return positions;
   }

   private boolean needsFill() {
      return (Boolean)this.autoFillTotem.get() && !this.mc.player.method_31548().method_5438((Integer)this.totemSlot.get() - 1).isOf(Items.TOTEM_OF_UNDYING);
   }

   private void sendSlot(int slot) {
      this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(slot));
      VersionUtil.setSelectedSlot(this.mc.player, slot);
   }

   private boolean isShieldOrFoodActive() {
      boolean isFood = this.mc.player.method_6047().getItem().getComponents().contains(DataComponentTypes.FOOD)
         || this.mc.player.method_6079().getItem().getComponents().contains(DataComponentTypes.FOOD);
      boolean isShield = this.mc.player.method_6047().getItem() instanceof ShieldItem || this.mc.player.method_6079().getItem() instanceof ShieldItem;
      boolean isRMB = GLFW.glfwGetMouseButton(this.mc.getWindow().getHandle(), 1) == 1;
      return (isFood || isShield) && isRMB;
   }

   private BlockHitResult makeHitResult(BlockPos pos) {
      Vec3d center = Vec3d.ofCenter(pos);
      return new BlockHitResult(center, Direction.UP, pos, false);
   }

   private enum Phase {
      IDLE,
      FILL_TOTEM,
      PLACE_SHIELD,
      SWITCH_GLOW,
      PLACE_GLOW,
      SWITCH_TOTEM,
      EXPLODE,
      PLACE_ANCHOR;
   }
}
