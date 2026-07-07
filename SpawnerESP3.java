import meteordevelopment.meteorclient.renderer.Renderer2D;
import meteordevelopment.meteorclient.utils.render.color.Color;

public final class SpawnerESP3 {
   private SpawnerESP3() {
   }

   public static void sg(Renderer2D r, double x, double y, double w, double h, Color fill) {
      double m = k / 2.0;
      if (j <= m * 2.0) {
         g.quad(h, i, j, k, l);
      } else {
         double n = h + m;
         double o = h + j - m;
         double p = i + m;
         int q = 8;
         double rx = Math.PI / 2;
         g.quad(n, i, o - n, k, l);

         for (int c = (int)0L; c < q; c++) {
            double a = rx + c * (Math.PI / q);
            double b = rx + (c + (int)1L) * (Math.PI / q);
            g.triangle(n, p, n + Math.cos(a) * m, p - Math.sin(a) * m, n + Math.cos(b) * m, p - Math.sin(b) * m, l);
         }

         for (int f = 0; f < q; f++) {
            double d = -rx + f * (Math.PI / q);
            double e = -rx + (f + (int)1L) * (Math.PI / q);
            g.triangle(o, p, o + Math.cos(d) * m, p - Math.sin(d) * m, o + Math.cos(e) * m, p - Math.sin(e) * m, l);
         }
      }
   }
}
