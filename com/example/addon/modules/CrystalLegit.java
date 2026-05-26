package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import com.example.addon.utils.glazed.BlockUtil;
import com.example.addon.utils.glazed.KeyUtils;
import java.util.HashSet;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class CrystalLegit extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<Integer> activateKey = this.sgGeneral
      .add(((Builder)((Builder)new Builder().name("activate-key")).defaultValue(1)).min(-1).max(400).build());
   private final Setting<Double> placeDelay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
               .name("place-delay"))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Double> breakDelay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
               .name("break-delay"))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Boolean> stopOnKill = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("stop-on-kill"))
                  .description("Pauses the module when a nearby player dies, then resumes after 5 seconds."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> placeObsidianIfMissing = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("place-obsidian-if-missing"))
                  .description("Tự động đặt obsidian nếu block nhìn vào không phải obsidian hoặc bedrock."))
               .defaultValue(true))
            .build()
      );
   private int placeDelayCounter;
   private int breakDelayCounter;
   private final Set<PlayerEntity> deadPlayers = new HashSet<>();
   private boolean paused = false;
   private long resumeTime = 0L;

   public CrystalLegit() {
      super(AddonTemplate.Student_pvp, "CrystalLegit", "Legit crystal place & break.");
   }

   public void onActivate() {
      this.placeDelayCounter = 0;
      this.breakDelayCounter = 0;
      this.deadPlayers.clear();
      this.paused = false;
      this.resumeTime = 0L;
   }

   public void onDeactivate() {
      this.placeDelayCounter = 0;
      this.breakDelayCounter = 0;
      this.deadPlayers.clear();
      this.paused = false;
      this.resumeTime = 0L;
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.currentScreen == null) {
         this.updateCounters();
         if (this.paused && System.currentTimeMillis() >= this.resumeTime) {
            this.paused = false;
            this.mc.player.method_7353(Text.literal("§7[§bCrystalLegit§7] §aResumed after stop-on-kill"), false);
         }

         if (!this.paused) {
            if (this.isKeyActive()) {
               if (!this.mc.player.method_6115()) {
                  if (this.mc.player.method_6047().isOf(Items.END_CRYSTAL)) {
                     if ((Boolean)this.stopOnKill.get() && this.checkForDeadPlayers()) {
                        this.paused = true;
                        this.resumeTime = System.currentTimeMillis() + 5000L;
                        this.mc.player.method_7353(Text.literal("§7[§bCrystalLegit§7] §cPaused due to player death (resuming in 5s)"), false);
                     } else {
                        this.handleInteraction();
                     }
                  }
               }
            }
         }
      }
   }

   private void updateCounters() {
      if (this.placeDelayCounter > 0) {
         this.placeDelayCounter--;
      }

      if (this.breakDelayCounter > 0) {
         this.breakDelayCounter--;
      }
   }

   private boolean isKeyActive() {
      int key = (Integer)this.activateKey.get();
      return key == -1 || KeyUtils.isKeyPressed(key);
   }

   private void handleInteraction() {
      HitResult target = this.mc.crosshairTarget;
      if (target instanceof BlockHitResult blockHit) {
         this.handleBlockInteraction(blockHit);
         this.tryBreakCrystalAbove(blockHit.getBlockPos());
      }

      if (target instanceof EntityHitResult entityHit) {
         this.handleEntityInteraction(entityHit);
      }
   }

   private void handleBlockInteraction(BlockHitResult hit) {
      if (this.placeDelayCounter <= 0) {
         BlockPos pos = hit.getBlockPos();
         boolean isObsidianOrBedrock = BlockUtil.isBlockAtPosition(pos, Blocks.OBSIDIAN) || BlockUtil.isBlockAtPosition(pos, Blocks.BEDROCK);
         if (!isObsidianOrBedrock) {
            if ((Boolean)this.placeObsidianIfMissing.get()) {
               int obsidianSlot = this.findObsidianSlot();
               int crystalSlot = this.findCrystalSlot();
               if (obsidianSlot != -1 && crystalSlot != -1) {
                  this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(obsidianSlot));
                  BlockUtil.interactWithBlock(hit, true);
                  this.mc.player.method_6104(Hand.MAIN_HAND);
                  this.placeDelayCounter = ((Double)this.placeDelay.get()).intValue();
                  this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(crystalSlot));
               }
            }
         } else if (this.isValidCrystalPlacement(pos)) {
            BlockUtil.interactWithBlock(hit, true);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            this.placeDelayCounter = ((Double)this.placeDelay.get()).intValue();
         }
      }
   }

   private void tryBreakCrystalAbove(BlockPos blockPos) {
      if (this.breakDelayCounter <= 0) {
         BlockPos up = blockPos.up();
         Box box = new Box(up);

         for (Entity entity : this.mc.world.method_8335(null, box)) {
            if (entity instanceof EndCrystalEntity) {
               this.mc.interactionManager.attackEntity(this.mc.player, entity);
               this.mc.player.method_6104(Hand.MAIN_HAND);
               this.breakDelayCounter = ((Double)this.breakDelay.get()).intValue();
               return;
            }
         }
      }
   }

   private void handleEntityInteraction(EntityHitResult hit) {
      if (this.breakDelayCounter <= 0) {
         Entity entity = hit.getEntity();
         if (entity instanceof EndCrystalEntity || entity instanceof SlimeEntity) {
            this.mc.interactionManager.attackEntity(this.mc.player, entity);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            this.breakDelayCounter = ((Double)this.breakDelay.get()).intValue();
         }
      }
   }

   private boolean isValidCrystalPlacement(BlockPos pos) {
      BlockPos up = pos.up();
      return !this.mc.world.method_22347(up)
         ? false
         : this.mc
            .world
            .method_8335(
               null, new Box(up.method_10263(), up.method_10264(), up.method_10260(), up.method_10263() + 1, up.method_10264() + 2, up.method_10260() + 1)
            )
            .isEmpty();
   }

   private boolean checkForDeadPlayers() {
      if (this.mc.world == null) {
         return false;
      }

      for (PlayerEntity player : this.mc.world.method_18456()) {
         if (player != this.mc.player && (player.method_29504() || player.method_6032() <= 0.0F) && !this.deadPlayers.contains(player)) {
            this.deadPlayers.add(player);
            return true;
         }
      }

      this.deadPlayers.removeIf(p -> !p.method_29504() && p.method_6032() > 0.0F);
      return false;
   }

   private int findObsidianSlot() {
      for (int i = 0; i < 9; i++) {
         ItemStack stack = this.mc.player.method_31548().method_5438(i);
         if (stack.isOf(Items.OBSIDIAN)) {
            return i;
         }
      }

      return -1;
   }

   private int findCrystalSlot() {
      for (int i = 0; i < 9; i++) {
         ItemStack stack = this.mc.player.method_31548().method_5438(i);
         if (stack.isOf(Items.END_CRYSTAL)) {
            return i;
         }
      }

      return -1;
   }
}
