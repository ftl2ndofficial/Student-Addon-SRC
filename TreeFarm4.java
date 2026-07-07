public enum TreeFarm4 {
   hm,
   dn,
   AZ,
   fc,
   wT,
   S,
   xU,
   nZ,
   Gm;

   private static String[] ef = new String[(int)9L];

   static {
      va();
   }

   private static String uZ(char[] var0, long var1, int var3) {
      int var4 = -2064223099 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void va() {
      ef[(int)0L] = uZ("ﴎ箎옯ꌚ\uda83㧊䂗銜".toCharArray(), 18911L, (int)-495959942L);
      ef[(int)1L] = uZ("╂≄터턐풐ퟀ".toCharArray(), 79246L, (int)1879299734L);
      ef[(int)2L] = uZ("\ua97e纁꼈쨖ꌇ㯈".toCharArray(), 19531L, (int)317277507L);
      ef[3] = uZ("翐ጘ\u0018\u0a80\uf79b䑺ᮇ瀤".toCharArray(), 40848L, -493118306);
      ef[4] = uZ("갳\udca0樈".toCharArray(), 12043L, (int)-500843068L);
      ef[5] = uZ("ꐎ\ue8d6䕤갔檌".toCharArray(), 91276L, (int)-1066672018L);
      ef[6] = uZ("捉伔콁ᬤ\uf54c\ud832⮰鶲".toCharArray(), 73483L, -958383428);
      ef[(int)7L] = uZ("籛\uf699㪻㪭ᛎ뜜".toCharArray(), 374L, -1721867778);
      ef[(int)8L] = uZ("ꂡ青䫳尨酽껄".toCharArray(), 12630L, (int)1484081240L);
   }
}
