import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.HashSet;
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
import net.minecraft.block.BeetrootsBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class GrownFarmEsp2 extends Module {
   private final SettingGroup fJ = this.settings.createGroup("General");
   private final Setting<Boolean> zR = this.fJ
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("chunk-overlay")).description("Highlight chunks with mature crops"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<SettingColor> Fp = this.fJ
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("chunk-overlay-color"))
               .defaultValue(new SettingColor(255, (int)215L, (int)0L, 40))
               .visible(this.zR::get))
            .build()
      );
   private final Setting<Integer> hI = this.fJ
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("chunk-render-y"))
                  .defaultValue((int)64L))
               .min(-64)
               .max((int)320L)
               .sliderRange(-64, (int)320L)
               .visible(this.zR::get))
            .build()
      );
   private final Setting<Boolean> zS = this.fJ
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("enable-berry")).description("Scan sweet berry bushes"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> uG = this.fJ
      .add(((Builder)((Builder)((Builder)new Builder().name("play-sound")).description("Play sound when mature crops found")).defaultValue(true)).build());
   private final Setting<SettingColor> rS = this.fJ
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("berry-color"))
               .description("Sweet berry bush box color"))
            .defaultValue(new SettingColor((int)220L, 20, 60, 100))
            .build()
      );
   private final Setting<ShapeMode> nL = this.fJ
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("shape-mode"))
                  .description("Sweet berry bush box render mode"))
               .defaultValue(ShapeMode.Both))
            .build()
      );
   private final Setting<Boolean> tQ = this.fJ
      .add(((Builder)((Builder)((Builder)new Builder().name("tracers")).description("Draw tracers to sweet berry bushes")).defaultValue(false)).build());
   private final Setting<SettingColor> ie = this.fJ
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("tracer-color"))
                  .description("Sweet berry bush tracer color"))
               .defaultValue(new SettingColor((int)220L, 20, (int)60L, 200))
               .visible(this.tQ::get))
            .build()
      );
   private final Setting<Boolean> jJ = this.fJ
      .add(((Builder)((Builder)((Builder)new Builder().name("chat-feedback")).description("Announce sweet berry bushes in chat")).defaultValue(true)).build());
   private final SettingGroup zm = this.settings.createGroup("Berry Ages");
   private final Setting<Boolean> fE = this.zm
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("age-3-only")).description("Only show fully grown berry bushes (age 3)"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final SettingGroup BM = this.settings.createGroup("Farmland Crops");
   private final Setting<Boolean> kp = this.BM
      .add(((Builder)((Builder)((Builder)new Builder().name("wheat")).description("Show fully grown wheat (age 7)")).defaultValue(true)).build());
   private final Setting<SettingColor> Em = this.BM
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("wheat-color"))
                  .description("Wheat ESP color"))
               .defaultValue(new SettingColor(255, 215, (int)0L, 100))
               .visible(this.kp::get))
            .build()
      );
   private final Setting<Boolean> bu = this.BM
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("carrot")).description("Show fully grown carrots (age 7)"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<SettingColor> dF = this.BM
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("carrot-color"))
                  .description("Carrot ESP color"))
               .defaultValue(new SettingColor(255, 140, 0, 100))
               .visible(this.bu::get))
            .build()
      );
   private final Setting<Boolean> rX = this.BM
      .add(((Builder)((Builder)((Builder)new Builder().name("potato")).description("Show fully grown potatoes (age 7)")).defaultValue(true)).build());
   private final Setting<SettingColor> yN = this.BM
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("potato-color"))
                  .description("Potato ESP color"))
               .defaultValue(new SettingColor((int)210L, (int)180L, (int)140L, (int)100L))
               .visible(this.rX::get))
            .build()
      );
   private final Setting<Boolean> su = this.BM
      .add(((Builder)((Builder)((Builder)new Builder().name("beetroot")).description("Show fully grown beetroot (age 3)")).defaultValue(true)).build());
   private final Setting<SettingColor> AL = this.BM
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("beetroot-color"))
                  .description("Beetroot ESP color"))
               .defaultValue(new SettingColor(139, (int)0L, 0, (int)100L))
               .visible(this.su::get))
            .build()
      );
   private final Setting<Integer> zC = this.BM
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("min-crops-per-chunk"))
                  .description("Minimum number of mature crops in a chunk to show ESP"))
               .defaultValue(5))
            .min(1)
            .max((int)256L)
            .sliderRange(1, 64)
            .build()
      );
   private final SettingGroup zp = this.settings.createGroup("Range");
   private final Setting<Integer> mJ = this.zp
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("min-y"))
                  .description("Minimum Y level to scan"))
               .defaultValue(50))
            .min((int)-64L)
            .max(128)
            .sliderRange(-64, 128)
            .build()
      );
   private final Setting<Integer> Dc = this.zp
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("max-y"))
                  .description("Maximum Y level to scan"))
               .defaultValue((int)128L))
            .min(-64)
            .max(320)
            .sliderRange(-64, (int)320L)
            .build()
      );
   private final SettingGroup fg = this.settings.createGroup("Threading");
   private final Setting<Boolean> pZ = this.fg
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("enable-threading")).description("Use multi-threading for chunk scanning"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> Bx = this.fg
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("thread-pool-size"))
                     .description("Number of threads to use for scanning"))
                  .defaultValue((int)2L))
               .min((int)1L)
               .max((int)8L)
               .sliderRange((int)1L, 8)
               .visible(this.pZ::get))
            .build()
      );
   private final Setting<Boolean> ua = this.fg
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("limit-chat-spam")).description("Reduce chat spam when using threading"))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .visible(this.pZ::get))
            .build()
      );
   private final Set<BlockPos> Ae = ConcurrentHashMap.newKeySet();
   private final Map<BlockPos, GrownFarmEsp> hW = new ConcurrentHashMap<>();
   private final Set<ChunkPos> sp = ConcurrentHashMap.newKeySet();
   private ExecutorService gz;
   private static String[] af = new String[62];

   public GrownFarmEsp2() {
      super(StudentAddon3.tq, "GrownFarm-Esp", "ESP fully grown farm.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null) {
         if ((Boolean)this.pZ.get()) {
            this.gz = Executors.newFixedThreadPool((Integer)this.Bx.get());
         }

         this.Ae.clear();
         this.hW.clear();

         for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
            if (b instanceof WorldChunk a) {
               if ((Boolean)this.pZ.get()) {
                  this.gz.submit(() -> this.mP(a));
               } else {
                  this.mP(a);
               }
            }
         }
      }
   }

   public void onDeactivate() {
      this.sp.clear();
      if (this.gz != null && !this.gz.isShutdown()) {
         this.gz.shutdown();
         this.gz = null;
      }

      this.Ae.clear();
      this.hW.clear();
   }

   @EventHandler
   private void mN(ChunkDataEvent event) {
      if ((Boolean)this.pZ.get() && this.gz != null && !this.gz.isShutdown()) {
         this.gz.submit(() -> this.mP(a.chunk()));
      } else {
         this.mP(a.chunk());
      }
   }

   @EventHandler
   private void mO(BlockUpdateEvent event) {
      BlockPos b = a.pos;
      BlockState c = a.newState;
      Runnable d = () -> {
         if (this.mQ(c, b.method_10264())) {
            this.Ae.add(b);
         } else {
            this.Ae.remove(b);
         }

         GrownFarmEsp cx = this.mR(c, b.method_10264());
         if (cx != null) {
            this.hW.put(b, cx);
         } else {
            this.hW.remove(b);
         }
      };
      if ((Boolean)this.pZ.get() && this.gz != null && !this.gz.isShutdown()) {
         this.gz.submit(d);
      } else {
         d.run();
      }
   }

   private void mP(WorldChunk chunk) {
      ChunkPos j = i.method_12004();
      int k = j.getStartX();
      int l = j.getStartZ();
      int m = Math.max(i.method_31607(), (Integer)this.mJ.get());
      int n = Math.min(i.method_31607() + i.method_31605(), (Integer)this.Dc.get());
      Set<BlockPos> o = new HashSet<>();
      Map<BlockPos, GrownFarmEsp> p = new HashMap<>();

      for (int f = k; f < k + (int)16L; f++) {
         for (int e = l; e < l + 16; e++) {
            for (int d = m; d < n; d++) {
               BlockPos a = new BlockPos(f, d, e);
               BlockState b = i.method_8320(a);
               if (this.mQ(b, d)) {
                  o.add(a);
               }

               GrownFarmEsp c = this.mR(b, d);
               if (c != null) {
                  p.put(a, c);
               }
            }
         }
      }

      this.Ae.removeIf(cx -> (boolean)(new ChunkPos(cx).equals(j) && !o.contains(cx) ? true : (int)0L));
      this.hW.keySet().removeIf(cx -> new ChunkPos(cx).equals(j) && !p.containsKey(cx));
      int q = (int)0L;

      for (BlockPos g : o) {
         if (this.Ae.add(g)) {
            q++;
         }
      }

      int r = q;
      int s = 0;
      if (p.size() >= (Integer)this.zC.get()) {
         for (Entry<BlockPos, GrownFarmEsp> h : p.entrySet()) {
            if (this.hW.put(h.getKey(), h.getValue()) == null) {
               s++;
            }
         }
      } else {
         this.hW.keySet().removeIf(b -> new ChunkPos(b).equals(j));
      }

      int t = s;
      if (t > 0 || r > 0) {
         this.sp.add(j);
         this.mc.execute(() -> {
            if ((Boolean)this.jJ.get()) {
               this.info("" + j.x + j.z + (t + r), new Object[(int)0L]);
            }

            if ((Boolean)this.uG.get()) {
               this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.BLOCK_CROP_BREAK, 1.0F));
            }

            this.mc.getToastManager().add(new GrownFarmEsp1(Text.literal("Farm ESP"), Text.literal("" + j.x + j.z + (t + r))));
         });
      }
   }

   private boolean mQ(BlockState state, int y) {
      if (!(Boolean)this.zS.get()) {
         return false;
      } else if (b < (Integer)this.mJ.get() || b > (Integer)this.Dc.get()) {
         return false;
      } else {
         return (boolean)(!a.method_27852(Blocks.SWEET_BERRY_BUSH) ? (int)0L : (Integer)a.method_11654(SweetBerryBushBlock.AGE) == (int)3L);
      }
   }

   private GrownFarmEsp mR(BlockState state, int y) {
      if (b >= (Integer)this.mJ.get() && b <= (Integer)this.Dc.get()) {
         if ((Boolean)this.kp.get() && a.method_27852(Blocks.WHEAT) && (Integer)a.method_11654(CropBlock.AGE) == 7) {
            return GrownFarmEsp.yi;
         } else if ((Boolean)this.bu.get() && a.method_27852(Blocks.CARROTS) && (Integer)a.method_11654(CropBlock.AGE) == 7) {
            return GrownFarmEsp.zk;
         } else if ((Boolean)this.rX.get() && a.method_27852(Blocks.POTATOES) && (Integer)a.method_11654(CropBlock.AGE) == (int)7L) {
            return GrownFarmEsp.sD;
         } else {
            return this.su.get() && a.method_27852(Blocks.BEETROOTS) && a.method_11654(BeetrootsBlock.AGE) == (int)3L ? GrownFarmEsp.iT : null;
         }
      } else {
         return null;
      }
   }

   private int mS(BlockState state) {
      return a.method_27852(Blocks.SWEET_BERRY_BUSH) ? (Integer)a.method_11654(SweetBerryBushBlock.AGE) : -1;
   }

   @EventHandler
   private void mT(Render3DEvent event) {
      if (this.mc.player != null) {
         Vec3d n = this.mc.player.method_30950(m.tickDelta);
         int o = (Integer)this.mc.options.getViewDistance().getValue() * 16;

         for (BlockPos e : this.Ae) {
            if (this.mV(n, e, o)) {
               BlockState a = this.mc.world.method_8320(e);
               int b = this.mS(a);
               Color c = new Color((Color)this.rS.get());
               Color d = new Color((Color)this.rS.get());
               switch (b) {
                  case 0:
                     c = new Color(c.r / 4, c.g / 4, c.b / 4, c.a);
                     d = new Color(d.r / (int)4L, d.g / 4, d.b / (int)4L, d.a);
                     break;
                  case 1:
                     c = new Color(c.r / 2, c.g / 2, c.b / 2, c.a);
                     d = new Color(d.r / 2, d.g / (int)2L, d.b / (int)2L, d.a);
                  case 2:
                  default:
                     break;
                  case 3:
                     c = new Color(Math.min((int)255L, (int)(c.r * 1.2)), Math.min(255, (int)(c.g * 1.2)), Math.min((int)255L, (int)(c.b * 1.2)), c.a);
                     d = new Color(Math.min(255, (int)(d.r * 1.2)), Math.min((int)255L, (int)(d.g * 1.2)), Math.min(255, (int)(d.b * 1.2)), d.a);
               }

               m.renderer.box(e, c, d, (ShapeMode)this.nL.get(), 0);
               this.mU(m, n, e, new Color((Color)this.ie.get()));
            }
         }

         for (Entry<BlockPos, GrownFarmEsp> i : this.hW.entrySet()) {
            BlockPos f = i.getKey();
            if (this.mV(n, f, o)) {
               Color g = switch ((GrownFarmEsp)i.getValue()) {
                  case yi -> new Color((Color)this.Em.get());
                  case zk -> new Color((Color)this.dF.get());
                  case sD -> new Color((Color)this.yN.get());
                  case iT -> new Color((Color)this.AL.get());
               };
               Color h = new Color(g.r, g.g, g.b, (int)255L);
               m.renderer.box(f, g, h, (ShapeMode)this.nL.get(), (int)0L);
               this.mU(m, n, f, g);
            }
         }

         if ((Boolean)this.zR.get()) {
            Color l = new Color((Color)this.Fp.get());

            for (ChunkPos k : this.sp) {
               double j = ((Integer)this.hI.get()).intValue();
               m.renderer.box(new Box(k.getStartX(), j, k.getStartZ(), k.getEndX() + (int)1L, j + 0.3, k.getEndZ() + 1), l, l, ShapeMode.Both, (int)0L);
            }
         }
      }
   }

   private void mU(Render3DEvent event, Vec3d playerPos, BlockPos pos, Color color) {
      if ((Boolean)this.tQ.get()) {
         Vec3d g = Vec3d.ofCenter(e);
         Vec3d b;
         if (this.mc.options.getPerspective().isFirstPerson()) {
            Vec3d a = this.mc.player.method_5720();
            b = new Vec3d(d.x + a.x * 0.5, d.y + this.mc.player.method_18381(this.mc.player.method_18376()) + a.y * 0.5, d.z + a.z * 0.5);
         } else {
            b = new Vec3d(d.x, d.y + this.mc.player.method_18381(this.mc.player.method_18376()), d.z);
         }

         c.renderer.line(b.x, b.y, b.z, g.x, g.y, g.z, f);
      }
   }

   private boolean mV(Vec3d playerPos, BlockPos blockPos, int renderDistance) {
      double d = a.x - b.method_10263() - 0.5;
      double e = a.z - b.method_10260() - 0.5;
      return (boolean)(Math.sqrt(d * d + e * e) <= c ? true : (int)0L);
   }

   private static CallSite nd(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"Chunk ", null, null, null};
      var10004[(int)1L] = ",";
      var10004[(int)2L] = ": ";
      var10004[(int)3L] = " found";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite ne(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)4L];
      var10004[0] = "§c[§6Farm ESP§c] §6Chunk ";
      var10004[(int)1L] = ",";
      var10004[2] = ": §a";
      var10004[3] = " found";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      ng();
   }

   private static String nf(char[] var0, long var1, int var3) {
      int var4 = -1847733606 ^ var3;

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

   private static void ng() {
      af[0] = nf("⏨槅䍭∦ꮠ䕣".toCharArray(), 36013L, 1588850111);
      af[1] = nf("袸".toCharArray(), 32273L, -1374071273);
      af[2] = nf("ગ曎똁\uebf4ﶰ껣¾\ude15훑\u0dc9迯췈뿜飯驝⧢︐ᢶ塤跼Ӗ\ue1e8逸奜쇼".toCharArray(), 64445L, (int)478613582L);
      af[(int)3L] = nf("貴♍뉝\ued72".toCharArray(), 45411L, (int)323418771L);
      af[(int)4L] = nf("\udff2鬮郠߮אַ힒検踏".toCharArray(), 38409L, 2127775017);
      af[(int)5L] = nf("⊞\uf4f9".toCharArray(), 34537L, 2078730237);
      af[6] = nf("㰼㻋旛帝ꂏ똥".toCharArray(), 35306L, 1075560175);
      af[(int)7L] = nf("뗭롏囃툝簁ٰ䮃䎋ᾀ\ue6efᑋ\uf5ca\udf58讦\ue1d0\ueee8".toCharArray(), 9170L, (int)-1491791544L);
      af[8] = nf("פ꿰崯㈋㞎詢㏱³\uecd8\ue548퓩謿耬骮\uda21粳㲿心".toCharArray(), 5502L, (int)-1185347410L);
      af[(int)9L] = nf("\udf1f㭗쑋铥⽘\uf460ꊋⲭ竽캏鏼\uf1a6".toCharArray(), 44854L, -1607550814);
      af[10] = nf("䖌⺠ᚺ魦盨쓪ᚭӟ뺩⌿ᘧ姈傮꼌딃".toCharArray(), 77837L, -1270588204);
      af[11] = nf("莳꒾ऱ⧊㮧\ue91f鉘長ﯫ\ud964犾䕾쾎浐䂍\uf527\uee03뼽ࡘ".toCharArray(), 39415L, (int)-539622007L);
      af[(int)12L] = nf("熻黱篃㼧辙糖\uf16b仢䔸\u0efd\uf25b\uefac\uf877".toCharArray(), 12076L, (int)-1848599320L);
      af[(int)13L] = nf("셧銹㫲ﰾ\ue378".toCharArray(), 98547L, -1087342744);
      af[14] = nf("ꬫ\udea6䳮债㠀⅚㰓뮼뫄誣挑셙".toCharArray(), 51412L, (int)-367986891L);
      af[(int)15L] = nf("凟\u16fe䈨鍞쓹Ԛ\udabb瘷ケ\u1aeb챆᪾콊\ufaf8ꈢ\ue3af䉭乾\ue99e䡤｟ꇖ㋸".toCharArray(), 28142L, (int)548313866L);
      af[16] = nf("맙겯爙䕸흊稻焷⚥\ueb37ᨔ晊\ue8bc겮".toCharArray(), 45023L, 1327015909);
      af[(int)17L] = nf("㹃\uf4c0츼빹婫䢫\udddf뮊匯啟氋\ufe1c詃碳旑\ue4bd".toCharArray(), 11109L, (int)629865675L);
      af[18] = nf("၈꽠亥˫ᠺ㇞䌸懟ꨬ뽝嵭\ued57糙ᘣ\udb95Μ㌺슪鱶亣択펿ꍚḶ㱮抬ᤉ診⍾ᣞ⪭⃐ｎ\uddd8".toCharArray(), 79717L, 532066264);
      af[(int)19L] = nf("犮\uf8e4亞ﾳꯖ衒둸뾻".toCharArray(), 82073L, -2115627213);
      af[20] = nf("句叁倗칈譹\ue407㩪\uf804閷䯇堤葭".toCharArray(), 10611L, 777692469);
      af[21] = nf("퓘殺綋\uf0c6Ӏ웕뼄ේ磻꼛哓ګ춞㭊䌍ꗧ诙ƥ諌㏚ᴞ妚\uea24闗䬚ᖔ傒㈰铎".toCharArray(), 50102L, 542990231);
      af[(int)22L] = nf("\udac4釚뼚蝶Ệ\ueb92氾ಔ\uf821䷈뗊\ue44f딏\ue91f涏ᶂ\uf3f0➌涖\ue7da珛㔗邃⢬\uf230놕ᤙ쾿뚈㟗枌鵺\u10c8촏\ua8db帅㈒".toCharArray(), 56014L, (int)654016062L);
      af[23] = nf("\u20c4ڒꛌ醂풮烮봂".toCharArray(), 83138L, -1181480389);
      af[24] = nf("\ue715䯄叭펞⩅".toCharArray(), 61353L, (int)-1572819370L);
      af[(int)25L] = nf("⊝ᩚꚌ᷊煈㬔䞸弛Ž䥜躌ꕰ\ud92c逎".toCharArray(), 40994L, (int)-1709078477L);
      af[(int)26L] = nf("ᾧ믧锺㥧뤫왐쁳缰ຼ旎".toCharArray(), 7523L, (int)-629609806L);
      af[(int)27L] = nf("\uf2c7쯙귌饈첓\uf8b9堄骲䚺\udb88湽妎䬛씉\udc4eꭝ잿䱭墈胦랔飷眃\ueaacＴј\ued4d\ue01f텷\ufd91깞岜銖鯘⅏".toCharArray(), 66619L, (int)1970458195L);
      af[(int)28L] = nf("륢磝ﯗ槊퀺丹¹犪㸲쎙".toCharArray(), 66440L, (int)-1496918298L);
      af[(int)29L] = nf("懮៓ꭇ间啧苋\udf7c\u139e䮟ᔨ볌쟌\uf2af⭉\ue8f1⪯鰬뽂\uee5f簲皣㤝\ude9c錒톍掩\uf227ᴻ卽繊豭䋷뢚Մ".toCharArray(), 95816L, (int)-459418258L);
      af[30] = nf("⧧䵾䝗ᤝ嚏㾦赑⸺Ⳋẙ\udf5e㲉몪\udbafꃌἦ\uea7c짗썋㪈\uf07f㮰꧍".toCharArray(), 89584L, -712446436);
      af[31] = nf("薔ᦋ욦轔✙惵ꄕ".toCharArray(), 13821L, (int)-1561741268L);
      af[(int)32L] = nf("찵懋癢⎒ބ縶\uee2e뚀澏冩ﴸ瀪近툃\uec77窟䴺程✕䞤䍺䂕獴踒\ue38a芏㽧ᢿ욿၊⓭앗\uf54d먂\uedce췛ᕌ᳘偃昗芎浆".toCharArray(), 32754L, (int)-401201302L);
      af[33] = nf("\u0fff꧑\ue497呂껛ဝ廣\uf764ȫ\ue72d쬭ﯰ鋠ἀ퇬".toCharArray(), 42372L, 746537816);
      af[(int)34L] = nf("纎\uf4d3尥䎀낟ࣱ蜫\uee1b\uf824᳴顎\udeacྜྷ划ﲙ\ue4a1梛觤쇚┺\uf675駡ꘖ\ue45f葺\u245a챛罟삋雖".toCharArray(), 42500L, -441368829);
      af[35] = nf("\ue312⬠♎楳ࢬ䏸坈⡋엕皮邱퓃咱漏".toCharArray(), 94937L, (int)-1705875684L);
      af[(int)36L] = nf("週犍曼줮ꯦḩ쉣쵟뷗븦\ud9d6\ufaf6鰏彄\ud8a4\uec3a".toCharArray(), 16520L, (int)506027847L);
      af[37] = nf("隟뱠櫈༥▒ᡉ⅃\ueaa4ꤒ恃冕덝".toCharArray(), 87570L, 877680668);
      af[(int)38L] = nf("煍鐔뀀쓑짻쭩".toCharArray(), 45143L, (int)266785105L);
      af[39] = nf("膊秼䢀妙ゅ\uf028ᐵ\ue020嶄뗴ந".toCharArray(), 40826L, 734965480);
      af[40] = nf("賮뤨䙯\uf1fa\uaad2ꑚ".toCharArray(), 45747L, -163491373);
      af[(int)41L] = nf("翟﷾챨뵀쬀".toCharArray(), 26414L, (int)1691306361L);
      af[42] = nf("\uec15遘\uf227\ud9e2씭\udb1a⿐죙\udc42\ue270".toCharArray(), 29315L, 1441171106);
      af[(int)43L] = nf("\udd35툚憧큵鯪﹇Ꮆ祖\ue4e9㳋藞䫓륭團뇿暋ퟌ\ue4b1\uf76e綼\u2cf4\udcca䔭燲\u1adf餿‵뮉믟\ueeceɝᬾ᱑⪕ﺛ㦍埓".toCharArray(), 64776L, (int)2114698105L);
      af[(int)44L] = nf("ႈ㯺壛ꗒ튐躸\udc4f氊赹锍횏苼餓ⶓ⃰ꌭ".toCharArray(), 65243L, -838901012);
      af[(int)45L] = nf("弉᯲\ue6b8ꈩ뗌㻏緧䪠ꏝ쮊".toCharArray(), 67842L, -1117126525);
      af[46] = nf(
         "\uf5b2☤\uf080\u1756둡㯪糃\ue7c7\ue617ⵎ폷ꖭ绨鍏偞ꌐ脿彻\u2e7b鷺줈珠포眒硹ꃸ蚈봐Ⳮ\ue52e鯾侶蕟鑓ꂟ\u2fdb괟ॗﾋ띁⮂⡛绊ᒔ\ue38d\uefde眆闀쓆黓\ue13f☨ᐬ".toCharArray(), 28478L, (int)1905875923L
      );
      af[47] = nf("㭧磓薏䧲\uf624烶㸱ኢ큡昽\ue17eᏌ墔쌨䥀绿붑땲㦎ｮ䬭렸▶묜⣭ﱐ៊찌覿輹䙱⾪\uf58e\uf805".toCharArray(), 88384L, 19462869);
      af[(int)48L] = nf("⤒뱹贬⨒괵\uedd9庮\ue6c1ᰟ".toCharArray(), 84079L, (int)1094428921L);
      af[49] = nf("歲\udfe5薟࠶ɘꏲ쎽\ue268횔⣆쉸".toCharArray(), 98046L, (int)810437153L);
      af[50] = nf("～捸햖껺関\uf650綃笟閶້\u08e2碎槚ᾪ祢휏ꀋʖ\ue292\ud8cc叿䏾襰".toCharArray(), 58128L, 925731225);
      af[51] = nf("\ueb65\ue972盦揳\udf89\ud882䴂鲫炕㬙謽\u1bf9c잺ẀⓏ\ueaf1ᬸ咨ల젺".toCharArray(), 34176L, -1938631840);
      af[(int)52L] = nf("\udeeb\ued0f첖卥힕訠ࡕ繢梄䘹ꕞ죝滳閭".toCharArray(), 70577L, (int)-904211034L);
      af[53] = nf("鵳坩自\uf671㬅㖲\ufb18\ue211壉뮻澷둮ﱗ".toCharArray(), 43033L, (int)-545590076L);
      af[54] = nf("滗\uec95縘뤘䭆\u001bᗣ\uf26bἠ\ue684ꝺ消䃼貢駹먱≖蕻搟冺넀鑇\ue570悸긪㓿ȳ쵺欻鈘촿\ued2cዙ".toCharArray(), 42777L, (int)-292526527L);
      af[(int)55L] = nf("߱褿톳ꕽ\uf4ccߨ槱﹙\ue69e煯嫦໎痕뎂塝롰劸쀔\ue16c".toCharArray(), 22332L, 1071215134);
      af[(int)56L] = nf("졌鎨螃ᠮ\ua7e9⪇惄탊륪䃛쇳\ufddf⣮咸컽戧法꠹\u177d\ue04b\udf35⻜젙䀛剒寭".toCharArray(), 80394L, 246054319);
      af[(int)57L] = nf("\ue8e3遟ͼ\uf048㊦Q\uf18aꍫ礄\ude06ⶻ㑘㨌結싉병쓲័Ѿ\udf4dꏤ嫸律桬▘⋵Ϛ邘뙻찿㏉窶".toCharArray(), 55341L, -1429499942);
      af[(int)58L] = nf("\u2069럖‿䰆ㄡ磽Ῥ꽚\udfea䵍讗繛ឞ漊㖍\uf447귱犽\uf235ꍧ蔴阇体惑韜䓺䢈\uf29f됰⬰⁺뇺".toCharArray(), 98742L, -1101197982);
      af[(int)59L] = nf("恕䡲g耣贡\uf2f0᭣ᧃ拡䀰칞㟓ꁾ\uea18\u2e6f嫋힑잵繕솷뉲⿒੭팷ꢛꎓ\u086f桵⫗租㥍橼鄇䏕㝔緊ʈ캂".toCharArray(), 89145L, 321263616);
      af[60] = nf("䒔쐅솙䛈㖴꤫䰫ꜣ㺁䞠岊㹸黏\ue0e2钹츱ヵ疧嬝ᜧᰔጁ뿑\ue89a崋흙練䭾앺\ue758\ue0fe\uec48\uec4c".toCharArray(), 20394L, -352083081);
      af[61] = nf("\ue9a1䴰梧傢\uf63f".toCharArray(), 32459L, (int)-1535701386L);
   }
}
