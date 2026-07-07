import com.student.addon.mixin.IHandledScreen;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class StealItems1 extends Module {
   private final SettingGroup Ai = this.settings.getDefaultGroup();
   private final SettingGroup c = this.settings.createGroup("Rotation");
   private final Setting<Boolean> Ay = this.c
      .add(((Builder)((Builder)((Builder)new Builder().name("rotate")).description("Rotate toward chest before opening.")).defaultValue(true)).build());
   private final Setting<Boolean> wv = this.c
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("silent-rotate")).description("Send rotation packet only, no visual change."))
                  .defaultValue(false))
               .visible(this.Ay::get))
            .build()
      );
   private final Setting<Keybind> gL = this.Ai
      .add(
         ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                     .name("steal-key"))
                  .description("Nhan phim nay de steal."))
               .defaultValue(Keybind.none()))
            .build()
      );
   private final Setting<Boolean> ww = this.Ai
      .add(((Builder)((Builder)((Builder)new Builder().name("auto")).description("Tu dong steal lien tuc.")).defaultValue(false)).build());
   private final Setting<Boolean> Ep = this.Ai
      .add(((Builder)((Builder)((Builder)new Builder().name("move-hotbar")).description("Also move items from hotbar slots.")).defaultValue(false)).build());
   private final Setting<Boolean> ip = this.Ai
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("filter-mode")).description("Auto take/drop specific items from opened container."))
               .defaultValue(false))
            .build()
      );
   private final Setting<StealItems> fu = this.Ai
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("action"))
                     .description("Take or drop matched items."))
                  .defaultValue(StealItems.EI))
               .visible(this.ip::get))
            .build()
      );
   private final Setting<Boolean> fs = this.Ai
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("all")).description("Apply to all items in container, ignore item list."))
                  .defaultValue(Boolean.valueOf((boolean)((int)0L))))
               .visible(this.ip::get))
            .build()
      );
   private final Setting<List<Item>> mC = this.Ai
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                        .name("items"))
                     .description("Items to take/drop."))
                  .defaultValue(new ArrayList()))
               .visible(() -> (boolean)(this.ip.get() && !this.fs.get() ? true : (int)0L)))
            .build()
      );
   private final Setting<Boolean> dQ = this.Ai
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("auto-open")).description("Automatically open nearby chests/barrels/shulkers."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Double> lN = this.Ai
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("open-range"))
               .description("Search range for containers."))
            .defaultValue(4.0)
            .min(1.0)
            .max(8.0)
            .sliderMax(8.0)
            .build()
      );
   private final Setting<List<Block>> CK;
   private final Setting<Integer> ri;
   private boolean ej;
   private int xv;
   private int fF;
   private final Set<BlockPos> eK;
   private BlockPos zV;
   private int cr;
   private static String[] og = new String[(int)29L];

   public StealItems1() {
      super(StudentAddon3.Df, "steal-items", "Steals items from open GUI.");
      SettingGroup var10001 = this.Ai;
      meteordevelopment.meteorclient.settings.BlockListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
            .name("container-blocks"))
         .description("Block types to auto-open.");
      Block[] var10003 = new Block[(int)4L];
      var10003[(int)0L] = Blocks.CHEST;
      var10003[1] = Blocks.TRAPPED_CHEST;
      var10003[(int)2L] = Blocks.BARREL;
      var10003[3] = Blocks.SHULKER_BOX;
      this.CK = var10001.add(((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)var10002.defaultValue(Arrays.asList(var10003))).build());
      this.ri = this.Ai
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("open-delay"))
                     .description("Ticks delay between opening each container."))
                  .defaultValue(2))
               .min((int)0L)
               .max(20)
               .sliderMax(20)
               .build()
         );
      this.ej = false;
      this.xv = 0;
      this.fF = 0;
      this.eK = new HashSet<>();
      this.zV = null;
      this.cr = (int)0L;
   }

   public void onDeactivate() {
      this.eK.clear();
      this.zV = null;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.eK.clear();
         this.xv = (int)0L;
         this.zV = null;
         this.fF = 0;
         this.cr = (int)0L;
      }
   }

   @EventHandler
   private void tC(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (!(this.mc.currentScreen instanceof HandledScreen<?> a)) {
            if ((Boolean)this.dQ.get()) {
               if (this.zV != null) {
                  if (this.cr > 0) {
                     this.cr--;
                     return;
                  }

                  this.zV = null;
               }

               if (this.xv > 0) {
                  this.xv--;
               } else {
                  this.tE();
               }
            }
         } else {
            if ((Boolean)this.dQ.get() && this.zV != null) {
               this.eK.add(this.zV);
               BlockState d = this.mc.world.method_8320(this.zV);
               Block e = d.method_26204();
               if (e == Blocks.CHEST || e == Blocks.TRAPPED_CHEST) {
                  ChestType b = (ChestType)d.method_11654(ChestBlock.CHEST_TYPE);
                  Direction c = (Direction)d.method_11654(ChestBlock.FACING);
                  if (b == ChestType.LEFT) {
                     this.eK.add(this.zV.offset(c.rotateYClockwise()).toImmutable());
                  } else if (b == ChestType.RIGHT) {
                     this.eK.add(this.zV.offset(c.rotateYCounterclockwise()).toImmutable());
                  }
               }

               this.zV = null;
            }

            ScreenHandler i = a.method_17577();
            if (!(i instanceof PlayerScreenHandler)) {
               IHandledScreen j = (IHandledScreen)a;
               if ((Boolean)this.ip.get()) {
                  if (this.fF > 0) {
                     this.fF -= (int)1L;
                     if (this.fF == 0 && (Boolean)this.dQ.get()) {
                        this.mc.player.method_7346();
                     }
                  } else {
                     boolean f = this.tD(i);
                     if ((Boolean)this.dQ.get() && !f) {
                        this.fF = (int)3L;
                     }
                  }
               } else if ((Boolean)this.ww.get()) {
                  this.tF(i, j);
               } else {
                  boolean k = ((Keybind)this.gL.get()).isPressed();
                  if (!k) {
                     this.ej = false;
                  } else if (!this.ej) {
                     this.ej = (boolean)((int)1L);
                     this.tF(i, j);
                  }
               }
            }
         }
      }
   }

   private boolean tD(ScreenHandler handler) {
      int f = e.slots.size();
      int g = f - 36;
      boolean h = (boolean)((int)0L);

      for (int d = (int)0L; d < g; d++) {
         Slot a = (Slot)e.slots.get(d);
         ItemStack b = a.getStack();
         if (!b.isEmpty()) {
            boolean c = (boolean)(!this.fs.get() && !((List)this.mC.get()).contains(b.getItem()) ? (int)0L : (int)1L);
            if (c != 0) {
               h = (boolean)((int)1L);
               if (this.fu.get() == StealItems.EI) {
                  this.mc.interactionManager.clickSlot(e.syncId, d, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
               } else {
                  this.mc.interactionManager.clickSlot(e.syncId, d, 1, SlotActionType.THROW, this.mc.player);
               }
            }
         }
      }

      return h;
   }

   private void tE() {
      BlockPos m = this.mc.player.method_24515();
      int n = (int)Math.ceil((Double)this.lN.get());
      BlockPos o = null;
      double p = Double.MAX_VALUE;

      for (BlockPos j : BlockPos.iterate(m.add(-n, -n, -n), m.add(n, n, n))) {
         BlockState f = this.mc.world.method_8320(j);
         Block g = f.method_26204();
         if (((List)this.CK.get()).contains(g)) {
            double h = this.mc.player.method_73189().squaredDistanceTo(j.method_10263() + 0.5, j.method_10264() + 0.5, j.method_10260() + 0.5);
            if (!(h > (Double)this.lN.get() * (Double)this.lN.get())) {
               BlockPos i = j.toImmutable();
               if (g == Blocks.CHEST || g == Blocks.TRAPPED_CHEST) {
                  ChestType e = (ChestType)f.method_11654(ChestBlock.CHEST_TYPE);
                  if (e == ChestType.LEFT) {
                     Direction a = (Direction)f.method_11654(ChestBlock.FACING);
                     BlockPos b = i.offset(a.rotateYClockwise());
                     if (b.method_10265(i) < 0) {
                        i = b.toImmutable();
                     }
                  } else if (e == ChestType.RIGHT) {
                     Direction c = (Direction)f.method_11654(ChestBlock.FACING);
                     BlockPos d = i.offset(c.rotateYCounterclockwise());
                     if (d.method_10265(i) < 0) {
                        i = d.toImmutable();
                     }
                  }
               }

               if (!this.eK.contains(i) && h < p) {
                  p = h;
                  o = i;
               }
            }
         }
      }

      if (o != null) {
         Vec3d q = new Vec3d(o.method_10263() + 0.5, o.method_10264() + 0.5, o.method_10260() + 0.5);
         if ((Boolean)this.Ay.get()) {
            float k = (float)Rotations.getYaw(q);
            float l = (float)Rotations.getPitch(q);
            if ((Boolean)this.wv.get()) {
               Rotations.rotate(k, l, 0, null);
            } else {
               this.mc.player.method_36456(k);
               this.mc.player.method_36457(l);
               Rotations.rotate(k, l, (int)0L, null);
            }
         }

         BlockHitResult r = new BlockHitResult(q, Direction.UP, o, false);
         this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, r);
         this.zV = o;
         this.cr = 5;
         this.xv = (Integer)this.ri.get();
      }
   }

   private void tF(ScreenHandler handler, IHandledScreen hs) {
      double h = this.mc.mouse.getX() * this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth();
      double i = this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight();
      Slot j = g.invokeGetSlotAt(h, i);
      int k = f.slots.size();
      int l = k - 36;
      boolean a;
      if (j != null) {
         a = (boolean)(j.id < l ? (int)1L : (int)0L);
      } else {
         a = (boolean)((int)1L);
      }

      for (int e = (int)0L; e < k; e++) {
         Slot b = (Slot)f.slots.get(e);
         ItemStack c = b.getStack();
         if (!c.isEmpty()) {
            boolean d = (boolean)(e < l ? (int)1L : 0);
            if (d == a && (a != 0 || (Boolean)this.Ep.get() || e < l + 27)) {
               this.mc.interactionManager.clickSlot(f.syncId, e, 0, SlotActionType.QUICK_MOVE, this.mc.player);
            }
         }
      }
   }

   static {
      tI();
   }

   private static String tH(char[] var0, long var1, int var3) {
      int var4 = (int)1486599945L ^ var3;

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

   private static void tI() {
      og[0] = tH("භ틶⧾ꭼ뺟윳腿ᑜ酊\u2450ᥪ鈉좓뎍\uedce燬袠\ue4b8巹外凒ᮜ뿵㇗\uf6f6\ue52dᎿ䉖硯볽騘ꪭ奀괒⡆蒈\uf2dfᨐ\ueb90蓒\ued8bﱝ腉\uf740壒\u20c9ᨏ໖ř菱ฌ귝".toCharArray(), 44024L, 1070830611);
      og[(int)1L] = tH("姬\ue757驧̍焄킕ᆖ㓎팵მൠ\uf1ea층ꥏⷪ\ue53a猼뫤姂尞땞믹諰".toCharArray(), 70432L, -1283970355);
      og[(int)2L] = tH("뒽猪贆ᰂ橑挫".toCharArray(), 81015L, 628255012);
      og[3] = tH("뿭ὺ嗞\ueafcꮩ轂ా\ud8fa൶".toCharArray(), 89146L, (int)34518383L);
      og[4] = tH("ᶇ룖✮\ue68c塀웞\ua7e2丮▽険ꈦ怗\uee95舘\ue0e0ί牗屛\uec56灙ᖙ띔ᝌ啝휧タጙ\ueb17耙吮싫祬퇛布ए㺑肆懀巋㬄岅쾊㺒㲎ሀ큖콊怍⟏\uec5d".toCharArray(), 92441L, (int)346387302L);
      og[5] = tH("뽯ᥗۋ뮮▙ⷆ\ud94eᰞ휉秘\uf6d7趸ꢍ캛褌鶐蠐\ue295ờ曣村㘛V⪸蘨瞔睔".toCharArray(), 29202L, (int)2134626617L);
      og[6] = tH("䌸肦醍箳ﺕ胖棨큂㊸쁠\udaf8픇箱㟞踕를".toCharArray(), 26595L, -1111409839);
      og[7] = tH("臹㭕氖\uda42瑕".toCharArray(), 39975L, -1189678224);
      og[8] = tH("⪥ꢡ懱ꕠሇṺ\ue9a9䰁訙缯ꉓп\uf2ca㘀ލ\udeef犖\ue64d໕ᩒ羔顽ᵱᢣzٸဌ䒻ᘯ䈓鱱⽫큓\uf00f".toCharArray(), 92832L, -41939798);
      og[(int)9L] = tH("\udd41Ð\ue817Ώੁꋃ廹螇홯䯝៊蒾\uf872嬝쓂㜶瘗㟟䗺\uea83풫❶\ud8d0".toCharArray(), 81237L, -863493607);
      og[(int)10L] = tH("쭾٥겣".toCharArray(), 42435L, -715318659);
      og[(int)11L] = tH("ㄝ렿抲\udcc9뽛\ue5c3糂䐃툋昰".toCharArray(), 23495L, (int)-673011730L);
      og[12] = tH("锫㸘ꏌ췪寪熭䎹ള耞၊剼".toCharArray(), 56540L, (int)1693317161L);
      og[13] = tH("돇\u085c줎䄖뙢毒".toCharArray(), 92925L, (int)1784227521L);
      og[14] = tH("ὴ굁⇟်渨蟚\u008e豓䥛㾤筈".toCharArray(), 80597L, (int)853511219L);
      og[15] = tH("⦼\ue492䟚魒嵺荱\ue7e3懽둑霯㿚響怉".toCharArray(), 85817L, 1880932863);
      og[(int)16L] = tH(
         "嶬\ued38ᤁ\ueecc盿᥇\uf3bb뱂ꑶ⡌ꍦ\uf7db属筸\u0e3b㺘ҽ\u171c詽ꢳ뤙㘥狚ޙ\uf717ⶓ狽\u2ddf\ua83b출伜뿗\ue392䭎弘숉㢂Ⲝ⎗菑\u074b㑏䗕".toCharArray(), 51345L, (int)1458235576L
      );
      og[17] = tH("⣼희밺⺹䆭？縆복篛\ue9e7㲽쏚罞⬛쿡ờ欸㻺鹝\uf735ᡠќ毷⛱ڛＩĈ媕".toCharArray(), 26739L, (int)-1198449827L);
      og[18] = tH("ᛯꭳ\ued4f\uf6a2椄鸽Ų䱐Ⓦ썋뒯꿰\ud919馰넚⥽擛粣䉰".toCharArray(), 19180L, (int)654023201L);
      og[19] = tH("\uf25d냦߆鬰".toCharArray(), 99850L, (int)-1970678577L);
      og[20] = tH("\ueefa黿骦맻㷵ꂗr䟀뗊퓺멦턇Ҍ텴ؚ뉪웝嗂㝟롺ٸ韷ѵ媐㑲㱩븛箒堲ﯚ쥌칓᥀\ue508迀\ud941怉毅\uead3㞗∅爉פֿ굖\ue65c֓ꚗ烜龍\uee13".toCharArray(), 90555L, (int)541117401L);
      og[(int)21L] = tH("匔墄쒺\ue782\udbe8뙈礮ￓ⮇ꅮꌯﾙ\ue6ebඍⴍ\ue087\ue7fe係淪饛\uea5d퇐캘選\ue229ᬼ\uf25e\ueff4\u000fᒸ爰䄖％ﰊ\ue918".toCharArray(), 93316L, (int)-665594555L);
      og[(int)22L] = tH("\uf031㊌נּ廆䙮舺⢍\u0dc7桊\uf4ab뷱㋛킎絰奯瀞䣷ꜙ蕛ŗ\uedb4듔繂ꧺ\ue575流᮵".toCharArray(), 19699L, (int)-1464617185L);
      og[23] = tH("鄦ⴟ蔩厠铏ᩧ谺흦앬\ued4a筭♯ᘘꭀ㐾瘞졉\ue745䭑潶耻卯ꑻ㻱쀖".toCharArray(), 66912L, -1866772950);
      og[(int)24L] = tH("᪷ḅ挷拒⣺樚㍬\ue682蛁".toCharArray(), 9893L, 762267220);
      og[(int)25L] = tH("銅뛲\ue7e5ዣ⸦配狐嬳哏⒭菦†훐澟撿喾䃻︖稶㡃鑖춐朐蒳靧鋕阺셕鵱利\uf3e8眶ᶟ謖ሟ儏❌竌띇\uf196缆퀞\ue5ca ".toCharArray(), 82743L, (int)-1265934422L);
      og[(int)26L] = tH("콁祭ϳ뫹ܺꂽ鲷㾁ሸ\uea5c".toCharArray(), 53320L, (int)1045909559L);
      og[27] = tH("瀆冪ꬊ\u2db7≨⡗䚳嘪풇뽝刋".toCharArray(), 64038L, 900694306);
      og[(int)28L] = tH("᫈⒐㍶濖뤨\u0ffc鵉ꕉ".toCharArray(), 39852L, -342943265);
   }
}
