public enum TrapBuild {
   ss,
   Ab,
   te;

   private static String[] dH = new String[(int)3L];

   static {
      uH();
   }

   private static String uG(char[] var0, long var1, int var3) {
      int var4 = (int)-615697548L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void uH() {
      dH[(int)0L] = uG("짃\ue463".toCharArray(), 50574L, 1392414334);
      dH[(int)1L] = uG("ᒟ⧧Ⲱ\ud90a\ue8a8ད".toCharArray(), 15205L, (int)-1945245513L);
      dH[2] = uG("啷芡甦ꮾ⮞".toCharArray(), 31846L, -617545578);
   }
}
