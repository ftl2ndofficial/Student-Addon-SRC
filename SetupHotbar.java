public enum SetupHotbar {
   qB,
   eX,
   sk,
   py,
   yM;

   private static String[] lT = new String[5];

   static {
      qN();
   }

   private static String qM(char[] var0, long var1, int var3) {
      int var4 = 1065751774 ^ var3;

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

   private static void qN() {
      lT[(int)0L] = qM("\u2d6b㻃昝員罕黃㰓㥀䉈".toCharArray(), 44610L, -1313426505);
      lT[1] = qM("ᦸᚫ퀍䃍Ⱇ䇉됃뷠ሉ".toCharArray(), 27175L, 2071853828);
      lT[2] = qM("㶆ߥ㻁礕嚶\ude89ᒓ안섿".toCharArray(), 59132L, -1673727694);
      lT[3] = qM("儼ⲓ毠ᥕ㎷챩ꝛ䢰芪".toCharArray(), 2547L, -668644934);
      lT[4] = qM("榄ￋ팜䳅꽧御䦓\ue050\uf079".toCharArray(), 69727L, -1264040342);
   }
}
