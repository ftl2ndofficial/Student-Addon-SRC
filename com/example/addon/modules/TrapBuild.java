package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

public class TrapBuild extends Module {
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<TrapBuild.PlaceMode> mode = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("mode")).description("Chế độ đặt block.")).defaultValue(TrapBuild.PlaceMode.Around)).build());
   private final Setting<List<Block>> blocks = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
                  .name("blocks"))
               .description("Danh sách block để đặt."))
            .defaultValue(new Block[]{Blocks.OBSIDIAN})
            .build()
      );
   private final Setting<Set<EntityType<?>>> entities = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)new meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder()
                  .name("entities"))
               .description("Danh sách entity để bẫy."))
            .defaultValue(new EntityType[]{EntityType.PLAYER})
            .build()
      );
   private final Setting<Integer> delay = this.sgGeneral
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("delay"))
                  .description("Delay giữa mỗi lần đặt (tick)."))
               .defaultValue(0))
            .min(0)
            .sliderMax(10)
            .build()
      );
   private int timer = 0;

   public TrapBuild() {
      super(AddonTemplate.Student_pvp, "Trap-Build", "Đặt block bẫy entity.");
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.player != null && this.mc.world != null) {
         if (this.mc.interactionManager != null) {
            if (this.mc.interactionManager.getCurrentGameMode() != GameMode.SPECTATOR) {
               if (this.timer > 0) {
                  this.timer--;
               } else {
                  this.timer = (Integer)this.delay.get();
                  int selectedSlot = -1;

                  for (int i = 0; i < 9; i++) {
                     ItemStack stack = this.mc.player.method_31548().method_5438(i);
                     if (stack.getItem() instanceof BlockItem bi && ((List)this.blocks.get()).contains(bi.getBlock())) {
                        selectedSlot = i;
                        break;
                     }
                  }

                  if (selectedSlot != -1) {
                     int currentSlot = this.mc.player.method_31548().getSelectedSlot();
                     this.mc.getNetworkHandler().method_52787(new UpdateSelectedSlotC2SPacket(selectedSlot));
                     this.mc.world.getEntities().forEach(entity -> {
                        if (entity != this.mc.player) {
                           if (((Set)this.entities.get()).contains(entity.getType())) {
                              for (BlockPos pos : this.getPositions(entity.method_24515())) {
                                 if (this.mc.world.method_8320(pos).method_26215()) {
                                    this.placeBlock(pos);
                                 }
                              }
                           }
                        }
                     });
                     this.mc.getNetworkHandler().method_52787(new UpdateSelectedSlotC2SPacket(currentSlot));
                  }
               }
            }
         }
      }
   }

   private List<BlockPos> getPositions(BlockPos origin) {
      List<BlockPos> list = new ArrayList<>();
      switch ((TrapBuild.PlaceMode)this.mode.get()) {
         case Around:
            list.add(origin.north());
            list.add(origin.south());
            list.add(origin.east());
            list.add(origin.west());
            list.add(origin.north().up());
            list.add(origin.south().up());
            list.add(origin.east().up());
            list.add(origin.west().up());
            list.add(origin.up(2));
            break;
         case Under:
            list.add(origin);
            break;
         case In:
            list.add(origin.add(0, 0, 0));
            list.add(origin.add(0, 1, 0));
      }

      return list;
   }

   private void placeBlock(BlockPos pos) {
      for (Direction dir : Direction.values()) {
         BlockPos neighbor = pos.offset(dir);
         if (!this.mc.world.method_8320(neighbor).method_26215()) {
            Vec3d hitVec = Vec3d.ofCenter(pos).add(dir.getOffsetX() * 0.5, dir.getOffsetY() * 0.5, dir.getOffsetZ() * 0.5);
            this.mc
               .getNetworkHandler()
               .method_52787(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(hitVec, dir.getOpposite(), neighbor, false), 0));
            return;
         }
      }
   }

   public enum PlaceMode {
      Around,
      Under,
      In;
   }
}
