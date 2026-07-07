import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

public class CommandPlayerList1 extends Module {
   private final SettingGroup FH = this.settings.getDefaultGroup();
   private final Setting<CommandPlayerList> fV = this.FH.add(((Builder)((Builder)new Builder().name("mode")).defaultValue(CommandPlayerList.Bk)).build());
   private final Setting<Boolean> tW = this.FH
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("file-list"))
                  .description("Bật: lấy danh sách từ file txt | Tắt: lấy danh sách người chơi trên server"))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<String> wk = this.FH
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                     .name("base-command"))
                  .description("Lệnh trước tên, ví dụ: bal"))
               .defaultValue("bal"))
            .build()
      );
   private final Setting<String> tX = this.FH
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                     .name("suffix"))
                  .description("Text thêm sau tên player"))
               .defaultValue(""))
            .build()
      );
   private final Setting<String> zA = this.FH
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                        .name("file-name"))
                     .description("Tên file txt trong thư mục .minecraft (ví dụ: names.txt)"))
                  .defaultValue("names.txt"))
               .visible(this.tW::get))
            .build()
      );
   private final Setting<Integer> Bv = this.FH
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("delay-ms"))
               .defaultValue(1500))
            .min((int)500L)
            .sliderMax((int)5000L)
            .build()
      );
   private List<String> ot;
   private int ku;
   private long FY;
   private static String[] uf = new String[(int)17L];

   public CommandPlayerList1() {
      super(StudentAddon3.Df, "command-player-list", "Send command to a list of players loaded from file or server");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.ot = new ArrayList<>();
         this.ku = 0;
         this.FY = 0L;
         if ((Boolean)this.tW.get()) {
            Path e = MinecraftClient.getInstance().runDirectory.toPath().resolve((String)this.zA.get());
            if (!Files.exists(e)) {
               this.toggle();
               return;
            }

            try {
               for (String b : Files.readAllLines(e)) {
                  String a = b.trim();
                  if (!a.isEmpty()) {
                     this.ot.add(a);
                  }
               }
            } catch (IOException d) {
               this.toggle();
               return;
            }

            if (this.ot.isEmpty()) {
               this.toggle();
               return;
            }
         } else {
            if (this.mc.getNetworkHandler() == null) {
               this.toggle();
               return;
            }

            for (PlayerListEntry g : this.mc.getNetworkHandler().getPlayerList()) {
               String f = g.getProfile().name();
               if (f != null && !f.isEmpty()) {
                  this.ot.add(f);
               }
            }

            if (this.ot.isEmpty()) {
               this.toggle();
               return;
            }
         }
      }
   }

   @EventHandler
   private void iY(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && !this.ot.isEmpty()) {
         long b = System.currentTimeMillis();
         if (b - this.FY >= ((Integer)this.Bv.get()).intValue()) {
            if (this.ku >= this.ot.size()) {
               this.toggle();
            } else {
               String c = this.ot.get(this.ku);
               String d = ((String)this.tX.get()).isEmpty() ? "" : (String)this.tX.get() + "";
               String e = ((String)this.wk.get()).trim() + c + d;
               switch ((CommandPlayerList)this.fV.get()) {
                  case gs:
                     this.mc.player.networkHandler.sendChatMessage(e.trim() + "");
                     break;
                  case Bk:
                     this.mc.player.networkHandler.sendChatCommand(e.trim());
               }

               this.FY = b;
               this.ku += (int)1L;
            }
         }
      }
   }

   private static CallSite iZ(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = " ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite ja(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"/"};
   }

   private static CallSite jb(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = " ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      jd();
   }

   private static String jc(char[] var0, long var1, int var3) {
      int var4 = (int)380469937L ^ var3;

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

   private static void jd() {
      uf[0] = jc("".toCharArray(), 39232L, 1084905614);
      uf[(int)1L] = jc("쬠".toCharArray(), 38759L, (int)-882955008L);
      uf[2] = jc("䱇柖捧ቢ१䞓땪튧眘".toCharArray(), 75803L, (int)1085662331L);
      uf[3] = jc("弃\ue73e\uf11f檢棔몛\uf812寚ⰹ桅嘟鵶\uea08㕟䚓ᢓ滰שׁ㰂".toCharArray(), 45486L, -979362381);
      uf[(int)4L] = jc("ꚺ㍴㑖ꕚ".toCharArray(), 25769L, (int)1132278383L);
      uf[5] = jc(
         "\ueabf组ĠƗ㊤鍆衉ೂ\uf4f6㒌揔\u125f\u1ccc陵䤁똿鎺\ue8db쿾ג\ue927Iؾ孰\uf5faꎹᇪ⭓畽雤彛䣍ꒈ\ueb01⤎駘䦍ꌙ鿓⛛㇌\ue65f볈ᬔ꧒樍귈ࣆ艘㟐㹒蝔\u1b4d驝윅\uf252脉ࡋ꒟樍".toCharArray(),
         82164L,
         (int)447572754L
      );
      uf[(int)6L] = jc("\udaae⠐餶뭶ឩ⡡ѷ廊\uf15c".toCharArray(), 94966L, (int)59672273L);
      uf[7] = jc("蓿蝐֡䕍賽\ue4e5".toCharArray(), 17141L, -1305814756);
      uf[(int)8L] = jc(
         "췂늴Ꙣ茩㝥샣赣吖㣙띩\uf67b⩱᧵픍츽킾ᙲ꒻鉲\ueacb㠗粝熘ᥖ䀕쉜ᕚﮏતㄉ糞ణ뿈馵嚙扛⟆㯍ಂዚ嬨ꤍࠊ\uf8ca啃뒅沎Ü羑殚瓞绛祥ᓚ\ued4e䜪\uef91颙聙⾓\uef1dᒔ爛⾋薃ڱ媼剋\u202e햚昄\uda29䰌됿".toCharArray(),
         96206L,
         (int)1182988561L
      );
      uf[9] = jc("ᝤ뱨\udbbaꊞ\u177cᦨ碓瘝".toCharArray(), 2766L, (int)-1220325554L);
      uf[10] = jc("뽩\uf666꣖풯葄䆋⫖쯵樑䫍淨嬚峻뛍쉪솵姐駱車\ue03b竿⯄珺劍".toCharArray(), 1319L, 1340992075);
      uf[(int)11L] = jc("\ue354螮魍ﺪ欚䱶\ue691٪甁综䅄횯".toCharArray(), 94540L, -1139789723);
      uf[12] = jc("浨騪\u20c4鈿䪄ႃ堄\uf0af㜴禞젊翫ꥥ뺁葲㾏겡竺〲傻竑옅쵞ᶵᨹ鎑".toCharArray(), 18920L, (int)-85373158L);
      uf[13] = jc("\uf5d8햦\uf4fa".toCharArray(), 15288L, (int)-133218183L);
      uf[(int)14L] = jc("쯂졥펑뤳䣨譖昋会噮ྙ㱢鳏渌\uedc9雝燀谔앒鹒䜯ᓔ⾧\uf116㬲Կ劺溚ੵ锑젔\ue531쒚訁炉\udb02阝㓊\udd95簇㕉䣁쾏뒞퀞眆鯝쥁ꗎ훙ॐ뛁ޝ籊螅\uee0a薖".toCharArray(), 2603L, -998841054);
      uf[(int)15L] = jc("퉱ꊂ꒯쐾⌑畡আ圴팺".toCharArray(), 59891L, -1927926115);
      uf[(int)16L] = jc("\ue137".toCharArray(), 85302L, 1831240531);
   }
}
