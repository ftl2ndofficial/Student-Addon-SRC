public enum ShopBuyer2 {
   zM,
   gv,
   xw,
   bY,
   gk,
   wp,
   qz,
   Fn,
   dx;

   private static String[] yg = new String[9];

   static {
      rd();
   }

   private static String rc(char[] var0, long var1, int var3) {
      int var4 = -1249680139 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void rd() {
      yg[0] = rc("ῆ\udad4ܳ픂\ue520\ue072".toCharArray(), 80155L, (int)-1090318390L);
      yg[(int)1L] = rc("껭ዔ廮檸\udeb1⠲䗭慃ᡲ䂮웋".toCharArray(), 38844L, (int)1819261200L);
      yg[2] = rc("멷ꆘ೯㻾挐㵘旴⢒ⷛ肋歃캺˟".toCharArray(), 24718L, -1982016681);
      yg[3] = rc("哕\uf429跷》⣫".toCharArray(), 18123L, -1268146580);
      yg[(int)4L] = rc("┾䥜䶒\uee9f椙ःꯈ脴ᎍ䟻革옄还".toCharArray(), 52501L, (int)1171218073L);
      yg[(int)5L] = rc("쇒㊾賷椋헉\ueb99喰ⶆ远\uf08f誆霾".toCharArray(), 6513L, (int)-745297711L);
      yg[6] = rc("\uec86琚\uf2a5ᡴ쥫챱ኁᇥ蓏똘갌".toCharArray(), 53017L, 788830521);
      yg[(int)7L] = rc("궻鴪垽滐⭀즃嚉㵬감桀喝齀ߘ\uf103".toCharArray(), 85874L, 1470305839);
      yg[(int)8L] = rc("ḃ骐\udf7cㆱꯪ߁".toCharArray(), 30922L, 1206559881);
   }
}
