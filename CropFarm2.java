import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BeetrootsBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class CropFarm2 extends Module {
   private final SettingGroup xh = this.settings.getDefaultGroup();
   private final SettingGroup En = this.settings.createGroup("Rotation");
   private final Setting<CropFarm> oP = this.xh
      .add(((Builder)((Builder)((Builder)new Builder().name("crop-type")).description("Which crop to farm.")).defaultValue(CropFarm.px)).build());
   private final Setting<Boolean> kB = this.xh
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("use-bone-meal"))
                  .description("Auto use bone meal on young crops."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> bP = this.xh
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("bone-meal-delay"))
                  .description("Ticks between each bone meal use."))
               .defaultValue(2))
            .min(0)
            .max(20)
            .sliderMax(20)
            .build()
      );
   private final Setting<Boolean> rT = this.xh
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-till"))
                  .description("Auto till dirt/grass with hoe before planting."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> rZ = this.xh
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-drop"))
                  .description("Auto drop harvested crops."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Double> hy = this.xh
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("range"))
               .description("Block interaction range."))
            .defaultValue(4.5)
            .min(1.0)
            .max(6.0)
            .sliderMax(6.0)
            .build()
      );
   private final Setting<Double> gZ = this.xh
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("delay"))
               .description("Ticks between each action."))
            .defaultValue(1.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Boolean> be = this.En
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Rotate toward block before interacting."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> Gl = this.En
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("silent-rotate"))
                     .description("Send rotation packet only, no visual change."))
                  .defaultValue(Boolean.valueOf((boolean)((int)0L))))
               .visible(this.be::get))
            .build()
      );
   private CropFarm1 ak = CropFarm1.jn;
   private int sI = (int)0L;
   private boolean qL = (boolean)((int)0L);
   private int vl = 0;
   private static String[] bc = new String[21];

   public CropFarm2() {
      super(StudentAddon3.Df, "CropFarm", "Auto till, plant, bonemeal, and harvest crops.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.ak = CropFarm1.jn;
         this.sI = (int)0L;
         this.qL = false;
         this.vl = 0;
      }
   }

   @EventHandler
   private void jp(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.qL) {
            this.jG();
         } else if (this.sI > 0) {
            this.sI -= (int)1L;
         } else {
            this.jI(Items.BONE_MEAL, (int)4L);
            switch (this.ak) {
               case jn:
                  if (!(Boolean)this.rT.get()) {
                     this.ak = CropFarm1.zl;
                     return;
                  }

                  List<BlockPos> a = this.jq();
                  if (!a.isEmpty()) {
                     this.jx(a.get(0));
                  } else {
                     this.ak = CropFarm1.zl;
                  }
                  break;
               case zl:
                  List<BlockPos> b = this.jr();
                  if (!b.isEmpty()) {
                     this.jy(b.get(0));
                  } else {
                     this.ak = this.kB.get() ? CropFarm1.pv : CropFarm1.rA;
                  }
                  break;
               case pv:
                  List<BlockPos> c = this.js();
                  if (!c.isEmpty()) {
                     this.jz(c.get(0));
                  } else {
                     this.ak = CropFarm1.rA;
                  }
                  break;
               case rA:
                  List<BlockPos> d = this.jt();
                  if (!d.isEmpty()) {
                     this.jA(d.get(0));
                     if ((Boolean)this.rZ.get()) {
                        this.qL = (boolean)((int)1L);
                        this.vl = (int)2L;
                     }
                  } else {
                     this.ak = CropFarm1.jn;
                  }
            }
         }
      }
   }

   private List<BlockPos> jq() {
      List<BlockPos> g = new ArrayList<>();
      BlockPos h = this.mc.player.method_24515();
      int i = (int)Math.ceil((Double)this.hy.get());

      for (int f = -i; f <= i; f++) {
         for (int e = (int)-2L; e <= (int)1L; e++) {
            for (int d = -i; d <= i; d++) {
               BlockPos a = h.add(f, e, d);
               if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(a)) > (Double)this.hy.get())) {
                  BlockState b = this.mc.world.method_8320(a);
                  if (this.jw(b)) {
                     BlockState c = this.mc.world.method_8320(a.up());
                     if (c.method_26215() && this.jC() != (int)-1L) {
                        g.add(a);
                     }
                  }
               }
            }
         }
      }

      return g;
   }

   private List<BlockPos> jr() {
      List<BlockPos> g = new ArrayList<>();
      BlockPos h = this.mc.player.method_24515();
      int i = (int)Math.ceil((Double)this.hy.get());

      for (int f = -i; f <= i; f++) {
         for (int e = (int)-2L; e <= (int)1L; e++) {
            for (int d = -i; d <= i; d++) {
               BlockPos a = h.add(f, e, d);
               if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(a)) > (Double)this.hy.get())) {
                  BlockState b = this.mc.world.method_8320(a);
                  if (b.method_27852(Blocks.FARMLAND)) {
                     BlockState c = this.mc.world.method_8320(a.up());
                     if (c.method_26215() && this.jD() != (int)-1L) {
                        g.add(a);
                     }
                  }
               }
            }
         }
      }

      return g;
   }

   private List<BlockPos> js() {
      List<BlockPos> f = new ArrayList<>();
      BlockPos g = this.mc.player.method_24515();
      int h = (int)Math.ceil((Double)this.hy.get());

      for (int e = -h; e <= h; e++) {
         for (int d = (int)-2L; d <= (int)2L; d++) {
            for (int c = -h; c <= h; c++) {
               BlockPos a = g.add(e, d, c);
               if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(a)) > (Double)this.hy.get())) {
                  BlockState b = this.mc.world.method_8320(a);
                  if (this.ju(b) && !this.jv(b)) {
                     f.add(a);
                  }
               }
            }
         }
      }

      return f;
   }

   private List<BlockPos> jt() {
      List<BlockPos> f = new ArrayList<>();
      BlockPos g = this.mc.player.method_24515();
      int h = (int)Math.ceil((Double)this.hy.get());

      for (int e = -h; e <= h; e++) {
         for (int d = (int)-2L; d <= 2; d++) {
            for (int c = -h; c <= h; c++) {
               BlockPos a = g.add(e, d, c);
               if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(a)) > (Double)this.hy.get())) {
                  BlockState b = this.mc.world.method_8320(a);
                  if (this.ju(b) && this.jv(b)) {
                     f.add(a);
                  }
               }
            }
         }
      }

      return f;
   }

   private boolean ju(BlockState state) {
      return (boolean)(switch ((CropFarm)this.oP.get()) {
         case px -> a.method_27852(Blocks.WHEAT);
         case jN -> a.method_27852(Blocks.CARROTS);
         case oh -> a.method_27852(Blocks.POTATOES);
         case gx -> a.method_27852(Blocks.BEETROOTS);
         case yP -> !a.method_27852(Blocks.WHEAT) && !a.method_27852(Blocks.CARROTS) && !a.method_27852(Blocks.POTATOES) && !a.method_27852(Blocks.BEETROOTS)
            ? (int)0L
            : (int)1L;
      });
   }

   private boolean jv(BlockState state) {
      Block c = b.method_26204();
      if (c instanceof CropBlock a) {
         return a.isMature(b);
      } else if (c instanceof BeetrootsBlock) {
         return (boolean)(b.method_11654(BeetrootsBlock.AGE) >= 3 ? (int)1L : false);
      } else {
         return (boolean)((int)0L);
      }
   }

   private boolean jw(BlockState state) {
      return (boolean)(!a.method_27852(Blocks.DIRT)
            && !a.method_27852(Blocks.GRASS_BLOCK)
            && !a.method_27852(Blocks.COARSE_DIRT)
            && !a.method_27852(Blocks.ROOTED_DIRT)
         ? false
         : (int)1L);
   }

   private void jx(BlockPos target) {
      int b = this.jC();
      if (b != (int)-1L) {
         int c = this.mc.player.method_31548().getSelectedSlot();
         this.mc.player.method_31548().setSelectedSlot(b);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(b));
         this.jB(a);
         BlockHitResult d = new BlockHitResult(Vec3d.ofCenter(a), Direction.UP, a, false);
         this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, d);
         this.mc.player.method_6104(Hand.MAIN_HAND);
         this.mc.player.method_31548().setSelectedSlot(c);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(c));
         this.sI = ((Double)this.gZ.get()).intValue();
      }
   }

   private void jy(BlockPos farmland) {
      BlockPos b = a.up();
      int c = this.jD();
      if (c != (int)-1L) {
         int d = this.mc.player.method_31548().getSelectedSlot();
         this.mc.player.method_31548().setSelectedSlot(c);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(c));
         this.jB(a);
         BlockHitResult e = new BlockHitResult(Vec3d.ofCenter(a), Direction.UP, a, (boolean)((int)0L));
         this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, e);
         this.mc.player.method_6104(Hand.MAIN_HAND);
         this.mc.player.method_31548().setSelectedSlot(d);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(d));
         this.sI = ((Double)this.gZ.get()).intValue();
      }
   }

   private void jz(BlockPos target) {
      int b = this.jF();
      if (b != (int)-1L) {
         int c = this.mc.player.method_31548().getSelectedSlot();
         this.mc.player.method_31548().setSelectedSlot(b);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(b));
         this.jB(a);
         BlockHitResult d = new BlockHitResult(Vec3d.ofCenter(a), Direction.UP, a, false);
         this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, d);
         this.mc.player.method_6104(Hand.MAIN_HAND);
         this.mc.player.method_31548().setSelectedSlot(c);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(c));
         this.sI = (Integer)this.bP.get();
      }
   }

   private void jA(BlockPos target) {
      this.jB(a);
      this.mc.interactionManager.attackBlock(a, Direction.UP);
      this.mc.player.method_6104(Hand.MAIN_HAND);
      this.sI = ((Double)this.gZ.get()).intValue();
   }

   private void jB(BlockPos target) {
      if ((Boolean)this.be.get()) {
         Vec3d b = Vec3d.ofCenter(a);
         float c = (float)Rotations.getYaw(b);
         float d = (float)Rotations.getPitch(b);
         if ((Boolean)this.Gl.get()) {
            Rotations.rotate(c, d, (int)0L, null);
         } else {
            this.mc.player.method_36456(c);
            this.mc.player.method_36457(d);
            Rotations.rotate(c, d, 0, null);
         }
      }
   }

   private int jC() {
      for (int b = 0; b < (int)9L; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.getItem() instanceof HoeItem) {
            return b;
         }
      }

      return -1;
   }

   private int jD() {
      Item b = this.jE();
      if (b == null) {
         return (int)-1L;
      }

      for (int a = 0; a < (int)9L; a++) {
         if (this.mc.player.method_31548().method_5438(a).isOf(b)) {
            return a;
         }
      }

      return (int)-1L;
   }

   private Item jE() {
      return switch ((CropFarm)this.oP.get()) {
         case px -> Items.WHEAT_SEEDS;
         case jN -> Items.CARROT;
         case oh -> Items.POTATO;
         case gx -> Items.BEETROOT_SEEDS;
         case yP -> {
            for (int b = (int)0L; b < (int)9L; b++) {
               ItemStack a = this.mc.player.method_31548().method_5438(b);
               if (a.isOf(Items.WHEAT_SEEDS) || a.isOf(Items.CARROT) || a.isOf(Items.POTATO) || a.isOf(Items.BEETROOT_SEEDS)) {
                  yield a.getItem();
               }
            }

            yield null;
         }
      };
   }

   private int jF() {
      for (int a = 0; a < (int)9L; a++) {
         if (this.mc.player.method_31548().method_5438(a).isOf(Items.BONE_MEAL)) {
            return a;
         }
      }

      return -1;
   }

   private void jG() {
      if (this.vl > 0) {
         this.vl--;
      } else {
         boolean f = false;

         for (int e = (int)0L; e < this.mc.player.method_31548().method_5439(); e++) {
            ItemStack c = this.mc.player.method_31548().method_5438(e);
            if (!c.isEmpty() && this.jH(c)) {
               int d = (int)-1L;

               for (int b = 0; b < this.mc.player.field_7512.slots.size(); b++) {
                  Slot a = (Slot)this.mc.player.field_7512.slots.get(b);
                  if (a.inventory == this.mc.player.method_31548() && a.getIndex() == e) {
                     d = b;
                     break;
                  }
               }

               if (d != (int)-1L) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, d, 1, SlotActionType.THROW, this.mc.player);
                  f = true;
                  this.vl = (int)3L;
                  break;
               }
            }
         }

         if (!f) {
            this.qL = false;
         }
      }
   }

   private boolean jH(ItemStack stack) {
      return (boolean)(switch ((CropFarm)this.oP.get()) {
         case px -> a.isOf(Items.WHEAT);
         case jN -> a.isOf(Items.CARROT);
         case oh -> a.isOf(Items.POTATO);
         case gx -> a.isOf(Items.BEETROOT);
         case yP -> !a.isOf(Items.WHEAT) && !a.isOf(Items.CARROT) && !a.isOf(Items.POTATO) && !a.isOf(Items.BEETROOT) ? (int)0L : 1;
      });
   }

   private void jI(Item targetItem, int minAmount) {
      int j = (int)0L;

      for (int b = 0; b < 9; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.isOf(h)) {
            j += a.getCount();
         }
      }

      if (j <= i) {
         for (int g = 9; g < this.mc.player.method_31548().method_5439(); g++) {
            ItemStack e = this.mc.player.method_31548().method_5438(g);
            if (!e.isEmpty() && e.isOf(h)) {
               int f = (int)-1L;

               for (int d = 0; d < this.mc.player.field_7512.slots.size(); d++) {
                  Slot c = (Slot)this.mc.player.field_7512.slots.get(d);
                  if (c.inventory == this.mc.player.method_31548() && c.getIndex() == g) {
                     f = d;
                     break;
                  }
               }

               if (f != -1) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, f, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
                  break;
               }
            }
         }
      }
   }

   static {
      jK();
   }

   private static String jJ(char[] var0, long var1, int var3) {
      int var4 = (int)-1420090709L ^ var3;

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

   private static void jK() {
      bc[0] = jJ("졐ᐶ㘶왈턮詓砿ԓ芢焍䚚闒⬎撩䄀팈凊Z\uff00\ue584ᰔ蒀㔞헫\uf772骿ﱗᵐ䓻\uf73f腝섺嗂\uf0c2춝\uf75e횖獍\uf743\uec96㑂㭋⧓㢅ә앁".toCharArray(), 25325L, 2056386791);
      bc[(int)1L] = jJ("뺷旺卮㜔㟜蛩꙼窈\uf74d䕙몂씞㌮ᗻꦻ\uea7c졌沜鳾硻僖孍ⁱ妯鋮䎗".toCharArray(), 73570L, (int)-1291600161L);
      bc[2] = jJ("됴㌤붮Ě䡪Ǿ\ud8d9\ud9c9".toCharArray(), 21737L, (int)966576802L);
      bc[(int)3L] = jJ("\ue8ff\uf632آ鍮嘓\udd91䉳쩕偗ᓏꖯⷿ鵨".toCharArray(), 91530L, (int)1720746214L);
      bc[(int)4L] = jJ("⑉粮羲洌╹믓\udbe4聨짏".toCharArray(), 56456L, -1704983494);
      bc[5] = jJ("贞＂ꆱ浀ꗵ炍ꄌ앒ꬨఈ聎ꅚ뤂䵝칋㦞\ue4fb愗ꁓ人ポ坃當㧰䂐\uf4f1".toCharArray(), 30571L, 711828426);
      bc[6] = jJ("漌㑺峴ஒ⯈에∓圆禕葴献踾蹑䁌턷".toCharArray(), 54646L, 1170135225);
      bc[(int)7L] = jJ("④헓䖕뷓蘩瀣\ue367ԗ굉".toCharArray(), 66164L, (int)-2125648416L);
      bc[(int)8L] = jJ("酲\ud96e链䙮\uf599치".toCharArray(), 81278L, -454280832);
      bc[(int)9L] = jJ("ѥ娄蕓▊誆ت眠䳚ꊅ杠ꥻ\udcaa캣".toCharArray(), 9244L, 1259845966);
      bc[(int)10L] = jJ("燋⤾刖쇬挴쀪뾅᫂社⯛쑄₵鐩ᎍ堲ညꍓ끝꽺\uda98ᡒ섗㽏穸ᾏ\uef33뷝ếֿ⣏⾐쩯⠏ﾃ".toCharArray(), 31839L, (int)273441058L);
      bc[(int)11L] = jJ("ӷ\uf1e7䎈\uf708檇샥↮\uf379Ⰸ엪韸涚캟\uf339ʖ홀ด◕쉩\uf2fa魘固졺ѱ".toCharArray(), 88695L, -285077063);
      bc[(int)12L] = jJ("괥ﳮᔒŀ諄䩱鼇䡛놓ࡣ阺ಿ촐㙮䮀솫ဓ櫟㽴鋐ᣙ沈跻莚텹㦕䈒ਜ਼ﵝ톳⠺턟複燀빜ꠙ\u1941\ue4c6㾂耇鬋\ue09b浅ꯋ福ꄁ".toCharArray(), 95888L, (int)-1584428777L);
      bc[(int)13L] = jJ("榡ꥴ앶\uebcc\u086b⚓ן\uf02b櫐".toCharArray(), 22325L, (int)1786297920L);
      bc[14] = jJ("驤ר᪡젬䞝庇裕蔺Ờꖎ\ue98a兎ᕲ䑍凫틞婻㲑눒斝瘳逓妛鯟ꞓꔼ쬚鑷\u009c捨\udbac⣚﵄".toCharArray(), 33161L, 2104195088);
      bc[(int)15L] = jJ("煄ឞ䞨ᜬ䤀".toCharArray(), 23054L, 915655065);
      bc[16] = jJ("ꭲ㠠㠒䫒\uf8b8놊苖鳃ꃤ슎\uf6ff絽푫헭ꈜ䩓ጻ圐쒽젿\ue656ᳰ妐㗰儉桸\uf17a谲ឲ︫\uf4bb췭篁潂ఖ摒ݙ̂໐".toCharArray(), 44788L, 1268792851);
      bc[17] = jJ("㗣䉴㰬볏ဟ㕧ꑱ䴓毺\ue479훣굴싁墝⣎ᩮ㣗ꝶ蘛謧ᡗ빒\uf1f0ϳ⁂罵鷺凑柰쒟읈㫶祈졈麃⪋藌豎Ⰶ\u171eߕ\ueb48⣏絅".toCharArray(), 92612L, 1162951293);
      bc[(int)18L] = jJ("䓗䋿\uf0cbꆌ⬇孽៍⩍㤳ଋ覮\uf30f贐눝袸愎\uf5e9호꙼".toCharArray(), 64660L, -295904478);
      bc[19] = jJ("ﴩ魼疂迾璥".toCharArray(), 1943L, (int)1278892369L);
      bc[20] = jJ("훛曋㝽쭟秂휬昬\uf2ca".toCharArray(), 89840L, -1854165174);
   }
}
