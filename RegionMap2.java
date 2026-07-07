import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.renderer.Renderer2D;
import meteordevelopment.meteorclient.renderer.text.TextRenderer;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;

public class RegionMap2 extends Module {
   private final SettingGroup fw = this.settings.getDefaultGroup();
   private final SettingGroup kt = this.settings.createGroup("Colors");
   private final Setting<Integer> cc = this.fw.add(((Builder)((Builder)new Builder().name("x")).defaultValue(15)).sliderMax(1920).build());
   private final Setting<Integer> EQ = this.fw.add(((Builder)((Builder)new Builder().name("y")).defaultValue(15)).sliderMax((int)1080L).build());
   private final Setting<Integer> pr = this.fw.add(((Builder)((Builder)new Builder().name("cell-size")).defaultValue(22)).range(10, 50).build());
   private final Setting<Integer> iF = this.fw.add(((Builder)((Builder)new Builder().name("cell-gap")).defaultValue(2)).range(0, 10).build());
   private final Setting<Double> vo = this.fw
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
               .name("player-scale"))
            .defaultValue(1.0)
            .min(0.5)
            .sliderMax(3.0)
            .build()
      );
   private final Setting<SettingColor> DH = this.kt
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder().name("background"))
            .defaultValue(new SettingColor((int)20L, (int)20L, 20, (int)160L))
            .build()
      );
   private final Setting<SettingColor> rc = this.kt
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder().name("outline"))
            .defaultValue(new SettingColor((int)120L, (int)120L, (int)120L, 200))
            .build()
      );
   private final RegionMap vU = new RegionMap();
   private static String[] mS = new String[(int)15L];

   public RegionMap2() {
      super(StudentAddon3.tq, "region-map", "DonutSMP region map with directional triangle indicator.");
   }

   @EventHandler
   private void qr(Render2DEvent event) {
      if (this.mc.player != null && this.mc.world != null) {
         int l = (Integer)this.cc.get();
         int m = (Integer)this.EQ.get();
         int n = (Integer)this.pr.get();
         int o = (Integer)this.iF.get();
         int p = this.vU.qh();
         int q = p * (n + o) - o;
         int r = 8;
         int s = (int)110L;
         this.qs(l - r, m - r, q + r * (int)2L, q + r * 2 + s);
         Renderer2D.COLOR.begin();

         for (int d = (int)0L; d < p; d++) {
            for (int c = 0; c < p; c++) {
               RegionMap1 b = this.vU.qg(d * p + c);
               if (b != null) {
                  Color a = this.vU.qi(b.if);
                  Renderer2D.COLOR.quad(l + c * (n + o), m + d * (n + o), n, n, a);
               }
            }
         }

         Renderer2D.COLOR.render();
         TextRenderer.get().begin(0.65, (boolean)((int)0L), true);

         for (int j = 0; j < p; j++) {
            for (int i = 0; i < p; i++) {
               RegionMap1 h = this.vU.qg(j * p + i);
               if (h != null) {
                  String e = String.valueOf(h.eZ);
                  float f = l + i * (n + o) + n / 2.0F - (float)(TextRenderer.get().getWidth(e) * 0.65 / 2.0);
                  float g = m + j * (n + o) + n / 2.0F - (float)(TextRenderer.get().getHeight() * 0.65 / 2.0);
                  TextRenderer.get().render(e, f, g, Color.WHITE, false);
               }
            }
         }

         TextRenderer.get().end();
         this.qt(l, m, n, o);
         this.qu(l, m + q + (int)10L);
      }
   }

   private void qs(int x, int y, int w, int h) {
      Renderer2D.COLOR.begin();
      Renderer2D.COLOR.quad(a, b, c, d, (Color)this.DH.get());
      Color e = (Color)this.rc.get();
      Renderer2D.COLOR.quad(a, b, c, 1.0, e);
      Renderer2D.COLOR.quad(a, b + d - (int)1L, c, 1.0, e);
      Renderer2D.COLOR.quad(a, b, 1.0, d, e);
      Renderer2D.COLOR.quad(a + c - (int)1L, b, 1.0, d, e);
      Renderer2D.COLOR.render();
   }

   private void qt(int x, int y, int size, int gap) {
      double e = this.mc.player.method_23317();
      double f = this.mc.player.method_23321();
      int[] g = this.vU.qn(e, f);
      if (g[0] >= 0 && g[(int)0L] < this.vU.qh() && g[1] >= 0 && g[1] < this.vU.qh()) {
         double[] h = this.vU.qo(e, f);
         float i = a + g[0] * (c + d) + (float)(h[(int)0L] * c);
         float j = b + g[1] * (c + d) + (float)(h[(int)1L] * c);
         double k = (Double)this.vo.get();
         float l = (float)(10.0 * k);
         float m = (float)(7.0 * k);
         double n = Math.toRadians(this.mc.player.method_36454() + 180.0F);
         float o = i + (float)(Math.sin(n) * (l / 1.5F));
         float p = j - (float)(Math.cos(n) * (l / 1.5F));
         float q = i + (float)(Math.sin(n + Math.toRadians(145.0)) * m);
         float r = j - (float)(Math.cos(n + Math.toRadians(145.0)) * m);
         float s = i + (float)(Math.sin(n - Math.toRadians(145.0)) * m);
         float t = j - (float)(Math.cos(n - Math.toRadians(145.0)) * m);
         Renderer2D.COLOR.begin();
         Renderer2D.COLOR.triangle(o, p, q, r, s, t, Color.WHITE);
         Renderer2D.COLOR.render();
      }
   }

   private void qu(int x, int y) {
      TextRenderer.get().begin(0.85, (boolean)((int)0L), true);
      Color d = new Color(200, 100, (int)255L);
      Object[] var10001 = new Object[(int)3L];
      var10001[(int)0L] = (int)this.mc.player.method_23317();
      var10001[1] = (int)this.mc.player.method_23318();
      var10001[(int)2L] = (int)this.mc.player.method_23321();
      String e = String.format("Pos: %d, %d, %d", var10001);
      TextRenderer.get().render(e, b, c, d);
      int f = this.vU.ql(this.mc.player.method_23317(), this.mc.player.method_23321());
      String g = this.vU.qm(this.mc.player.method_23317(), this.mc.player.method_23321());
      TextRenderer.get().render((f == -1 ? "N/A" : f) + g, b, c + 12, d);
      int h = c + 32;
      String[] i = this.vU.qj();
      Color[] j = this.vU.qk();

      for (int a = (int)0L; a < i.length; a++) {
         Renderer2D.COLOR.begin();
         Renderer2D.COLOR.quad(b, h + a * (int)12L, 9.0, 9.0, j[a]);
         Renderer2D.COLOR.render();
         TextRenderer.get().render(i[a], b + (int)14L, h + a * (int)12L - (int)1L, Color.WHITE);
      }

      TextRenderer.get().end();
   }

   private static CallSite qv(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"Region: ", " (", ")"};
   }

   static {
      qx();
   }

   private static String qw(char[] var0, long var1, int var3) {
      int var4 = -572607161 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void qx() {
      mS[(int)0L] = qw("ȕ\uf257".toCharArray(), 36193L, (int)-311087037L);
      mS[1] = qw("쁤".toCharArray(), 25099L, -1240068863);
      mS[2] = qw("ʟ랰᥉쒦\uf6c9廣囜黗".toCharArray(), 46545L, (int)1227956283L);
      mS[(int)3L] = qw("砎쉶䴐વ⢶뵺間\u31eb\ue1dc䪈ည亳慼\udd18쒛".toCharArray(), 53083L, (int)-657015946L);
      mS[(int)4L] = qw("寬≠촃".toCharArray(), 86306L, (int)-1895283733L);
      mS[5] = qw("࣡".toCharArray(), 44126L, (int)-1090506628L);
      mS[(int)6L] = qw("潾馤\ue697꡷矙俆烗릥승".toCharArray(), 64411L, -1036124863);
      mS[(int)7L] = qw("毀".toCharArray(), 57328L, 354995425);
      mS[8] = qw("⭉᧸촃\uf667㬥祱땲".toCharArray(), 62697L, (int)-1501942086L);
      mS[9] = qw("皌⍖\uddce쮳⠱ኈ胟ᷗ".toCharArray(), 18437L, (int)1371131621L);
      mS[10] = qw("ఆ㤈눉쮤뛂ᱥࢁ\uf442㛶풹".toCharArray(), 95426L, (int)-1638130202L);
      mS[(int)11L] = qw("縝ነ妎藤Ꜿ\uee4e".toCharArray(), 76122L, (int)1508744417L);
      mS[12] = qw("㯈䃍㧷ฎñ⪇퐃\uf46c\ue0f8吾薢컊".toCharArray(), 10852L, -1331844482);
      mS[13] = qw("\ue548\uda16띁䝞\udf82㉁碌᷊\uef49\ue7bd".toCharArray(), 42978L, -592026033);
      mS[(int)14L] = qw("橤꧞밠⠒鞛蛼쟋䉏괟ꨙ\ua87f沨傕厢\ue270䦏艚ሼꬂ㺟뒃傼ഊ燷嫟㸝鮷吉㋹૾⦊嵶ꚃ蹏빓\ufbc7ᖌ\ue999ꯌ笎ⵉ᠇䦍⨗֙챍曗\u12c1뿔\uf418ṕ㒖㟀櫒륄ᯙ".toCharArray(), 68952L, -1266501231);
   }
}
