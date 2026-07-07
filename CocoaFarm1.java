enum CocoaFarm1 {
   nm,
   fH,
   lu,
   hP,
   aP,
   up,
   Fd,
   Be,
   eV,
   bf,
   rh,
   Cq,
   nS,
   EN,
   aH;

   private static String[] ic = new String[(int)15L];

   static {
      ib();
   }

   private static String ia(char[] var0, long var1, int var3) {
      int var4 = -61162551 ^ var3;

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

   private static void ib() {
      ic[(int)0L] = ia("깐♍ꭃ杩嫰岶\udc38반".toCharArray(), 98682L, (int)1132448128L);
      ic[1] = ia("洳嗛\u2fe2樞⁆涂\uf4f1㙦\ufd91፝瑵댘旊괄发֞".toCharArray(), 19032L, (int)1929534926L);
      ic[2] = ia("咑蚽ߞ\uecee坞\uf698㉠㚾䘵偙죑궂ឈ賘鲣".toCharArray(), 23212L, -1448655531);
      ic[3] = ia("缣ꆁ\uecfe\uf56b῝\uf83cⷈ묈\uf087逹닥赥ਉ᐀䥫ힾ詜\uf766ᙷꎟ㭘".toCharArray(), 76952L, (int)-1560274743L);
      ic[4] = ia("㢑ᖁﲓ揟迥䦗鸯ጡ厏".toCharArray(), 998L, (int)862623663L);
      ic[(int)5L] = ia("\ue009大ľꨮ龖\uf20a琭玓蟢蚘辥\ue120\uefcf洣\ue5e1主ﾢᱦ".toCharArray(), 94076L, (int)286632921L);
      ic[(int)6L] = ia("겑긩ῶ枂鉍ﵘ䅹뻎ᣅ\u0e3d御\u0bbc蘹鯄\udd91㖍".toCharArray(), 16852L, -1779806047);
      ic[(int)7L] = ia("咁辩♿淞秜ૐ\uf7e5䲋⽥斮\uda73ⅵ\ue099㬒督궐ኛ쯥".toCharArray(), 21965L, (int)-845091594L);
      ic[8] = ia("徧熳誶㘪㒞曪쨵\uf243\uf131Ί\uedf1䑔⼞뉁翡샋\ue8c8毀".toCharArray(), 98802L, (int)-256916122L);
      ic[9] = ia("튞㊄ꤰ㫱鷡慌⃢䆦㳶鿺".toCharArray(), 1976L, (int)-479443773L);
      ic[10] = ia("갮퍽ဣ忢峼厺⌺\ue4b8衷䛖酵퓋ꩁ㡈툠㼠\uf7da\udf38\ue0d5ꐼ谦៸纠蘄\uf4f2祴㯋航㘫".toCharArray(), 96297L, (int)-1365968767L);
      ic[(int)11L] = ia("ꈲ亶띻锳宅郩雸㝐틞ꎄ\uda09눠㎋쇽ᩁዘ妮荗".toCharArray(), 413L, 902461393);
      ic[(int)12L] = ia("긐엂䧼괗续味ʱ\u0378﹛⫷黱⍋\uda4f".toCharArray(), 25984L, -1595882481);
      ic[13] = ia("\ue8ab豋楂딎勵⌺ꥵ渊ೣ붫".toCharArray(), 50202L, 1455938229);
      ic[14] = ia("懛뻧Ꝇ絶\uf1ae꒢Ⲹ࠾涷問ꗴ䙈尩\ue304᭐\ua95c".toCharArray(), 62497L, 584010868);
   }
}
