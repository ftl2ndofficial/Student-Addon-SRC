public enum AutoOrder {
   BH,
   pP;

   private static String[] zO = new String[(int)2L];

   static {
      en();
   }

   private static String em(char[] var0, long var1, int var3) {
      int var4 = (int)1188659781L ^ var3;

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

   private static void en() {
      zO[(int)0L] = em("ᥛ㼼㶢燥⒅\uec25".toCharArray(), 39117L, -1707544888);
      zO[(int)1L] = em("\ue8fd㋨쿌閣ᓩ嘃쳟霳벹\u09de".toCharArray(), 50431L, -418877617);
   }
}
