package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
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
import net.minecraft.util.math.ChunkPos;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

/* JADX INFO: compiled from: BedrockVoidESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:BedrockVoidESP.class */
public class BedrockVoidESP extends Module {
    private final SettingGroup vS;
    private final SettingGroup mN;
    private final SettingGroup qL;
    private final Setting<Integer> bL;
    private final Setting<Boolean> v;
    private final Setting<Boolean> tl;
    private final Setting<Boolean> dW;
    private final Setting<Integer> sA;
    private final Setting<SettingColor> fS;
    private final Setting<ShapeMode> jb;
    private final Setting<SettingColor> Bk;
    private final Setting<Boolean> yc;
    private final Setting<Integer> ET;
    private static final List<Integer> rg;
    private static final List<Integer> lW;
    private static final List<Integer> gI;
    private String af;
    private final Set<BlockPos> rc;
    private ExecutorService jh;
    private long ig;
    private int oi;
    private static CallSite gc(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "§5[§dBedrockVoidESP§5] §bVoid found§5: §b";
        objArr[1] = " blocks at ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v58, types: [boolean, int] */
    public BedrockVoidESP() {
        super(StudentAddon_o.fQ, "bedrock-void-esp", "Finds voids in bedrock layers. Useful for indicating places");
        this.vS = this.settings.getDefaultGroup();
        this.mN = this.settings.createGroup("Render");
        this.qL = this.settings.createGroup("Performance");
        this.bL = this.vS.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("min-void-size")).description("Minimum number of blocks to consider an area a void.")).defaultValue(Integer.valueOf(2))).min(1).sliderMax(50).onChanged(this::fS)).build());
        this.v = this.vS.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("show-esp")).description("Show the void ESP.")).defaultValue(Boolean.valueOf(1))).build());
        this.tl = this.vS.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("show-tracers")).description("Show tracers to the voids.")).defaultValue(Boolean.valueOf(0L))).build());
        this.dW = this.vS.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-feedback")).description("Announce voids in chat")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup = this.vS;
        IntSetting.Builder builderSliderRange = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("max-messages-per-minute")).description("Maximum void messages per minute (0 = unlimited)")).defaultValue(Integer.valueOf(10))).min(0).max(60).sliderRange(0, 60);
        Setting<Boolean> setting = this.dW;
        Objects.requireNonNull(setting);
        this.sA = settingGroup.add(((IntSetting.Builder) builderSliderRange.visible(setting::get)).build());
        SettingGroup settingGroup2 = this.mN;
        ColorSetting.Builder builderDefaultValue = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("esp-color")).description("Color of the void ESP.")).defaultValue(new SettingColor(240, 85, 80, 128));
        Setting<Boolean> setting2 = this.v;
        Objects.requireNonNull(setting2);
        this.fS = settingGroup2.add(((ColorSetting.Builder) builderDefaultValue.visible(setting2::get)).build());
        SettingGroup settingGroup3 = this.mN;
        EnumSetting.Builder builder = (EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).description("Shape mode of the void ESP.")).defaultValue(ShapeMode.Both);
        Setting<Boolean> setting3 = this.v;
        Objects.requireNonNull(setting3);
        this.jb = settingGroup3.add(((EnumSetting.Builder) builder.visible(setting3::get)).build());
        SettingGroup settingGroup4 = this.mN;
        ColorSetting.Builder builderDefaultValue2 = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("tracer-color")).description("Color of the void tracers.")).defaultValue(new SettingColor(255, 0, 0, 255));
        Setting<Boolean> setting4 = this.tl;
        Objects.requireNonNull(setting4);
        this.Bk = settingGroup4.add(((ColorSetting.Builder) builderDefaultValue2.visible(setting4::get)).build());
        this.yc = this.qL.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-threading")).description("Use multi-threading for chunk scanning (better performance)")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup5 = this.qL;
        IntSetting.Builder builderSliderRange2 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("thread-pool-size")).description("Number of threads to use for scanning")).defaultValue(Integer.valueOf(4))).min(1).max(8).sliderRange(1, 8);
        Setting<Boolean> setting5 = this.yc;
        Objects.requireNonNull(setting5);
        this.ET = settingGroup5.add(((IntSetting.Builder) builderSliderRange2.visible(setting5::get)).build());
        this.rc = ConcurrentHashMap.newKeySet();
        this.ig = 0L;
        this.oi = 0;
    }

    static {
        rg = List.of(Integer.valueOf(-64), Integer.valueOf(-63), Integer.valueOf(-62), Integer.valueOf(-61), Integer.valueOf(-60));
        lW = List.of(Integer.valueOf(0), Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4));
        gI = List.of(Integer.valueOf(123), Integer.valueOf(124), Integer.valueOf(125), Integer.valueOf(126), Integer.valueOf(127));
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null) {
            return;
        }
        this.af = this.mc.world.getRegistryKey().getValue().toString();
        if (((Boolean) this.yc.get()).booleanValue()) {
            this.jh = Executors.newFixedThreadPool(((Integer) this.ET.get()).intValue());
        }
        this.rc.clear();
        this.ig = 0L;
        this.oi = 0;
        for (Chunk b : Utils.chunks()) {
            if (b instanceof WorldChunk) {
                WorldChunk a = (WorldChunk) b;
                if (((Boolean) this.yc.get()).booleanValue() && this.jh != null && !this.jh.isShutdown()) {
                    this.jh.submit(() -> {
                        fM(a);
                    });
                } else {
                    fM(a);
                }
            }
        }
    }

    public void onDeactivate() {
        if (this.jh != null && !this.jh.isShutdown()) {
            this.jh.shutdownNow();
            this.jh = null;
        }
        this.rc.clear();
    }

    @EventHandler
    private void fJ(ChunkDataEvent event) {
        WorldChunk a = event.chunk();
        if (a instanceof WorldChunk) {
            if (((Boolean) this.yc.get()).booleanValue() && this.jh != null && !this.jh.isShutdown()) {
                this.jh.submit(() -> {
                    fM(a);
                });
            } else {
                fM(a);
            }
        }
    }

    @EventHandler
    private void fK(BlockUpdateEvent event) {
        BlockPos c = event.pos;
        BlockState class_2680Var = event.newState;
        List<Integer> e = fN();
        if (e.contains(Integer.valueOf(c.getY()))) {
            ChunkPos f = new ChunkPos(c);
            WorldChunk class_2818VarMethod_8497 = this.mc.world.getChunk(f.x, f.z);
            if (class_2818VarMethod_8497 instanceof WorldChunk) {
                WorldChunk a = class_2818VarMethod_8497;
                if (((Boolean) this.yc.get()).booleanValue() && this.jh != null && !this.jh.isShutdown()) {
                    this.jh.submit(() -> {
                        fM(a);
                    });
                } else {
                    fM(a);
                }
            }
        }
    }

    @EventHandler
    private void fL(PacketEvent.Receive event) {
        UnloadChunkS2CPacket class_2666Var = event.packet;
        if (class_2666Var instanceof UnloadChunkS2CPacket) {
            UnloadChunkS2CPacket b = class_2666Var;
            ChunkPos a = b.comp_1726();
            this.rc.removeIf(blockPos -> {
                return new ChunkPos(blockPos).equals(a);
            });
        }
    }

    private void fM(WorldChunk chunk) {
        if (this.mc.world == null || chunk == null) {
            return;
        }
        ChunkPos b = chunk.getPos();
        this.rc.removeIf(blockPos -> {
            return new ChunkPos(blockPos).equals(b);
        });
        List<Integer> c = fN();
        if (c.isEmpty()) {
            return;
        }
        fO(chunk, c);
    }

    private List<Integer> fN() {
        String str = this.af;
        int i = -1;
        switch (str.hashCode()) {
            case -1526768685:
                if (str.equals("minecraft:the_nether")) {
                    i = 1;
                }
                break;
            case 1104210353:
                if (str.equals("minecraft:overworld")) {
                    i = 0;
                }
                break;
        }
        switch (i) {
            case 0:
                return rg;
            case 1:
                List<Integer> a = new ArrayList<>();
                a.addAll(lW);
                a.addAll(gI);
                return a;
            default:
                return Collections.emptyList();
        }
    }

    private void fO(WorldChunk chunk, List<Integer> yLevels) {
        ChunkPos i = chunk.getPos();
        int j = i.getStartX();
        int k = i.getStartZ();
        Set<BlockPos> l = new HashSet<>();
        Iterator<Integer> it = yLevels.iterator();
        while (it.hasNext()) {
            int f = it.next().intValue();
            for (int e = 0; e < 16L; e++) {
                for (int d = 0; d < 16; d++) {
                    BlockPos b = new BlockPos(j + e, f, k + d);
                    if (!l.contains(b) && !fT(fR(b))) {
                        List<BlockPos> c = fP(b, yLevels, l);
                        if (c.size() >= ((Integer) this.StealItems_bL.get()).intValue() && fQ(c)) {
                            this.rc.addAll(c);
                            if (!c.isEmpty()) {
                                BlockPos a = c.get(0);
                                fU((String) gc(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, String.class), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(c.size(), a.toShortString()) /* invoke-custom */);
                            }
                        }
                    }
                }
            }
        }
    }

    private List<BlockPos> fP(BlockPos start, List<Integer> yLevels, Set<BlockPos> processed) {
        List<BlockPos> g = new ArrayList<>();
        Queue<BlockPos> h = new LinkedList<>();
        h.offer(start);
        while (!h.isEmpty() && g.size() < 200) {
            BlockPos c = h.poll();
            if (!processed.contains(c) && !fT(fR(c)) && yLevels.contains(Integer.valueOf(c.getY()))) {
                processed.add(c);
                g.add(c);
                Direction[] class_2350VarArrValues = Direction.values();
                int length = class_2350VarArrValues.length;
                for (int i = 0; i < length; i++) {
                    Direction b = class_2350VarArrValues[i];
                    BlockPos a = c.offset(b);
                    if (!processed.contains(a)) {
                        h.offer(a);
                    }
                }
            }
        }
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    private boolean fQ(List<BlockPos> group) {
        for (BlockPos c : group) {
            Direction[] class_2350VarArrValues = Direction.values();
            int length = class_2350VarArrValues.length;
            for (int i = 0; i < length; i++) {
                Direction b = class_2350VarArrValues[i];
                BlockPos a = c.offset(b);
                if (!group.contains(a) && !fT(fR(a))) {
                    return 0;
                }
            }
        }
        return 1;
    }

    private BlockState fR(BlockPos pos) {
        return this.mc.world == null ? Blocks.BEDROCK.getDefaultState() : this.mc.world.getBlockState(pos);
    }

    private void fS(Integer value) {
        if (isActive() && this.mc.world != null) {
            this.rc.clear();
            for (Chunk b : Utils.chunks()) {
                if (b instanceof WorldChunk) {
                    WorldChunk a = (WorldChunk) b;
                    if (((Boolean) this.yc.get()).booleanValue() && this.jh != null && !this.jh.isShutdown()) {
                        this.jh.submit(() -> {
                            fM(a);
                        });
                    } else {
                        fM(a);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    private static boolean fT(BlockState state) {
        return state.getBlock() == Blocks.BEDROCK ? 1: 0;
    }

    private void fU(String message) {
        if (((Boolean) this.dW.get()).booleanValue()) {
            long b = System.currentTimeMillis();
            long c = b / 60000L;
            if (c != this.ig) {
                this.ig = c;
                this.oi = 0;
            }
            int d = ((Integer) this.sA.get()).intValue();
            if (d == 0 || this.oi < d) {
                info(message, new Object[0]);
                this.oi += 1;
            }
        }
    }

    @EventHandler
    private void fV(Render3DEvent event) {
        if (((Boolean) this.v.get()).booleanValue()) {
            Color b = (Color) this.fS.get();
            for (BlockPos a : this.rc) {
                event.renderer.box(a, b, b, (ShapeMode) this.jb.get(), 0);
            }
        }
        if (((Boolean) this.tl.get()).booleanValue()) {
            Color e = (Color) this.Bk.get();
            Vec3d f = this.mc.gameRenderer.getCamera().getCameraPos();
            for (BlockPos d : this.rc) {
                Vec3d c = Vec3d.ofCenter(d);
                event.renderer.line(f.x, f.y, f.z, c.x, c.y, c.z, e);
            }
        }
    }
}
