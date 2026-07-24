package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.ColorSetting;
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
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.LightType;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.sound.SoundEvents;

/* JADX INFO: renamed from: al, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClusterFinder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:al.class */
public class ClusterFinder extends Module {
    private final SettingGroup bF;
    private final SettingGroup rj;
    private final SettingGroup cH;
    private final SettingGroup EM;
    private final Setting<Boolean> Bn;
    private final Setting<Boolean> vn;
    private final Setting<Integer> fk;
    private final Setting<SettingColor> FY;
    private final Setting<ShapeMode> yl;
    private final Setting<Boolean> T;
    private final Setting<SettingColor> ux;
    private final Setting<Boolean> fT;
    private final Setting<SettingColor> EZ;
    private final Setting<ShapeMode> ha;
    private final Setting<Integer> uR;
    private final Setting<Boolean> bh;
    private final Setting<Boolean> CG;
    private final Setting<Boolean> fz;
    private final Setting<Integer> Fv;
    private final Setting<Boolean> rv;
    private final Set<BlockPos> eQ;
    private final Set<BlockPos> zL;
    private final Set<ChunkPos> tG;
    private final Set<ChunkPos> FF;
    private ExecutorService aL;
    private volatile boolean nS;
    private static CallSite hT(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[4];
        objArr[0] = "Chunk ";
        objArr[1] = ", ";
        objArr[2] = " — ";
        objArr[3] = " clusters";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite hU(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "§5[§dCluster Finder§5] §d";
        objArr[1] = " §5at §d";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v68, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v147, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v80, types: [boolean, int] */
    public ClusterFinder() {
        super(StudentAddon_o.fQ, "cluster-finder", "ESP for amethyst clusters and buds with toast, sound, tracers, and threading.");
        this.bF = this.settings.createGroup("General");
        this.rj = this.settings.createGroup("Visual");
        this.cH = this.settings.createGroup("Notifications");
        this.EM = this.settings.createGroup("Threading");
        this.Bn = this.SpawnerOrder_bF.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-feedback")).description("Announce amethyst findings in chat")).defaultValue(Boolean.valueOf(1))).build());
        this.vn = this.SpawnerOrder_bF.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("use-min-cluster-mode")).description("Flag chunk by minimum cluster count instead of all budding fully grown")).defaultValue(Boolean.valueOf(0L))).build());
        SettingGroup settingGroup = this.bF;
        IntSetting.Builder builderSliderRange = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("min-cluster-count")).description("Minimum number of fully-grown clusters in a chunk to flag it")).defaultValue(Integer.valueOf(10))).min(1).max(100).sliderRange(1, 100);
        Setting<Boolean> setting = this.vn;
        Objects.requireNonNull(setting);
        this.fk = settingGroup.add(((IntSetting.Builder) builderSliderRange.visible(setting::get)).build());
        this.FY = this.rj.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("esp-color")).description("Color for ESP boxes around individual blocks")).defaultValue(new SettingColor(147, 0, 211, 100)).build());
        this.yl = this.rj.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).description("ESP box render mode")).defaultValue(ShapeMode.Both)).build());
        this.T = this.rj.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("tracers")).description("Draw tracers to amethyst blocks")).defaultValue(Boolean.valueOf(0L))).build());
        SettingGroup settingGroup2 = this.rj;
        ColorSetting.Builder builderDefaultValue = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("tracer-color")).description("Tracer line color")).defaultValue(new SettingColor(147, 0, 211, 200));
        Setting<Boolean> setting2 = this.T;
        Objects.requireNonNull(setting2);
        this.ux = settingGroup2.add(((ColorSetting.Builder) builderDefaultValue.visible(setting2::get)).build());
        this.fT = this.rj.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chunk-overlay")).description("Highlight chunks that contain amethyst blocks")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup3 = this.rj;
        ColorSetting.Builder builderDefaultValue2 = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("chunk-color")).description("Color for chunk highlight overlay")).defaultValue(new SettingColor(180, 50, 230, 40));
        Setting<Boolean> setting3 = this.fT;
        Objects.requireNonNull(setting3);
        this.EZ = settingGroup3.add(((ColorSetting.Builder) builderDefaultValue2.visible(setting3::get)).build());
        SettingGroup settingGroup4 = this.rj;
        EnumSetting.Builder builder = (EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("chunk-shape-mode")).description("Render mode for chunk overlay")).defaultValue(ShapeMode.Both);
        Setting<Boolean> setting4 = this.fT;
        Objects.requireNonNull(setting4);
        this.ha = settingGroup4.add(((EnumSetting.Builder) builder.visible(setting4::get)).build());
        SettingGroup settingGroup5 = this.rj;
        IntSetting.Builder builderSliderRange2 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("chunk-render-y")).description("Y level at which to render the chunk overlay plane")).defaultValue(Integer.valueOf(64))).min(-64).max(320).sliderRange(-64, 320);
        Setting<Boolean> setting5 = this.fT;
        Objects.requireNonNull(setting5);
        this.uR = settingGroup5.add(((IntSetting.Builder) builderSliderRange2.visible(setting5::get)).build());
        this.bh = this.cH.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("show-toast")).description("Show a toast notification when a cluster-rich chunk is found")).defaultValue(Boolean.valueOf(1L))).build());
        this.CG = this.cH.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("play-sound")).description("Play a sound when a cluster-rich chunk is found")).defaultValue(Boolean.valueOf(1))).build());
        this.fz = this.EM.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-threading")).description("Use multi-threading for chunk scanning")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup6 = this.EM;
        IntSetting.Builder builderSliderRange3 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("thread-pool-size")).description("Number of threads for scanning")).defaultValue(Integer.valueOf(2))).min(1).max(8).sliderRange(1, 8);
        Setting<Boolean> setting6 = this.fz;
        Objects.requireNonNull(setting6);
        this.Fv = settingGroup6.add(((IntSetting.Builder) builderSliderRange3.visible(setting6::get)).build());
        SettingGroup settingGroup7 = this.EM;
        BoolSetting.Builder builder2 = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("limit-chat-spam")).description("Reduce chat spam when threading is active")).defaultValue(Boolean.valueOf(1));
        Setting<Boolean> setting7 = this.fz;
        Objects.requireNonNull(setting7);
        this.rv = settingGroup7.add(((BoolSetting.Builder) builder2.visible(setting7::get)).build());
        this.eQ = ConcurrentHashMap.newKeySet();
        this.zL = ConcurrentHashMap.newKeySet();
        this.tG = ConcurrentHashMap.newKeySet();
        this.FF = ConcurrentHashMap.newKeySet();
        this.nS = 0;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.nS = 1;
        this.eQ.clear();
        this.zL.clear();
        this.tG.clear();
        this.FF.clear();
        if (((Boolean) this.fz.get()).booleanValue()) {
            this.aL = Executors.newFixedThreadPool(((Integer) this.Fv.get()).intValue());
        }
        for (Chunk b : Utils.chunks()) {
            if (b instanceof WorldChunk) {
                WorldChunk a = (WorldChunk) b;
                hF(a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        this.nS = 0;
        hE();
        this.eQ.clear();
        this.zL.clear();
        this.tG.clear();
        this.FF.clear();
    }

    private void hE() {
        if (this.aL != null && !this.FakeScoreboard.isShutdown()) {
            this.FakeScoreboard.shutdownNow();
            this.aL = null;
        }
    }

    private void hF(WorldChunk chunk) {
        if (((Boolean) this.fz.get()).booleanValue() && this.aL != null && !this.FakeScoreboard.isShutdown()) {
            this.FakeScoreboard.submit(() -> {
                hJ(chunk);
            });
        } else {
            hJ(chunk);
        }
    }

    @EventHandler
    private void hG(ChunkDataEvent event) {
        hF(event.chunk());
    }

    @EventHandler
    private void hH(BlockUpdateEvent event) {
        BlockPos b = event.pos;
        BlockState c = event.newState;
        Runnable d = () -> {
            if (hK(c, b)) {
                boolean a = this.eQ.add(b);
                if (a && ((Boolean) this.Bn.get()).booleanValue()) {
                    if (!((Boolean) this.fz.get()).booleanValue() || !((Boolean) this.rv.get()).booleanValue()) {
                        info((String) hU(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(hM(c), b.toShortString()) /* invoke-custom */, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            }
            this.eQ.remove(b);
        };
        if (((Boolean) this.fz.get()).booleanValue() && this.aL != null && !this.FakeScoreboard.isShutdown()) {
            this.FakeScoreboard.submit(d);
        } else {
            d.run();
        }
    }

    @EventHandler
    private void hI(Render3DEvent event) {
        Vec3d class_243Var;
        int i;
        if (this.mc.player == null) {
            return;
        }
        Map<ChunkPos, List<BlockPos>> q = new HashMap<>();
        for (BlockPos a : this.zL) {
            q.computeIfAbsent(new ChunkPos(a), k -> {
                return new ArrayList();
            }).add(a);
        }
        for (Map.Entry<ChunkPos, List<BlockPos>> f : q.entrySet()) {
            long d = f.getValue().stream().filter(this::hL).count();
            if (((Boolean) this.vn.get()).booleanValue()) {
                i = d >= ((long) ((Integer) this.fk.get()).intValue()) ? 1: 0;
            } else {
                i = (!f.getValue().stream().allMatch(this::hL) || f.getValue().isEmpty()) ? 0: 1;
            }
            if (i != 0) {
                boolean c = this.tG.add(f.getKey());
                if (c && this.FF.add(f.getKey())) {
                    ChunkPos b = f.getKey();
                    if (((Boolean) this.bh.get()).booleanValue()) {
                        this.mc.getToastManager().add(new ClusterFinder_ak(new ItemStack(Items.AMETHYST_SHARD), Text.literal("Ready to Harvest!"), Text.literal((String) hT(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE, Long.TYPE), "\u0002\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(b.x, b.z, d) /* invoke-custom */)));
                    }
                    if (((Boolean) this.CG.get()).booleanValue()) {
                        this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK, 1.5f));
                    }
                }
            }
        }
        Vec3d r = this.mc.player.getLerpedPos(event.tickDelta);
        Color s = new Color((Color) this.FY.get());
        Color t = new Color((Color) this.FY.get());
        Color u = new Color((Color) this.ux.get());
        for (BlockPos k2 : this.eQ) {
            if (this.tG.contains(new ChunkPos(k2))) {
                event.renderer.box(k2, s, t, (ShapeMode) this.yl.get(), 0);
                if (((Boolean) this.AutoTotemStudent.get()).booleanValue()) {
                    Vec3d i2 = Vec3d.ofCenter(k2);
                    if (this.mc.options.getPerspective().isFirstPerson()) {
                        Vec3d g = this.mc.player.getRotationVector();
                        class_243Var = new Vec3d(r.x + (g.field_0.5d), r.y + ((double) this.mc.player.getEyeHeight(this.mc.player.getPose())) + (g.field_0.5d), r.z + (g.field_0.5d));
                    } else {
                        class_243Var = new Vec3d(r.x, r.y + ((double) this.mc.player.getEyeHeight(this.mc.player.getPose())), r.z);
                    }
                    Vec3d j = class_243Var;
                    event.renderer.line(j.x, j.y, j.z, i2.x, i2.y, i2.z, u);
                }
            }
        }
        if (((Boolean) this.fT.get()).booleanValue()) {
            Color n = new Color((Color) this.EZ.get());
            double o = ((Integer) this.uR.get()).intValue();
            for (ChunkPos m : this.tG) {
                boolean l = this.eQ.stream().anyMatch(pos -> {
                    return new ChunkPos(pos).equals(m);
                });
                if (l) {
                    event.renderer.box(new Box(m.getStartX(), o, m.getStartZ(), m.getEndX() + 1L, o + 0.5d, m.getEndZ() + 1), n, n, (ShapeMode) this.ha.get(), 0);
                }
            }
        }
    }

    private void hJ(WorldChunk chunk) {
        if (!this.nS || chunk == null) {
            return;
        }
        ChunkPos h = chunk.getPos();
        int i = h.getStartX();
        int j = h.getStartZ();
        int k = chunk.getBottomY();
        int l = chunk.getBottomY() + chunk.getHeight();
        Set<BlockPos> m = new HashSet<>();
        Set<BlockPos> n = new HashSet<>();
        for (int e = i; e < i + 16L; e++) {
            for (int d = j; d < j + 16L; d++) {
                for (int c = k; c < l; c++) {
                    BlockPos a = new BlockPos(e, c, d);
                    BlockState b = chunk.getBlockState(a);
                    if (hK(b, a)) {
                        m.add(a);
                    } else if (b.isOf(Blocks.BUDDING_AMETHYST)) {
                        n.add(a);
                    }
                }
            }
        }
        this.zL.removeIf(pos -> {
            return (!new ChunkPos(pos).equals(h) || n.contains(pos)) ? 0: 1;
        });
        Set<BlockPos> set = this.zL;
        Objects.requireNonNull(set);
        n.forEach((v1) -> {
            r1.add(v1);
        });
        this.eQ.removeIf(pos2 -> {
            return (!new ChunkPos(pos2).equals(h) || m.contains(pos2)) ? 0: 1;
        });
        int o = 0;
        for (BlockPos f : m) {
            if (this.eQ.add(f)) {
                o++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean, int] */
    private boolean hK(BlockState state, BlockPos pos) {
        return state.isOf(Blocks.AMETHYST_CLUSTER) ? 1: this.mc.world == null ? 0: this.mc.world.getLightLevel(LightType.BLOCK, pos) == 5? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v44, types: [boolean, int] */
    private boolean hL(BlockPos pos) {
        if (this.mc.world == null) {
            return 0;
        }
        Direction[] class_2350VarArrValues = Direction.values();
        int length = class_2350VarArrValues.length;
        for (int i = 0; i < length; i++) {
            Direction d = class_2350VarArrValues[i];
            BlockPos a = pos.offset(d);
            if (!this.mc.world.isChunkLoaded(a.getX() >> 4, a.getZ() >> 4)) {
                return 0;
            }
            BlockState b = this.mc.world.getBlockState(a);
            if (!b.isSolidBlock(this.mc.world, a)) {
                int c = this.mc.world.getLightLevel(LightType.BLOCK, a);
                if (!b.isOf(Blocks.AMETHYST_CLUSTER) && c != 5) {
                    return 0;
                }
            }
        }
        return 1;
    }

    private String hM(BlockState state) {
        return state.isOf(Blocks.AMETHYST_CLUSTER) ? "Amethyst Cluster" : "Amethyst Block";
    }
}
