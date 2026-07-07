enum CropFarm1 {
   jn,
   zl,
   pv,
   rA;

   private static String[] Gp = new String[(int)4L];

   static {
      jo();
   }

   private static String jn(char[] var0, long var1, int var3) {
      int var4 = (int)-360853119L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void jo() {
      Gp[(int)0L] = jn("포꧘䑽웱喱ꮄ祳".toCharArray(), 8421L, -1275953964);
      Gp[(int)1L] = jn("阒帨콀氎쪠㘺ɟ\uf12b".toCharArray(), 92110L, (int)-157088255L);
      Gp[2] = jn("에⩍ȶ\ue649㿈".toCharArray(), 56193L, -1596799616);
      Gp[(int)3L] = jn("璨溄쎞鲇".toCharArray(), 52455L, (int)1091963300L);
   }
}
