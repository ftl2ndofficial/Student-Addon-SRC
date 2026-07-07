public enum BedrockPocketESP1 {
   hs,
   gJ;

   private static String[] pT = new String[(int)2L];

   static {
      fc();
   }

   private static String fb(char[] var0, long var1, int var3) {
      int var4 = 1147439084 ^ var3;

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

   private static void fc() {
      pT[(int)0L] = fb("쓢辝℣汘ᣗ鿡⣾Ӽ꼺".toCharArray(), 71895L, 1661181528);
      pT[(int)1L] = fb("鯇\ue509\ud872곃﵉搉ᆖꮼѪ".toCharArray(), 81173L, -513568920);
   }
}
