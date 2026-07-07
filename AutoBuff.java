public enum AutoBuff {
   bM,
   nx,
   mg,
   vA,
   un;

   private static String[] AA = new String[5];

   static {
      bX();
   }

   private static String bW(char[] var0, long var1, int var3) {
      int var4 = (int)-508284606L ^ var3;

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

   private static void bX() {
      AA[(int)0L] = bW("\udd23꠱\ueb4a䑖燲".toCharArray(), 26361L, (int)-1652524444L);
      AA[1] = bW("갖ޠ\udd1dࣚ꺛".toCharArray(), 50202L, 2143113700);
      AA[2] = bW("䜏\uf12f豩\uf1ce迪稐抳섿".toCharArray(), 52297L, (int)-1299781667L);
      AA[(int)3L] = bW("\uf01e軦წ炒\ude84鰀鈜".toCharArray(), 33525L, 1309029901);
      AA[4] = bW("幬\uf84a藍韧".toCharArray(), 92607L, 945598446);
   }
}
