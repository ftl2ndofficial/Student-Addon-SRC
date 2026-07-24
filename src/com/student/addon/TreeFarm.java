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
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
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

/* JADX INFO: compiled from: TreeFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TreeFarm.class */
public class TreeFarm extends Module {
    private final SettingGroup cz;
    private final SettingGroup fy;
    private final SettingGroup js;
    private static final int BX = 1;
    private static final int eH = 2;
    private static final int A = 1;
    private static final int xy = 1;
    private static final double DJ = 2.0d;
    private static final int DE = 3;
    private static final double uo = 1.2d;
    private static final double bx = 12.0d;
    private final Setting<TreeFarm_bY> pP;
    private final Setting<Integer> lK;
    private final Setting<Integer> M;
    private final Setting<TreeFarm_ca> rS;
    private final Setting<Boolean> hD;
    private final Setting<Boolean> aA;
    private final Setting<Boolean> BH;
    private final Setting<Integer> kc;
    private final Setting<Boolean> sL;
    private final Setting<Boolean> ub;
    private final Setting<Boolean> ab;
    private final Setting<Integer> ad;
    private final Setting<Boolean> zA;
    private final Setting<Integer> gg;
    private int pZ;
    private int BV;
    private int tS;
    private boolean vv;
    private int FL;
    private int qt;
    private int Gg;
    private List<BlockPos> nA;
    private int be;
    private TreeFarm_bZ oY;
    private BlockPos lL;
    private boolean zi;
    private int fD;
    private final Random uQ;
    private int jz;
    private boolean DT;
    private List<BlockPos> wg;
    private int V;
    private long CZ;
    private boolean hC;
    private int EY;
    private int uy;
    private boolean bB;
    private boolean pm;
    private boolean ju;
    private int rR;
    private int lb;
    private static final int Bl = 100;
    private int dw;
    private TreeFarm_bZ N;
    private BlockPos pN;
    private long kb;
    private TreeFarm_bZ nE;
    private int mB;
    private long av;
    private int Em;
    private int iw;
    private static CallSite wm(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = "AutoTreeFarmer activated [";
        objArr[1] = " / ";
        objArr[2] = "].";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wn(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Threw XP bottle #";
        objArr[1] = ".";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wo(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Axe repaired to ";
        objArr[1] = " durability.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wp(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "order ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wq(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Found ";
        objArr[1] = " farm positions.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wr(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Starting farming cycle with ";
        objArr[1] = " farms.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite ws(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Moving to farm ";
        objArr[1] = "/";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wt(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Found grown tree at farm ";
        objArr[1] = ", switching to harvest.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wu(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = "Farm ";
        objArr[1] = " complete with ";
        objArr[2] = " saplings.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wv(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Invalid ground at farm ";
        objArr[1] = ", skipping.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite ww(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Found tree with ";
        objArr[1] = " logs.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wx(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "Harvest complete. Logs: ";
        objArr[1] = "/";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wy(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[5];
        objArr[0] = "[";
        objArr[1] = "] ";
        objArr[2] = " [";
        objArr[3] = "/";
        objArr[4] = " farms]";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite wz(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = " (";
        objArr[1] = "/";
        objArr[2] = " logs)";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v124, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v66, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v88, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v122, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v132, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v142, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v171, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v73, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v92, types: [boolean, int] */
    public TreeFarm() {
        super(StudentAddon_o.ql, "Tree-Farm", "Automatically farms trees with 1x1 and 2x2 mode support.");
        this.cz = this.settings.getDefaultGroup();
        this.fy = this.settings.createGroup("Auto Features");
        this.js = this.settings.createGroup("Stuck Detection");
        this.pP = this.cz.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("farm-mode")).description("1x1 for single-sapling trees, 2x2 for large trees.")).defaultValue(TreeFarm_bY.ht)).build());
        this.lK = this.cz.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("repair-target-durability")).description("Repair axe until durability remaining reaches this value.")).defaultValue(Integer.valueOf(200))).min(1).max(5000).sliderMax(2500).build());
        this.M = this.cz.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("axe-repair-threshold")).description("Durability remaining before throwing XP bottle to repair axe.")).defaultValue(Integer.valueOf(10))).min(1).max(2500).sliderMax(2500).build());
        this.rS = this.cz.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("sapling-type")).description("Type of sapling to farm.")).defaultValue(TreeFarm_ca.tA)).build());
        this.hD = this.cz.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("rotate")).description("Rotate to look at blocks when interacting.")).defaultValue(Boolean.valueOf(1L))).build());
        this.aA = this.cz.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("client-look")).description("Also rotate the client camera (visual), not just server-side.")).defaultValue(Boolean.valueOf(0))).build());
        this.BH = this.cz.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("use-bone-meal")).description("Whether to use bone meal to instantly grow trees.")).defaultValue(Boolean.valueOf(1L))).build());
        this.kc = this.cz.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("range")).description("Range to work within.")).defaultValue(Integer.valueOf(4))).min(1).max(6).sliderMax(6).build());
        this.sL = this.cz.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-feedback")).description("Send or don't send messages.")).defaultValue(Boolean.valueOf(1L))).build());
        this.ub = this.fy.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-drop")).description("Automatically drop unwanted items after placing saplings.")).defaultValue(Boolean.valueOf(1L))).build());
        this.ab = this.fy.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-order")).description("Automatically order saplings and bone meal when hotbar is empty.")).defaultValue(Boolean.valueOf(1L))).build());
        this.ad = this.fy.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("order-delay")).description("Extra delay ticks added on top of smart delay for order actions.")).defaultValue(Integer.valueOf(10))).min(0).max(100).sliderMax(60).build());
        this.zA = this.js.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-stuck-detection")).description("Enable automatic stuck detection and recovery.")).defaultValue(Boolean.valueOf(1L))).build());
        this.gg = this.js.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("stuck-time-seconds")).description("Time in seconds before considering the bot stuck.")).defaultValue(Integer.valueOf(30))).min(10).max(120).sliderMax(120).build());
        this.pZ = 0;
        this.BV = -1;
        this.tS = 0;
        this.vv = 0;
        this.FL = 0;
        this.qt = 0;
        this.Gg = 0;
        this.nA = new ArrayList();
        this.be = 0;
        this.oY = TreeFarm_bZ.Ei;
        this.lL = null;
        this.zi = 0;
        this.fD = 0;
        this.uQ = new Random();
        this.jz = 0;
        this.DT = 0;
        this.wg = new ArrayList();
        this.V = 0;
        this.CZ = 0L;
        this.hC = 0;
        this.EY = 0;
        this.uy = 0;
        this.bB = 0;
        this.pm = 0;
        this.ju = 0;
        this.rR = 0;
        this.lb = 0;
        this.dw = 0;
        this.N = TreeFarm_bZ.mi;
        this.pN = null;
        this.kb = 0L;
        this.nE = null;
        this.mB = -1;
        this.av = 0L;
        this.Em = 0;
        this.iw = 0;
    }

    private BlockPos[] va(BlockPos basePos) {
        return this.pP.get() == TreeFarm_bY.ly ? vb(basePos) : vc(basePos);
    }

    private BlockPos[] vb(BlockPos basePos) {
        BlockPos[] class_2338VarArr = new BlockPos[1];
        class_2338VarArr[0] = basePos;
        return class_2338VarArr;
    }

    private BlockPos[] vc(BlockPos basePos) {
        BlockPos[] class_2338VarArr = new BlockPos[4];
        class_2338VarArr[0] = basePos;
        class_2338VarArr[1] = basePos.add(1, 0, 0);
        class_2338VarArr[2] = basePos.add(0, 0, 1);
        class_2338VarArr[3] = basePos.add(1, 0, 1);
        return class_2338VarArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item vd() throws MatchException {
        switch (((TreeFarm_ca) this.rS.get()).ordinal()) {
            case 0:
                return Items.OAK_SAPLING;
            case 1:
                return Items.BIRCH_SAPLING;
            case eH /* 2 */:
                return Items.SPRUCE_SAPLING;
            case DE /* 3 */:
                return Items.JUNGLE_SAPLING;
            case 4:
                return Items.ACACIA_SAPLING;
            case 5:
                return Items.DARK_OAK_SAPLING;
            case 6:
                return Items.MANGROVE_PROPAGULE;
            case 7:
                return Items.CHERRY_SAPLING;
            case 8:
                return Items.PALE_OAK_SAPLING;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Block ve() throws MatchException {
        switch (((TreeFarm_ca) this.rS.get()).ordinal()) {
            case 0:
                return Blocks.OAK_LOG;
            case 1:
                return Blocks.BIRCH_LOG;
            case eH /* 2 */:
                return Blocks.SPRUCE_LOG;
            case DE /* 3 */:
                return Blocks.JUNGLE_LOG;
            case 4:
                return Blocks.ACACIA_LOG;
            case 5:
                return Blocks.DARK_OAK_LOG;
            case 6:
                return Blocks.MANGROVE_LOG;
            case 7:
                return Blocks.CHERRY_LOG;
            case 8:
                return Blocks.PALE_OAK_LOG;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item vf() throws MatchException {
        switch (((TreeFarm_ca) this.rS.get()).ordinal()) {
            case 0:
                return Items.OAK_LOG;
            case 1:
                return Items.BIRCH_LOG;
            case eH /* 2 */:
                return Items.SPRUCE_LOG;
            case DE /* 3 */:
                return Items.JUNGLE_LOG;
            case 4:
                return Items.ACACIA_LOG;
            case 5:
                return Items.DARK_OAK_LOG;
            case 6:
                return Items.MANGROVE_LOG;
            case 7:
                return Items.CHERRY_LOG;
            case 8:
                return Items.PALE_OAK_LOG;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Block vg() throws MatchException {
        switch (((TreeFarm_ca) this.rS.get()).ordinal()) {
            case 0:
                return Blocks.OAK_LEAVES;
            case 1:
                return Blocks.BIRCH_LEAVES;
            case eH /* 2 */:
                return Blocks.SPRUCE_LEAVES;
            case DE /* 3 */:
                return Blocks.JUNGLE_LEAVES;
            case 4:
                return Blocks.ACACIA_LEAVES;
            case 5:
                return Blocks.DARK_OAK_LEAVES;
            case 6:
                return Blocks.MANGROVE_LEAVES;
            case 7:
                return Blocks.CHERRY_LEAVES;
            case 8:
                return Blocks.PALE_OAK_LEAVES;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Item vh() throws MatchException {
        switch (((TreeFarm_ca) this.rS.get()).ordinal()) {
            case 0:
                return Items.OAK_LEAVES;
            case 1:
                return Items.BIRCH_LEAVES;
            case eH /* 2 */:
                return Items.SPRUCE_LEAVES;
            case DE /* 3 */:
                return Items.JUNGLE_LEAVES;
            case 4:
                return Items.ACACIA_LEAVES;
            case 5:
                return Items.DARK_OAK_LEAVES;
            case 6:
                return Items.MANGROVE_LEAVES;
            case 7:
                return Items.CHERRY_LEAVES;
            case 8:
                return Items.PALE_OAK_LEAVES;
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    private boolean vi(Block block) {
        return this.rS.get() == TreeFarm_ca.hk ? (block.equals(Blocks.GRASS_BLOCK) || block.equals(Blocks.DIRT) || block.equals(Blocks.COARSE_DIRT) || block.equals(Blocks.PODZOL) || block.equals(Blocks.MYCELIUM) || block.equals(Blocks.MUD)) ? 1: 0: (block.equals(Blocks.GRASS_BLOCK) || block.equals(Blocks.DIRT) || block.equals(Blocks.COARSE_DIRT) || block.equals(Blocks.PODZOL) || block.equals(Blocks.MYCELIUM)) ? 1: 0;
    }

    private boolean vj(Block block) {
        return block.equals(ve());
    }

    private boolean vk(Block block) {
        return block.equals(vg());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        vo();
        this.oY = TreeFarm_bZ.Ei;
        this.hC = 0;
        vp();
        vx((String) wm(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class), "\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(String.valueOf(this.pP.get()), String.valueOf(this.rS.get())) /* invoke-custom */);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [boolean, int] */
    private boolean vl() {
        FindItemResult a = InvUtils.find(itemStack -> {
            return itemStack.getItem() instanceof AxeItem;
        });
        if (!a.found()) {
            return 0;
        }
        ItemStack b = this.mc.player.getInventory().getStack(a.slot());
        return !b.isDamageable() ? 0: b.getMaxDamage() - b.getDamage() <= ((Integer) this.AutoMine.get()).intValue() ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v38, types: [boolean, int] */
    private void vm() {
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.EXPERIENCE_BOTTLE;
        FindItemResult f = InvUtils.find(class_1792VarArr);
        if (!f.found()) {
            vy("No XP bottle found! Stopping.");
            vn();
            toggle();
            return;
        }
        if (this.BV == -1) {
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
                        this.BV = a;
                        break;
                    }
                }
            }
            InvUtils.move().from(f.slot()).toOffhand();
            this.FL = 3;
            return;
        }
        if (!this.mc.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
            Item[] class_1792VarArr2 = new Item[1];
            class_1792VarArr2[0] = Items.EXPERIENCE_BOTTLE;
            FindItemResult c = InvUtils.find(class_1792VarArr2);
            if (!c.found()) {
                vy("No XP bottle found! Stopping.");
                vn();
                toggle();
                return;
            } else {
                InvUtils.move().from(c.slot()).toOffhand();
                this.FL = 3;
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
        this.tS += 1;
        vx((String) wn(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.tS) /* invoke-custom */);
        FindItemResult h = InvUtils.find(itemStack2 -> {
            return itemStack2.getItem() instanceof AxeItem;
        });
        if (h.found()) {
            ItemStack d = this.mc.player.getInventory().getStack(h.slot());
            int e = d.getMaxDamage() - d.getDamage();
            if (e >= ((Integer) this.lK.get()).intValue()) {
                vx((String) wo(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(e) /* invoke-custom */);
                vn();
                this.tS = 0;
                this.vv = 0;
            }
        }
        this.FL = 0;
    }

    private void vn() {
        if (this.BV != -1) {
            InvUtils.move().from(this.BV).toOffhand();
            this.BV = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void onDeactivate() {
        vL();
        this.pm = 0;
        this.ju = 0;
        this.pN = null;
        vx("AutoTreeFarmer deactivated!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v42, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v61, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v65, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v69, types: [boolean, int] */
    private void vo() {
        this.pZ = 0;
        this.vv = 0;
        this.FL = 0;
        this.BV = -1;
        this.tS = 0;
        this.nA.clear();
        this.be = 0;
        this.qt = 0;
        this.Gg = 0;
        this.zi = 0;
        this.fD = 0;
        this.jz = 0;
        this.DT = 0;
        this.wg.clear();
        this.V = 0;
        this.CZ = System.currentTimeMillis();
        this.hC = 0;
        this.EY = 0;
        this.uy = 0;
        this.bB = 0;
        this.pm = 0;
        this.ju = 0;
        this.rR = 0;
        this.pN = null;
        this.dw = 0;
        this.lb = 0;
    }

    private void vp() {
        this.kb = System.currentTimeMillis();
        this.nE = null;
        this.mB = -1;
        this.av = System.currentTimeMillis();
        this.Em = 0;
        this.iw = 0;
    }

    private void vq() {
        if (((Boolean) this.zA.get()).booleanValue()) {
            long a = System.currentTimeMillis();
            int i = 0;
            if (this.nE != this.oY) {
                this.nE = this.oY;
                this.kb = a;
                i = 1;
            }
            if (this.mB != this.be) {
                this.mB = this.be;
                i = 1;
            }
            if (this.oY == TreeFarm_bZ.gz && (this.Em != this.EY || this.iw != this.uy)) {
                this.Em = this.EY;
                this.iw = this.uy;
                i = 1;
            }
            if (i != 0) {
                this.av = a;
            }
            if (a - this.av > ((long) ((Integer) this.gg.get()).intValue()) * 1000L) {
                vr();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean, int] */
    private void vr() {
        vy("Stuck detected! Attempting recovery...");
        this.pN = null;
        switch (this.oY.ordinal()) {
            case eH /* 2 */:
                vT();
                this.oY = TreeFarm_bZ.mi;
                break;
            case DE /* 3 */:
                if (!vW()) {
                    this.oY = TreeFarm_bZ.nH;
                } else {
                    vX();
                    this.oY = TreeFarm_bZ.gz;
                }
                break;
            case 4:
                if (this.be >= this.nA.size()) {
                    this.oY = TreeFarm_bZ.cN;
                } else {
                    Block b = vd().getBlock();
                    int i = 0;
                    BlockPos[] class_2338VarArrVa = va(this.nA.get(this.be));
                    int length = class_2338VarArrVa.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            BlockPos a = class_2338VarArrVa[i2];
                            if (this.mc.world.getBlockState(a).getBlock().equals(b)) {
                                i = 1;
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (i != 0) {
                        vT();
                        this.oY = TreeFarm_bZ.mi;
                    } else {
                        this.oY = TreeFarm_bZ.mi;
                    }
                }
                break;
            case 5:
                vT();
                this.oY = TreeFarm_bZ.mi;
                break;
            default:
                this.oY = TreeFarm_bZ.Ei;
                this.hC = 0;
                break;
        }
        this.av = System.currentTimeMillis();
        this.Gg = 0;
        this.qt = 0;
        this.bB = 1;
    }

    private double vs() {
        return 1.0d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean vt() {
        return 0;
    }

    private int vu(int baseDelay) {
        return (vt() && this.bB) ? 0: Math.max(1, (int) Math.round(((double) baseDelay) * vs()));
    }

    private int vv() {
        return vu(1);
    }

    private int vw(int baseDelay) {
        int b = vu(baseDelay);
        int c = (int) Math.round(1.0d * vs());
        return (b + this.uQ.nextInt((c * 2) + 1)) - c;
    }

    private void vx(String message) {
        if (((Boolean) this.sL.get()).booleanValue()) {
            info(message, new Object[0]);
        }
    }

    private void vy(String message) {
        if (((Boolean) this.sL.get()).booleanValue()) {
            warning(message, new Object[0]);
        }
    }

    private long vz() {
        if (this.mc.getNetworkHandler() == null) {
            return 0L;
        }
        PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
        return a != null ? a.getLatency() : 0L;
    }

    private int vA() {
        int f;
        long e = vz();
        if (e < 50L) {
            f = 2;
        } else if (e < 100L) {
            f = 3;
        } else if (e < 200L) {
            f = 5;
        } else {
            f = e < 300L? 8: 12;
        }
        return f + ((Integer) this.ad.get()).intValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v41, types: [boolean, int] */
    @EventHandler
    private void vB(TickEvent.Pre event) throws MatchException {
        int iVw;
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        vq();
        if (this.DT) {
            this.jz -= 1;
            if (this.jz > 0) {
                return;
            } else {
                this.DT = 0;
            }
        }
        if (this.ju) {
            vC();
            return;
        }
        if (this.oY == TreeFarm_bZ.gz && !this.wg.isEmpty()) {
            this.wg.removeIf(pos -> {
                return this.mc.world.getBlockState(pos).isAir();
            });
            if (!this.wg.isEmpty()) {
                FindItemResult a = InvUtils.find(itemStack -> {
                    return itemStack.getItem() instanceof AxeItem;
                });
                if (a.found()) {
                    InvUtils.swap(a.slot(), 0);
                }
                BlockPos b = this.wg.get(0);
                if (((Boolean) this.hD.get()).booleanValue()) {
                    Rotations.rotate(Rotations.getYaw(Vec3d.ofCenter(b)), Rotations.getPitch(Vec3d.ofCenter(b)), 50, () -> {
                        BlockUtils.breakBlock(b, 1);
                    });
                } else {
                    BlockUtils.breakBlock(b, 1);
                }
            }
        }
        this.qt += 1;
        vG(Items.BONE_MEAL, 5);
        vG(vd(), 4);
        if (this.oY != TreeFarm_bZ.iV && this.zi) {
            vL();
        }
        if (this.bB) {
            iVw = vt() ? 1: vv();
        } else {
            iVw = vw(2);
        }
        int d = iVw;
        if (this.qt >= d) {
            if (!this.bB && vE()) {
                vF();
                return;
            }
            this.qt = 0;
            if (this.Gg > 0) {
                this.Gg -= 1;
            } else {
                vR();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void vC() {
        if (this.rR > 0) {
            this.rR -= 1;
            return;
        }
        int i = 0;
        int e = 0;
        while (true) {
            if (e >= this.mc.player.getInventory().size()) {
                break;
            }
            ItemStack c = this.mc.player.getInventory().getStack(e);
            if (!c.isEmpty() && vD(c.getItem())) {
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
                    this.rR = 3;
                    break;
                }
            }
            e++;
        }
        if (i == 0) {
            this.ju = 0;
            this.pm = 0;
            vx("Auto drop completed.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    private boolean vD(Item item) {
        return (item == vf() || item == vh() || item == Items.STICK) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    private boolean vE() {
        return (this.uQ.nextDouble() * 100.0d >= DJ * vs() || this.DT || this.V <= 3L) ? 0: 1;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    private void vF() {
        this.DT = 1;
        int a = (int) Math.round(3.0d * vs());
        this.jz = this.uQ.nextInt(a) + Math.max(1, (int) (5.0d * vs()));
        this.V = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0118, code lost:
    
        r8.mc.interactionManager.clickSlot(r8.mc.player.currentScreenHandler.syncId, r14, 0, net.minecraft.screen.slot.SlotActionType.QUICK_MOVE, r8.mc.player);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void vG(net.minecraft.item.Item r9, int r10) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.TreeFarm.vG(net.minecraft.item.Item, int):void");
    }

    private void vH() {
        long a = System.currentTimeMillis();
        if (a - this.CZ < 150L) {
            this.V += 1;
        } else {
            this.V = 0;
        }
        this.CZ = a;
    }

    private void vI(BlockPos pos) {
        if (this.uQ.nextDouble() * 100.0d < bx) {
            vJ(pos.add(this.uQ.nextInt(3) - 1L, this.uQ.nextBoolean() ? -1: 0, this.uQ.nextInt(3) - 1));
        } else {
            vJ(pos);
        }
    }

    private void vJ(BlockPos pos) {
        Vec3d b = Vec3d.ofCenter(pos);
        Vec3d c = b.add((this.uQ.nextDouble() - 0.5d) * uo, (this.uQ.nextDouble() - 0.5d) * uo * 0.5d, (this.uQ.nextDouble() - 0.5d) * uo);
        double d = Rotations.getYaw(c);
        double e = Rotations.getPitch(c);
        Rotations.rotate(d, e, 50, () -> {
        });
        if (((Boolean) this.DripstoneESP_aA.get()).booleanValue()) {
            this.mc.player.setYaw((float) d);
            this.mc.player.setPitch((float) e);
        }
    }

    private Direction vK(BlockPos pos) {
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
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    private void vL() {
        if (this.zi) {
            KeyBinding.setKeyPressed(this.mc.options.jumpKey.getDefaultKey(), 0);
            this.zi = 0;
        }
    }

    private void vM() {
        this.nA.clear();
        BlockPos e = this.mc.player.getBlockPos();
        for (int d = -((Integer) this.kc.get()).intValue(); d <= ((Integer) this.kc.get()).intValue(); d++) {
            for (int c = -((Integer) this.kc.get()).intValue(); c <= ((Integer) this.kc.get()).intValue(); c++) {
                int b = -1;
                while (true) {
                    if (b <= 1) {
                        BlockPos a = e.add(d, b, c);
                        if (vN(a)) {
                            this.nA.add(a);
                            break;
                        }
                        b++;
                    }
                }
            }
        }
        Collections.shuffle(this.nA, this.uQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [boolean, int] */
    private boolean vN(BlockPos pos) {
        BlockPos[] d = va(pos);
        int e = 0;
        int i = 0;
        Block g = vd().getBlock();
        int length = d.length;
        for (int i2 = 0; i2 < length; i2++) {
            BlockPos b = d[i2];
            if (vi(this.mc.world.getBlockState(b.down()).getBlock())) {
                e++;
            }
            Block a = this.mc.world.getBlockState(b).getBlock();
            if (a.equals(Blocks.AIR) || a.equals(g) || vj(a)) {
                i = 1;
            }
        }
        return (e != d.length || i == 0) ? 0: 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    private boolean vO() throws MatchException {
        Item c = vd();
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() == c) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    private boolean vP() {
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() == Items.BONE_MEAL) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean vQ() {
        return (this.oY == TreeFarm_bZ.zN || this.oY == TreeFarm_bZ.DX || this.oY == TreeFarm_bZ.qp || this.oY == TreeFarm_bZ.bo || this.oY == TreeFarm_bZ.pd || this.oY == TreeFarm_bZ.Gk || this.oY == TreeFarm_bZ.mS || this.oY == TreeFarm_bZ.fO || this.oY == TreeFarm_bZ.tF) ? 1: 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02c3  */
    /* JADX WARN: Type inference failed for: r1v254, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v315, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v324, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v347, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v357, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void vR() throws java.lang.MatchException {
        /*
            Method dump skipped, instruction units count: 2386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.TreeFarm.vR():void");
    }

    private void vS() {
        vx("Analyzing current farm state...");
        vM();
        if (this.nA.isEmpty()) {
            vx("No valid farm positions found.");
            this.oY = TreeFarm_bZ.cN;
        } else {
            this.be = 0;
            this.oY = TreeFarm_bZ.mi;
            vx((String) wr(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.nA.size()) /* invoke-custom */);
        }
    }

    /* JADX WARN: Type inference failed for: r1v18, types: [boolean, int] */
    private void vT() {
        this.be += 1;
        this.fD = 0;
        this.wg.clear();
        this.EY = 0;
        this.uy = 0;
        this.pN = null;
        this.bB = 1;
        if (this.be >= this.nA.size()) {
            this.be = 0;
            vM();
            if (this.nA.isEmpty()) {
                this.oY = TreeFarm_bZ.cN;
            }
        }
        vx((String) ws(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(this.be + 1, this.nA.size()) /* invoke-custom */);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v122, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v126, types: [boolean, int] */
    private boolean vU() {
        if (this.be >= this.nA.size()) {
            return 1;
        }
        BlockPos e = this.nA.get(this.be);
        BlockPos[] f = va(e);
        int length = f.length;
        for (int i = 0; i < length; i++) {
            BlockPos a = f[i];
            if (vj(this.mc.world.getBlockState(a).getBlock())) {
                vx((String) wt(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.be + 1) /* invoke-custom */);
                vX();
                this.oY = TreeFarm_bZ.gz;
                this.Gg = 0;
                return 0;
            }
        }
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = vd();
        FindItemResult g = InvUtils.find(class_1792VarArr);
        if (!g.found()) {
            vy("No saplings found! Disabling module.");
            this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f));
            toggle();
            return 1;
        }
        List<BlockPos> h = new ArrayList<>();
        int i2 = 0;
        Block j = vd().getBlock();
        int length2 = f.length;
        for (int i3 = 0; i3 < length2; i3++) {
            BlockPos c = f[i3];
            if (!vi(this.mc.world.getBlockState(c.down()).getBlock())) {
                vy((String) wv(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.be + 1) /* invoke-custom */);
                return 1;
            }
            Block b = this.mc.world.getBlockState(c).getBlock();
            if (b.equals(Blocks.AIR)) {
                h.add(c);
            } else if (b.equals(j)) {
                i2++;
            }
        }
        if (h.isEmpty()) {
            vx((String) wu(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(this.be + 1L, i2) /* invoke-custom */);
            return 1;
        }
        Collections.shuffle(h, this.uQ);
        for (BlockPos d : h) {
            this.lL = d;
            if (this.mc.player.getEntityPos().distanceTo(new Vec3d(((double) d.getX()) + 0.5d, d.getY(), ((double) d.getZ()) + 0.5d)) <= ((double) ((Integer) this.kc.get()).intValue()) + 1.5d) {
                if (((Boolean) this.hD.get()).booleanValue()) {
                    vI(d);
                }
                if (this.Gg <= 0) {
                    InvUtils.swap(g.slot(), 0);
                    this.mc.getNetworkHandler().sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(d.down()).add(0.0d, 0.5d, 0.0d), Direction.UP, d.down(), 0), 0));
                    this.Gg = vw(1);
                    vH();
                }
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v62, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v76, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8, types: [boolean, int] */
    private boolean vV() {
        if (!((Boolean) this.BH.get()).booleanValue()) {
            vL();
            return 1;
        }
        if (this.be >= this.nA.size()) {
            vL();
            return 1;
        }
        Item[] class_1792VarArr = new Item[1];
        class_1792VarArr[0] = Items.BONE_MEAL;
        FindItemResult b = InvUtils.find(class_1792VarArr);
        if (!b.found()) {
            vy("No bone meal found!");
            vL();
            return 1;
        }
        Block c = vd().getBlock();
        BlockPos d = null;
        BlockPos[] class_2338VarArrVa = va(this.nA.get(this.be));
        int length = class_2338VarArrVa.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            BlockPos a = class_2338VarArrVa[i];
            if (this.mc.world.getBlockState(a).getBlock() == c) {
                d = a;
                break;
            }
            i++;
        }
        if (d == null) {
            vL();
            return 1;
        }
        if (this.mc.player.getEntityPos().distanceTo(new Vec3d(((double) d.getX()) + 0.5d, d.getY(), ((double) d.getZ()) + 0.5d)) > ((double) ((Integer) this.kc.get()).intValue()) + 1.5d) {
            vL();
            return 1;
        }
        this.lL = d;
        if (((Boolean) this.hD.get()).booleanValue()) {
            vI(d);
        }
        InvUtils.swap(b.slot(), 0);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(new Vec3d(((double) d.getX()) + 0.5d, ((double) d.getY()) + 0.5d, ((double) d.getZ()) + 0.5d), Direction.UP, d, 0));
        vH();
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    private boolean vW() {
        if (this.be >= this.nA.size()) {
            return 1;
        }
        BlockPos[] class_2338VarArrVa = va(this.nA.get(this.be));
        int length = class_2338VarArrVa.length;
        for (int i = 0; i < length; i++) {
            BlockPos a = class_2338VarArrVa[i];
            if (vj(this.mc.world.getBlockState(a).getBlock())) {
                return 1;
            }
        }
        return 0;
    }

    private void vX() {
        vY(this.be);
    }

    private void vY(int farmIndex) {
        this.wg.clear();
        this.EY = 0;
        this.uy = 0;
        this.pN = null;
        if (farmIndex >= this.nA.size()) {
            return;
        }
        BlockPos[] class_2338VarArrVa = va(this.nA.get(farmIndex));
        int length = class_2338VarArrVa.length;
        for (int i = 0; i < length; i++) {
            BlockPos d = class_2338VarArrVa[i];
            for (int c = 1; c <= 25L; c++) {
                BlockPos a = d.up(c);
                Block b = this.mc.world.getBlockState(a).getBlock();
                if (vj(b)) {
                    this.wg.add(a);
                    this.EY += 1;
                } else if (vk(b) || b.equals(Blocks.AIR)) {
                }
            }
        }
        this.wg.sort((a2, b2) -> {
            return Integer.compare(a2.getY(), b2.getY());
        });
        vx((String) ww(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.EY) /* invoke-custom */);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    private boolean vZ() {
        if (this.be >= this.nA.size()) {
            vx("All farms processed.");
            return 1;
        }
        FindItemResult a = InvUtils.find(itemStack -> {
            return itemStack.getItem() instanceof AxeItem;
        });
        if (!a.found()) {
            ChatUtils.warning("No axe found!", new Object[0]);
            return 1;
        }
        this.wg.removeIf(pos -> {
            return this.mc.world.getBlockState(pos).isAir();
        });
        if (this.wg.isEmpty()) {
            vx((String) wx(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(this.uy, this.EY) /* invoke-custom */);
            this.pN = null;
            return 1;
        }
        return 0;
    }

    public String getInfoString() {
        if (this.DT) {
            return "Paused (Human-like)";
        }
        if (this.vv) {
            return "Repairing axe...";
        }
        if (this.ju) {
            return "Auto dropping items...";
        }
        String a = this.pP.get() == TreeFarm_bY.ly ? "1x1" : "2x2";
        String b = this.oY.toString().toLowerCase().replace("_", " ");
        if (this.oY == TreeFarm_bZ.gz && this.EY > 0) {
            b = (String) wz(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, Integer.TYPE, Integer.TYPE), "\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(b, this.uy, this.EY) /* invoke-custom */;
        }
        return (String) wy(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(a, b, this.be + 1, this.nA.size()) /* invoke-custom */;
    }
}
