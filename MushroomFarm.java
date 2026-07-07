enum MushroomFarm {
   xO,
   jR,
   ED,
   cQ,
   wt,
   yJ,
   th,
   iw,
   dE,
   ob,
   oS,
   mB,
   ad,
   kx,
   ml;

   private static String[] Dh = new String[15];

   static {
      of();
   }

   private static String oe(char[] var0, long var1, int var3) {
      int var4 = -82510422 ^ var3;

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

   private static void of() {
      Dh[(int)0L] = oe("剏슓Ɇ蕞餎漐\udf7d滢㛒괩".toCharArray(), 87405L, (int)1169720384L);
      Dh[1] = oe("\ud83f蟋潦臶ෆ㦰㡄쩻뛕妌揁\uea94\ue53f䵡ႀ⢫끫繆".toCharArray(), 69339L, (int)799246840L);
      Dh[2] = oe("\ud88b鄳ꗧↇᬵ刕䒗\uea59릹".toCharArray(), 82687L, 584619055);
      Dh[3] = oe("䅯앇\uee83Ҧڤ鰪憔ᶓ⟕犎篴캀\uab1d\udb01뺁\uea2b釩ꔀ".toCharArray(), 60221L, (int)-871409460L);
      Dh[4] = oe("\uea5f\uecfb\ue166뿦溶펊\uee49犆黃꧙撄떜즛賄펡ⰾ".toCharArray(), 63615L, 1316834584);
      Dh[(int)5L] = oe("㓶䩔쨜銍沁\uf0e6䉚嚮\uf266\uddee".toCharArray(), 44206L, 1526257190);
      Dh[6] = oe("㹝滸\uf33e䮧\uda95곹\udd79ᖘ퐸믐ḙ喴蕛\uda8f᱁Ｈ氄廻".toCharArray(), 47811L, -294830063);
      Dh[(int)7L] = oe("浝嫟㯺ᎂ〖෪朋᠀ﮃ鑲㢁䠿ᵑ\ue98a\udcd1\udfd0뷚惼\u0890\ud8d4蕮噒郈騄岖鱒븏☊辫".toCharArray(), 19611L, (int)1849152369L);
      Dh[(int)8L] = oe("߿鮯忆铲닾㩈蠡鞞䵵긟훥\ue8ccꘙ䖴ۡ崼".toCharArray(), 23753L, (int)1349587916L);
      Dh[9] = oe("謊䁬\ue784㥇づ\uf71b欱敨퍬첒ꇩ켦抈稔！歁Ư".toCharArray(), 41385L, 1353838035);
      Dh[(int)10L] = oe("퐬眽\ufafe\u1aef潝\uef94ᡠꥈ戀\u171d疅㱑熙Ể怛\u2ffe䵼".toCharArray(), 51696L, -1710795561);
      Dh[(int)11L] = oe("腰蛽듊꽸鈕霋扰鶀蕳\ueb2eྙ▃溾ᬒ㈑ڲ".toCharArray(), 25051L, (int)-483932912L);
      Dh[(int)12L] = oe("谯磟ආ챒덌ຘ䎤瓳ᮅ䝼ፃꤕ㸻깲ｳꏐ긟∥".toCharArray(), 5469L, 749170932);
      Dh[13] = oe("滋嚓⭆┎ힴ㰪㶁\udc7e驅載꧰䳸冻ᰴ峡怽".toCharArray(), 46811L, 1161662019);
      Dh[(int)14L] = oe("㒠꒧㟺흾彅鲺瑨殺䂂扽㍱佂⑨ޘ㿣".toCharArray(), 67304L, (int)-2045663515L);
   }
}
