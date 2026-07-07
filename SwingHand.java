import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;

public class SwingHand extends Module {
   private final SettingGroup yE = this.settings.getDefaultGroup();
   public final Setting<Double> iC = this.yE
      .add(((Builder)((Builder)new Builder().name("scale")).description("Kích cỡ tay.")).defaultValue(0.75).min(0.1).sliderMax(2.0).build());
   public final Setting<Double> oq = this.yE
      .add(((Builder)((Builder)new Builder().name("speed")).description("Tốc độ swing.")).defaultValue(100.0).min(1.0).sliderMax(2000.0).build());
   public final Setting<Double> yK = this.yE
      .add(((Builder)((Builder)new Builder().name("x-pos")).description("Vị trí X.")).defaultValue(0.7).sliderMin(-2.0).sliderMax(2.0).build());
   public final Setting<Double> yS = this.yE
      .add(((Builder)((Builder)new Builder().name("y-pos")).description("Vị trí Y.")).defaultValue(-0.4).sliderMin(-2.0).sliderMax(2.0).build());
   public final Setting<Double> BW = this.yE
      .add(((Builder)((Builder)new Builder().name("z-pos")).description("Vị trí Z.")).defaultValue(-0.85).sliderMin(-2.0).sliderMax(2.0).build());
   public final Setting<Double> nu = this.yE
      .add(((Builder)((Builder)new Builder().name("rot-x")).description("Xoay X.")).defaultValue(0.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> AD = this.yE
      .add(((Builder)((Builder)new Builder().name("rot-y")).description("Xoay Y.")).defaultValue(-13.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> wN = this.yE
      .add(((Builder)((Builder)new Builder().name("rot-z")).description("Xoay Z.")).defaultValue(8.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> cf = this.yE
      .add(((Builder)((Builder)new Builder().name("x-swing-rot")).description("Xoay swing X.")).defaultValue(-55.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> FX = this.yE
      .add(((Builder)((Builder)new Builder().name("y-swing-rot")).description("Xoay swing Y.")).defaultValue(0.0).sliderMin(-180.0).sliderMax(180.0).build());
   public final Setting<Double> FU = this.yE
      .add(((Builder)((Builder)new Builder().name("z-swing-rot")).description("Xoay swing Z.")).defaultValue(90.0).sliderMin(-180.0).sliderMax(180.0).build());
   private static String[] Bf = new String[(int)24L];

   public SwingHand() {
      super(StudentAddon3.Df, "swing-hand", "Tuỳ chỉnh swing tay.");
   }

   static {
      up();
   }

   private static String uo(char[] var0, long var1, int var3) {
      int var4 = (int)53896539L ^ var3;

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

   private static void up() {
      Bf[0] = uo("緱깈崏\udc1f仐".toCharArray(), 37122L, 511121253);
      Bf[(int)1L] = uo("⎶\ueaac쎑ꉴᬕ䔋恡✒\uf2f8㞆怾".toCharArray(), 54003L, 1298183404);
      Bf[2] = uo("诚䂴\ue3a5귣駌⸶垦犴㐺⽐蹐ꍬ寳".toCharArray(), 99298L, (int)-437547149L);
      Bf[(int)3L] = uo("岮\ud8b0闦泮䴅".toCharArray(), 57680L, 628811965);
      Bf[(int)4L] = uo("鯈\uf57e惋嵖囷䊞襱龶\udb95髎虾龳㱁".toCharArray(), 21428L, 1287516503);
      Bf[5] = uo("ઞ虄镪ﱛ㶾姺\ue74e\udfe6蝑".toCharArray(), 50160L, (int)-897758698L);
      Bf[6] = uo("婊쮚쁮叺☦\ud846⻠둮直ً࢞쮢鳒".toCharArray(), 94751L, -995192342);
      Bf[(int)7L] = uo("耲謐擯䨦飥餟眐".toCharArray(), 38854L, (int)-1106033349L);
      Bf[(int)8L] = uo("翧ｐ\uede2\ud824黿".toCharArray(), 69111L, (int)823843798L);
      Bf[9] = uo("ﳎ햘됆發\uf5f7".toCharArray(), 9754L, (int)29988475L);
      Bf[(int)10L] = uo("퉉櫴⭍拜腞楛㗙跺䏹➒꫞".toCharArray(), 14516L, (int)2135374141L);
      Bf[(int)11L] = uo("濲夼둁옓起\u083fᮏ封\u0005쟛\uf8d9\ue77c䨵쓃愙\udeaf\ue544闼圯\ud999".toCharArray(), 76746L, (int)-1434920389L);
      Bf[12] = uo("⽫㩞忋ᱲ拎ｔ\ue491垦쮰屬헾㲕㵒".toCharArray(), 6601L, (int)1517340385L);
      Bf[(int)13L] = uo("壅稒㐌\u0d84ဥ笫텁뽊팸튦늏".toCharArray(), 79343L, (int)-331754263L);
      Bf[14] = uo("觞㳔偷连憄勵쓰".toCharArray(), 27090L, (int)-1032146073L);
      Bf[(int)15L] = uo("帅\uefc6ᾛ鈒㩭".toCharArray(), 67869L, (int)-181926831L);
      Bf[16] = uo("ꄔ㺀꾒\uf43e燼".toCharArray(), 85838L, (int)14396409L);
      Bf[17] = uo("ქƐǍ୧朜\ue166뙗믟彼箚烃\uf081".toCharArray(), 65998L, (int)-1743938907L);
      Bf[(int)18L] = uo("ᆴ㌔罣녾ﯥ墔徠".toCharArray(), 66502L, -709787094);
      Bf[19] = uo("\u1c8bᕎ栗㡟\u0a56ш롾ቍ髀".toCharArray(), 98203L, (int)-1885580003L);
      Bf[20] = uo("ꏋ\uf2f6\uf683坳値ㆨ\uf8f6ꖯ\ueb52".toCharArray(), 49149L, (int)-936358885L);
      Bf[21] = uo("〟䲩⚂͎\udfd0".toCharArray(), 13739L, -1025984724);
      Bf[(int)22L] = uo("室᪰ﲢ䘸µ".toCharArray(), 40999L, 2002442678);
      Bf[23] = uo("\uee67ꝶ蒏䰝풊䙪칶\uddae㵃瞻".toCharArray(), 10466L, (int)1432695186L);
   }
}
