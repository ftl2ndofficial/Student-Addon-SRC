package com.student.addon;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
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
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

/* JADX INFO: compiled from: TunnelESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TunnelESP.class */
public class TunnelESP extends Module {
    private final SettingGroup L;
    private final SettingGroup nL;
    private final Setting<Integer> CS;
    private final Setting<Boolean> or;
    private final Setting<Boolean> rt;
    private final Setting<Boolean> tx;
    private final Setting<Integer> mV;
    private final Setting<SettingColor> lt;
    private final Setting<SettingColor> uz;
    private final Setting<SettingColor> mJ;
    private final Setting<ShapeMode> hs;
    private final Map<ChunkPos, List<TunnelESP_cc>> EV;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private ExecutorService f1if;
    private volatile boolean sa;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v38, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v40, types: [boolean, int] */
    public TunnelESP() {
        super(StudentAddon_o.fQ, "tunnel-esp", "Highlights player-made tunnels (1x1, 3x1, 3x3) longer than min-length.");
        this.L = this.settings.createGroup("General");
        this.nL = this.settings.createGroup("Visual");
        this.CS = this.AutoMine_L.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("min-length")).description("Minimum tunnel length to highlight")).defaultValue(Integer.valueOf(10))).min(3).max(64).sliderRange(3, 64).build());
        this.or = this.AutoMine_L.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("detect-1x1")).description("Detect 1x1 tunnels")).defaultValue(Boolean.valueOf(1L))).build());
        this.rt = this.AutoMine_L.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("detect-3x1")).description("Detect 3x1 tunnels")).defaultValue(Boolean.valueOf(1))).build());
        this.tx = this.AutoMine_L.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("detect-3x3")).description("Detect 3x3 tunnels")).defaultValue(Boolean.valueOf(1))).build());
        this.mV = this.AutoMine_L.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("threads")).description("Number of scan threads")).defaultValue(Integer.valueOf(2))).min(1).max(4).sliderRange(1, 4).build());
        this.lt = this.nL.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("1x1-color")).description("Color for 1x1 tunnels")).defaultValue(new SettingColor(255, 0, 0, 80)).build());
        this.uz = this.nL.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("3x1-color")).description("Color for 3x1 tunnels")).defaultValue(new SettingColor(255, 165, 0, 80)).build());
        this.mJ = this.nL.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("3x3-color")).description("Color for 3x3 tunnels")).defaultValue(new SettingColor(0, 200, 255, 80)).build());
        this.hs = this.nL.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).defaultValue(ShapeMode.Both)).build());
        this.EV = new ConcurrentHashMap();
        this.sa = 0;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.sa = 1;
        this.EV.clear();
        this.f1if = Executors.newFixedThreadPool(((Integer) this.mV.get()).intValue());
        for (Chunk b : Utils.chunks()) {
            if (b instanceof WorldChunk) {
                WorldChunk a = (WorldChunk) b;
                wH(a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        this.sa = 0;
        if (this.f1if != null) {
            this.f1if.shutdownNow();
            this.f1if = null;
        }
        this.EV.clear();
    }

    private void wH(WorldChunk chunk) {
        if (this.f1if != null && !this.f1if.isShutdown()) {
            this.f1if.submit(() -> {
                wK(chunk);
            });
        } else {
            wK(chunk);
        }
    }

    @EventHandler
    private void wI(ChunkDataEvent event) {
        wH(event.chunk());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    @EventHandler
    private void wJ(Render3DEvent event) throws MatchException {
        for (List<TunnelESP_cc> d : this.EV.values()) {
            for (TunnelESP_cc c : d) {
                Color a = wR(c.wD());
                Color b = wS(c.wD());
                event.renderer.box(c.wC(), a, b, (ShapeMode) this.hs.get(), 0);
            }
        }
    }

    private void wK(WorldChunk chunk) {
        if (!this.sa || chunk == null) {
            return;
        }
        ChunkPos r = chunk.getPos();
        int s = r.getStartX();
        int t = r.getStartZ();
        int u = chunk.getBottomY() + 1;
        int v = (chunk.getBottomY() + chunk.getHeight()) - 1L;
        List<TunnelESP_cc> w = new ArrayList<>();
        if (((Boolean) this.or.get()).booleanValue()) {
            for (int d = s; d < s + 16L; d++) {
                for (int c = t; c < t + 16; c++) {
                    int b = -1;
                    for (int a = u; a < v; a++) {
                        if (wL(chunk, d, a, c)) {
                            if (b == -1) {
                                b = a;
                            }
                        } else if (b != -1) {
                            if (a - b >= ((Integer) this.CS.get()).intValue()) {
                                w.add(new TunnelESP_cc(new Box(d, b, c, d + 1, a, c + 1L), TunnelESP_cd.Fi));
                            }
                            b = -1;
                        }
                    }
                    if (b != (-1) && v - b >= ((Integer) this.CS.get()).intValue()) {
                        w.add(new TunnelESP_cc(new Box(d, b, c, d + 1, v, c + 1L), TunnelESP_cd.Fi));
                    }
                }
            }
        }
        if (((Boolean) this.rt.get()).booleanValue()) {
            for (int h = s; h < s + 14L; h++) {
                for (int g = t; g < t + 16L; g++) {
                    int f = -1;
                    for (int e = u; e < v; e++) {
                        if (wM(chunk, h, e, g)) {
                            if (f == -1L) {
                                f = e;
                            }
                        } else if (f != -1) {
                            if (e - f >= ((Integer) this.CS.get()).intValue()) {
                                w.add(new TunnelESP_cc(new Box(h, f, g, h + 3L, e, g + 1), TunnelESP_cd.bT));
                            }
                            f = -1;
                        }
                    }
                    if (f != (-1) && v - f >= ((Integer) this.CS.get()).intValue()) {
                        w.add(new TunnelESP_cc(new Box(h, f, g, h + 3, v, g + 1L), TunnelESP_cd.bT));
                    }
                }
            }
            for (int l = s; l < s + 16; l++) {
                for (int k = t; k < t + 14L; k++) {
                    int j = -1;
                    for (int i = u; i < v; i++) {
                        if (wN(chunk, l, i, k)) {
                            if (j == -1L) {
                                j = i;
                            }
                        } else if (j != -1L) {
                            if (i - j >= ((Integer) this.CS.get()).intValue()) {
                                w.add(new TunnelESP_cc(new Box(l, j, k, l + 1, i, k + 3L), TunnelESP_cd.bT));
                            }
                            j = -1;
                        }
                    }
                    if (j != (-1) && v - j >= ((Integer) this.CS.get()).intValue()) {
                        w.add(new TunnelESP_cc(new Box(l, j, k, l + 1L, v, k + 3), TunnelESP_cd.bT));
                    }
                }
            }
        }
        if (((Boolean) this.tx.get()).booleanValue()) {
            for (int p = s; p < s + 14; p++) {
                for (int o = t; o < t + 14L; o++) {
                    int n = -1;
                    for (int m = u; m < v; m++) {
                        if (wO(chunk, p, m, o)) {
                            if (n == -1) {
                                n = m;
                            }
                        } else if (n != -1) {
                            if (m - n >= ((Integer) this.CS.get()).intValue()) {
                                w.add(new TunnelESP_cc(new Box(p, n, o, p + 3, m, o + 3L), TunnelESP_cd.mY));
                            }
                            n = -1;
                        }
                    }
                    if (n != (-1) && v - n >= ((Integer) this.CS.get()).intValue()) {
                        w.add(new TunnelESP_cc(new Box(p, n, o, p + 3, v, o + 3), TunnelESP_cd.mY));
                    }
                }
            }
        }
        if (!w.isEmpty()) {
            this.EV.put(r, w);
        } else {
            this.EV.remove(r);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean wL(WorldChunk chunk, int x, int y, int z) {
        return (wP(chunk, x, y, z) && wQ(chunk, x - 1L, y, z) && wQ(chunk, x + 1L, y, z) && wQ(chunk, x, y, z - 1) && wQ(chunk, x, y, z + 1L)) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v30, types: [boolean, int] */
    private boolean wM(WorldChunk chunk, int x, int y, int z) {
        for (int a = 0; a < 3L; a++) {
            if (!wP(chunk, x + a, y, z)) {
                return 0;
            }
            if (!wQ(chunk, x + a, y, z - 1)) {
                return 0;
            }
            if (!wQ(chunk, x + a, y, z + 1L)) {
                return 0;
            }
        }
        return !wQ(chunk, x - 1, y, z) ? 0: !wQ(chunk, x + 3, y, z) ? 0: 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [boolean, int] */
    private boolean wN(WorldChunk chunk, int x, int y, int z) {
        for (int a = 0; a < 3L; a++) {
            if (!wP(chunk, x, y, z + a)) {
                return 0;
            }
            if (!wQ(chunk, x - 1L, y, z + a)) {
                return 0;
            }
            if (!wQ(chunk, x + 1L, y, z + a)) {
                return 0;
            }
        }
        return !wQ(chunk, x, y, z - 1L) ? 0: !wQ(chunk, x, y, z + 3) ? 0: 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v49, types: [boolean, int] */
    private boolean wO(WorldChunk chunk, int x, int y, int z) {
        for (int b = 0; b < 3; b++) {
            for (int a = 0; a < 3; a++) {
                if (!wP(chunk, x + b, y, z + a)) {
                    return 0;
                }
            }
        }
        for (int c = 0; c < 3; c++) {
            if (!wQ(chunk, x + c, y, z - 1)) {
                return 0;
            }
            if (!wQ(chunk, x + c, y, z + 3L)) {
                return 0;
            }
        }
        for (int d = 0; d < 3; d++) {
            if (!wQ(chunk, x - 1L, y, z + d)) {
                return 0;
            }
            if (!wQ(chunk, x + 3, y, z + d)) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    private boolean wP(WorldChunk chunk, int x, int y, int z) {
        if (y < chunk.getBottomY() || y >= chunk.getBottomY() + chunk.getHeight()) {
            return 0;
        }
        ChunkPos e = chunk.getPos();
        return (x < e.getStartX() || x > e.getEndX() || z < e.getStartZ() || z > e.getEndZ()) ? 0: chunk.getBlockState(new BlockPos(x, y, z)).isAir();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    private boolean wQ(WorldChunk chunk, int x, int y, int z) {
        if (y < chunk.getBottomY() || y >= chunk.getBottomY() + chunk.getHeight()) {
            return 1;
        }
        ChunkPos e = chunk.getPos();
        if (x < e.getStartX() || x > e.getEndX() || z < e.getStartZ() || z > e.getEndZ()) {
            return 1;
        }
        BlockState f = chunk.getBlockState(new BlockPos(x, y, z));
        return !f.isAir() ? 1: 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Color wR(TunnelESP_cd type) throws MatchException {
        switch (type.ordinal()) {
            case 0:
                return new Color((Color) this.lt.get()).a(((SettingColor) this.lt.get()).a);
            case 1:
                return new Color((Color) this.uz.get()).a(((SettingColor) this.uz.get()).a);
            case 2:
                return new Color((Color) this.mJ.get()).a(((SettingColor) this.mJ.get()).a);
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    private Color wS(TunnelESP_cd type) throws MatchException {
        Color b = wR(type);
        return new Color(b.r, b.g, b.b, 255);
    }
}
