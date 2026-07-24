package com.student.addon;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BlockListSetting;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.entity.EntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.world.GameMode;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.hit.BlockHitResult;

/* JADX INFO: compiled from: TrapBuild.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TrapBuild.class */
public class TrapBuild extends Module {
    private final SettingGroup EB;
    private final Setting<TrapBuild_bU> pe;
    private final Setting<List<Block>> sk;
    private final Setting<Set<EntityType<?>>> vA;
    private final Setting<Integer> gM;
    private int aU;
    

    

    

    public TrapBuild() {
        super(StudentAddon_o.xS, "Trap-Build", "Đặt block bẫy entity.");
        this.EB = this.settings.getDefaultGroup();
        this.pe = this.EB.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode")).description("Chế độ đặt block.")).defaultValue(TrapBuild_bU.cQ)).build());
        SettingGroup settingGroup = this.EB;
        BlockListSetting.Builder builder = (BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("blocks")).description("Danh sách block để đặt.");
        Block[] class_2248VarArr = new Block[1];
        class_2248VarArr[0] = Blocks.OBSIDIAN;
        this.sk = settingGroup.add(builder.defaultValue(class_2248VarArr).build());
        SettingGroup settingGroup2 = this.EB;
        EntityTypeListSetting.Builder builder2 = (EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) new EntityTypeListSetting.Builder().name("entities")).description("Danh sách entity để bẫy.");
        EntityType[] class_1299VarArr = new EntityType[1];
        class_1299VarArr[0] = EntityType.PLAYER;
        this.vA = settingGroup2.add(builder2.defaultValue(class_1299VarArr).build());
        this.gM = this.EB.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("delay")).description("Delay giữa mỗi lần đặt (tick).")).defaultValue(Integer.valueOf(0))).min(0).sliderMax(10).build());
        this.aU = 0;
    }

    @EventHandler
    private void uH(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null || this.mc.interactionManager == null || this.mc.interactionManager.getCurrentGameMode() == GameMode.SPECTATOR) {
            return;
        }
        if (this.aU > 0) {
            this.aU -= 1;
            return;
        }
        this.aU = ((Integer) this.gM.get()).intValue();
        int e = -1;
        int c = 0;
        while (true) {
            if (c >= 9L) {
                break;
            }
            ItemStack b = this.mc.player.getInventory().getStack(c);
            BlockItem class_1747VarMethod_7909 = b.getItem();
            if (class_1747VarMethod_7909 instanceof BlockItem) {
                BlockItem a = class_1747VarMethod_7909;
                if (((List) this.sk.get()).contains(a.getBlock())) {
                    e = c;
                    break;
                }
            }
            c++;
        }
        if (e == -1) {
            return;
        }
        int f = this.mc.player.getInventory().getSelectedSlot();
        this.mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(e));
        this.mc.world.getEntities().forEach(entity -> {
            if (entity != this.mc.player && ((Set) this.vA.get()).contains(entity.getType())) {
                List<BlockPos> c2 = uI(entity.getBlockPos());
                for (BlockPos a2 : c2) {
                    if (this.mc.world.getBlockState(a2).isAir()) {
                        uJ(a2);
                    }
                }
            }
        });
        this.mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(f));
    }

    private List<BlockPos> uI(BlockPos origin) {
        List<BlockPos> b = new ArrayList<>();
        switch (((TrapBuild_bU) this.pe.get()).ordinal()) {
            case 0:
                b.add(origin.north());
                b.add(origin.south());
                b.add(origin.east());
                b.add(origin.west());
                b.add(origin.north().up());
                b.add(origin.south().up());
                b.add(origin.east().up());
                b.add(origin.west().up());
                b.add(origin.up(2));
                break;
            case 1:
                b.add(origin);
                break;
            case 2:
                b.add(origin.add(0, 0, 0));
                b.add(origin.add(0, 1, 0));
                break;
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void uJ(BlockPos pos) {
        Direction[] class_2350VarArrValues = Direction.values();
        int length = class_2350VarArrValues.length;
        for (int i = 0; i < length; i++) {
            Direction c = class_2350VarArrValues[i];
            BlockPos a = pos.offset(c);
            if (!this.mc.world.getBlockState(a).isAir()) {
                Vec3d b = Vec3d.ofCenter(pos).add(((double) c.getOffsetX()) * 0.5d, ((double) c.getOffsetY()) * 0.5d, ((double) c.getOffsetZ()) * 0.5d);
                this.mc.getNetworkHandler().sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(b, c.getOpposite(), a, 0), 0));
                return;
            }
        }
    }
}
