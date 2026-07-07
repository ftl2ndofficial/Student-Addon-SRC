import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class StatsHud extends HudElement {
   public static final HudElementInfo<StatsHud> Du = new HudElementInfo(
      StudentAddon3.yu, "spawner-order", "Shows SpawnerOrder session statistics.", StatsHud::new
   );
   private static final Color kY = new Color((int)0L, (int)0L, 0, 140);
   private static final Color rq = new Color(80, (int)80L, (int)80L, (int)200L);
   private static final Color ls = new Color(255, 255, (int)255L, 255);
   private static final Color oK = new Color((int)255L, (int)210L, 50, 255);
   private static final Color lZ = new Color(80, (int)220L, 120, 255);
   private static final Color mV = new Color((int)170L, (int)170L, 170, (int)255L);
   private static final Color bv = new Color((int)120L, 200, 255, (int)255L);
   private static String[] cO = new String[17];

   public StatsHud() {
      super(Du);
   }

   public void render(HudRenderer r) {
      SpawnerOrder2 b = SpawnerOrder2.sR();
      double c = a.textHeight(true);
      double d = 4.0;
      double e = 160.0;
      double f = d * 2.0 + c * 5.0 + 6.0;
      this.setSize(e, f);
      double g = this.x;
      double h = this.y;
      a.quad(g, h, e, f, kY);
      a.quad(g, h, e, 1.0, rq);
      a.quad(g, h + f - 1.0, e, 1.0, rq);
      a.quad(g, h, 1.0, f, rq);
      a.quad(g + e - 1.0, h, 1.0, f, rq);
      double i = h + d;
      a.text("SpawnerOrder Stats", g + d, i, bv, true);
      i += c + 3.0;
      a.quad(g + d, i, e - d * 2.0, 1.0, rq);
      i += 3.0;
      if (b != null && b.isActive()) {
         long j = System.currentTimeMillis() - b.nk;
         String k = this.tt(j);
         a.text("Time: ", g + d, i, mV, true);
         a.text(k, g + d + a.textWidth("Time: ", true), i, ls, true);
         i += c + 2.0;
         a.text("Orders: ", g + d, i, mV, (boolean)((int)1L));
         a.text(String.valueOf(b.qs), g + d + a.textWidth("Orders: ", true), i, lZ, true);
         i += c + 2.0;
         String l = this.tu(b.xT);
         a.text("Earned: ", g + d, i, mV, (boolean)((int)1L));
         a.text(l + "", g + d + a.textWidth("Earned: ", true), i, oK, true);
         i += c + 2.0;
         double m = j / 3600000.0;
         String n = m > 1.0E-4 ? this.tu(b.xT / m) + "" : "-";
         a.text("Rate: ", g + d, i, mV, true);
         a.text(n, g + d + a.textWidth("Rate: ", (boolean)((int)1L)), i, oK, true);
      } else {
         a.text("Module offline", g + d, i, mV, true);
      }
   }

   private String tt(long ms) {
      long b = a / 1000L;
      long c = b / 3600L;
      long d = b % 3600L / 60L;
      long e = b % 60L;
      if (c > 0L) {
         return String.format("%dh %02dm %02ds", c, d, e);
      }

      Object[] var10001 = new Object[2];
      var10001[(int)0L] = d;
      var10001[1] = e;
      return String.format("%dm %02ds", var10001);
   }

   private String tu(double v) {
      if (a >= 1.0E9) {
         return String.format("%.2fB", a / 1.0E9);
      } else if (a >= 1000000.0) {
         Object[] var4 = new Object[(int)1L];
         var4[(int)0L] = a / 1000000.0;
         return String.format("%.2fM", var4);
      } else if (a >= 1000.0) {
         Object[] var3 = new Object[(int)1L];
         var3[0] = a / 1000.0;
         return String.format("%.1fK", var3);
      } else {
         Object[] var10001 = new Object[(int)1L];
         var10001[(int)0L] = a;
         return String.format("%.0f", var10001);
      }
   }

   static {
      ty();
   }

   private static CallSite tv(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"$", "/h"};
   }

   private static CallSite tw(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "$";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static String tx(char[] var0, long var1, int var3) {
      int var4 = (int)711999106L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void ty() {
      cO[0] = tx("灳\uf871鉣멼\uf07a㭠౬ע젗듋ꠞ\ud8ee묾".toCharArray(), 56029L, 1153748608);
      cO[(int)1L] = tx("ꒋ\uf251Ǚ蕨\udabfᘏ\uddbc㻷䣯廎\udb50깾ꠎ\uec42퍽㍋ᯑ\uece3ꇳ岄\u1779蒦듅榖偵衷ꉞ苈歪鈜贫襶倍뿇Ճ䔌薕鷓".toCharArray(), 72021L, (int)905346273L);
      cO[2] = tx("壟톱綳ꙥ䒟".toCharArray(), 67524L, (int)296636129L);
      cO[(int)3L] = tx("﨓姃\ue369\ue46d\uea76".toCharArray(), 82015L, -827963627);
      cO[4] = tx("슶\ud82f孎笕".toCharArray(), 11344L, -1221707455);
      cO[(int)5L] = tx("配塣慨맕\ude81".toCharArray(), 35153L, 1641148594);
      cO[6] = tx("േ".toCharArray(), 69852L, (int)-737790083L);
      cO[(int)7L] = tx("ຯ\uef77呫詃瑹䑵鶜⦳藓覟昊\ue07f윞\uda59䦭".toCharArray(), 66703L, (int)-253889965L);
      cO[8] = tx("鹐⌧龯榋⽈\u038d醙䔳\uf1da".toCharArray(), 25374L, -2063378247);
      cO[9] = tx("\ue2bb蚨囌\uf12dᦉᩡ祴钇".toCharArray(), 92146L, -804191266);
      cO[(int)10L] = tx("므✐紏ꇊ缦퓅".toCharArray(), 62678L, (int)-257095356L);
      cO[(int)11L] = tx("光ףּ묖譶ퟞ睶㠼㨇".toCharArray(), 73638L, (int)-1342165746L);
      cO[12] = tx("䖎拸祮ܖ\uf407୷".toCharArray(), 41730L, (int)1431464924L);
      cO[13] = tx("캻ᾯ鯋\uf1a8⼢拚₵⺠蠺쫻䏏ᜭ䨬啎怪춾㈢\uf602".toCharArray(), 76281L, 1620262790);
      cO[(int)14L] = tx("ؽ钔䪟⎪㼚ᳲ派ᐐ꾮\uedf9苃䟶䚠业".toCharArray(), 63317L, (int)-364321398L);
      cO[15] = tx("匽".toCharArray(), 58328L, -1115482576);
      cO[(int)16L] = tx("耧䉭".toCharArray(), 10163L, (int)-2038374748L);
   }
}
