public enum ShopBuyer1 {
   yj,
   mu,
   yZ,
   gB,
   gC,
   nR,
   iq,
   wz,
   BB;

   private static String[] AB = new String[9];

   static {
      ra();
   }

   private static String qZ(char[] var0, long var1, int var3) {
      int var4 = 1591660252 ^ var3;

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

   private static void ra() {
      AB[(int)0L] = qZ("荸葃\ue09e鼦鿯ॲ䘍ഏ守֮롊".toCharArray(), 83930L, -177072997);
      AB[(int)1L] = qZ("䑟哣낰墥䩙윔⪉袁錬쵈\ua7d2\uebdf".toCharArray(), 53199L, (int)-41328933L);
      AB[(int)2L] = qZ("ٺ횉쪷愘≉鈣ဈ䞵ꗬ☾♟硿ꎄ".toCharArray(), 17497L, 1060257525);
      AB[3] = qZ("炁\uf4b3帪雜헔琲巊".toCharArray(), 62679L, (int)1798695995L);
      AB[4] = qZ("녑\u137f⌮\uee7a៦맀Ė퐺䃙禋⡷".toCharArray(), 10589L, 1121522442);
      AB[5] = qZ("싯봕\ue8e7┟ᮎ\udc78㫤㴠\udfda쿶擦".toCharArray(), 90882L, (int)-2054169404L);
      AB[(int)6L] = qZ("ࢥ껯뒲䠸쓗掋繩ⴑ䪩".toCharArray(), 96376L, (int)-1045008544L);
      AB[(int)7L] = qZ("噐䙎烒\uecd3촳\uf6eb\ueca0\uddfcﷄ\udad6먍䣾ᦟ䢢㯙뉝ã撾睇".toCharArray(), 45123L, (int)400538096L);
      AB[(int)8L] = qZ("ջ\udb49蛷몃䇥뀸스沨\uf81fꋁⳚ\ue037걂".toCharArray(), 28823L, (int)1710851022L);
   }
}
