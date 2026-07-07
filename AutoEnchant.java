enum AutoEnchant {
   gS,
   fQ,
   bH,
   qg,
   nv,
   AW;

   private static String[] bX = new String[(int)6L];

   static {
      cv();
   }

   private static String cu(char[] var0, long var1, int var3) {
      int var4 = (int)-878445967L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void cv() {
      bX[0] = cu("꣪\ue4c0裮琛憛빮\ufddb딒\uf757".toCharArray(), 73631L, 1357803028);
      bX[(int)1L] = cu("ⵧ骔洸녊ຳ\ue2aaⒺḛ".toCharArray(), 84927L, (int)-1924703395L);
      bX[2] = cu("鄪朜葖芟钃믙㈷휟ཡ\u2d9a".toCharArray(), 30258L, (int)2049521835L);
      bX[(int)3L] = cu("ﬅ曯䪡︧佮ꈋ࿒".toCharArray(), 20976L, (int)-1536547424L);
      bX[4] = cu("ᷯ킊῟衫".toCharArray(), 51638L, -1926893649);
      bX[(int)5L] = cu("냭庽읲Ὼ".toCharArray(), 13744L, (int)1726143122L);
   }
}
