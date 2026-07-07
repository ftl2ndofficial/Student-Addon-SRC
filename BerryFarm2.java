public enum BerryFarm2 {
   mI,
   hr,
   nc;

   private static String[] gE = new String[(int)3L];

   static {
      gi();
   }

   private static String gh(char[] var0, long var1, int var3) {
      int var4 = (int)-1598216813L ^ var3;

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

   private static void gi() {
      gE[(int)0L] = gh("奙Ͻ䠥稌ઌ睲\udd54ꍍ\ud943".toCharArray(), 88777L, 1592804282);
      gE[1] = gh("偨㤤憂֞莨댽㭚鶵췸ἂ".toCharArray(), 5347L, -228456853);
      gE[2] = gh("긻\ude3e찺\udd6b".toCharArray(), 32701L, 276488151);
   }
}
