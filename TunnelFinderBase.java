enum TunnelFinderBase {
   aC,
   gW,
   vk,
   dX;

   private static String[] g = new String[(int)4L];

   static {
      wZ();
   }

   private static String wY(char[] var0, long var1, int var3) {
      int var4 = (int)159015148L ^ var3;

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

   private static void wZ() {
      g[0] = wY("Ｇ㎸뮮ꖃ䊉᳞".toCharArray(), 90121L, (int)-1078219928L);
      g[(int)1L] = wY("ẓ게ᛪᛐ".toCharArray(), 45335L, (int)644798923L);
      g[2] = wY("뗠ﺒ〩\uf089\ue09b밳".toCharArray(), 19823L, (int)-1142765171L);
      g[(int)3L] = wY("汽鹆\udb07踝\uf64a\u0a34䤐\u1778".toCharArray(), 18596L, (int)32724670L);
   }
}
