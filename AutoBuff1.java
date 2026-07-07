public enum AutoBuff1 {
   Dw,
   vD;

   private static String[] aG = new String[(int)2L];

   static {
      ca();
   }

   private static String bZ(char[] var0, long var1, int var3) {
      int var4 = 415611402 ^ var3;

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

   private static void ca() {
      aG[(int)0L] = bZ("盰葂\uf68b裏㫰㴅".toCharArray(), 57401L, (int)20039654L);
      aG[1] = bZ("\ue960瞤嬴꿌讱澹ꃤ곒쌽ۼ냑".toCharArray(), 63171L, (int)-436341282L);
   }
}
