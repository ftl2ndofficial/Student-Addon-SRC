enum BerryFarm {
   kW,
   vL,
   tr,
   vF,
   Cg,
   CA,
   or,
   lG,
   rr,
   cB;

   private static String[] ck = new String[(int)10L];

   static {
      gl();
   }

   private static String gk(char[] var0, long var1, int var3) {
      int var4 = (int)-203757014L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void gl() {
      ck[0] = gk("䪏篑⎯㶆ᙾ\ue1e0粝㷻淑疬硑\uf814⮭験훱摫\ue861₨".toCharArray(), 16373L, (int)-505102198L);
      ck[(int)1L] = gk("ᒩ䈿ᡚ\u0002鬆\udc22褕\ue653깄貞釁鷰潮쐑\uea31ܻ\uf648䊈".toCharArray(), 64706L, (int)2029971958L);
      ck[2] = gk("櫞ᤧ䙎篒燍檢騑屆鄡惍翅씸ꔩ\ue5e4\u0c91諎".toCharArray(), 6476L, -2058670265);
      ck[(int)3L] = gk("㶙섧氊솶뱍䠸৹눶睂됹疑\ue65c㈪컄䯑⅍".toCharArray(), 26364L, (int)1290047514L);
      ck[(int)4L] = gk("邃悹\u0af3튢硫崂\uf0e8⪎鯡ڭ뉥텨쾫℔颱䞌".toCharArray(), 10631L, (int)-1622935030L);
      ck[5] = gk("윐儚裀\ud956ₖ\ud9cb쳑".toCharArray(), 80480L, (int)-2036220862L);
      ck[(int)6L] = gk("鯫䑭⽦\ue3ee\ue544ヺ솝뒲顄疿".toCharArray(), 62763L, (int)608736978L);
      ck[(int)7L] = gk("\ue1cc曟↦\uef1e試ഐ롘퐆䊕ԉ飕者ﲈ哪㯃".toCharArray(), 86812L, (int)-1832333291L);
      ck[(int)8L] = gk("亍ꪫ墢蘶虖䦠\ue8dd惛薇䛚ᖧഁыᦠ\ue352\udc40\ueedc칁".toCharArray(), 12380L, (int)5002702L);
      ck[9] = gk("젽㦏䴫ቺ公\ue412겛봨筡༒覠ޯᬡᾪ읱\uf190⫺⚲䙴벸繤\udef8䕨ެєꪖ轊乎뢉".toCharArray(), 98595L, (int)-1209104347L);
   }
}
