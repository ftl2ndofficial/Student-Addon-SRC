public enum SpawnerESP {
   xu,
   gU,
   l;

   private static String[] iO = new String[(int)3L];

   static {
      rY();
   }

   private static String rX(char[] var0, long var1, int var3) {
      int var4 = (int)2044198969L ^ var3;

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

   private static void rY() {
      iO[0] = rX("\uaa37臚⎶".toCharArray(), 64920L, -774479214);
      iO[(int)1L] = rX("胖덦뗊샢㴶磼㠂".toCharArray(), 37610L, 1242336590);
      iO[2] = rX("냎쯎ࢺ⳯".toCharArray(), 78516L, (int)-1465743222L);
   }
}
