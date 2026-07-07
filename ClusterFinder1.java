import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class ClusterFinder1 extends Module {
   private final SettingGroup zW = this.settings.createGroup("General");
   private final SettingGroup ii = this.settings.createGroup("Visual");
   private final SettingGroup et = this.settings.createGroup("Notifications");
   private final SettingGroup lv = this.settings.createGroup("Threading");
   private final Setting<Boolean> cn = this.zW
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("chat-feedback")).description("Announce amethyst findings in chat"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> Aj = this.zW
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("use-min-cluster-mode"))
                  .description("Flag chunk by minimum cluster count instead of all budding fully grown"))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Integer> y = this.zW
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("min-cluster-count"))
                     .description("Minimum number of fully-grown clusters in a chunk to flag it"))
                  .defaultValue(10))
               .min(1)
               .max((int)100L)
               .sliderRange(1, (int)100L)
               .visible(this.Aj::get))
            .build()
      );
   private final Setting<SettingColor> pp = this.ii
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("esp-color"))
               .description("Color for ESP boxes around individual blocks"))
            .defaultValue(new SettingColor(147, 0, (int)211L, (int)100L))
            .build()
      );
   private final Setting<ShapeMode> bx = this.ii
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("shape-mode"))
                  .description("ESP box render mode"))
               .defaultValue(ShapeMode.Both))
            .build()
      );
   private final Setting<Boolean> AO = this.ii
      .add(((Builder)((Builder)((Builder)new Builder().name("tracers")).description("Draw tracers to amethyst blocks")).defaultValue(false)).build());
   private final Setting<SettingColor> w = this.ii
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("tracer-color"))
                  .description("Tracer line color"))
               .defaultValue(new SettingColor((int)147L, (int)0L, 211, (int)200L))
               .visible(this.AO::get))
            .build()
      );
   private final Setting<Boolean> ah = this.ii
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("chunk-overlay")).description("Highlight chunks that contain amethyst blocks")).defaultValue(true))
            .build()
      );
   private final Setting<SettingColor> ai = this.ii
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("chunk-color"))
                  .description("Color for chunk highlight overlay"))
               .defaultValue(new SettingColor(180, (int)50L, (int)230L, (int)40L))
               .visible(this.ah::get))
            .build()
      );
   private final Setting<ShapeMode> sW = this.ii
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("chunk-shape-mode"))
                     .description("Render mode for chunk overlay"))
                  .defaultValue(ShapeMode.Both))
               .visible(this.ah::get))
            .build()
      );
   private final Setting<Integer> sF = this.ii
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("chunk-render-y"))
                     .description("Y level at which to render the chunk overlay plane"))
                  .defaultValue((int)64L))
               .min((int)-64L)
               .max(320)
               .sliderRange(-64, (int)320L)
               .visible(this.ah::get))
            .build()
      );
   private final Setting<Boolean> wD = this.et
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("show-toast")).description("Show a toast notification when a cluster-rich chunk is found"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> aT = this.et
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("play-sound")).description("Play a sound when a cluster-rich chunk is found"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> gw = this.lv
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("enable-threading")).description("Use multi-threading for chunk scanning"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> B = this.lv
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("thread-pool-size"))
                     .description("Number of threads for scanning"))
                  .defaultValue((int)2L))
               .min((int)1L)
               .max((int)8L)
               .sliderRange(1, 8)
               .visible(this.gw::get))
            .build()
      );
   private final Setting<Boolean> gq = this.lv
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("limit-chat-spam")).description("Reduce chat spam when threading is active"))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .visible(this.gw::get))
            .build()
      );
   private final Set<BlockPos> jP = ConcurrentHashMap.newKeySet();
   private final Set<BlockPos> uS = ConcurrentHashMap.newKeySet();
   private final Set<ChunkPos> kD = ConcurrentHashMap.newKeySet();
   private final Set<ChunkPos> qd = ConcurrentHashMap.newKeySet();
   private ExecutorService fL;
   private volatile boolean yn = (boolean)((int)0L);
   private static String[] ir = new String[(int)47L];

   public ClusterFinder1() {
      super(StudentAddon3.tq, "cluster-finder", "ESP for amethyst clusters and buds with toast, sound, tracers, and threading.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.yn = true;
         this.jP.clear();
         this.uS.clear();
         this.kD.clear();
         this.qd.clear();
         if ((Boolean)this.gw.get()) {
            this.fL = Executors.newFixedThreadPool((Integer)this.B.get());
         }

         for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
            if (b instanceof WorldChunk a) {
               this.hG(a);
            }
         }
      }
   }

   public void onDeactivate() {
      this.yn = (boolean)((int)0L);
      this.hF();
      this.jP.clear();
      this.uS.clear();
      this.kD.clear();
      this.qd.clear();
   }

   private void hF() {
      if (this.fL != null && !this.fL.isShutdown()) {
         this.fL.shutdownNow();
         this.fL = null;
      }
   }

   private void hG(WorldChunk chunk) {
      if ((Boolean)this.gw.get() && this.fL != null && !this.fL.isShutdown()) {
         this.fL.submit(() -> this.hK(a));
      } else {
         this.hK(a);
      }
   }

   @EventHandler
   private void hH(ChunkDataEvent event) {
      this.hG(a.chunk());
   }

   @EventHandler
   private void hI(BlockUpdateEvent event) {
      BlockPos b = a.pos;
      BlockState c = a.newState;
      Runnable d = () -> {
         if (this.hL(c, b)) {
            boolean ax = this.jP.add(b);
            if (ax && (Boolean)this.cn.get() && (!(Boolean)this.gw.get() || !(Boolean)this.gq.get())) {
               this.info(this.hN(c) + b.method_23854(), new Object[0]);
            }
         } else {
            this.jP.remove(b);
         }
      };
      if ((Boolean)this.gw.get() && this.fL != null && !this.fL.isShutdown()) {
         this.fL.submit(d);
      } else {
         d.run();
      }
   }

   @EventHandler
   private void hJ(Render3DEvent event) {
      if (this.mc.player != null) {
         Map<ChunkPos, List<BlockPos>> q = new HashMap<>();

         for (BlockPos a : this.uS) {
            q.computeIfAbsent(new ChunkPos(a), ax -> new ArrayList<>()).add(a);
         }

         for (Entry<ChunkPos, List<BlockPos>> f : q.entrySet()) {
            long d = f.getValue().stream().filter(this::hM).count();
            boolean e = (boolean)(this.Aj.get()
               ? (d >= ((Integer)this.y.get()).intValue() ? 1 : 0)
               : (f.getValue().stream().allMatch(this::hM) && !f.getValue().isEmpty() ? (int)1L : (int)0L));
            if (e != 0) {
               boolean c = this.kD.add(f.getKey());
               if (c && this.qd.add(f.getKey())) {
                  ChunkPos b = f.getKey();
                  if ((Boolean)this.wD.get()) {
                     this.mc
                        .getToastManager()
                        .add(new ClusterFinder(new ItemStack(Items.AMETHYST_SHARD), Text.literal("Ready to Harvest!"), Text.literal("" + b.x + b.z + d)));
                  }

                  if ((Boolean)this.aT.get()) {
                     this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK, 1.5F));
                  }
               }
            }
         }

         Vec3d r = this.mc.player.method_30950(p.tickDelta);
         Color s = new Color((Color)this.pp.get());
         Color t = new Color((Color)this.pp.get());
         Color u = new Color((Color)this.w.get());

         for (BlockPos k : this.jP) {
            if (this.kD.contains(new ChunkPos(k))) {
               p.renderer.box(k, s, t, (ShapeMode)this.bx.get(), 0);
               if ((Boolean)this.AO.get()) {
                  Vec3d i = Vec3d.ofCenter(k);
                  Vec3d h;
                  if (this.mc.options.getPerspective().isFirstPerson()) {
                     Vec3d g = this.mc.player.method_5720();
                     h = new Vec3d(r.x + g.x * 0.5, r.y + this.mc.player.method_18381(this.mc.player.method_18376()) + g.y * 0.5, r.z + g.z * 0.5);
                  } else {
                     h = new Vec3d(r.x, r.y + this.mc.player.method_18381(this.mc.player.method_18376()), r.z);
                  }

                  p.renderer.line(h.x, h.y, h.z, i.x, i.y, i.z, u);
               }
            }
         }

         if ((Boolean)this.ah.get()) {
            Color n = new Color((Color)this.ai.get());
            double o = ((Integer)this.sF.get()).intValue();

            for (ChunkPos m : this.kD) {
               boolean l = this.jP.stream().anyMatch(b -> new ChunkPos(b).equals(m));
               if (l) {
                  p.renderer.box(new Box(m.getStartX(), o, m.getStartZ(), m.getEndX() + (int)1L, o + 0.5, m.getEndZ() + 1), n, n, (ShapeMode)this.sW.get(), 0);
               }
            }
         }
      }
   }

   private void hK(WorldChunk chunk) {
      if (this.yn && g != null) {
         ChunkPos h = g.method_12004();
         int i = h.getStartX();
         int j = h.getStartZ();
         int k = g.method_31607();
         int l = g.method_31607() + g.method_31605();
         Set<BlockPos> m = new HashSet<>();
         Set<BlockPos> n = new HashSet<>();

         for (int e = i; e < i + 16; e++) {
            for (int d = j; d < j + 16; d++) {
               for (int c = k; c < l; c++) {
                  BlockPos a = new BlockPos(e, c, d);
                  BlockState b = g.method_8320(a);
                  if (this.hL(b, a)) {
                     m.add(a);
                  } else if (b.method_27852(Blocks.BUDDING_AMETHYST)) {
                     n.add(a);
                  }
               }
            }
         }

         this.uS.removeIf(c -> (boolean)(new ChunkPos(c).equals(h) && !n.contains(c) ? (int)1L : false));
         n.forEach(this.uS::add);
         this.jP.removeIf(c -> (boolean)(new ChunkPos(c).equals(h) && !m.contains(c) ? (int)1L : (int)0L));
         int o = 0;

         for (BlockPos f : m) {
            if (this.jP.add(f)) {
               o++;
            }
         }
      }
   }

   private boolean hL(BlockState state, BlockPos pos) {
      if (a.method_27852(Blocks.AMETHYST_CLUSTER)) {
         return (boolean)((int)1L);
      } else {
         return this.mc.world == null ? false : this.mc.world.method_8314(LightType.BLOCK, b) == (int)5L;
      }
   }

   private boolean hM(BlockPos pos) {
      if (this.mc.world == null) {
         return (boolean)((int)0L);
      }

      Direction[] var2 = Direction.values();
      int var3 = var2.length;

      for (int var4 = (int)0L; var4 < var3; var4++) {
         Direction d = var2[var4];
         BlockPos a = e.offset(d);
         if (!this.mc.world.method_8393(a.method_10263() >> (int)4L, a.method_10260() >> (int)4L)) {
            return false;
         }

         BlockState b = this.mc.world.method_8320(a);
         if (!b.method_26212(this.mc.world, a)) {
            int c = this.mc.world.method_8314(LightType.BLOCK, a);
            if (!b.method_27852(Blocks.AMETHYST_CLUSTER) && c != 5) {
               return (boolean)((int)0L);
            }
         }
      }

      return true;
   }

   private String hN(BlockState state) {
      return a.method_27852(Blocks.AMETHYST_CLUSTER) ? "Amethyst Cluster" : "Amethyst Block";
   }

   private static CallSite hU(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[4];
      var10004[(int)0L] = "Chunk ";
      var10004[(int)1L] = ", ";
      var10004[(int)2L] = " — ";
      var10004[(int)3L] = " clusters";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite hV(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[0] = "§5[§dCluster Finder§5] §d";
      var10004[(int)1L] = " §5at §d";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      hX();
   }

   private static String hW(char[] var0, long var1, int var3) {
      int var4 = (int)-289015572L ^ var3;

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

   private static void hX() {
      ir[(int)0L] = hW("䠢\u18fc㘃逻뺗墥ꄂ\udfa8퍎맥鎚匝⇪露\udbac瑛3".toCharArray(), 43607L, 672779940);
      ir[1] = hW("ⱁ杬ं䌿肬扎똝訫㴸㫞몖ﳎ̯㵙뜛툝".toCharArray(), 55687L, -593194752);
      ir[(int)2L] = hW("셁噬씫\ue9e3䟝僎酕귓䒈㙛ꥢ朤顎\udf64".toCharArray(), 96938L, -461719808);
      ir[(int)3L] = hW("蠊嵉".toCharArray(), 14960L, (int)52860126L);
      ir[4] = hW("䦋컨멾䢺\u0e7c⧻늋ᵝ◟".toCharArray(), 94312L, (int)-672122769L);
      ir[(int)5L] = hW("聛\uf249૧嘱幼뼯".toCharArray(), 50000L, 1717483000);
      ir[(int)6L] = hW("茸갱\uf5a2".toCharArray(), 62583L, 2128968906);
      ir[7] = hW("뢯뿟奏袹\ue8b2崊脋䔓ࠢ⬽㤏캪ꄈ浖\uf471竨".toCharArray(), 50053L, 1770287601);
      ir[8] = hW("ℑ鰫䦏\ud9cdই攐ﺴ院⋐鉛뷪䛝謡䦆".toCharArray(), 48053L, (int)1382548669L);
      ir[9] = hW("늛ᾴϡ⊾蓌榤祪".toCharArray(), 23405L, (int)-906733330L);
      ir[10] = hW("\u0fe9쑻葧쬐⢒雽䗶鶫輢䎇蠏ჯ䎜ᤀ\ue542㥰岂".toCharArray(), 33964L, 1742562429);
      ir[(int)11L] = hW(
         "䶉씣ྻ쾚\uf742潰৫\udf77䂩ࡹ酫㲈쑄\ueb04爭窧꽜\ue6cf梽\ue5b3뒎袸‸咛ᨿ\ue46d뢚\u18abἔꗸ髾煮Ό犘弝䍔쒔\ue79a㽑랊㈚呇\u209eヒ\uf80c\uebcd\uf483㴎㿘豐".toCharArray(),
         40763L,
         (int)-1052779506L
      );
      ir[(int)12L] = hW(
         "㌴睆䕸蚊\ue651㛀\ue073顯\uee46喺䞇﹍風눿ើ陀竻뀹紜詂㜹햳ᩯ銲\ueb7a\ud98f埕심⭓㿽햽㾳\ue458遚ꢒ熒\uedde䃄耞䚞쭃煟ᄟὟ鄟万逋汑摛\uefdfﺎ퐐龕䶙壒ຖ䦚｟셗텋".toCharArray(), 2418L, (int)-661277721L
      );
      ir[(int)13L] = hW(
         "厇㝄줞ꨃꈙ檠ࢼ嵯\u31ea乖ຯ\u31eb\udaa4↖\uddad登㐰퍞Ƕ뎊덇껃叻్ꧨ풙᨟꯵쟻錿\uf61c\ue4ca玏ࡀ揞㰌\uf44eᕓ攞뎏笜䧂뿛縌餈ꂑ꘎痜퍟橈駘⸛卛꾝壘串鐚꺘琛푍䝌궓ዞ\uef5e㲚崿\ue15a侧밧\ue72dኻ㴎ᜏ䶲\ue1a4\uf438\ue362"
            .toCharArray(),
         70660L,
         (int)-1798851470L
      );
      ir[14] = hW("첏횸滯쒵쌙밗曦籈ǋ㐝잾獧㐯ᰪ⍿\u0cdbᕮ嗙匘﮴\ude67\uf5f7鉍労剜\ue293鴔掲檓讘".toCharArray(), 21810L, (int)-934831777L);
      ir[(int)15L] = hW("᭥圠퐦싎ꔹ쉄㲀檢쓛쇱⺯祌哘杘ၭគ훿ꂔ䞖\ue51a".toCharArray(), 48587L, -566979014);
      ir[16] = hW("ꮃ啼⣏䷐㶬㗍\u0a80ꛨ䏾星Ũຓ婋術눔赿葖T繹\u0017递겜\ue599슷꣎䊝\ueeb1펍죻\uf04f秒㧞妏".toCharArray(), 23251L, -1243000457);
      ir[17] = hW("쌑疡塷뚈ꟲ멏㽕".toCharArray(), 17644L, (int)-1750165659L);
      ir[(int)18L] = hW("\uf2a5ᡸ膙ㇲ婟껩㙢头㲪붼䝨ஆ㛍衰镪拑햆".toCharArray(), 96473L, (int)-437900692L);
      ir[19] = hW("溔ꥤ憮ﰊ㼀ᣀ颥鐏㱩牽槷\ud828購⤬엂".toCharArray(), 7791L, -52367618);
      ir[(int)20L] = hW("\uecd5ƒ䑒覫퉦\ude2aユ\udd67眸ᣌ䴔ර哋띭쟮ꌢ┓믵噾".toCharArray(), 63679L, 1814311828);
      ir[21] = hW("愛谏囦ꄫ怫戛酻耂鋘\uef4b퇊䅨\ue155".toCharArray(), 26555L, (int)-1466102835L);
      ir[22] = hW("ಣ醆̷\ud830믜ᖵᙙʸ鏘啫珞骸㔬댯⯽㝐㓊\ude3c\uf0c9꾿齽᳭쒙힊砶䃛\ue2ff땒핐\udb9bﳷ䒉玃\ue85fᯆౖ狚芏\udf84\ue443䦕楊\ue401Ә".toCharArray(), 98355L, -387021215);
      ir[(int)23L] = hW("ඨ\uf2c0惒泲誺䥬퍽錶፪㑶ꦴ숥璏".toCharArray(), 74693L, (int)1379446887L);
      ir[24] = hW("\uf6a6ṗ⭜梊鎖狹ꍇ馩欬".toCharArray(), 92060L, (int)1569607954L);
      ir[25] = hW(
         "霷擵黜鮨ᵶ⏞妯\uda1b᎑\uf64e秈\u05ff浮췣舀૫\uebf5식䍖㰐䍝篩䛖ﴐ쓒䶻誈딳ﲻꓓ傿웾긂뒀뛞寖댏律쑛\uf28d\udf91\uf409䎆很蜔餏膜ἇ鈁⁛瓘\u0897䩕췄깞䤑\ue695\udbca顕갟".toCharArray(), 26015L, -1682031443
      );
      ir[26] = hW("໙ꯘ솇윶皍ᔒ㋻ꈸʺ".toCharArray(), 18815L, -1750115197);
      ir[27] = hW("찟ﶙ⊳⎛\uf619ࡰ迢牸ﻸⳌ".toCharArray(), 47839L, (int)2133806151L);
      ir[(int)28L] = hW("\ue02f㨞ஞ\ue013窻屒괋릳葱ᚒ\u0dce䇳吼ﺈ꩟谛덿鶗퐰\u0bdf먲돸操㎿\uefff娑\ue9aa萵짵瓟⹍\ue0dc՛뼁뻍醂ꢒᰈ".toCharArray(), 99449L, -7154025);
      ir[29] = hW("\u2e78틓\uea0bᔱ比穢䖙ꋩ瀙县恒椾哖".toCharArray(), 48260L, -186466845);
      ir[30] = hW("鳖䵭㱛Ձ偧ᨢ瞥Ȩ\udd21\udec6稈".toCharArray(), 69562L, 1402945747);
      ir[(int)31L] = hW("\ue007\ue107䀸鬼辋\uebe1뫀쳞풻\uf7ab".toCharArray(), 351L, -1490873743);
      ir[32] = hW("\ued54ബ맽먦ⵝ冱".toCharArray(), 51510L, 297507750);
      ir[(int)33L] = hW("٧蛟ꂯ䯚✝ⶤ뼎㏜髦媘毤됟܌\ue618倆\udb1aꢶꁟ㡷㻷맖﹙팫\u0a64ꀍ즸恨绲酮競퍝号ᡐ횚忚Ⳓ舊̌ꛆ擎娛뽋鎈欐휘䚓靚".toCharArray(), 3702L, 505961109);
      ir[34] = hW("璆릸㘢忮Þᤰ뫆ᒴ몀ᶈ䯺છ㬯쟿㐿鑲厘\u19ac⹒鿒\uf2fb腿맂\ude37\u0aca頚╻듟쁴\uf5b1’\udb1fā\uda10⬞䃆鼖舋矟ᚑ⻍".toCharArray(), 8058L, -2043777972);
      ir[(int)35L] = hW("碤⺳\uf5ab툊ﴛ⸔성뎂臲십".toCharArray(), 91497L, 1501101902);
      ir[36] = hW("䆠秱ꋎ늸ࠃ䊯\u0a7a瀬缷뺗噀憍".toCharArray(), 43639L, (int)-1491424893L);
      ir[37] = hW(
         "᷵牞蓥\ue453흐\udaf6卩\uf5f7혌맋䮍 晘姃‵榬ﱸ心\uead2చ㵁侵\udadd㣘攖㫍\uffff腶컓\ue49f頿狒㚌ẟ\ue442苂\ud9c6傓\uee0eᕅ셕\uf416廙㸔\ueddf".toCharArray(), 99126L, (int)2077330503L
      );
      ir[38] = hW("펲ꉄ覬㹛준ᒟ恎곲谷䖋녟㞯\ue13bְꡌ\uf19f\ud896罛阇ԕ鑿暗䄹嚩䘽먋∲꼚\udf65".toCharArray(), 92794L, 1973266208);
      ir[39] = hW("\udcc4\udcf1㕰潺䒍燡憻\uddd7顅ꪰ欗넂\uee9f㟖吕辊".toCharArray(), 19429L, 1696077944);
      ir[(int)40L] = hW("ꟾ漿\ue758㋨育朱\ud865떺駜세䯳ᅪ礻\uf715\uee47ꆬ蠠字㛔虜ٙ닑\uea5f搱춼\ued8c훺\ue4b2\uf0d1俿\uf0ddﲗ\uf7c1법".toCharArray(), 22748L, 1163672303);
      ir[41] = hW("㲤元\uf5ef\uf2a8樜잡\ue7f4ᓾ揻괈돌풌\uf3be짉麡㶟쭛齔\udc9b㦫਼졬顤볣鋺\ufff9\ue736꯴㩿夶敌".toCharArray(), 74803L, 1653632257);
      ir[42] = hW("\uf523跍㸺봄嵠턈\ue52dᑢ萨␀厱聯ꝋ\udb8d".toCharArray(), 40969L, (int)-2043997472L);
      ir[43] = hW(
         "윢ꣅ\u0c3b䔌螄Ȯ㣶\ue5a2⭶鲂\uf82a\uf74d姄檽艃爦\ueb5e類謟铮杸㍷䢵僓呬䈊\u31ee졺廯酟㦝⻰᱕䑟Ђ\u124f䓕㸛埍Ƌ璍䡘\ue94eᷟ䘃萋擞䡞ፕ훕쾚꿙\ue000⟛ﱒ㨞\ue916줞붚࿙쎉ὑ솒羆䕈묾쪨ጄ᎓༣".toCharArray(),
         5390L,
         1125038156
      );
      ir[(int)44L] = hW("Ⅳ\uf469\ude77\uf86d睇䮨㚵䃟\uf1c9᪻≟꣢\ud861탲勚쇚".toCharArray(), 87066L, 437430016);
      ir[45] = hW("㹹苰\ud993\uf826\uee70蓥ꎹ봻".toCharArray(), 25924L, (int)1635985713L);
      ir[46] = hW("猬⢄ýꛌ㮠㬮\u197a풲춮ύ拫䪹鵜밻벇視벜鏴휨\u0dbc禠⧀晶肘⋙".toCharArray(), 15658L, -2141154275);
   }
}
