import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class FakeNotifier extends Module {
   private final SettingGroup wo = this.settings.getDefaultGroup();
   private final Setting<String> uk = this.wo.add(((Builder)((Builder)new Builder().name("TEXT")).defaultValue("Student addon on top")).build());
   private final Setting<Boolean> Fy = this.wo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("use-online-players"))
               .defaultValue(true))
            .build()
      );
   private final Setting<String> Eq = this.wo
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("custom-names (,)")).defaultValue("Player1,Player2"))
               .visible(() -> (boolean)(!this.Fy.get() ? true : (int)0L)))
            .build()
      );
   private final Setting<Boolean> ze = this.wo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("loop"))
               .defaultValue(false))
            .build()
      );
   private final Setting<Integer> AG = this.wo
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("repeat-times (-1 = infinite)"))
                  .defaultValue(1))
               .min(-1)
               .sliderMax(50)
               .visible(this.ze::get))
            .build()
      );
   private final Setting<Double> zE = this.wo
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("delay-seconds"))
               .defaultValue(1.0)
               .min(0.1)
               .sliderMin(0.1)
               .sliderMax(10.0)
               .visible(this.ze::get))
            .build()
      );
   private final Random kv = new Random();
   private int iQ = (int)0L;
   private double dL = 0.0;
   private static String[] az = new String[(int)12L];

   public FakeNotifier() {
      super(StudentAddon3.Df, "Fake Notifier", "Custom colored fake notifier.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.iQ = (int)0L;
         this.dL = 0.0;
         if (!(Boolean)this.ze.get()) {
            this.lB();
            this.toggle();
         }
      }
   }

   @EventHandler
   private void lA(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if ((Boolean)this.ze.get()) {
         if (this.mc.player != null) {
            this.dL++;
            if (this.dL >= (Double)this.zE.get() * 20.0) {
               this.dL = 0.0;
               if ((Integer)this.AG.get() != (int)-1L) {
                  if (this.iQ >= (Integer)this.AG.get()) {
                     this.toggle();
                     return;
                  }

                  this.iQ += (int)1L;
               }

               this.lB();
            }
         }
      }
   }

   private void lB() {
      String a = this.lC();
      String b = ((String)this.uk.get()).replace("{player}", a);
      this.mc.player.method_7353(this.lD(b), false);
   }

   private String lC() {
      if ((Boolean)this.Fy.get() && this.mc.getNetworkHandler() != null) {
         List<PlayerListEntry> a = new ArrayList<>(this.mc.getNetworkHandler().getPlayerList());
         if (!a.isEmpty()) {
            return a.get(this.kv.nextInt(a.size())).getProfile().name();
         }
      }

      String[] b = ((String)this.Eq.get()).split(",");
      return b[this.kv.nextInt(b.length)].trim();
   }

   private MutableText lD(String input) {
      MutableText f = Text.empty();
      int g = 16777215;
      StringBuilder h = new StringBuilder();

      for (int c = 0; c < e.length(); c++) {
         char b = e.charAt(c);
         if (b == (int)38L && c + 1 < e.length()) {
            if (h.length() > 0) {
               int a = g;
               f.append(Text.literal(h.toString()).styled(bx -> bx.withColor(a)));
               h.setLength((int)0L);
            }

            g = this.lE(e.charAt(c + (int)1L));
            c++;
         } else {
            h.append(b);
         }
      }

      if (h.length() > 0) {
         int d = g;
         f.append(Text.literal(h.toString()).styled(bx -> bx.withColor(d)));
      }

      return f;
   }

   private int lE(char code) {
      return switch (Character.toLowerCase(a)) {
         case '0' -> 0;
         case '1' -> 170;
         case '2' -> (int)43520L;
         case '3' -> (int)43690L;
         case '4' -> 11141120;
         case '5' -> (int)11141290L;
         case '6' -> 16755200;
         case '7' -> (int)11184810L;
         case '8' -> 5592405;
         case '9' -> 5592575;
         default -> (int)16777215L;
         case 'a' -> 5635925;
         case 'b' -> 5636095;
         case 'c' -> 16733525;
         case 'd' -> 16733695;
         case 'e' -> 16777045;
         case 'f' -> 16777215;
      };
   }

   static {
      lJ();
   }

   private static String lI(char[] var0, long var1, int var3) {
      int var4 = (int)-330534385L ^ var3;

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

   private static void lJ() {
      az[(int)0L] = lI("鲲".toCharArray(), 61674L, 2128074933);
      az[1] = lI("쮩辜첐㾦\ued66\uaa5b㢰ᚓ\ue981\uf56f浗\ueece녞".toCharArray(), 8991L, (int)-352891649L);
      az[2] = lI("橢Ↄၣ㛮﨨귗꼯橣䉘녡ꗿ鹶ꧨ웟૬".toCharArray(), 49762L, (int)2099844399L);
      az[(int)3L] = lI("ᵧ喱迻㜏跈෫\uee2aǟ亹찋᨞蔰힒\udf6f要\udcb1丸\uef8b᧵橫".toCharArray(), 17138L, (int)924169318L);
      az[(int)4L] = lI("셦授窀\uf29b".toCharArray(), 67585L, -1416871850);
      az[5] = lI("毁百㛾쫏".toCharArray(), 38835L, (int)1800494777L);
      az[(int)6L] = lI("챑梒쨟Ԣ슯\ud87b厊㳫\uea43議\ue06a䑨䑞㋷\ue902\ue3deꮼ绤촓ⱶ壘㊙턗翱\uf315\ued2d篾\ued96".toCharArray(), 72705L, (int)-654322515L);
      az[(int)7L] = lI("ꮶ쀘ﲡ彧령߂攗Ȍ섓﹥朵\ua82d㭩ꃩᒮ蹉暕䌚\ue33e\u197f\ued72㛺⧂䱖褺쟰\uf3be⚩僐".toCharArray(), 61293L, 1279696071);
      az[8] = lI("괪沺⯚冢Ꝭ츸⋥鷚蟎潔灔ᖻ孮".toCharArray(), 97834L, (int)1455329181L);
      az[(int)9L] = lI("光与앧\ue6ee\udb41\uf48b：ꋆﻠ䷚￢錿᭐娞\u13f6懚ᝆ⭊".toCharArray(), 92709L, 405633460);
      az[10] = lI("\uf603䶴癑ໟ샊А愛꣑㊌忦⭻\ue3ec캬▥뺲彆".toCharArray(), 89050L, 642377104);
      az[11] = lI("\ua7eb㢹⯮᭶怮੨\udbd4˪".toCharArray(), 18444L, (int)-1236795420L);
   }
}
