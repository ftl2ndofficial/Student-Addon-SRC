import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.BlockPos;

public class SafeWalk extends Module {
   private static String[] sw = new String[2];

   public SafeWalk() {
      super(StudentAddon3.Df, "Safe Walk", "Sneaks when near edge of block.");
   }

   @EventHandler
   private void qy(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.mc.player.method_24828()) {
            this.mc.player.method_5660(this.qz());
            this.mc.options.sneakKey.setPressed(this.qz());
         }
      }
   }

   public void onDeactivate() {
      if (this.mc.player != null) {
         this.mc.player.method_5660((boolean)((int)0L));
         this.mc.options.sneakKey.setPressed((boolean)((int)0L));
      }
   }

   private boolean qz() {
      double d = this.mc.player.method_23317();
      double e = this.mc.player.method_23318();
      double f = this.mc.player.method_23321();
      double[] var10000 = new double[(int)2L];
      var10000[(int)0L] = 1.0E-7;
      var10000[(int)1L] = -1.0E-7;
      double[] g = var10000;

      for (double c : g) {
         double[] var13 = g;
         int var14 = var13.length;

         for (int var15 = (int)0L; var15 < var14; var15++) {
            double b = var13[var15];
            BlockPos a = BlockPos.ofFloored(d + c, e - 0.5, f + b);
            if (this.mc.world.method_8320(a).method_26215()) {
               return (boolean)((int)1L);
            }
         }
      }

      return false;
   }

   static {
      qB();
   }

   private static String qA(char[] var0, long var1, int var3) {
      int var4 = -1447852824 ^ var3;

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

   private static void qB() {
      sw[(int)0L] = qA("황꘍娋阮䝇睔絆뼰┑邜연\uf18b뜃䌨\u16ff䇭뺐嫖Z鞸䱐䘕좱\uf011坙瀿꿒꧐䍞︶桰".toCharArray(), 18350L, (int)1252872438L);
      sw[(int)1L] = qA("㸭ᐚ驰쎦툤瀠\udc57臻\ue463".toCharArray(), 91552L, 7538830);
   }
}
