enum AnchorMacro {
   sb,
   fi,
   O,
   on,
   sx,
   oH,
   hQ,
   xY;

   private static String[] zi = new String[(int)8L];

   static {
      bm();
   }

   private static String bl(char[] var0, long var1, int var3) {
      int var4 = (int)-424480077L ^ var3;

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

   private static void bm() {
      zi[0] = bl("\ude9b벖ӳ촷ಖ別Ὑ\ue4eb㐇镝\ue18f\u1756".toCharArray(), 87654L, (int)100699948L);
      zi[(int)1L] = bl("泥႞ž䘧୧\u1fb5\uf779‘㍂樶멘".toCharArray(), 38447L, -2115431762);
      zi[(int)2L] = bl("뀺\uddf3칻\uf840啻\udb68\uf6fd挏돱\ue92c駷뎟".toCharArray(), 66185L, 148472990);
      zi[3] = bl("\ue83a摇욢ᬜ惓겪ጘ땛䅵켬".toCharArray(), 64639L, -1539615214);
      zi[(int)4L] = bl("쳧៙\udce2澓ₓ\uf621媣".toCharArray(), 98495L, 1676234922);
      zi[(int)5L] = bl("伳膃툾ೲ".toCharArray(), 24035L, (int)1982963034L);
      zi[(int)6L] = bl("輎쁺鰢ꊋ\ud918떱䅙膫罞쪠".toCharArray(), 24148L, 1338925501);
      zi[(int)7L] = bl("䴬훩ἣ鈀\uf4f3穨㼦\uea59⫯ᖇ\uf534\udcad".toCharArray(), 63869L, (int)802115012L);
   }
}
