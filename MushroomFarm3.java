public enum MushroomFarm3 {
   wg {
      private static String[] BL = new String[(int)1L];

      @Override
      public String toString() {
         return "Red";
      }

      static {
         oh();
      }

      private static String og(char[] var0, long var1, int var3) {
         int var4 = (int)-914407632L ^ var3;

         for (int var5 = (int)0L; var5 < var0.length; var5++) {
            int var7 = var4 ^ (int)var1 ^ ~var5;
            int var8 = var7 ^ var3 - var5 * var0.length;
            var4 = -var8 * var3 | var5;
            var0[var5] = (char)(var0[var5] ^ var4);
            int var6 = var5 & 0xFF;
            var3 = var3 << var6 | var3 >>> -var6;
            var1 ^= var6;
         }

         return new String(var0);
      }

      private static void oh() {
         BL[0] = og("䩳㪮홎".toCharArray(), 5996L, (int)113982613L);
      }
   },
   cV {
      private static String[] Bc = new String[(int)1L];

      @Override
      public String toString() {
         return "Brown";
      }

      static {
         oj();
      }

      private static String oi(char[] var0, long var1, int var3) {
         int var4 = -190802708 ^ var3;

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

      private static void oj() {
         Bc[0] = oi("\uf246헯\ue9b5쉔稡".toCharArray(), 91912L, (int)-1637461580L);
      }
   };

   private static String[] qh = new String[2];

   static {
      om();
   }

   private static String ol(char[] var0, long var1, int var3) {
      int var4 = (int)-1115909232L ^ var3;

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

   private static void om() {
      qh[(int)0L] = ol("솬鰨\ue99f".toCharArray(), 92913L, -1502452561);
      qh[(int)1L] = ol("懊霱\u0fe0쇌\ue420".toCharArray(), 13847L, (int)-1209258111L);
   }
}
