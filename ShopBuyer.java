public enum ShopBuyer {
   tu,
   uL,
   X,
   ur;

   private static String[] kL = new String[4];

   static {
      qX();
   }

   private static String qW(char[] var0, long var1, int var3) {
      int var4 = 1165947343 ^ var3;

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

   private static void qX() {
      kL[0] = qW("\ue6d6\uef0e韯\uf761".toCharArray(), 83175L, 302787369);
      kL[1] = qW("ソ㚯ాӔ⠊ߠퟱ\uf4bb".toCharArray(), 90418L, -658060924);
      kL[2] = qW("⢆声㖪ꗷ桺雽".toCharArray(), 20636L, (int)1045855082L);
      kL[(int)3L] = qW("\uf610Ľ廮".toCharArray(), 10247L, 1593130541);
   }
}
