public enum DripstoneESP2 {
   xc,
   xF,
   ft;

   private static String[] bS = new String[(int)3L];

   static {
      kp();
   }

   private static String ko(char[] var0, long var1, int var3) {
      int var4 = (int)2080867414L ^ var3;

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

   private static void kp() {
      bS[0] = ko("䙭⒲糆嘃".toCharArray(), 69322L, 1662346299);
      bS[1] = ko("䆜\ue6ea\uf1ce\uecd0떨".toCharArray(), 55541L, (int)-1270221534L);
      bS[2] = ko("Ѝ吕㊒\uf307".toCharArray(), 89735L, -944131825);
   }
}
