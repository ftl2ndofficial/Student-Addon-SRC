import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class AutoWalk extends Module {
   private static String[] yk = new String[(int)2L];

   public AutoWalk() {
      super(StudentAddon3.Df, "Auto Walk", "Automatically walks forward.");
   }

   @EventHandler
   private void eX(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         this.mc.options.forwardKey.setPressed(true);
      }
   }

   public void onDeactivate() {
      this.mc.options.forwardKey.setPressed(false);
   }

   static {
      eZ();
   }

   private static String eY(char[] var0, long var1, int var3) {
      int var4 = (int)-61898107L ^ var3;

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

   private static void eZ() {
      yk[0] = eY("럽蜴箻훈༴猂\ue347㾻∷".toCharArray(), 83601L, (int)-251372596L);
      yk[1] = eY("櫓壄\ue726曬솹岔\uef02ꃶ䆘℘㎢잃\ue0b6懝킩㴾嫘蘚\ue1ad鋳\ue932定ﴬ您箺켉\uee5e떑".toCharArray(), 47068L, (int)1512144536L);
   }
}
