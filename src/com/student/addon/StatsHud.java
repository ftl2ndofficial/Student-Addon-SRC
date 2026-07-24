package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

/* JADX INFO: compiled from: StatsHud.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:StatsHud.class */
public class StatsHud extends HudElement {
    public static final HudElementInfo<StatsHud> Bw;
    private static final Color yL;
    private static final Color hU;
    private static final Color au;
    private static final Color il;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    private static final Color f0do;
    private static final Color kk;
    private static final Color yd;
    private static CallSite tu(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "$";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite tv(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "$";
        objArr[1] = "/h";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    static {
        Bw = new HudElementInfo<>(StudentAddon_o.vg, "spawner-order", "Shows SpawnerOrder session statistics.", bK::new);
        yL = new Color(0, 0, 0, 140);
        hU = new Color(80, 80, 80, 200);
        au = new Color(255, 255, 255, 255);
        il = new Color(255, 210, 50, 255);
        f0do = new Color(80, 220, 120, 255);
        kk = new Color(170, 170, 170, 255);
        yd = new Color(120, 200, 255, 255);
    }

    public StatsHud() {
        super(Bw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v42, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v53, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v67, types: [boolean, int] */
    public void render(HudRenderer r) {
        SpawnerOrder b = SpawnerOrder.sQ();
        double c = r.textHeight(1);
        double f = (4.0d * 2.0d) + (c * 5.0d) + 6.0d;
        setSize(160.0d, f);
        double g = this.x;
        double h = this.y;
        r.quad(g, h, 160.0d, f, yL);
        r.quad(g, h, 160.0d, 1.0d, hU);
        r.quad(g, (h + f) - 1.0d, 160.0d, 1.0d, hU);
        r.quad(g, h, 1.0d, f, hU);
        r.quad((g + 160.0d) - 1.0d, h, 1.0d, f, hU);
        double i = h + 4.0d;
        r.text("SpawnerOrder Stats", g + 4.0d, i, yd, 1);
        double i2 = i + c + 3.0d;
        r.quad(g + 4.0d, i2, 160.0d - (4.0d * 2.0d), 1.0d, hU);
        double i3 = i5.0d;
        if (b == null || !b.isActive()) {
            r.text("Module offline", g + 4.0d, i3, kk, 1);
            return;
        }
        long j = System.currentTimeMillis() - b.pE;
        String k = ts(j);
        r.text("Time: ", g + 4.0d, i3, kk, 1);
        r.text(k, g + 4.0d + r.textWidth("Time: ", 1), i3, au, 1);
        double i4 = i3 + c + 2.0d;
        r.text("Orders: ", g + 4.0d, i4, kk, 1);
        r.text(String.valueOf(b.xv), g + 4.0d + r.textWidth("Orders: ", 1), i4, f0do, 1);
        double i5 = i4 + c + 2.0d;
        String l = tt(b.w);
        r.text("Earned: ", g + 4.0d, i5, kk, 1);
        r.text((String) tu(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(l) /* invoke-custom */, g + 4.0d + r.textWidth("Earned: ", 1), i5, il, 1);
        double i6 = i5 + c + 2.0d;
        double m = j / 3600000.0d;
        String n = m > 1.0E-4d ? (String) tv(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001\u0002").dynamicInvoker().invoke(tt(b.w / m)) /* invoke-custom */ : "-";
        r.text("Rate: ", g + 4.0d, i6, kk, 1);
        r.text(n, g + 4.0d + r.textWidth("Rate: ", 1), i6, il, 1);
    }

    private String ts(long ms) {
        long b = ms / 1000L;
        long c = b / 3600L;
        long d = (b % 3600L) / 60L;
        long e = b % 60L;
        if (c <= 0L) {
            String str = "%dm %02ds";
            Object[] objArr = new Object[2];
            objArr[0] = Long.valueOf(d);
            objArr[1] = Long.valueOf(e);
            return String.format(str, objArr);
        }
        String str2 = "%dh %02dm %02ds";
        Object[] objArr2 = new Object[3];
        objArr2[0] = Long.valueOf(c);
        objArr2[1] = Long.valueOf(d);
        objArr2[2] = Long.valueOf(e);
        return String.format(str2, objArr2);
    }

    private String tt(double v) {
        if (v >= 1.0E9d) {
            String str = "%.2fB";
            Object[] objArr = new Object[1];
            objArr[0] = Double.valueOf(v / 1.0E9d);
            return String.format(str, objArr);
        }
        if (v >= 1000000.0d) {
            String str2 = "%.2fM";
            Object[] objArr2 = new Object[1];
            objArr2[0] = Double.valueOf(v / 1000000.0d);
            return String.format(str2, objArr2);
        }
        if (v >= 1000.0d) {
            String str3 = "%.1fK";
            Object[] objArr3 = new Object[1];
            objArr3[0] = Double.valueOf(v / 1000.0d);
            return String.format(str3, objArr3);
        }
        String str4 = "%.0f";
        Object[] objArr4 = new Object[1];
        objArr4[0] = Double.valueOf(v);
        return String.format(str4, objArr4);
    }
}
