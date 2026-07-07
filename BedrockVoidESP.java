import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class BedrockVoidESP extends Module {
   private final SettingGroup CI = this.settings.getDefaultGroup();
   private final SettingGroup dt = this.settings.createGroup("Render");
   private final SettingGroup nf = this.settings.createGroup("Performance");
   private final Setting<Integer> Gn = this.CI
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("min-void-size")).description("Minimum number of blocks to consider an area a void."))
                  .defaultValue(2))
               .min((int)1L)
               .sliderMax(50)
               .onChanged(this::fT))
            .build()
      );
   private final Setting<Boolean> wS = this.CI
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("show-esp"))
                  .description("Show the void ESP."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> ax = this.CI
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("show-tracers"))
                  .description("Show tracers to the voids."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Boolean> uE = this.CI
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("chat-feedback"))
                  .description("Announce voids in chat"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> aU = this.CI
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("max-messages-per-minute")).description("Maximum void messages per minute (0 = unlimited)"))
                  .defaultValue((int)10L))
               .min((int)0L)
               .max(60)
               .sliderRange((int)0L, (int)60L)
               .visible(this.uE::get))
            .build()
      );
   private final Setting<SettingColor> FO = this.dt
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("esp-color"))
                  .description("Color of the void ESP."))
               .defaultValue(new SettingColor(240, (int)85L, (int)80L, 128))
               .visible(this.wS::get))
            .build()
      );
   private final Setting<ShapeMode> ap = this.dt
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("shape-mode"))
                     .description("Shape mode of the void ESP."))
                  .defaultValue(ShapeMode.Both))
               .visible(this.wS::get))
            .build()
      );
   private final Setting<SettingColor> EK = this.dt
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("tracer-color"))
                  .description("Color of the void tracers."))
               .defaultValue(new SettingColor((int)255L, 0, 0, (int)255L))
               .visible(this.ax::get))
            .build()
      );
   private final Setting<Boolean> pN = this.nf
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-threading"))
                  .description("Use multi-threading for chunk scanning (better performance)"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> zs = this.nf
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("thread-pool-size")).description("Number of threads to use for scanning")).defaultValue(4))
               .min(1)
               .max(8)
               .sliderRange(1, (int)8L)
               .visible(this.pN::get))
            .build()
      );
   private static final List<Integer> ns = List.of((int)-64L, (int)-63L, (int)-62L, (int)-61L, -60);
   private static final List<Integer> sv = List.of(0, (int)1L, (int)2L, 3, (int)4L);
   private static final List<Integer> se = List.of((int)123L, 124, (int)125L, 126, 127);
   private String gG;
   private final Set<BlockPos> BG = ConcurrentHashMap.newKeySet();
   private ExecutorService DT;
   private long jM = 0L;
   private int qu = (int)0L;
   private static String[] pd = new String[28];

   public BedrockVoidESP() {
      super(StudentAddon3.tq, "bedrock-void-esp", "Finds voids in bedrock layers. Useful for indicating places");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null) {
         this.gG = this.mc.world.method_27983().getValue().toString();
         if ((Boolean)this.pN.get()) {
            this.DT = Executors.newFixedThreadPool((Integer)this.zs.get());
         }

         this.BG.clear();
         this.jM = 0L;
         this.qu = 0;

         for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
            if (b instanceof WorldChunk a) {
               if ((Boolean)this.pN.get() && this.DT != null && !this.DT.isShutdown()) {
                  this.DT.submit(() -> this.fN(a));
               } else {
                  this.fN(a);
               }
            }
         }
      }
   }

   public void onDeactivate() {
      if (this.DT != null && !this.DT.isShutdown()) {
         this.DT.shutdownNow();
         this.DT = null;
      }

      this.BG.clear();
   }

   @EventHandler
   private void fK(ChunkDataEvent event) {
      if (b.chunk() instanceof WorldChunk a) {
         if ((Boolean)this.pN.get() && this.DT != null && !this.DT.isShutdown()) {
            this.DT.submit(() -> this.fN(a));
         } else {
            this.fN(a);
         }
      }
   }

   @EventHandler
   private void fL(BlockUpdateEvent event) {
      BlockPos c = b.pos;
      BlockState d = b.newState;
      List<Integer> e = this.fO();
      if (e.contains(c.method_10264())) {
         ChunkPos f = new ChunkPos(c);
         Chunk g = this.mc.world.method_8497(f.x, f.z);
         if (g instanceof WorldChunk a) {
            if ((Boolean)this.pN.get() && this.DT != null && !this.DT.isShutdown()) {
               this.DT.submit(() -> this.fN(a));
            } else {
               this.fN(a);
            }
         }
      }
   }

   @EventHandler
   private void fM(Receive event) {
      if (c.packet instanceof UnloadChunkS2CPacket b) {
         ChunkPos a = b.pos();
         this.BG.removeIf(bx -> new ChunkPos(bx).equals(a));
      }
   }

   private void fN(WorldChunk chunk) {
      if (this.mc.world != null && a != null) {
         ChunkPos b = a.method_12004();
         this.BG.removeIf(bx -> new ChunkPos(bx).equals(b));
         List<Integer> c = this.fO();
         if (!c.isEmpty()) {
            this.fP(a, c);
         }
      }
   }

   private List<Integer> fO() {
      return switch (this.gG) {
         case "minecraft:overworld" -> ns;
         case "minecraft:the_nether" -> {
            List<Integer> a = new ArrayList<>();
            a.addAll(sv);
            a.addAll(se);
            yield a;
         }
         default -> Collections.emptyList();
      };
   }

   private void fP(WorldChunk chunk, List<Integer> yLevels) {
      ChunkPos i = g.method_12004();
      int j = i.getStartX();
      int k = i.getStartZ();
      Set<BlockPos> l = new HashSet<>();

      for (int f : h) {
         for (int e = (int)0L; e < 16; e++) {
            for (int d = 0; d < 16; d++) {
               BlockPos b = new BlockPos(j + e, f, k + d);
               if (!l.contains(b) && !fU(this.fS(b))) {
                  List<BlockPos> c = this.fQ(b, h, l);
                  if (c.size() >= (Integer)this.Gn.get() && this.fR(c)) {
                     this.BG.addAll(c);
                     if (!c.isEmpty()) {
                        BlockPos a = c.get(0);
                        this.fV(c.size() + a.method_23854());
                     }
                  }
               }
            }
         }
      }
   }

   private List<BlockPos> fQ(BlockPos start, List<Integer> yLevels, Set<BlockPos> processed) {
      List<BlockPos> g = new ArrayList<>();
      Queue<BlockPos> h = new LinkedList<>();
      h.offer(d);

      while (!h.isEmpty() && g.size() < (int)200L) {
         BlockPos c = h.poll();
         if (!f.contains(c) && !fU(this.fS(c)) && e.contains(c.method_10264())) {
            f.add(c);
            g.add(c);

            for (Direction b : Direction.values()) {
               BlockPos a = c.offset(b);
               if (!f.contains(a)) {
                  h.offer(a);
               }
            }
         }
      }

      return g;
   }

   private boolean fR(List<BlockPos> group) {
      for (BlockPos c : d) {
         Direction[] var4 = Direction.values();
         int var5 = var4.length;

         for (int var6 = (int)0L; var6 < var5; var6++) {
            Direction b = var4[var6];
            BlockPos a = c.offset(b);
            if (!d.contains(a) && !fU(this.fS(a))) {
               return false;
            }
         }
      }

      return (boolean)((int)1L);
   }

   private BlockState fS(BlockPos pos) {
      return this.mc.world == null ? Blocks.BEDROCK.getDefaultState() : this.mc.world.method_8320(a);
   }

   private void fT(Integer value) {
      if (this.isActive() && this.mc.world != null) {
         this.BG.clear();

         for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
            if (b instanceof WorldChunk a) {
               if ((Boolean)this.pN.get() && this.DT != null && !this.DT.isShutdown()) {
                  this.DT.submit(() -> this.fN(a));
               } else {
                  this.fN(a);
               }
            }
         }
      }
   }

   private static boolean fU(BlockState state) {
      return (boolean)(a.method_26204() == Blocks.BEDROCK ? (int)1L : false);
   }

   private void fV(String message) {
      if ((Boolean)this.uE.get()) {
         long b = System.currentTimeMillis();
         long c = b / 60000L;
         if (c != this.jM) {
            this.jM = c;
            this.qu = (int)0L;
         }

         int d = (Integer)this.aU.get();
         if (d == 0 || this.qu < d) {
            this.info(a, new Object[(int)0L]);
            this.qu += (int)1L;
         }
      }
   }

   @EventHandler
   private void fW(Render3DEvent event) {
      if ((Boolean)this.wS.get()) {
         Color b = (Color)this.FO.get();

         for (BlockPos a : this.BG) {
            g.renderer.box(a, b, b, (ShapeMode)this.ap.get(), (int)0L);
         }
      }

      if ((Boolean)this.ax.get()) {
         Color e = (Color)this.EK.get();
         Vec3d f = this.mc.gameRenderer.getCamera().method_71156();

         for (BlockPos d : this.BG) {
            Vec3d c = Vec3d.ofCenter(d);
            g.renderer.line(f.x, f.y, f.z, c.x, c.y, c.z, e);
         }
      }
   }

   static {
      gf();
   }

   private static CallSite gd(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "§5[§dBedrockVoidESP§5] §bVoid found§5: §b";
      var10004[(int)1L] = " blocks at ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static String ge(char[] var0, long var1, int var3) {
      int var4 = (int)-1178053389L ^ var3;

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

   private static void gf() {
      pd[(int)0L] = ge("쵤ꋖ⿈㇂魕♷⊮\ueb91空꒓퐠赙♩鹝ᔸ穀Ԍ㒝끾".toCharArray(), 22969L, (int)1480588923L);
      pd[1] = ge("蟪绌ꩽ飒੯唿즯Ｉ梌╁ꫫࡇ䔋기ჰ毚⦄\uf61dҶⅡ".toCharArray(), 94303L, (int)-1591136381L);
      pd[(int)2L] = ge("辌䆶鉎鄍潻굶雄㣲鍎줔匃펛窱\u0df8中娟".toCharArray(), 91309L, (int)1681022674L);
      pd[3] = ge("珺郱핳싸猹彏펢귴鬧캃詡펩".toCharArray(), 58143L, (int)1635136518L);
      pd[(int)4L] = ge("僅ᾏ繣\udafd\ue9ea異⦃ᜋ傖都襯\uf11aȸ붦ñⱨ".toCharArray(), 38373L, 1813338208);
      pd[(int)5L] = ge("賽\ueedcⷔࠞႪ낐ꎷ닣䪅듘羓籕䦩".toCharArray(), 92380L, (int)-1721809789L);
      pd[(int)6L] = ge("\ue4c9\uef3b⑵큪軥\uf433ﱓ鋏퀕ザ瀃턲卽\ue134ﴔ쑺".toCharArray(), 30623L, (int)-1110596463L);
      pd[(int)7L] = ge("祚ꉒ癎\uf1c8倄䆧༙ꑡ긘뷝ᝓ蒪檞ꨩੀ쁆ᚲୗᅺ\ud80c婌绱".toCharArray(), 72639L, (int)1988920061L);
      pd[8] = ge("뽂ⶬ㩪씉懑䷍\udacf㳀锜狩\u19cf\ue393\ud99eꥪ䩎뤻蚏ꌹ睦⑰獜\uef40㹍\udd32揞\ueb1fዐɉܞ\ue0ce撽뫞娄ᰃ棋笝᪓".toCharArray(), 10379L, -855761812);
      pd[9] = ge("\ue5cd隧ᅗ繧⭱괡韋蕚痜્珏ㄨ绷".toCharArray(), 66254L, -1278379703);
      pd[(int)10L] = ge("ᕔ➌梁砚駩턈\uee8b㮯埀넊㫒曍含蠍㝯᪐鬒氻\ueff9쐛䥓㍖粴탤씚戩飕曟䤽ㅰⰱ䁌⺑晍츇硕빆ɞ溙䩇钍䏟哟\ue95e酌\uf2dc锞喙ꦙ끘՟ꏙ".toCharArray(), 83233L, -423084573);
      pd[(int)11L] = ge("\ue065⯷穽訠䖼蒉䃦丢㺙\uf14f〱鷦㘨庽鯻ꇜ\ued81헹".toCharArray(), 27622L, -1168768079);
      pd[(int)12L] = ge("鍇ㇰ꩒ﱢ픱ꍘ넅滴뼜鏞㥫㡈큐憭ᗫ⫍ᛰ\uec94풓歱ⶠ팁쓓".toCharArray(), 56834L, (int)-204740099L);
      pd[(int)13L] = ge("ꝩᴼ滑㓣ꃉ\uf7f5".toCharArray(), 55289L, (int)-477623663L);
      pd[(int)14L] = ge(
         "뿍㇔\ueefb万৹쎊\uda82ﺻ弆鴠后☃暞\ued28켯\udd7b潹酹ε⧛㻒핺\ufe6c藟濟\uf653杫킱ꑷ톝迍ᵼ耖撗禐娎솊ﻂ∎ḏ\ueb0d\ud858䃎럟羉姍ｎ俟鐚ッ籐꿐嶆羐⠗\uf719䖜죘뵗".toCharArray(), 96712L, 867246138
      );
      pd[15] = ge(
         "됖檤탘㟻ᅷ硗隸괈⠕\ue6ff\ueb69娋蚖똓\uf76e䎽\u1975皕ᝀ䒴\ueaf4臨\uee96寻頹縀\ue63b復∬堳\u20fe쳊刄틀皌쬎嬈\uee17䏘Ꮠ㱚奙㭗㦅簘Նኍᛎ吃桘ﯔ\u0cd4혟넅\uaa5a\uebd6\udc9f뱞벍".toCharArray(),
         70920L,
         (int)-511211284L
      );
      pd[16] = ge("頚턐⚘텕扩௷\uf0c3숾\ud904\ue7fa휪".toCharArray(), 85165L, 455996406);
      pd[(int)17L] = ge("搠稜ℚ줦\ue355卸묪ꅠ䆘".toCharArray(), 20369L, (int)509679159L);
      pd[(int)18L] = ge("厔뀤\ueca7瓸芜\uf617菐緙裮ﹽٓ薎収⎹훱䓖⠒\uf2d3耏쇅㭷\ue654⌒ޥ\uf349漕".toCharArray(), 29767L, (int)-2018798117L);
      pd[19] = ge("鰼㴰䅮엶㵡\u0e00\ue6e2▏ｎర᭳\ue6cf،鉲ᙻ캌䃫畖翵神矯䯵ᮯ쒺\ud9cc\ued3f㚗\ue392魒\uf668琫텚\udf96\ue0cf뻏햏梙荅褚͉穂\u0896❇얂厚초䁋䎆".toCharArray(), 74777L, (int)1391915283L);
      pd[(int)20L] = ge("謫瑍\ue005톐玩䆠㗽줧".toCharArray(), 16052L, -521073389);
      pd[21] = ge("퉷뻩쑟덋㘈殚ꪣ鈰몽겘".toCharArray(), 79478L, 2008328662);
      pd[(int)22L] = ge("ക\uf4b3頍\uf8a0ⲳ\u2fdb쿭ֶ娭ᣪ桽淨".toCharArray(), 27531L, 715792662);
      pd[23] = ge("茸\ude13\uee61映\uf614ꚩ噄\uef8e䕹뇎\uef7c졬ꚼ捹듀\ue8cf뛦皻뿚鍗\uddca꾒\uf816頓择\ue593".toCharArray(), 24107L, (int)802287075L);
      pd[24] = ge("掹ꞓ薬⒴찂꺱강屪䷸듿䔡Ƕ莛ώ\ue1ae架Ͳ彟譽暓ɶ薁".toCharArray(), 55072L, -983433658);
      pd[(int)25L] = ge("㞎ట霗⃓\ud823ⶥ堫\uea88洼┾ޫ굔\uf77a经徺ሷ펑\ue95fⳀ䲸䙽顑밿찺\uea89婉鱑".toCharArray(), 90073L, 2068587799);
      pd[(int)26L] = ge("\ue7a0麛ꕞᒌ톌紶\u07bd性鑊宝뻪".toCharArray(), 26364L, (int)1148770168L);
      pd[(int)27L] = ge("ꋳ玤齃⺀◀䇏迊䕃钼띄ᤌ\ue584\ude38财躖湫癱肆롂\ue91c\ud903疈\udfd7૰\uf89e馯싕㚶ꕸ尿䀘쥰溟镟ゞ狔ΐ愕ᬆ⾐켘".toCharArray(), 20221L, -226878356);
   }
}
