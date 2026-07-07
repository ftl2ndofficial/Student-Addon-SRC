import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class ChunkFinder5 extends Module {
   private final SettingGroup pA = this.settings.createGroup("Detection");
   private final SettingGroup xq = this.settings.createGroup("Column Detection");
   private final SettingGroup As = this.settings.createGroup("Render");
   private final SettingGroup kZ = this.settings.createGroup("Block Highlighting");
   private final SettingGroup oB = this.settings.createGroup("Performance");
   private final SettingGroup lX = this.settings.createGroup("Notifications");
   private final Setting<Boolean> eh = this.pA
      .add(((Builder)((Builder)((Builder)new Builder().name("detect-deepslate")).description("Find deepslate blocks")).defaultValue(false)).build());
   private final Setting<Boolean> bk = this.pA
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("detect-cobbled-deepslate")).description("Find cobbled deepslate blocks"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> wj = this.pA
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("detect-rotated-deepslate")).description("Find rotated deepslate (X/Z axis) above Y=0"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> Bd = this.pA
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("detect-suspicious-block")).description("Find suspicious blocks"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<List<Block>> tz;
   private final Setting<Boolean> nY;
   private final Setting<Integer> Bj;
   private final Setting<Integer> L;
   private final Setting<Integer> gc;
   private final Setting<Integer> km;
   private final Setting<Integer> al;
   private final Setting<Integer> hv;
   private final Setting<Integer> ts;
   private final Setting<Integer> os;
   private final Setting<Boolean> cI;
   private final Setting<List<Block>> cA;
   private final Setting<Integer> hD;
   private final Setting<Integer> n;
   private final Setting<Integer> ke;
   private final Setting<Boolean> gj;
   private final Setting<SettingColor> co;
   private final Setting<Double> Z;
   private final Setting<ShapeMode> gQ;
   private final Setting<SettingColor> eO;
   private final Setting<Double> bD;
   private final Setting<Boolean> Cp;
   private final Setting<Integer> aS;
   private final Setting<ShapeMode> jI;
   private final Setting<SettingColor> rI;
   private final Setting<SettingColor> lc;
   private final Setting<SettingColor> cL;
   private final Setting<SettingColor> rm;
   private final Setting<Boolean> jD;
   private final Setting<Integer> DD;
   private final Setting<Integer> Fa;
   private final Setting<Integer> oV;
   private final Setting<Integer> Bo;
   private final Setting<ChunkFinder2> xb;
   private final Setting<Boolean> ly;
   private final Setting<Boolean> lD;
   private final Setting<Boolean> mn;
   private final Setting<Integer> er;
   private final Set<ChunkPos> aX;
   private final Map<ChunkPos, ChunkFinder> io;
   private final Set<ChunkPos> vE;
   private final Map<ChunkPos, Long> xZ;
   private final Queue<Long> wL;
   private final AtomicLong nW;
   private final Map<BlockPos, ChunkFinder3> gg;
   private final Set<BlockPos> Fm;
   private ExecutorService bC;
   private volatile boolean pm;
   private long k;
   private static String[] yc = new String[(int)74L];

   public ChunkFinder5() {
      super(StudentAddon3.tq, "Chunk-finder", "ChunkFinder");
      SettingGroup var10001 = this.pA;
      meteordevelopment.meteorclient.settings.BlockListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
            .name("suspicious-blocks"))
         .description("Blocks to detect as suspicious");
      Block[] var10003 = new Block[1];
      var10003[(int)0L] = Blocks.END_STONE;
      this.tz = var10001.add(
         ((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)var10002.defaultValue(
                  Arrays.asList(var10003)
               ))
               .visible(this.Bd::get))
            .build()
      );
      this.nY = this.pA.add(((Builder)((Builder)new Builder().name("ignore-trial-chambers")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
      this.Bj = this.pA
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("trial-chamber-threshold"))
                     .defaultValue((int)50L))
                  .range((int)1L, (int)50L)
                  .sliderRange((int)1L, (int)50L)
                  .visible(this.nY::get))
               .build()
         );
      this.L = this.pA
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("deepslate-threshold"))
                     .defaultValue(10))
                  .range(1, (int)30L)
                  .sliderRange((int)1L, (int)30L)
                  .visible(this.eh::get))
               .build()
         );
      this.gc = this.pA
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("cobbled-deepslate-threshold"))
                     .defaultValue(4))
                  .range((int)1L, (int)15L)
                  .sliderRange(1, (int)15L)
                  .visible(this.bk::get))
               .build()
         );
      this.km = this.pA
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("rotated-threshold"))
                     .defaultValue((int)3L))
                  .range((int)1L, (int)20L)
                  .sliderRange((int)1L, (int)20L)
                  .visible(this.wj::get))
               .build()
         );
      this.al = this.pA
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("suspicious-block-threshold"))
                     .defaultValue(2))
                  .range(1, (int)15L)
                  .sliderRange(1, (int)15L)
                  .visible(this.Bd::get))
               .build()
         );
      this.hv = this.pA
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("deepslate-min-y"))
                        .description("Only flag deepslate above this Y"))
                     .defaultValue((int)8L))
                  .range(-64, 320)
                  .sliderRange(-64, (int)320L)
                  .visible(this.eh::get))
               .build()
         );
      this.ts = this.pA
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("cobbled-deepslate-min-y"))
                        .description("Only flag cobbled deepslate above this Y"))
                     .defaultValue(8))
                  .range((int)-64L, 320)
                  .sliderRange(-64, 320)
                  .visible(this.bk::get))
               .build()
         );
      this.os = this.pA
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("rotated-deepslate-min-y"))
                        .description("Only flag rotated deepslate above this Y"))
                     .defaultValue((int)0L))
                  .range(-64, 320)
                  .sliderRange(-64, (int)320L)
                  .visible(this.wj::get))
               .build()
         );
      this.cI = this.xq
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("detect-columns"))
                     .description("Detect suspicious vertical block columns (player patching a dig shaft)"))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .build()
         );
      var10001 = this.xq;
      var10002 = (meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
            .name("column-blocks"))
         .description("Blocks to check for column detection");
      var10003 = new Block[]{Blocks.DIRT, null, null, null, null, null, null, null};
      var10003[(int)1L] = Blocks.COBBLESTONE;
      var10003[2] = Blocks.GRAVEL;
      var10003[(int)3L] = Blocks.SAND;
      var10003[4] = Blocks.DEEPSLATE;
      var10003[(int)5L] = Blocks.COBBLED_DEEPSLATE;
      var10003[6] = Blocks.STONE;
      var10003[7] = Blocks.NETHERRACK;
      this.cA = var10001.add(
         ((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)var10002.defaultValue(
                  Arrays.asList(var10003)
               ))
               .visible(this.cI::get))
            .build()
      );
      this.hD = this.xq
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("column-min-height"))
                        .description("Minimum column height to flag"))
                     .defaultValue((int)5L))
                  .range(3, (int)30L)
                  .sliderRange((int)3L, 20)
                  .visible(this.cI::get))
               .build()
         );
      this.n = this.xq
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("column-min-y"))
                        .description("Only detect columns starting at or above this Y"))
                     .defaultValue(0))
                  .range(-64, 128)
                  .sliderRange((int)-64L, (int)128L)
                  .visible(this.cI::get))
               .build()
         );
      this.ke = this.xq
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("column-max-y"))
                        .description("Only detect columns ending at or below this Y"))
                     .defaultValue((int)80L))
                  .range((int)0L, (int)320L)
                  .sliderRange(0, 320)
                  .visible(this.cI::get))
               .build()
         );
      this.gj = this.xq
         .add(
            ((Builder)((Builder)((Builder)((Builder)new Builder().name("column-require-air-sides"))
                        .description("Column blocks must be surrounded by air on at least 2 horizontal sides"))
                     .defaultValue(true))
                  .visible(this.cI::get))
               .build()
         );
      this.co = this.xq
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("column-color"))
                  .defaultValue(new SettingColor((int)255L, 100, (int)0L, (int)200L))
                  .visible(this.cI::get))
               .build()
         );
      this.Z = this.As
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("render-height"))
               .defaultValue(64.0)
               .range(-64.0, 320.0)
               .sliderRange(-64.0, 320.0)
               .build()
         );
      this.gQ = this.As
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("render-mode"))
                  .defaultValue(ShapeMode.Both))
               .build()
         );
      this.eO = this.As
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("chunk-color"))
               .defaultValue(new SettingColor((int)255L, (int)215L, 0, 120))
               .build()
         );
      this.bD = this.As
         .add(
            ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("thickness"))
               .defaultValue(0.3)
               .range(0.1, 2.0)
               .sliderRange(0.1, 2.0)
               .build()
         );
      this.Cp = this.kZ.add(((Builder)((Builder)new Builder().name("highlight-blocks")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
      this.aS = this.kZ
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("max-blocks-render"))
                     .defaultValue((int)200L))
                  .range((int)50L, 1000)
                  .sliderRange(50, 500)
                  .visible(this.Cp::get))
               .build()
         );
      this.jI = this.kZ
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("block-render-mode"))
                     .defaultValue(ShapeMode.Lines))
                  .visible(this.Cp::get))
               .build()
         );
      this.rI = this.kZ
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("deepslate-color"))
                  .defaultValue(new SettingColor((int)100L, 100, (int)100L, 200))
                  .visible(this.Cp::get))
               .build()
         );
      this.lc = this.kZ
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("cobbled-deepslate-color"))
                  .defaultValue(new SettingColor(80, 80, (int)80L, (int)200L))
                  .visible(this.Cp::get))
               .build()
         );
      this.cL = this.kZ
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("rotated-deepslate-color"))
                  .defaultValue(new SettingColor(120, 0, (int)120L, 200))
                  .visible(this.Cp::get))
               .build()
         );
      this.rm = this.kZ
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("suspicious-block-color"))
                  .defaultValue(new SettingColor((int)255L, 255, (int)200L, (int)200L))
                  .visible(this.Cp::get))
               .build()
         );
      this.jD = this.oB.add(((Builder)((Builder)new Builder().name("threading")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
      this.DD = this.oB
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("thread-count"))
                     .defaultValue(Math.max((int)1L, Runtime.getRuntime().availableProcessors() / (int)2L)))
                  .range((int)1L, 4)
                  .sliderRange(1, 4)
                  .visible(this.jD::get))
               .build()
         );
      this.Fa = this.oB
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("scan-delay"))
                  .defaultValue((int)200L))
               .range((int)50L, (int)2000L)
               .sliderRange((int)50L, 2000)
               .build()
         );
      this.oV = this.oB
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("max-concurrent-scans"))
                  .defaultValue(2))
               .range(1, 8)
               .sliderRange(1, 8)
               .build()
         );
      this.Bo = this.oB
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("cleanup-interval"))
                  .defaultValue((int)30L))
               .range(15, 300)
               .sliderRange(15, (int)300L)
               .build()
         );
      this.xb = this.lX
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("notification-mode"))
                  .defaultValue(ChunkFinder2.fI))
               .build()
         );
      this.ly = this.lX.add(((Builder)((Builder)new Builder().name("sound-alerts")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
      this.lD = this.lX.add(((Builder)((Builder)new Builder().name("chat-alerts")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
      this.mn = this.lX.add(((Builder)((Builder)new Builder().name("trial-chamber-alerts")).defaultValue(Boolean.valueOf((boolean)((int)0L)))).build());
      this.er = this.lX
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("max-alerts"))
                  .defaultValue(5))
               .range(1, 20)
               .sliderRange(1, (int)20L)
               .build()
         );
      this.aX = ConcurrentHashMap.newKeySet();
      this.io = new ConcurrentHashMap<>();
      this.vE = ConcurrentHashMap.newKeySet();
      this.xZ = new ConcurrentHashMap<>();
      this.wL = new ConcurrentLinkedQueue<>();
      this.nW = new AtomicLong(0L);
      this.gg = new ConcurrentHashMap<>();
      this.Fm = ConcurrentHashMap.newKeySet();
      this.pm = false;
      this.k = 0L;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null) {
         this.gU();
         this.pm = (boolean)((int)1L);
         this.k = System.currentTimeMillis();
         if ((Boolean)this.jD.get()) {
            this.bC = Executors.newFixedThreadPool((Integer)this.DD.get(), a -> {
               Thread b = new Thread(a, "ChunkFinder-Worker");
               b.setDaemon((boolean)((int)1L));
               b.setPriority((int)4L);
               return b;
            });
         }

         this.gY();
      }
   }

   public void onDeactivate() {
      this.pm = (boolean)((int)0L);
      if (this.bC != null) {
         this.bC.shutdownNow();
         this.bC = null;
      }

      this.gU();
   }

   private void gU() {
      this.aX.clear();
      this.io.clear();
      this.vE.clear();
      this.xZ.clear();
      this.wL.clear();
      this.gg.clear();
      this.Fm.clear();
      this.nW.set(0L);
   }

   @EventHandler
   private void gV(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null && this.mc.player != null) {
         long b = System.currentTimeMillis();

         while (!this.wL.isEmpty() && b - this.wL.peek() > 60000L) {
            this.wL.poll();
         }

         if (b - this.k > ((Integer)this.Bo.get()).intValue() * 1000L) {
            this.hp();
            this.k = b;
         }
      }
   }

   @EventHandler
   private void gW(ChunkDataEvent event) {
      if (this.pm && this.nW.get() < ((Integer)this.oV.get()).intValue()) {
         ChunkPos b = a.chunk().method_12004();
         if (!this.vE.contains(b)) {
            this.gZ(a.chunk());
         }
      }
   }

   @EventHandler
   private void gX(BlockUpdateEvent event) {
      if (this.pm) {
         BlockPos d = c.pos;
         if (d.method_10264() >= (int)-64L && d.method_10264() <= 320) {
            BlockState e = c.newState;
            if (this.hi(e) || e.method_26215()) {
               ChunkPos a = new ChunkPos(d);
               this.vE.remove(a);
               WorldChunk b = this.mc.world.method_8497(a.x, a.z);
               this.gZ(b);
            }
         }
      }
   }

   private void gY() {
      this.ha(() -> {
         try {
            for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
               if (!this.pm) {
                  break;
               }

               if (b instanceof WorldChunk a && this.nW.get() < ((Integer)this.oV.get()).intValue()) {
                  this.ha(() -> this.hb(a));
               }

               Thread.sleep(((Integer)this.Fa.get()).intValue());
            }
         } catch (InterruptedException c) {
            Thread.currentThread().interrupt();
         }
      });
   }

   private void gZ(Chunk chunk) {
      if (b instanceof WorldChunk a) {
         if (this.nW.get() < ((Integer)this.oV.get()).intValue()) {
            this.ha(() -> {
               try {
                  Thread.sleep((Integer)this.Fa.get() / (int)2L);
                  this.hb(a);
               } catch (InterruptedException ax) {
                  Thread.currentThread().interrupt();
               }
            });
         }
      }
   }

   private void ha(Runnable r) {
      if ((Boolean)this.jD.get() && this.bC != null) {
         this.bC.submit(a);
      } else {
         new Thread(a, "ChunkFinder-Worker").start();
      }
   }

   private void hb(WorldChunk chunk) {
      if (this.pm && c != null) {
         ChunkPos d = c.method_12004();
         if (!this.vE.contains(d)) {
            this.nW.incrementAndGet();

            try {
               this.vE.add(d);
               ChunkFinder a = new ChunkFinder();
               int b = Math.min(c.method_31607() + c.method_31605(), 128);
               this.hc(c, a, -64, b);
               if ((Boolean)this.cI.get()) {
                  this.he(c, a);
               }

               this.io.put(d, a);
               this.hh(d, a);
            } finally {
               this.nW.decrementAndGet();
            }
         }
      }
   }

   private void hc(WorldChunk chunk, ChunkFinder analysis, int minY, int maxY) {
      ChunkSection[] p = l.method_12006();
      int q = l.method_31607();
      int r = l.method_12004().getStartX();
      int s = l.method_12004().getStartZ();

      for (int k = (int)0L; k < p.length; k++) {
         if (!this.pm) {
            return;
         }

         ChunkSection g = p[k];
         if (g != null && !g.isEmpty()) {
            int h = q + k * 16;
            if (h + 16 >= n && h <= o && this.hd(g)) {
               int i = Math.max(0, n - h);
               int j = Math.min((int)15L, o - h);

               for (int f = 0; f < (int)16L; f++) {
                  for (int e = (int)0L; e < 16; e++) {
                     for (int d = i; d <= j; d++) {
                        if (!this.pm) {
                           return;
                        }

                        BlockState a = g.getBlockState(f, d, e);
                        if (!a.method_26215()) {
                           int b = h + d;
                           BlockPos c = new BlockPos(r + f, b, s + e);
                           this.hg(c, a, b, m);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean hd(ChunkSection section) {
      return a.getBlockStateContainer().method_19526(this::hi);
   }

   private void he(WorldChunk chunk, ChunkFinder analysis) {
      if (this.mc.world != null) {
         int r = p.method_12004().getStartX();
         int s = p.method_12004().getStartZ();
         int t = (Integer)this.n.get();
         int u = (Integer)this.ke.get();
         int v = (Integer)this.hD.get();
         List<Block> w = (List<Block>)this.cA.get();
         boolean x = (Boolean)this.gj.get();

         for (int o = (int)0L; o < 16; o++) {
            for (int n = (int)0L; n < 16; n++) {
               int i = r + o;
               int j = s + n;
               Block k = null;
               int l = -1;
               int m = 0;

               for (int f = t; f <= u; f++) {
                  BlockState c = this.mc.world.method_8320(new BlockPos(i, f, j));
                  Block d = c.method_26204();
                  boolean e = w.contains(d);
                  if (e && d == k) {
                     m++;
                  } else {
                     if (m >= v && k != null) {
                        boolean b = !x || this.hf(i, l, m, j, k);
                        if (b) {
                           this.Fm.add(new BlockPos(i, l, j));
                           q.FG += (int)1L;
                           if ((Boolean)this.Cp.get()) {
                              for (int a = l; a < l + m; a++) {
                                 this.gg.put(new BlockPos(i, a, j), new ChunkFinder3(ChunkFinder4.ve, System.currentTimeMillis()));
                              }
                           }
                        }
                     }

                     if (e) {
                        k = d;
                        l = f;
                        m = (int)1L;
                     } else {
                        k = null;
                        l = (int)-1L;
                        m = (int)0L;
                     }
                  }
               }

               if (m >= v && k != null) {
                  boolean h = (boolean)(x && !this.hf(i, l, m, j, k) ? 0 : (int)1L);
                  if (h != 0) {
                     this.Fm.add(new BlockPos(i, l, j));
                     q.FG += (int)1L;
                     if ((Boolean)this.Cp.get()) {
                        for (int g = l; g < l + m; g++) {
                           this.gg.put(new BlockPos(i, g, j), new ChunkFinder3(ChunkFinder4.ve, System.currentTimeMillis()));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean hf(int wx, int runStart, int runLen, int wz, Block columnBlock) {
      if (this.mc.world == null) {
         return (boolean)((int)0L);
      }

      Direction[] var10000 = new Direction[(int)4L];
      var10000[0] = Direction.NORTH;
      var10000[1] = Direction.SOUTH;
      var10000[(int)2L] = Direction.EAST;
      var10000[3] = Direction.WEST;
      Direction[] k = var10000;

      for (int e = g; e < g + h; e++) {
         Direction[] var8 = k;
         int var9 = var8.length;

         for (int var10 = (int)0L; var10 < var9; var10++) {
            Direction d = var8[var10];
            BlockPos c = new BlockPos(f + d.getOffsetX(), e, i + d.getOffsetZ());

            try {
               Block a = this.mc.world.method_8320(c).method_26204();
               if (a == j) {
                  return (boolean)((int)0L);
               }
            } catch (Exception b) {
               return false;
            }
         }
      }

      return (boolean)((int)1L);
   }

   private void hg(BlockPos bp, BlockState state, int worldY, ChunkFinder analysis) {
      ChunkFinder4 e = null;
      if ((Boolean)this.nY.get() && this.hn(b)) {
         d.rN++;
      } else {
         if ((Boolean)this.eh.get() && this.hj(b) && c >= (Integer)this.hv.get()) {
            d.pK += (int)1L;
            e = ChunkFinder4.lo;
         } else if ((Boolean)this.wj.get() && this.hk(b) && c >= (Integer)this.os.get()) {
            d.nU += (int)1L;
            e = ChunkFinder4.Co;
         } else if ((Boolean)this.bk.get() && this.hl(b) && c >= (Integer)this.ts.get()) {
            d.Cn += (int)1L;
            e = ChunkFinder4.Dy;
         } else if ((Boolean)this.Bd.get() && this.hm(b) && this.mc.world != null && this.mc.world.method_27983() != World.END) {
            d.am += (int)1L;
            e = ChunkFinder4.rj;
         }

         if (e != null && (Boolean)this.Cp.get()) {
            this.gg.put(a, new ChunkFinder3(e, System.currentTimeMillis()));
         }
      }
   }

   private void hh(ChunkPos pos, ChunkFinder analysis) {
      if ((Boolean)this.nY.get() && b.rN >= (Integer)this.Bj.get()) {
         if ((Boolean)this.mn.get() && this.mc.player != null) {
            Object[] var5 = new Object[3];
            var5[(int)0L] = a.x;
            var5[1] = a.z;
            var5[(int)2L] = b.rN;
            this.ho("ChunkFinder [%d,%d] - Trial chamber (%d blocks)".formatted(var5), false);
         }

         this.aX.remove(a);
         this.xZ.remove(a);
      } else {
         boolean c = false;
         StringBuilder d = new StringBuilder();
         if ((Boolean)this.eh.get() && b.pK >= (Integer)this.L.get()) {
            c = (boolean)((int)1L);
            d.append("Deepslate[").append(b.pK).append("] ");
         }

         if ((Boolean)this.bk.get() && b.Cn >= (Integer)this.gc.get()) {
            c = (boolean)((int)1L);
            d.append("CobbledDeepslate[").append(b.Cn).append("] ");
         }

         if ((Boolean)this.wj.get() && b.nU >= (Integer)this.km.get()) {
            c = (boolean)1;
            d.append("RotatedDeepslate[").append(b.nU).append("] ");
         }

         if ((Boolean)this.Bd.get() && b.am >= (Integer)this.al.get()) {
            c = (boolean)1;
            d.append("EndStone[").append(b.am).append("] ");
         }

         if ((Boolean)this.cI.get() && b.FG > 0) {
            c = (boolean)((int)1L);
            d.append("Column[").append(b.FG).append("] ");
         }

         if (c != 0) {
            if (this.aX.add(a)) {
               Object[] var10002 = new Object[(int)3L];
               var10002[0] = a.x;
               var10002[1] = a.z;
               var10002[2] = d.toString().trim();
               this.ho("ChunkFinder [%d,%d] - %s".formatted(var10002), true);
            }
         } else {
            this.aX.remove(a);
            this.xZ.remove(a);
         }
      }
   }

   private boolean hi(BlockState state) {
      Block b = a.method_26204();
      return b == Blocks.DEEPSLATE
         || b == Blocks.COBBLED_DEEPSLATE
         || ((List)this.tz.get()).contains(b)
         || b == Blocks.WAXED_COPPER_BLOCK
         || b == Blocks.WAXED_OXIDIZED_COPPER
         || b == Blocks.TUFF_BRICKS
         || ((List)this.cA.get()).contains(b);
   }

   private boolean hj(BlockState s) {
      if (a.method_26204() == Blocks.DEEPSLATE && a.method_28498(Properties.AXIS)) {
         return (boolean)(a.method_11654(Properties.AXIS) == Axis.Y ? true : (int)0L);
      } else {
         return (boolean)((int)0L);
      }
   }

   private boolean hk(BlockState s) {
      return a.method_26204() == Blocks.DEEPSLATE && a.method_28498(Properties.AXIS) ? a.method_11654(Properties.AXIS) != Axis.Y : false;
   }

   private boolean hl(BlockState s) {
      return (boolean)(a.method_26204() == Blocks.COBBLED_DEEPSLATE ? (int)1L : (int)0L);
   }

   private boolean hm(BlockState s) {
      return ((List)this.tz.get()).contains(a.method_26204());
   }

   private boolean hn(BlockState s) {
      Block b = a.method_26204();
      return b == Blocks.WAXED_COPPER_BLOCK || b == Blocks.WAXED_OXIDIZED_COPPER || b == Blocks.TUFF_BRICKS;
   }

   private void ho(String message, boolean checkCooldown) {
      long c = System.currentTimeMillis();
      if (this.wL.size() < (Integer)this.er.get()) {
         if (b) {
         }

         this.mc.execute(() -> {
            switch ((ChunkFinder2)this.xb.get()) {
               case hR:
                  if ((Boolean)this.lD.get() && this.mc.player != null) {
                     this.mc.player.method_7353(Text.literal(a), (boolean)((int)0L));
                  }
                  break;
               case iR:
                  this.mc.getToastManager().add(new ChunkFinder1(Text.literal("ChunkFinder"), Text.literal(a)));
                  break;
               case fI:
                  if ((Boolean)this.lD.get() && this.mc.player != null) {
                     this.mc.player.method_7353(Text.literal(a), false);
                  }

                  this.mc.getToastManager().add(new ChunkFinder1(Text.literal("ChunkFinder"), Text.literal(a)));
            }

            if ((Boolean)this.ly.get()) {
               this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.5F));
            }

            this.wL.offer(c);
         });
      }
   }

   private void hp() {
      if (this.mc.player != null) {
         int a = (Integer)this.mc.options.getViewDistance().getValue();
         int b = (int)this.mc.player.method_23317() >> 4;
         int c = (int)this.mc.player.method_23321() >> (int)4L;
         this.aX.removeIf(d -> {
            boolean e = (boolean)(Math.abs(d.x - b) <= a + (int)5L && Math.abs(d.z - c) <= a + 5 ? 0 : (int)1L);
            if (e != 0) {
               this.io.remove(d);
               this.xZ.remove(d);
            }

            return e;
         });
         this.vE.removeIf(d -> Math.abs(d.x - b) > a + (int)3L || Math.abs(d.z - c) > a + 3);
         this.gg
            .entrySet()
            .removeIf(
               bx -> (boolean)(Vec3d.of(
                           new BlockPos((int)this.mc.player.method_23317(), (int)this.mc.player.method_23318(), (int)this.mc.player.method_23321())
                        )
                        .distanceTo(Vec3d.ofCenter((Vec3i)bx.getKey()))
                     > a * (int)16L + (int)80L
                  ? (int)1L
                  : false)
            );
         this.Fm
            .removeIf(
               bx -> (boolean)(Vec3d.of(
                           new BlockPos((int)this.mc.player.method_23317(), (int)this.mc.player.method_23318(), (int)this.mc.player.method_23321())
                        )
                        .distanceTo(Vec3d.ofCenter(bx))
                     > a * 16 + 80
                  ? (int)1L
                  : (int)0L)
            );
      }
   }

   @EventHandler
   private void hq(Render3DEvent event) {
      if (this.mc.player != null) {
         Color c = new Color((Color)this.eO.get());
         int d = 0;

         for (ChunkPos a : this.aX) {
            if (d++ > 50) {
               break;
            }

            this.hr(b, a, c);
         }

         if ((Boolean)this.Cp.get()) {
            this.hs(b);
         }
      }
   }

   private void hr(Render3DEvent event, ChunkPos pos, Color color) {
      double d = (Double)this.Z.get();
      double e = (Double)this.bD.get();
      a.renderer.box(new Box(b.getStartX(), d, b.getStartZ(), b.getEndX() + 1, d + e, b.getEndZ() + (int)1L), c, c, (ShapeMode)this.gQ.get(), 0);
   }

   private void hs(Render3DEvent event) {
      int e = (int)0L;

      for (Entry<BlockPos, ChunkFinder3> c : this.gg.entrySet()) {
         if (e >= (Integer)this.aS.get()) {
            break;
         }

         BlockPos a = c.getKey();
         if (!(
            new Vec3d(this.mc.player.method_23317(), this.mc.player.method_23318(), this.mc.player.method_23321()).distanceTo(Vec3d.ofCenter(a))
               > (Integer)this.mc.options.getViewDistance().getValue() * (int)16L
         )) {
            Color b = this.ht(c.getValue().Dg);
            if (b != null) {
               d.renderer.box(new Box(a), b, b, (ShapeMode)this.jI.get(), 0);
               e++;
            }
         }
      }
   }

   private Color ht(ChunkFinder4 type) {
      return switch (a) {
         case lo -> new Color((Color)this.rI.get());
         case Dy -> new Color((Color)this.lc.get());
         case Co -> new Color((Color)this.cL.get());
         case rj -> new Color((Color)this.rm.get());
         case ve -> new Color((Color)this.co.get());
      };
   }

   public String getInfoString() {
      String var10000;
      if ((Boolean)this.Cp.get()) {
         Object[] var10001 = new Object[(int)3L];
         var10001[0] = this.aX.size();
         var10001[1] = this.gg.size();
         var10001[2] = this.Fm.size();
         var10000 = "C:%d B:%d Col:%d".formatted(var10001);
      } else {
         var10000 = String.valueOf(this.aX.size());
      }

      return var10000;
   }

   static {
      hE();
   }

   private static String hD(char[] var0, long var1, int var3) {
      int var4 = (int)-1211285235L ^ var3;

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

   private static void hE() {
      yc[0] = hD("㩽豉챋뻥Ꜭ⚛㋯䨡姟焼\u10cc윒祫奰휼螔ﷱ审".toCharArray(), 30276L, 925158003);
      yc[(int)1L] = hD("ꔍ槑".toCharArray(), 51874L, -2147135441);
      yc[2] = hD("\udf8f䔻\ueed7義䠎ু嗿昱抬犼鋬涟ⴶ᪈錚࿓絕顓ꤋ㫻辐\uea3d㞓傤".toCharArray(), 16214L, (int)1306605061L);
      yc[3] = hD("ᩣ㴳콳遵湆ꃃ膧唉䳬\ue018䔜쫫즆\ud9e8ည䁃헽ᒛዧ毗ꋙ씿䜂逭ٔ䉼ᅒ頛\uda7e儕\ue95fᇲ\ue3d2䠞㎔㐇胅ੀꁊ\u000f祚蕓ꒅꂌ洖\u1a9e騇".toCharArray(), 1986L, (int)-152412438L);
      yc[4] = hD("裣⫊쑦懊퇱戁끍".toCharArray(), 56474L, (int)982134940L);
      yc[5] = hD("㴚ꝶ劎\u0c5b㍏\uf65bၦ卻ﶿ\uda20".toCharArray(), 33957L, (int)-409300690L);
      yc[6] = hD("塚頕ᗋᆸ꺲꘢ጹ胢장".toCharArray(), 86599L, (int)-680393505L);
      yc[7] = hD("櫈뤠ഢブ\u202b到ꨊ셛殹圊Ğ㾸揓鑞阚猚䅄".toCharArray(), 55824L, (int)-432219805L);
      yc[(int)8L] = hD("闸ꉬ鞑廅縺\ue812䚃伣㼭ᆈ흯㍨冒ꆮ⒚䉪\ue649".toCharArray(), 63345L, (int)-1344316777L);
      yc[9] = hD("\udb6e搆譄ꦙѸꣀ勂톂韞䈜胎䵏ܝ鴁ᄾ뺋⯛\ue17a뵆ᵟ뮮에ꋥ뙿䙵诓䦾".toCharArray(), 61519L, 1094292847);
      yc[10] = hD("剩ᅄɒ풓積홛㕿ᰓ搛녦흾릃ﮌ⋊⼝앧\udc51吿뚞".toCharArray(), 40531L, -1722482157);
      yc[11] = hD("媣厮㟾ჶ쟐ꁁ鉓ꭚ\uf394晁ڗ䎒".toCharArray(), 66730L, -1075876616);
      yc[12] = hD("훑ᖸ휩ܟ任瞏拓恒\ue527髙穋".toCharArray(), 83039L, (int)-113840271L);
      yc[13] = hD("콦빑䆝죄ᛵᅄ\ue77f\ued1b碥䧻Ὣ䩎ៈ⁺拭֫脔䉾Έ摳쉇㣪\u0bc5鯏\uf7d7ኸ䢖擄\uf789쭌".toCharArray(), 12275L, (int)704287964L);
      yc[14] = hD("雮⚶␏蚪㩟럩\u1afb쎔朑춏鈝楓蕛王鼲졫ꕽ졚頂夈\ue7f8콞䋊㥚".toCharArray(), 9825L, -973297550);
      yc[15] = hD("༫\ue8d4⑨⠧명ᑾn狸ꇉ귚갇ᡩ\ue222\uf512쟭韔᳣".toCharArray(), 32453L, (int)-740052840L);
      yc[(int)16L] = hD("穯\ue474琕\u05cbꌽ䨎겟ᲀ絼餬っ鶭р\uaad2\uf63dꝄ䔝庞䥝ᡷ楳㛧".toCharArray(), 94934L, (int)560080625L);
      yc[17] = hD("爓볂㫌⓷菛풵".toCharArray(), 58749L, (int)1587630801L);
      yc[18] = hD("③攀㤞綃㣥샱륇⛃ﱿ\ud990᩷缲銠ᰠ\uef76".toCharArray(), 44181L, (int)-543142922L);
      yc[19] = hD("㲃긘柾．\udb66㕑綹㇜\uf2a4䇚̃ꇙ䲩ꘑꟊﲚ렢".toCharArray(), 34704L, (int)34203737L);
      yc[(int)20L] = hD("䗤礤ߖ䥊䲟ﾉ\ue6eb玥ꊢ鏫\ud88b\u0cdf꿘ṋ䅃\ue2cb㯰攞칊㷬\uf790憞ᯪ䠒".toCharArray(), 55290L, (int)1805638992L);
      yc[(int)21L] = hD("林\udb8aᄋ㯚蜉䟣账몓ꔝ뎽\ude2f臈捪휤욑욡".toCharArray(), 1971L, (int)-2130656503L);
      yc[(int)22L] = hD("囪˷⾯书⻈䡀\uef4d\uddf7깺뤔댬娊蛎䫠\ue0fa䇗渦ꖘ\ue6cd负\uf218\uf399헚".toCharArray(), 41772L, (int)-1184573857L);
      yc[(int)23L] = hD("\uf1d2⟍ꘝ댔遗﨏뉶렦\ueaab摗ꭂ쫒\ue5d8ḷ䑺䙆苵\ud8fe".toCharArray(), 5540L, (int)1532489128L);
      yc[24] = hD("쒙ᄞ憷㻪\uebad\uf30b錣锄窅珇釞詢愰⇼".toCharArray(), 38901L, -325579995);
      yc[25] = hD("ꘇ뺴\ue544∻雞嫿\ue431䖳窻\ued6d瞟\u0b8b脜ᅛᬺ⭊氄줂釛뉲ሢ뻰젞卿珂\uf4f2襁査ɟ荅緶\udb0cⶕꄙ邓뤍馛辋⭃㻇愵铄墟".toCharArray(), 66009L, 2018780605);
      yc[(int)26L] = hD("Ȋ麖㛙\uf4ab㤘Ӕ亡錇焟퓂쌸펳䞰ࠌ椥昬".toCharArray(), 90556L, (int)-390161255L);
      yc[(int)27L] = hD("ᚰ띝꿬쏾瀬ᶑ偯䅙灟".toCharArray(), 1230L, -2045224895);
      yc[(int)28L] = hD(
         "\ue48b놎糦핾䡢ꠁ鮮噭ﺤ뫂⟽ꮠ儌䞏肣\uaaca᭄\uf22f冺炕⸲号仭⭂㖍響䦑쬎鰒项\u135b畻ᖀ矃㔋豇濅萌冄㉏幀绁ꍚ涎䥘ⴟ\ue2d2ㅊ阝Ἄ䖊ဟᣆ\ue35f᠖⡐㊎쐐䣀欐떑뀋ᖟ椓啰挲ꀃڏ嘊愼".toCharArray(), 76456L, (int)-430403188L
      );
      yc[29] = hD(
         "\ua7cf쯏\ue33eŎ⹕녹巒þ뺏⍉츬\ue9e4\u18f9胾ਪ\ud81a\ue8f9뙟輖\udf5a㉙뗥⯍炓卙ன\ue99f欟\u1cfd\ue7fdࠑ꜉\udb58き敂\uf01f䩄龄섎낶".toCharArray(), 95778L, (int)1202531752L
      );
      yc[(int)30L] = hD("ၼ㑭㲱녰≿嬰旜ｊⱦ翯冏잹잱㦲ᬱꕛ纚".toCharArray(), 4880L, -1439158015);
      yc[31] = hD("櫂╠猼䦷\ue8f9ŏ\udfbbۯ밝褲ƙ㴳쏹".toCharArray(), 39718L, -262712956);
      yc[(int)32L] = hD("떤ꮄ펧堳曄ቁꢟⳓ뾩\ue846\uef2dẀ꜓ි杌".toCharArray(), 49364L, 1743866464);
      yc[33] = hD("䣩Ἰ拋᪦ੈ䛊\udb23惊椞\ue3f1舩⠞罿ꈕ\udfa0䧃᭘".toCharArray(), 5035L, -252011283);
      yc[34] = hD("\uf254╁쾷펕諒ᬃ撞롉痞鰬黸".toCharArray(), 88557L, 228790775);
      yc[(int)35L] = hD("\ue874볔씰㍽햓蝟幒㍦㮴⻪ᆎ".toCharArray(), 39431L, 1643851500);
      yc[36] = hD("顒翂൯ꀚ돥ᰃ睢ᄋꙙ涚㾫玼ᚠ鞎볻᧺".toCharArray(), 90783L, -392285006);
      yc[(int)37L] = hD("\ue597蠾촐ᇖ㊱逰\u0edb찯妌嗖횶琮쐡㙁ퟞે阙掼悑旓Ã肷崂蠸囼낟髶\uf27e蜻".toCharArray(), 98872L, 737470999);
      yc[(int)38L] = hD("\udbe4镛疮ᒹ匝\ue980艱\ue1d6놢偉謟䈉".toCharArray(), 15297L, (int)-1100769213L);
      yc[(int)39L] = hD("뒂坬묺\ueeee謫䤫\uf6ea緅凔퀦蓉䠰槟".toCharArray(), 10385L, (int)135776021L);
      yc[40] = hD("\ud825ኸ邯跩筻טּ\udc8f\uf683\ue3ed䩛ᱞ斨".toCharArray(), 20556L, -967391925);
      yc[(int)41L] = hD("䦬뮓租괲㝼䰣瓛蚦\ueff9왟௭䟴᪬쑿奒䛊⨼\ue437䜶\uf1fa왓\u000f\uf80c˛\ue6dd頫㩞덿䚿ﰝ\ue271ᝉऑ纟⮂\u0083澏簜ଖ땾".toCharArray(), 40343L, -1355593639);
      yc[(int)42L] = hD("\uee09弖腨罠５\ufb10䖛汳蘭敢ꋯꥃ䖂梌鉶砮㬺\ue693\ueedb鶭柇".toCharArray(), 60480L, -701700784);
      yc[43] = hD("㩏ӽ䁛ㄺ䆡ᆈ\uf296駺쯱౷쇮✞߭紋邏昃".toCharArray(), 96856L, 1279452482);
      yc[(int)44L] = hD("佧ᣃ粚䫞ꏽ蔣䏲略⛮\uf50d匎휊囘ḍ\ue22d푃튙罃㎷턗⫽뤗꒙휉횼䆽䑮\uea77Ỵ宎咽ꚦ".toCharArray(), 99710L, 1329763026);
      yc[45] = hD("\u001f\ue092ꗎ쀮䨁\ue6f3礂᳔ߗ\uec85箰ऽ".toCharArray(), 18741L, 1977314396);
      yc[(int)46L] = hD(
         "幏민\uf697\ue52eㅗ\uf1f3얾⧤怍䐮ꑊ\ud9d2\uf5ed줖瞁톺硫ѕ둉褾砎ᆋ콗墜\ue31b萗ꈚ\u2e79ඒ팒䊜䄴䇀쮎̈\ue18fⰋː∙엌\uea8eꈕ连넗黟ߔꀚ\udb0d睐낅촞䲇렗뀗\uda9f\ue291\uefdb䒙蕚星鋚됖뎙\uf79f馍䂡쎲쮍붠\ufbce"
            .toCharArray(),
         58085L,
         (int)-974783021L
      );
      yc[47] = hD("帳\ud962\uf2b4禡\u0a60␀烢\uee3a\uf489公贯┟櫯允繿₻瓵嚴㦝껼죙닚䛌".toCharArray(), 27938L, (int)137284151L);
      yc[48] = hD("괂\uf52d칑恼勦㸎\ue3fe嶣㾶耋彭졃㘘\uef8e宵㝯\ud9d7쿖\u0fecл喟鰰\uda5a\uf1aa펵鬓\udc5aਟ넸삫䀻뙼ꆅ윐迍ꛕ".toCharArray(), 73510L, -177869840);
      yc[(int)49L] = hD("闋❯윧ꑪ鋬\u2061켚̓꼍몎䥋ퟫ鴝訲쐂踺统帿⤩뤳㱹몛煒⾾䖐౾砚顚ꕈ삽뉰ꫭꐚ\ue75b鋟흛\uf543䨒럞퓃婀⩄헙眛먥".toCharArray(), 56813L, -536190460);
      yc[(int)50L] = hD("컣챮鶮\ue1da獐⊃囫ꧥ\udcadᘜᖟ\uf272ﭾ衚钣噎ᥰ再㫟變\udb1d\udd1b㗓댬".toCharArray(), 28886L, 772600160);
      yc[(int)51L] = hD("◦䬠㼜快㑄ំ溳⫤洨꓀饙턢\ud8e2缘曽䱟㈲焑㣑脴\ue09e\uf3e6".toCharArray(), 50594L, -1014943026);
      yc[(int)52L] = hD("頶뻃玟ꨆ캦㬡淚팳喩툮\u0dce鬛\ue08d⫀䥣\ue53a숛烟䔀뿗柍ꍡ悗\u19cd䥊뿐튵ⷘᶜ栜\uf54b큿ɋ糋\uef47塂ό가\uddd9涒奎\uf81d鞆朖䍝ȟᱦ".toCharArray(), 85251L, -1473795337);
      yc[(int)53L] = hD("僃唓ﵻ뇁\u0007蓊㗭䅨\ue191递荼".toCharArray(), 9666L, -1179680206);
      yc[(int)54L] = hD("ﳑ\uf134灧\udb2a椒홎\uf4bc缶멌鮀痱ꏥ纯".toCharArray(), 363L, (int)-1024270583L);
      yc[55] = hD("뵳尪\ueceeㆎ泐\udcfbଛ멒\udb80样泃\ue0f7ⅹꆆკ俧卬".toCharArray(), 41406L, (int)-1900162348L);
      yc[(int)56L] = hD("雇蚆쾳䇹夙\ufd91⏓젋ꍹ느".toCharArray(), 57230L, -933473651);
      yc[57] = hD("⾬姪⬐ஹ官\u171a遢ﴢ\uf658꽺襋⅛륯፱싯黛ꨛ躰ℚ냲谲똰ᡇ".toCharArray(), 46233L, (int)357641939L);
      yc[(int)58L] = hD("ཛྷ䲑\udba3ᅏ䴁㕤᧪褢귬虽ᷙ".toCharArray(), 27021L, 92362687);
      yc[59] = hD("뻈鰄Ⱋ䒺릃神\ud8c2胺ᔋጵྦ\ue5e6".toCharArray(), 59621L, -806472845);
      yc[(int)60L] = hD("ᐈ폆툞\ue376衦븙쓧烐㝦".toCharArray(), 53726L, 799825191);
      yc[61] = hD("㱄\uec50ヘ✇鼏⠼傿퀐쥹ヨ툧㧩煒࿐ꂭᩤ팷\ue7cd霺\ue5a1誻㛬띗\udb58吒ḻ".toCharArray(), 80713L, (int)-1079745973L);
      yc[62] = hD("酫ᷮ眺萾빕ᑊ坙᥄䜻仉轝↊鬰擛噒ⱬ欕뿲홼〠".toCharArray(), 80223L, (int)1724535330L);
      yc[63] = hD("\uef1c揁따ዺ퀷ⁱ죫癄觷揪飱蓫".toCharArray(), 73601L, 738830088);
      yc[(int)64L] = hD("巰\udb13䥿軾軨哰鲵釗\ua6fe芦푈喙ᄍꠒꖿ泓\ue239삫᪪䁠".toCharArray(), 69768L, 1929165334);
      yc[65] = hD("ລ绖鑪댊筘졸㜃ዊ穼䄸ᓚ\uea4b떏ﯱ⦮䒻㩛\uea54褱Ꙑ茲냒\udec4".toCharArray(), 47235L, (int)753836601L);
      yc[66] = hD("ȩ挊㹖啚衲材뀛᷂⪼ꦌ蠿盿錏魁눯⥻翷긘縲\uec52芸ⶐ敆".toCharArray(), 32889L, 172223119);
      yc[67] = hD("\ue986\uf83c\ue060眏\uda64㙋蜫\uef32跨붺ᴦ켪㏘ㄪᤎ鱭ۜꦔ႕勴Ḇ".toCharArray(), 68578L, (int)-2084791772L);
      yc[68] = hD("ゟ䘌엿ꐖ듐厜젌⨖篎癠\u1af5\uda31紣睐꼰綛\ue379".toCharArray(), 95467L, (int)-1234806937L);
      yc[69] = hD("\ufbcf⁎ꓼ崷鉖푦丘秵騪聕\uf59e嚋\ue57c⋹㺊횊䩆埮\uebde䛲Ǩꈲ쉟싽\ue732濶ꈸ㧔\udb4d".toCharArray(), 44575L, 705352307);
      yc[70] = hD("\ue847潈듊縲ӥ뛫儣\ue0c5西庌".toCharArray(), 31796L, (int)583284185L);
      yc[71] = hD("业猼\ufde3\ue672\u244d帛看\udf3cഩ嚮Ắ㜢䳭㖶璀燚ಇᮼ\ue055⮳\uef99\uf1b6흵".toCharArray(), 18247L, (int)-1512786758L);
      yc[(int)72L] = hD("\uf50cꋉ싚\u0604湿\ue90b\udf12볜\uee59".toCharArray(), 4029L, (int)-702817544L);
      yc[73] = hD("嚃쵻୧ᵧ鬤\uf66f辜\u242aᲘ寙姉㞴䉠㽧\ue3bb佛".toCharArray(), 11388L, (int)311711328L);
   }
}
