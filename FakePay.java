import java.util.List;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class FakePay extends Module {
   private final SettingGroup Ge = this.settings.getDefaultGroup();
   private final Setting<String> kE = this.Ge
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("format")).description("Use {name} for player, {money} for amount. Supports & color codes."))
               .defaultValue("Bạn đã chuyển cho &#FFCC00{name} &#00FC00${money}"))
            .build()
      );
   private final Setting<Boolean> wY = this.Ge
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("play-sound"))
                  .description("Play sound when faking pay."))
               .defaultValue(true))
            .build()
      );
   private final Setting<List<SoundEvent>> CG;
   private final Setting<Double> mA;
   private final Setting<Double> ph;
   private static String[] oW = new String[(int)17L];

   public FakePay() {
      super(StudentAddon3.Df, "fake-pay", "Fakes pay message.");
      SettingGroup var10001 = this.Ge;
      meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder)((meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder)new meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder()
            .name("sound"))
         .description("Sound to play when faking pay.");
      SoundEvent[] var10003 = new SoundEvent[(int)1L];
      var10003[(int)0L] = SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
      this.CG = var10001.add(
         ((meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder)var10002.defaultValue(var10003).visible(this.wY::get)).build()
      );
      this.mA = this.Ge
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                        .name("volume"))
                     .description("Volume of the sound."))
                  .defaultValue(1.2)
                  .min(0.1)
                  .sliderMin(0.1)
                  .sliderMax(2.0)
                  .visible(this.wY::get))
               .build()
         );
      this.ph = this.Ge
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                        .name("pitch"))
                     .description("Pitch of the sound. Higher = more high-pitched."))
                  .defaultValue(1.0)
                  .min(0.5)
                  .sliderMin(0.5)
                  .sliderMax(2.0)
                  .visible(this.wY::get))
               .build()
         );
   }

   @EventHandler
   private void lK(Send event) {
      if (h.packet instanceof CommandExecutionC2SPacket g) {
         String f = g.command();
         if (f != null && f.toLowerCase().startsWith("pay ")) {
            String[] e = f.split(" ");
            if (e.length >= (int)3L) {
               String a = e[(int)1L];
               String b = e[(int)2L];
               h.cancel();
               String c = ((String)this.kE.get()).replace("{name}", a).replace("{money}", b);
               MutableText d = this.lL(c);
               if (this.mc.inGameHud != null) {
                  this.mc.inGameHud.getChatHud().addMessage(d);
               }

               if (this.mc.player != null) {
                  this.mc.player.method_7353(d, (boolean)((int)1L));
                  if ((Boolean)this.wY.get() && this.mc.player != null && !((List)this.CG.get()).isEmpty()) {
                     this.mc
                        .player
                        .method_5783((SoundEvent)((List)this.CG.get()).get(0), ((Double)this.mA.get()).floatValue(), ((Double)this.ph.get()).floatValue());
                  }
               }
            }
         }
      }
   }

   private MutableText lL(String input) {
      MutableText h = Text.empty();
      int i = (int)16777215L;
      StringBuilder j = new StringBuilder();

      for (int e = (int)0L; e < g.length(); e++) {
         char d = g.charAt(e);
         if (d != '&' || e + 1 >= g.length()) {
            j.append(d);
         } else if (g.charAt(e + (int)1L) == (int)35L && e + 7 < g.length()) {
            if (j.length() > 0) {
               int a = i;
               h.append(Text.literal(j.toString()).styled(b -> b.withColor(a)));
               j.setLength(0);
            }

            try {
               i = Integer.parseInt(g.substring(e + (int)2L, e + (int)8L), 16);
            } catch (NumberFormatException var8) {
            }

            e += 7;
         } else {
            if (j.length() > 0) {
               int b = i;
               h.append(Text.literal(j.toString()).styled(bx -> bx.withColor(b)));
               j.setLength((int)0L);
            }

            char c = g.charAt(e + 1);
            if (c == 'r') {
               i = (int)16777215L;
            } else {
               i = this.lM(c);
            }

            e++;
         }
      }

      if (j.length() > 0) {
         int f = i;
         h.append(Text.literal(j.toString()).styled(b -> b.withColor(f)));
      }

      return h;
   }

   private int lM(char code) {
      return switch (Character.toLowerCase(a)) {
         case '0' -> 0;
         case '1' -> 170;
         case '2' -> (int)43520L;
         case '3' -> 43690;
         case '4' -> (int)11141120L;
         case '5' -> (int)11141290L;
         case '6' -> (int)16755200L;
         case '7' -> 11184810;
         case '8' -> (int)5592405L;
         case '9' -> 5592575;
         default -> (int)16777215L;
         case 'a' -> (int)5635925L;
         case 'b' -> (int)5636095L;
         case 'c' -> (int)16733525L;
         case 'd' -> 16733695;
         case 'e' -> (int)16777045L;
      };
   }

   static {
      lR();
   }

   private static String lQ(char[] var0, long var1, int var3) {
      int var4 = (int)935095858L ^ var3;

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

   private static void lR() {
      oW[(int)0L] = lQ("䝮".toCharArray(), 30978L, -588725074);
      oW[(int)1L] = lQ("欴䆅磇쳆㹙\ud82a".toCharArray(), 19912L, (int)409248189L);
      oW[(int)2L] = lQ("ᯰ호Ꜧ笗".toCharArray(), 84733L, -270519144);
      oW[(int)3L] = lQ("빃沼돘켁ᷛ㳎榻".toCharArray(), 20887L, (int)-666530060L);
      oW[(int)4L] = lQ("疧쎦켎颍쇺".toCharArray(), 4065L, -1905667839);
      oW[5] = lQ("緵䶀놲坤쀼괧\ua7e1⁁쥉㧩࠶㊚屬隞б\ue66a땟չ퐐⟿撜ㅼ⩹\u2fdfꏝ뙯霞ﴆ舽홰읱\udd8d뗄ؑ쨎涆擊ℕ垛휇\ud991䐟ᢝ襗䒉먛嫀".toCharArray(), 1694L, (int)-1571868711L);
      oW[6] = lQ("\uf6be\ued90ᇷ᪠㪬".toCharArray(), 25651L, -829261721);
      oW[7] = lQ("㝜嘘納㢆壱ಷ샟ზ".toCharArray(), 95298L, 1909351386);
      oW[(int)8L] = lQ(
         "ퟥ\uec72첇⮟頌묙訇쵲뎪䑰ﰺ氍가샯\uab6eㄯ珻㞼悧ᐒ峦ꚳⅾ䌬撕\uf4d6\uebd0ꅞꘅ専淾꧙㚘\ue81b䆆ﾂ\uf4da䉘땛\uf4c9⾌钗ꘊ\udf28\ufe1a名Ǟ姐ꛂ쬋酉䞟ꉒ潗飕䚐\ue813칔囌\uf4df\ue31cഒ膚͚ଳ镯".toCharArray(),
         26176L,
         -62665328
      );
      oW[(int)9L] = lQ("\ue988섚㜖灶⿹쓪ᘯ荨Ῥ썝\ua9db\udae7뎫⩭붍ʰ\uef8f눱詺\ue035".toCharArray(), 68315L, 1100879187);
      oW[(int)10L] = lQ("\ue850\uddde뤏圮歓雸".toCharArray(), 45711L, (int)-1436635443L);
      oW[(int)11L] = lQ("\ue612\uddfc욌뮋Ⳮ歖\uef17웤\udfb0搸륃퍘ӂ暍盽\u20f7憝렷㺑\udebc芚趻뒜꿔佮末凥肑籿疐◚霂钒酇㊙\uf44b\uf69c荫鼴鯗鬘퀙老\uebd6ᩓ⸃銋\u0ad6⫋".toCharArray(), 48157L, 1406296791);
      oW[12] = lQ("ꮟ奮\udd71ﯾ敷䑥筶ᗖ蜱歩墧\u0e6aᾯ㑾鄿葸\uf116㘱".toCharArray(), 86572L, (int)33626375L);
      oW[13] = lQ("\u0e66妮钁䓾䑟⮙".toCharArray(), 41669L, -622172608);
      oW[(int)14L] = lQ("랟\ue787压\uf87a\uf76c崎丹塲Ǧ搯繎\u17fc䶴퉺懰跿쬶꽚䘹␚ය\ue4d0樾湏哙稂뭐".toCharArray(), 41246L, (int)-1860460437L);
      oW[15] = lQ("狈虭葓Ỳ쨂軔９\ue4f2퐢継".toCharArray(), 14104L, (int)629967912L);
      oW[(int)16L] = lQ("\uee76볼뿿ᅁ\ud990洅形쐸쇯\uf86f\ue856꼾蝹씝钙ꃧ⺵牟愚\u0ad5멶魔왿ꨙ㉿ࢿ붎\ue15e똥귱".toCharArray(), 84744L, 682787871);
   }
}
