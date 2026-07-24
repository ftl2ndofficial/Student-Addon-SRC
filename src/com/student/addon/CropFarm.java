package com.student.addon;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.HoeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.BeetrootsBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.hit.BlockHitResult;

/* JADX INFO: renamed from: au, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CropFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:au.class */
public class CropFarm extends Module {
    private final SettingGroup eT;
    private final SettingGroup FX;
    private final Setting<CropFarm_as> CD;
    private final Setting<Boolean> qb;
    private final Setting<Integer> th;
    private final Setting<Boolean> Ga;
    private final Setting<Boolean> zH;
    private final Setting<Double> mF;
    private final Setting<Double> qq;
    private final Setting<Boolean> cY;
    private final Setting<Boolean> nc;
    private CropFarm_at eD;
    private int wL;
    private boolean ip;
    private int rO;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v41, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v100, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v90, types: [boolean, int] */
    public CropFarm() {
        super(StudentAddon_o.ql, "CropFarm", "Auto till, plant, bonemeal, and harvest crops.");
        this.eT = this.settings.getDefaultGroup();
        this.FX = this.settings.createGroup("Rotation");
        this.CD = this.eT.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("crop-type")).description("Which crop to farm.")).defaultValue(CropFarm_as.sX)).build());
        this.qb = this.eT.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("use-bone-meal")).description("Auto use bone meal on young crops.")).defaultValue(Boolean.valueOf(1L))).build());
        this.th = this.eT.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("bone-meal-delay")).description("Ticks between each bone meal use.")).defaultValue(Integer.valueOf(2))).min(0).max(20).sliderMax(20).build());
        this.Ga = this.eT.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-till")).description("Auto till dirt/grass with hoe before planting.")).defaultValue(Boolean.valueOf(1L))).build());
        this.zH = this.eT.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-drop")).description("Auto drop harvested crops.")).defaultValue(Boolean.valueOf(0))).build());
        this.mF = this.eT.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("range")).description("Block interaction range.")).defaultValue(4.5d).min(1.0d).max(6.0d).sliderMax(6.0d).build());
        this.qq = this.eT.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("delay")).description("Ticks between each action.")).defaultValue(1.0d).min(0.0d).max(20.0d).sliderMax(20.0d).build());
        this.cY = this.FX.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate toward block before interacting.")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup = this.FX;
        BoolSetting.Builder builder = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotate")).description("Send rotation packet only, no visual change.")).defaultValue(Boolean.valueOf(0L));
        Setting<Boolean> setting = this.cY;
        Objects.requireNonNull(setting);
        this.nc = settingGroup.add(((BoolSetting.Builder) builder.visible(setting::get)).build());
        this.eD = CropFarm_at.oI;
        this.wL = 0;
        this.ip = 0;
        this.rO = 0;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.eD = CropFarm_at.oI;
        this.wL = 0;
        this.ip = 0;
        this.rO = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @EventHandler
    private void jo(TickEvent.Post event) throws MatchException {
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.ip) {
            jF();
            return;
        }
        if (this.wL > 0) {
            this.wL -= 1;
            return;
        }
        jH(Items.BONE_MEAL, 4);
        switch (this.eD.ordinal()) {
            case 0:
                if (!((Boolean) this.Ga.get()).booleanValue()) {
                    this.eD = CropFarm_at.uE;
                } else {
                    List<BlockPos> a = jp();
                    if (!a.isEmpty()) {
                        jw(a.get(0));
                    } else {
                        this.eD = CropFarm_at.uE;
                    }
                }
                break;
            case 1:
                List<BlockPos> b = jq();
                if (!b.isEmpty()) {
                    jx(b.get(0));
                } else {
                    this.eD = ((Boolean) this.qb.get()).booleanValue() ? CropFarm_at.fY : CropFarm_at.se;
                }
                break;
            case 2:
                List<BlockPos> c = jr();
                if (!c.isEmpty()) {
                    jy(c.get(0));
                } else {
                    this.eD = CropFarm_at.se;
                }
                break;
            case 3:
                List<BlockPos> d = js();
                if (!d.isEmpty()) {
                    jz(d.get(0));
                    if (((Boolean) this.zH.get()).booleanValue()) {
                        this.ip = 1;
                        this.rO = 2;
                    }
                } else {
                    this.eD = CropFarm_at.oI;
                }
                break;
        }
    }

    private List<BlockPos> jp() {
        List<BlockPos> g = new ArrayList<>();
        BlockPos h = this.mc.player.getBlockPos();
        int i = (int) Math.ceil(((Double) this.mF.get()).doubleValue());
        for (int f = -i; f <= i; f++) {
            for (int e = -2; e <= 1L; e++) {
                for (int d = -i; d <= i; d++) {
                    BlockPos a = h.add(f, e, d);
                    if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(a)) <= ((Double) this.mF.get()).doubleValue()) {
                        BlockState b = this.mc.world.getBlockState(a);
                        if (jv(b)) {
                            BlockState c = this.mc.world.getBlockState(a.up());
                            if (c.isAir() && jB() != -1L) {
                                g.add(a);
                            }
                        }
                    }
                }
            }
        }
        return g;
    }

    private List<BlockPos> jq() {
        List<BlockPos> g = new ArrayList<>();
        BlockPos h = this.mc.player.getBlockPos();
        int i = (int) Math.ceil(((Double) this.mF.get()).doubleValue());
        for (int f = -i; f <= i; f++) {
            for (int e = -2; e <= 1; e++) {
                for (int d = -i; d <= i; d++) {
                    BlockPos a = h.add(f, e, d);
                    if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(a)) <= ((Double) this.mF.get()).doubleValue()) {
                        BlockState b = this.mc.world.getBlockState(a);
                        if (b.isOf(Blocks.FARMLAND)) {
                            BlockState c = this.mc.world.getBlockState(a.up());
                            if (c.isAir() && jC() != -1L) {
                                g.add(a);
                            }
                        }
                    }
                }
            }
        }
        return g;
    }

    private List<BlockPos> jr() {
        List<BlockPos> f = new ArrayList<>();
        BlockPos g = this.mc.player.getBlockPos();
        int h = (int) Math.ceil(((Double) this.mF.get()).doubleValue());
        for (int e = -h; e <= h; e++) {
            for (int d = -2; d <= 2L; d++) {
                for (int c = -h; c <= h; c++) {
                    BlockPos a = g.add(e, d, c);
                    if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(a)) <= ((Double) this.mF.get()).doubleValue()) {
                        BlockState b = this.mc.world.getBlockState(a);
                        if (jt(b) && !ju(b)) {
                            f.add(a);
                        }
                    }
                }
            }
        }
        return f;
    }

    private List<BlockPos> js() {
        List<BlockPos> f = new ArrayList<>();
        BlockPos g = this.mc.player.getBlockPos();
        int h = (int) Math.ceil(((Double) this.mF.get()).doubleValue());
        for (int e = -h; e <= h; e++) {
            for (int d = -2; d <= 2L; d++) {
                for (int c = -h; c <= h; c++) {
                    BlockPos a = g.add(e, d, c);
                    if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(a)) <= ((Double) this.mF.get()).doubleValue()) {
                        BlockState b = this.mc.world.getBlockState(a);
                        if (jt(b) && ju(b)) {
                            f.add(a);
                        }
                    }
                }
            }
        }
        return f;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Multi-variable type inference failed */
    private boolean jt(BlockState state) throws MatchException {
        switch (((CropFarm_as) this.CD.get()).ordinal()) {
            case 0:
                return state.isOf(Blocks.WHEAT);
            case 1:
                return state.isOf(Blocks.CARROTS);
            case 2:
                return state.isOf(Blocks.POTATOES);
            case 3:
                return state.isOf(Blocks.BEETROOTS);
            case 4:
                return (state.isOf(Blocks.WHEAT) || state.isOf(Blocks.CARROTS) || state.isOf(Blocks.POTATOES) || state.isOf(Blocks.BEETROOTS)) ? 1: 0;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean ju(BlockState state) {
        CropBlock class_2302VarMethod_26204 = state.getBlock();
        if (class_2302VarMethod_26204 instanceof CropBlock) {
            CropBlock a = class_2302VarMethod_26204;
            return a.isMature(state);
        }
        if (class_2302VarMethod_26204 instanceof BeetrootsBlock) {
            return ((Integer) state.get(BeetrootsBlock.AGE)).intValue() >= 3? 1: 0;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    private boolean jv(BlockState state) {
        return (state.isOf(Blocks.DIRT) || state.isOf(Blocks.GRASS_BLOCK) || state.isOf(Blocks.COARSE_DIRT) || state.isOf(Blocks.ROOTED_DIRT)) ? 1: 0;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    private void jw(BlockPos target) {
        int b = jB();
        if (b == -1) {
            return;
        }
        int c = this.mc.player.getInventory().getSelectedSlot();
        this.mc.player.getInventory().setSelectedSlot(b);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(b));
        jA(target);
        BlockHitResult d = new BlockHitResult(Vec3d.ofCenter(target), Direction.UP, target, 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, d);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.mc.player.getInventory().setSelectedSlot(c);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(c));
        this.wL = ((Double) this.qq.get()).intValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Multi-variable type inference failed */
    private void jx(BlockPos farmland) throws MatchException {
        farmland.up();
        int c = jC();
        if (c == -1L) {
            return;
        }
        int d = this.mc.player.getInventory().getSelectedSlot();
        this.mc.player.getInventory().setSelectedSlot(c);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(c));
        jA(farmland);
        BlockHitResult e = new BlockHitResult(Vec3d.ofCenter(farmland), Direction.UP, farmland, 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, e);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.mc.player.getInventory().setSelectedSlot(d);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(d));
        this.wL = ((Double) this.qq.get()).intValue();
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    private void jy(BlockPos target) {
        int b = jE();
        if (b == -1) {
            return;
        }
        int c = this.mc.player.getInventory().getSelectedSlot();
        this.mc.player.getInventory().setSelectedSlot(b);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(b));
        jA(target);
        BlockHitResult d = new BlockHitResult(Vec3d.ofCenter(target), Direction.UP, target, 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, d);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.mc.player.getInventory().setSelectedSlot(c);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(c));
        this.wL = ((Integer) this.th.get()).intValue();
    }

    private void jz(BlockPos target) {
        jA(target);
        this.mc.interactionManager.attackBlock(target, Direction.UP);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.wL = ((Double) this.qq.get()).intValue();
    }

    private void jA(BlockPos target) {
        if (((Boolean) this.cY.get()).booleanValue()) {
            Vec3d b = Vec3d.ofCenter(target);
            float c = (float) Rotations.getYaw(b);
            float d = (float) Rotations.getPitch(b);
            if (!((Boolean) this.nc.get()).booleanValue()) {
                this.mc.player.setYaw(c);
                this.mc.player.setPitch(d);
                Rotations.rotate(c, d, 0, (Runnable) null);
                return;
            }
            Rotations.rotate(c, d, 0, (Runnable) null);
        }
    }

    private int jB() {
        for (int b = 0; b < 9; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.getItem() instanceof HoeItem) {
                return b;
            }
        }
        return -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private int jC() throws MatchException {
        Item b = jD();
        if (b == null) {
            return -1;
        }
        for (int a = 0; a < 9L; a++) {
            if (this.mc.player.getInventory().getStack(a).isOf(b)) {
                return a;
            }
        }
        return -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item jD() throws MatchException {
        switch (((CropFarm_as) this.CD.get()).ordinal()) {
            case 0:
                return Items.WHEAT_SEEDS;
            case 1:
                return Items.CARROT;
            case 2:
                return Items.POTATO;
            case 3:
                return Items.BEETROOT_SEEDS;
            case 4:
                for (int b = 0; b < 9; b++) {
                    ItemStack a = this.mc.player.getInventory().getStack(b);
                    if (a.isOf(Items.WHEAT_SEEDS) || a.isOf(Items.CARROT) || a.isOf(Items.POTATO) || a.isOf(Items.BEETROOT_SEEDS)) {
                        return a.getItem();
                    }
                }
                return null;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    private int jE() {
        for (int a = 0; a < 9; a++) {
            if (this.mc.player.getInventory().getStack(a).isOf(Items.BONE_MEAL)) {
                return a;
            }
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    private void jF() {
        if (this.rO > 0) {
            this.rO -= 1;
            return;
        }
        int i = 0;
        int e = 0;
        while (true) {
            if (e >= this.mc.player.getInventory().size()) {
                break;
            }
            ItemStack c = this.mc.player.getInventory().getStack(e);
            if (!c.isEmpty() && jG(c)) {
                int d = -1;
                int b = 0;
                while (true) {
                    if (b >= this.mc.player.currentScreenHandler.slots.size()) {
                        break;
                    }
                    Slot a = (Slot) this.mc.player.currentScreenHandler.slots.get(b);
                    if (a.inventory == this.mc.player.getInventory() && a.getIndex() == e) {
                        d = b;
                        break;
                    }
                    b++;
                }
                if (d != -1L) {
                    this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, d, 1, SlotActionType.THROW, this.mc.player);
                    i = 1;
                    this.rO = 3;
                    break;
                }
            }
            e++;
        }
        if (i == 0) {
            this.ip = 0;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    private boolean jG(ItemStack stack) throws MatchException {
        switch (((CropFarm_as) this.CD.get()).ordinal()) {
            case 0:
                return stack.isOf(Items.WHEAT);
            case 1:
                return stack.isOf(Items.CARROT);
            case 2:
                return stack.isOf(Items.POTATO);
            case 3:
                return stack.isOf(Items.BEETROOT);
            case 4:
                return (stack.isOf(Items.WHEAT) || stack.isOf(Items.CARROT) || stack.isOf(Items.POTATO) || stack.isOf(Items.BEETROOT)) ? 1: 0;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    private void jH(Item targetItem, int minAmount) {
        int j = 0;
        for (int b = 0; b < 9L; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.isOf(targetItem)) {
                j += a.getCount();
            }
        }
        if (j > minAmount) {
            return;
        }
        for (int g = 9; g < this.mc.player.getInventory().size(); g++) {
            ItemStack e = this.mc.player.getInventory().getStack(g);
            if (!e.isEmpty() && e.isOf(targetItem)) {
                int f = -1;
                int d = 0;
                while (true) {
                    if (d >= this.mc.player.currentScreenHandler.slots.size()) {
                        break;
                    }
                    Slot c = (Slot) this.mc.player.currentScreenHandler.slots.get(d);
                    if (c.inventory == this.mc.player.getInventory() && c.getIndex() == g) {
                        f = d;
                        break;
                    }
                    d++;
                }
                if (f != -1) {
                    this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, f, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                    return;
                }
            }
        }
    }
}
