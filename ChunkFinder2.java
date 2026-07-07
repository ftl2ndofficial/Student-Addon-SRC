public enum ChunkFinder2 {
   hR,
   iR,
   fI;

   private static String[] hk = new String[3];

   static {
      gQ();
   }

   private static String gP(char[] var0, long var1, int var3) {
      int var4 = -573179896 ^ var3;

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

   private static void gQ() {
      hk[(int)0L] = gP("㳞\u2d98쎶\uf6a0ⅸ".toCharArray(), 5137L, -2059750631);
      hk[1] = gP("\ue9b3ṁ蒃㚿".toCharArray(), 43559L, (int)1728495189L);
      hk[2] = gP("擁램ᣮ焃".toCharArray(), 38142L, (int)18963925L);
   }
}
