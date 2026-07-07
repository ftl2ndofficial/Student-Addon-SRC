import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;

public class TotemSize extends Module {
   private final SettingGroup nC = this.settings.getDefaultGroup();
   public final Setting<Double> zK = this.nC
      .add(((Builder)((Builder)new Builder().name("scale")).description("Size totem pop.")).defaultValue(1.0).min(0.1).sliderMax(2.0).build());
   private static String[] yb = new String[3];

   public TotemSize() {
      super(StudentAddon3.fB, "totem-size", "Size totem pop.");
   }

   static {
      uE();
   }

   private static String uD(char[] var0, long var1, int var3) {
      int var4 = (int)2143744324L ^ var3;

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

   private static void uE() {
      yb[(int)0L] = uD("\uf5d4⤒叆뼪㋹쟨㛽\u0bfe䓦暘".toCharArray(), 10963L, (int)2100044156L);
      yb[(int)1L] = uD("㶽窜검̖禖ܡ蠰驻㪭좒ᚺ懋켓႟䅐".toCharArray(), 95049L, 971400849);
      yb[2] = uD("潜\uf1fc꼃\uf5e3楚".toCharArray(), 36276L, (int)-601412065L);
   }
}
