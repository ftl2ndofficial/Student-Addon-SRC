import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ColorSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class DripstoneESP1 extends Module {
   private final SettingGroup qo = this.settings.createGroup("Stalactite ESP");
   private final SettingGroup Fo = this.settings.createGroup("Stalagmite ESP");
   private final SettingGroup zg = this.settings.createGroup("Threading");
   private final SettingGroup mT = this.settings.createGroup("Notifications");
   private final Setting<SettingColor> De = this.qo
      .add(((Builder)new Builder().name("esp-color")).defaultValue(new SettingColor(128, 128, (int)128L, (int)100L)).build());
   private final Setting<ShapeMode> d = this.qo
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("shape-mode"))
               .defaultValue(ShapeMode.Both))
            .build()
      );
   private final Setting<Boolean> Cc = this.qo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("tracers"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<SettingColor> hg = this.qo
      .add(((Builder)((Builder)new Builder().name("tracer-color")).defaultValue(new SettingColor(128, 128, 128, (int)200L)).visible(this.Cc::get)).build());
   private final Setting<Integer> xm = this.qo
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("min-length"))
               .defaultValue((int)4L))
            .min(4)
            .max(16)
            .build()
      );
   private final Setting<SettingColor> dg = this.Fo
      .add(((Builder)new Builder().name("esp-color")).defaultValue(new SettingColor((int)160L, 160, (int)160L, 100)).build());
   private final Setting<ShapeMode> lV = this.Fo
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("shape-mode"))
               .defaultValue(ShapeMode.Both))
            .build()
      );
   private final Setting<Boolean> bZ = this.Fo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("tracers"))
               .defaultValue(true))
            .build()
      );
   private final Setting<SettingColor> sG = this.Fo
      .add(
         ((Builder)((Builder)new Builder().name("tracer-color")).defaultValue(new SettingColor((int)160L, 160, (int)160L, (int)200L)).visible(this.bZ::get))
            .build()
      );
   private final Setting<Integer> EX = this.Fo
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("min-length"))
               .defaultValue(8))
            .min(4)
            .max((int)16L)
            .build()
      );
   private final Setting<Boolean> va = this.mT
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("notifications"))
               .defaultValue(true))
            .build()
      );
   private final Setting<DripstoneESP2> xo = this.mT
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("notification-mode"))
                  .defaultValue(DripstoneESP2.ft))
               .visible(this.va::get))
            .build()
      );
   private final Setting<Integer> iS = this.mT
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("notification-length"))
                  .defaultValue((int)8L))
               .min((int)4L)
               .max(20)
               .visible(this.va::get))
            .build()
      );
   private final Setting<Boolean> uy = this.zg
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("enable-threading"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> ka = this.zg
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("thread-pool-size"))
                  .defaultValue(2))
               .min(1)
               .max(8)
               .visible(this.uy::get))
            .build()
      );
   private final Set<BlockPos> sO = ConcurrentHashMap.newKeySet();
   private final Set<BlockPos> N = ConcurrentHashMap.newKeySet();
   private ExecutorService Cl;
   private static String[] lK = new String[(int)22L];

   public DripstoneESP1() {
      super(StudentAddon3.tq, "DripstoneESP", "ESP for long dripstones with tracers and threading.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         if ((Boolean)this.uy.get()) {
            this.Cl = Executors.newFixedThreadPool((Integer)this.ka.get());
         }

         this.sO.clear();
         this.N.clear();

         for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
            if (b instanceof WorldChunk a) {
               if ((Boolean)this.uy.get()) {
                  this.Cl.submit(() -> this.kt(a));
               } else {
                  this.kt(a);
               }
            }
         }
      }
   }

   public void onDeactivate() {
      if (this.Cl != null) {
         this.Cl.shutdown();
         this.Cl = null;
      }

      this.sO.clear();
      this.N.clear();
   }

   @EventHandler
   private void kq(ChunkDataEvent event) {
      if ((Boolean)this.uy.get() && this.Cl != null) {
         this.Cl.submit(() -> this.kt(a.chunk()));
      } else {
         this.kt(a.chunk());
      }
   }

   @EventHandler
   private void kr(BlockUpdateEvent event) {
      Runnable b = () -> {
         if (a.newState.method_27852(Blocks.POINTED_DRIPSTONE)) {
            for (int g = (int)-2L; g <= (int)2L; g++) {
               for (int f = -2; f <= (int)2L; f++) {
                  for (int e = -16; e <= 16; e++) {
                     BlockPos c = a.pos.add(g, e, f);
                     BlockState d = this.mc.world.method_8320(c);
                     if (this.ku(d)) {
                        DripstoneESP3 ax = this.kw(c);
                        if (ax != null && ax.yp >= (Integer)this.xm.get() && this.sO.add(ax.cg)) {
                           this.ky("Stalactite", c, ax.yp);
                        }
                     }

                     if (this.kv(d)) {
                        DripstoneESP bx = this.kx(c);
                        if (bx != null && bx.yf >= (Integer)this.EX.get() && this.N.add(bx.om)) {
                           this.ky("Stalagmite", c, bx.yf);
                        }
                     }
                  }
               }
            }
         }
      };
      if ((Boolean)this.uy.get() && this.Cl != null) {
         this.Cl.submit(b);
      } else {
         b.run();
      }
   }

   @EventHandler
   private void ks(Render3DEvent event) {
      for (BlockPos c : this.sO) {
         double a = this.mc.player.method_33571().squaredDistanceTo(c.method_10263() + 0.5, c.method_10264() + 0.5, c.method_10260() + 0.5);
         if (!(a > 10000.0)) {
            Color b = new Color((Color)this.De.get());
            g.renderer.box(c, b, b, (ShapeMode)this.d.get(), (int)0L);
            if ((Boolean)this.Cc.get()) {
               g.renderer
                  .line(
                     RenderUtils.center.x,
                     RenderUtils.center.y,
                     RenderUtils.center.z,
                     c.method_10263() + 0.5,
                     c.method_10264() + 0.5,
                     c.method_10260() + 0.5,
                     (Color)this.hg.get()
                  );
            }
         }
      }

      for (BlockPos f : this.N) {
         double d = this.mc.player.method_33571().squaredDistanceTo(f.method_10263() + 0.5, f.method_10264() + 0.5, f.method_10260() + 0.5);
         if (!(d > 10000.0)) {
            Color e = new Color((Color)this.dg.get());
            g.renderer.box(f, e, e, (ShapeMode)this.lV.get(), (int)0L);
            if ((Boolean)this.bZ.get()) {
               g.renderer
                  .line(
                     RenderUtils.center.x,
                     RenderUtils.center.y,
                     RenderUtils.center.z,
                     f.method_10263() + 0.5,
                     f.method_10264() + 0.5,
                     f.method_10260() + 0.5,
                     (Color)this.sG.get()
                  );
            }
         }
      }
   }

   private void kt(WorldChunk chunk) {
      int i = h.method_12004().getStartX();
      int j = h.method_12004().getStartZ();
      int k = h.method_31607();
      int l = k + h.method_31605();

      for (int g = i; g < i + (int)16L; g++) {
         for (int f = j; f < j + (int)16L; f++) {
            for (int e = k; e < l; e++) {
               BlockPos c = new BlockPos(g, e, f);
               BlockState d = h.method_8320(c);
               if (this.ku(d)) {
                  DripstoneESP3 a = this.kw(c);
                  if (a != null && a.yp >= (Integer)this.xm.get()) {
                     this.sO.add(a.cg);
                  }
               } else if (this.kv(d)) {
                  DripstoneESP b = this.kx(c);
                  if (b != null && b.yf >= (Integer)this.EX.get()) {
                     this.N.add(b.om);
                  }
               }
            }
         }
      }
   }

   private boolean ku(BlockState state) {
      return (boolean)(a.method_27852(Blocks.POINTED_DRIPSTONE)
            && a.method_28498(Properties.VERTICAL_DIRECTION)
            && a.method_11654(Properties.VERTICAL_DIRECTION) == Direction.DOWN
         ? true
         : (int)0L);
   }

   private boolean kv(BlockState state) {
      return a.method_27852(Blocks.POINTED_DRIPSTONE)
         && a.method_28498(Properties.VERTICAL_DIRECTION)
         && a.method_11654(Properties.VERTICAL_DIRECTION) == Direction.UP;
   }

   private DripstoneESP3 kw(BlockPos tipPos) {
      if (this.mc.world == null) {
         return null;
      }

      int b = 0;
      BlockPos c = a;
      BlockPos d = a;

      while (c.method_10264() >= this.mc.world.method_31607() && this.ku(this.mc.world.method_8320(c))) {
         b++;
         d = c;
         c = c.down();
      }

      return b > 0 ? new DripstoneESP3(b, d) : null;
   }

   private DripstoneESP kx(BlockPos tipPos) {
      if (this.mc.world == null) {
         return null;
      }

      int b = 0;
      BlockPos c = a;
      BlockPos d = a;

      while (c.method_10264() < (int)320L && this.kv(this.mc.world.method_8320(c))) {
         b++;
         d = c;
         c = c.up();
      }

      return b > 0 ? new DripstoneESP(b, d) : null;
   }

   private void ky(String type, BlockPos pos, int length) {
      if ((Boolean)this.va.get() && c >= (Integer)this.iS.get()) {
         Object[] var10001 = new Object[]{a, null, null, null, null};
         var10001[(int)1L] = b.method_10263();
         var10001[2] = b.method_10264();
         var10001[3] = b.method_10260();
         var10001[(int)4L] = c;
         String d = String.format("%s found at [%d, %d, %d] (len: %d)", var10001);
         String e = a + c;
         if (this.xo.get() == DripstoneESP2.xc || this.xo.get() == DripstoneESP2.ft) {
            Object[] var10002 = new Object[(int)1L];
            var10002[0] = d;
            this.info("(highlight)%s", var10002);
         }

         if (this.xo.get() == DripstoneESP2.xF || this.xo.get() == DripstoneESP2.ft) {
            this.mc
               .getToastManager()
               .add(new meteordevelopment.meteorclient.utils.render.MeteorToast.Builder("DripstoneESP").text(e).icon(Items.POINTED_DRIPSTONE).build());
         }
      }
   }

   private static CallSite kC(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = " (";
      var10004[1] = ")";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      kE();
   }

   private static String kD(char[] var0, long var1, int var3) {
      int var4 = 1796669556 ^ var3;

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

   private static void kE() {
      lK[0] = kD("歮뾳".toCharArray(), 50393L, 1638487345);
      lK[1] = kD("ן".toCharArray(), 46981L, -1483666541);
      lK[(int)2L] = kD("촇辖\uf2b6\ue879ຓ뎰䅐칋躸褨귮㋋ꙧ\uf108뺚楃\u1a9d蟞擲\ued1b\uecd5늸⧲Ⲋ\ueff8좑욶숺䂳々綞ᴺ攌뒈".toCharArray(), 53426L, -1446589490);
      lK[3] = kD("㦚賷풧컴\u0e3cݩ륏傈悕␟\ue307\uf3de㪞".toCharArray(), 39298L, (int)1516410718L);
      lK[(int)4L] = kD("冼\uf0b1慢䊯튏姁ᢙ磉퓛鍌ⅸ䍟".toCharArray(), 49427L, (int)-27491429L);
      lK[5] = kD("\uefc6世䢖╶\ue1d2溜놌튎\uf538㻀矠䵅⮭".toCharArray(), 11047L, 1838886210);
      lK[(int)6L] = kD("祭\uf868\uf66c鈢雨\udac8剰鳈軼钧".toCharArray(), 11488L, (int)1538479360L);
      lK[(int)7L] = kD("\uda3d\udca2䵂\ue346ꁗ⠪ﬂÐꉈ".toCharArray(), 89809L, 1119483044);
      lK[(int)8L] = kD("뚴灳苣㩌험쏧請잤沇ꢕ偱獍".toCharArray(), 82250L, (int)1277155648L);
      lK[9] = kD("톐\uf2f9ꜿ纗쇑黺ဋ竈褘ᚪ".toCharArray(), 5200L, (int)961391463L);
      lK[(int)10L] = kD("㷳૪峦쪺庢흾枭﹦䩩\uf4c0ꇱ\u0601鞱◣\ue48b븱螲紁뤾".toCharArray(), 82650L, -2101966989);
      lK[11] = kD("젩큅춻\ud9fd憘רּ㩪\uf6b3Ʀ\uf1ef„豪麸᪦铑⑸".toCharArray(), 48677L, 1171977654);
      lK[12] = kD(
         "䇕簎陯浧\ue9c8࣒醵㬇랖\u0004컵悼䨾㹹䎽\uf366먎垬딣㣜턒\ude78\ueeec雷㨫\uf030\uea4a≗袜乩殭˾ꋛ\ue814М\uea90╌ഔ䀁\u0b53\udc18话肂홍셋쿜䋊闆佚㟒Ҙ".toCharArray(), 2355L, (int)-1223986462L
      );
      lK[(int)13L] = kD("\uf4e2כֿ믗❀釂⯗ʽ".toCharArray(), 37664L, 230633022);
      lK[14] = kD("쓸⡥ﷸ\ue196辕撓ᘢ䃗뗷甦犆䈦\udeef鸄ᱤ\ue4fa".toCharArray(), 26975L, 277085577);
      lK[15] = kD("尧箿\ued37闯急בֿ涂鼶릚㙜碻檮溏ꓝ".toCharArray(), 5607L, (int)56470361L);
      lK[16] = kD("삓뗹큓❋\uf2ed呚懺甶\ue07e㙸呋楊튍弿".toCharArray(), 2363L, (int)1329581276L);
      lK[17] = kD("㕦\ud826瓖迊伊Ԅ䄅脆悎ⷀ洰貵㴿".toCharArray(), 16791L, 823978266);
      lK[(int)18L] = kD("뀴\uebd9䄰\ud9aeᄇ즹镏丱椟".toCharArray(), 86663L, (int)1772485112L);
      lK[(int)19L] = kD("ắꆖ\ue21aꄊչ⋾⬍蹶\udabb腀者㸡ῑ徐桁켫耲".toCharArray(), 14016L, (int)71541597L);
      lK[20] = kD("룹锽憿韏鷟硒୫禎㠸뿊".toCharArray(), 68625L, 2112928599);
      lK[(int)21L] = kD("韗蠕┻\ud843⏞퓴趂뤶ࣻ༺".toCharArray(), 38968L, 1600665492);
   }
}
