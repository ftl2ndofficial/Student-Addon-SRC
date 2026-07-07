import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

class CustomCrosshair extends Screen {
   private final CustomCrosshair1 bR;
   private static final int FZ = 20;
   private static final int pD = 15;
   private int hY = -1;
   private static String[] xp = new String[(int)3L];

   public CustomCrosshair(CustomCrosshair1 module) {
      super(Text.literal("Crosshair Editor"));
      this.bR = a;
   }

   public void method_25394(DrawContext ctx, int mouseX, int mouseY, float delta) {
      super.method_25394(f, g, h, i);
      if (this.hY != (int)-1L) {
         this.kc(g, h, this.hY);
      }

      int j = this.field_22789 / (int)2L;
      int k = this.field_22790 / (int)2L;
      f.fill((int)0L, 0, this.field_22789, this.field_22790, (int)-1879048192L);

      for (int e = -20; e <= (int)20L; e++) {
         for (int d = (int)-20L; d <= (int)20L; d++) {
            int a = j + e * (int)15L - 7;
            int b = k + d * 15 - 7;
            int c = e == 0 && d == 0 ? (int)-2130754492L : (int)1090519039L;
            f.fill(a, b, a + 15 - 1, b + (int)15L - 1, c);
            if (this.bR.xS.contains("" + e + d)) {
               f.fill(a, b, a + 15 - 1, b + (int)15L - (int)1L, ((SettingColor)this.bR.DI.get()).getPacked());
            }
         }
      }

      f.drawCenteredTextWithShadow(this.field_22793, "LMB: Draw  |  RMB: Erase  |  C: Clear", this.field_22789 / (int)2L, 10, (int)-1L);
   }

   public boolean ka(double mouseX, double mouseY, int button) {
      this.hY = c;
      this.kc(a, b, c);
      return true;
   }

   public boolean kb(double mouseX, double mouseY, int button) {
      this.hY = -1;
      return true;
   }

   private void kc(double mouseX, double mouseY, int button) {
      int d = this.field_22789 / 2;
      int e = this.field_22790 / (int)2L;
      int f = (int)Math.floor((a - d + 7.5) / 15.0);
      int g = (int)Math.floor((b - e + 7.5) / 15.0);
      if (Math.abs(f) <= (int)20L && Math.abs(g) <= (int)20L) {
         String h = "" + f + g;
         if (c == 0) {
            this.bR.xS.add(h);
         } else if (c == (int)1L) {
            this.bR.xS.remove(h);
         }
      }
   }

   public boolean kd(int keyCode, int scanCode, int modifiers) {
      if (a == 67) {
         this.bR.xS.clear();
         return true;
      } else {
         return false;
      }
   }

   public boolean method_25421() {
      return (boolean)((int)0L);
   }

   private static CallSite ke(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = ",";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite kf(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = ",";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      kh();
   }

   private static String kg(char[] var0, long var1, int var3) {
      int var4 = 886291221 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void kh() {
      xp[(int)0L] = kg("쾖".toCharArray(), 14991L, (int)-595173426L);
      xp[1] = kg("䛌ዤ죸嚵꿴毉묌픞ⴟ㹫\ue7da魗噝摯䈌䮲喲ᴅ\ued56\uda7a\u0ee6퐴괭ᣒѝ⫻潢炻韽ꊞ㛄\uef7f䬶봗ೋ凒➎".toCharArray(), 74778L, -499313944);
      xp[(int)2L] = kg("뗃婓製組輯峟猷〾\uf01a졫鷿剻鞄❹댡䴭".toCharArray(), 35770L, (int)1406638344L);
   }
}
