import meteordevelopment.meteorclient.events.meteor.KeyEvent;
import meteordevelopment.meteorclient.events.world.ChunkOcclusionEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3d;

public class StudentFreeCam extends Module {
   private final SettingGroup BU = this.settings.getDefaultGroup();
   private final Setting<Double> ue = this.BU
      .add(((Builder)((Builder)new Builder().name("speed")).description("Toc do di chuyen camera")).defaultValue(1.0).min(0.1).sliderMax(5.0).build());
   private final Setting<Keybind> xl = this.BU
      .add(
         ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                  .name("control-player-key"))
               .description("Hold to control player instead of camera"))
            .build()
      );
   public final Vector3d fW = new Vector3d();
   public final Vector3d qv = new Vector3d();
   public float wR;
   public float oj;
   public float jp;
   public float cj;
   private boolean vu;
   private boolean CM;
   private boolean DJ;
   private boolean EW;
   private boolean lS;
   private boolean dw;
   private boolean oZ = false;
   private static String[] yL = new String[7];

   public StudentFreeCam() {
      super(StudentAddon3.tq, "Student-Free-Cam", "");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         Vec3d a = this.mc.gameRenderer.getCamera().method_71156();
         this.fW.set(a.x, a.y, a.z);
         this.qv.set(this.fW);
         this.wR = this.mc.player.method_36454();
         this.oj = this.mc.player.method_36455();
         this.jp = this.wR;
         this.cj = this.oj;
         this.ub();
         this.oZ = (boolean)((int)0L);
         if (this.mc.interactionManager != null) {
            this.mc.interactionManager.cancelBlockBreaking();
         }
      }
   }

   public void onDeactivate() {
      this.ub();
      this.oZ = (boolean)((int)0L);
   }

   private void ub() {
      this.vu = this.CM = this.DJ = this.EW = this.lS = this.dw = (boolean)((int)0L);
   }

   public boolean uc() {
      return this.oZ;
   }

   public void ud(double dx, double dy) {
      double c = (Double)this.mc.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
      double d = c * c * c * 8.0;
      this.wR += (float)(a * d * 0.15);
      this.oj += (float)(b * d * 0.15);
      this.oj = MathHelper.clamp(this.oj, -90.0F, 90.0F);
   }

   @EventHandler
   private void ue(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.qv.set(this.fW);
         this.jp = this.wR;
         this.cj = this.oj;
         if (!this.oZ) {
            Vec3d b = Vec3d.fromPolar(0.0F, this.wR);
            Vec3d c = Vec3d.fromPolar(0.0F, this.wR + 90.0F);
            double d = (Double)this.ue.get() * (this.mc.options.sprintKey.isPressed() ? 2.0 : 1.0) * 0.2;
            double e = 0.0;
            double f = 0.0;
            double g = 0.0;
            if (this.vu) {
               e += b.x * d;
               g += b.z * d;
            }

            if (this.CM) {
               e -= b.x * d;
               g -= b.z * d;
            }

            if (this.EW) {
               e += c.x * d;
               g += c.z * d;
            }

            if (this.DJ) {
               e -= c.x * d;
               g -= c.z * d;
            }

            if (this.lS) {
               f += d;
            }

            if (this.dw) {
               f -= d;
            }

            this.fW.add(e, f, g);
         }
      }
   }

   @EventHandler
   private void uf(ChunkOcclusionEvent event) {
      a.cancel();
   }

   @EventHandler
   private void ug(KeyEvent event) {
      if (this.mc.currentScreen == null) {
         boolean b = ((Keybind)this.xl.get()).isPressed();
         if (b != this.oZ) {
            this.oZ = b;
            if (!this.oZ) {
               this.ub();
            }
         }

         if (!this.oZ) {
            boolean c = (boolean)(!a.action.toString().contains("Release") ? (int)1L : (int)0L);
            if (this.mc.options.forwardKey.matchesKey(a.input)) {
               this.vu = c;
               a.cancel();
            } else if (this.mc.options.backKey.matchesKey(a.input)) {
               this.CM = c;
               a.cancel();
            } else if (this.mc.options.leftKey.matchesKey(a.input)) {
               this.DJ = c;
               a.cancel();
            } else if (this.mc.options.rightKey.matchesKey(a.input)) {
               this.EW = c;
               a.cancel();
            } else if (this.mc.options.jumpKey.matchesKey(a.input)) {
               this.lS = c;
               a.cancel();
            } else if (this.mc.options.sneakKey.matchesKey(a.input)) {
               this.dw = c;
               a.cancel();
            }
         }
      }
   }

   public double uh(float t) {
      return MathHelper.lerp(a, this.qv.x, this.fW.x);
   }

   public double ui(float t) {
      return MathHelper.lerp(a, this.qv.y, this.fW.y);
   }

   public double uj(float t) {
      return MathHelper.lerp(a, this.qv.z, this.fW.z);
   }

   public float uk(float t) {
      return MathHelper.lerpAngleDegrees(a, this.jp, this.wR);
   }

   public float ul(float t) {
      return MathHelper.lerp(a, this.cj, this.oj);
   }

   static {
      un();
   }

   private static String um(char[] var0, long var1, int var3) {
      int var4 = (int)-1733906457L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void un() {
      yL[0] = um("鷊㘄\ue087쇦敍究겊".toCharArray(), 19739L, (int)-1646115976L);
      yL[1] = um("".toCharArray(), 43276L, -1368365806);
      yL[2] = um("\u2e68䵎鏪氟\ue8d7Ⅹ娹︿\uf23f遂ꕠ쵻ꀞ抂뼢钟㤏䡳\uefb7ꑂ粺万⽞쵾饲⎊Ữ惞\uf89e\u17fb潞꺰ᮑ冏ꂙ\ud846\ue602뼘㫌뻖".toCharArray(), 48776L, 1063742830);
      yL[3] = um("芿ᗓ\uf29f刊哀".toCharArray(), 45532L, -631561571);
      yL[(int)4L] = um("蹉䛔气鍗瑎䝂畚뤒\u17fe뿳ㆊ䊖瑩\u1c8d嗒榔竽ৎ".toCharArray(), 41737L, 1400432758);
      yL[(int)5L] = um("阹Ã菇ꇇ潡෩㓋ﵪꑊ\uefdbᴿ䆾⿁\ue39e༮늢".toCharArray(), 16443L, 496467570);
      yL[(int)6L] = um("ꖺ弢踵ꛓ炠\ue932삦磌畑ഩ맭ྃ幉ᥔ捫稡쏰\ue5d8倗췖ᄰ듯ꔷ".toCharArray(), 50818L, -2126679379);
   }
}
