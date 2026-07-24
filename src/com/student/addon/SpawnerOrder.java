package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import meteordevelopment.meteorclient.events.game.ReceiveMessageEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.ItemSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.text.Text;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.DataComponentTypes;

/* JADX INFO: compiled from: SpawnerOrder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerOrder.class */
public class SpawnerOrder extends Module {
    private final SettingGroup bz;
    private final SettingGroup Fe;
    private final Setting<Boolean> yF;
    private final Setting<Integer> ki;
    private final Setting<Integer> sm;
    private final Setting<Integer> jQ;
    private final Setting<Integer> sG;
    private final Setting<Boolean> aX;
    private final Setting<Boolean> Ck;
    private final Setting<Double> uP;
    private final Setting<Boolean> nU;
    private final Setting<Item> dx;
    private final Setting<String> xs;
    private final Setting<SpawnerOrder_bF> Cj;
    private final Setting<Item> BB;
    private final Setting<String> hN;
    private final Setting<SpawnerOrder_bF> AO;
    private final Setting<Item> Ab;
    private final Setting<String> mc;
    private final Setting<SpawnerOrder_bF> ef;
    private final Setting<Item> wy;
    private final Setting<String> xx;
    private final Setting<SpawnerOrder_bF> BC;
    private final Setting<Item> hH;
    private final Setting<String> AD;
    private final Setting<SpawnerOrder_bF> bt;
    private final Setting<Item> Bd;
    private final Setting<String> lP;
    private final Setting<SpawnerOrder_bF> lA;
    private final Setting<Item> EX;
    private final Setting<String> wp;
    private final Setting<SpawnerOrder_bF> wT;
    private final Setting<Item> gj;
    private final Setting<String> zr;
    private final Setting<SpawnerOrder_bF> jT;
    private final Setting<Item> kT;
    private final Setting<String> db;
    private final Setting<SpawnerOrder_bF> By;
    private final Setting<Item> zQ;
    private final Setting<String> Dn;
    private final Setting<SpawnerOrder_bF> pB;
    private final Setting<Item> nQ;
    private final Setting<String> eI;
    private final Setting<SpawnerOrder_bF> hF;
    private final Setting<Item> hr;
    private final Setting<String> cf;
    private final Setting<SpawnerOrder_bF> wd;
    private final Setting<Item> gB;
    private final Setting<String> Av;
    private final Setting<SpawnerOrder_bF> eO;
    private final Setting<Item> on;
    private final Setting<String> wV;
    private final Setting<SpawnerOrder_bF> Dd;
    private final Setting<Item> gt;
    private final Setting<String> ir;
    private final Setting<SpawnerOrder_bF> jS;
    private final Setting<Item> uJ;
    private final Setting<String> hu;
    private final Setting<SpawnerOrder_bF> nF;
    private final Setting<Item> kP;
    private final Setting<String> fG;
    private final Setting<SpawnerOrder_bF> Ch;
    private final Setting<Item> fm;
    private final Setting<String> qW;
    private final Setting<SpawnerOrder_bF> kI;
    private final Queue<Map.Entry<Item, String>> eJ;
    private Item jK;
    private String mQ;
    private final Map<Item, String> Co;
    private Item kh;
    private SpawnerOrder_bG xO;
    private int kX;
    private int vb;
    private int zM;
    private int zv;
    private static final int eW = 100;
    private final List<BlockPos> Cw;
    private int mn;
    private BlockPos dF;
    private int nI;
    private int iY;
    private static final int BU = 20;
    private static final int lo = 60;
    private static final long hQ = 500;
    private float xQ;
    private float dJ;
    private float qZ;
    private float eV;
    private int yE;
    private static final int vK = 3;
    private int kW;
    private int Es;
    private static final int hd = 200;
    private int aI;
    private int kj;
    private int Ax;
    private static SpawnerOrder Dy;
    public long pE;
    public double w;
    public int xv;
    private boolean mp;
    private static final Random zD;
    private static CallSite sR(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "order ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite sS(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = " | ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite sT(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "WAITING | ";
        objArr[1] = "t";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite sU(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = "DROP | ";
        objArr[1] = "/";
        objArr[2] = "t";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite sV(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = " | ";
        objArr[1] = "ms";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    private void su(Map<Item, String> orderMap, Map<Item, String> sellMap) {
        Item[] e = new Item[18];
        e[0] = (Item) this.dx.get();
        e[1] = (Item) this.BB.get();
        e[2] = (Item) this.Ab.get();
        e[3] = (Item) this.wy.get();
        e[4] = (Item) this.hH.get();
        e[5] = (Item) this.Bd.get();
        e[6] = (Item) this.EX.get();
        e[7] = (Item) this.gj.get();
        e[8] = (Item) this.kT.get();
        e[9] = (Item) this.zQ.get();
        e[10] = (Item) this.nQ.get();
        e[11] = (Item) this.hr.get();
        e[12] = (Item) this.gB.get();
        e[13] = (Item) this.on.get();
        e[14] = (Item) this.gt.get();
        e[15] = (Item) this.uJ.get();
        e[16] = (Item) this.kP.get();
        e[17] = (Item) this.fm.get();
        Setting<String>[] f2 = new Setting[18];
        f2[0] = this.xs;
        f2[1] = this.hN;
        f2[2] = this.mc;
        f2[3] = this.xx;
        f2[4] = this.AD;
        f2[5] = this.lP;
        f2[6] = this.wp;
        f2[7] = this.zr;
        f2[8] = this.db;
        f2[9] = this.Dn;
        f2[10] = this.eI;
        f2[11] = this.cf;
        f2[12] = this.Av;
        f2[13] = this.wV;
        f2[14] = this.ir;
        f2[15] = this.hu;
        f2[16] = this.fG;
        f2[17] = this.qW;
        Setting<SpawnerOrder_bF>[] g = new Setting[18];
        g[0] = this.Cj;
        g[1] = this.AO;
        g[2] = this.ef;
        g[3] = this.BC;
        g[4] = this.bt;
        g[5] = this.lA;
        g[6] = this.wT;
        g[7] = this.jT;
        g[8] = this.By;
        g[9] = this.pB;
        g[10] = this.hF;
        g[11] = this.wd;
        g[12] = this.eO;
        g[13] = this.Dd;
        g[14] = this.jS;
        g[15] = this.nF;
        g[16] = this.Ch;
        g[17] = this.kI;
        for (int b = 0; b < e.length; b++) {
            if (e[b] != Items.AIR) {
                String a = ((String) f2[b].get()).trim();
                if (!a.isEmpty()) {
                    if (g[b].get() == SpawnerOrder_bF.bA) {
                        sellMap.put(e[b], a);
                    } else {
                        orderMap.put(e[b], a);
                    }
                }
            }
        }
    }

    static {
        zD = new Random();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v262, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v117, types: [boolean, int] */
    public SpawnerOrder() {
        super(StudentAddon_o.ql, "Spawner-Order", "Drop spawner loot then auto order all matching items in inventory.");
        this.bz = this.settings.getDefaultGroup();
        this.Fe = this.settings.createGroup("Order Items");
        this.yF = this.bz.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("click-cauldron")).description("Click cauldron in order GUI")).defaultValue(Boolean.valueOf(1))).build());
        this.ki = this.bz.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("action-delay-ticks")).defaultValue(Integer.valueOf(1))).min(1).max(100).build());
        this.sm = this.bz.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("drop-delay-ticks")).description("Ticks to wait between cycles.")).defaultValue(Integer.valueOf(1))).min(1).max(100000).build());
        this.jQ = this.bz.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("dispenser-wait-multiplier")).description("Multiplier for dispenser drop wait")).defaultValue(Integer.valueOf(1))).min(1).max(100).build());
        this.sG = this.bz.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("drop-click-count")).description("Number of dispenser clicks per spawner.")).defaultValue(Integer.valueOf(1))).min(1).max(10).build());
        this.aX = this.bz.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("check-remaining")).description("Skip orders with less than 64 items remaining.")).defaultValue(Boolean.valueOf(1))).build());
        this.Ck = this.bz.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("check-price")).description("Skip orders below minimum price per item.")).defaultValue(Boolean.valueOf(1))).build());
        this.uP = this.bz.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("min-price-per-item")).description("Minimum price per item to accept order.")).defaultValue(0.01d).min(0.0d).max(1000.0d).build());
        this.nU = this.bz.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("show-hud")).description("Show session stats HUD.")).defaultValue(Boolean.valueOf(1L))).build());
        this.dx = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-1")).defaultValue(Items.PORKCHOP)).build());
        this.xs = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-1")).defaultValue("porkchop")).build());
        this.Cj = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-1")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.BB = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-2")).defaultValue(Items.COOKED_PORKCHOP)).build());
        this.hN = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-2")).defaultValue("cooked porkchop")).build());
        this.AO = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-2")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.Ab = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-3")).defaultValue(Items.BEEF)).build());
        this.mc = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-3")).defaultValue("beef")).build());
        this.ef = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-3")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.wy = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-4")).defaultValue(Items.LEATHER)).build());
        this.xx = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-4")).defaultValue("leather")).build());
        this.BC = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-4")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.hH = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-5")).defaultValue(Items.ROTTEN_FLESH)).build());
        this.AD = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-5")).defaultValue("rotten flesh")).build());
        this.bt = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-5")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.Bd = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-6")).defaultValue(Items.IRON_INGOT)).build());
        this.lP = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-6")).defaultValue("iron ingot")).build());
        this.lA = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-6")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.EX = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-7")).defaultValue(Items.STRING)).build());
        this.wp = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-7")).defaultValue("string")).build());
        this.wT = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-7")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.gj = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-8")).defaultValue(Items.SPIDER_EYE)).build());
        this.zr = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-8")).defaultValue("spider eye")).build());
        this.jT = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-8")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.kT = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-9")).defaultValue(Items.BONE)).build());
        this.db = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-9")).defaultValue("bone")).build());
        this.By = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-9")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.zQ = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-10")).defaultValue(Items.ARROW)).build());
        this.Dn = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-10")).defaultValue("arrow")).build());
        this.pB = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-10")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.nQ = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-11")).defaultValue(Items.GUNPOWDER)).build());
        this.eI = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-11")).defaultValue("gunpowder")).build());
        this.hF = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-11")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.hr = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-12")).defaultValue(Items.MAGMA_CREAM)).build());
        this.cf = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-12")).defaultValue("magma cream")).build());
        this.wd = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-12")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.gB = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-13")).defaultValue(Items.GLOWSTONE_DUST)).build());
        this.Av = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-13")).defaultValue("glowstone dust")).build());
        this.eO = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-13")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.on = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-14")).defaultValue(Items.BLAZE_ROD)).build());
        this.wV = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-14")).defaultValue("blaze rod")).build());
        this.Dd = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-14")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.gt = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-15")).defaultValue(Items.POPPY)).build());
        this.ir = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-15")).defaultValue("poppy")).build());
        this.jS = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-15")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.uJ = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-16")).defaultValue(Items.AIR)).build());
        this.hu = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-16")).defaultValue(f[0])).build());
        this.nF = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-16")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.kP = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-17")).defaultValue(Items.AIR)).build());
        this.fG = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-17")).defaultValue(f[0])).build());
        this.Ch = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-17")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.fm = this.Fe.add(((ItemSetting.Builder) ((ItemSetting.Builder) new ItemSetting.Builder().name("item-18")).defaultValue(Items.AIR)).build());
        this.qW = this.Fe.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("name-18")).defaultValue(f[0])).build());
        this.kI = this.Fe.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("mode-18")).defaultValue(SpawnerOrder_bF.ls)).build());
        this.eJ = new LinkedList();
        this.jK = Items.AIR;
        this.mQ = f[0];
        this.Co = new LinkedHashMap();
        this.kh = Items.AIR;
        this.xO = SpawnerOrder_bG.gS;
        this.kX = 0;
        this.vb = 0;
        this.zM = 3;
        this.zv = 0;
        this.Cw = new ArrayList();
        this.mn = 0;
        this.dF = null;
        this.nI = 0;
        this.iY = 0;
        this.xQ = 0.0f;
        this.dJ = 0.0f;
        this.qZ = 0.0f;
        this.eV = 0.0f;
        this.yE = 0;
        this.kW = 0;
        this.Es = 0;
        this.aI = 0;
        this.kj = 0;
        this.Ax = 0;
        this.pE = 0L;
        this.w = 0.0d;
        this.xv = 0;
        this.mp = 1;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        Dy = this;
        sH();
        this.pE = System.currentTimeMillis();
        this.w = 0.0d;
        this.xv = 0;
    }

    public void onDeactivate() {
        Dy = null;
        if (this.mc.currentScreen != null) {
            this.mc.player.closeHandledScreen();
        }
    }

    @EventHandler
    private void sv(ReceiveMessageEvent event) {
        String g = event.getMessage().getString();
        if (g.contains("Số lượng giao vượt quá số lượng còn lại")) {
            GenericContainerScreen class_476Var = this.mc.currentScreen;
            if (class_476Var instanceof GenericContainerScreen) {
                GenericContainerScreen e = class_476Var;
                GenericContainerScreenHandler c = e.getScreenHandler();
                int i = 0;
                int b = 0;
                while (true) {
                    if (b >= c.slots.size()) {
                        break;
                    }
                    ItemStack a = ((Slot) c.slots.get(b)).getStack();
                    if (!a.isEmpty() && a.getItem() == this.jK) {
                        i = 1;
                        break;
                    }
                    b++;
                }
                if (i != 0) {
                    this.mc.player.closeHandledScreen();
                    this.xO = SpawnerOrder_bG.AE;
                    this.kW = sA() * 3;
                    this.Es = 0;
                    return;
                }
                this.mc.player.closeHandledScreen();
                this.kW = sA() * 3L;
                this.Es = 0;
                if (!sy()) {
                    sG();
                    return;
                } else {
                    this.xO = SpawnerOrder_bG.ws;
                    return;
                }
            }
            return;
        }
        if (g.contains("Có lỗi xảy ra khi giao hàng") || g.contains("Co loi xay ra khi giao hang")) {
            if (this.mc.currentScreen != null) {
                this.mc.player.closeHandledScreen();
            }
            this.xO = SpawnerOrder_bG.Al;
            this.vb = 0;
            this.kW = 0;
            this.Es = 0;
            return;
        }
        if (g.contains("nhận được") || g.contains("nhan duoc")) {
            Matcher h = Pattern.compile("\\+\\$\\s*([0-9]+\\.?[0-9]*[KkMmBb]?)").matcher(g);
            if (h.find()) {
                this.w += sI(h.group(1));
            }
            this.xv += 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    private boolean sw(Item item) {
        if (item == Items.AIR) {
            return 1;
        }
        for (int b = 0; b < this.mc.player.getInventory().size(); b++) {
            ItemStack a = this.mc.player.getInventory().getStack(b);
            if (!a.isEmpty() && a.getItem() == item) {
                return 1;
            }
        }
        return 0;
    }

    private void sx() {
        Map<Item, String> c = new LinkedHashMap<>();
        Map<Item, String> d = new LinkedHashMap<>();
        su(c, d);
        this.eJ.clear();
        for (Map.Entry<Item, String> a : c.entrySet()) {
            if (sw(a.getKey())) {
                this.eJ.add(a);
            }
        }
        this.Co.clear();
        for (Map.Entry<Item, String> b : d.entrySet()) {
            if (sw(b.getKey())) {
                this.Co.put(b.getKey(), b.getValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean sy() {
        while (!this.eJ.isEmpty()) {
            Map.Entry<Item, String> a = this.eJ.poll();
            if (sw(a.getKey())) {
                this.jK = a.getKey();
                this.mQ = a.getValue();
                return 1;
            }
        }
        return 0;
    }

    private long sz() {
        if (this.mc.getNetworkHandler() == null) {
            return 0L;
        }
        PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.getUuid());
        return a != null ? a.getLatency() : 0L;
    }

    private int sA() {
        long a = sz();
        return a < 50L? 2: a < 100L? 3: a < 200L? 5: a < 300L? 8: 12;
    }

    private float sB(BlockPos pos) {
        double b = Vec3d.ofCenter(pos).x - this.mc.player.getX();
        double c = Vec3d.ofCenter(pos).z - this.mc.player.getZ();
        return ((float) Math.toDegrees(Math.atan2(c, b))) - 90.0f;
    }

    private float sC(BlockPos pos) {
        double b = Vec3d.ofCenter(pos).x - this.mc.player.getX();
        double c = Vec3d.ofCenter(pos).y - this.mc.player.getEyeY();
        double d = Vec3d.ofCenter(pos).z - this.mc.player.getZ();
        return (float) (-Math.toDegrees(Math.atan2(c, Math.sqrt((b * b) + (d * d)))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void sD(float yaw, float pitch) {
        this.mc.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.class_2831(yaw, pitch, this.mc.player.isOnGround(), 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void sE(BlockPos pos) {
        Direction l;
        Vec3d d = Vec3d.ofCenter(pos);
        Vec3d e = this.mc.player.getEntityPos();
        double f2 = e.x - d.x;
        double g = e.y - d.y;
        double h = e.z - d.z;
        double i = Math.abs(f2);
        double j = Math.abs(g);
        double k = Math.abs(h);
        if (j >= i && j >= k) {
            l = g > 0.0d ? Direction.UP : Direction.DOWN;
        } else if (i >= k) {
            l = f2 > 0.0d ? Direction.EAST : Direction.WEST;
        } else {
            l = h > 0.0d ? Direction.SOUTH : Direction.NORTH;
        }
        this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(d, l, pos, 0));
    }

    private void sF() {
        sx();
        this.kW = sA() * 3L;
        this.Es = 0;
        this.aI = 0;
        if (this.Co.isEmpty()) {
            if (sy()) {
                this.xO = SpawnerOrder_bG.ws;
                return;
            } else {
                sG();
                return;
            }
        }
        Map.Entry<Item, String> a = this.Co.entrySet().iterator().next();
        this.kh = a.getKey();
        this.Co.remove(this.kh);
        this.xO = SpawnerOrder_bG.ce;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void sG() {
        this.nI = 0;
        this.yE = 0;
        this.kj = 0;
        this.Ax = 0;
        this.mp = 1;
        this.eJ.clear();
        this.mn += 1;
        if (this.mn < this.Cw.size()) {
            this.dF = this.Cw.get(this.mn);
            this.xO = SpawnerOrder_bG.gK;
            this.iY = 0;
        } else {
            this.xO = SpawnerOrder_bG.Al;
            this.vb = 0;
        }
    }

    /* JADX WARN: Type inference failed for: r1v41, types: [boolean, int] */
    private void sH() {
        this.Cw.clear();
        this.mn = 0;
        this.dF = null;
        this.nI = 0;
        this.yE = 0;
        this.iY = 0;
        this.kX = 0;
        this.kW = 0;
        this.Es = 0;
        this.aI = 0;
        this.kj = 0;
        this.Ax = 0;
        this.mp = 1;
        this.zv = 0;
        this.eJ.clear();
        this.jK = Items.AIR;
        this.mQ = f[0];
        this.xO = SpawnerOrder_bG.gS;
    }

    private double sI(String text) {
        try {
            String d = text.trim();
            Matcher a = Pattern.compile("([0-9]+\\.?[0-9]*)([KkMmBb]?)").matcher(d);
            if (!a.find()) {
                return 0.0d;
            }
            double b = Double.parseDouble(a.group(1));
            String upperCase = a.group(2).toUpperCase();
            int i = -1;
            switch (upperCase.hashCode()) {
                case 66:
                    if (upperCase.equals("B")) {
                        i = 2;
                    }
                    break;
                case 75:
                    if (upperCase.equals("K")) {
                        i = 0;
                    }
                    break;
                case 77:
                    if (upperCase.equals("M")) {
                        i = 1;
                    }
                    break;
            }
            switch (i) {
                case 0:
                    return b * 1000.0d;
                case 1:
                    return b * 1000000.0d;
                case 2:
                    return b * 1.0E9d;
                default:
                    return b;
            }
        } catch (Exception e) {
            return 0.0d;
        }
    }

    private double sJ(GenericContainerScreen screen, int slotIndex) {
        GenericContainerScreenHandler g = screen.getScreenHandler();
        if (slotIndex < 0 || slotIndex >= g.slots.size()) {
            return 0.0d;
        }
        ItemStack h = ((Slot) g.slots.get(slotIndex)).getStack();
        if (h.isEmpty()) {
            return 0.0d;
        }
        LoreComponent i = (LoreComponent) h.get(DataComponentTypes.LORE);
        if (i != null) {
            for (Text c : i.comp_2400()) {
                String b = c.getString();
                if (b.contains("$")) {
                    double a = sI(b.replace("$", f[0]).trim());
                    if (a > 0.0d) {
                        return a;
                    }
                }
            }
        }
        String j = h.getName().getString();
        if (!j.contains("$")) {
            return 0.0d;
        }
        double d = sI(j.replace("$", f[0]).trim());
        if (d > 0.0d) {
            return d;
        }
        return 0.0d;
    }

    private int sK(GenericContainerScreen screen, int slotIndex) {
        GenericContainerScreenHandler g = screen.getScreenHandler();
        if (slotIndex < 0 || slotIndex >= g.slots.size()) {
            return 0;
        }
        ItemStack h = ((Slot) g.slots.get(slotIndex)).getStack();
        if (h.isEmpty()) {
            return 0;
        }
        LoreComponent i = (LoreComponent) h.get(DataComponentTypes.LORE);
        if (i == null) {
            return 0;
        }
        for (Text d : i.comp_2400()) {
            Matcher c = Pattern.compile("(\\d+)\\s*/\\s*(\\d+)").matcher(d.getString());
            if (d.getString().contains("ɢɪᴀᴏ") && c.find()) {
                int a = Integer.parseInt(c.group(1));
                int b = Integer.parseInt(c.group(2));
                return b - a;
            }
        }
        return Integer.MAX_VALUE;
    }

    private double sL(GenericContainerScreen screen, int slotIndex) {
        LoreComponent g;
        GenericContainerScreenHandler e = screen.getScreenHandler();
        if (slotIndex < 0 || slotIndex >= e.slots.size()) {
            return 0.0d;
        }
        ItemStack f2 = ((Slot) e.slots.get(slotIndex)).getStack();
        if (f2.isEmpty() || (g = (LoreComponent) f2.get(DataComponentTypes.LORE)) == null) {
            return 0.0d;
        }
        for (Text b : g.comp_2400()) {
            if (b.getString().contains("ɢɪá ᴍỗɪ")) {
                Matcher a = Pattern.compile("\\$\\s*([0-9]+\\.?[0-9]*)").matcher(b.getString());
                if (a.find()) {
                    return Double.parseDouble(a.group(1));
                }
            }
        }
        return 0.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int sM(net.minecraft.client.gui.screen.ingame.GenericContainerScreen r7, net.minecraft.item.Item r8) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.SpawnerOrder.sM(net.minecraft.client.gui.screen.ingame.GenericContainerScreen, net.minecraft.item.Item):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    private boolean sN() {
        switch (this.xO.ordinal()) {
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case BU /* 20 */:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void sO(TickEvent.Post post) {
        int iIntValue;
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (this.xO == SpawnerOrder_bG.Al) {
            int i = this.vb + 1L;
            this.vb = i;
            if (i >= ((Integer) this.sm.get()).intValue()) {
                this.vb = 0;
                sH();
                return;
            }
            return;
        }
        if (this.xO == SpawnerOrder_bG.yN) {
            int i2 = this.kj + 1;
            this.kj = i2;
            if (i2 >= sA() * ((Integer) this.jQ.get()).intValue()) {
                this.kj = 0;
                this.Ax += 1;
                if (this.Ax >= ((Integer) this.sG.get()).intValue()) {
                    this.Ax = 0;
                    if (this.mc.currentScreen != null) {
                        this.mc.player.closeHandledScreen();
                    }
                    this.xO = SpawnerOrder_bG.pY;
                    return;
                }
                this.xO = this.mp ? SpawnerOrder_bG.dK : SpawnerOrder_bG.Bf;
                this.mp = !this.mp ? 1: 0;
                return;
            }
            return;
        }
        if (this.xO == SpawnerOrder_bG.wG) {
            int i3 = this.kX + 1;
            this.kX = i3;
            if (i3 >= 5) {
                this.kX = 0;
                sF();
                return;
            }
            return;
        }
        if (sN()) {
            if (this.kW > 0) {
                this.kW -= 1;
                return;
            }
            int i4 = this.Es + 1L;
            this.Es = i4;
            if (i4 >= 200L) {
                this.Es = 0;
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                sG();
                return;
            }
            sP();
            return;
        }
        int i5 = this.zv + 1;
        this.zv = i5;
        if (i5 >= 100L) {
            this.zv = 0;
            if (this.mc.currentScreen != null) {
                this.mc.player.closeHandledScreen();
            }
            sH();
            return;
        }
        long jSz = sz();
        if (jSz > 500L) {
            iIntValue = ((Integer) this.ki.get()).intValue() + ((int) (jSz / 100L));
        } else {
            iIntValue = ((Integer) this.ki.get()).intValue();
        }
        this.zM = iIntValue;
        int i6 = this.kX + 1L;
        this.kX = i6;
        if (i6 >= this.zM) {
            this.zv = 0;
            sP();
            this.kX = 0;
        }
    }

    private void sP() {
        switch (this.xO.ordinal()) {
            case 0:
                this.Cw.clear();
                BlockPos e = this.mc.player.getBlockPos();
                int f2 = 5;
                for (int d = -f2; d <= f2; d++) {
                    for (int c = -f2; c <= f2; c++) {
                        for (int b = -f2; b <= f2; b++) {
                            BlockPos a = e.add(d, c, b);
                            if (this.mc.world.getBlockState(a).getBlock() instanceof SpawnerBlock) {
                                this.Cw.add(a);
                            }
                        }
                    }
                }
                if (this.Cw.isEmpty()) {
                    this.xO = SpawnerOrder_bG.Al;
                    this.vb = 0;
                } else {
                    this.mn = 0;
                    this.dF = this.Cw.get(0);
                    this.xO = SpawnerOrder_bG.gK;
                    this.iY = 0;
                }
                break;
            case 1:
                if (this.dF == null) {
                    this.xO = SpawnerOrder_bG.gS;
                } else if (this.mc.player.getEntityPos().distanceTo(Vec3d.ofCenter(this.dF)) <= 4.0d) {
                    this.xQ = this.mc.player.getYaw();
                    this.dJ = this.mc.player.getPitch();
                    this.iY = 0;
                    this.yE = 0;
                    this.qZ = this.xQ;
                    this.eV = this.dJ;
                    this.xO = SpawnerOrder_bG.p;
                } else {
                    int i = this.iY + 1L;
                    this.iY = i;
                    if (i >= 20L) {
                        this.iY = 0;
                        sG();
                    }
                }
                break;
            case 2:
                this.yE = 0;
                this.xO = SpawnerOrder_bG.jk;
                break;
            case vK /* 3 */:
                if (this.dF == null) {
                    this.xO = SpawnerOrder_bG.gS;
                } else {
                    float h = sB(this.dF);
                    float i2 = sC(this.dF);
                    int i3 = this.yE + 1L;
                    this.yE = i3;
                    if (i3 >= 3L) {
                        sD(h, i2);
                        this.mc.player.setYaw(h);
                        this.mc.player.setPitch(i2);
                        this.nI = 0;
                        this.xO = SpawnerOrder_bG.I;
                    } else {
                        float g = this.yE / 3.0f;
                        this.qZ += (h - this.qZ) * g;
                        this.eV += (i2 - this.eV) * g;
                        sD(this.qZ, this.eV);
                        this.mc.player.setYaw(this.qZ);
                        this.mc.player.setPitch(this.eV);
                    }
                }
                break;
            case 4:
                if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.nI = 0;
                    this.xO = SpawnerOrder_bG.hq;
                } else {
                    if (this.nI % 20== 0 && this.dF != null) {
                        sE(this.dF);
                    }
                    int i4 = this.nI + 1L;
                    this.nI = i4;
                    if (i4 >= 60) {
                        sG();
                    }
                }
                break;
            case 5:
                this.xO = SpawnerOrder_bG.Bv;
                break;
            case 6:
                GenericContainerScreen class_476Var = this.mc.currentScreen;
                if (!(class_476Var instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.pY;
                } else {
                    GenericContainerScreen m = class_476Var;
                    ScreenHandler n = m.getScreenHandler();
                    if (zD.nextInt(100) < 5) {
                        Iterator it = n.slots.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Slot k = (Slot) it.next();
                                if (k.inventory != this.mc.player.getInventory() && k.getStack().getItem() == Items.EXPERIENCE_BOTTLE) {
                                    this.mc.interactionManager.clickSlot(n.syncId, k.id, 0, SlotActionType.PICKUP, this.mc.player);
                                }
                            }
                        }
                    } else {
                        Iterator it2 = n.slots.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Slot l = (Slot) it2.next();
                                if (l.inventory != this.mc.player.getInventory() && l.getStack().getItem() == Items.BUNDLE) {
                                    this.mc.interactionManager.clickSlot(n.syncId, l.id, 0, SlotActionType.PICKUP, this.mc.player);
                                }
                            }
                        }
                    }
                    this.xO = SpawnerOrder_bG.qu;
                }
                break;
            case 7:
                GenericContainerScreen class_476Var2 = this.mc.currentScreen;
                if (!(class_476Var2 instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.pY;
                } else {
                    GenericContainerScreen q = class_476Var2;
                    ScreenHandler r = q.getScreenHandler();
                    Iterator it3 = r.slots.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Slot p = (Slot) it3.next();
                            if (p.inventory != this.mc.player.getInventory() && p.getStack().getItem() == Items.DISPENSER) {
                                this.mc.interactionManager.clickSlot(r.syncId, p.id, 0, SlotActionType.PICKUP, this.mc.player);
                            }
                        }
                    }
                    this.kj = 0;
                    this.xO = SpawnerOrder_bG.yN;
                }
                break;
            case 9:
                GenericContainerScreen class_476Var3 = this.mc.currentScreen;
                if (!(class_476Var3 instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.pY;
                } else {
                    GenericContainerScreen t = class_476Var3;
                    GenericContainerScreenHandler u = t.getScreenHandler();
                    if (u.slots.size() > 53) {
                        this.mc.interactionManager.clickSlot(u.syncId, 53, 0, SlotActionType.PICKUP, this.mc.player);
                    }
                    this.xO = SpawnerOrder_bG.qu;
                }
                break;
            case 10:
                GenericContainerScreen class_476Var4 = this.mc.currentScreen;
                if (!(class_476Var4 instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.pY;
                } else {
                    GenericContainerScreen w = class_476Var4;
                    GenericContainerScreenHandler x = w.getScreenHandler();
                    if (x.slots.size() > 45) {
                        this.mc.interactionManager.clickSlot(x.syncId, 45, 0, SlotActionType.PICKUP, this.mc.player);
                    }
                    this.xO = SpawnerOrder_bG.qu;
                }
                break;
            case 11:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                this.kX = 0;
                this.xO = SpawnerOrder_bG.wG;
                break;
            case 13:
                if (!sw(this.kh)) {
                    if (!this.Co.isEmpty()) {
                        Map.Entry<Item, String> y = this.Co.entrySet().iterator().next();
                        this.kh = y.getKey();
                        this.Co.remove(this.kh);
                        this.xO = SpawnerOrder_bG.ce;
                    } else if (sy()) {
                        this.xO = SpawnerOrder_bG.ws;
                    } else {
                        sG();
                    }
                } else {
                    this.mc.player.networkHandler.sendChatCommand("sell");
                    this.xO = SpawnerOrder_bG.tQ;
                    this.kW = sA() * 5;
                    this.Es = 0;
                }
                break;
            case 14:
                if (this.mc.currentScreen != null && (this.mc.player.currentScreenHandler instanceof GenericContainerScreenHandler)) {
                    this.xO = SpawnerOrder_bG.bC;
                    this.kW = sA();
                    this.Es = 0;
                    break;
                }
                break;
            case 15:
                GenericContainerScreenHandler class_1707Var = this.mc.player.currentScreenHandler;
                if (class_1707Var instanceof GenericContainerScreenHandler) {
                    GenericContainerScreenHandler C = class_1707Var;
                    int i5 = 0;
                    for (int A = 0; A < AutoBuff.slots.size(); A++) {
                        Slot z = (Slot) AutoBuff.slots.get(AutoBuff_A);
                        if (z.inventory == this.mc.player.getInventory() && !z.getStack().isEmpty() && z.getStack().getItem() == this.kh) {
                            this.mc.interactionManager.clickSlot(AutoBuff.syncId, z.id, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                            i5 = 1;
                        }
                    }
                    if (i5 != 0) {
                        this.kW = sA() * 2;
                        this.Es = 0;
                        this.xO = SpawnerOrder_bG.bC;
                    } else {
                        this.mc.player.closeHandledScreen();
                        this.xO = SpawnerOrder_bG.rH;
                        this.kW = sA() * 3L;
                        this.Es = 0;
                    }
                } else {
                    this.xO = SpawnerOrder_bG.rH;
                }
                break;
            case 16:
                if (this.mc.currentScreen != null) {
                    this.mc.player.closeHandledScreen();
                }
                this.kW = sA() * 2L;
                this.Es = 0;
                if (!this.Co.isEmpty()) {
                    Map.Entry<Item, String> D = this.Co.entrySet().iterator().next();
                    this.kh = AutoCraft.getKey();
                    this.Co.remove(this.kh);
                    this.xO = SpawnerOrder_bG.ce;
                } else if (sy()) {
                    this.xO = SpawnerOrder_bG.ws;
                } else {
                    sG();
                }
                break;
            case 17:
                if (!sw(this.jK)) {
                    this.kW = sA() * 3L;
                    this.Es = 0;
                    if (sy()) {
                        this.xO = SpawnerOrder_bG.ws;
                    } else {
                        sG();
                    }
                } else {
                    this.mc.player.networkHandler.sendChatCommand((String) sR(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(this.mQ) /* invoke-custom */);
                    this.xO = SpawnerOrder_bG.AN;
                    this.kW = sA() * 3L;
                    this.Es = 0;
                }
                break;
            case 18:
                if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.xO = SpawnerOrder_bG.kD;
                    this.kW = sA();
                    this.Es = 0;
                }
                break;
            case 19:
                GenericContainerScreen class_476Var5 = this.mc.currentScreen;
                if (!(class_476Var5 instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.ws;
                } else {
                    GenericContainerScreen G = class_476Var5;
                    if (!((Boolean) this.yF.get()).booleanValue()) {
                        this.xO = SpawnerOrder_bG.xd;
                        this.kW = sA();
                    } else {
                        GenericContainerScreenHandler H = AutoFillItem.getScreenHandler();
                        for (int F = 0; F < AutoFirework.slots.size(); F++) {
                            if (((Slot) AutoFirework.slots.get(AutoEnchant)).getStack().getItem() == Items.CAULDRON) {
                                this.mc.interactionManager.clickSlot(AutoFirework.syncId, F, 0, SlotActionType.PICKUP, this.mc.player);
                                this.mc.player.closeHandledScreen();
                                this.xO = SpawnerOrder_bG.Aq;
                                this.kW = sA() * 3L;
                                this.Es = 0;
                            }
                            break;
                        }
                        this.xO = SpawnerOrder_bG.xd;
                        this.kW = sA();
                    }
                }
                break;
            case BU /* 20 */:
                if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.xO = SpawnerOrder_bG.xd;
                    this.kW = sA();
                    this.Es = 0;
                    this.aI = 0;
                }
                break;
            case 21:
                Screen class_437Var = this.mc.currentScreen;
                if (!(class_437Var instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.ws;
                } else {
                    GenericContainerScreen J = (GenericContainerScreen) class_437Var;
                    GenericContainerScreenHandler K = AutoJoin.getScreenHandler();
                    int L = sM(J, this.jK);
                    if (L != -1L) {
                        this.aI = 0;
                        this.mc.interactionManager.clickSlot(AutoLogin.syncId, L, 0, SlotActionType.PICKUP, this.mc.player);
                        this.xO = SpawnerOrder_bG.mG;
                        this.kW = sA();
                        this.Es = 0;
                    } else if (AutoLogin.slots.size() > (53) && !((Slot) AutoLogin.slots.get(53)).getStack().isEmpty()) {
                        int i6 = this.aI + 1;
                        this.aI = i6;
                        if (i6 > 10L) {
                            this.aI = 0;
                            if (this.mc.currentScreen != null) {
                                this.mc.player.closeHandledScreen();
                            }
                            this.kW = sA() * 3;
                            this.Es = 0;
                            if (sy()) {
                                this.xO = SpawnerOrder_bG.ws;
                                this.Es = 0;
                            } else {
                                sG();
                            }
                        } else {
                            this.mc.interactionManager.clickSlot(AutoLogin.syncId, 53, 0, SlotActionType.PICKUP, this.mc.player);
                            this.kW = sA() * 6L;
                        }
                    } else {
                        if (this.mc.currentScreen != null) {
                            this.mc.player.closeHandledScreen();
                        }
                        this.kW = sA() * 3L;
                        this.Es = 0;
                        if (sy()) {
                            this.xO = SpawnerOrder_bG.ws;
                            this.Es = 0;
                        } else {
                            sG();
                        }
                    }
                }
                break;
            case 22:
                GenericContainerScreen class_476Var6 = this.mc.currentScreen;
                if (!(class_476Var6 instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.ws;
                } else {
                    GenericContainerScreen N = class_476Var6;
                    this.mc.interactionManager.clickSlot(AutoMinePlus_N.getScreenHandler().syncId, 1, 0, SlotActionType.PICKUP, this.mc.player);
                    this.xO = SpawnerOrder_bG.zs;
                    this.kW = sA();
                    this.Es = 0;
                }
                break;
            case 23:
                GenericContainerScreen class_476Var7 = this.mc.currentScreen;
                if (!(class_476Var7 instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.ws;
                } else {
                    GenericContainerScreen S = class_476Var7;
                    String T = AutoSex.getTitle().getString().replaceAll("§.", f[0]);
                    if (!AutoTotemStudent.contains("ʙỏ ᴠậᴛ ᴘʜẩᴍ ᴠàᴏ để ɢɪᴀᴏ")) {
                        this.mc.player.closeHandledScreen();
                        this.kW = sA() * 3;
                        this.Es = 0;
                        if (sy()) {
                            this.xO = SpawnerOrder_bG.ws;
                        } else {
                            sG();
                        }
                    } else {
                        GenericContainerScreenHandler U = AutoSex.getScreenHandler();
                        int i7 = 0;
                        int P = 0;
                        while (true) {
                            if (P < (54) && P < AutoWalk.slots.size()) {
                                if (((Slot) AutoWalk.slots.get(AutoOrder_P)).inventory != this.mc.player.getInventory() && ((Slot) AutoWalk.slots.get(AutoOrder_P)).getStack().isEmpty()) {
                                    i7 = 1;
                                } else {
                                    P++;
                                }
                            }
                        }
                        if (i7 == 0) {
                            this.mc.player.closeHandledScreen();
                            this.xO = SpawnerOrder_bG.AE;
                            this.kW = sA() * 5;
                            this.Es = 0;
                        } else {
                            int i8 = 0;
                            for (int R = 0; R < AutoWalk.slots.size(); R++) {
                                Slot Q = (Slot) AutoWalk.slots.get(AutoSell);
                                if (AutoOrder.inventory == this.mc.player.getInventory() && !AutoOrder.getStack().isEmpty() && (this.jK == Items.AIR || AutoOrder.getStack().getItem() == this.jK)) {
                                    this.mc.interactionManager.clickSlot(AutoWalk.syncId, AutoOrder.id, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                                    i8 = 1;
                                }
                            }
                            if (i8 != 0) {
                                this.kW = sA() * 2L;
                                this.Es = 0;
                                this.xO = SpawnerOrder_bG.zs;
                            } else {
                                this.mc.player.closeHandledScreen();
                                this.xO = SpawnerOrder_bG.AE;
                                this.kW = sA() * 5L;
                                this.Es = 0;
                            }
                        }
                    }
                }
                break;
            case 24:
                GenericContainerScreen class_476Var8 = this.mc.currentScreen;
                if (class_476Var8 instanceof GenericContainerScreen) {
                    GenericContainerScreen Z = class_476Var8;
                    GenericContainerScreenHandler Y = BerryFarm_Z.getScreenHandler();
                    for (int X = 0; X < BedrockVoidESP.slots.size(); X++) {
                        if (((Slot) BedrockVoidESP.slots.get(BedrockPocketESP)).getStack().getItem() == Items.LIME_STAINED_GLASS_PANE) {
                            this.xO = SpawnerOrder_bG.Y;
                            this.kW = sA();
                            this.Es = 0;
                        }
                    }
                }
                break;
            case 25:
                Screen class_437Var2 = this.mc.currentScreen;
                if (!(class_437Var2 instanceof GenericContainerScreen)) {
                    this.xO = SpawnerOrder_bG.cs;
                } else {
                    GenericContainerScreen ae = (GenericContainerScreen) class_437Var2;
                    GenericContainerScreenHandler af = ae.getScreenHandler();
                    for (int ad = 0; ad < af.slots.size(); ad++) {
                        Item ac = ((Slot) af.slots.get(ad)).getStack().getItem();
                        if (ac == Items.LIME_STAINED_GLASS_PANE || ac == Items.GREEN_STAINED_GLASS_PANE) {
                            this.mc.interactionManager.clickSlot(af.syncId, ad, 0, SlotActionType.PICKUP, this.mc.player);
                            this.xv += 1;
                            double ab = sJ(ae, ad);
                            if (ab > 0.0d) {
                                this.w += ab;
                            }
                            this.kW = sA() * 10;
                            this.Es = 0;
                            this.xO = SpawnerOrder_bG.yI;
                        }
                        break;
                    }
                    this.xO = SpawnerOrder_bG.cs;
                }
                break;
            case 26:
                if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    if (sw(this.jK)) {
                        this.xO = SpawnerOrder_bG.zs;
                        this.kW = sA();
                        this.Es = 0;
                    } else {
                        this.mc.player.closeHandledScreen();
                        this.xO = SpawnerOrder_bG.cs;
                        this.kW = sA() * 2L;
                    }
                } else {
                    this.kW = sA();
                }
                break;
            case 27:
                if (this.mc.currentScreen instanceof GenericContainerScreen) {
                    this.mc.player.closeHandledScreen();
                }
                this.kW = sA() * 3L;
                this.Es = 0;
                sx();
                if (sy()) {
                    this.xO = SpawnerOrder_bG.ws;
                } else {
                    sG();
                }
                break;
        }
    }

    public static SpawnerOrder sQ() {
        return Dy;
    }

    public String getInfoString() {
        if (!isActive()) {
            return null;
        }
        if (this.xO == SpawnerOrder_bG.Al) {
            return (String) sT(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001\u0002").dynamicInvoker().invoke(((Integer) this.sm.get()).intValue() - this.vb) /* invoke-custom */;
        }
        if (this.xO == SpawnerOrder_bG.yN) {
            return (String) sU(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(this.kj, sA() * ((Integer) this.jQ.get()).intValue()) /* invoke-custom */;
        }
        String a = !this.mQ.isEmpty() ? (String) sS(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0001\u0002").dynamicInvoker().invoke(this.mQ) /* invoke-custom */ : f[0];
        return (String) sV(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class, Long.TYPE), "\u0001\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(a, this.xO.name().replace("_", " "), sz()) /* invoke-custom */;
    }
}
