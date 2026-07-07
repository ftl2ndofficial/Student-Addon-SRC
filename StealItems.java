public enum StealItems {
   EI,
   gb;

   private static String[] ct = new String[(int)2L];

   static {
      tB();
   }

   private static String tA(char[] var0, long var1, int var3) {
      int var4 = (int)-295109382L ^ var3;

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

   private static void tB() {
      ct[0] = tA("押惢ꠡ굦".toCharArray(), 20609L, (int)63400454L);
      ct[1] = tA("櫰됉㍤\ued07".toCharArray(), 3819L, -95853814);
   }
}
