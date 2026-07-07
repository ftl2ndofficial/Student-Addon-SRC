enum GrownFarmEsp {
   yi,
   zk,
   sD,
   iT;

   private static String[] ta = new String[(int)4L];

   static {
      mM();
   }

   private static String mL(char[] var0, long var1, int var3) {
      int var4 = 93104190 ^ var3;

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

   private static void mM() {
      ta[0] = mL("蠫ꦁ\ue6ea읪愂".toCharArray(), 66835L, -884665486);
      ta[1] = mL("嬀Ꮊ켃앦춢㉰".toCharArray(), 96725L, -1722794436);
      ta[2] = mL("\ufaf6\uffde\udf8a譿イ므ᇘ鸃".toCharArray(), 68687L, -913145814);
      ta[(int)3L] = mL("鮗伐\ue8e4烁㘉茋".toCharArray(), 25885L, (int)2023713357L);
   }
}
