package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class AutoMine extends Module {
   private BlockPos lastPos = null;
   private Direction lastSide = null;
   private boolean mining = false;
   private int ticksMining = 0;
   private int requiredTicks = 0;
   private int waitAfterBreak = 0;

   public AutoMine() {
      super(AddonTemplate.Student, "Auto-Mine", "Simulates holding left click to mine blocks.");
   }

   private int calcRequiredTicks(BlockPos pos) {
      BlockState state = this.mc.world.method_8320(pos);
      float hardness = state.method_26214(this.mc.world, pos);
      if (hardness < 0.0F) {
         return 9999;
      }

      if (hardness == 0.0F) {
         return 1;
      }

      float miningSpeed = this.mc.player.method_6047().getMiningSpeedMultiplier(state);
      boolean correctTool = this.mc.player.method_6047().isSuitableFor(state);
      float damage = miningSpeed / hardness / (correctTool ? 30.0F : 100.0F);
      int efficiency = this.mc
         .player
         .method_6047()
         .getEnchantments()
         .getEnchantments()
         .stream()
         .filter(e -> e.getIdAsString().contains("efficiency"))
         .mapToInt(e -> this.mc.player.method_6047().getEnchantments().getLevel(e))
         .findFirst()
         .orElse(0);
      if (efficiency > 0 && correctTool) {
         float bonus = efficiency * efficiency + 1;
         damage = (miningSpeed + bonus) / hardness / 30.0F;
      }

      return damage >= 1.0F ? 1 : (int)Math.ceil(1.0F / damage);
   }

   @EventHandler
   private void onTick(Pre event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.waitAfterBreak > 0) {
            this.waitAfterBreak--;
         } else if (this.mc.crosshairTarget != null && this.mc.crosshairTarget.getType() == Type.BLOCK) {
            BlockHitResult hit = (BlockHitResult)this.mc.crosshairTarget;
            BlockPos pos = hit.getBlockPos();
            Direction side = hit.getSide();
            if (!pos.equals(this.lastPos) || side != this.lastSide) {
               this.stopMining();
               this.lastPos = pos;
               this.lastSide = side;
               this.requiredTicks = this.calcRequiredTicks(pos);
               this.ticksMining = 0;
               this.mining = false;
            }

            if (!this.mining) {
               boolean started = this.mc.interactionManager.attackBlock(pos, side);
               if (started) {
                  this.mc.player.method_6104(Hand.MAIN_HAND);
                  this.mining = true;
                  this.ticksMining = 1;
               }
            } else {
               this.ticksMining++;
               this.mc.interactionManager.updateBlockBreakingProgress(pos, side);
               if (this.ticksMining % 4 == 0) {
                  this.mc.player.method_6104(Hand.MAIN_HAND);
               }

               if (this.ticksMining >= this.requiredTicks + 2) {
                  this.mining = false;
                  this.ticksMining = 0;
                  this.lastPos = null;
                  this.lastSide = null;
                  this.waitAfterBreak = 5;
               }
            }
         } else {
            this.stopMining();
         }
      }
   }

   private void stopMining() {
      if (this.mining) {
         this.mc.interactionManager.cancelBlockBreaking();
      }

      this.lastPos = null;
      this.lastSide = null;
      this.mining = false;
      this.ticksMining = 0;
      this.requiredTicks = 0;
      this.waitAfterBreak = 0;
   }

   public void onDeactivate() {
      this.stopMining();
      if (this.mc.options != null) {
         this.mc.options.attackKey.setPressed(false);
      }
   }
}
