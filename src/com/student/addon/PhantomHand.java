package com.student.addon;

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.meteor.MouseClickEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BlockListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.input.KeyAction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.util.hit.BlockHitResult;

/* JADX INFO: renamed from: bg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PhantomHand.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bg.class */
public class PhantomHand extends Module {
    private final SettingGroup mt;
    private final Setting<List<Block>> zG;
    private final Set<BlockPos> AS;
    private BlockPos iD;
    private boolean pL;
    private boolean id;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public PhantomHand() {
        super(StudentAddon_o.ql, "Phantom-Hand", "Mines or interacts with selected blocks through walls.");
        this.mt = this.settings.getDefaultGroup();
        this.zG = this.mt.add(((BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("blocks")).description("Blocks to mine or interact with through walls.")).build());
        this.AS = new ObjectOpenHashSet();
        this.iD = null;
        this.pL = 0;
        this.id = 0;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void onDeactivate() {
        if (this.iD != null) {
            this.mc.interactionManager.cancelBlockBreaking();
        }
        this.iD = null;
        this.pL = 0;
        this.id = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    @EventHandler
    private void pB(MouseClickEvent mouseClickEvent) {
        if (this.mc.player == null || this.mc.world == null || this.mc.interactionManager == null) {
            return;
        }
        boolean zMethod_1433 = this.mc.options.attackKey.matchesMouse(mouseClickEvent.click);
        boolean zMethod_14332 = this.mc.options.useKey.matchesMouse(mouseClickEvent.click);
        if ((zMethod_1433 || zMethod_14332) && this.mc.currentScreen == null) {
            if (zMethod_1433 && this.mc.player.isSneaking() && pF() != null) {
                this.pL = mouseClickEvent.action != KeyAction.Release ? 1: 0;
                if (!this.pL) {
                    this.mc.interactionManager.cancelBlockBreaking();
                    this.iD = null;
                }
                mouseClickEvent.cancel();
            }
            if (zMethod_14332 && mouseClickEvent.action == KeyAction.Press) {
                if (pF() != null) {
                    this.id = 1;
                    pE();
                    mouseClickEvent.cancel();
                    return;
                }
                this.id = 0;
                return;
            }
            if (zMethod_14332 && mouseClickEvent.action == KeyAction.Release) {
                this.id = 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void pC(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null || this.mc.interactionManager == null) {
            return;
        }
        if (!this.pL || !this.mc.player.isSneaking()) {
            if (this.pL && !this.mc.player.isSneaking()) {
                this.pL = 0;
                this.mc.interactionManager.cancelBlockBreaking();
                this.iD = null;
                return;
            }
            return;
        }
        pD();
    }

    private void pD() {
        if (this.iD != null) {
            BlockState b = this.mc.world.getBlockState(this.iD);
            if (b.isAir() || !((List) this.zG.get()).contains(b.getBlock())) {
                this.mc.interactionManager.cancelBlockBreaking();
                this.iD = null;
            } else {
                Direction a = pG(this.iD);
                this.mc.interactionManager.updateBlockBreakingProgress(this.iD, a);
                this.mc.player.swingHand(Hand.MAIN_HAND);
                return;
            }
        }
        BlockPos c = pF();
        if (c == null) {
            return;
        }
        this.iD = c;
        Direction d = pG(this.iD);
        this.mc.interactionManager.attackBlock(this.iD, d);
        this.mc.interactionManager.updateBlockBreakingProgress(this.iD, d);
        this.mc.player.swingHand(Hand.MAIN_HAND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void pE() {
        BlockPos a = pF();
        if (a == null) {
            return;
        }
        BlockState b = this.mc.world.getBlockState(a);
        if (((List) this.zG.get()).contains(b.getBlock())) {
            Direction c = pG(a);
            this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(new Vec3d(((double) a.getX()) + 0.5d, ((double) a.getY()) + 0.5d, ((double) a.getZ()) + 0.5d), c, a, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BlockPos pF() {
        Vec3d d = new Vec3d(0.0d, 0.0d, 0.1d).rotateX(-((float) Math.toRadians(this.mc.player.getPitch()))).rotateY(-((float) Math.toRadians(this.mc.player.getYaw())));
        this.AS.clear();
        for (int c = 1; c < this.mc.player.getBlockInteractionRange() * 10.0d; c++) {
            BlockPos a = BlockPos.ofFloored(this.mc.player.getCameraPosVec(this.mc.getRenderTickCounter().getTickProgress(1)).add(d.multiply(c)));
            if (!this.AS.contains(a)) {
                this.AS.add(a);
                BlockState b = this.mc.world.getBlockState(a);
                if (!b.isAir() && ((List) this.zG.get()).contains(b.getBlock())) {
                    return a;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Direction pG(BlockPos pos) {
        Vec3d b = this.mc.player.getCameraPosVec(this.mc.getRenderTickCounter().getTickProgress(1));
        Vec3d c = new Vec3d(((double) pos.getX()) + 0.5d, ((double) pos.getY()) + 0.5d, ((double) pos.getZ()) + 0.5d);
        Vec3d d = b.subtract(c);
        double e = Math.abs(d.x);
        double f = Math.abs(d.y);
        double g = Math.abs(d.z);
        return (e <= f || e <= g) ? (f <= e || f <= g) ? d.z > 0.0d ? Direction.SOUTH : Direction.NORTH : d.y > 0.0d ? Direction.UP : Direction.DOWN : d.x > 0.0d ? Direction.EAST : Direction.WEST;
    }
}
