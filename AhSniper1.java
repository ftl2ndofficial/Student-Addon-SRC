enum AhSniper1 {
   vI,
   eQ,
   bO,
   gY,
   sE;

   private static String[] qw = new String[(int)5L];

   static {
      aN();
   }

   private static String aM(char[] var0, long var1, int var3) {
      int var4 = 323398699 ^ var3;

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

   private static void aN() {
      qw[(int)0L] = aM("꠫㔪\ue1d8萙\uf3cd롷荳Ў\udf41冪".toCharArray(), 78128L, 1916544534);
      qw[1] = aM("䲏李⻲撾".toCharArray(), 67526L, (int)1612638197L);
      qw[2] = aM("菰蛨ꪻ㒽䈈\uf554ꉈ帐".toCharArray(), 50577L, 709417785);
      qw[(int)3L] = aM("䜉腠ȓ脋唓뙤䒖ꍠᔷ֟ࡻꝑ".toCharArray(), 46754L, 842406499);
      qw[(int)4L] = aM("턅陾碑쬿齡ꭆ횘방ٞൠ楘惖".toCharArray(), 94399L, (int)1495729546L);
   }
}
