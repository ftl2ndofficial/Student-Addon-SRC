public enum CropFarm {
   px,
   jN,
   oh,
   gx,
   yP;

   private static String[] sa = new String[5];

   static {
      jl();
   }

   private static String jk(char[] var0, long var1, int var3) {
      int var4 = (int)357147317L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void jl() {
      sa[0] = jk("ᔝ\udadd䈮".toCharArray(), 44215L, (int)759403636L);
      sa[1] = jk("ᘦ㋯婎\ue41a進".toCharArray(), 51127L, (int)-1685661061L);
      sa[2] = jk("䠖而륫櫇妦Ԋ嘱苋".toCharArray(), 55068L, 434549890);
      sa[3] = jk("멇\u0fdc쐰铙齋ઑ".toCharArray(), 38853L, (int)929630276L);
      sa[4] = jk("特䪤岳펪ᚈ⛺".toCharArray(), 99289L, -764437971);
   }
}
