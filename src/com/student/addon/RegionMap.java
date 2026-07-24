package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.renderer.Renderer2D;
import meteordevelopment.meteorclient.renderer.text.TextRenderer;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;

/* JADX INFO: renamed from: bm, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RegionMap.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bm.class */
public class RegionMap extends Module {
    private final SettingGroup dp;
    private final SettingGroup qn;
    private final Setting<Integer> jw;
    private final Setting<Integer> cx;
    private final Setting<Integer> hL;
    private final Setting<Integer> lm;
    private final Setting<Double> ah;
    private final Setting<SettingColor> yM;
    private final Setting<SettingColor> sv;
    private final RegionMap_bk eM;
    private static CallSite qu(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[3];
        objArr[0] = "Region: ";
        objArr[1] = " (";
        objArr[2] = ")";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    public RegionMap() {
        super(StudentAddon_o.fQ, "region-map", "DonutSMP region map with directional triangle indicator.");
        this.dp = this.settings.getDefaultGroup();
        this.qn = this.settings.createGroup("Colors");
        this.jw = this.dp.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("x")).defaultValue(Integer.valueOf(15))).sliderMax(1920).build());
        this.cx = this.dp.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("y")).defaultValue(Integer.valueOf(15))).sliderMax(1080).build());
        this.hL = this.dp.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("cell-size")).defaultValue(Integer.valueOf(22))).range(10, 50).build());
        this.lm = this.dp.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("cell-gap")).defaultValue(Integer.valueOf(2))).range(0, 10).build());
        this.ah = this.dp.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("player-scale")).defaultValue(1.0d).min(0.5d).sliderMax(3.0d).build());
        this.yM = this.qn.add(((ColorSetting.Builder) new ColorSetting.Builder().name("background")).defaultValue(new SettingColor(20, 20, 20, 160)).build());
        this.sv = this.qn.add(((ColorSetting.Builder) new ColorSetting.Builder().name("outline")).defaultValue(new SettingColor(120, 120, 120, 200)).build());
        this.eM = new RegionMap_bk();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean, int] */
    @EventHandler
    private void qq(Render2DEvent event) {
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        int l = ((Integer) this.jw.get()).intValue();
        int m = ((Integer) this.cx.get()).intValue();
        int n = ((Integer) this.hL.get()).intValue();
        int o = ((Integer) this.lm.get()).intValue();
        int p = this.eM.qg();
        int q = (p * (n + o)) - o;
        int r = 8;
        int s = 110;
        qr(l - r, m - r, q + (r * 2L), q + (r * 2L) + s);
        Renderer2D.COLOR.begin();
        for (int d = 0; d < p; d++) {
            for (int c = 0; c < p; c++) {
                RegionMap_bl b = this.eM.qf((d * p) + c);
                if (b != null) {
                    Color a = this.eM.qh(b.mg);
                    Renderer2D.COLOR.quad(l + (c * (n + o)), m + (d * (n + o)), n, n, a);
                }
            }
        }
        Renderer2D.COLOR.render();
        TextRenderer.get().begin(0.65d, 0, 1);
        for (int j = 0; j < p; j++) {
            for (int i = 0; i < p; i++) {
                RegionMap_bl h = this.eM.qf((j * p) + i);
                if (h != null) {
                    String e = String.valueOf(h.bR);
                    float f = ((l + (i * (n + o))) + (n / 2.0f)) - ((float) ((TextRenderer.get().getWidth(e) * 0.65d) / 2.0d));
                    float g = ((m + (j * (n + o))) + (n / 2.0f)) - ((float) ((TextRenderer.get().getHeight() * 0.65d) / 2.0d));
                    TextRenderer.get().render(e, f, g, Color.WHITE, 0);
                }
            }
        }
        TextRenderer.get().end();
        qs(l, m, n, o);
        qt(l, m + q + 10L);
    }

    private void qr(int x, int y, int w, int h) {
        Renderer2D.COLOR.begin();
        Renderer2D.COLOR.quad(x, y, w, h, (Color) this.yM.get());
        Color e = (Color) this.sv.get();
        Renderer2D.COLOR.quad(x, y, w, 1.0d, e);
        Renderer2D.COLOR.quad(x, (y + h) - 1, w, 1.0d, e);
        Renderer2D.COLOR.quad(x, y, 1.0d, h, e);
        Renderer2D.COLOR.quad((x + w) - 1L, y, 1.0d, h, e);
        Renderer2D.COLOR.render();
    }

    private void qs(int x, int y, int size, int gap) {
        double e = this.mc.player.getX();
        double f = this.mc.player.getZ();
        int[] g = this.eM.qm(e, f);
        if (g[0] < 0 || g[0] >= this.eM.qg() || g[1] < 0 || g[1] >= this.eM.qg()) {
            return;
        }
        double[] h = this.eM.qn(e, f);
        float i = x + (g[0] * (size + gap)) + ((float) (h[0] * ((double) size)));
        float j = y + (g[1] * (size + gap)) + ((float) (h[1] * ((double) size)));
        double k = ((Double) this.ah.get()).doubleValue();
        float l = (float) (10.0d * k);
        float m = (float) (7.0d * k);
        double n = Math.toRadians(this.mc.player.getYaw() + 180.0f);
        float o = i + ((float) (Math.sin(n) * ((double) (l / 1.5f))));
        float p = j - ((float) (Math.cos(n) * ((double) (l / 1.5f))));
        float q = i + ((float) (Math.sin(n + Math.toRadians(145.0d)) * ((double) m)));
        float r = j - ((float) (Math.cos(n + Math.toRadians(145.0d)) * ((double) m)));
        float s = i + ((float) (Math.sin(n - Math.toRadians(145.0d)) * ((double) m)));
        float t = j - ((float) (Math.cos(n - Math.toRadians(145.0d)) * ((double) m)));
        Renderer2D.COLOR.begin();
        Renderer2D.COLOR.triangle(o, p, q, r, s, t, Color.WHITE);
        Renderer2D.COLOR.render();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    private void qt(int x, int y) {
        TextRenderer.get().begin(0.85d, 0, 1);
        Color d = new Color(200, 100, 255);
        String str = "Pos: %d, %d, %d";
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf((int) this.mc.player.getX());
        objArr[1] = Integer.valueOf((int) this.mc.player.getY());
        objArr[2] = Integer.valueOf((int) this.mc.player.getZ());
        String e = String.format(str, objArr);
        TextRenderer.get().render(e, x, y, d);
        int f = this.eM.qk(this.mc.player.getX(), this.mc.player.getZ());
        String g = this.eM.ql(this.mc.player.getX(), this.mc.player.getZ());
        TextRenderer.get().render((String) qu(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class), "\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(String.valueOf(f == -1L? "N/A" : Integer.valueOf(f)), g) /* invoke-custom */, x, y + 12, d);
        int h = y + 32;
        String[] i = this.eM.qi();
        Color[] j = this.eM.qj();
        for (int a = 0; a < i.length; a++) {
            Renderer2D.COLOR.begin();
            Renderer2D.COLOR.quad(x, h + (a * 12L), 9.0d, 9.0d, j[a]);
            Renderer2D.COLOR.render();
            TextRenderer.get().render(i[a], x + 14, (h + (a * 12)) - 1, Color.WHITE);
        }
        TextRenderer.get().end();
    }
}
