public enum TreeFarm2 {
   vr {
      private static String[] CL = new String[(int)1L];

      @Override
      public String toString() {
         return "1x1";
      }

      static {
         uP();
      }

      private static String uO(char[] var0, long var1, int var3) {
         int var4 = (int)-1808366176L ^ var3;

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

      private static void uP() {
         CL[0] = uO("䐌\ue34f왛".toCharArray(), 80100L, (int)760802969L);
      }
   },
   kM {
      private static String[] sd = new String[(int)1L];

      @Override
      public String toString() {
         return "2x2";
      }

      static {
         uR();
      }

      private static String uQ(char[] var0, long var1, int var3) {
         int var4 = (int)-1018418242L ^ var3;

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

      private static void uR() {
         sd[0] = uQ("甥⬍㚘".toCharArray(), 55908L, (int)-1703246731L);
      }
   };

   private static String[] cp = new String[(int)2L];

   static {
      uU();
   }

   private static String uT(char[] var0, long var1, int var3) {
      int var4 = (int)1933556017L ^ var3;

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

   private static void uU() {
      cp[0] = uT("妛쏣쏇岤欞ᚌ⫙貐땲ꇚ".toCharArray(), 35253L, 1730454724);
      cp[(int)1L] = uT("벡쳂汝\ud958^ᦎीḻ쨉颠".toCharArray(), 49067L, 1638054831);
   }
}
