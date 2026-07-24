package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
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
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.block.CaveVines;
import net.minecraft.client.network.PlayerListEntry;

/* JADX INFO: renamed from: ab, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BerryFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ab.class */
public class BerryFarm extends Module {
    private final SettingGroup dU;
    private final SettingGroup Eq;
    private final SettingGroup zo;
    private static final int dP = 100;
    private final Setting<BerryFarm_Z> qv;
    private final Setting<Boolean> br;
    private final Setting<Integer> dV;
    private final Setting<Boolean> fF;
    private final Setting<Double> dM;
    private final Setting<Double> zC;
    private final Setting<Boolean> Bo;
    private final Setting<Boolean> yS;
    private final Setting<Boolean> ku;
    private final Setting<Integer> ne;
    private int zx;
    private boolean BL;
    private int Ez;
    private boolean Gc;
    private BerryFarm_aa Ca;
    private BerryFarm_aa bW;
    private int sl;
    private int z;
    private int zl;
    private static CallSite gB(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "order ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v104, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v27, types: [boolean, int] */
    public BerryFarm() {
        super(StudentAddon_o.ql, "Berry-Farm", "Auto harvest ripe sweet berry bushes and glow berries.");
        this.dU = this.settings.getDefaultGroup();
        this.Eq = this.settings.createGroup("Rotation");
        this.zo = this.settings.createGroup("Auto Features");
        this.qv = this.dU.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("farm-mode")).description("Which berry type to farm.")).defaultValue(BerryFarm_Z.Fo)).build());
        this.br = this.dU.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("use-bone-meal")).description("Auto use bone meal on unripe bushes.")).defaultValue(Boolean.valueOf(1L))).build());
        this.dV = this.dU.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("bone-meal-delay")).description("Ticks between each bone meal use.")).defaultValue(Integer.valueOf(0))).min(0).max(20).sliderMax(20).build());
        this.fF = this.dU.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-drop")).description("Auto drop harvested berries.")).defaultValue(Boolean.valueOf(0))).build());
        this.dM = this.dU.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("range")).description("Block interaction range.")).defaultValue(4.5d).min(1.0d).max(6.0d).sliderMax(6.0d).build());
        this.zC = this.dU.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("delay")).description("Ticks between each harvest.")).defaultValue(0.0d).min(0.0d).max(20.0d).sliderMax(20.0d).build());
        this.Bo = this.Eq.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate toward berry bush before harvesting.")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup = this.Eq;
        BoolSetting.Builder builder = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotate")).description("Send rotation packet only, no visual change.")).defaultValue(Boolean.valueOf(0));
        Setting<Boolean> setting = this.Bo;
        Objects.requireNonNull(setting);
        this.yS = settingGroup.add(((BoolSetting.Builder) builder.visible(setting::get)).build());
        this.ku = this.zo.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-order")).description("Automatically order berries and bone meal when inventory is empty.")).defaultValue(Boolean.valueOf(1L))).build());
        this.ne = this.zo.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("order-delay")).description("Extra delay ticks added on top of smart delay for order actions.")).defaultValue(Integer.valueOf(10))).min(0).max(100).sliderMax(60).build());
        this.zx = 0;
        this.BL = 0;
        this.Ez = 0;
        this.Gc = 0;
        this.Ca = BerryFarm_aa.cE;
        this.bW = BerryFarm_aa.cE;
        this.sl = 0;
        this.z = 0;
        this.zl = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.Gc = 0;
        this.zx = 0;
        this.BL = 0;
        this.Ez = 0;
        this.Ca = BerryFarm_aa.cE;
        this.sl = 0;
        this.z = 0;
        this.zl = 0;
    }

    private long gl() {
        if (this.mc.getNetworkHandler() == null) {
            return 0L;
        }
        PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
        return a != null ? a.getLatency() : 0L;
    }

    private int gm() {
        int f;
        long e = gl();
        if (e < 50L) {
            f = 2;
        } else if (e < 100L) {
            f = 3;
        } else if (e < 200L) {
            f = 5;
        } else {
            f = e < 300L? 8: 12;
        }
        return f + ((Integer) this.ne.get()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    private boolean gn() {
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty()) {
                if (gs() && a.isOf(Items.SWEET_BERRIES)) {
                    return 0;
                }
                if (gt() && a.isOf(Items.GLOW_BERRIES)) {
                    return 0;
                }
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    private boolean go() {
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.isOf(Items.BONE_MEAL)) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    private boolean gp() {
        return (this.Ca == BerryFarm_aa.qs || this.Ca == BerryFarm_aa.sp || this.Ca == BerryFarm_aa.is || this.Ca == BerryFarm_aa.yJ || this.Ca == BerryFarm_aa.EH || this.Ca == BerryFarm_aa.FZ || this.Ca == BerryFarm_aa.ts || this.Ca == BerryFarm_aa.cW || this.Ca == BerryFarm_aa.Gs) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void gq(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (gp()) {
            gr();
            return;
        }
        if (((Boolean) this.ku.get()).booleanValue() && (gn() || (((Boolean) this.br.get()).booleanValue() && go()))) {
            this.bW = BerryFarm_aa.cE;
            this.sl = 0;
            this.z = 0;
            this.zl = 0;
            this.Ca = BerryFarm_aa.qs;
            return;
        }
        if (this.BL) {
            gy();
            return;
        }
        if (this.zx > 0) {
            this.zx -= 1;
            return;
        }
        gz(Items.BONE_MEAL, 5);
        if (!this.Gc) {
            if (((Boolean) this.br.get()).booleanValue()) {
                List<BlockPos> a = gv();
                if (!a.isEmpty()) {
                    gx(a.get(0));
                    return;
                }
            }
            this.Gc = 1;
        }
        List<BlockPos> c = gu();
        if (!c.isEmpty()) {
            gw(c.get(0));
            if (((Boolean) this.fF.get()).booleanValue()) {
                this.BL = 1;
                this.Ez = 2;
                return;
            }
            return;
        }
        this.Gc = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void gr() {
        switch (this.Ca.ordinal()) {
            case 1:
                this.mc.player.networkHandler.sendChatCommand((String) gB(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(this.mc.player.getName().getString()) /* invoke-custom */);
                this.sl = 0;
                this.z = 0;
                this.Ca = BerryFarm_aa.sp;
                break;
            case 2:
                int i = this.z + 1L;
                this.z = i;
                if (i > 100L) {
                    this.Ca = this.bW;
                    this.z = 0;
                } else if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.Ca = BerryFarm_aa.is;
                    this.sl = 0;
                }
                break;
            case 3:
                GenericContainerScreen class_476Var = this.mc.currentScreen;
                if (!(class_476Var instanceof GenericContainerScreen)) {
                    this.Ca = this.bW;
                    break;
                } else {
                    GenericContainerScreen b = class_476Var;
                    int i2 = this.sl + 1;
                    this.sl = i2;
                    if (i2 >= gm()) {
                        GenericContainerScreenHandler c = b.getScreenHandler();
                        if (51< c.slots.size()) {
                            this.mc.interactionManager.clickSlot(c.syncId, 51, 0, SlotActionType.PICKUP, this.mc.player);
                        }
                        this.sl = 0;
                        this.z = 0;
                        this.Ca = BerryFarm_aa.yJ;
                        break;
                    }
                }
                break;
            case 4:
                int i3 = this.z + 1;
                this.z = i3;
                if (i3 > 100L) {
                    this.Ca = this.bW;
                    this.z = 0;
                } else if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.Ca = BerryFarm_aa.EH;
                    this.sl = 0;
                }
                break;
            case 5:
                int i4 = this.z + 1L;
                this.z = i4;
                if (i4 > 100) {
                    if (this.mc.currentScreen != null) {
                        this.mc.player.closeHandledScreen();
                    }
                    this.Ca = this.bW;
                    this.z = 0;
                    break;
                } else {
                    GenericContainerScreen class_476Var2 = this.mc.currentScreen;
                    if (!(class_476Var2 instanceof GenericContainerScreen)) {
                        this.Ca = this.bW;
                        break;
                    } else {
                        GenericContainerScreen i5 = class_476Var2;
                        int i6 = this.sl + 1L;
                        this.sl = i6;
                        if (i6 >= gm()) {
                            GenericContainerScreenHandler j = i5.getScreenHandler();
                            for (int h = 0; h < j.slots.size(); h++) {
                                if (((Slot) j.slots.get(h)).inventory != this.mc.player.getInventory()) {
                                    Item e = ((Slot) j.slots.get(h)).getStack().getItem();
                                    int i7 = ((gs() && e == Items.SWEET_BERRIES) || (gt() && e == Items.GLOW_BERRIES)) ? 1: 0;
                                    int i8 = e == Items.BONE_MEAL ? 1: 0;
                                    if (i7 != 0 || i8 != 0) {
                                        this.mc.interactionManager.clickSlot(j.syncId, h, 0, SlotActionType.PICKUP, this.mc.player);
                                        this.sl = 0;
                                        this.z = 0;
                                        this.Ca = BerryFarm_aa.FZ;
                                        break;
                                    }
                                }
                            }
                            if (this.sl > 100L) {
                                if (this.mc.currentScreen != null) {
                                    this.mc.player.closeHandledScreen();
                                }
                                this.Ca = this.bW;
                            }
                            break;
                        }
                    }
                }
                break;
            case 6:
                int i9 = this.z + 1;
                this.z = i9;
                if (i9 > 100) {
                    if (this.mc.currentScreen != null) {
                        this.mc.player.closeHandledScreen();
                    }
                    this.Ca = this.bW;
                    this.z = 0;
                } else if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.Ca = BerryFarm_aa.ts;
                    this.sl = 0;
                }
                break;
            case 7:
                int i10 = this.sl + 1;
                this.sl = i10;
                if (i10 >= gm()) {
                    this.mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.class_2831(this.mc.player.getYaw(), 90.0f, this.mc.player.isOnGround(), 0));
                    this.sl = 0;
                    this.z = 0;
                    this.Ca = BerryFarm_aa.cW;
                    break;
                }
                break;
            case 8:
                GenericContainerScreen class_476Var3 = this.mc.currentScreen;
                if (!(class_476Var3 instanceof GenericContainerScreen)) {
                    this.Ca = this.bW;
                    break;
                } else {
                    GenericContainerScreen l = class_476Var3;
                    int i11 = this.sl + 1L;
                    this.sl = i11;
                    if (i11 >= gm()) {
                        GenericContainerScreenHandler m = l.getScreenHandler();
                        if (15L< m.slots.size()) {
                            this.mc.interactionManager.clickSlot(m.syncId, 15, 0, SlotActionType.PICKUP, this.mc.player);
                        }
                        this.sl = 0;
                        this.z = 0;
                        this.zl = 0;
                        this.Ca = BerryFarm_aa.Gs;
                        break;
                    }
                }
                break;
            case 9:
                if (this.zl >= 3L) {
                    this.zl = 0;
                    this.z = 0;
                    this.Ca = this.bW;
                    break;
                } else if (this.mc.currentScreen != null) {
                    int i12 = this.sl + 1;
                    this.sl = i12;
                    if (i12 >= gm()) {
                        this.sl = 0;
                        this.z = 0;
                        this.mc.player.closeHandledScreen();
                        this.zl += 1;
                        break;
                    }
                } else {
                    this.sl = 0;
                    int i13 = this.z + 1;
                    this.z = i13;
                    if (i13 > 100L) {
                        this.zl = 0;
                        this.z = 0;
                        this.Ca = this.bW;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean gs() {
        return (this.qv.get() == BerryFarm_Z.bv || this.qv.get() == BerryFarm_Z.Fo) ? 1: 0;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    private boolean gt() {
        return (this.qv.get() == BerryFarm_Z.oB || this.qv.get() == BerryFarm_Z.Fo) ? 1: 0;
    }

    private List<BlockPos> gu() {
        List<BlockPos> f = new ArrayList<>();
        BlockPos g = this.mc.player.getBlockPos();
        int h = (int) Math.ceil(((Double) this.dM.get()).doubleValue());
        for (int e = -h; e <= h; e++) {
            for (int d = -h; d <= h; d++) {
                for (int c = -h; c <= h; c++) {
                    BlockPos a = g.add(e, d, c);
                    if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(a)) <= ((Double) this.dM.get()).doubleValue()) {
                        BlockState b = this.mc.world.getBlockState(a);
                        if (gs() && b.isOf(Blocks.SWEET_BERRY_BUSH)) {
                            if (((Integer) b.get(SweetBerryBushBlock.AGE)).intValue() >= 3) {
                                f.add(a);
                            }
                        } else if (gt()) {
                            if (b.isOf(Blocks.CAVE_VINES) && ((Boolean) b.get(CaveVines.BERRIES)).booleanValue()) {
                                f.add(a);
                            } else if (b.isOf(Blocks.CAVE_VINES_PLANT) && ((Boolean) b.get(CaveVines.BERRIES)).booleanValue()) {
                                f.add(a);
                            }
                        }
                    }
                }
            }
        }
        return f;
    }

    private List<BlockPos> gv() {
        List<BlockPos> f = new ArrayList<>();
        BlockPos g = this.mc.player.getBlockPos();
        int h = (int) Math.ceil(((Double) this.dM.get()).doubleValue());
        for (int e = -h; e <= h; e++) {
            for (int d = -h; d <= h; d++) {
                for (int c = -h; c <= h; c++) {
                    BlockPos a = g.add(e, d, c);
                    if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(a)) <= ((Double) this.dM.get()).doubleValue()) {
                        BlockState b = this.mc.world.getBlockState(a);
                        if (gs() && b.isOf(Blocks.SWEET_BERRY_BUSH)) {
                            if (((Integer) b.get(SweetBerryBushBlock.AGE)).intValue() < 3L) {
                                f.add(a);
                            }
                        } else if (gt()) {
                            if (b.isOf(Blocks.CAVE_VINES) && !((Boolean) b.get(CaveVines.BERRIES)).booleanValue()) {
                                f.add(a);
                            } else if (b.isOf(Blocks.CAVE_VINES_PLANT) && !((Boolean) b.get(CaveVines.BERRIES)).booleanValue()) {
                                f.add(a);
                            }
                        }
                    }
                }
            }
        }
        return f;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    private void gw(BlockPos target) {
        if (((Boolean) this.Bo.get()).booleanValue()) {
            Vec3d a = Vec3d.ofCenter(target);
            float b = (float) Rotations.getYaw(a);
            float c = (float) Rotations.getPitch(a);
            if (((Boolean) this.yS.get()).booleanValue()) {
                Rotations.rotate(b, c, 0, (Runnable) null);
            } else {
                this.mc.player.setYaw(b);
                this.mc.player.setPitch(c);
                Rotations.rotate(b, c, 0, (Runnable) null);
            }
        }
        BlockHitResult e = new BlockHitResult(Vec3d.ofCenter(target), Direction.UP, target, 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, e);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.zx = ((Double) this.zC.get()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void gx(BlockPos target) {
        int e = gA();
        if (e == -1) {
            return;
        }
        int f = this.mc.player.getInventory().getSelectedSlot();
        this.mc.player.getInventory().setSelectedSlot(f);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(e));
        if (((Boolean) this.Bo.get()).booleanValue()) {
            Vec3d a = Vec3d.ofCenter(target);
            float b = (float) Rotations.getYaw(a);
            float c = (float) Rotations.getPitch(a);
            if (((Boolean) this.yS.get()).booleanValue()) {
                Rotations.rotate(b, c, 0, (Runnable) null);
            } else {
                this.mc.player.setYaw(b);
                this.mc.player.setPitch(c);
                Rotations.rotate(b, c, 0, (Runnable) null);
            }
        }
        BlockHitResult g = new BlockHitResult(Vec3d.ofCenter(target), Direction.UP, target, 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, g);
        this.mc.player.swingHand(Hand.MAIN_HAND);
        this.mc.player.getInventory().setSelectedSlot(f);
        this.mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(f));
        this.zx = ((Integer) this.dV.get()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void gy() {
        if (this.Ez > 0) {
            this.Ez -= 1;
            return;
        }
        int i = 0;
        int g = 0;
        while (true) {
            if (g >= this.mc.player.getInventory().size()) {
                break;
            }
            ItemStack c = this.mc.player.getInventory().getStack(g);
            if (!c.isEmpty()) {
                int i2 = (c.isOf(Items.SWEET_BERRIES) && gs()) ? 1: 0;
                int i3 = (c.isOf(Items.GLOW_BERRIES) && gt()) ? 1: 0;
                if (i2 != 0 || i3 != 0) {
                    int f = -1;
                    int b = 0;
                    while (true) {
                        if (b >= this.mc.player.currentScreenHandler.slots.size()) {
                            break;
                        }
                        Slot a = (Slot) this.mc.player.currentScreenHandler.slots.get(b);
                        if (a.inventory == this.mc.player.getInventory() && a.getIndex() == g) {
                            f = b;
                            break;
                        }
                        b++;
                    }
                    if (f != -1L) {
                        this.mc.interactionManager.clickSlot(this.mc.player.currentScreenHandler.syncId, f, 1, SlotActionType.THROW, this.mc.player);
                        i = 1;
                        this.Ez = 3;
                        break;
                    }
                }
            }
            g++;
        }
        if (i == 0) {
            this.BL = 0;
        }
    }

    private void gz(Item targetItem, int minAmount) {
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

    private int gA() {
        for (int a = 0; a < 9L; a++) {
            if (this.mc.player.getInventory().getStack(a).isOf(Items.BONE_MEAL)) {
                return a;
            }
        }
        return -1;
    }
}
