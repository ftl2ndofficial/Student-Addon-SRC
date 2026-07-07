import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ColorSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.KelpBlock;
import net.minecraft.block.KelpPlantBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class KelpESP extends Module {
   private final SettingGroup Fc = this.settings.createGroup("General");
   private final SettingGroup pO = this.settings.createGroup("Performance");
   private final Setting<SettingColor> sU = this.Fc
      .add(
         ((Builder)((Builder)new Builder().name("esp-color")).description("Kelp ESP box color"))
            .defaultValue(new SettingColor((int)0L, (int)255L, (int)0L, (int)100L))
            .build()
      );
   private final Setting<ShapeMode> K = this.Fc
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("shape-mode"))
                  .description("Kelp ESP box render mode"))
               .defaultValue(ShapeMode.Lines))
            .build()
      );
   private final Setting<Boolean> kT = this.Fc
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("chat-feedback"))
                  .description("Announce flagged kelp chunks in chat"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> pE = this.pO
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("scan-delay"))
                  .description("Milliseconds giữa các lần scan"))
               .defaultValue((int)150L))
            .range(50, (int)2000L)
            .sliderRange((int)50L, (int)2000L)
            .build()
      );
   private final Setting<Integer> qY = this.pO
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("max-concurrent-scans"))
                  .description("Số chunk scan đồng thời tối đa"))
               .defaultValue(3))
            .range((int)1L, 8)
            .sliderRange(1, (int)8L)
            .build()
      );
   private final Set<ChunkPos> Ap = ConcurrentHashMap.newKeySet();
   private final Set<ChunkPos> BE = ConcurrentHashMap.newKeySet();
   private final ConcurrentHashMap<ChunkPos, Long> sJ = new ConcurrentHashMap<>();
   private final AtomicLong tR = new AtomicLong(0L);
   private ExecutorService yt;
   private volatile boolean h = false;
   private static String[] Do = new String[19];

   public KelpESP() {
      super(StudentAddon3.tq, "kelp-esp", "ESP for kelp chunks with suspicious patterns.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null) {
         this.Ap.clear();
         this.BE.clear();
         this.sJ.clear();
         this.tR.set(0L);
         this.h = true;
         this.yt = Executors.newFixedThreadPool(Math.max((int)1L, Runtime.getRuntime().availableProcessors() / 2), a -> {
            Thread b = new Thread(a, "KelpESP-Worker");
            b.setDaemon((boolean)((int)1L));
            b.setPriority((int)4L);
            return b;
         });
         this.yt.submit(() -> {
            try {
               for (Chunk c : meteordevelopment.meteorclient.utils.Utils.chunks()) {
                  if (!this.h) {
                     break;
                  }

                  if (c instanceof WorldChunk b) {
                     ChunkPos a = b.method_12004();
                     if (!this.BE.contains(a) && this.tR.get() < ((Integer)this.qY.get()).intValue()) {
                        this.yt.submit(() -> this.nC(b));
                     }

                     Thread.sleep(((Integer)this.pE.get()).intValue());
                  }
               }
            } catch (InterruptedException d) {
               Thread.currentThread().interrupt();
            }
         });
      }
   }

   public void onDeactivate() {
      this.h = false;
      if (this.yt != null) {
         this.yt.shutdownNow();
         this.yt = null;
      }

      this.Ap.clear();
      this.BE.clear();
      this.sJ.clear();
      this.tR.set(0L);
   }

   @EventHandler
   private void nz(ChunkDataEvent event) {
      if (this.h) {
         ChunkPos b = a.chunk().method_12004();
         if (!this.BE.contains(b)) {
            this.nB(a.chunk());
         }
      }
   }

   @EventHandler
   private void nA(BlockUpdateEvent event) {
      if (this.h && this.mc.world != null) {
         BlockPos c = b.pos;
         if (this.mc.world.method_22350(c) instanceof WorldChunk a) {
            ChunkPos f = a.method_12004();
            long g = System.currentTimeMillis();
            Long h = this.sJ.get(f);
            if (h == null || g - h >= 2000L) {
               this.sJ.put(f, g);
               this.BE.remove(f);
               this.nB(a);
            }
         }
      }
   }

   private void nB(Chunk chunk) {
      if (b instanceof WorldChunk a) {
         if (this.yt != null && !this.yt.isShutdown()) {
            if (this.tR.get() < ((Integer)this.qY.get()).intValue()) {
               this.yt.submit(() -> {
                  try {
                     Thread.sleep((Integer)this.pE.get() / 2);
                     this.nC(a);
                  } catch (InterruptedException ax) {
                     Thread.currentThread().interrupt();
                  }
               });
            }
         }
      }
   }

   private void nC(WorldChunk chunk) {
      if (this.h && a != null) {
         ChunkPos b = a.method_12004();
         if (!this.BE.contains(b)) {
            this.tR.incrementAndGet();

            try {
               this.BE.add(b);
               this.nD(a);
            } finally {
               this.tR.decrementAndGet();
            }
         }
      }
   }

   private void nD(WorldChunk chunk) {
      ChunkPos j = i.method_12004();
      this.Ap.remove(j);
      int k = j.getStartX();
      int l = j.getStartZ();
      int m = i.method_31607();
      int n = m + i.method_31605();
      int o = (int)0L;
      int p = (int)0L;

      for (int f = k; f < k + 16; f++) {
         for (int e = l; e < l + (int)16L; e++) {
            if (!this.h) {
               return;
            }

            int c = -1;
            int d = -1;

            for (int b = m; b < n; b++) {
               Block a = i.method_8320(new BlockPos(f, b, e)).method_26204();
               if (a instanceof KelpBlock || a instanceof KelpPlantBlock) {
                  if (c < 0) {
                     c = b;
                  }

                  d = b;
               }
            }

            if (c >= 0 && d - c + (int)1L >= 8) {
               o++;
               if (d == (int)62L) {
                  p++;
               }
            }
         }
      }

      if (o >= (int)10L && (double)p / o >= 0.6) {
         this.Ap.add(j);
         if ((Boolean)this.kT.get()) {
            int g = p;
            int h = o;
            this.mc.execute(() -> this.info("" + j + g + h, new Object[(int)0L]));
         }
      }
   }

   @EventHandler
   private void nE(Render3DEvent event) {
      if (this.mc.player != null) {
         Color c = new Color((Color)this.sU.get());
         Color d = new Color((Color)this.sU.get());

         for (ChunkPos a : this.Ap) {
            b.renderer.box(a.getStartX(), 63.0, a.getStartZ(), a.getStartX() + 16, 63.0, a.getStartZ() + 16, c, d, (ShapeMode)this.K.get(), (int)0L);
         }
      }
   }

   private static CallSite nK(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"§5[§dkelpEsp§5] §aChunk ", " flagged: ", "/", null};
      var10004[(int)3L] = " kelp tops at Y=62";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      nM();
   }

   private static String nL(char[] var0, long var1, int var3) {
      int var4 = (int)-563338893L ^ var3;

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

   private static void nM() {
      Do[0] = nL("쬻쬔\ufadf큷贁惘맏凂㜫더\uf6c8腠燛肟".toCharArray(), 11045L, (int)-1236055536L);
      Do[1] = nL("ⲝ鵈昆̷ӝꊶ졓䝴扰\ud935\ue87a\udd0c묟\ue5aa㙇\ue8e0桾팱蜱顚殼ﭷల\ue310ᗶ쭝嫉쵸풞ⱑ".toCharArray(), 7224L, -794786436);
      Do[2] = nL("ꠂ턘碔\ue279喂ꪷ쬓簞\uf003㒪쐟".toCharArray(), 14538L, -703571523);
      Do[3] = nL("\udca2\uf596簊䨟\udd53䗨쬜ﾇ".toCharArray(), 6483L, (int)706670505L);
      Do[(int)4L] = nL("⼑Ᾰ퇒\ue462ꠗᑂ\udb78눤\udafa孟⣼橮䟱適\ude43⡜㫼怞罴縈".toCharArray(), 22368L, -886694125);
      Do[(int)5L] = nL("퉡蓧촬骬꫱볓遵䞢홛䟙韒ᅾ㰫蠊ニ쿋\udb54菶䛓ܗ옏᧟ꢝⅷ溩⮓\ue7f5臬\uddbc豴\uf530㮟獈稏吃䴟".toCharArray(), 81796L, (int)-1290539460L);
      Do[6] = nL("库쟜\uf5ee\ueed3䏎㟰쥥\u18af棜⪟ꭤ綗\udeccᯬ\ue971鍳쳷잇".toCharArray(), 75457L, (int)1277802952L);
      Do[(int)7L] = nL("号仩ꆗ䫫戁첰쁫\ue8d8孝꣬".toCharArray(), 46422L, -1159166090);
      Do[(int)8L] = nL("柞䱔車㵤쓌ᮨ꽰갌㤘䄚㯜ʾ⮂䄽⑾Ԝ뚚\u12b6ꦚ\uebe7䷞恀䚾ί辬〨菶\uedfb\uf80d䧼".toCharArray(), 63627L, (int)1057832757L);
      Do[(int)9L] = nL("\uf6f3㟢䫣嬁\uf0a0൙ᓓ䵻⥩㔠".toCharArray(), 43018L, 620182592);
      Do[(int)10L] = nL("굳밪\uee8b錚ꥷ枢事袠丼".toCharArray(), 31501L, (int)-1069052950L);
      Do[(int)11L] = nL("⌟䠱룣⮳揳韣漣䜲뭞쯫쇾\uf118\ueb05".toCharArray(), 5803L, (int)1259220444L);
      Do[12] = nL("䊝༲\uebb2\udce3辚퍪클ῧ\uee03ﾈ摦湿嗌큮䓆뜚로鳚\ue809ᶳ毁칶\uee02⥗뜼灪읏攬⸬\u2434\u0e5d恶灏쁔쁑䀃䎎吔藊經彍\uf60f\uefc5䆘⁂".toCharArray(), 88553L, 268458504);
      Do[13] = nL("嫹ꊌꩄ竦礏㻄㝊".toCharArray(), 694L, 482467669);
      Do[14] = nL("瓺듲婪콃ᷤ龚ᤍ\uf307궼鮙\uf2c1ꝓ\u209e欍蛚ᬁ瑔蕚쌤ॻ㉑랺췓㝲".toCharArray(), 31735L, (int)2123646781L);
      Do[(int)15L] = nL("㽀㺭툊趦\ue14b檐갃\u2073뒒\ue40b".toCharArray(), 91436L, 1493086793);
      Do[(int)16L] = nL("寧".toCharArray(), 82659L, 1102075061);
      Do[(int)17L] = nL("䃨廦Ʃ㝤ப\ue386Ⱥ皣댺쯼㕹攟囋佸謁卯\ud81b鞶薑튻\ud8ebᝑﱵ戗".toCharArray(), 36549L, (int)486720553L);
      Do[18] = nL("쨹司谏\ud95f编\ue687\ue382뵐㣺\ue32c疺뫺Ø쾭\ue5f6퇂ꨎ鲉".toCharArray(), 95801L, 443912619);
   }
}
