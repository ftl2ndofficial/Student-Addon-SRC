public enum StudentAura {
   sQ,
   eB,
   ci;

   private static String[] dI = new String[3];

   static {
      tN();
   }

   private static String tM(char[] var0, long var1, int var3) {
      int var4 = -751256055 ^ var3;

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

   private static void tN() {
      dI[0] = tM("㮺꾊\ue769짾".toCharArray(), 22651L, (int)-70474948L);
      dI[1] = tM("㭒ⷙྞῲ玐".toCharArray(), 10981L, (int)830417137L);
      dI[(int)2L] = tM("氙唱껡䵪ץ罖".toCharArray(), 14334L, (int)1389298869L);
   }
}
