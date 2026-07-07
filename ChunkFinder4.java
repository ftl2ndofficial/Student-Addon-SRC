enum ChunkFinder4 {
   lo,
   Dy,
   Co,
   rj,
   ve;

   private static String[] is = new String[5];

   static {
      gT();
   }

   private static String gS(char[] var0, long var1, int var3) {
      int var4 = (int)534815859L ^ var3;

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

   private static void gT() {
      is[0] = gS("㽮䴐핮擇薝\ue519많ឋ퉍".toCharArray(), 90667L, (int)-1220614342L);
      is[(int)1L] = gS("䱰\uebae\uf88e䡪陸鶐፪\uf110瀎轞칞寿骏ꠑ魞朋諷".toCharArray(), 8953L, (int)1452927654L);
      is[2] = gS("瑱឴ಳ덺엡ꭙ".toCharArray(), 61875L, (int)-1637685406L);
      is[(int)3L] = gS("욛耫㹢窤䕯큱쏡ჹ圸".toCharArray(), 57234L, -1474013345);
      is[(int)4L] = gS("ቡ\uf6e2쩰̑ꠒ띈狂믈玊鉌쎻\ue71b늟ߑ䄯鹫ꐟ".toCharArray(), 99847L, (int)198213978L);
   }
}
