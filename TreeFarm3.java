enum TreeFarm3 {
   tJ,
   du,
   wO,
   ae,
   eE,
   tg,
   dr,
   C,
   CD,
   cZ,
   Br,
   nB,
   sS,
   wG,
   Cz;

   private static String[] sM = new String[15];

   static {
      uX();
   }

   private static String uW(char[] var0, long var1, int var3) {
      int var4 = (int)-1171453081L ^ var3;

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

   private static void uX() {
      sM[(int)0L] = uW("\u2daf筓쬊겒䈾ᵨ謩㴮Ġ䜽Qఈ\uda79\uf164癑騽".toCharArray(), 96078L, -1705842896);
      sM[1] = uW("폻Ⱬ쌊ぃ뺼\uee86혠檀ꛇⲭ\ue955႑❈᧰\uf03b숞횜".toCharArray(), 36102L, -194335123);
      sM[2] = uW("\ue747\ue427꼞䒆紆蝘곺髀닖䷂㙥ß\uef23ᇈ㽠䒠鐛噖\ud9d4ɔ燇췰š坌㲔葖⼪\uda6a惩".toCharArray(), 86766L, (int)165422516L);
      sM[(int)3L] = uW("䕓挘腫샳迼\ued73ဉ쓐獾뮆篜⎴畚甿\ue641\uddb8\uf2a1詝".toCharArray(), 91242L, -456120850);
      sM[4] = uW("\uef6fᜓ㲎흎圦灐䵩轎\udc64ܙ笱䅬䰘瘶蝁㾜".toCharArray(), 64650L, (int)-876003088L);
      sM[(int)5L] = uW("寧\ueb49\ue9f2౾凵䔊谝깫༁忸谵뱴䇏口䜡퇻닆퀨".toCharArray(), 83536L, -1124291197);
      sM[6] = uW("㝒襞럌\uaaff㚅\uec4b턑㟸⌸\u20f4༽帒鄈件튑ﰁ\u2fe2".toCharArray(), 15342L, -1183224062);
      sM[7] = uW("算턯磂蹆廖霪昝俻獔\ue07c舗褑\ue6a8２펂죰ꈻ⾏".toCharArray(), 29556L, -787407106);
      sM[8] = uW("䨣ꑣᴒ伎ꃽ﵊⇹샶\uf7a1\udbfd㛅釼穙\ue454១\ua83e".toCharArray(), 63396L, 88732555);
      sM[(int)9L] = uW("ﰿ碟휶뱞殍늲ࢀꘞ죂艋脕鯢긨ꡈ昣".toCharArray(), 53556L, -1517107284);
      sM[10] = uW("\ue960ࣥ缳屔ꅖ誫響陈욻䉸ඞ킷䳦\ueb31I\ue88c".toCharArray(), 44972L, -953510780);
      sM[11] = uW("髰잱\udfba튣㌯\u2437\uefc6겙禯㉦Ҭﭞ欎㖏엺⎱䭤ቮ侤䕇\ue5f7䫣묻".toCharArray(), 50155L, -658584651);
      sM[12] = uW("軵\ue3a1싷鏺邌ኀ珜㒲큰䅭".toCharArray(), 5527L, (int)-1748791718L);
      sM[(int)13L] = uW("\udbe5㐡皲辶랗ﺐ飝馣滔顚褕࿀㳿邁ꔱ⢻俍\uebe4".toCharArray(), 80266L, 1031587347);
      sM[14] = uW("梼빨ఄ堭祝\ue176ꀲ料뮆黺".toCharArray(), 75902L, 2054917858);
   }
}
