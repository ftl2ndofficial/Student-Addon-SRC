enum GrassBoneMealFarm {
   zt,
   P;

   private static String[] mo = new String[(int)2L];

   static {
      mx();
   }

   private static String mw(char[] var0, long var1, int var3) {
      int var4 = -1040499239 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void mx() {
      mo[(int)0L] = mw("㏈㺀燐籕奊ﳶ폂".toCharArray(), 53792L, 386288832);
      mo[(int)1L] = mw("晶蹎賸禒橂Ꝁ碷᭛".toCharArray(), 80188L, 2104977406);
   }
}
