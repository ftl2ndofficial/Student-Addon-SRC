package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemListSetting;
import meteordevelopment.meteorclient.settings.ItemSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.Registries;

/* JADX INFO: compiled from: AutoMinePlus.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoMinePlus.class */
public class AutoMinePlus extends Module {
    private final SettingGroup bE;
    private final SettingGroup uX;
    private final SettingGroup q;
    private final Setting<Item> rY;
    private final Setting<Boolean> dd;
    private final Setting<Item> Fr;
    private final Setting<Integer> oy;
    private final Setting<Integer> bP;
    private final Setting<Integer> zR;
    private final Setting<Integer> xW;
    private final Setting<Integer> Cq;
    private final Setting<Integer> nk;
    private final Setting<Integer> kO;
    private final Setting<Integer> nn;
    private final Setting<Integer> aQ;
    private final SettingGroup ed;
    private final Setting<Boolean> DS;
    private final Setting<Integer> oO;
    private final Setting<Integer> qO;
    private final Setting<Integer> hB;
    private final Setting<List<Item>> bX;
    private AutoMinePlus_N tm;
    private int qj;
    private int cd;
    private int AQ;
    private List<Integer> hV;
    private int xo;
    private boolean ss;
    private BlockPos sh;
    private BlockPos ba;
    private int am;
    private int pz;
    private int AJ;
    private final Set<BlockPos> Dg;
    private AutoMinePlus_N Dx;
    private int DA;
    private static final int ot = 400;
    private static CallSite eg(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "AutoMine Cycle: stuck at ";
        objArr[1] = ", resetting to IDLE.";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite eh(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "#mine ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v193, types: [boolean, int] */
    public AutoMinePlus() {
        super(StudentAddon_o.ql, "AutoMinePuls", "Mine, repair, sell, and storage automation cycle.");
        this.bE = this.settings.getDefaultGroup();
        this.uX = this.settings.createGroup("Shop Settings");
        this.q = this.settings.createGroup("Trash Items");
        this.rY = this.SpawnerESP.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("mine-block")).description("Ore block for Baritone #mine (always an ore block: DIAMOND_ORE, IRON_ORE...) — used for mining, not for counting.")).defaultValue(Items.DIAMOND_ORE)).build());
        this.dd = this.SpawnerESP.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-detect-drop")).description("Auto-detect: Silk Touch in hotbar → count ore blocks; no Silk Touch → count dropped items (DIAMOND, RAW_IRON...).")).defaultValue(Boolean.valueOf(1))).build());
        this.Fr = this.SpawnerESP.add(((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("collect-item")).description("Item to count/store when auto-detect is off. E.g. DIAMOND for Fortune, DIAMOND_ORE for Silk Touch.")).defaultValue(Items.DIAMOND)).visible(() -> {
            return !((Boolean) this.dd.get()).booleanValue() ? 1: 0;
        })).build());
        this.oy = this.SpawnerESP.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("collect-amount")).description("Amount of items to collect before stopping and starting storage distribution.")).defaultValue(Integer.valueOf(27))).min(1).sliderMax(64).build());
        this.bP = this.SpawnerESP.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("keep-amount")).description("Number of items to keep on hand after storing in the Shulker (27–64 to continue distribution).")).defaultValue(Integer.valueOf(27))).min(27).sliderMax(64).build());
        this.zR = this.SpawnerESP.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("action-delay")).description("Delay (ticks) between slot click actions.")).defaultValue(Integer.valueOf(5))).min(1).sliderMax(20).build());
        this.xW = this.SpawnerESP.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("repair-wait-limit")).description("Max ticks to wait for repair (mending) before forcing a return to mining.")).defaultValue(Integer.valueOf(100))).min(20).sliderMax(400).build());
        this.Cq = this.uX.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("shop-category-slot")).description("Ender Chest category slot in /shop (0-indexed).")).defaultValue(Integer.valueOf(11))).min(0).sliderMax(53).build());
        this.nk = this.uX.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("shop-enderchest-slot")).description("Ender Chest item slot in shop (0-indexed).")).defaultValue(Integer.valueOf(9))).min(0).sliderMax(53).build());
        this.kO = this.uX.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("shop-shulker-slot")).description("Shulker Box item slot in shop (0-indexed).")).defaultValue(Integer.valueOf(17))).min(0).sliderMax(53).build());
        this.nn = this.uX.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("shop-confirm-slot")).description("Purchase confirm slot in shop (0-indexed).")).defaultValue(Integer.valueOf(23))).min(0).sliderMax(53).build());
        this.aQ = this.uX.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("shop-back-slot")).description("Back/previous page slot in shop (0-indexed).")).defaultValue(Integer.valueOf(21))).min(0).sliderMax(53).build());
        this.ed = this.settings.createGroup("Auto Mending (EXP)");
        this.DS = this.ed.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-buy-exp")).description("Automatically check and buy 2 stacks of EXP into slots 6 and 7.")).defaultValue(Boolean.valueOf(1L))).build());
        this.oO = this.ed.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("durability-threshold")).description("Buy EXP when a hotbar tool's durability remaining drops below this percent.")).defaultValue(Integer.valueOf(20))).min(1).sliderMax(100).build());
        this.qO = this.ed.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("xp-slot-1")).description("Hotbar slot holding EXP stack 1 (default 6, i.e. index 5).")).defaultValue(Integer.valueOf(5))).min(0).sliderMax(8).build());
        this.hB = this.ed.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("xp-slot-2")).description("Hotbar slot holding EXP stack 2 (default 7, i.e. index 6).")).defaultValue(Integer.valueOf(6))).min(0).sliderMax(8).build());
        SettingGroup settingGroup = this.q;
        ItemListSetting.Builder builder = (ItemListSetting.Builder) ((ItemListSetting.Builder) new ItemListSetting.Builder().name("trash-items")).description("Trash items that will be shift-clicked into the /sell GUI to sell.");
        Item[] class_1792VarArr = new Item[19];
        class_1792VarArr[0] = Items.COBBLESTONE;
        class_1792VarArr[1] = Items.DIRT;
        class_1792VarArr[2] = Items.SAND;
        class_1792VarArr[3] = Items.GRAVEL;
        class_1792VarArr[4] = Items.STONE;
        class_1792VarArr[5] = Items.NETHERRACK;
        class_1792VarArr[6] = Items.DIORITE;
        class_1792VarArr[7] = Items.ANDESITE;
        class_1792VarArr[8] = Items.GRANITE;
        class_1792VarArr[9] = Items.COBBLED_DEEPSLATE;
        class_1792VarArr[10] = Items.DEEPSLATE;
        class_1792VarArr[11] = Items.ROTTEN_FLESH;
        class_1792VarArr[12] = Items.BONE;
        class_1792VarArr[13] = Items.ARROW;
        class_1792VarArr[14] = Items.GUNPOWDER;
        class_1792VarArr[15] = Items.STRING;
        class_1792VarArr[16] = Items.SPIDER_EYE;
        class_1792VarArr[17] = Items.BLAZE_ROD;
        class_1792VarArr[18] = Items.ENDER_PEARL;
        this.bX = settingGroup.add(builder.defaultValue(class_1792VarArr).build());
        this.tm = AutoMinePlus_N.gH;
        this.qj = 0;
        this.cd = 0;
        this.AQ = -1;
        this.hV = new ArrayList();
        this.xo = 0;
        this.ss = 0;
        this.sh = null;
        this.ba = null;
        this.am = 0;
        this.pz = 0;
        this.AJ = 0;
        this.Dg = new HashSet();
        this.Dx = AutoMinePlus_N.gH;
        this.DA = 0;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.tm = AutoMinePlus_N.gH;
        this.qj = 0;
        this.Dg.clear();
        this.Dx = AutoMinePlus_N.gH;
        this.DA = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        ChatUtils.sendPlayerMsg("#stop");
        if (this.mc.options == null || this.mc.options.attackKey == null) {
            return;
        }
        this.mc.options.attackKey.setPressed(0);
    }

    public String getInfoString() {
        return this.tm.name();
    }

    /* JADX WARN: Type inference failed for: r1v132, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v306, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v51, types: [boolean, int] */
    @EventHandler
    private void dA(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.tm == this.Dx) {
            this.DA += 1;
            if (this.DA >= 400L) {
                ChatUtils.warning((String) eg(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001\u0002").dynamicInvoker().invoke(String.valueOf(this.tm)) /* invoke-custom */, new Object[0]);
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                this.tm = AutoMinePlus_N.gH;
                this.DA = 0;
            }
        } else {
            this.Dx = this.tm;
            this.DA = 0;
        }
        if (this.qj > 0) {
            this.qj -= 1;
            return;
        }
        switch (this.tm.ordinal()) {
            case 0:
                this.tm = AutoMinePlus_N.to;
                break;
            case 1:
                if (!dO()) {
                    this.tm = AutoMinePlus_N.to;
                } else {
                    this.tm = AutoMinePlus_N.pI;
                }
                break;
            case 2:
                this.am = dU();
                if (((Boolean) this.DS.get()).booleanValue() && dY()) {
                    this.tm = dV() ? AutoMinePlus_N.os : AutoMinePlus_N.tT;
                } else {
                    this.tm = AutoMinePlus_N.eB;
                }
                break;
            case 3:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                ChatUtils.sendPlayerMsg("/sell");
                this.qj = 40;
                this.tm = AutoMinePlus_N.CO;
                break;
            case 4:
                if (!(this.mc.currentScreen instanceof HandledScreen)) {
                    this.tm = AutoMinePlus_N.tT;
                } else {
                    ScreenHandler c = this.mc.currentScreen.getScreenHandler();
                    int d = c.slots.size() - 36;
                    int i = 0;
                    int[] iArr = new int[2];
                    iArr[0] = ((Integer) this.qO.get()).intValue();
                    iArr[1] = ((Integer) this.hB.get()).intValue();
                    int length = iArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            int b = iArr[i2];
                            int a = d + (27) + b;
                            if (a >= c.slots.size() || !c.getSlot(a).hasStack() || c.getSlot(a).getStack().getItem() == Items.EXPERIENCE_BOTTLE) {
                                i2++;
                            } else {
                                this.mc.interactionManager.clickSlot(c.syncId, a, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                                this.qj = ((Integer) this.zR.get()).intValue();
                                i = 1;
                            }
                        }
                    }
                    if (i == 0) {
                        this.mc.player.closeHandledScreen();
                        this.qj = 15;
                        this.tm = AutoMinePlus_N.tT;
                    }
                }
                break;
            case 5:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                ChatUtils.sendPlayerMsg("/shop");
                this.qj = 40;
                this.tm = AutoMinePlus_N.uY;
                break;
            case 6:
                if (dG(AutoMinePlus_N.tT)) {
                    if (!dE(Items.EXPERIENCE_BOTTLE)) {
                        this.qj = 10;
                    } else {
                        this.qj = ((Integer) this.zR.get()).intValue() * 4L;
                        this.tm = AutoMinePlus_N.xt;
                    }
                    break;
                }
                break;
            case 7:
                if (dG(AutoMinePlus_N.tT)) {
                    if (!dE(Items.EXPERIENCE_BOTTLE)) {
                        this.qj = 10;
                    } else {
                        this.qj = ((Integer) this.zR.get()).intValue() * 4;
                        this.tm = AutoMinePlus_N.sM;
                    }
                    break;
                }
                break;
            case 8:
                if (dG(AutoMinePlus_N.tT)) {
                    if (dU() < 128L) {
                        dF(((Integer) this.nn.get()).intValue());
                        this.qj = ((Integer) this.zR.get()).intValue() * 3L;
                    } else {
                        this.mc.player.closeHandledScreen();
                        this.qj = 15;
                        this.tm = AutoMinePlus_N.eB;
                    }
                    break;
                }
                break;
            case 9:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                ChatUtils.sendPlayerMsg((String) eh(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(Registries.ITEM.getId((Item) this.rY.get()).toString()) /* invoke-custom */);
                this.qj = 60;
                this.tm = AutoMinePlus_N.xJ;
                break;
            case 10:
                if (!dN()) {
                    if (dL() >= ((Integer) this.oy.get()).intValue()) {
                        this.tm = AutoMinePlus_N.n;
                    }
                } else if (dO()) {
                    this.tm = AutoMinePlus_N.n;
                }
                int f = dU();
                if (f < this.am || this.mc.player.getMainHandStack().getItem() == Items.EXPERIENCE_BOTTLE) {
                    ChatUtils.sendPlayerMsg("#stop");
                    this.pz = 0;
                    this.tm = AutoMinePlus_N.cj;
                }
                this.am = f;
                break;
            case 11:
                int g = dU();
                if (g >= this.am) {
                    this.pz += 1;
                }
                this.am = g;
                if (this.pz >= ((Integer) this.xW.get()).intValue() || g == 0) {
                    this.tm = AutoMinePlus_N.eB;
                }
                break;
            case 12:
                ChatUtils.sendPlayerMsg("#stop");
                this.qj = 40;
                this.tm = AutoMinePlus_N.eu;
                break;
            case 13:
                this.tm = dP() ? AutoMinePlus_N.dL : AutoMinePlus_N.oC;
                break;
            case 14:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                ChatUtils.sendPlayerMsg("/sell");
                this.qj = 40;
                this.tm = AutoMinePlus_N.mW;
                break;
            case 15:
                if (!(this.mc.currentScreen instanceof HandledScreen)) {
                    this.tm = AutoMinePlus_N.oC;
                } else if (!dC((HandledScreen) this.mc.currentScreen)) {
                    this.mc.player.closeHandledScreen();
                    this.qj = 15;
                    this.tm = AutoMinePlus_N.oC;
                }
                break;
            case 16:
                dB();
                break;
            case 17:
                if (dR() != -1L) {
                    this.tm = AutoMinePlus_N.tL;
                } else {
                    this.tm = dQ() ? AutoMinePlus_N.le : AutoMinePlus_N.tI;
                }
                break;
            case 18:
                int h = dR();
                if (h != -1) {
                    InvUtils.swap(h, 0);
                    this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
                    this.qj = 4;
                } else {
                    this.tm = AutoMinePlus_N.pI;
                }
                break;
            case 19:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                ChatUtils.sendPlayerMsg("/sell");
                this.qj = 40;
                this.tm = AutoMinePlus_N.BN;
                break;
            case 20:
                if (!(this.mc.currentScreen instanceof HandledScreen)) {
                    this.tm = AutoMinePlus_N.tI;
                } else {
                    ScreenHandler k = this.mc.currentScreen.getScreenHandler();
                    int l = k.slots.size() - 36L;
                    int i3 = 0;
                    int[] iArr2 = new int[2];
                    iArr2[0] = 7;
                    iArr2[1] = 8;
                    int length2 = iArr2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length2) {
                            int j = iArr2[i4];
                            int i5 = l + (27) + j;
                            if (i5 >= k.slots.size() || !k.getSlot(i5).hasStack()) {
                                i4++;
                            } else {
                                this.mc.interactionManager.clickSlot(k.syncId, i5, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                                this.qj = ((Integer) this.zR.get()).intValue();
                                i3 = 1;
                            }
                        }
                    }
                    if (i3 == 0) {
                        this.mc.player.closeHandledScreen();
                        this.qj = 15;
                        this.tm = AutoMinePlus_N.tI;
                    }
                }
                break;
            case 21:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                ChatUtils.sendPlayerMsg("/shop");
                this.qj = 50;
                this.tm = AutoMinePlus_N.tz;
                break;
            case 22:
                if (dG(AutoMinePlus_N.tI)) {
                    dF(((Integer) this.Cq.get()).intValue());
                    this.qj = ((Integer) this.zR.get()).intValue() * 4L;
                    this.tm = dT() ? AutoMinePlus_N.C : AutoMinePlus_N.bK;
                    break;
                }
                break;
            case 23:
                if (dG(AutoMinePlus_N.tI)) {
                    dF(((Integer) this.nk.get()).intValue());
                    this.qj = ((Integer) this.zR.get()).intValue() * 2;
                    this.tm = AutoMinePlus_N.pT;
                    break;
                }
                break;
            case 24:
                if (!dW(7)) {
                    this.tm = AutoMinePlus_N.td;
                } else {
                    this.tm = AutoMinePlus_N.dL;
                }
                break;
            case 25:
                if (dG(AutoMinePlus_N.tI)) {
                    dF(((Integer) this.nn.get()).intValue());
                    this.qj = ((Integer) this.zR.get()).intValue() * 4;
                    this.tm = AutoMinePlus_N.EK;
                    break;
                }
                break;
            case 26:
                if (dG(AutoMinePlus_N.tI)) {
                    dF(((Integer) this.GrownFarmEsp_aQ.get()).intValue());
                    this.qj = ((Integer) this.zR.get()).intValue() * 4;
                    this.tm = AutoMinePlus_N.C;
                    break;
                }
                break;
            case 27:
                if (dG(AutoMinePlus_N.tI)) {
                    dF(((Integer) this.kO.get()).intValue());
                    this.qj = ((Integer) this.zR.get()).intValue() * 2L;
                    this.tm = AutoMinePlus_N.tj;
                    break;
                }
                break;
            case 28:
                if (!dW(8)) {
                    this.tm = AutoMinePlus_N.yZ;
                } else {
                    this.tm = AutoMinePlus_N.dL;
                }
                break;
            case 29:
                if (dG(AutoMinePlus_N.tI)) {
                    dF(((Integer) this.nn.get()).intValue());
                    this.qj = ((Integer) this.zR.get()).intValue() * 4L;
                    this.tm = AutoMinePlus_N.nW;
                    break;
                }
                break;
            case 30:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                this.qj = 15;
                this.tm = AutoMinePlus_N.nt;
                break;
            case 31:
                this.sh = dK();
                if (this.sh != null) {
                    this.tm = AutoMinePlus_N.og;
                } else {
                    this.qj = 60;
                }
                break;
            case 32:
                if (this.sh != null) {
                    FindItemResult n = InvUtils.findInHotbar(s -> {
                        return eb(s);
                    });
                    if (!n.found()) {
                        toggle();
                    } else {
                        InvUtils.swap(n.slot(), 0);
                        dH(this.sh);
                        this.qj = 15;
                        this.tm = AutoMinePlus_N.dQ;
                    }
                } else {
                    this.tm = AutoMinePlus_N.nt;
                }
                break;
            case 33:
                if (this.sh == null || !ec(this.sh)) {
                    if (this.sh != null) {
                        this.Dg.add(this.sh);
                    }
                    this.sh = null;
                    this.tm = AutoMinePlus_N.nt;
                } else {
                    dJ(this.sh);
                    this.qj = 25;
                    this.tm = AutoMinePlus_N.Bx;
                }
                break;
            case 34:
                if ((this.mc.currentScreen instanceof HandledScreen) && !dD((HandledScreen) this.mc.currentScreen)) {
                    this.mc.player.closeHandledScreen();
                    this.qj = 15;
                    this.tm = AutoMinePlus_N.gl;
                }
                break;
            case 35:
                ChatUtils.sendPlayerMsg("#mine minecraft:shulker_box");
                this.AJ = 200;
                this.tm = AutoMinePlus_N.G;
                break;
            case 36:
                if (dS()) {
                    ChatUtils.sendPlayerMsg("#stop");
                    this.tm = AutoMinePlus_N.tY;
                } else {
                    int i6 = this.AJ - 1L;
                    this.AJ = i6;
                    if (i6 <= 0) {
                        this.tm = AutoMinePlus_N.wz;
                    }
                }
                break;
            case 37:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                ChatUtils.sendPlayerMsg("/sell");
                this.qj = 40;
                this.tm = AutoMinePlus_N.cq;
                break;
            case 38:
                if (!(this.mc.currentScreen instanceof HandledScreen)) {
                    this.AJ = 100;
                    this.tm = AutoMinePlus_N.G;
                } else if (!dC((HandledScreen) this.mc.currentScreen)) {
                    this.mc.player.closeHandledScreen();
                    this.qj = 15;
                    this.AJ = 100;
                    this.tm = AutoMinePlus_N.G;
                }
                break;
            case 39:
                this.ba = dK();
                if (this.ba != null) {
                    this.tm = AutoMinePlus_N.gO;
                } else {
                    this.qj = 60;
                }
                break;
            case 40:
                if (this.ba != null) {
                    FindItemResult o = InvUtils.findInHotbar(s2 -> {
                        return s2.getItem() == Items.ENDER_CHEST ? 1: 0;
                    });
                    if (!o.found()) {
                        toggle();
                    } else {
                        InvUtils.swap(o.slot(), 0);
                        dH(this.ba);
                        this.qj = 25;
                        this.tm = AutoMinePlus_N.eL;
                    }
                } else {
                    this.tm = AutoMinePlus_N.tY;
                }
                break;
            case 41:
                if (this.ba == null || this.mc.world.getBlockState(this.ba).getBlock() != Blocks.ENDER_CHEST) {
                    if (this.ba != null) {
                        this.Dg.add(this.ba);
                    }
                    this.ba = null;
                    this.tm = AutoMinePlus_N.tY;
                } else {
                    dJ(this.ba);
                    this.qj = 25;
                    this.tm = AutoMinePlus_N.jy;
                }
                break;
            case 42:
                if (this.mc.currentScreen instanceof HandledScreen) {
                    ScreenHandler q = this.mc.currentScreen.getScreenHandler();
                    int r = q.slots.size() - 36L;
                    int i7 = 0;
                    int p = r;
                    while (true) {
                        if (p < q.slots.size()) {
                            if (!eb(q.getSlot(p).getStack())) {
                                p++;
                            } else {
                                this.mc.interactionManager.clickSlot(q.syncId, p, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                                this.qj = ((Integer) this.zR.get()).intValue();
                                i7 = 1;
                            }
                        }
                    }
                    if (i7 == 0) {
                        this.mc.player.closeHandledScreen();
                        this.qj = 15;
                        this.tm = AutoMinePlus_N.Ae;
                    }
                    break;
                }
                break;
            case 43:
                this.Dg.clear();
                this.tm = AutoMinePlus_N.oC;
                break;
        }
    }

    private void dB() {
        if (dN()) {
            this.tm = AutoMinePlus_N.oP;
        }
        switch (this.cd) {
            case 0:
                this.hV.clear();
                this.xo = 0;
                this.AQ = -1;
                int e = 1;
                for (int b = 9; b <= 35L; b++) {
                    ItemStack a = this.mc.player.getInventory().getStack(b);
                    if (a.isEmpty()) {
                        this.hV.add(Integer.valueOf(b));
                    }
                }
                int d = 0;
                while (d <= 35L) {
                    ItemStack c = this.mc.player.getInventory().getStack(d);
                    if (c.getItem() == dX() && c.getCount() > e) {
                        e = c.getCount();
                        this.AQ = d < 9? d + 36L: d;
                    }
                    d++;
                }
                if (this.hV.isEmpty() || this.AQ == -1L) {
                    this.cd = 0;
                    this.tm = AutoMinePlus_N.oP;
                } else {
                    this.cd = 1;
                }
                break;
            case 1:
                this.mc.interactionManager.clickSlot(this.mc.player.playerScreenHandler.syncId, this.AQ, 0, SlotActionType.PICKUP, this.mc.player);
                this.cd = 2;
                this.qj = ((Integer) this.zR.get()).intValue();
                break;
            case 2:
                if (this.xo < this.hV.size()) {
                    this.mc.interactionManager.clickSlot(this.mc.player.playerScreenHandler.syncId, this.hV.get(this.xo).intValue(), 1, SlotActionType.PICKUP, this.mc.player);
                    this.xo += 1;
                    this.qj = ((Integer) this.zR.get()).intValue();
                } else {
                    this.cd = 3;
                }
                break;
            case 3:
                if (!this.mc.player.playerScreenHandler.getCursorStack().isEmpty()) {
                    this.mc.interactionManager.clickSlot(this.mc.player.playerScreenHandler.syncId, this.AQ, 0, SlotActionType.PICKUP, this.mc.player);
                }
                this.cd = 4;
                break;
            case 4:
                int i = 0;
                int f = 9;
                while (true) {
                    if (f <= 35L) {
                        if (this.mc.player.getInventory().getStack(f).isEmpty()) {
                            i = 1;
                        } else {
                            f++;
                        }
                    }
                }
                if (i != 0) {
                    this.cd = 0;
                    this.AQ = -1;
                    this.hV.clear();
                    this.xo = 0;
                    this.qj = ((Integer) this.zR.get()).intValue();
                } else {
                    this.cd = 0;
                    this.tm = AutoMinePlus_N.oP;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [boolean, int] */
    private boolean dC(HandledScreen<?> screen) {
        ScreenHandler d = screen.getScreenHandler();
        int e = d.slots.size() - 36;
        for (int b = e; b < d.slots.size(); b++) {
            ItemStack a = d.getSlot(b).getStack();
            if (!a.isEmpty() && ((List) this.bX.get()).contains(a.getItem())) {
                this.mc.interactionManager.clickSlot(d.syncId, b, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                this.qj = ((Integer) this.zR.get()).intValue();
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [boolean, int] */
    private boolean dD(HandledScreen<?> screen) {
        ScreenHandler g = screen.getScreenHandler();
        int h = g.slots.size() - 36;
        int i = 0;
        for (int b = 0; b < h; b++) {
            ItemStack a = g.getSlot(b).getStack();
            if (a.isEmpty() || (a.getItem() == dX() && a.getCount() < a.getMaxCount())) {
                i = 1;
                break;
            }
        }
        if (i == 0) {
            return 0;
        }
        int j = Math.max(27, ((Integer) this.StudentAura.get()).intValue());
        for (int e = h; e < g.slots.size(); e++) {
            ItemStack d = g.getSlot(e).getStack();
            if (d.getItem() == dX()) {
                int c = dL();
                if (c - d.getCount() >= j) {
                    this.mc.interactionManager.clickSlot(g.syncId, e, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                    this.qj = ((Integer) this.zR.get()).intValue();
                    return 1;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [boolean, int] */
    private boolean dE(Item target) {
        if (!(this.mc.currentScreen instanceof HandledScreen)) {
            return 0;
        }
        ScreenHandler c = this.mc.currentScreen.getScreenHandler();
        int d = c.slots.size() - 36L;
        for (int a = 0; a < d; a++) {
            if (c.getSlot(a).getStack().isOf(target)) {
                this.mc.interactionManager.clickSlot(c.syncId, a, 0, SlotActionType.PICKUP, this.mc.player);
                return 1;
            }
        }
        return 0;
    }

    private void dF(int slot) {
        if (this.mc.currentScreen instanceof HandledScreen) {
            ScreenHandler b = this.mc.currentScreen.getScreenHandler();
            this.mc.interactionManager.clickSlot(b.syncId, slot, 0, SlotActionType.PICKUP, this.mc.player);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean dG(AutoMinePlus_N retryState) {
        if (!(this.mc.currentScreen instanceof HandledScreen)) {
            this.tm = retryState;
            this.qj = 10;
            return 0;
        }
        return 1;
    }

    private void dH(BlockPos pos) {
        Vec3d b = new Vec3d(((double) pos.getX()) + 0.5d, pos.getY(), ((double) pos.getZ()) + 0.5d);
        double c = b.x - this.mc.player.getX();
        double d = b.y - this.mc.player.getEyeY();
        double e = b.z - this.mc.player.getZ();
        double f = Math.sqrt((c * c) + (e * e));
        float g = ((float) Math.toDegrees(Math.atan2(e, c))) - 90.0f;
        float h = (float) (-Math.toDegrees(Math.atan2(d, f)));
        this.mc.player.setYaw(g);
        this.mc.player.setPitch(h);
        this.mc.getNetworkHandler().sendPacket(new PlayerMoveC2SPacket.class_2831(g, h, this.mc.player.isOnGround(), this.mc.player.horizontalCollision));
        dI(pos);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void dI(BlockPos pos) {
        BlockPos b = pos.down();
        Vec3d c = Vec3d.ofCenter(pos).subtract(0.0d, 0.5d, 0.0d);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(c, Direction.UP, b, 0));
        this.mc.player.swingHand(Hand.MAIN_HAND);
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    private void dJ(BlockPos pos) {
        Vec3d b = Vec3d.ofCenter(pos);
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(b, Direction.UP, pos, 0));
    }

    private BlockPos dK() {
        BlockPos g = this.mc.player.getBlockPos();
        for (int f = -3; f <= 3; f++) {
            for (int e = -3; e <= 3L; e++) {
                for (int d = -1; d <= 1L; d++) {
                    BlockPos a = g.add(f, d, e);
                    if (!a.equals(g) && !a.equals(g.up())) {
                        BlockState b = this.mc.world.getBlockState(a);
                        BlockState c = this.mc.world.getBlockState(a.up());
                        if (!this.mc.world.getBlockState(a.down()).isAir() && b.isAir() && c.isAir() && !this.Dg.contains(a)) {
                            return a;
                        }
                    }
                }
            }
        }
        return null;
    }

    private int dL() {
        Item c = dX();
        int d = 0;
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.getItem() == c) {
                d += a.getCount();
            }
        }
        return d;
    }

    private int dM() {
        Item c = dX();
        int d = 0;
        for (int b = 9; b <= 35; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.getItem() == c) {
                d += a.getCount();
            }
        }
        return d;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    private boolean dN() {
        Item c = dX();
        for (int b = 9; b <= 35; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.isEmpty() || a.getItem() != c) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean dO() {
        for (int b = 9; b <= 35; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.isEmpty() || a.getCount() < a.getMaxCount()) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean dP() {
        for (int b = 9; b <= 35; b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && ((List) this.bX.get()).contains(a.getItem())) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean dQ() {
        int[] iArr = new int[2];
        iArr[0] = 7;
        iArr[1] = 8;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int b = iArr[i];
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() != Items.ENDER_CHEST && !eb(a)) {
                return 1;
            }
        }
        return 0;
    }

    private int dR() {
        int[] iArr = new int[2];
        iArr[0] = 7;
        iArr[1] = 8;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int b = iArr[i];
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() == Items.EXPERIENCE_BOTTLE) {
                return b;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean dS() {
        for (int a = 0; a < this.mc.player.getInventory().size(); a++) {
            if (eb(this.mc.player.getInventory().getStack(a))) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    private boolean dT() {
        for (int a = 0; a < 9; a++) {
            if (this.mc.player.getInventory().getStack(a).getItem() == Items.ENDER_CHEST) {
                return 1;
            }
        }
        return 0;
    }

    private int dU() {
        int c = 0;
        int[] iArr = new int[2];
        iArr[0] = ((Integer) this.qO.get()).intValue();
        iArr[1] = ((Integer) this.hB.get()).intValue();
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int b = iArr[i];
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (a.getItem() == Items.EXPERIENCE_BOTTLE) {
                c += a.getCount();
            }
        }
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [boolean, int] */
    private boolean dV() {
        int[] iArr = new int[2];
        iArr[0] = ((Integer) this.qO.get()).intValue();
        iArr[1] = ((Integer) this.hB.get()).intValue();
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int b = iArr[i];
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() != Items.EXPERIENCE_BOTTLE) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v30, types: [boolean, int] */
    private boolean dW(int hotbarIndex) {
        ItemStack b = this.mc.player.getInventory().getStack(hotbarIndex);
        return b.isEmpty() ? 0: b.getItem() == Items.ENDER_CHEST ? 0: eb(b) ? 0: b.getItem() == Items.EXPERIENCE_BOTTLE ? 0: 1;
    }

    private Item dX() {
        return !((Boolean) this.dd.get()).booleanValue() ? (Item) this.Fr.get() : dZ() ? (Item) this.rY.get() : ea((Item) this.rY.get());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    private boolean dY() {
        for (int e = 0; e < 9; e++) {
            ItemStack a = this.mc.player.getInventory().getStack(e);
            if (!a.isEmpty() && a.isDamageable()) {
                int b = a.getMaxDamage();
                int c = a.getDamage();
                int d = ((b - c) * 100) / b;
                if (d <= ((Integer) this.oO.get()).intValue()) {
                    return 1;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [boolean, int] */
    private boolean dZ() {
        if (this.mc.player == null || this.mc.world == null) {
            return 0;
        }
        for (int d = 0; d < 9; d++) {
            ItemStack b = this.mc.player.getInventory().getStack(d);
            if (!b.isEmpty()) {
                Set<RegistryEntry<Enchantment>> c = EnchantmentHelper.getEnchantments(b).getEnchantments();
                for (RegistryEntry<Enchantment> a : c) {
                    if (a.getIdAsString().toLowerCase().contains("silk_touch")) {
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    private static Item ea(Item oreBlock) {
        if (oreBlock == Items.DIAMOND_ORE || oreBlock == Items.DEEPSLATE_DIAMOND_ORE) {
            return Items.DIAMOND;
        }
        if (oreBlock == Items.IRON_ORE || oreBlock == Items.DEEPSLATE_IRON_ORE) {
            return Items.RAW_IRON;
        }
        if (oreBlock == Items.GOLD_ORE || oreBlock == Items.DEEPSLATE_GOLD_ORE || oreBlock == Items.NETHER_GOLD_ORE) {
            return Items.RAW_GOLD;
        }
        return (oreBlock == Items.COPPER_ORE || oreBlock == Items.DEEPSLATE_COPPER_ORE) ? Items.RAW_COPPER : (oreBlock == Items.COAL_ORE || oreBlock == Items.DEEPSLATE_COAL_ORE) ? Items.COAL : (oreBlock == Items.EMERALD_ORE || oreBlock == Items.DEEPSLATE_EMERALD_ORE) ? Items.EMERALD : (oreBlock == Items.LAPIS_ORE || oreBlock == Items.DEEPSLATE_LAPIS_ORE) ? Items.LAPIS_LAZULI : (oreBlock == Items.REDSTONE_ORE || oreBlock == Items.DEEPSLATE_REDSTONE_ORE) ? Items.REDSTONE : oreBlock == Items.NETHER_QUARTZ_ORE ? Items.QUARTZ : oreBlock == Items.ANCIENT_DEBRIS ? Items.NETHERITE_SCRAP : oreBlock;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean eb(ItemStack s) {
        return s.isEmpty() ? 0: ((s.getItem() instanceof BlockItem) && (s.getItem().getBlock() instanceof ShulkerBoxBlock)) ? 1: 0;
    }

    private boolean ec(BlockPos pos) {
        return this.mc.world.getBlockState(pos).getBlock() instanceof ShulkerBoxBlock;
    }
}
