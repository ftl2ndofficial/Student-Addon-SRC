enum RTPFinderBase {
   kJ,
   Bg,
   Ds,
   Fh,
   bg;

   private static String[] Bh = new String[(int)5L];

   static {
      pM();
   }

   private static String pL(char[] var0, long var1, int var3) {
      int var4 = -1258760226 ^ var3;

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

   private static void pM() {
      Bh[(int)0L] = pL("㬿艈䓋纇ᕁ将삑좐ꕰ楝귵龜醐".toCharArray(), 81339L, (int)1793377148L);
      Bh[(int)1L] = pL("댗얖玂ꞛᘻ츶ᯡ銃㸟\uf2eb".toCharArray(), 60801L, -137213506);
      Bh[2] = pL("孌质\uf323㽛\ueadaপ梃虶".toCharArray(), 86690L, (int)-1777867145L);
      Bh[(int)3L] = pL("ꌫ㓍橇ઊ髰".toCharArray(), 55355L, (int)1835070036L);
      Bh[(int)4L] = pL("ꁇ淎筏ເ".toCharArray(), 30049L, -240669824);
   }
}
