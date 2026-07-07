import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.block.ShortPlantBlock;
import net.minecraft.block.TallFlowerBlock;
import net.minecraft.block.TallPlantBlock;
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

public class GrassBoneMealFarm1 extends Module {
   private final SettingGroup cT = this.settings.getDefaultGroup();
   private final SettingGroup fK = this.settings.createGroup("Drop List");
   private final SettingGroup oc = this.settings.createGroup("Rotation");
   private final Setting<Integer> wd = this.cT
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("bone-meal-delay")).description("Ticks between each bone meal use.")).defaultValue((int)0L))
            .min(0)
            .max((int)20L)
            .sliderMax((int)20L)
            .build()
      );
   private final Setting<Integer> cU = this.cT
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("harvest-delay")).description("Ticks between each block break.")).defaultValue((int)0L))
            .min(0)
            .max((int)20L)
            .sliderMax(20)
            .build()
      );
   private final Setting<Double> EA = this.cT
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
   private final Setting<Integer> cy = this.cT
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("bone-meal-count")).description("How many times to bone meal before harvesting."))
               .defaultValue((int)3L))
            .min(1)
            .max(10)
            .sliderMax((int)10L)
            .build()
      );
   private final Setting<Boolean> mk = this.fK
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-drop"))
                  .description("Auto drop items in drop list."))
               .defaultValue(false))
            .build()
      );
   private final Setting<List<Item>> lA;
   private final Setting<Boolean> zh;
   private final Setting<Boolean> uq;
   private GrassBoneMealFarm Q;
   private int iv;
   private int hX;
   private boolean nw;
   private int CW;
   private static String[] mi = new String[(int)20L];

   public GrassBoneMealFarm1() {
      super(StudentAddon3.Df, "GrassBoneMealFarm", "Bone meal grass blocks to grow plants then harvest them.");
      SettingGroup var10001 = this.fK;
      meteordevelopment.meteorclient.settings.ItemListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
            .name("drop-items"))
         .description("Items to auto drop after harvesting.");
      Item[] var10003 = new Item[(int)13L];
      var10003[0] = Items.WHEAT_SEEDS;
      var10003[1] = Items.SHORT_GRASS;
      var10003[2] = Items.TALL_GRASS;
      var10003[3] = Items.POPPY;
      var10003[4] = Items.DANDELION;
      var10003[5] = Items.CORNFLOWER;
      var10003[(int)6L] = Items.OXEYE_DAISY;
      var10003[7] = Items.AZURE_BLUET;
      var10003[(int)8L] = Items.ALLIUM;
      var10003[9] = Items.ORANGE_TULIP;
      var10003[10] = Items.RED_TULIP;
      var10003[11] = Items.WHITE_TULIP;
      var10003[12] = Items.PINK_TULIP;
      this.lA = var10001.add(((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)var10002.defaultValue(List.of(var10003))).build());
      this.zh = this.oc
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("rotate"))
                     .description("Rotate toward block before interacting."))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .build()
         );
      this.uq = this.oc
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                           .name("silent-rotate"))
                        .description("Send rotation packet only, no visual change."))
                     .defaultValue(false))
                  .visible(this.zh::get))
               .build()
         );
      this.Q = GrassBoneMealFarm.zt;
      this.iv = 0;
      this.hX = 0;
      this.nw = false;
      this.CW = 0;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.Q = GrassBoneMealFarm.zt;
         this.iv = 0;
         this.hX = 0;
         this.nw = (boolean)((int)0L);
         this.CW = (int)0L;
      }
   }

   @EventHandler
   private void my(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.nw) {
            this.mF();
         } else if (this.iv > 0) {
            this.iv -= (int)1L;
         } else {
            this.mH(Items.BONE_MEAL, (int)4L);
            switch (this.Q) {
               case zt:
                  if (this.hX >= (Integer)this.cy.get()) {
                     this.Q = GrassBoneMealFarm.P;
                     this.hX = 0;
                     return;
                  }

                  BlockPos a = this.mz();
                  if (a == null) {
                     return;
                  }

                  this.mC(a);
                  this.hX++;
                  break;
               case P:
                  List<BlockPos> b = this.mA();
                  if (!b.isEmpty()) {
                     this.mD(b.get(0));
                     if ((Boolean)this.mk.get()) {
                        this.nw = (boolean)((int)1L);
                        this.CW = 2;
                     }
                  } else {
                     this.Q = GrassBoneMealFarm.zt;
                     this.hX = 0;
                  }
            }
         }
      }
   }

   private BlockPos mz() {
      BlockPos h = this.mc.player.method_24515();

      for (int c = 0; c >= (int)-2L; c--) {
         BlockPos a = h.add(0, c, (int)0L);
         BlockState b = this.mc.world.method_8320(a);
         if (b.method_27852(Blocks.GRASS_BLOCK)) {
            return a;
         }
      }

      int i = (int)Math.ceil((Double)this.EA.get());

      for (int g = -i; g <= i; g++) {
         for (int f = (int)-2L; f <= 0; f++) {
            for (int e = -i; e <= i; e++) {
               BlockPos d = h.add(g, f, e);
               if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(d)) > (Double)this.EA.get())
                  && this.mc.world.method_8320(d).method_27852(Blocks.GRASS_BLOCK)) {
                  return d;
               }
            }
         }
      }

      return null;
   }

   private List<BlockPos> mA() {
      List<BlockPos> f = new ArrayList<>();
      BlockPos g = this.mc.player.method_24515();
      int h = (int)Math.ceil((Double)this.EA.get());

      for (int e = -h; e <= h; e++) {
         for (int d = (int)-1L; d <= 2; d++) {
            for (int c = -h; c <= h; c++) {
               BlockPos a = g.add(e, d, c);
               if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(a)) > (Double)this.EA.get())) {
                  BlockState b = this.mc.world.method_8320(a);
                  if (this.mB(b)) {
                     f.add(a);
                  }
               }
            }
         }
      }

      return f;
   }

   private boolean mB(BlockState state) {
      Block b = a.method_26204();
      return b instanceof FlowerBlock
         || b instanceof TallFlowerBlock
         || b instanceof TallPlantBlock
         || b instanceof ShortPlantBlock
         || a.method_27852(Blocks.SHORT_GRASS)
         || a.method_27852(Blocks.TALL_GRASS)
         || a.method_27852(Blocks.FERN)
         || a.method_27852(Blocks.LARGE_FERN);
   }

   private void mC(BlockPos target) {
      int b = this.mG();
      if (b != (int)-1L) {
         int c = this.mc.player.method_31548().getSelectedSlot();
         this.mc.player.method_31548().setSelectedSlot(b);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(b));
         this.mE(a);
         BlockHitResult d = new BlockHitResult(Vec3d.ofCenter(a), Direction.UP, a, (boolean)((int)0L));
         this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, d);
         this.mc.player.method_6104(Hand.MAIN_HAND);
         this.mc.player.method_31548().setSelectedSlot(c);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(c));
         this.iv = (Integer)this.wd.get();
      }
   }

   private void mD(BlockPos target) {
      this.mE(a);
      this.mc.interactionManager.attackBlock(a, Direction.UP);
      this.mc.player.method_6104(Hand.MAIN_HAND);
      this.iv = (Integer)this.cU.get();
   }

   private void mE(BlockPos target) {
      if ((Boolean)this.zh.get()) {
         Vec3d b = Vec3d.ofCenter(a);
         float c = (float)Rotations.getYaw(b);
         float d = (float)Rotations.getPitch(b);
         if ((Boolean)this.uq.get()) {
            Rotations.rotate(c, d, (int)0L, null);
         } else {
            this.mc.player.method_36456(c);
            this.mc.player.method_36457(d);
            Rotations.rotate(c, d, (int)0L, null);
         }
      }
   }

   private void mF() {
      if (this.CW > 0) {
         this.CW -= (int)1L;
      } else {
         boolean f = (boolean)((int)0L);

         for (int e = (int)0L; e < this.mc.player.method_31548().method_5439(); e++) {
            ItemStack c = this.mc.player.method_31548().method_5438(e);
            if (!c.isEmpty() && ((List)this.lA.get()).contains(c.getItem())) {
               int d = (int)-1L;

               for (int b = (int)0L; b < this.mc.player.field_7512.slots.size(); b++) {
                  Slot a = (Slot)this.mc.player.field_7512.slots.get(b);
                  if (a.inventory == this.mc.player.method_31548() && a.getIndex() == e) {
                     d = b;
                     break;
                  }
               }

               if (d != -1) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, d, (int)1L, SlotActionType.THROW, this.mc.player);
                  f = (boolean)1;
                  this.CW = 2;
                  break;
               }
            }
         }

         if (f == 0) {
            this.nw = false;
         }
      }
   }

   private int mG() {
      for (int a = (int)0L; a < (int)9L; a++) {
         if (this.mc.player.method_31548().method_5438(a).isOf(Items.BONE_MEAL)) {
            return a;
         }
      }

      return (int)-1L;
   }

   private void mH(Item targetItem, int minAmount) {
      int j = 0;

      for (int b = 0; b < 9; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.isOf(h)) {
            j += a.getCount();
         }
      }

      if (j <= i) {
         for (int g = (int)9L; g < this.mc.player.method_31548().method_5439(); g++) {
            ItemStack e = this.mc.player.method_31548().method_5438(g);
            if (!e.isEmpty() && e.isOf(h)) {
               int f = -1;

               for (int d = (int)0L; d < this.mc.player.field_7512.slots.size(); d++) {
                  Slot c = (Slot)this.mc.player.field_7512.slots.get(d);
                  if (c.inventory == this.mc.player.method_31548() && c.getIndex() == g) {
                     f = d;
                     break;
                  }
               }

               if (f != (int)-1L) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, f, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
                  break;
               }
            }
         }
      }
   }

   static {
      mJ();
   }

   private static String mI(char[] var0, long var1, int var3) {
      int var4 = 545388129 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void mJ() {
      mi[0] = mI("\uf0cb볨ϗἺ耈煋뿻饥σ刉耊쓻奻".toCharArray(), 81565L, -1342681832);
      mi[1] = mI("⏵䡫幕肿ೡ\uf39c\ue682Ჲ\uf5e7簸".toCharArray(), 72859L, 1945413091);
      mi[2] = mI("꾟꿳꓃攰\uf277諷◈Ⱪ頩⩄⡎淺ـ\u0a0b疯\ufded๛".toCharArray(), 11601L, (int)54200152L);
      mi[3] = mI("앩罞坅켰\ued1b".toCharArray(), 78631L, (int)-1466729587L);
      mi[(int)4L] = mI("⒘嫂ａ욣ꪄ\u2e77㕙櫓쁿ӝ躣\uf7f0✰ቝ餯镮▙볺ʷ㝋ꔾ\uf1b2᭸髻థ啳锚\ufbd1藓ꗽ뜨\uebd6ট삚ࡃ唓핔褌䥇猖渔㯚槊ᕅ".toCharArray(), 2369L, (int)-2145041813L);
      mi[5] = mI("䐋惨ꃟ디ꠌ턣锄\ud948‘췙糷퀛㣻ྀ䪬Ɵ㤛圓ﻻ梓\ue8ce諲㤦鰟姒眐꽉쪫\uf1f0".toCharArray(), 78491L, -1578002754);
      mi[(int)6L] = mI("\uf492뭈\u0ca9ସ\u197d\uebff㳤២즨ɾ㡿빮Ԣ좝ﭫ\uf25e뱳둝뀲ဵ瘱\ue3db㏳톷ꖵᡘ噾ʗꖼ汨햭띚䱂".toCharArray(), 60165L, (int)234094670L);
      mi[(int)7L] = mI(
         "㒲\uf1ce淔概뙴バ㩻憮ს睝ⳍ궭\udf7c릎⸍꿿뢺ﻙ덑觸銶ᡬ箾\uefa3\uf672ǻ嶙ᆉퟲ㲊\uf07e\udb2f檄㈄卜\uf617\ud946\uf0cf㶂傇姈㢁昞劓応ꍝࣘบ㿃\uf585鉞\udf8b\ud85d咐ⷓ컙".toCharArray(),
         8610L,
         (int)1521939708L
      );
      mi[8] = mI("餟讄䂦䨜㐡߁⥴㽨\ue5b8".toCharArray(), 22292L, (int)-1205467699L);
      mi[(int)9L] = mI("ꔊ벶ꖖ㨮稈쌰".toCharArray(), 23170L, -788795826);
      mi[10] = mI("跿섦컍⒎ꪁ溸䇲矦႔澀᱉ք堹ⳣኋ".toCharArray(), 1319L, (int)-280870405L);
      mi[11] = mI("땐㐞鲝곇폑⠜熀欖鉩\ua82dѧ駢魈丞绞燫텷㷱圸舼쥳\uf0faೞ⟒ᙽ东挲瀞괾䶘स첰\uf752྄렂ᡋⳔ厝Ꮨ않軚끋쵃䕕\ueadb㮃".toCharArray(), 93574L, (int)-78599009L);
      mi[(int)12L] = mI("壿丶\uf36a퍚蟢衪덏ϻﾣ횮ꯊ힙풺詍倭橳⛿﮲◹↳\u1bf4佒㕸\ud810䌨漜笻ꏖ蔰駩㖻농\u0ad7\ud802魖ꉒ䢊㍂暙".toCharArray(), 55963L, 1229607031);
      mi[13] = mI("졇\uea9bಀ\ue1dcﱇ亿䕮菁ಎ澎ꓙ쭺\ue09d圹럖୰ᑖ脵ᣈ淺៚蔺\uef33꣹".toCharArray(), 59307L, (int)-1662119057L);
      mi[(int)14L] = mI("嫴팏摅걣ᥬ휁및\udffc콙".toCharArray(), 82418L, 1933209916);
      mi[15] = mI("ڃ丒᭡㫭ꃋ\ue036䉂㣂䳚\udbac稆尺畇".toCharArray(), 75849L, -1473202445);
      mi[16] = mI("䨵倏뮛\uf00e͗卵ꖲ㦠ꉈ\ue838橏鋋믲ࠍ⚊Э䋟鴧䄒\udd9e㆚죁슓\ue3a5\uded8縱↛䓭㸋斚㝭ⱋ⾙飃푁掕".toCharArray(), 80122L, -1048434615);
      mi[(int)17L] = mI("䇡嶜꤬㺀\ue3bdᙕಽ敲ਫ਼쐾뭮쟮ݰ坍ƪ\uaa4eᵟ䁻솿䰵多篚\u05fd側떺\uef9b\uf76d\uf7de\u1cff⭖隱".toCharArray(), 72701L, (int)-1992592135L);
      mi[(int)18L] = mI("睛䨒竡쨲괓愀䧓앆⠖㌄뗎峮㋒뾼䴖".toCharArray(), 38101L, -41615115);
      mi[19] = mI("\ue2a5䇒홻\udf6e㑂扜\udb20짉".toCharArray(), 82371L, -1996755811);
   }
}
