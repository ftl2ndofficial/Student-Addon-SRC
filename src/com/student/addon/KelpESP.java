package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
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
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.KelpPlantBlock;
import net.minecraft.block.KelpBlock;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

/* JADX INFO: compiled from: KelpESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:KelpESP.class */
public class KelpESP extends Module {
    private final SettingGroup CM;
    private final SettingGroup dX;
    private final Setting<SettingColor> sn;
    private final Setting<ShapeMode> si;
    private final Setting<Boolean> my;
    private final Setting<Integer> BM;
    private final Setting<Integer> qR;
    private final Set<ChunkPos> Gb;
    private final Set<ChunkPos> zV;
    private final ConcurrentHashMap<ChunkPos, Long> DF;
    private final AtomicLong Cm;
    private ExecutorService AM;
    private volatile boolean sB;
    private static CallSite nJ(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[4];
        objArr[0] = "§5[§dkelpEsp§5] §aChunk ";
        objArr[1] = " flagged: ";
        objArr[2] = "/";
        objArr[3] = " kelp tops at Y=62";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public KelpESP() {
        super(StudentAddon_o.fQ, "kelp-esp", "ESP for kelp chunks with suspicious patterns.");
        this.CM = this.settings.createGroup("General");
        this.dX = this.settings.createGroup("Performance");
        this.sn = this.CM.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("esp-color")).description("Kelp ESP box color")).defaultValue(new SettingColor(0, 255, 0, 100)).build());
        this.si = this.CM.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).description("Kelp ESP box render mode")).defaultValue(ShapeMode.Lines)).build());
        this.my = this.CM.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-feedback")).description("Announce flagged kelp chunks in chat")).defaultValue(Boolean.valueOf(1))).build());
        this.BM = this.dX.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("scan-delay")).description("Milliseconds giữa các lần scan")).defaultValue(Integer.valueOf(150))).range(50, 2000).sliderRange(50, 2000).build());
        this.qR = this.dX.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("max-concurrent-scans")).description("Số chunk scan đồng thời tối đa")).defaultValue(Integer.valueOf(3))).range(1, 8).sliderRange(1, 8).build());
        this.Gb = ConcurrentHashMap.newKeySet();
        this.zV = ConcurrentHashMap.newKeySet();
        this.DF = new ConcurrentHashMap<>();
        this.Cm = new AtomicLong(0L);
        this.sB = 0;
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
        this.Gb.clear();
        this.zV.clear();
        this.DF.clear();
        this.Cm.set(0L);
        this.sB = 1;
        this.AM = Executors.newFixedThreadPool(Math.max(1, Runtime.getRuntime().availableProcessors() / 2), r -> {
            Thread thread = new Thread(r, "KelpESP-Worker");
            thread.setDaemon(1);
            thread.setPriority(4);
            return thread;
        });
        this.AM.submit(() -> {
            try {
                for (WorldChunk class_2818Var : Utils.chunks()) {
                    if (!this.sB) {
                        break;
                    }
                    if (class_2818Var instanceof WorldChunk) {
                        WorldChunk b = class_2818Var;
                        ChunkPos a = b.getPos();
                        if (!this.zV.contains(a) && this.Cm.get() < ((Integer) this.qR.get()).intValue()) {
                            this.AM.submit(() -> {
                                nB(b);
                            });
                        }
                        Thread.sleep(((Integer) this.BM.get()).intValue());
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        this.sB = 0;
        if (this.AM != null) {
            this.AM.shutdownNow();
            this.AM = null;
        }
        this.Gb.clear();
        this.zV.clear();
        this.DF.clear();
        this.Cm.set(0L);
    }

    @EventHandler
    private void ny(ChunkDataEvent event) {
        if (this.sB) {
            ChunkPos b = event.chunk().getPos();
            if (!this.zV.contains(b)) {
                nA(event.chunk());
            }
        }
    }

    @EventHandler
    private void nz(BlockUpdateEvent event) {
        if (!this.sB || this.mc.world == null) {
            return;
        }
        BlockPos c = event.pos;
        WorldChunk class_2818VarMethod_22350 = this.mc.world.getChunk(c);
        if (class_2818VarMethod_22350 instanceof WorldChunk) {
            WorldChunk e = class_2818VarMethod_22350;
            ChunkPos f = e.getPos();
            long g = System.currentTimeMillis();
            Long h = this.DF.get(f);
            if (h == null || g - h.longValue() >= 2000L) {
                this.DF.put(f, Long.valueOf(g));
                this.zV.remove(f);
                nA(e);
            }
        }
    }

    private void nA(Chunk chunk) {
        if (chunk instanceof WorldChunk) {
            WorldChunk c = (WorldChunk) chunk;
            if (this.AM == null || this.AM.isShutdown() || this.Cm.get() >= ((Integer) this.qR.get()).intValue()) {
                return;
            }
            this.AM.submit(() -> {
                try {
                    Thread.sleep(((Integer) this.BM.get()).intValue() / 2L);
                    nB(c);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
    }

    private void nB(WorldChunk chunk) {
        if (!this.sB || chunk == null) {
            return;
        }
        ChunkPos b = chunk.getPos();
        if (this.zV.contains(b)) {
            return;
        }
        this.Cm.incrementAndGet();
        try {
            this.zV.add(b);
            nC(chunk);
        } finally {
            this.Cm.decrementAndGet();
        }
    }

    private void nC(WorldChunk chunk) {
        ChunkPos j = chunk.getPos();
        this.Gb.remove(j);
        int k = j.getStartX();
        int l = j.getStartZ();
        int m = chunk.getBottomY();
        int n = m + chunk.getHeight();
        int o = 0;
        int p = 0;
        for (int f = k; f < k + 16; f++) {
            for (int e = l; e < l + 16; e++) {
                if (!this.sB) {
                    return;
                }
                int c = -1;
                int d = -1;
                for (int b = m; b < n; b++) {
                    Block a = chunk.getBlockState(new BlockPos(f, b, e)).getBlock();
                    if ((a instanceof KelpBlock) || (a instanceof KelpPlantBlock)) {
                        if (c < 0) {
                            c = b;
                        }
                        d = b;
                    }
                }
                if (c >= 0 && (d - c) + 1L>= 8) {
                    o++;
                    if (d == 62L) {
                        p++;
                    }
                }
            }
        }
        if (o >= (10) && ((double) p) / ((double) o) >= 0.6d) {
            this.Gb.add(j);
            if (((Boolean) this.my.get()).booleanValue()) {
                int g = p;
                int h = o;
                this.mc.execute(() -> {
                    info((String) nJ(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(String.valueOf(j), g, h) /* invoke-custom */, new Object[0]);
                });
            }
        }
    }

    @EventHandler
    private void nD(Render3DEvent event) {
        if (this.mc.player == null) {
            return;
        }
        Color c = new Color((Color) this.sn.get());
        Color d = new Color((Color) this.sn.get());
        for (ChunkPos a : this.Gb) {
            event.renderer.box(a.getStartX(), 63.0d, a.getStartZ(), a.getStartX() + 16L, 63.0d, a.getStartZ() + 16, c, d, (ShapeMode) this.si.get(), 0);
        }
    }
}
