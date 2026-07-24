package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.meteorclient.utils.world.BlockUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.util.Hand;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.HoeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.block.CocoaBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.PlayerListEntry;

/* JADX INFO: renamed from: ao, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CocoaFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ao.class */
public class CocoaFarm extends Module {
    private final SettingGroup Ff;
    private final SettingGroup iI;
    private final SettingGroup dv;
    private static final int lR = 1;
    private static final int kG = 0;
    private static final double lh = 2.0d;
    private static final int vy = 3;
    private static final double Cv = 1.2d;
    private static final double dY = 12.0d;
    private static final int fv = 100;
    private final Setting<Integer> qV;
    private final Setting<Integer> bg;
    private final Setting<Boolean> qB;
    private final Setting<Boolean> iE;
    private final Setting<Boolean> lE;
    private final Setting<Integer> Gm;
    private final Setting<Boolean> xm;
    private final Setting<Boolean> yk;
    private final Setting<Integer> mO;
    private final Setting<Boolean> wo;
    private final Setting<Integer> su;
    private final List<CocoaFarm_am> hw;
    private int Eu;
    private CocoaFarm_an lC;
    private boolean ve;
    private int nv;
    private int df;
    private boolean ks;
    private boolean bf;
    private int CL;
    private int cn;
    private long lf;
    private int zn;
    private int dO;
    private boolean xZ;
    private int AU;
    private CocoaFarm_an yx;
    private int BI;
    private int DY;
    private int st;
    private long pu;
    private CocoaFarm_an by;
    private int vI;
    private final Random CT;
    private static CallSite iL(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "order ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite iM(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Found ";
        objArr[1] = " cocoa slots.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite iN(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Found ";
        objArr[1] = " cocoa slots.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite iO(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Slot ";
        objArr[1] = "/";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite iP(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Refreshed: ";
        objArr[1] = " slots.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite iQ(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Hoe repaired to ";
        objArr[1] = " durability.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite iR(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = " [";
        objArr[1] = "/";
        objArr[2] = " slots]";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v61, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v82, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v75, types: [boolean, int] */
    public CocoaFarm() {
        super(StudentAddon_o.ql, "Cocoa-Farm", "Automatically plants and harvests cocoa pods on jungle logs.");
        this.Ff = this.settings.getDefaultGroup();
        this.iI = this.settings.createGroup("Auto Features");
        this.dv = this.settings.createGroup("Stuck Detection");
        this.qV = this.Ff.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("repair-target-durability")).description("Repair hoe until durability remaining reaches this value.")).defaultValue(Integer.valueOf(200))).min(1).max(5000).sliderMax(2500).build());
        this.bg = this.Ff.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("hoe-repair-threshold")).description("Durability remaining before throwing XP bottle to repair hoe.")).defaultValue(Integer.valueOf(10))).min(1).max(2500).sliderMax(2500).build());
        this.qB = this.Ff.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate to look at blocks when interacting.")).defaultValue(Boolean.valueOf(1))).build());
        this.iE = this.Ff.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("client-look")).description("Also rotate the client camera (visual).")).defaultValue(Boolean.valueOf(0))).build());
        this.lE = this.Ff.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("use-bone-meal")).description("Use bone meal to instantly grow cocoa pods.")).defaultValue(Boolean.valueOf(1L))).build());
        this.Gm = this.Ff.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("range")).description("Range to scan for jungle logs.")).defaultValue(Integer.valueOf(5))).min(1).max(10).sliderMax(10).build());
        this.xm = this.Ff.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-feedback")).description("Send status messages.")).defaultValue(Boolean.valueOf(1))).build());
        this.yk = this.iI.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-order")).description("Automatically order cocoa beans and bone meal when inventory is empty.")).defaultValue(Boolean.valueOf(1))).build());
        this.mO = this.iI.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("order-delay")).description("Extra delay ticks added on top of smart delay for order actions.")).defaultValue(Integer.valueOf(10))).min(0).max(100).sliderMax(60).build());
        this.wo = this.dv.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-stuck-detection")).description("Enable automatic stuck detection and recovery.")).defaultValue(Boolean.valueOf(1))).build());
        this.su = this.dv.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("stuck-time-seconds")).description("Seconds before considering the bot stuck.")).defaultValue(Integer.valueOf(30))).min(10).max(120).sliderMax(120).build());
        this.hw = new ArrayList();
        this.Eu = 0;
        this.nv = 0;
        this.df = 0;
        this.ks = 0;
        this.bf = 0;
        this.CL = 0;
        this.cn = 0;
        this.lf = 0L;
        this.zn = -1;
        this.dO = 0;
        this.xZ = 0;
        this.AU = 0;
        this.yx = CocoaFarm_an.CW;
        this.BI = 0;
        this.DY = 0;
        this.st = 0;
        this.pu = 0L;
        this.by = null;
        this.vI = -1;
        this.CT = new Random();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        ib();
        this.lC = CocoaFarm_an.kE;
        this.ve = 0;
        ic();
        iz("CocoaFarm activated.");
    }

    public void onDeactivate() {
        iz("CocoaFarm deactivated.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v44, types: [boolean, int] */
    private void ib() {
        this.hw.clear();
        this.Eu = 0;
        this.nv = 0;
        this.df = 0;
        this.ks = 0;
        this.bf = 0;
        this.CL = 0;
        this.cn = 0;
        this.lf = System.currentTimeMillis();
        this.xZ = 0;
        this.AU = 0;
        this.zn = -1;
        this.dO = 0;
        this.ve = 0;
        this.yx = CocoaFarm_an.CW;
        this.BI = 0;
        this.DY = 0;
        this.st = 0;
    }

    private void ic() {
        this.pu = System.currentTimeMillis();
        this.by = null;
        this.vI = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean, int] */
    private boolean id() {
        for (int b = 0; b < this.mc.player.getInventory().size(); b += lR) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() == Items.COCOA_BEANS) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    private boolean ie() {
        for (int b = 0; b < this.mc.player.getInventory().size(); b += lR) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() == Items.BONE_MEAL) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [boolean, int] */
    /* JADX INFO: renamed from: if, reason: not valid java name */
    private boolean m59if() {
        return (this.lC == CocoaFarm_an.jm || this.lC == CocoaFarm_an.it || this.lC == CocoaFarm_an.Ag || this.lC == CocoaFarm_an.pO || this.lC == CocoaFarm_an.dl || this.lC == CocoaFarm_an.ep || this.lC == CocoaFarm_an.xf || this.lC == CocoaFarm_an.xU || this.lC == CocoaFarm_an.wC) ? 1: 0;
    }

    private long ig() {
        if (this.mc.getNetworkHandler() == null) {
            return 0L;
        }
        PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
        return a != null ? a.getLatency() : 0L;
    }

    private int ih() {
        int f;
        long e = ig();
        if (e < 50L) {
            f = 2;
        } else if (e < 100L) {
            f = 3;
        } else if (e < 200L) {
            f = 5;
        } else {
            f = e < 300L? 8: 12;
        }
        return f + ((Integer) this.mO.get()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27, types: [boolean, int] */
    @EventHandler
    private void ii(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        iB();
        if (this.bf) {
            int i = this.CL - 1L;
            this.CL = i;
            if (i <= 0) {
                this.bf = 0;
                return;
            }
            return;
        }
        if (this.lC == CocoaFarm_an.x && !this.hw.isEmpty()) {
            Iterator<CocoaFarm_am> it = this.hw.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CocoaFarm_am d = it.next();
                BlockPos a = d.hX();
                BlockState b = this.mc.world.getBlockState(a);
                if (b.getBlock() == Blocks.COCOA && ((Integer) b.get(CocoaBlock.AGE)).intValue() >= (2) && !iv(a)) {
                    FindItemResult c = InvUtils.find(s -> {
                        return s.getItem() instanceof AxeItem;
                    });
                    if (c.found()) {
                        InvUtils.swap(c.slot(), 0);
                    }
                    if (((Boolean) this.qB.get()).booleanValue()) {
                        Rotations.rotate(Rotations.getYaw(Vec3d.ofCenter(a)), Rotations.getPitch(Vec3d.ofCenter(a)), 50, () -> {
                            BlockUtils.breakBlock(a, 1);
                        });
                    } else {
                        BlockUtils.breakBlock(a, 1);
                    }
                }
            }
        }
        this.nv += 1;
        int f = this.ks ? 1: iy(1);
        if (this.nv >= f) {
            if (!this.ks && iw()) {
                ix();
                return;
            }
            this.nv = 0;
            if (this.df > 0) {
                this.df -= 1;
            } else {
                ij();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v303, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v336, types: [boolean, int] */
    private void ij() {
        Item m;
        if (this.ks) {
            this.ks = 0;
        }
        if (this.AU > 0) {
            this.AU -= 1;
        }
        if (this.xZ) {
            FindItemResult b = InvUtils.find(itemStack -> {
                return itemStack.getItem() instanceof HoeItem;
            });
            if (b.found()) {
                ItemStack a = this.mc.player.getInventory().getStack(b.slot());
                if (a.getMaxDamage() - a.getDamage() >= ((Integer) this.qV.get()).intValue()) {
                    iz("Repair complete!");
                    is();
                    this.xZ = 0;
                    this.dO = 0;
                    return;
                }
            }
            ir();
            return;
        }
        if (iq()) {
            this.xZ = 1;
            this.dO = 0;
            this.zn = -1;
            iz("Hoe durability low! Starting repair...");
            ir();
            return;
        }
        if (((Boolean) this.yk.get()).booleanValue() && ((id() || (((Boolean) this.lE.get()).booleanValue() && ie())) && !m59if())) {
            this.yx = this.lC;
            this.BI = 0;
            this.DY = 0;
            this.st = 0;
            this.lC = CocoaFarm_an.jm;
        }
        switch (this.lC.ordinal()) {
            case kG /* 0 */:
                if (!this.ve) {
                    ik();
                    this.ve = 1;
                }
                break;
            case lR /* 1 */:
                il();
                if (!this.hw.isEmpty()) {
                    this.lC = CocoaFarm_an.CW;
                    iz((String) iM(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.hw.size()) /* invoke-custom */);
                } else {
                    iA("No jungle logs found in range!");
                }
                break;
            case 2:
                if (im()) {
                    this.lC = ((Boolean) this.lE.get()).booleanValue() ? CocoaFarm_an.gF : CocoaFarm_an.fC;
                    iz("All slots planted.");
                }
                break;
            case vy /* 3 */:
                if (in()) {
                    this.lC = CocoaFarm_an.x;
                    iz("Bone meal done, harvesting.");
                }
                break;
            case 4:
                int i = 0;
                Iterator<CocoaFarm_am> it = this.hw.iterator();
                while (true) {
                    if (it.hasNext()) {
                        CocoaFarm_am d = it.next();
                        BlockState c = this.mc.world.getBlockState(d.hX());
                        if (c.getBlock() == Blocks.COCOA && ((Integer) c.get(CocoaBlock.AGE)).intValue() >= 2) {
                            i = 1;
                        }
                    }
                }
                if (i != 0) {
                    this.lC = CocoaFarm_an.x;
                    this.nv = 0;
                    this.ks = 1;
                }
                break;
            case 5:
                int i2 = 0;
                Iterator<CocoaFarm_am> it2 = this.hw.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        CocoaFarm_am g = it2.next();
                        BlockState f = this.mc.world.getBlockState(g.hX());
                        if (f.getBlock() == Blocks.COCOA && ((Integer) f.get(CocoaBlock.AGE)).intValue() >= 2) {
                            i2 = 1;
                        }
                    }
                }
                if (i2 == 0) {
                    this.Eu = 0;
                    ip();
                    this.lC = CocoaFarm_an.CW;
                    this.ks = 1;
                    iz("Harvest done, replanting.");
                }
                break;
            case 6:
                this.mc.player.networkHandler.sendChatCommand((String) iL(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(this.mc.player.getName().getString()) /* invoke-custom */);
                this.BI = 0;
                this.DY = 0;
                this.lC = CocoaFarm_an.it;
                break;
            case 7:
                int i3 = this.DY + 1;
                this.DY = i3;
                if (i3 > 100) {
                    this.lC = this.yx;
                    this.DY = 0;
                } else if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.lC = CocoaFarm_an.Ag;
                    this.BI = 0;
                }
                break;
            case 8:
                GenericContainerScreen class_476Var = this.mc.currentScreen;
                if (!(class_476Var instanceof GenericContainerScreen)) {
                    this.lC = this.yx;
                    break;
                } else {
                    GenericContainerScreen j = class_476Var;
                    int i4 = this.BI + 1L;
                    this.BI = i4;
                    if (i4 >= ih()) {
                        GenericContainerScreenHandler k = j.getScreenHandler();
                        if (51< k.slots.size()) {
                            this.mc.interactionManager.clickSlot(k.syncId, 51, 0, SlotActionType.PICKUP, this.mc.player);
                        }
                        this.BI = 0;
                        this.DY = 0;
                        this.lC = CocoaFarm_an.pO;
                        break;
                    }
                }
                break;
            case 9:
                int i5 = this.DY + 1;
                this.DY = i5;
                if (i5 > 100) {
                    this.lC = this.yx;
                    this.DY = 0;
                } else if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.lC = CocoaFarm_an.dl;
                    this.BI = 0;
                }
                break;
            case 10:
                int i6 = this.DY + 1;
                this.DY = i6;
                if (i6 > 100L) {
                    if (this.mc.currentScreen != null) {
                        this.mc.player.closeHandledScreen();
                    }
                    this.lC = this.yx;
                    this.DY = 0;
                    break;
                } else {
                    GenericContainerScreen class_476Var2 = this.mc.currentScreen;
                    if (!(class_476Var2 instanceof GenericContainerScreen)) {
                        this.lC = this.yx;
                        break;
                    } else {
                        GenericContainerScreen o = class_476Var2;
                        int i7 = this.BI + 1;
                        this.BI = i7;
                        if (i7 >= ih()) {
                            GenericContainerScreenHandler p = o.getScreenHandler();
                            for (int n = 0; n < p.slots.size(); n += lR) {
                                if (((Slot) p.slots.get(n)).inventory != this.mc.player.getInventory() && ((m = ((Slot) p.slots.get(n)).getStack().getItem()) == Items.COCOA_BEANS || m == Items.BONE_MEAL)) {
                                    this.mc.interactionManager.clickSlot(p.syncId, n, 0, SlotActionType.PICKUP, this.mc.player);
                                    this.BI = 0;
                                    this.DY = 0;
                                    this.lC = CocoaFarm_an.ep;
                                }
                                break;
                            }
                            if (this.BI > 100) {
                                if (this.mc.currentScreen != null) {
                                    this.mc.player.closeHandledScreen();
                                }
                                this.lC = this.yx;
                            }
                            break;
                        }
                    }
                }
                break;
            case 11:
                int i8 = this.DY + 1L;
                this.DY = i8;
                if (i8 > 100L) {
                    if (this.mc.currentScreen != null) {
                        this.mc.player.closeHandledScreen();
                    }
                    this.lC = this.yx;
                    this.DY = 0;
                } else if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.lC = CocoaFarm_an.xf;
                    this.BI = 0;
                }
                break;
            case 12:
                int i9 = this.BI + 1L;
                this.BI = i9;
                if (i9 >= ih()) {
                    this.mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.class_2831(this.mc.player.getYaw(), 90.0f, this.mc.player.isOnGround(), 0));
                    if (((Boolean) this.iE.get()).booleanValue()) {
                        this.mc.player.setPitch(90.0f);
                    }
                    this.BI = 0;
                    this.DY = 0;
                    this.lC = CocoaFarm_an.xU;
                    break;
                }
                break;
            case 13:
                GenericContainerScreen class_476Var3 = this.mc.currentScreen;
                if (!(class_476Var3 instanceof GenericContainerScreen)) {
                    this.lC = this.yx;
                    break;
                } else {
                    GenericContainerScreen r = class_476Var3;
                    int i10 = this.BI + 1;
                    this.BI = i10;
                    if (i10 >= ih()) {
                        GenericContainerScreenHandler s = r.getScreenHandler();
                        if (15< s.slots.size()) {
                            this.mc.interactionManager.clickSlot(s.syncId, 15, 0, SlotActionType.PICKUP, this.mc.player);
                        }
                        this.BI = 0;
                        this.DY = 0;
                        this.st = 0;
                        this.lC = CocoaFarm_an.wC;
                        break;
                    }
                }
                break;
            case 14:
                if (this.st >= 3) {
                    this.st = 0;
                    this.DY = 0;
                    this.lC = this.yx;
                    iz("Order complete.");
                    break;
                } else if (this.mc.currentScreen != null) {
                    int i11 = this.BI + 1;
                    this.BI = i11;
                    if (i11 >= ih()) {
                        this.BI = 0;
                        this.DY = 0;
                        this.mc.player.closeHandledScreen();
                        this.st += 1;
                        break;
                    }
                } else {
                    this.BI = 0;
                    int i12 = this.DY + 1L;
                    this.DY = i12;
                    if (i12 > 100L) {
                        this.st = 0;
                        this.DY = 0;
                        this.lC = this.yx;
                    }
                    break;
                }
                break;
        }
    }

    private void ik() {
        iz("Analyzing farm...");
        il();
        if (this.hw.isEmpty()) {
            iA("No jungle logs found in range!");
            this.lC = CocoaFarm_an.al;
        } else {
            this.Eu = 0;
            this.lC = CocoaFarm_an.CW;
            iz((String) iN(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.hw.size()) /* invoke-custom */);
        }
    }

    private void il() {
        this.hw.clear();
        BlockPos h = this.mc.player.getBlockPos();
        int i = ((Integer) this.Gm.get()).intValue();
        for (int g = -i; g <= i; g += lR) {
            for (int f = -3; f <= 10; f += lR) {
                for (int e = -i; e <= i; e += lR) {
                    BlockPos d = h.add(g, f, e);
                    if (this.mc.world.getBlockState(d).getBlock() == Blocks.JUNGLE_LOG) {
                        Direction[] class_2350VarArr = new Direction[4];
                        class_2350VarArr[0] = Direction.NORTH;
                        class_2350VarArr[1] = Direction.SOUTH;
                        class_2350VarArr[2] = Direction.EAST;
                        class_2350VarArr[3] = Direction.WEST;
                        int length = class_2350VarArr.length;
                        for (int i2 = 0; i2 < length; i2 += lR) {
                            Direction c = class_2350VarArr[i2];
                            BlockPos a = d.offset(c);
                            Block b = this.mc.world.getBlockState(a).getBlock();
                            if (b == Blocks.AIR || b == Blocks.COCOA) {
                                this.hw.add(new CocoaFarm_am(d, c));
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    private boolean im() {
        boolean z = 1;
        for (CocoaFarm_am c : this.hw) {
            Block a = this.mc.world.getBlockState(c.hX()).getBlock();
            if (a != Blocks.COCOA && a == Blocks.AIR && this.mc.world.getBlockState(c.zq).getBlock() == Blocks.JUNGLE_LOG && !iv(c.hX())) {
                Item[] class_1792VarArr = new Item[1];
                class_1792VarArr[0] = Items.COCOA_BEANS;
                FindItemResult b = InvUtils.find(class_1792VarArr);
                if (!b.found()) {
                    iA("No cocoa beans! Stopping.");
                    this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f));
                    toggle();
                    return 0;
                }
                InvUtils.swap(b.slot(), 0);
                if (((Boolean) this.qB.get()).booleanValue()) {
                    it(Vec3d.ofCenter(c.zq));
                }
                this.mc.getNetworkHandler().sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(c.zq).add(Vec3d.of(c.zW.getVector()).multiply(0.5d)), c.zW, c.zq, 0), 0));
                iu();
                return 0;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean in() {
        for (CocoaFarm_am c : this.hw) {
            BlockState a = this.mc.world.getBlockState(c.hX());
            if (a.getBlock() == Blocks.COCOA && ((Integer) a.get(CocoaBlock.AGE)).intValue() < (2) && !iv(c.hX())) {
                Item[] class_1792VarArr = new Item[1];
                class_1792VarArr[0] = Items.BONE_MEAL;
                FindItemResult b = InvUtils.find(class_1792VarArr);
                if (!b.found()) {
                    iA("No bone meal!");
                    return 1;
                }
                InvUtils.swap(b.slot(), 0);
                if (((Boolean) this.qB.get()).booleanValue()) {
                    it(Vec3d.ofCenter(c.hX()));
                }
                this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(c.hX()), c.zW.getOpposite(), c.hX(), 0));
                iu();
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    private void io() {
        this.Eu += 1;
        this.ks = 1;
        if (this.Eu >= this.hw.size()) {
            this.Eu = 0;
            ip();
        }
        iz((String) iO(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(this.Eu + 1L, this.hw.size()) /* invoke-custom */);
    }

    private void ip() {
        int a = this.hw.size();
        il();
        if (this.hw.isEmpty()) {
            iA("No cocoa slots found. Waiting...");
            this.lC = CocoaFarm_an.al;
        }
        if (this.Eu >= this.hw.size()) {
            this.Eu = 0;
        }
        if (this.hw.size() != a) {
            iz((String) iP(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.hw.size()) /* invoke-custom */);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean, int] */
    private boolean iq() {
        FindItemResult a = InvUtils.find(itemStack -> {
            return itemStack.getItem() instanceof HoeItem;
        });
        if (!a.found()) {
            return 0;
        }
        ItemStack b = this.mc.player.getInventory().getStack(a.slot());
        return !b.isDamageable() ? 0: b.getMaxDamage() - b.getDamage() <= ((Integer) this.bg.get()).intValue() ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v34, types: [boolean, int] */
    private void ir() {
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.EXPERIENCE_BOTTLE;
        FindItemResult e = InvUtils.find(class_1792VarArr);
        if (!e.found()) {
            iA("No XP bottle found! Stopping.");
            is();
            toggle();
            return;
        }
        if (this.zn == -1) {
            ItemStack b = this.mc.player.getOffHandStack();
            if (!b.isEmpty()) {
                int a = 0;
                while (true) {
                    if (a >= this.mc.player.getInventory().size()) {
                        break;
                    }
                    if (this.mc.player.getInventory().getStack(a) != b) {
                        a += lR;
                    } else {
                        this.zn = a;
                        break;
                    }
                }
            }
            InvUtils.move().from(e.slot()).toOffhand();
            this.AU = 3;
            return;
        }
        if (!this.mc.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
            Item[] class_1792VarArr2 = new Item[1];
            class_1792VarArr2[0] = Items.EXPERIENCE_BOTTLE;
            FindItemResult c = InvUtils.find(class_1792VarArr2);
            if (!c.found()) {
                iA("No XP bottle found! Stopping.");
                is();
                toggle();
                return;
            } else {
                InvUtils.move().from(c.slot()).toOffhand();
                this.AU = 3;
                return;
            }
        }
        FindItemResult f = InvUtils.find(itemStack -> {
            return itemStack.getItem() instanceof HoeItem;
        });
        if (f.found()) {
            InvUtils.swap(f.slot(), 0);
        }
        this.mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.class_2830(this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ(), this.mc.player.getYaw(), 90.0f, this.mc.player.isOnGround(), this.mc.player.horizontalCollision));
        this.mc.getNetworkHandler().sendPacket(new PlayerInteractItemC2SPacket(Hand.OFF_HAND, 0, this.mc.player.getYaw(), 90.0f));
        this.mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.class_2830(this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ(), this.mc.player.getYaw(), this.mc.player.getPitch(), this.mc.player.isOnGround(), this.mc.player.horizontalCollision));
        this.dO += 1;
        FindItemResult g = InvUtils.find(itemStack2 -> {
            return itemStack2.getItem() instanceof HoeItem;
        });
        if (g.found()) {
            ItemStack d = this.mc.player.getInventory().getStack(g.slot());
            if (d.getMaxDamage() - d.getDamage() >= ((Integer) this.qV.get()).intValue()) {
                iz((String) iQ(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(d.getMaxDamage() - d.getDamage()) /* invoke-custom */);
                is();
                this.dO = 0;
                this.xZ = 0;
            }
        }
        this.AU = 0;
    }

    private void is() {
        if (this.zn != -1) {
            InvUtils.move().from(this.zn).toOffhand();
            this.zn = -1;
        }
    }

    private void it(Vec3d base) {
        if (this.CT.nextDouble() * 100.0d < dY) {
            base = base.add(this.CT.nextInt(3) - 1L, this.CT.nextBoolean() ? -1.0d : 0.0d, this.CT.nextInt(3) - 1L);
        }
        Vec3d b = base.add((this.CT.nextDouble() - 0.5d) * Cv, (this.CT.nextDouble() - 0.5d) * Cv * 0.5d, (this.CT.nextDouble() - 0.5d) * Cv);
        double c = Rotations.getYaw(b);
        double d = Rotations.getPitch(b);
        Rotations.rotate(c, d, 50, () -> {
        });
        if (((Boolean) this.iE.get()).booleanValue()) {
            this.mc.player.setYaw((float) c);
            this.mc.player.setPitch((float) d);
        }
    }

    private void iu() {
        long a = System.currentTimeMillis();
        this.cn = a - this.lf < 150L? this.cn + 1: 0;
        this.lf = a;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    private boolean iv(BlockPos pos) {
        return this.mc.player.getEntityPos().distanceTo(Vec3d.ofCenter(pos)) > ((double) ((Integer) this.Gm.get()).intValue()) + lh ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    private boolean iw() {
        return (this.CT.nextDouble() * 100.0d >= lh || this.bf || this.cn <= 3L) ? 0: 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ix() {
        this.bf = 1;
        this.CL = this.CT.nextInt(3) + 5;
        this.cn = 0;
    }

    private int iy(int base) {
        return Math.max(1, (base + this.CT.nextInt(1)) - 0);
    }

    private void iz(String msg) {
        if (((Boolean) this.xm.get()).booleanValue()) {
            info(msg, new Object[0]);
        }
    }

    private void iA(String msg) {
        if (((Boolean) this.xm.get()).booleanValue()) {
            warning(msg, new Object[0]);
        }
    }

    private void iB() {
        iC(Items.BONE_MEAL, 5);
        iC(Items.COCOA_BEANS, 4);
        if (((Boolean) this.wo.get()).booleanValue()) {
            long a = System.currentTimeMillis();
            int i = 0;
            if (this.by != this.lC) {
                this.by = this.lC;
                i = 1;
            }
            if (this.vI != this.Eu) {
                this.vI = this.Eu;
                i = 1;
            }
            if (i != 0) {
                this.pu = a;
            }
            if (a - this.pu > ((long) ((Integer) this.su.get()).intValue()) * 1000L) {
                iD();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0118, code lost:
    
        r7.mc.interactionManager.clickSlot(r7.mc.player.currentScreenHandler.syncId, r13, 0, net.minecraft.screen.slot.SlotActionType.QUICK_MOVE, r7.mc.player);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void iC(net.minecraft.item.Item r8, int r9) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.CocoaFarm.iC(net.minecraft.item.Item, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    private void iD() {
        iA("Stuck detected! Recovering...");
        switch (this.lC.ordinal()) {
            case 2:
                io();
                this.lC = CocoaFarm_an.CW;
                break;
            case vy /* 3 */:
                this.lC = CocoaFarm_an.x;
                break;
            case 4:
                this.lC = CocoaFarm_an.x;
                break;
            case 5:
                io();
                this.lC = CocoaFarm_an.CW;
                break;
            default:
                this.lC = CocoaFarm_an.kE;
                this.ve = 0;
                break;
        }
        this.pu = System.currentTimeMillis();
        this.df = 0;
        this.nv = 0;
        this.ks = 1;
    }

    public String getInfoString() {
        if (this.bf) {
            return "Paused";
        }
        if (this.xZ) {
            return "Repairing hoe...";
        }
        String a = this.lC.toString().toLowerCase().replace("_", " ");
        return (String) iR(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, Integer.TYPE, Integer.TYPE), "\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(a, this.Eu + 1L, Math.max(1, this.hw.size())) /* invoke-custom */;
    }
}
