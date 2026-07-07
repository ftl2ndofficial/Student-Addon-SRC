public enum AutoMine {
   v,
   Dk;

   private static String[] zx = new String[2];

   static {
      dj();
   }

   private static String di(char[] var0, long var1, int var3) {
      int var4 = (int)-774095440L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void dj() {
      zx[(int)0L] = di("㷪﹤絽".toCharArray(), 13174L, 621879926);
      zx[(int)1L] = di("喢賤⭍ⶺ늧ዋ".toCharArray(), 24683L, (int)-70386915L);
   }
}
