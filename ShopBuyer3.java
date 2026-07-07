public enum ShopBuyer3 {
   EF,
   ys,
   CZ,
   tT,
   fb,
   D,
   rz,
   yw,
   uO;

   private static String[] ti = new String[9];

   static {
      rg();
   }

   private static String rf(char[] var0, long var1, int var3) {
      int var4 = -2104050215 ^ var3;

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

   private static void rg() {
      ti[0] = rf("⡏⡃\uddd8\ud89a㒠㿜齇ㅱ".toCharArray(), 2681L, (int)-183949312L);
      ti[(int)1L] = rf("\ue13f뀝䭬䚌哗ᶋ秩す\uf479".toCharArray(), 5727L, -1906237240);
      ti[(int)2L] = rf("\ue94f᪄⧂䜯櫣Ⴁ\ud951乞뵈\uf03b\ud9a5冨".toCharArray(), 84643L, (int)942953185L);
      ti[(int)3L] = rf("覲ꁓ\ueea7∾\ue854ꈲ⪏꭪띋\uf2cbᆦ".toCharArray(), 14825L, -1191727449);
      ti[(int)4L] = rf("৴ߘ历퇮⻉펺⭁턱쥧\u085c处ጟ黅閦⛰\u05f8".toCharArray(), 326L, 33929801);
      ti[5] = rf("蜵생讒㔸聯퀿赟ໜ㔼뻬ࠒ".toCharArray(), 97462L, (int)1221218977L);
      ti[(int)6L] = rf("씫섒檓礻疣⸣ᥰ㻖릊ᳩ㉧㴞".toCharArray(), 81129L, (int)-2008063700L);
      ti[(int)7L] = rf("⫅\uf431Ꞇﯚ⻞ボ་囱㺋迾ꅁ\ue979倳䈉톪蹓\ufff5".toCharArray(), 64342L, (int)-1324083096L);
      ti[8] = rf("ᯪ별\uddc9꽫ꝅ檂\udee0\uecd0ꧮ裣흹ቧ푐\uef2f".toCharArray(), 46600L, -1052800644);
   }
}
