enum AhSniper {
   zn,
   bV;

   private static String[] Al = new String[2];

   static {
      aK();
   }

   private static String aJ(char[] var0, long var1, int var3) {
      int var4 = -1963272412 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void aK() {
      Al[0] = aJ("兽헗횢퍯ṡ熉톧嶤\uf30e".toCharArray(), 40517L, (int)-1233892571L);
      Al[(int)1L] = aJ("\uf737왓腏ﰨ揎ꐻ蕯蹌鸉".toCharArray(), 50730L, (int)-1110677701L);
   }
}
