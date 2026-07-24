package com.student.addon;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.block.TallPlantBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.FlowerBlock;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.TallFlowerBlock;
import net.minecraft.block.ShortPlantBlock;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.hit.BlockHitResult;

/* JADX INFO: compiled from: GrassBoneMealFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:GrassBoneMealFarm.class */
public class GrassBoneMealFarm extends Module {
    private final SettingGroup lT;
    private final SettingGroup sV;
    private final SettingGroup sW;
    private final Setting<Integer> CN;
    private final Setting<Integer> qY;
    private final Setting<Double> up;
    private final Setting<Integer> lw;
    private final Setting<Boolean> vw;
    private final Setting<List<Item>> lj;
    private final Setting<Boolean> mh;
    private final Setting<Boolean> FQ;
    private GrassBoneMealFarm_aO S;
    private int ac;
    private int EW;
    private boolean vi;
    private int oG;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v120, types: [boolean, int] */
    public GrassBoneMealFarm() {
        super(StudentAddon_o.ql, "GrassBoneMealFarm", "Bone meal grass blocks to grow plants then harvest them.");
        this.lT = this.settings.getDefaultGroup();
        this.sV = this.settings.createGroup("Drop List");
        this.sW = this.settings.createGroup("Rotation");
        this.CN = this.lT.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("bone-meal-delay")).description("Ticks between each bone meal use.")).defaultValue(Integer.valueOf(0))).min(0).max(20).sliderMax(20).build());
        this.qY = this.lT.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("harvest-delay")).description("Ticks between each block break.")).defaultValue(Integer.valueOf(0))).min(0).max(20).sliderMax(20).build());
        this.up = this.lT.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("range")).description("Block interaction range.")).defaultValue(4.5d).min(1.0d).max(6.0d).sliderMax(6.0d).build());
        this.lw = this.lT.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("bone-meal-count")).description("How many times to bone meal before harvesting.")).defaultValue(Integer.valueOf(3))).min(1).max(10).sliderMax(10).build());
        this.vw = this.sV.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-drop")).description("Auto drop items in drop list.")).defaultValue(Boolean.valueOf(0))).build());
        SettingGroup settingGroup = this.sV;
        ItemListSetting.Builder builder = (ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("drop-items")).description("Items to auto drop after harvesting.");
        Item[] class_1792VarArr = new Item[13];
        class_1792VarArr[0] = Items.WHEAT_SEEDS;
        class_1792VarArr[1] = Items.SHORT_GRASS;
        class_1792VarArr[2] = Items.TALL_GRASS;
        class_1792VarArr[3] = Items.POPPY;
        class_1792VarArr[4] = Items.DANDELION;
        class_1792VarArr[5] = Items.CORNFLOWER;
        class_1792VarArr[6] = Items.OXEYE_DAISY;
        class_1792VarArr[7] = Items.AZURE_BLUET;
        class_1792VarArr[8] = Items.ALLIUM;
        class_1792VarArr[9] = Items.ORANGE_TULIP;
        class_1792VarArr[10] = Items.RED_TULIP;
        class_1792VarArr[11] = Items.WHITE_TULIP;
        class_1792VarArr[12] = Items.PINK_TULIP;
        this.lj = settingGroup.add(((ItemListSetting.Builder) builder.defaultValue(List.of((Object[]) class_1792VarArr))).build());
        this.mh = this.sW.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate toward block before interacting.")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup2 = this.sW;
        BoolSetting.Builder builder2 = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotate")).description("Send rotation packet only, no visual change.")).defaultValue(Boolean.valueOf(0L));
        Setting<Boolean> setting = this.mh;
        Objects.requireNonNull(setting);
        this.FQ = settingGroup2.add(((BoolSetting.Builder) builder2.visible(setting::get)).build());
        this.S = GrassBoneMealFarm_aO.E;
        this.ac = 0;
        this.EW = 0;
        this.vi = 0;
        this.oG = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.S = GrassBoneMealFarm_aO.E;
        this.ac = 0;
        this.EW = 0;
        this.vi = 0;
        this.oG = 0;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    @EventHandler
    private void mx(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.vi) {
            mE();
            return;
        }
        if (this.ac > 0) {
            this.ac -= 1;
            return;
        }
        mG(Items.BONE_MEAL, 4);
        switch (this.AutoSex.ordinal()) {
            case 0:
                if (this.EW >= ((Integer) this.lw.get()).intValue()) {
                    this.S = GrassBoneMealFarm_aO.yv;
                    this.EW = 0;
                    break;
                } else {
                    BlockPos a = my();
                    if (a != null) {
                        mB(a);
                        this.EW += 1;
                        break;
                    }
                }
                break;
            case 1:
                List<BlockPos> b = mz();
                if (!b.isEmpty()) {
                    mC(b.get(0));
                    if (((Boolean) this.vw.get()).booleanValue()) {
                        this.vi = 1;
                        this.oG = 2;
                    }
                } else {
                    this.S = GrassBoneMealFarm_aO.E;
                    this.EW = 0;
                }
                break;
        }
    }

    private BlockPos my() {
        BlockPos h = this.mc.player.getBlockPos();
        for (int c = 0; c >= -2L; c--) {
            BlockPos a = h.add(0, c, 0);
            BlockState b = this.mc.world.getBlockState(a);
            if (b.isOf(Blocks.GRASS_BLOCK)) {
                return a;
            }
        }
        int i = (int) Math.ceil(((Double) this.up.get()).doubleValue());
        for (int g = -i; g <= i; g++) {
            for (int f = -2; f <= 0; f++) {
                for (int e = -i; e <= i; e++) {
                    BlockPos d = h.add(g, f, e);
                    if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(d)) <= ((Double) this.up.get()).doubleValue() && this.mc.world.getBlockState(d).isOf(Blocks.GRASS_BLOCK)) {
                        return d;
                    }
                }
            }
        }
        return null;
    }

    private List<BlockPos> mz() {
        List<BlockPos> f = new ArrayList<>();
        BlockPos g = this.mc.player.getBlockPos();
        int h = (int) Math.ceil(((Double) this.up.get()).doubleValue());
        for (int e = -h; e <= h; e++) {
            for (int d = -1; d <= 2L; d++) {
                for (int c = -h; c <= h; c++) {
                    BlockPos a = g.add(e, d, c);
                    if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(a)) <= ((Double) this.up.get()).doubleValue()) {
                        BlockState b = this.mc.world.getBlockState(a);
                        if (mA(b)) {
                            f.add(a);
                        }
                    }
                }
            }
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [boolean, int] */
    private boolean mA(BlockState state) {
        Block b = state.getBlock();
        return ((b instanceof FlowerBlock) || (b instanceof TallFlowerBlock) || (b instanceof TallPlantBlock) || (b instanceof ShortPlantBlock) || state.isOf(Blocks.SHORT_GRASS) || state.isOf(Blocks.TALL_GRASS) || state.isOf(Blocks.FERN) || state.isOf(Blocks.LARGE_FERN)) ? 1: 0;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    private void mB(BlockPos target) {
        int b = mF();
        if (b == -1) {
            return;
        }
        int c = this.mc.player.getInventory().getSelectedSlot();
        this.mc.player.getInventory().setSelectedSlot(b);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(b));
        mD(target);
        BlockHitResult d = new BlockHitResult(Vec3d.ofCenter(target), Direction.UP, target, 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, d);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.mc.player.getInventory().setSelectedSlot(c);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(c));
        this.ac = ((Integer) this.CN.get()).intValue();
    }

    private void mC(BlockPos target) {
        mD(target);
        this.mc.interactionManager.attackBlock(target, Direction.UP);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.ac = ((Integer) this.qY.get()).intValue();
    }

    private void mD(BlockPos target) {
        if (((Boolean) this.mh.get()).booleanValue()) {
            Vec3d b = Vec3d.ofCenter(target);
            float c = (float) Rotations.getYaw(b);
            float d = (float) Rotations.getPitch(b);
            if (!((Boolean) this.FQ.get()).booleanValue()) {
                this.mc.player.setYaw(c);
                this.mc.player.setPitch(d);
                Rotations.rotate(c, d, 0, (Runnable) null);
                return;
            }
            Rotations.rotate(c, d, 0, (Runnable) null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    private void mE() {
        if (this.oG > 0) {
            this.oG -= 1;
            return;
        }
        int i = 0;
        int e = 0;
        while (true) {
            if (e >= this.mc.player.getInventory().size()) {
                break;
            }
            ItemStack c = this.mc.player.getInventory().getStack(e);
            if (!c.isEmpty() && ((List) this.lj.get()).contains(c.getItem())) {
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
                    this.oG = 2;
                    break;
                }
            }
            e++;
        }
        if (i == 0) {
            this.vi = 0;
        }
    }

    private int mF() {
        for (int a = 0; a < 9; a++) {
            if (this.mc.player.getInventory().getStack(a).isOf(Items.BONE_MEAL)) {
                return a;
            }
        }
        return -1;
    }

    private void mG(Item targetItem, int minAmount) {
        int j = 0;
        for (int b = 0; b < 9; b++) {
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
