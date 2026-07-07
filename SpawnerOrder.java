public enum SpawnerOrder {
   tU,
   vO;

   private static String[] DX = new String[2];

   static {
      sr();
   }

   private static String sq(char[] var0, long var1, int var3) {
      int var4 = 1355543483 ^ var3;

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

   private static void sr() {
      DX[0] = sq("崛㢜䰫拏".toCharArray(), 25863L, (int)-823923992L);
      DX[1] = sq("ꀹ暩슆颞梷".toCharArray(), 57350L, (int)-1886257883L);
   }
}
