package com.student.addon;

import meteordevelopment.meteorclient.renderer.Renderer2D;
import meteordevelopment.meteorclient.utils.render.color.Color;

/* JADX INFO: compiled from: SpawnerESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerESP_bD.class */
public final class SpawnerESP_bD {
    private SpawnerESP_bD() {
    }

    public static void sf(Renderer2D r, double x, double y, double w, double h, Color fill) {
        double m = h / 2.0d;
        if (w <= m * 2.0d) {
            r.quad(x, y, w, h, fill);
            return;
        }
        double n = x + m;
        double o = (x + w) - m;
        double p = y + m;
        int q = 8;
        r.quad(n, y, o - n, h, fill);
        for (int c = 0; c < q; c++) {
            double a = 1.5707963267948966d + (((double) c) * (3.141592653589793d / ((double) q)));
            double b = 1.5707963267948966d + (((double) (c + 1)) * (3.141592653589793d / ((double) q)));
            r.triangle(n, p, n + (Math.cos(a) * m), p - (Math.sin(a) * m), n + (Math.cos(b) * m), p - (Math.sin(b) * m), fill);
        }
        for (int f = 0; f < q; f++) {
            double d = (-1.5707963267948966d) + (((double) f) * (3.141592653589793d / ((double) q)));
            double e = (-1.5707963267948966d) + (((double) (f + 1)) * (3.141592653589793d / ((double) q)));
            r.triangle(o, p, o + (Math.cos(d) * m), p - (Math.sin(d) * m), o + (Math.cos(e) * m), p - (Math.sin(e) * m), fill);
        }
    }
}
