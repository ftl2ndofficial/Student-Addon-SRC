import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class FreezePlayer extends Module {
   private double tF;
   private double aE;
   private double Dt;
   private static String[] DO = new String[2];

   public FreezePlayer() {
      super(StudentAddon3.fB, "Freeze", "Đóng băng nhân vật tại chỗ.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         this.tF = this.mc.player.method_23317();
         this.aE = this.mc.player.method_23318();
         this.Dt = this.mc.player.method_23321();
      }
   }

   public void onDeactivate() {
      if (this.mc.player != null) {
         this.mc.player.method_18800(0.0, 0.0, 0.0);
      }
   }

   @EventHandler
   private void ms(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         this.mc.player.method_18800(0.0, 0.0, 0.0);
         this.mc.player.method_5814(this.tF, this.aE, this.Dt);
      }
   }

   static {
      mu();
   }

   private static String mt(char[] var0, long var1, int var3) {
      int var4 = 1829159327 ^ var3;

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

   private static void mu() {
      DO[0] = mt("⦚\uf75f㕶\udfb6ᓌ\uea20".toCharArray(), 87017L, (int)-1075568636L);
      DO[1] = mt("顾㣸\ue7dc硄琥臇⥍\uf509혟\ue9ab쎐ꅓ\uf65e짃̾옉Ŝ汍鎶䕧ꁼ⁔ዾ䶼撱鸮箰".toCharArray(), 86126L, -1659052241);
   }
}
