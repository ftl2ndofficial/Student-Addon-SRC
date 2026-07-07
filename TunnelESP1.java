enum TunnelESP1 {
   vf,
   ch,
   zd;

   private static String[] Fv = new String[(int)3L];

   static {
      wH();
   }

   private static String wG(char[] var0, long var1, int var3) {
      int var4 = 1361827843 ^ var3;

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

   private static void wH() {
      Fv[(int)0L] = wG("貆ⷘ섒퍮".toCharArray(), 42046L, 1430051447);
      Fv[(int)1L] = wG("ᷬㅂ繂䰌".toCharArray(), 38754L, 1503301532);
      Fv[(int)2L] = wG("콗湊깢ﮂ".toCharArray(), 99967L, 217242495);
   }
}
