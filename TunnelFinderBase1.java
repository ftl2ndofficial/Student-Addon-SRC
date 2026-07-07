import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;

public class TunnelFinderBase1 extends Module {
   private final SettingGroup tS = this.settings.getDefaultGroup();
   private final SettingGroup Gc = this.settings.createGroup("Webhook");
   private final SettingGroup uX = this.settings.createGroup("Sound");
   private final Setting<Integer> mZ = this.tS
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("target-y")).description("Y level gửi #goto")).defaultValue(-60))
            .min(-64)
            .sliderMin((int)-64L)
            .sliderMax((int)320L)
            .build()
      );
   private final Setting<Integer> li = this.tS
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("container-limit")).description("Số container tối thiểu để coi là base")).defaultValue(10))
            .min((int)1L)
            .sliderMax(100)
            .build()
      );
   private final Setting<List<Block>> cR;
   private final Setting<List<Block>> ru;
   private final Setting<Integer> F;
   private final Setting<Boolean> cs;
   private final Setting<String> ag;
   private final Setting<Boolean> xE;
   private final Setting<Double> yq;
   private TunnelFinderBase lb;
   private boolean tG;
   private int pq;
   private static String[] Fr = new String[(int)29L];

   public TunnelFinderBase1() {
      super(StudentAddon3.tq, "TunnelFinderBase", "Goto Y level, tunnel, and find base.");
      SettingGroup var10001 = this.tS;
      meteordevelopment.meteorclient.settings.BlockListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
         .name("target-blocks");
      Block[] var10003 = new Block[(int)3L];
      var10003[(int)0L] = Blocks.CHEST;
      var10003[1] = Blocks.BARREL;
      var10003[(int)2L] = Blocks.SHULKER_BOX;
      this.cR = var10001.add(var10002.defaultValue(var10003).build());
      var10001 = this.tS;
      var10002 = (meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
            .name("ignore-blocks"))
         .description("Bỏ qua chunk nếu chứa các block này (VD: Trial Chamber).");
      var10003 = new Block[2];
      var10003[(int)0L] = Blocks.TRIAL_SPAWNER;
      var10003[(int)1L] = Blocks.VAULT;
      this.ru = var10001.add(var10002.defaultValue(var10003).build());
      this.F = this.tS
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("scan-radius")).description("Bán kính chunk scan tìm base")).defaultValue(6))
               .min(1)
               .sliderMax(20)
               .build()
         );
      this.cs = this.Gc
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-webhook"))
                  .defaultValue(true))
               .build()
         );
      this.ag = this.Gc
         .add(
            ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                        .name("webhook-url"))
                     .description("Discord Webhook URL"))
                  .defaultValue(""))
               .build()
         );
      this.xE = this.Gc
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("disconnect-on-found"))
                     .description("Tự out game khi phát hiện base"))
                  .defaultValue(true))
               .build()
         );
      this.yq = this.uX
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder().name("volume"))
               .defaultValue(1.0)
               .min(0.0)
               .max(5.0)
               .build()
         );
      this.lb = TunnelFinderBase.aC;
      this.tG = false;
      this.pq = (int)0L;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         this.tG = (boolean)((int)0L);
         this.pq = (int)0L;
         this.lb = TunnelFinderBase.aC;
         this.mc.getNetworkHandler().sendChatMessage(this.mZ.get() + "");
         this.lb = TunnelFinderBase.gW;
      }
   }

   public void onDeactivate() {
      this.mc.getNetworkHandler().sendChatMessage("#stop");
   }

   @EventHandler
   private void xa(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (!this.tG) {
            switch (this.lb) {
               case gW:
                  int a = this.mc.player.method_24515().method_10264();
                  if (a <= (Integer)this.mZ.get() + (int)2L) {
                     this.mc.getNetworkHandler().sendChatMessage("#tunnel");
                     this.pq = (int)0L;
                     this.lb = TunnelFinderBase.vk;
                  }

                  this.pq += (int)1L;
                  if (this.pq >= (int)600L) {
                     this.pq = 0;
                     this.mc.getNetworkHandler().sendChatMessage(this.mZ.get() + "");
                  }
                  break;
               case vk:
                  this.pq++;
                  if (this.pq >= (int)20L) {
                     this.pq = 0;
                     this.lb = TunnelFinderBase.dX;
                  }
                  break;
               case dX:
                  this.xb();
            }
         }
      }
   }

   private void xb() {
      int i = this.mc.player.method_24515().method_10263() >> (int)4L;
      int j = this.mc.player.method_24515().method_10260() >> (int)4L;
      int k = (int)6L;

      for (int h = i - k; h <= i + k; h++) {
         for (int g = j - k; g <= j + k; g++) {
            if (this.mc.world.method_8393(h, g)) {
               WorldChunk d = this.mc.world.method_8497(h, g);
               int e = (int)0L;
               boolean f = false;

               for (BlockEntity c : d.getBlockEntities().values()) {
                  BlockPos a = c.getPos();
                  Block b = this.mc.world.method_8320(a).method_26204();
                  if (((List)this.ru.get()).contains(b)) {
                     f = true;
                     break;
                  }

                  if (((List)this.cR.get()).contains(b)) {
                     e++;
                  }
               }

               if (!f && e >= (Integer)this.li.get()) {
                  this.xc();
                  return;
               }
            }
         }
      }
   }

   private void xc() {
      if (!this.tG) {
         this.tG = (boolean)((int)1L);
         int a = this.mc.player.method_24515().method_10263();
         int b = this.mc.player.method_24515().method_10264();
         int c = this.mc.player.method_24515().method_10260();
         String d = this.mc.getCurrentServerEntry() != null ? this.mc.getCurrentServerEntry().address : "Unknown";
         String e = this.mc.player.method_5477().getString();
         Object[] var10002 = new Object[(int)3L];
         var10002[(int)0L] = a;
         var10002[(int)1L] = b;
         var10002[(int)2L] = c;
         this.info("§a§lBase Found! X: %d Y: %d Z: %d", var10002);
         this.mc.getNetworkHandler().sendChatMessage("#stop");
         this.mc
            .world
            .method_8396(
               this.mc.player,
               this.mc.player.method_24515(),
               SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,
               SoundCategory.MASTER,
               ((Double)this.yq.get()).floatValue(),
               1.0F
            );
         if ((Boolean)this.cs.get() && !((String)this.ag.get()).isEmpty()) {
            this.xd(e, d, a, b, c);
         }

         if ((Boolean)this.xE.get()) {
            this.mc.execute(() -> {
               if (this.mc.getNetworkHandler() != null) {
                  this.mc.getNetworkHandler().getConnection().disconnect(Text.literal("Base found - auto disconnect"));
               }
            });
         }

         this.toggle();
      }
   }

   private void xd(String player, String server, int x, int y, int z) {
      Object[] var10001 = new Object[(int)5L];
      var10001[0] = a;
      var10001[(int)1L] = b;
      var10001[2] = c;
      var10001[3] = d;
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
                     .uri(URI.create((String)this.ag.get()))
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

   private static CallSite xg(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"#goto "};
   }

   private static CallSite xh(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[0] = "#goto ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      xj();
   }

   private static String xi(char[] var0, long var1, int var3) {
      int var4 = (int)691381767L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void xj() {
      Fr[(int)0L] = xi("\uf2d1\ud81a楨襛픰뚉싺\ue262튙뻐\u0ade㵺".toCharArray(), 46570L, -2018621761);
      Fr[1] = xi("틑\ue351쵆ᵫ㣭⬎濇蝣쀅\udeb6蜄Ố㋖৾작浡".toCharArray(), 95976L, (int)-2130553307L);
      Fr[(int)2L] = xi("堌城鋦貄\uf6e4".toCharArray(), 80177L, 811686601);
      Fr[(int)3L] = xi("⢻풞睼婗ᮡӷ".toCharArray(), 61213L, -625910968);
      Fr[4] = xi("ᣣ똇똁ੑ䙋\uec40游".toCharArray(), 40930L, -882504455);
      Fr[(int)5L] = xi("ᕊＸ\u17ec\ued93Ӿᐄ᷅͒䒜咛㩥ﴞଠ㖹嚏蜟\uf724\ue147灳枒\ue772㪝㷎땍洚攞籺\ud85f焤\udbc5돟⟺ⶄ".toCharArray(), 69841L, (int)-760138533L);
      Fr[(int)6L] = xi("ஷ솆苢꠹\udf5a".toCharArray(), 39499L, (int)-1518527116L);
      Fr[7] = xi("䐟\uedee鮠܃䢦\ud7acᱸ咚ᾩ眄ূ\u05f6\ue861ᯖ൪".toCharArray(), 88108L, 906585917);
      Fr[(int)8L] = xi("ॉ뫈\ue1e4辯뙣麸뼕".toCharArray(), 48370L, -782600451);
      Fr[9] = xi("籿㑄ⅱ寘㾹ጁ衣齾".toCharArray(), 6279L, (int)-482603893L);
      Fr[(int)10L] = xi("\ue162䪀拹✗ཟ堺鋙閯寎쪼防걾\uf1f0ຖ⇯ꤜ髷\ue572ᤜᔷ㎈民瑚帷爚臼炭멾".toCharArray(), 97213L, -163446432);
      Fr[(int)11L] = xi("ｄ哯➓\uf1cd㡲܀总礘徟䶙ᘲ擔鼳ޤ".toCharArray(), 50459L, 673458389);
      Fr[12] = xi("橺鍜㜳쟈\uf739쓫鲋캶㻃떗賞븹蹜뚻樮䡖郰皍ɺ볚︕だᒖ\uaa4e묟蚹\udf19좐\ue1b7\u0fbd፲俿ੂ\ue547\ueac6節ꖑ".toCharArray(), 99783L, -1005666199);
      Fr[13] = xi("ℐ騀\ue2de\ue9acṸ踋冞\ud9e8✸\ue986ᖻ\ud80bꌖ\uf4e5ܷ髏ퟠͱ⭳턯颴䵵눗빘륖ꬹ\ueedc鍞멯ꄘ".toCharArray(), 21390L, -330448838);
      Fr[(int)14L] = xi("釖৸短䅴᮲\u1a9f\udca2䷇避耺㿈샇禂\uea22鲵漏픬泫늚".toCharArray(), 32878L, (int)-716399163L);
      Fr[15] = xi("멻꠪ꭆꛘ絍큔軖鏃쀽㵿㞏拧⟠뎝㝊䡺ᆖ삹\udb3f뭛ᱰ⬟륿\ue831뵹뷟ꜜ瘒篒ǻ꼞㫝嫜∜睋䐍".toCharArray(), 10274L, (int)-1925448662L);
      Fr[(int)16L] = xi(
         "\ue7f8\uf02e\ue092쀲ᕈ삄쮞ዄ趰㏈\ueb20뜰反袁⤡◊ᔵ\ue496\ue49eⷶꔕ\uf4b5鴽㕞⤾꿝\ue478鋷恒͜퉵\uf35f鬖ு끃䦛췍祣꒪駅瘈ꣿ濌\udf52뷍︁觞⍼馐曚ﮗ\uf21d高잍殟庑".toCharArray(),
         97658L,
         (int)-330547869L
      );
      Fr[(int)17L] = xi("\u1756䟲䁦줂꣩ꥀ".toCharArray(), 75496L, -2119621266);
      Fr[(int)18L] = xi("왹쑲쀙᜔䲹꽹썱嵲熝᧟⩒袴쮒歐錙뼀\ua48d彛ꜗ".toCharArray(), 81951L, (int)1005467813L);
      Fr[19] = xi("".toCharArray(), 2657L, 769279955);
      Fr[20] = xi("쬼찬ꍬ╹\u0a3b\uec4b聁ﻶ르빯ಊ\udd59\uedeeᗜ컌\ue3aa".toCharArray(), 7749L, (int)972956792L);
      Fr[21] = xi("凳ｾ䍬\uf78cէ䵸ᐣ\udf15榑\ue516\ue2cd疀쟾".toCharArray(), 378L, (int)-945129869L);
      Fr[(int)22L] = xi("魄腮樔坤ꦱ\uda79놛譅⒠䡆搽變葟".toCharArray(), 77600L, 165668846);
      Fr[23] = xi("騄㸉\uea76\ued2eꤰ엢旊咧み塀뢆ꀫટ힚!開\ue47f".toCharArray(), 84165L, 686555231);
      Fr[(int)24L] = xi("\uf279循쯳\ueef5쑑꺷ꐆ쳻駥铈桸".toCharArray(), 45479L, 1661939146);
      Fr[(int)25L] = xi("ᒋ폪煬炃⢓㈈ڍ錒냌㢏䌶".toCharArray(), 89766L, (int)816621854L);
      Fr[26] = xi("篫펖㔼ሆ泜鍁ꌩ廂擢嗿⎊➆踼嚜\ue9bb\uee6b\udcbb靟햶玖緯Ŵ䏸॑膲颾\ufadd惏".toCharArray(), 54475L, (int)-207502259L);
      Fr[(int)27L] = xi("姛୷ꚓꩍ仩葸Ꙫ".toCharArray(), 60404L, 1418869974);
      Fr[28] = xi(
         "逡҇\uf67e\uec8bꝦ\ud800\ud8b3ᯥ㡜\uf2adฉ\uf2bd뱖캍뀥⦔妻뢓떖\ue233ᮽ˽쭂\uee1eᙬ㧓\ue5fb碽⥇Ꮭᢜ娣ꕘ槝\ueaa4\u001e憇퀂⡖ᗩ㛖꾎\uf110㋋ℍⰍ쌂肵辘⣗쥞嬟ﵞ䑖䵙ᙓ᭖\ue34dӜ暁梜힋蠋垍䷙\u31e5쵢콡≤ꁅ彾\ue9e7\uee5b夯\ue593\u0c3a鸀욉䀍䧍䣋졓梭飙퍽㩿\ue7d6룗勸쟟䮥뙽붓\udf9c⦓㠺囚็Ꝇঢ়뮤嘋銗괖├崉磜㥃\udc4c\uec4d\uab18༞芔\ue282긛ᩝ\ue946呕\uf554쓚\u1c8a\uf25d탒䫛䣞ᤔ␐娓䒈\ue6bb탫\ued89廾㓅鲪௵\uf3cc톬鞇늳\ue6e6첍쏞寏ʑ\uda93\uec96姨첿璱鋗莚㓽ꆝᾤ粿\uf3df꾮勛ꃭ뛎놘▔\ueddd\ud9d8㣇\ud8d4柙忘覗鲋痊뒎⚕\u098e릝⚝\u0d84\uf3dc횓秜䪗ퟟ\uf7d1竕他䂐㋞钞\udf87璞㫋잓玠꒫\ue396㫨ᓯ᯾俧⟙\ue9e9ꗚ糿ẗ쳏ﮐᮎ\uf19c\uf296賔\uece9㗽\uf1fd蚵蚘殷튍຺쒶\ue393\uef9c\udf8aʺ䪋۟꿊域忖窑誗ᖃ\udd8c\uf89e拜\u0bd5烌্邶滅ࣘ蓒ಚ懟ᖥ嫏꿖\ue5da쒝\u1adf\uf0a4竁ᓜ臘撚엝蟍䇵憬\ued42씪焉톷㯩Ŝ毫｀ο紊俌儒⦜巔쟎熼괳鶽뗿椖脪ጒ斟螾돢謠毷쯃ꤕ"
            .toCharArray(),
         99254L,
         439526261
      );
   }
}
