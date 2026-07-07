enum SpawnerProtect {
   sz,
   xH,
   EO,
   dC,
   my;

   private static String[] EG = new String[5];

   static {
      tb();
   }

   private static String ta(char[] var0, long var1, int var3) {
      int var4 = 1629595424 ^ var3;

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

   private static void tb() {
      EG[(int)0L] = ta("稼ꓖ亍屣".toCharArray(), 62593L, 922779576);
      EG[1] = ta("퍩版ퟄ搊岊\uf4b8".toCharArray(), 52891L, (int)42065991L);
      EG[(int)2L] = ta("蚋\uf562⣓瘙".toCharArray(), 61422L, 1460212136);
      EG[3] = ta("郂郇ᭅ鰁à".toCharArray(), 52358L, 354830599);
      EG[4] = ta("縙ꋯ؞\ua7ce".toCharArray(), 87847L, (int)1661281226L);
   }
}
