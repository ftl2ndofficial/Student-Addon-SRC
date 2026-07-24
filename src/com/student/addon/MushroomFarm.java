package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.meteorclient.utils.world.BlockUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.util.Hand;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.HoeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.network.PlayerListEntry;

/* JADX INFO: renamed from: bf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MushroomFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bf.class */
public class MushroomFarm extends Module {
    private final SettingGroup Gp;
    private final SettingGroup vR;
    private final SettingGroup J;
    private static final int iF = 1;
    private static final int vs = 1;
    private static final int tu = 2;
    private static final int ih = 1;
    private static final int hG = 1;
    private static final double me = 2.0d;
    private static final int Aj = 3;
    private static final double BR = 1.2d;
    private static final double jW = 12.0d;
    private static final long mU = 3000;
    private static final int ld = 100;
    private final Setting<MushroomFarm_be> qE;
    private final Setting<Integer> du;
    private final Setting<Integer> Aw;
    private final Setting<Boolean> jZ;
    private final Setting<Boolean> wi;
    private final Setting<Boolean> lI;
    private final Setting<Integer> ng;
    private final Setting<Boolean> dc;
    private final Setting<Boolean> pG;
    private final Setting<Boolean> iX;
    private final Setting<Integer> AP;
    private int zj;
    private int lM;
    private boolean ii;
    private int Go;
    private int vt;
    private int sj;
    private List<BlockPos> nj;
    private int Gr;
    private MushroomFarm_bb vG;
    private boolean hy;
    private int ey;
    private BlockPos ms;
    private boolean zT;
    private long lS;
    private boolean yC;
    private final Random Ec;
    private int bm;
    private boolean DD;
    private List<BlockPos> Dt;
    private int fM;
    private int cu;
    private int mj;
    private long eA;
    private boolean kg;
    private MushroomFarm_bb fX;
    private int cS;
    private int he;
    private int fN;
    private long yq;
    private MushroomFarm_bb wk;
    private int EJ;
    private int i;
    private int eZ;
    private static CallSite pm(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "AutoMushroomFarmer activated [";
        objArr[1] = "].";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite pn(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Axe repaired to ";
        objArr[1] = " durability.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite po(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "order ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite pp(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Found ";
        objArr[1] = " farm positions.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite pq(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Starting with ";
        objArr[1] = " farms.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite pr(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Giant mushroom already present at farm ";
        objArr[1] = ", harvesting.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite ps(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Invalid ground at farm ";
        objArr[1] = ", skipping.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite pt(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Unexpected block at farm ";
        objArr[1] = ", skipping.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite pu(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Found ";
        objArr[1] = " mushroom blocks to harvest.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite pv(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Harvest complete. Blocks: ";
        objArr[1] = "/";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite pw(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Moving to farm ";
        objArr[1] = "/";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite px(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[5];
        objArr[0] = "[";
        objArr[1] = "] ";
        objArr[2] = " [";
        objArr[3] = "/";
        objArr[4] = " farms]";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite py(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = " (";
        objArr[1] = "/";
        objArr[2] = " blocks)";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v73, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v81, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v87, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v125, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v76, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v86, types: [boolean, int] */
    public MushroomFarm() {
        super(StudentAddon_o.ql, "Mushroom-Farm", "Automatically farms giant red or brown mushrooms.");
        this.Gp = this.settings.getDefaultGroup();
        this.vR = this.settings.createGroup("Auto Features");
        this.J = this.settings.createGroup("Stuck Detection");
        this.qE = this.Gp.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mushroom-type")).description("Type of mushroom to farm.")).defaultValue(MushroomFarm_be.tf)).build());
        this.du = this.Gp.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("repair-target-durability")).description("Repair axe until durability remaining reaches this value.")).defaultValue(Integer.valueOf(200))).min(1).max(5000).sliderMax(2500).build());
        this.Aw = this.Gp.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("axe-repair-threshold")).description("Durability remaining before throwing XP bottle to repair axe.")).defaultValue(Integer.valueOf(10))).min(1).max(2500).sliderMax(2500).build());
        this.jZ = this.Gp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate to look at blocks when interacting.")).defaultValue(Boolean.valueOf(1))).build());
        this.wi = this.Gp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("client-look")).description("Also rotate the client camera (visual), not just server-side.")).defaultValue(Boolean.valueOf(0L))).build());
        this.lI = this.Gp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("use-bone-meal")).description("Use bone meal to instantly grow giant mushrooms.")).defaultValue(Boolean.valueOf(1L))).build());
        this.ng = this.Gp.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("range")).description("Range to work within.")).defaultValue(Integer.valueOf(5))).min(1).max(10).sliderMax(10).build());
        this.dc = this.Gp.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-feedback")).description("Send status messages.")).defaultValue(Boolean.valueOf(1))).build());
        this.pG = this.vR.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-order")).description("Automatically order mushrooms and bone meal when hotbar is empty.")).defaultValue(Boolean.valueOf(1L))).build());
        this.iX = this.AutoJoin.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-stuck-detection")).description("Enable automatic stuck detection and recovery.")).defaultValue(Boolean.valueOf(1))).build());
        this.AP = this.AutoJoin.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("stuck-time-seconds")).description("Seconds before considering the bot stuck.")).defaultValue(Integer.valueOf(30))).min(10).max(120).sliderMax(120).build());
        this.zj = -1;
        this.lM = 0;
        this.ii = 0;
        this.Go = 0;
        this.vt = 0;
        this.sj = 0;
        this.nj = new ArrayList();
        this.Gr = 0;
        this.vG = MushroomFarm_bb.jI;
        this.hy = 0;
        this.ey = 0;
        this.ms = null;
        this.zT = 0;
        this.lS = 0L;
        this.yC = 0;
        this.Ec = new Random();
        this.bm = 0;
        this.DD = 0;
        this.Dt = new ArrayList();
        this.fM = 0;
        this.cu = 0;
        this.mj = 0;
        this.eA = 0L;
        this.kg = 0;
        this.fX = MushroomFarm_bb.bG;
        this.cS = 0;
        this.he = 0;
        this.fN = 0;
        this.yq = 0L;
        this.wk = null;
        this.EJ = -1;
        this.i = 0;
        this.eZ = 0;
    }

    private Item om() {
        return this.qE.get() == MushroomFarm_be.md ? Items.RED_MUSHROOM : Items.BROWN_MUSHROOM;
    }

    private Block on() {
        return this.qE.get() == MushroomFarm_be.md ? Blocks.RED_MUSHROOM : Blocks.BROWN_MUSHROOM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    private boolean oo(Block block) {
        return (block == Blocks.RED_MUSHROOM_BLOCK || block == Blocks.BROWN_MUSHROOM_BLOCK || block == Blocks.MUSHROOM_STEM) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    private boolean op(Block block) {
        return (block == Blocks.MYCELIUM || block == Blocks.PODZOL || block == Blocks.DIRT || block == Blocks.GRASS_BLOCK || block == Blocks.COARSE_DIRT || block == Blocks.SOUL_SAND || block == Blocks.NETHERRACK) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        oq();
        this.vG = MushroomFarm_bb.jI;
        this.hy = 0;
        or();
        oY((String) pm(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001\u0002").dynamicInvoker().invoke(String.valueOf(this.qE.get())) /* invoke-custom */);
    }

    public void onDeactivate() {
        oS();
        oT();
        oY("AutoMushroomFarmer deactivated.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v42, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v58, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v62, types: [boolean, int] */
    private void oq() {
        this.ii = 0;
        this.Go = 0;
        this.zj = -1;
        this.lM = 0;
        this.nj.clear();
        this.Gr = 0;
        this.vt = 0;
        this.sj = 0;
        this.ey = 0;
        this.ms = null;
        this.zT = 0;
        this.lS = 0L;
        this.yC = 0;
        this.bm = 0;
        this.DD = 0;
        this.Dt.clear();
        this.fM = 0;
        this.cu = 0;
        this.mj = 0;
        this.eA = System.currentTimeMillis();
        this.hy = 0;
        this.kg = 0;
        this.fX = MushroomFarm_bb.bG;
        this.cS = 0;
        this.he = 0;
        this.fN = 0;
    }

    private void or() {
        this.yq = System.currentTimeMillis();
        this.wk = null;
        this.EJ = -1;
        this.i = 0;
        this.eZ = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    private boolean os() {
        FindItemResult a = InvUtils.find(itemStack -> {
            return itemStack.getItem() instanceof AxeItem;
        });
        if (!a.found()) {
            return 0;
        }
        ItemStack b = this.mc.player.getInventory().getStack(a.slot());
        return !b.isDamageable() ? 0: b.getMaxDamage() - b.getDamage() <= ((Integer) this.Aw.get()).intValue() ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean, int] */
    private void ot() {
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.EXPERIENCE_BOTTLE;
        FindItemResult f = InvUtils.find(class_1792VarArr);
        if (!f.found()) {
            oZ("No XP bottle found! Stopping.");
            ou();
            toggle();
            return;
        }
        if (this.zj == -1) {
            ItemStack b = this.mc.player.getOffHandStack();
            if (!b.isEmpty()) {
                int a = 0;
                while (true) {
                    if (a >= this.mc.player.getInventory().size()) {
                        break;
                    }
                    if (this.mc.player.getInventory().getStack(a) != b) {
                        a++;
                    } else {
                        this.zj = a;
                        break;
                    }
                }
            }
            InvUtils.move().from(f.slot()).toOffhand();
            this.Go = 3;
            return;
        }
        if (!this.mc.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
            Item[] class_1792VarArr2 = new Item[1];
            class_1792VarArr2[0] = Items.EXPERIENCE_BOTTLE;
            FindItemResult c = InvUtils.find(class_1792VarArr2);
            if (!c.found()) {
                oZ("No XP bottle found! Stopping.");
                ou();
                toggle();
                return;
            } else {
                InvUtils.move().from(c.slot()).toOffhand();
                this.Go = 3;
                return;
            }
        }
        FindItemResult g = InvUtils.find(itemStack -> {
            return itemStack.getItem() instanceof AxeItem;
        });
        if (g.found()) {
            InvUtils.swap(g.slot(), 0);
        }
        this.mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.class_2830(this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ(), this.mc.player.getYaw(), 90.0f, this.mc.player.isOnGround(), this.mc.player.horizontalCollision));
        this.mc.getNetworkHandler().sendPacket(new PlayerInteractItemC2SPacket(Hand.OFF_HAND, 0, this.mc.player.getYaw(), 90.0f));
        this.mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.class_2830(this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ(), this.mc.player.getYaw(), this.mc.player.getPitch(), this.mc.player.isOnGround(), this.mc.player.horizontalCollision));
        this.lM += 1;
        FindItemResult h = InvUtils.find(itemStack2 -> {
            return itemStack2.getItem() instanceof AxeItem;
        });
        if (h.found()) {
            ItemStack d = this.mc.player.getInventory().getStack(h.slot());
            int e = d.getMaxDamage() - d.getDamage();
            if (e >= ((Integer) this.du.get()).intValue()) {
                oY((String) pn(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(e) /* invoke-custom */);
                ou();
                this.lM = 0;
                this.ii = 0;
            }
        }
        this.Go = 0;
    }

    private void ou() {
        if (this.zj != -1) {
            InvUtils.move().from(this.zj).toOffhand();
            this.zj = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean ov() {
        Item c = om();
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() == c) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    private boolean ow() {
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() == Items.BONE_MEAL) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    private boolean ox() {
        return (this.vG == MushroomFarm_bb.hX || this.vG == MushroomFarm_bb.BO || this.vG == MushroomFarm_bb.mv || this.vG == MushroomFarm_bb.vh || this.vG == MushroomFarm_bb.nl || this.vG == MushroomFarm_bb.od || this.vG == MushroomFarm_bb.ti || this.vG == MushroomFarm_bb.DR || this.vG == MushroomFarm_bb.kU) ? 1: 0;
    }

    private String oy() {
        return this.qE.get() == MushroomFarm_be.md ? "red mushroom" : "brown mushroom";
    }

    /* JADX WARN: Type inference failed for: r1v40, types: [boolean, int] */
    @EventHandler
    private void oz(TickEvent.Pre event) {
        int iOW;
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        pa();
        if (this.DD) {
            int i = this.bm - 1L;
            this.bm = i;
            if (i <= 0) {
                this.DD = 0;
                return;
            }
            return;
        }
        if (this.zT && this.ms != null) {
            if (this.mc.world.getBlockState(this.ms).isAir()) {
                oS();
            } else if (System.currentTimeMillis() - this.lS > 3000L) {
                ChatUtils.warning("Block breaking timeout.", new Object[0]);
                oS();
            }
        }
        this.vt += 1;
        oM(Items.BONE_MEAL, 5);
        oM(om(), 4);
        if (this.vG != MushroomFarm_bb.vZ && this.yC) {
            oT();
        }
        if (this.kg) {
            iOW = oX();
        } else {
            iOW = oW(2);
        }
        int b = iOW;
        if (this.vt >= b) {
            if (!this.kg && oU()) {
                oV();
                return;
            }
            this.vt = 0;
            if (this.sj > 0) {
                this.sj -= 1;
            } else {
                oA();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0239  */
    /* JADX WARN: Type inference failed for: r1v238, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v251, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v336, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void oA() {
        /*
            Method dump skipped, instruction units count: 2220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.MushroomFarm.oA():void");
    }

    private long oB() {
        if (this.mc.getNetworkHandler() == null) {
            return 0L;
        }
        PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
        return a != null ? a.getLatency() : 0L;
    }

    private int oC() {
        long a = oB();
        return a < 50L? 2: a < 100L? 3: a < 200L? 5: a < 300L? 8: 12;
    }

    private void oD() {
        oY("Analyzing current farm state...");
        oE();
        if (this.nj.isEmpty()) {
            oY("No valid farm positions found.");
            this.vG = MushroomFarm_bb.gf;
        } else {
            this.Gr = 0;
            this.vG = MushroomFarm_bb.bG;
            oY((String) pq(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.nj.size()) /* invoke-custom */);
        }
    }

    private void oE() {
        this.nj.clear();
        BlockPos e = this.mc.player.getBlockPos();
        for (int d = -((Integer) this.ng.get()).intValue(); d <= ((Integer) this.ng.get()).intValue(); d++) {
            for (int c = -((Integer) this.ng.get()).intValue(); c <= ((Integer) this.ng.get()).intValue(); c++) {
                int b = 0;
                while (true) {
                    if (b >= -3) {
                        BlockPos a = e.add(d, b, c);
                        if (oF(a)) {
                            this.nj.add(a);
                            break;
                        }
                        b--;
                    }
                }
            }
        }
        Collections.shuffle(this.nj, this.Ec);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v28, types: [boolean, int] */
    private boolean oF(BlockPos pos) {
        Block b = this.mc.world.getBlockState(pos.down()).getBlock();
        if (!op(b)) {
            return 0;
        }
        Block c = this.mc.world.getBlockState(pos).getBlock();
        return (c == Blocks.AIR || c == on() || oo(c) || oo(this.mc.world.getBlockState(pos.up()).getBlock())) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v77, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v85, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v89, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean, int] */
    private boolean oG() {
        if (this.Gr >= this.nj.size()) {
            return 1;
        }
        BlockPos a = this.nj.get(this.Gr);
        if (oo(this.mc.world.getBlockState(a).getBlock())) {
            oY((String) pr(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.Gr + 1L) /* invoke-custom */);
            oJ();
            this.vG = MushroomFarm_bb.vZ;
            this.sj = 0;
            return 0;
        }
        Block b = this.mc.world.getBlockState(a).getBlock();
        if (b == on()) {
            return 1;
        }
        if (b != Blocks.AIR) {
            oZ((String) pt(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.Gr + 1L) /* invoke-custom */);
            return 1;
        }
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = om();
        FindItemResult c = InvUtils.find(class_1792VarArr);
        if (!c.found()) {
            oZ("No mushrooms found! Disabling module.");
            this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f));
            toggle();
            return 1;
        }
        if (!op(this.mc.world.getBlockState(a.down()).getBlock())) {
            oZ((String) ps(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.Gr + 1L) /* invoke-custom */);
            return 1;
        }
        if (this.mc.player.getEntityPos().distanceTo(Vec3d.ofCenter(a)) > ((double) ((Integer) this.ng.get()).intValue()) + 1.5d) {
            return 1;
        }
        if (((Boolean) this.jZ.get()).booleanValue()) {
            oO(a);
        }
        if (this.sj <= 0) {
            InvUtils.swap(c.slot(), 0);
            this.mc.getNetworkHandler().sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(a.down()).add(0.0d, 0.5d, 0.0d), Direction.UP, a.down(), 0), 0));
            this.sj = oW(1);
            oN();
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v52, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v56, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v60, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v65, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    private boolean oH() {
        if (!((Boolean) this.lI.get()).booleanValue()) {
            return 1;
        }
        if (this.Gr >= this.nj.size()) {
            return 1;
        }
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.BONE_MEAL;
        FindItemResult a = InvUtils.find(class_1792VarArr);
        if (!a.found()) {
            oZ("No bone meal found!");
            return 1;
        }
        BlockPos b = this.nj.get(this.Gr);
        Block c = this.mc.world.getBlockState(b).getBlock();
        if (oo(c)) {
            return 1;
        }
        if (c != on()) {
            return 1;
        }
        if (this.mc.player.getEntityPos().distanceTo(Vec3d.ofCenter(b)) > ((double) ((Integer) this.ng.get()).intValue()) + 1.5d) {
            return 1;
        }
        if (((Boolean) this.jZ.get()).booleanValue()) {
            oO(b);
        }
        InvUtils.swap(a.slot(), 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(b), Direction.UP, b, 0));
        oN();
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    private boolean oI() {
        if (this.Gr >= this.nj.size()) {
            return 1;
        }
        BlockPos a = this.nj.get(this.Gr);
        return (oo(this.mc.world.getBlockState(a).getBlock()) || oo(this.mc.world.getBlockState(a.up()).getBlock())) ? 1: 0;
    }

    private void oJ() {
        this.Dt.clear();
        this.fM = 0;
        this.cu = 0;
        BlockPos f = this.mc.player.getBlockPos();
        int g = ((Integer) this.ng.get()).intValue() + 3L;
        for (int e = -g; e <= g; e++) {
            for (int d = -3; d <= 20L; d++) {
                for (int c = -g; c <= g; c++) {
                    BlockPos a = f.add(e, d, c);
                    Block b = this.mc.world.getBlockState(a).getBlock();
                    if (oo(b) && !this.Dt.contains(a)) {
                        this.Dt.add(a);
                        this.fM += 1;
                    }
                }
            }
        }
        this.Dt.sort((a2, b2) -> {
            return Integer.compare(b2.getY(), a2.getY());
        });
        oY((String) pu(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.fM) /* invoke-custom */);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v93, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v44, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v77, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v81, types: [boolean, int] */
    private boolean oK() {
        if (!this.Dt.isEmpty()) {
            BlockPos a = this.Dt.get(0);
            double b = this.mc.player.getEyePos().y;
            double c = ((double) a.getY()) + 0.5d;
            if (c > b + 3.0d) {
                if (!this.yC) {
                    KeyBinding.setKeyPressed(this.mc.options.jumpKey.getDefaultKey(), 1);
                    this.yC = 1;
                }
            } else {
                oT();
            }
        } else {
            oT();
        }
        oS();
        if (this.Gr >= this.nj.size()) {
            oY("All farms processed.");
            return 1;
        }
        FindItemResult i = InvUtils.find(stack -> {
            return stack.getItem() instanceof AxeItem;
        });
        FindItemResult j = i.found() ? i : InvUtils.find(stack2 -> {
            return stack2.getItem() instanceof HoeItem;
        });
        this.Dt.removeIf(pos -> {
            return this.mc.world.getBlockState(pos).isAir();
        });
        if (this.Dt.isEmpty()) {
            oJ();
        }
        if (this.Dt.isEmpty()) {
            oY((String) pv(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(this.cu, this.fM) /* invoke-custom */);
            oT();
            return 1;
        }
        BlockPos k = this.Dt.get(0);
        if (this.mc.world.getBlockState(k).isAir()) {
            this.Dt.remove(0);
            this.cu += 1;
            this.sj = 0;
            return 0;
        }
        if (this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(k)) > ((double) ((Integer) this.ng.get()).intValue()) + 2.5d || this.mc.player.getEyePos().distanceTo(Vec3d.ofCenter(k)) < 0.5d) {
            ChatUtils.warning("Block too far, skipping.", new Object[0]);
            this.Dt.remove(0);
            this.sj = 0;
            return 0;
        }
        if (((Boolean) this.jZ.get()).booleanValue()) {
            Vec3d d = this.mc.player.getEyePos();
            Vec3d e = Vec3d.ofCenter(k);
            Vec3d f = new Vec3d(e.x, Math.min(e.y.499d, e.y + (d.y < e.y ? -0.499d : 0.499d)), e.z);
            double g = Rotations.getYaw(f);
            double h = Rotations.getPitch(f);
            Rotations.rotate(g, h, 50, () -> {
                if (((Boolean) this.wi.get()).booleanValue()) {
                    this.mc.player.setYaw((float) g);
                    this.mc.player.setPitch((float) h);
                }
                if (j.found()) {
                    InvUtils.swap(j.slot(), 0);
                }
                oQ(k);
                this.Dt.remove(k);
                this.cu += 1;
                oN();
            });
        } else {
            if (j.found()) {
                InvUtils.swap(j.slot(), 0);
            }
            oQ(k);
            this.Dt.remove(k);
            this.cu += 1;
            oN();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r1v16, types: [boolean, int] */
    private void oL() {
        this.Gr += 1;
        this.ey = 0;
        oT();
        this.Dt.clear();
        this.fM = 0;
        this.cu = 0;
        this.kg = 1;
        if (this.Gr >= this.nj.size()) {
            this.Gr = 0;
            oE();
            if (this.nj.isEmpty()) {
                this.vG = MushroomFarm_bb.gf;
            }
        }
        oY((String) pw(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(this.Gr + 1, this.nj.size()) /* invoke-custom */);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0116, code lost:
    
        r7.mc.interactionManager.clickSlot(r7.mc.player.currentScreenHandler.syncId, r13, 0, net.minecraft.screen.slot.SlotActionType.QUICK_MOVE, r7.mc.player);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void oM(net.minecraft.item.Item r8, int r9) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.MushroomFarm.oM(net.minecraft.item.Item, int):void");
    }

    private void oN() {
        long a = System.currentTimeMillis();
        this.mj = a - this.eA < 150L? this.mj + 1: 0;
        this.eA = a;
    }

    private void oO(BlockPos pos) {
        if (this.Ec.nextDouble() * 100.0d < jW) {
            oP(pos.add(this.Ec.nextInt(3) - 1, this.Ec.nextBoolean() ? -1: 0, this.Ec.nextInt(3) - 1L));
        } else {
            oP(pos);
        }
    }

    private void oP(BlockPos pos) {
        Vec3d b = Vec3d.ofCenter(pos);
        Vec3d c = b.add((this.Ec.nextDouble() - 0.5d) * BR, (this.Ec.nextDouble() - 0.5d) * BR * 0.5d, (this.Ec.nextDouble() - 0.5d) * BR);
        double d = Rotations.getYaw(c);
        double e = Rotations.getPitch(c);
        Rotations.rotate(d, e, 50, () -> {
        });
        if (((Boolean) this.wi.get()).booleanValue()) {
            this.mc.player.setYaw((float) d);
            this.mc.player.setPitch((float) e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    private void oQ(BlockPos pos) {
        Direction b = oR(pos);
        if (this.mc.interactionManager.isBreakingBlock()) {
            this.mc.interactionManager.updateBlockBreakingProgress(pos, b);
        } else {
            this.mc.interactionManager.attackBlock(pos, b);
        }
        this.mc.player.swingHand(Hand.MAIN_HAND);
        BlockUtils.breaking = 1;
        this.zT = 1;
        this.ms = pos;
        this.lS = System.currentTimeMillis();
    }

    private Direction oR(BlockPos pos) {
        Vec3d b = this.mc.player.getEyePos();
        Vec3d c = Vec3d.ofCenter(pos);
        double d = b.x - c.x;
        double e = b.y - c.y;
        double f = b.z - c.z;
        double g = Math.abs(d);
        double h = Math.abs(e);
        double i = Math.abs(f);
        return (h < g || h < i) ? g >= i ? d > 0.0d ? Direction.EAST : Direction.WEST : f > 0.0d ? Direction.SOUTH : Direction.NORTH : e > 0.0d ? Direction.UP : Direction.DOWN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void oS() {
        this.zT = 0;
        this.ms = null;
        this.lS = 0L;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    private void oT() {
        if (this.yC) {
            KeyBinding.setKeyPressed(this.mc.options.jumpKey.getDefaultKey(), 0);
            this.yC = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    private boolean oU() {
        return (this.Ec.nextDouble() * 100.0d >= me || this.DD || this.mj <= 3L) ? 0: 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void oV() {
        this.DD = 1;
        this.bm = this.Ec.nextInt(3) + 5;
        this.mj = 0;
    }

    private int oW(int base) {
        return Math.max(1, (base + this.Ec.nextInt(3)) - 1L);
    }

    private int oX() {
        return Math.max(1, 1);
    }

    private void oY(String msg) {
        if (((Boolean) this.dc.get()).booleanValue()) {
            info(msg, new Object[0]);
        }
    }

    private void oZ(String msg) {
        if (((Boolean) this.dc.get()).booleanValue()) {
            warning(msg, new Object[0]);
        }
    }

    private void pa() {
        if (((Boolean) this.iX.get()).booleanValue()) {
            long a = System.currentTimeMillis();
            int i = 0;
            if (this.wk != this.vG) {
                this.wk = this.vG;
                i = 1;
            }
            if (this.EJ != this.Gr) {
                this.EJ = this.Gr;
                i = 1;
            }
            if (this.i != this.fM || this.eZ != this.cu) {
                this.i = this.fM;
                this.eZ = this.cu;
                i = 1;
            }
            if (i != 0) {
                this.yq = a;
            }
            if (a - this.yq > ((long) ((Integer) this.AP.get()).intValue()) * 1000L) {
                pb();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    private void pb() {
        oZ("Stuck detected! Recovering...");
        switch (this.vG.ordinal()) {
            case tu /* 2 */:
                oL();
                this.vG = MushroomFarm_bb.bG;
                break;
            case Aj /* 3 */:
                if (!oI()) {
                    this.vG = MushroomFarm_bb.rE;
                } else {
                    oJ();
                    this.vG = MushroomFarm_bb.vZ;
                }
                break;
            case 4:
                Block a = this.mc.world.getBlockState(this.Gr < this.nj.size() ? this.nj.get(this.Gr) : this.mc.player.getBlockPos()).getBlock();
                if (a == on()) {
                    oL();
                    this.vG = MushroomFarm_bb.bG;
                } else {
                    this.vG = MushroomFarm_bb.bG;
                }
                break;
            case 5:
                oL();
                this.vG = MushroomFarm_bb.bG;
                break;
            default:
                this.vG = MushroomFarm_bb.jI;
                this.hy = 0;
                break;
        }
        this.yq = System.currentTimeMillis();
        this.sj = 0;
        this.vt = 0;
        this.kg = 1;
    }

    public String getInfoString() {
        if (this.DD) {
            return "Paused";
        }
        if (this.ii) {
            return "Repairing axe...";
        }
        String a = this.vG.toString().toLowerCase().replace("_", " ");
        if (this.vG == MushroomFarm_bb.vZ && this.fM > 0) {
            a = (String) py(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, Integer.TYPE, Integer.TYPE), "\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(a, this.cu, this.fM) /* invoke-custom */;
        }
        return (String) px(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(String.valueOf(this.qE.get()), a, this.Gr + 1L, Math.max(1, this.nj.size())) /* invoke-custom */;
    }
}
