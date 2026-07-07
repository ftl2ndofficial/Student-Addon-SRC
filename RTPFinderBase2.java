import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import meteordevelopment.meteorclient.events.game.ReceiveMessageEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;

public class RTPFinderBase2 extends Module {
   private final SettingGroup qN = this.settings.getDefaultGroup();
   private final SettingGroup de = this.settings.createGroup("Webhook");
   private final SettingGroup rf = this.settings.createGroup("Sound");
   private final Setting<RTPFinderBase1> yC = this.qN.add(((Builder)((Builder)new Builder().name("world")).defaultValue(RTPFinderBase1.ca)).build());
   private final Setting<Boolean> au = this.qN
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("base-finder"))
                  .defaultValue(false))
               .visible(() -> this.yC.get() == RTPFinderBase1.ca))
            .build()
      );
   private final Setting<Integer> wa = this.qN
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("depth"))
                     .description("Y level đào xuống khi dùng #goto"))
                  .defaultValue(30))
               .min(-64)
               .sliderMin((int)-64L)
               .sliderMax(320)
               .visible(() -> (boolean)(this.yC.get() == RTPFinderBase1.ca && this.au.get() ? true : (int)0L)))
            .build()
      );
   private final Setting<Integer> sh = this.qN
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("spam-delay"))
               .defaultValue(40))
            .min(10)
            .build()
      );
   private final Setting<Integer> ko = this.qN
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("container-limit"))
               .defaultValue((int)10L))
            .min(1)
            .sliderMax(100)
            .build()
      );
   private final Setting<List<Block>> di = this.qN
      .add(
         ((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
               .name("target-blocks"))
            .defaultValue(new Block[]{Blocks.CHEST, Blocks.BARREL, Blocks.SHULKER_BOX})
            .build()
      );
   private final Setting<List<Block>> cH;
   private final Setting<String> CB;
   private final Setting<Boolean> wf;
   private final Setting<Boolean> rM;
   private final Setting<Double> gX;
   private RTPFinderBase xk;
   private boolean wu;
   private int CC;
   private int Ci;
   private int to;
   private int nM;
   private static String[] Au = new String[(int)32L];

   public RTPFinderBase2() {
      super(StudentAddon3.tq, "RTP Finder Base", "RTP and mine down to find base.");
      SettingGroup var10001 = this.qN;
      meteordevelopment.meteorclient.settings.BlockListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
            .name("ignore-blocks"))
         .description("Bỏ qua chunk nếu chứa các block này (VD: Trial Chamber).");
      Block[] var10003 = new Block[(int)2L];
      var10003[(int)0L] = Blocks.TRIAL_SPAWNER;
      var10003[1] = Blocks.VAULT;
      this.cH = var10001.add(var10002.defaultValue(var10003).build());
      this.CB = this.de
         .add(
            ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                        .name("webhook-url"))
                     .description("Discord Webhook URL"))
                  .defaultValue(""))
               .build()
         );
      this.wf = this.de
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-webhook"))
                  .defaultValue(true))
               .build()
         );
      this.rM = this.de
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("disconnect-on-found"))
                     .description("Tự out game khi phát hiện base"))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .build()
         );
      this.gX = this.rf
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder().name("volume"))
               .defaultValue(1.0)
               .min(0.0)
               .max(5.0)
               .build()
         );
      this.xk = RTPFinderBase.Bg;
      this.wu = (boolean)((int)0L);
      this.CC = 0;
      this.Ci = 0;
      this.to = 0;
      this.nM = 0;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         this.wu = (boolean)((int)0L);
         this.CC = (int)0L;
         this.Ci = 0;
         this.to = 0;
         this.nM = (int)0L;
         this.pW();
         if (!this.wu) {
            this.pS();
         }
      }
   }

   public void onDeactivate() {
   }

   @EventHandler
   private void pQ(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (!this.wu) {
            switch (this.xk) {
               case kJ:
                  if (this.CC > 0) {
                     this.CC -= (int)1L;
                  } else {
                     this.pS();
                  }
                  break;
               case Bg:
                  this.Ci += (int)1L;
                  if (this.mc.player.field_7512 instanceof GenericContainerScreenHandler) {
                     this.xk = RTPFinderBase.Ds;
                     this.Ci = (int)0L;
                     return;
                  }

                  if (this.Ci >= 100) {
                     this.Ci = (int)0L;
                     this.pS();
                  }
                  break;
               case Ds:
                  if (this.mc.player.field_7512 instanceof GenericContainerScreenHandler a) {
                     this.pU(a);
                  } else {
                     this.pS();
                  }
                  break;
               case Fh:
                  this.to += (int)1L;
                  this.nM++;
                  this.pW();
                  if (this.wu) {
                     return;
                  }

                  if (this.to >= 200) {
                     this.pV();
                     this.xk = RTPFinderBase.bg;
                  }

                  if (this.nM >= (int)1300L) {
                     this.pT();
                  }
                  break;
               case bg:
                  this.nM += (int)1L;
                  this.pW();
                  if (this.wu) {
                     return;
                  }

                  if (this.nM >= 1300) {
                     this.pT();
                  }
            }
         }
      }
   }

   @EventHandler
   private void pR(ReceiveMessageEvent event) {
      String e = d.getMessage().getString();
      if (e.contains("Vui lòng chờ")) {
         try {
            String[] c = e.split(" ");

            for (int b = (int)0L; b < c.length; b++) {
               if (c[b].equals("chờ") && b + (int)1L < c.length) {
                  int a = Integer.parseInt(c[b + (int)1L]);
                  this.CC = a * 20 + 20;
                  this.xk = RTPFinderBase.kJ;
                  break;
               }
            }
         } catch (Exception var6) {
         }
      }
   }

   private void pS() {
      this.xk = RTPFinderBase.Bg;
      this.Ci = 0;
      this.mc.player.networkHandler.sendChatCommand("rtp");
   }

   private void pT() {
      if (!this.wu) {
         this.to = (int)0L;
         this.nM = 0;
         this.mc.getNetworkHandler().sendChatMessage("#stop");
         this.pS();
      }
   }

   private void pU(GenericContainerScreenHandler handler) {
      for (int c = 0; c < d.getInventory().size(); c++) {
         ItemStack a = d.getInventory().getStack(c);
         if (!a.isEmpty()) {
            boolean b = (boolean)((this.yC.get() != RTPFinderBase1.ca || !a.isOf(Items.GRASS_BLOCK))
                  && (this.yC.get() != RTPFinderBase1.El || !a.isOf(Items.NETHERRACK))
                  && (this.yC.get() != RTPFinderBase1.yl || !a.isOf(Items.END_STONE))
               ? (int)0L
               : (int)1L);
            if (b != 0) {
               this.mc.interactionManager.clickSlot(d.field_7763, c, 0, SlotActionType.QUICK_MOVE, this.mc.player);
               this.to = (int)0L;
               this.nM = (int)0L;
               this.xk = RTPFinderBase.Fh;
               break;
            }
         }
      }
   }

   private void pV() {
      if (this.yC.get() == RTPFinderBase1.ca && (Boolean)this.au.get()) {
         this.mc.getNetworkHandler().sendChatMessage(this.wa.get() + "");
      }
   }

   private void pW() {
      int i = this.mc.player.method_24515().method_10263() >> (int)4L;
      int j = this.mc.player.method_24515().method_10260() >> (int)4L;
      int k = 6;

      for (int h = i - k; h <= i + k; h++) {
         for (int g = j - k; g <= j + k; g++) {
            if (this.mc.world.method_8393(h, g)) {
               WorldChunk d = this.mc.world.method_8497(h, g);
               int e = 0;
               boolean f = (boolean)((int)0L);

               for (BlockEntity c : d.getBlockEntities().values()) {
                  BlockPos a = c.getPos();
                  Block b = this.mc.world.method_8320(a).method_26204();
                  if (((List)this.cH.get()).contains(b)) {
                     f = (boolean)1;
                     break;
                  }

                  if (((List)this.di.get()).contains(b)) {
                     e++;
                  }
               }

               if (f == 0 && e >= (Integer)this.ko.get()) {
                  this.pX();
                  return;
               }
            }
         }
      }
   }

   private void pX() {
      if (!this.wu) {
         this.wu = true;
         int a = this.mc.player.method_24515().method_10263();
         int b = this.mc.player.method_24515().method_10264();
         int c = this.mc.player.method_24515().method_10260();
         String d = this.mc.getCurrentServerEntry() != null ? this.mc.getCurrentServerEntry().address : "Unknown";
         String e = this.mc.player.method_5477().getString();
         Object[] var10002 = new Object[(int)3L];
         var10002[(int)0L] = a;
         var10002[1] = b;
         var10002[2] = c;
         this.info("§a§lBase Found! X: %d Y: %d Z: %d", var10002);
         this.mc
            .world
            .method_8396(
               this.mc.player,
               this.mc.player.method_24515(),
               SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,
               SoundCategory.MASTER,
               ((Double)this.gX.get()).floatValue(),
               1.0F
            );
         if ((Boolean)this.wf.get() && !((String)this.CB.get()).isEmpty()) {
            this.pY(e, d, a, b, c);
         }

         if ((Boolean)this.rM.get()) {
            this.mc.execute(() -> {
               if (this.mc.getNetworkHandler() != null) {
                  this.mc.getNetworkHandler().getConnection().disconnect(Text.literal("Base found - auto disconnect"));
               }
            });
         }

         this.toggle();
      }
   }

   private void pY(String player, String server, int x, int y, int z) {
      Object[] var10001 = new Object[(int)5L];
      var10001[(int)0L] = a;
      var10001[(int)1L] = b;
      var10001[(int)2L] = c;
      var10001[(int)3L] = d;
      var10001[(int)4L] = e;
      String f = String.format(
         "{\n  \"embeds\": [{\n    \"title\": \"\ud83c\udfe0 Base Found!\",\n    \"color\": 65280,\n    \"fields\": [\n      {\"name\": \"Player\", \"value\": \"%s\", \"inline\": true},\n      {\"name\": \"Server\", \"value\": \"%s\", \"inline\": true},\n      {\"name\": \"Coordinates\", \"value\": \"X: %d Y: %d Z: %d\", \"inline\": false}\n    ]\n  }]\n}\n",
         var10001
      );
      Thread.ofVirtual()
         .start(
            () -> {
               try {
                  HttpClient ax = HttpClient.newHttpClient();
                  HttpRequest bx = HttpRequest.newBuilder()
                     .uri(URI.create((String)this.CB.get()))
                     .header("Content-Type", "application/json")
                     .POST(BodyPublishers.ofString(f))
                     .build();
                  ax.send(bx, BodyHandlers.ofString());
               } catch (Exception cx) {
                  cx.printStackTrace();
               }
            }
         );
   }

   private static CallSite qd(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[0] = "#goto ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      qf();
   }

   private static String qe(char[] var0, long var1, int var3) {
      int var4 = (int)1663379904L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void qf() {
      Au[(int)0L] = qe("발ុﵦ".toCharArray(), 73734L, (int)994250786L);
      Au[(int)1L] = qe(
         "㌯\ue5a1\uefd3នⷶ\ue650牂\udf65嬏⮛\ueb39쯹\uee86䕝斴屔\ua7da탑Ǜ\ue8b7ǜ⑿ۢ\u09d6\uf7ae\uf6f1⓿㹹胦㟟ⓜᐣ⮘㎇竼㖂篅췘ῇヱ㡃擈썔﹟黟팟崒翵✐娗젒茛ၖ촜䘘ɓ騕嚉ꛙꦁ閞沋㇋戍٠ၷ䳃푁པ\uf4f5\ue0ef彇㏈㨙ꔣ覾ﰐ\ue119\uf19c\udc4d濪탑찠⇝秜ᑽ䃶狟닺⋽겡ɹ\ud932ꊞ尓\uef3a륚糝탞㭁ܦ⒑\ue086劎퀉윏\ue958푗擞썟초▞팜＂ꠗ⋙顎絟͕⩚降\ue6d9槗㛛ꓜ閔\uf390谓\uf2b1㋩ᛊퟩ\uf8ce\ue3b5䦻ꪕﻟÚ閷\uf8f7襁ם痏岏ퟰ탑雛黬뗞\uf0b3꛷짒趿\udebf鞠\ueffb燾䶬ﮛ틭⪎\udfc2濌\ue7c1⒚窝ﻅ雁廍\uedd1ꇏ嫞\udadc率㶞\uf4ddﾕ뿄ꢐ⊗⃔旝纞䛑ﺖ辒井\uf1de캜\uf087⫞嗋놪枲펊媶㟘鳟䣯Ꟈꏊ髟◪郻궇\ud9df㦁\udc8e龽킔惙\u1aed헜磿ₕ㊐\ue8b5䪯뾾厲課쮞妊溺䚋독䟒⇃ꏔ妋\ue386㢛㚙侘䧘惁烞\ue3df\ueda6竅⯐퓒\u0896苛ꂭ뷅鏗⻚麞鿛ơﻁ췞様겚保觴֧崍箢켚巹冦ᜉ읏䬝数俻菚蔜斃뵜枵ƌ釱쮷ᇜꅽꞶৢ췐鮽ය蜦馁\ue7f5ꮃᤕ"
            .toCharArray(),
         77403L,
         -800891933
      );
      Au[2] = qe("Ά꩕쟣쯶ፑ햑탣黣㽛ፄ".toCharArray(), 9933L, 1144644092);
      Au[3] = qe("⑂Ⳏဢ쁲洉ᴴ廗\uf524쾀⁼ᥠ傤頬\uf851좑왺ꮺᙾ셚ൺ篵Ɲ凵䃶껛ປ聸呷斓\udbfe㞵뢿\uf308뛇ꡃ퓃꺌偻\uec62\u001d鷈］腘䮆暍諁\ud88e嵼\ueb14㺞챟\ue891䁑桇虞漑".toCharArray(), 53841L, (int)68551168L);
      Au[4] = qe("\ue254ۨ폛ࠐ⼡謩鉇험誝抒\ue6ff뽿万鈷⺦锟蔊ꯙᒺ\uf643夶䚿㞟쨰킲얛似ꢺ\uf76d輸".toCharArray(), 66623L, -790186313);
      Au[(int)5L] = qe("噖䇂㔞瘗띌".toCharArray(), 12217L, 1419318541);
      Au[(int)6L] = qe("鎋嚨阙ᕬￋ정\uee02溗≬돨橘闃會礐\uf7d5鈯⪥ཫ昚".toCharArray(), 16532L, (int)-1194542957L);
      Au[7] = qe("\ue415쨨ᣨ솗宖䄤\ue240忂姩掠䑆\ue8c2랡梅琪".toCharArray(), 89828L, (int)356805566L);
      Au[(int)8L] = qe("餾剮❔鐏ΰ".toCharArray(), 1508L, (int)301915477L);
      Au[(int)9L] = qe("誳应근턄ௐ釣ꂣ휍뻄鮠孙\ued54ಿ".toCharArray(), 28998L, (int)-1091826751L);
      Au[10] = qe("㕋Ȕ\ud9cd\uf76bꌋⱚ柭禺ો\uf6cb㐲".toCharArray(), 47739L, (int)-2091803231L);
      Au[(int)11L] = qe("泛쾨㇈鲋\ue092핊ޥ".toCharArray(), 53458L, -1903321404);
      Au[(int)12L] = qe("䕈배뀣㝭캠".toCharArray(), 1024L, (int)456417755L);
      Au[13] = qe("ኢ융ꒃ⓫䪏ᯛ㶋ⓗ橅怐⋰䪊\uf2fe춙燡覨鷸ꁹ\ue76b슘䳾쏙增\ue479鸾琛\uef39固憭㼸ᇱ".toCharArray(), 51279L, (int)-1171070329L);
      Au[14] = qe("䭶벥\ue9aa\ue0a7㺊塎ﮈ螛꒩皛糚敍\uf59d쬮㡛".toCharArray(), 21085L, 1618003918);
      Au[(int)15L] = qe("诡\ue958ઝ얮昩틡瞏蔉뮘엨ᦸ".toCharArray(), 39432L, -1862569237);
      Au[(int)16L] = qe("Sꙛ硷龱䬉⡰敋暀⾭吟쫢癠뿢쥦".toCharArray(), 22746L, 1946302978);
      Au[17] = qe("\ue9f8滛坮⍎\ue93b߂".toCharArray(), 50437L, (int)1050645325L);
      Au[18] = qe("♱ꁎ\ue581륄쪞縪鴳镭\uda24䣠⢘竀螟".toCharArray(), 43091L, (int)-236375026L);
      Au[(int)19L] = qe("\u1bf8셄䤥咠ﮃ\udb1b\ue8f1ⷢ\u2ddfᾝ⃓죔ꦰ霰ḙ꣐磇㩱庞".toCharArray(), 34723L, 1307743871);
      Au[(int)20L] = qe("鹖眿녢䒚쟉⥨鶒仟轾劣仕걋먇臊㫿\udab1䞸倿ㅕ\u05fb臾ꅵ펚傎⺖鿾ɾ⇼뽘뼒峪㘐".toCharArray(), 88208L, -837140129);
      Au[(int)21L] = qe("".toCharArray(), 48345L, (int)-214688195L);
      Au[22] = qe("較锅氞虃霍裞ᬿ汣燖ﰰ⠠잤〕緎⒑\uec51".toCharArray(), 49416L, -380401838);
      Au[(int)23L] = qe("㐝鐀쩤\ued6bⱫ逻\ue532\ue2ea\uf318否࿏\udbde".toCharArray(), 28345L, 1547558491);
      Au[24] = qe("\u0cd2鼬坟㰿쬨\ude6fꔨᵐ晬랚팖㾆".toCharArray(), 61432L, (int)-1724411740L);
      Au[(int)25L] = qe("칂".toCharArray(), 85325L, (int)-95248697L);
      Au[(int)26L] = qe("룛\ue131\uddb7".toCharArray(), 58294L, -1251343608);
      Au[27] = qe("慖焪ԅ靈븸গ".toCharArray(), 89832L, (int)762649965L);
      Au[(int)28L] = qe("듈혠⪀⁂똄ካ\uf430먂츤融鬮ꤦ㬾\ueb7c炪鵛\udff7鎿ᥖശ毭\ue7beᄐ⨑ᨐ刞ꈙᶯ".toCharArray(), 73913L, (int)-2097776599L);
      Au[(int)29L] = qe("ၶ懤ᯑ嚋顅獔蔥K輫\ufb09⬥֚ᅒꪫ㰯蔏曃튃\uefda샶䁓钕궧྅끛⯼㦞덿妥姅⃞溚\ue1c4".toCharArray(), 30500L, (int)-1241243779L);
      Au[(int)30L] = qe("㘀\uffe7⥵쏝程⛪✘".toCharArray(), 56762L, (int)2030309231L);
      Au[(int)31L] = qe("䳩춤Ệ쫐哴".toCharArray(), 20464L, (int)-512350998L);
   }
}
