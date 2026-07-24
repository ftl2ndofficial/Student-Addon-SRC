package com.student.addon;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.BlockListSetting;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Properties;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.sound.SoundEvents;

/* JADX INFO: renamed from: aj, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChunkFinder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:aj.class */
public class ChunkFinder extends Module {
    private final SettingGroup BT;
    private final SettingGroup l;
    private final SettingGroup ze;
    private final SettingGroup CB;
    private final SettingGroup xB;
    private final SettingGroup pt;
    private final Setting<Boolean> Ed;
    private final Setting<Boolean> ka;
    private final Setting<Boolean> hK;
    private final Setting<Boolean> vL;
    private final Setting<List<Block>> gR;
    private final Setting<Boolean> fh;
    private final Setting<Integer> uj;
    private final Setting<Integer> rz;
    private final Setting<Integer> wl;
    private final Setting<Integer> ij;
    private final Setting<Integer> Cb;
    private final Setting<Integer> tZ;
    private final Setting<Integer> uq;
    private final Setting<Integer> BJ;
    private final Setting<Boolean> oo;
    private final Setting<List<Block>> fd;
    private final Setting<Integer> ty;
    private final Setting<Integer> aq;
    private final Setting<Integer> ue;
    private final Setting<Boolean> uD;
    private final Setting<SettingColor> bc;
    private final Setting<Double> xc;
    private final Setting<ShapeMode> qr;
    private final Setting<SettingColor> h;
    private final Setting<Double> wh;
    private final Setting<Boolean> tg;
    private final Setting<Integer> iH;
    private final Setting<ShapeMode> ul;
    private final Setting<SettingColor> DQ;
    private final Setting<SettingColor> na;
    private final Setting<SettingColor> jd;
    private final Setting<SettingColor> Eo;
    private final Setting<Boolean> tW;
    private final Setting<Integer> fJ;
    private final Setting<Integer> kn;
    private final Setting<Integer> BF;
    private final Setting<Integer> oX;
    private final Setting<ChunkFinder_ag> mz;
    private final Setting<Boolean> yr;
    private final Setting<Boolean> xY;
    private final Setting<Boolean> sy;
    private final Setting<Integer> fu;
    private final Set<ChunkPos> kJ;
    private final Map<ChunkPos, ChunkFinder_ae> FA;
    private final Set<ChunkPos> mA;
    private final Map<ChunkPos, Long> la;
    private final Queue<Long> ho;
    private final AtomicLong Cp;
    private final Map<BlockPos, ChunkFinder_ah> fP;
    private final Set<BlockPos> jC;
    private ExecutorService tc;
    private volatile boolean rq;
    private long rM;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v324, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v421, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v501, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v52, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v62, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v83, types: [boolean, int] */
    public ChunkFinder() {
        super(StudentAddon_o.fQ, "Chunk-finder", "ChunkFinder");
        this.BT = this.settings.createGroup("Detection");
        this.l = this.settings.createGroup("Column Detection");
        this.ze = this.settings.createGroup("Render");
        this.CB = this.settings.createGroup("Block Highlighting");
        this.xB = this.settings.createGroup("Performance");
        this.pt = this.settings.createGroup("Notifications");
        this.Ed = this.BT.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("detect-deepslate")).description("Find deepslate blocks")).defaultValue(Boolean.valueOf(0))).build());
        this.ka = this.BT.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("detect-cobbled-deepslate")).description("Find cobbled deepslate blocks")).defaultValue(Boolean.valueOf(1))).build());
        this.hK = this.BT.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("detect-rotated-deepslate")).description("Find rotated deepslate (X/Z axis) above Y=0")).defaultValue(Boolean.valueOf(1L))).build());
        this.vL = this.BT.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("detect-suspicious-block")).description("Find suspicious blocks")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup = this.BT;
        BlockListSetting.Builder builder = (BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("suspicious-blocks")).description("Blocks to detect as suspicious");
        Block[] class_2248VarArr = new Block[1];
        class_2248VarArr[0] = Blocks.END_STONE;
        BlockListSetting.Builder builder2 = (BlockListSetting.Builder) builder.defaultValue(Arrays.asList(class_2248VarArr));
        Setting<Boolean> setting = this.vL;
        Objects.requireNonNull(setting);
        this.gR = settingGroup.add(((BlockListSetting.Builder) builder2.visible(setting::get)).build());
        this.fh = this.BT.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("ignore-trial-chambers")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup2 = this.BT;
        IntSetting.Builder builderSliderRange = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("trial-chamber-threshold")).defaultValue(Integer.valueOf(50))).range(1, 50).sliderRange(1, 50);
        Setting<Boolean> setting2 = this.fh;
        Objects.requireNonNull(setting2);
        this.uj = settingGroup2.add(((IntSetting.Builder) builderSliderRange.visible(setting2::get)).build());
        SettingGroup settingGroup3 = this.BT;
        IntSetting.Builder builderSliderRange2 = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("deepslate-threshold")).defaultValue(Integer.valueOf(10))).range(1, 30).sliderRange(1, 30);
        Setting<Boolean> setting3 = this.Ed;
        Objects.requireNonNull(setting3);
        this.rz = settingGroup3.add(((IntSetting.Builder) builderSliderRange2.visible(setting3::get)).build());
        SettingGroup settingGroup4 = this.BT;
        IntSetting.Builder builderSliderRange3 = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("cobbled-deepslate-threshold")).defaultValue(Integer.valueOf(4))).range(1, 15).sliderRange(1, 15);
        Setting<Boolean> setting4 = this.ka;
        Objects.requireNonNull(setting4);
        this.wl = settingGroup4.add(((IntSetting.Builder) builderSliderRange3.visible(setting4::get)).build());
        SettingGroup settingGroup5 = this.BT;
        IntSetting.Builder builderSliderRange4 = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("rotated-threshold")).defaultValue(Integer.valueOf(3))).range(1, 20).sliderRange(1, 20);
        Setting<Boolean> setting5 = this.hK;
        Objects.requireNonNull(setting5);
        this.ij = settingGroup5.add(((IntSetting.Builder) builderSliderRange4.visible(setting5::get)).build());
        SettingGroup settingGroup6 = this.BT;
        IntSetting.Builder builderSliderRange5 = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("suspicious-block-threshold")).defaultValue(Integer.valueOf(2))).range(1, 15).sliderRange(1, 15);
        Setting<Boolean> setting6 = this.vL;
        Objects.requireNonNull(setting6);
        this.Cb = settingGroup6.add(((IntSetting.Builder) builderSliderRange5.visible(setting6::get)).build());
        SettingGroup settingGroup7 = this.BT;
        IntSetting.Builder builderSliderRange6 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("deepslate-min-y")).description("Only flag deepslate above this Y")).defaultValue(Integer.valueOf(8))).range(-64, 320).sliderRange(-64, 320);
        Setting<Boolean> setting7 = this.Ed;
        Objects.requireNonNull(setting7);
        this.tZ = settingGroup7.add(((IntSetting.Builder) builderSliderRange6.visible(setting7::get)).build());
        SettingGroup settingGroup8 = this.BT;
        IntSetting.Builder builderSliderRange7 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("cobbled-deepslate-min-y")).description("Only flag cobbled deepslate above this Y")).defaultValue(Integer.valueOf(8))).range(-64, 320).sliderRange(-64, 320);
        Setting<Boolean> setting8 = this.ka;
        Objects.requireNonNull(setting8);
        this.uq = settingGroup8.add(((IntSetting.Builder) builderSliderRange7.visible(setting8::get)).build());
        SettingGroup settingGroup9 = this.BT;
        IntSetting.Builder builderSliderRange8 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("rotated-deepslate-min-y")).description("Only flag rotated deepslate above this Y")).defaultValue(Integer.valueOf(0))).range(-64, 320).sliderRange(-64, 320);
        Setting<Boolean> setting9 = this.hK;
        Objects.requireNonNull(setting9);
        this.BJ = settingGroup9.add(((IntSetting.Builder) builderSliderRange8.visible(setting9::get)).build());
        this.oo = this.l.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("detect-columns")).description("Detect suspicious vertical block columns (player patching a dig shaft)")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup10 = this.l;
        BlockListSetting.Builder builder3 = (BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("column-blocks")).description("Blocks to check for column detection");
        Block[] class_2248VarArr2 = new Block[8];
        class_2248VarArr2[0] = Blocks.DIRT;
        class_2248VarArr2[1] = Blocks.COBBLESTONE;
        class_2248VarArr2[2] = Blocks.GRAVEL;
        class_2248VarArr2[3] = Blocks.SAND;
        class_2248VarArr2[4] = Blocks.DEEPSLATE;
        class_2248VarArr2[5] = Blocks.COBBLED_DEEPSLATE;
        class_2248VarArr2[6] = Blocks.STONE;
        class_2248VarArr2[7] = Blocks.NETHERRACK;
        BlockListSetting.Builder builder4 = (BlockListSetting.Builder) builder3.defaultValue(Arrays.asList(class_2248VarArr2));
        Setting<Boolean> setting10 = this.oo;
        Objects.requireNonNull(setting10);
        this.fd = settingGroup10.add(((BlockListSetting.Builder) builder4.visible(setting10::get)).build());
        SettingGroup settingGroup11 = this.l;
        IntSetting.Builder builderSliderRange9 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("column-min-height")).description("Minimum column height to flag")).defaultValue(Integer.valueOf(5))).range(3, 30).sliderRange(3, 20);
        Setting<Boolean> setting11 = this.oo;
        Objects.requireNonNull(setting11);
        this.ty = settingGroup11.add(((IntSetting.Builder) builderSliderRange9.visible(setting11::get)).build());
        SettingGroup settingGroup12 = this.l;
        IntSetting.Builder builderSliderRange10 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("column-min-y")).description("Only detect columns starting at or above this Y")).defaultValue(Integer.valueOf(0))).range(-64, 128).sliderRange(-64, 128);
        Setting<Boolean> setting12 = this.oo;
        Objects.requireNonNull(setting12);
        this.aq = settingGroup12.add(((IntSetting.Builder) builderSliderRange10.visible(setting12::get)).build());
        SettingGroup settingGroup13 = this.l;
        IntSetting.Builder builderSliderRange11 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("column-max-y")).description("Only detect columns ending at or below this Y")).defaultValue(Integer.valueOf(80))).range(0, 320).sliderRange(0, 320);
        Setting<Boolean> setting13 = this.oo;
        Objects.requireNonNull(setting13);
        this.ue = settingGroup13.add(((IntSetting.Builder) builderSliderRange11.visible(setting13::get)).build());
        SettingGroup settingGroup14 = this.l;
        BoolSetting.Builder builder5 = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("column-require-air-sides")).description("Column blocks must be surrounded by air on at least 2 horizontal sides")).defaultValue(Boolean.valueOf(1L));
        Setting<Boolean> setting14 = this.oo;
        Objects.requireNonNull(setting14);
        this.uD = settingGroup14.add(((BoolSetting.Builder) builder5.visible(setting14::get)).build());
        SettingGroup settingGroup15 = this.l;
        ColorSetting.Builder builderDefaultValue = ((ColorSetting.Builder) new ColorSetting.Builder().name("column-color")).defaultValue(new SettingColor(255, 100, 0, 200));
        Setting<Boolean> setting15 = this.oo;
        Objects.requireNonNull(setting15);
        this.bc = settingGroup15.add(((ColorSetting.Builder) builderDefaultValue.visible(setting15::get)).build());
        this.xc = this.ze.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("render-height")).defaultValue(64.0d).range(-64.0d, 320.0d).sliderRange(-64.0d, 320.0d).build());
        this.qr = this.ze.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("render-mode")).defaultValue(ShapeMode.Both)).build());
        this.h = this.ze.add(((ColorSetting.Builder) new ColorSetting.Builder().name("chunk-color")).defaultValue(new SettingColor(255, 215, 0, 120)).build());
        this.wh = this.ze.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("thickness")).defaultValue(0.3d).range(0.1d, 2.0d).sliderRange(0.1d, 2.0d).build());
        this.tg = this.CB.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("highlight-blocks")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup16 = this.CB;
        IntSetting.Builder builderSliderRange12 = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("max-blocks-render")).defaultValue(Integer.valueOf(200))).range(50, 1000).sliderRange(50, 500);
        Setting<Boolean> setting16 = this.tg;
        Objects.requireNonNull(setting16);
        this.iH = settingGroup16.add(((IntSetting.Builder) builderSliderRange12.visible(setting16::get)).build());
        SettingGroup settingGroup17 = this.CB;
        EnumSetting.Builder builder6 = (EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("block-render-mode")).defaultValue(ShapeMode.Lines);
        Setting<Boolean> setting17 = this.tg;
        Objects.requireNonNull(setting17);
        this.ul = settingGroup17.add(((EnumSetting.Builder) builder6.visible(setting17::get)).build());
        SettingGroup settingGroup18 = this.CB;
        ColorSetting.Builder builderDefaultValue2 = ((ColorSetting.Builder) new ColorSetting.Builder().name("deepslate-color")).defaultValue(new SettingColor(100, 100, 100, 200));
        Setting<Boolean> setting18 = this.tg;
        Objects.requireNonNull(setting18);
        this.DQ = settingGroup18.add(((ColorSetting.Builder) builderDefaultValue2.visible(setting18::get)).build());
        SettingGroup settingGroup19 = this.CB;
        ColorSetting.Builder builderDefaultValue3 = ((ColorSetting.Builder) new ColorSetting.Builder().name("cobbled-deepslate-color")).defaultValue(new SettingColor(80, 80, 80, 200));
        Setting<Boolean> setting19 = this.tg;
        Objects.requireNonNull(setting19);
        this.na = settingGroup19.add(((ColorSetting.Builder) builderDefaultValue3.visible(setting19::get)).build());
        SettingGroup settingGroup20 = this.CB;
        ColorSetting.Builder builderDefaultValue4 = ((ColorSetting.Builder) new ColorSetting.Builder().name("rotated-deepslate-color")).defaultValue(new SettingColor(120, 0, 120, 200));
        Setting<Boolean> setting20 = this.tg;
        Objects.requireNonNull(setting20);
        this.jd = settingGroup20.add(((ColorSetting.Builder) builderDefaultValue4.visible(setting20::get)).build());
        SettingGroup settingGroup21 = this.CB;
        ColorSetting.Builder builderDefaultValue5 = ((ColorSetting.Builder) new ColorSetting.Builder().name("suspicious-block-color")).defaultValue(new SettingColor(255, 255, 200, 200));
        Setting<Boolean> setting21 = this.tg;
        Objects.requireNonNull(setting21);
        this.Eo = settingGroup21.add(((ColorSetting.Builder) builderDefaultValue5.visible(setting21::get)).build());
        this.tW = this.xB.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("threading")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup22 = this.xB;
        IntSetting.Builder builderSliderRange13 = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("thread-count")).defaultValue(Integer.valueOf(Math.max(1, Runtime.getRuntime().availableProcessors() / 2)))).range(1, 4).sliderRange(1, 4);
        Setting<Boolean> setting22 = this.tW;
        Objects.requireNonNull(setting22);
        this.fJ = settingGroup22.add(((IntSetting.Builder) builderSliderRange13.visible(setting22::get)).build());
        this.kn = this.xB.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("scan-delay")).defaultValue(Integer.valueOf(200))).range(50, 2000).sliderRange(50, 2000).build());
        this.BF = this.xB.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("max-concurrent-scans")).defaultValue(Integer.valueOf(2))).range(1, 8).sliderRange(1, 8).build());
        this.oX = this.xB.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("cleanup-interval")).defaultValue(Integer.valueOf(30))).range(15, 300).sliderRange(15, 300).build());
        this.mz = this.pt.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("notification-mode")).defaultValue(ChunkFinder_ag.Ak)).build());
        this.yr = this.pt.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("sound-alerts")).defaultValue(Boolean.valueOf(1))).build());
        this.xY = this.pt.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-alerts")).defaultValue(Boolean.valueOf(1L))).build());
        this.sy = this.pt.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("trial-chamber-alerts")).defaultValue(Boolean.valueOf(0))).build());
        this.fu = this.pt.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("max-alerts")).defaultValue(Integer.valueOf(5))).range(1, 20).sliderRange(1, 20).build());
        this.kJ = ConcurrentHashMap.newKeySet();
        this.FA = new ConcurrentHashMap();
        this.mA = ConcurrentHashMap.newKeySet();
        this.la = new ConcurrentHashMap();
        this.ho = new ConcurrentLinkedQueue();
        this.Cp = new AtomicLong(0L);
        this.fP = new ConcurrentHashMap();
        this.jC = ConcurrentHashMap.newKeySet();
        this.rq = 0;
        this.rM = 0L;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null) {
            return;
        }
        gT();
        this.rq = 1;
        this.rM = System.currentTimeMillis();
        if (((Boolean) this.tW.get()).booleanValue()) {
            this.tc = Executors.newFixedThreadPool(((Integer) this.fJ.get()).intValue(), r -> {
                Thread thread = new Thread(r, "ChunkFinder-Worker");
                thread.setDaemon(1);
                thread.setPriority(4);
                return thread;
            });
        }
        gX();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        this.rq = 0;
        if (this.tc != null) {
            this.tc.shutdownNow();
            this.tc = null;
        }
        gT();
    }

    private void gT() {
        this.kJ.clear();
        this.FA.clear();
        this.mA.clear();
        this.la.clear();
        this.ho.clear();
        this.fP.clear();
        this.jC.clear();
        this.Cp.set(0L);
    }

    @EventHandler
    private void gU(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null || this.mc.player == null) {
            return;
        }
        long b = System.currentTimeMillis();
        while (!this.ho.isEmpty() && b - this.ho.peek().longValue() > 60000L) {
            this.ho.poll();
        }
        if (b - this.rM > ((long) ((Integer) this.oX.get()).intValue()) * 1000L) {
            ho();
            this.rM = b;
        }
    }

    @EventHandler
    private void gV(ChunkDataEvent event) {
        if (!this.rq || this.Cp.get() >= ((Integer) this.BF.get()).intValue()) {
            return;
        }
        ChunkPos b = event.chunk().getPos();
        if (!this.mA.contains(b)) {
            gY(event.chunk());
        }
    }

    @EventHandler
    private void gW(BlockUpdateEvent event) {
        if (this.rq) {
            BlockPos d = event.pos;
            if (d.getY() < (-64) || d.getY() > 320L) {
                return;
            }
            BlockState e = event.newState;
            if (hh(e) || e.isAir()) {
                ChunkPos a = new ChunkPos(d);
                this.mA.remove(a);
                WorldChunk b = this.mc.world.getChunk(a.x, a.z);
                gY(b);
            }
        }
    }

    private void gX() {
        gZ(() -> {
            try {
                for (WorldChunk class_2818Var : Utils.chunks()) {
                    if (!this.rq) {
                        break;
                    }
                    if (class_2818Var instanceof WorldChunk) {
                        WorldChunk a = class_2818Var;
                        if (this.Cp.get() < ((Integer) this.BF.get()).intValue()) {
                            gZ(() -> {
                                ha(a);
                            });
                        }
                    }
                    Thread.sleep(((Integer) this.kn.get()).intValue());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    private void gY(Chunk chunk) {
        if (chunk instanceof WorldChunk) {
            WorldChunk c = (WorldChunk) chunk;
            if (this.Cp.get() >= ((Integer) this.BF.get()).intValue()) {
                return;
            }
            gZ(() -> {
                try {
                    Thread.sleep(((Integer) this.kn.get()).intValue() / 2L);
                    ha(c);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }

    private void gZ(Runnable r) {
        if (!((Boolean) this.tW.get()).booleanValue() || this.tc == null) {
            new Thread(r, "ChunkFinder-Worker").start();
        } else {
            this.tc.submit(r);
        }
    }

    private void ha(WorldChunk chunk) {
        if (!this.rq || chunk == null) {
            return;
        }
        ChunkPos d = chunk.getPos();
        if (this.mA.contains(d)) {
            return;
        }
        this.Cp.incrementAndGet();
        try {
            this.mA.add(d);
            ChunkFinder_ae a = new ChunkFinder_ae();
            int b = Math.min(chunk.getBottomY() + chunk.getHeight(), 128);
            hb(chunk, a, -64, b);
            if (((Boolean) this.oo.get()).booleanValue()) {
                hd(chunk, a);
            }
            this.FA.put(d, a);
            hg(d, a);
            this.Cp.decrementAndGet();
        } catch (Throwable th) {
            this.Cp.decrementAndGet();
            throw th;
        }
    }

    private void hb(WorldChunk chunk, ChunkFinder_ae analysis, int minY, int maxY) {
        ChunkSection[] p = chunk.getSectionArray();
        int q = chunk.getBottomY();
        int r = chunk.getPos().getStartX();
        int s = chunk.getPos().getStartZ();
        for (int k = 0; k < p.length && this.rq; k++) {
            ChunkSection g = p[k];
            if (g != null && !g.isEmpty()) {
                int h = q + (k * 16L);
                if (h + 16>= minY && h <= maxY && hc(g)) {
                    int i = Math.max(0, minY - h);
                    int j = Math.min(15, maxY - h);
                    for (int f = 0; f < 16; f++) {
                        for (int e = 0; e < 16L; e++) {
                            for (int d = i; d <= j; d++) {
                                if (!this.rq) {
                                    return;
                                }
                                BlockState a = g.getBlockState(f, d, e);
                                if (!a.isAir()) {
                                    int b = h + d;
                                    BlockPos c = new BlockPos(r + f, b, s + e);
                                    hf(c, a, b, analysis);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean hc(ChunkSection section) {
        return section.getBlockStateContainer().hasAny(this::hh);
    }

    private void hd(WorldChunk chunk, ChunkFinder_ae analysis) {
        if (this.mc.world == null) {
            return;
        }
        int r = chunk.getPos().getStartX();
        int s = chunk.getPos().getStartZ();
        int t = ((Integer) this.aq.get()).intValue();
        int u = ((Integer) this.ue.get()).intValue();
        int v = ((Integer) this.ty.get()).intValue();
        List<Block> w = (List) this.fd.get();
        boolean x = ((Boolean) this.uD.get()).booleanValue();
        for (int o = 0; o < 16L; o++) {
            for (int n = 0; n < 16; n++) {
                int i = r + o;
                int j = s + n;
                Block k = null;
                int l = -1;
                int m = 0;
                for (int f = t; f <= u; f++) {
                    BlockState c = this.mc.world.getBlockState(new BlockPos(i, f, j));
                    Block d = c.getBlock();
                    boolean e = w.contains(d);
                    if (e && d == k) {
                        m++;
                    } else {
                        if (m >= v && k != null) {
                            if (((!x || he(i, l, m, j, k)) ? 1: 0) != 0) {
                                this.jC.add(new BlockPos(i, l, j));
                                analysis.oJ += 1;
                                if (((Boolean) this.tg.get()).booleanValue()) {
                                    for (int a = l; a < l + m; a++) {
                                        this.fP.put(new BlockPos(i, a, j), new ChunkFinder_ah(ChunkFinder_ai.nK, System.currentTimeMillis()));
                                    }
                                }
                            }
                        }
                        if (e) {
                            k = d;
                            l = f;
                            m = 1;
                        } else {
                            k = null;
                            l = -1;
                            m = 0;
                        }
                    }
                }
                if (m >= v && k != null) {
                    if (((!x || he(i, l, m, j, k)) ? 1: 0) != 0) {
                        this.jC.add(new BlockPos(i, l, j));
                        analysis.oJ += 1;
                        if (((Boolean) this.tg.get()).booleanValue()) {
                            for (int g = l; g < l + m; g++) {
                                this.fP.put(new BlockPos(i, g, j), new ChunkFinder_ah(ChunkFinder_ai.nK, System.currentTimeMillis()));
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [boolean, int] */
    private boolean he(int wx, int runStart, int runLen, int wz, Block columnBlock) {
        if (this.mc.world == null) {
            return 0;
        }
        Direction[] k = new Direction[4];
        k[0] = Direction.NORTH;
        k[1] = Direction.SOUTH;
        k[2] = Direction.EAST;
        k[3] = Direction.WEST;
        for (int e = runStart; e < runStart + runLen; e++) {
            int length = k.length;
            for (int i = 0; i < length; i++) {
                Direction d = k[i];
                BlockPos c = new BlockPos(wx + d.getOffsetX(), e, wz + d.getOffsetZ());
                try {
                    Block a = this.mc.world.getBlockState(c).getBlock();
                    if (a == columnBlock) {
                        return 0;
                    }
                } catch (Exception e2) {
                    return 0;
                }
            }
        }
        return 1;
    }

    private void hf(BlockPos bp, BlockState state, int worldY, ChunkFinder_ae analysis) {
        ChunkFinder_ai e = null;
        if (((Boolean) this.fh.get()).booleanValue() && hm(state)) {
            analysis.qH += 1;
            return;
        }
        if (((Boolean) this.Ed.get()).booleanValue() && hi(state) && worldY >= ((Integer) this.tZ.get()).intValue()) {
            analysis.dq += 1;
            e = ChunkFinder_ai.yo;
        } else if (((Boolean) this.hK.get()).booleanValue() && hj(state) && worldY >= ((Integer) this.BJ.get()).intValue()) {
            analysis.hv += 1;
            e = ChunkFinder_ai.mD;
        } else if (((Boolean) this.ka.get()).booleanValue() && hk(state) && worldY >= ((Integer) this.uq.get()).intValue()) {
            analysis.ky += 1;
            e = ChunkFinder_ai.wa;
        } else if (((Boolean) this.vL.get()).booleanValue() && hl(state) && this.mc.world != null && this.mc.world.getRegistryKey() != World.END) {
            analysis.Ao += 1;
            e = ChunkFinder_ai.ww;
        }
        if (e != null && ((Boolean) this.tg.get()).booleanValue()) {
            this.fP.put(bp, new ChunkFinder_ah(e, System.currentTimeMillis()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean, int] */
    private void hg(ChunkPos pos, ChunkFinder_ae analysis) {
        if (((Boolean) this.fh.get()).booleanValue() && analysis.qH >= ((Integer) this.uj.get()).intValue()) {
            if (((Boolean) this.sy.get()).booleanValue() && this.mc.player != null) {
                String str = "ChunkFinder [%d,%d] - Trial chamber (%d blocks)";
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(pos.x);
                objArr[1] = Integer.valueOf(pos.z);
                objArr[2] = Integer.valueOf(analysis.qH);
                hn(str.formatted(objArr), 0);
            }
            this.kJ.remove(pos);
            this.la.remove(pos);
            return;
        }
        int i = 0;
        StringBuilder d = new StringBuilder();
        if (((Boolean) this.Ed.get()).booleanValue() && analysis.dq >= ((Integer) this.rz.get()).intValue()) {
            i = 1;
            d.append("Deepslate[").append(analysis.dq).append("] ");
        }
        if (((Boolean) this.ka.get()).booleanValue() && analysis.ky >= ((Integer) this.wl.get()).intValue()) {
            i = 1;
            d.append("CobbledDeepslate[").append(analysis.ky).append("] ");
        }
        if (((Boolean) this.hK.get()).booleanValue() && analysis.hv >= ((Integer) this.ij.get()).intValue()) {
            i = 1;
            d.append("RotatedDeepslate[").append(analysis.hv).append("] ");
        }
        if (((Boolean) this.vL.get()).booleanValue() && analysis.Ao >= ((Integer) this.Cb.get()).intValue()) {
            i = 1;
            d.append("EndStone[").append(analysis.Ao).append("] ");
        }
        if (((Boolean) this.oo.get()).booleanValue() && analysis.oJ > 0) {
            i = 1;
            d.append("Column[").append(analysis.oJ).append("] ");
        }
        if (i != 0) {
            if (this.kJ.add(pos)) {
                String str2 = "ChunkFinder [%d,%d] - %s";
                Object[] objArr2 = new Object[3];
                objArr2[0] = Integer.valueOf(pos.x);
                objArr2[1] = Integer.valueOf(pos.z);
                objArr2[2] = d.toString().trim();
                hn(str2.formatted(objArr2), 1);
                return;
            }
            return;
        }
        this.kJ.remove(pos);
        this.la.remove(pos);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    private boolean hh(BlockState state) {
        Block b = state.getBlock();
        return (b == Blocks.DEEPSLATE || b == Blocks.COBBLED_DEEPSLATE || ((List) this.gR.get()).contains(b) || b == Blocks.WAXED_COPPER_BLOCK || b == Blocks.WAXED_OXIDIZED_COPPER || b == Blocks.TUFF_BRICKS || ((List) this.fd.get()).contains(b)) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    private boolean hi(BlockState s) {
        return (s.getBlock() == Blocks.DEEPSLATE && s.contains(Properties.AXIS)) ? s.get(Properties.AXIS) == Direction.class_2351.Y ? 1: 0: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    private boolean hj(BlockState s) {
        return (s.getBlock() == Blocks.DEEPSLATE && s.contains(Properties.AXIS)) ? s.get(Properties.AXIS) != Direction.class_2351.Y ? 1: 0: 0;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    private boolean hk(BlockState s) {
        return s.getBlock() == Blocks.COBBLED_DEEPSLATE ? 1: 0;
    }

    private boolean hl(BlockState s) {
        return ((List) this.gR.get()).contains(s.getBlock());
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    private boolean hm(BlockState s) {
        Block b = s.getBlock();
        return (b == Blocks.WAXED_COPPER_BLOCK || b == Blocks.WAXED_OXIDIZED_COPPER || b == Blocks.TUFF_BRICKS) ? 1: 0;
    }

    private void hn(String message, boolean checkCooldown) {
        long c = System.currentTimeMillis();
        if (this.ho.size() >= ((Integer) this.fu.get()).intValue()) {
            return;
        }
        if (checkCooldown) {
        }
        this.mc.execute(() -> {
            switch (((ChunkFinder_ag) this.mz.get()).ordinal()) {
                case 0:
                    if (((Boolean) this.xY.get()).booleanValue() && this.mc.player != null) {
                        this.mc.player.sendMessage(Text.literal(message), 0);
                    }
                    break;
                case 1:
                    this.mc.getToastManager().add(new ChunkFinder_af(Text.literal("ChunkFinder"), Text.literal(message)));
                    break;
                case 2:
                    if (((Boolean) this.xY.get()).booleanValue() && this.mc.player != null) {
                        this.mc.player.sendMessage(Text.literal(message), 0);
                    }
                    this.mc.getToastManager().add(new ChunkFinder_af(Text.literal("ChunkFinder"), Text.literal(message)));
                    break;
            }
            if (((Boolean) this.yr.get()).booleanValue()) {
                this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.5f));
            }
            this.ho.offer(Long.valueOf(c));
        });
    }

    private void ho() {
        if (this.mc.player == null) {
            return;
        }
        int a = ((Integer) this.mc.options.getViewDistance().getValue()).intValue();
        int b = ((int) this.mc.player.getX()) >> 4L;
        int c = ((int) this.mc.player.getZ()) >> 4;
        this.kJ.removeIf(pos -> {
            boolean z = (Math.abs(pos.x - b) > a + (5) || Math.abs(pos.z - c) > a + 5L) ? 1: 0;
            if (z != 0) {
                this.FA.remove(pos);
                this.la.remove(pos);
            }
            return z;
        });
        this.mA.removeIf(pos2 -> {
            return (Math.abs(pos2.x - b) > a + (3) || Math.abs(pos2.z - c) > a + 3L) ? 1: 0;
        });
        this.fP.entrySet().removeIf(e -> {
            return Vec3d.of(new BlockPos((int) this.mc.player.getX(), (int) this.mc.player.getY(), (int) this.mc.player.getZ())).distanceTo(Vec3d.ofCenter((Vec3i) e.getKey())) > ((double) ((a * 16L) + 80L)) ? 1: 0;
        });
        this.jC.removeIf(b2 -> {
            return Vec3d.of(new BlockPos((int) this.mc.player.getX(), (int) this.mc.player.getY(), (int) this.mc.player.getZ())).distanceTo(Vec3d.ofCenter(b2)) > ((double) ((a * 16L) + 80)) ? 1: 0;
        });
    }

    @EventHandler
    private void hp(Render3DEvent event) {
        if (this.mc.player == null) {
            return;
        }
        Color c = new Color((Color) this.h.get());
        int d = 0;
        for (ChunkPos a : this.kJ) {
            int i = d;
            d++;
            if (i > 50) {
                break;
            } else {
                hq(event, a, c);
            }
        }
        if (((Boolean) this.tg.get()).booleanValue()) {
            hr(event);
        }
    }

    private void hq(Render3DEvent event, ChunkPos pos, Color color) {
        double d = ((Double) this.xc.get()).doubleValue();
        double e = ((Double) this.wh.get()).doubleValue();
        event.renderer.box(new Box(pos.getStartX(), d, pos.getStartZ(), pos.getEndX() + 1L, d + e, pos.getEndZ() + 1), color, color, (ShapeMode) this.qr.get(), 0);
    }

    private void hr(Render3DEvent event) {
        Color b;
        int e = 0;
        for (Map.Entry<BlockPos, ChunkFinder_ah> c : this.fP.entrySet()) {
            if (e < ((Integer) this.iH.get()).intValue()) {
                BlockPos a = c.getKey();
                if (new Vec3d(this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ()).distanceTo(Vec3d.ofCenter(a)) <= ((Integer) this.mc.options.getViewDistance().getValue()).intValue() * (16) && (b = hs(c.getValue().Bt)) != null) {
                    event.renderer.box(new Box(a), b, b, (ShapeMode) this.ul.get(), 0);
                    e++;
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Color hs(ChunkFinder_ai type) throws MatchException {
        switch (type.ordinal()) {
            case 0:
                return new Color((Color) this.DQ.get());
            case 1:
                return new Color((Color) this.na.get());
            case 2:
                return new Color((Color) this.jd.get());
            case 3:
                return new Color((Color) this.Eo.get());
            case 4:
                return new Color((Color) this.bc.get());
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    public String getInfoString() {
        if (((Boolean) this.tg.get()).booleanValue()) {
            String str = "C:%d B:%d Col:%d";
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(this.kJ.size());
            objArr[1] = Integer.valueOf(this.fP.size());
            objArr[2] = Integer.valueOf(this.jC.size());
            return str.formatted(objArr);
        }
        return String.valueOf(this.kJ.size());
    }
}
