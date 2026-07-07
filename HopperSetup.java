public enum HopperSetup {
   nG,
   ty;

   private static String[] pR = new String[2];

   static {
      no();
   }

   private static String nn(char[] var0, long var1, int var3) {
      int var4 = (int)863607016L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void no() {
      pR[0] = nn("∓碀囶풌".toCharArray(), 86436L, -456314214);
      pR[1] = nn("ᕙ构홾犡톇際䶊".toCharArray(), 80561L, -7004083);
   }
}
