public enum CommandPlayerList {
   gs,
   Bk;

   private static String[] gt = new String[(int)2L];

   static {
      iX();
   }

   private static String iW(char[] var0, long var1, int var3) {
      int var4 = (int)718853700L ^ var3;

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

   private static void iX() {
      gt[0] = iW("ᎅꀉ\uefb3䃳".toCharArray(), 45814L, (int)-1923711966L);
      gt[(int)1L] = iW("㒄ࡆ蕛컶ꊎꂫ\ued62".toCharArray(), 98776L, -1811342669);
   }
}
