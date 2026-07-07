public enum RTPFinderBase1 {
   ca,
   El,
   yl;

   private static String[] kI = new String[(int)3L];

   static {
      pP();
   }

   private static String pO(char[] var0, long var1, int var3) {
      int var4 = (int)1333576026L ^ var3;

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

   private static void pP() {
      kI[(int)0L] = pO("抉\uf54d\ua6fa".toCharArray(), 11409L, 390634945);
      kI[(int)1L] = pO("ã鿋\uf3c3瀡\ue773溘龼\uea83ಿ".toCharArray(), 69340L, (int)-2090914572L);
      kI[2] = pO("坚嵮튿枇䒁\uf387".toCharArray(), 64543L, (int)-1677094674L);
   }
}
