public enum DropHotbar {
   mP,
   dv;

   private static String[] nr = new String[2];

   static {
      kH();
   }

   private static String kG(char[] var0, long var1, int var3) {
      int var4 = (int)101859503L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void kH() {
      nr[(int)0L] = kG("襨얷탵着⣒旡鑹ⲽッ".toCharArray(), 585L, -750396745);
      nr[1] = kG("\uda01䎐䙖䮝킵癭".toCharArray(), 62689L, 869444071);
   }
}
