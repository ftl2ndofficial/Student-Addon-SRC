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
import meteordevelopment.meteorclient.settings.BlockListSetting;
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
import net.minecraft.util.math.ChunkPos;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.text.Text;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.sound.SoundEvents;

/* JADX INFO: compiled from: BedrockPocketESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:BedrockPocketESP.class */
public class BedrockPocketESP extends Module {
    private final SettingGroup bN;
    private final SettingGroup sf;
    private final SettingGroup sR;
    private final SettingGroup qf;
    private final Color eN;
    private final Setting<Boolean> DI;
    private final Setting<Integer> vD;
    private final Setting<Boolean> yt;
    private final Setting<Boolean> kB;
    private final Setting<BedrockPocketESP_W> aB;
    private final Setting<List<Block>> rl;
    private final Setting<Boolean> hS;
    private final Setting<SettingColor> bn;
    private final Setting<SettingColor> nh;
    private final Setting<List<Block>> Ce;
    private final Setting<SettingColor> wn;
    private final Setting<ShapeMode> bk;
    private final Setting<Boolean> ic;
    private final Setting<Integer> jD;
    private static final int kC = -64;
    private static final int ji = -60;
    private static final int gC = 0;
    private static final int ys = 4;
    private static final int sq = 123;
    private static final int vH = 127;
    private static final List<Integer> gh;
    private static final List<Integer> fs;
    private static final List<Integer> DC;
    private String AG;
    private final Set<BlockPos> Cn;
    private final Set<BlockPos> te;
    private ExecutorService gA;
    private volatile boolean Fl;
    private static CallSite fD(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "+";
        objArr[1] = "p";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite fE(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Pocket at ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite fF(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "BedrockPocketESP: Pocket found at ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite fG(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[4];
        objArr[0] = "§5[§dBedrockPocketESP§5] §cPocket found at §f";
        objArr[1] = " §7(";
        objArr[2] = ") §eChunk: ";
        objArr[3] = ", ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    static {
        List<Integer> d = new ArrayList<>();
        for (int a = -64; a <= -60; a++) {
            d.add(Integer.valueOf(a));
        }
        gh = Collections.unmodifiableList(d);
        List<Integer> e = new ArrayList<>();
        for (int b = 0; b <= 4; b++) {
            e.add(Integer.valueOf(b));
        }
        fs = Collections.unmodifiableList(e);
        List<Integer> f = new ArrayList<>();
        for (int c = 123; c <= 127L; c++) {
            f.add(Integer.valueOf(c));
        }
        DC = Collections.unmodifiableList(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v61, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean, int] */
    public BedrockPocketESP() {
        super(StudentAddon_o.fQ, "bedrock-pocket-esp", "Finds bedrock pockets used for hidden spawner bases.");
        this.bN = this.settings.getDefaultGroup();
        this.sf = this.settings.createGroup("Block Filter");
        this.sR = this.settings.createGroup("Render");
        this.qf = this.settings.createGroup("Performance");
        this.eN = new Color();
        this.DI = this.StudentAddon.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("play-sound")).description("Play sound when pocket found.")).defaultValue(Boolean.valueOf(1L))).build());
        this.vD = this.StudentAddon.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("min-pocket-size")).description("Minimum number of blocks to consider an area a pocket.")).defaultValue(Integer.valueOf(1))).min(1).sliderMax(50).onChanged(this::fp)).build());
        this.yt = this.StudentAddon.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-disconnect")).description("Automatically disconnect when a pocket is found.")).defaultValue(Boolean.valueOf(0))).build());
        this.kB = this.StudentAddon.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-notify")).description("Send chat notification when pocket found.")).defaultValue(Boolean.valueOf(1))).build());
        this.aB = this.sf.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("filter-mode")).description("Whitelist: chỉ detect pocket chứa các block trong list. Blacklist: bỏ qua pocket chứa block trong list.")).defaultValue(BedrockPocketESP_W.oH)).build());
        this.rl = this.sf.add(((BlockListSetting.Builder) ((BlockListSetting.Builder) ((BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("block-list")).description("Block list for whitelist/blacklist filter.")).defaultValue(List.of(Blocks.AIR, Blocks.CAVE_AIR, Blocks.VOID_AIR, Blocks.SPAWNER, Blocks.CHEST, Blocks.WATER, Blocks.LAVA, Blocks.STONE, Blocks.COBBLESTONE, Blocks.OBSIDIAN))).onChanged(b -> {
            fp((Integer) this.vD.get());
        })).build());
        this.hS = this.sR.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("show-esp")).description("Highlight pocket blocks.")).defaultValue(Boolean.valueOf(1))).build());
        this.bn = this.sR.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("overworld-color")).description("Color for overworld pockets.")).defaultValue(new SettingColor(255, 50, 50, 150)).build());
        this.nh = this.sR.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("nether-color")).description("Color for nether pockets.")).defaultValue(new SettingColor(255, 150, 0, 150)).build());
        this.Ce = this.sR.add(((BlockListSetting.Builder) ((BlockListSetting.Builder) ((BlockListSetting.Builder) new BlockListSetting.Builder().name("patch-blocks")).description("Blocks considered as patched holes.")).defaultValue(List.of(Blocks.OBSIDIAN))).build());
        this.wn = this.sR.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("patched-color")).description("Color for patched pockets.")).defaultValue(new SettingColor(0, 255, 100, 150)).build());
        SettingGroup settingGroup = this.sR;
        EnumSetting.Builder builder = (EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).description("Shape mode of the pocket ESP.")).defaultValue(ShapeMode.Both);
        Setting<Boolean> setting = this.hS;
        Objects.requireNonNull(setting);
        this.bk = settingGroup.add(((EnumSetting.Builder) builder.visible(setting::get)).build());
        this.ic = this.qf.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("threading")).description("Use multi-threading for scanning.")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup2 = this.qf;
        IntSetting.Builder builderSliderRange = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("thread-count")).description("Number of threads.")).defaultValue(Integer.valueOf(2))).min(1).max(4).sliderRange(1, 4);
        Setting<Boolean> setting2 = this.ic;
        Objects.requireNonNull(setting2);
        this.jD = settingGroup2.add(((IntSetting.Builder) builderSliderRange.visible(setting2::get)).build());
        this.Cn = ConcurrentHashMap.newKeySet();
        this.te = ConcurrentHashMap.newKeySet();
        this.Fl = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null) {
            return;
        }
        this.AG = this.mc.world.getRegistryKey().getValue().toString();
        this.Cn.clear();
        this.Fl = 0;
        if (((Boolean) this.ic.get()).booleanValue()) {
            this.gA = Executors.newFixedThreadPool(((Integer) this.jD.get()).intValue());
        }
        for (Chunk b : Utils.chunks()) {
            if (b instanceof WorldChunk) {
                WorldChunk a = (WorldChunk) b;
                fg(a);
            }
        }
    }

    public void onDeactivate() {
        if (this.gA != null) {
            this.gA.shutdownNow();
            this.gA = null;
        }
        this.Cn.clear();
    }

    @EventHandler
    private void fc(ChunkDataEvent event) {
        WorldChunk a = event.chunk();
        if (a instanceof WorldChunk) {
            fg(a);
        }
    }

    @EventHandler
    private void fd(BlockUpdateEvent event) {
        if (ft(event.pos.getY())) {
            ChunkPos c = new ChunkPos(event.pos);
            WorldChunk class_2818VarMethod_8497 = this.mc.world.getChunk(c.x, c.z);
            if (class_2818VarMethod_8497 instanceof WorldChunk) {
                WorldChunk a = class_2818VarMethod_8497;
                fg(a);
            }
        }
    }

    @EventHandler
    private void fe(PacketEvent.Receive event) {
        UnloadChunkS2CPacket class_2666Var = event.packet;
        if (class_2666Var instanceof UnloadChunkS2CPacket) {
            UnloadChunkS2CPacket b = class_2666Var;
            ChunkPos a = b.comp_1726();
            this.Cn.removeIf(p -> {
                return new ChunkPos(p).equals(a);
            });
        }
    }

    @EventHandler
    private void ff(Render3DEvent event) {
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        String e = this.mc.world.getRegistryKey().getValue().toString();
        this.eN.set(e.contains("nether") ? (Color) this.nh.get() : (Color) this.bn.get());
        if (((Boolean) this.hS.get()).booleanValue()) {
            for (BlockPos a : this.Cn) {
                event.renderer.box(a, this.eN, this.eN, (ShapeMode) this.bk.get(), 0);
            }
            Color c = new Color((Color) this.wn.get());
            for (BlockPos b : this.te) {
                event.renderer.box(b, c, c, (ShapeMode) this.bk.get(), 0);
            }
        }
    }

    private void fg(WorldChunk chunk) {
        if (((Boolean) this.ic.get()).booleanValue() && this.gA != null && !this.gA.isShutdown()) {
            this.gA.submit(() -> {
                fh(chunk);
            });
        } else {
            fh(chunk);
        }
    }

    private void fh(WorldChunk chunk) {
        if (this.mc.world == null || chunk == null) {
            return;
        }
        ChunkPos b = chunk.getPos();
        this.Cn.removeIf(p -> {
            return new ChunkPos(p).equals(b);
        });
        this.te.removeIf(p2 -> {
            return new ChunkPos(p2).equals(b);
        });
        List<Integer> c = fq();
        if (c.isEmpty()) {
            return;
        }
        fi(chunk, c);
    }

    private void fi(WorldChunk chunk, List<Integer> yLevels) {
        ChunkPos i = chunk.getPos();
        int j = i.getStartX();
        int k = i.getStartZ();
        Set<BlockPos> l = new HashSet<>();
        Iterator<Integer> it = yLevels.iterator();
        while (it.hasNext()) {
            int f = it.next().intValue();
            for (int e = 0; e < 16L; e++) {
                for (int d = 0; d < 16; d++) {
                    BlockPos a = new BlockPos(j + e, f, k + d);
                    if (!l.contains(a)) {
                        BlockState b = fr(a);
                        if (!fs(b) && fm(b)) {
                            List<BlockPos> c = fj(a, yLevels, l);
                            if (c.size() >= ((Integer) this.vD.get()).intValue() && fk(c) && fn(c)) {
                                if (fl(c)) {
                                    this.te.addAll(c);
                                } else {
                                    this.Cn.addAll(c);
                                }
                                fo(c.get(0));
                            }
                        }
                    }
                }
            }
        }
    }

    private List<BlockPos> fj(BlockPos start, List<Integer> yLevels, Set<BlockPos> processed) {
        List<BlockPos> h = new ArrayList<>();
        Queue<BlockPos> i = new LinkedList<>();
        i.offer(start);
        while (!i.isEmpty() && h.size() < 200L) {
            BlockPos c = i.poll();
            if (!processed.contains(c) && yLevels.contains(Integer.valueOf(c.getY()))) {
                BlockState d = fr(c);
                if (!fs(d) && fm(d)) {
                    processed.add(c);
                    h.add(c);
                    Direction[] class_2350VarArrValues = Direction.values();
                    int length = class_2350VarArrValues.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        Direction b = class_2350VarArrValues[i2];
                        BlockPos a = c.offset(b);
                        if (!processed.contains(a)) {
                            i.offer(a);
                        }
                    }
                }
            }
        }
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean fk(List<BlockPos> group) {
        Set<BlockPos> f = new HashSet<>(group);
        List<Block> g = (List) this.Ce.get();
        for (BlockPos d : group) {
            Direction[] class_2350VarArrValues = Direction.values();
            int length = class_2350VarArrValues.length;
            for (int i = 0; i < length; i++) {
                Direction c = class_2350VarArrValues[i];
                BlockPos a = d.offset(c);
                if (!f.contains(a)) {
                    BlockState b = fr(a);
                    if (!fs(b) && !g.contains(b.getBlock())) {
                        return 0;
                    }
                }
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    private boolean fl(List<BlockPos> group) {
        List<Block> g = (List) this.Ce.get();
        for (BlockPos a : group) {
            if (g.contains(fr(a).getBlock())) {
                return 1;
            }
        }
        Set<BlockPos> h = new HashSet<>(group);
        for (BlockPos e : group) {
            Direction[] class_2350VarArrValues = Direction.values();
            int length = class_2350VarArrValues.length;
            for (int i = 0; i < length; i++) {
                Direction d = class_2350VarArrValues[i];
                BlockPos b = e.offset(d);
                if (!h.contains(b)) {
                    BlockState c = fr(b);
                    if (!fs(c) && g.contains(c.getBlock())) {
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    private boolean fm(BlockState state) {
        boolean b = ((List) this.rl.get()).contains(state.getBlock());
        return this.DripstoneESP.get() == BedrockPocketESP_W.oH ? b : !b ? 1: 0;
    }

    private boolean fn(List<BlockPos> group) {
        List<Block> b = (List) this.rl.get();
        if (this.DripstoneESP.get() == BedrockPocketESP_W.oH) {
            return group.stream().allMatch(p -> {
                return b.contains(fr(p).getBlock());
            });
        }
        return group.stream().noneMatch(p2 -> {
            return b.contains(fr(p2).getBlock());
        });
    }

    private void fo(BlockPos pos) {
        this.mc.execute(() -> {
            if (((Boolean) this.kB.get()).booleanValue()) {
                String a = this.mc.world != null ? this.mc.world.getRegistryKey().getValue().toString() : "unknown";
                ChunkPos b = new ChunkPos(pos);
                info((String) fG(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(pos.toShortString(), fu(a), b.x, b.z) /* invoke-custom */, new Object[0]);
            }
            this.mc.getToastManager().add(new BedrockPocketESP_V(Text.literal("BedrockPocketESP"), Text.literal((String) fE(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(pos.toShortString()) /* invoke-custom */)));
            if (((Boolean) this.DI.get()).booleanValue()) {
                this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.BLOCK_SPAWNER_PLACE, 1.5f));
            }
            if (((Boolean) this.yt.get()).booleanValue() && !this.Fl) {
                this.Fl = 1;
                if (this.mc.player != null) {
                    this.mc.player.networkHandler.getConnection().disconnect(Text.literal((String) fF(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(pos.toShortString()) /* invoke-custom */));
                }
            }
        });
    }

    private void fp(Integer value) {
        if (isActive() && this.mc.world != null) {
            this.Cn.clear();
            this.te.clear();
            for (Chunk b : Utils.chunks()) {
                if (b instanceof WorldChunk) {
                    WorldChunk a = (WorldChunk) b;
                    fg(a);
                }
            }
        }
    }

    private List<Integer> fq() {
        String str = this.AG;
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
            case gC /* 0 */:
                return gh;
            case 1:
                List<Integer> a = new ArrayList<>();
                a.addAll(fs);
                a.addAll(DC);
                return a;
            default:
                return Collections.emptyList();
        }
    }

    private BlockState fr(BlockPos pos) {
        return this.mc.world == null ? Blocks.BEDROCK.getDefaultState() : this.mc.world.getBlockState(pos);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    private static boolean fs(BlockState state) {
        return state.getBlock() == Blocks.BEDROCK ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    private boolean ft(int y) {
        return ((y < (-64) || y > -60L) && (y < 0 || y > 4L) && (y < (123) || y > 127L)) ? 0: 1;
    }

    private static String fu(String dim) {
        int i = -1;
        switch (dim.hashCode()) {
            case -1526768685:
                if (dim.equals("minecraft:the_nether")) {
                    i = 1;
                }
                break;
            case 1104210353:
                if (dim.equals("minecraft:overworld")) {
                    i = 0;
                }
                break;
        }
        switch (i) {
            case gC /* 0 */:
                return "Overworld";
            case 1:
                return "Nether";
            default:
                return dim;
        }
    }

    public String getInfoString() {
        return (String) fD(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(this.Cn.size(), this.te.size()) /* invoke-custom */;
    }
}
