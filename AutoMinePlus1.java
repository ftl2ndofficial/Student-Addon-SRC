import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AutoMinePlus1 extends Module {
   private final SettingGroup rG = this.settings.getDefaultGroup();
   private final SettingGroup BZ = this.settings.createGroup("Shop Settings");
   private final SettingGroup sK = this.settings.createGroup("Trash Items");
   private final Setting<Item> ix = this.rG
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("mine-block"))
                  .description("Ore block for Baritone #mine (always an ore block: DIAMOND_ORE, IRON_ORE...) — used for mining, not for counting."))
               .defaultValue(Items.DIAMOND_ORE))
            .build()
      );
   private final Setting<Boolean> bj = this.rG
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-detect-drop"))
                  .description("Auto-detect: Silk Touch in hotbar → count ore blocks; no Silk Touch → count dropped items (DIAMOND, RAW_IRON...)."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Item> bi = this.rG
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("collect-item"))
                     .description("Item to count/store when auto-detect is off. E.g. DIAMOND for Fortune, DIAMOND_ORE for Silk Touch."))
                  .defaultValue(Items.DIAMOND))
               .visible(() -> !(Boolean)this.bj.get()))
            .build()
      );
   private final Setting<Integer> i = this.rG
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("collect-amount"))
                  .description("Amount of items to collect before stopping and starting storage distribution."))
               .defaultValue(27))
            .min(1)
            .sliderMax(64)
            .build()
      );
   private final Setting<Integer> hl = this.rG
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("keep-amount"))
                  .description("Number of items to keep on hand after storing in the Shulker (27–64 to continue distribution)."))
               .defaultValue((int)27L))
            .min(27)
            .sliderMax((int)64L)
            .build()
      );
   private final Setting<Integer> eN = this.rG
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("action-delay"))
                  .description("Delay (ticks) between slot click actions."))
               .defaultValue(5))
            .min((int)1L)
            .sliderMax((int)20L)
            .build()
      );
   private final Setting<Integer> bm = this.rG
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("repair-wait-limit"))
                  .description("Max ticks to wait for repair (mending) before forcing a return to mining."))
               .defaultValue((int)100L))
            .min(20)
            .sliderMax((int)400L)
            .build()
      );
   private final Setting<Integer> ks = this.BZ
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("shop-category-slot"))
                  .description("Ender Chest category slot in /shop (0-indexed)."))
               .defaultValue((int)11L))
            .min((int)0L)
            .sliderMax(53)
            .build()
      );
   private final Setting<Integer> xy = this.BZ
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("shop-enderchest-slot"))
                  .description("Ender Chest item slot in shop (0-indexed)."))
               .defaultValue(9))
            .min((int)0L)
            .sliderMax(53)
            .build()
      );
   private final Setting<Integer> vJ = this.BZ
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("shop-shulker-slot"))
                  .description("Shulker Box item slot in shop (0-indexed)."))
               .defaultValue((int)17L))
            .min(0)
            .sliderMax((int)53L)
            .build()
      );
   private final Setting<Integer> uV = this.BZ
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("shop-confirm-slot"))
                  .description("Purchase confirm slot in shop (0-indexed)."))
               .defaultValue(23))
            .min(0)
            .sliderMax(53)
            .build()
      );
   private final Setting<Integer> pB = this.BZ
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("shop-back-slot"))
                  .description("Back/previous page slot in shop (0-indexed)."))
               .defaultValue(21))
            .min(0)
            .sliderMax((int)53L)
            .build()
      );
   private final SettingGroup q = this.settings.createGroup("Auto Mending (EXP)");
   private final Setting<Boolean> cl = this.q
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-buy-exp"))
                  .description("Automatically check and buy 2 stacks of EXP into slots 6 and 7."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> ek = this.q
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("durability-threshold"))
                  .description("Buy EXP when a hotbar tool's durability remaining drops below this percent."))
               .defaultValue((int)20L))
            .min(1)
            .sliderMax((int)100L)
            .build()
      );
   private final Setting<Integer> eW = this.q
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("xp-slot-1"))
                  .description("Hotbar slot holding EXP stack 1 (default 6, i.e. index 5)."))
               .defaultValue(5))
            .min((int)0L)
            .sliderMax(8)
            .build()
      );
   private final Setting<Integer> rD = this.q
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("xp-slot-2"))
                  .description("Hotbar slot holding EXP stack 2 (default 7, i.e. index 6)."))
               .defaultValue((int)6L))
            .min((int)0L)
            .sliderMax(8)
            .build()
      );
   private final Setting<List<Item>> aw;
   private AutoMinePlus us;
   private int fr;
   private int nb;
   private int lR;
   private List<Integer> ox;
   private int Y;
   private boolean tk;
   private BlockPos hq;
   private BlockPos M;
   private int iu;
   private int wE;
   private int cv;
   private final Set<BlockPos> db;
   private AutoMinePlus Ex;
   private int EB;
   private static final int yy = 400;
   private static String[] qm = new String[(int)47L];

   public AutoMinePlus1() {
      super(StudentAddon3.Df, "AutoMinePuls", "Mine, repair, sell, and storage automation cycle.");
      SettingGroup var10001 = this.sK;
      meteordevelopment.meteorclient.settings.ItemListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
            .name("trash-items"))
         .description("Trash items that will be shift-clicked into the /sell GUI to sell.");
      Item[] var10003 = new Item[(int)19L];
      var10003[0] = Items.COBBLESTONE;
      var10003[1] = Items.DIRT;
      var10003[2] = Items.SAND;
      var10003[3] = Items.GRAVEL;
      var10003[4] = Items.STONE;
      var10003[5] = Items.NETHERRACK;
      var10003[(int)6L] = Items.DIORITE;
      var10003[7] = Items.ANDESITE;
      var10003[(int)8L] = Items.GRANITE;
      var10003[(int)9L] = Items.COBBLED_DEEPSLATE;
      var10003[(int)10L] = Items.DEEPSLATE;
      var10003[(int)11L] = Items.ROTTEN_FLESH;
      var10003[12] = Items.BONE;
      var10003[13] = Items.ARROW;
      var10003[(int)14L] = Items.GUNPOWDER;
      var10003[15] = Items.STRING;
      var10003[16] = Items.SPIDER_EYE;
      var10003[(int)17L] = Items.BLAZE_ROD;
      var10003[18] = Items.ENDER_PEARL;
      this.aw = var10001.add(var10002.defaultValue(var10003).build());
      this.us = AutoMinePlus.ky;
      this.fr = 0;
      this.nb = 0;
      this.lR = (int)-1L;
      this.ox = new ArrayList<>();
      this.Y = 0;
      this.tk = (boolean)((int)0L);
      this.hq = null;
      this.M = null;
      this.iu = 0;
      this.wE = 0;
      this.cv = 0;
      this.db = new HashSet<>();
      this.Ex = AutoMinePlus.ky;
      this.EB = 0;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.us = AutoMinePlus.ky;
         this.fr = (int)0L;
         this.db.clear();
         this.Ex = AutoMinePlus.ky;
         this.EB = 0;
      }
   }

   public void onDeactivate() {
      ChatUtils.sendPlayerMsg("#stop");
      if (this.mc.options != null && this.mc.options.attackKey != null) {
         this.mc.options.attackKey.setPressed((boolean)((int)0L));
      }
   }

   public String getInfoString() {
      return this.us.name();
   }

   @EventHandler
   private void dB(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.us == this.Ex) {
            this.EB += (int)1L;
            if (this.EB >= 400) {
               ChatUtils.warning(this.us + "", new Object[0]);
               if (this.mc.currentScreen != null) {
                  this.mc.player.method_7346();
               }

               this.us = AutoMinePlus.ky;
               this.EB = 0;
            }
         } else {
            this.Ex = this.us;
            this.EB = (int)0L;
         }

         if (this.fr > 0) {
            this.fr -= (int)1L;
         } else {
            switch (this.us) {
               case ky:
                  this.us = AutoMinePlus.xi;
                  break;
               case dJ:
                  if (this.dP()) {
                     this.us = AutoMinePlus.aI;
                  } else {
                     this.us = AutoMinePlus.xi;
                  }
                  break;
               case xi:
                  this.iu = this.dV();
                  if ((Boolean)this.cl.get() && this.dZ()) {
                     this.us = this.dW() ? AutoMinePlus.uQ : AutoMinePlus.vN;
                  } else {
                     this.us = AutoMinePlus.zB;
                  }
                  break;
               case uQ:
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  ChatUtils.sendPlayerMsg("/sell");
                  this.fr = 40;
                  this.us = AutoMinePlus.vp;
                  break;
               case vp:
                  if (!(this.mc.currentScreen instanceof HandledScreen)) {
                     this.us = AutoMinePlus.vN;
                  } else {
                     ScreenHandler c = ((HandledScreen)this.mc.currentScreen).method_17577();
                     int d = c.slots.size() - 36;
                     boolean e = (boolean)((int)0L);
                     int[] var27 = new int[(int)2L];
                     var27[0] = (Integer)this.eW.get();
                     var27[(int)1L] = (Integer)this.rD.get();

                     for (int b : var27) {
                        int a = d + 27 + b;
                        if (a < c.slots.size() && c.getSlot(a).hasStack() && c.getSlot(a).getStack().getItem() != Items.EXPERIENCE_BOTTLE) {
                           this.mc.interactionManager.clickSlot(c.syncId, a, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                           this.fr = (Integer)this.eN.get();
                           e = (boolean)1;
                           break;
                        }
                     }

                     if (e == 0) {
                        this.mc.player.method_7346();
                        this.fr = 15;
                        this.us = AutoMinePlus.vN;
                     }
                  }
                  break;
               case vN:
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  ChatUtils.sendPlayerMsg("/shop");
                  this.fr = 40;
                  this.us = AutoMinePlus.pC;
                  break;
               case pC:
                  if (this.dH(AutoMinePlus.vN)) {
                     if (!this.dF(Items.EXPERIENCE_BOTTLE)) {
                        this.fr = (int)10L;
                     } else {
                        this.fr = (Integer)this.eN.get() * 4;
                        this.us = AutoMinePlus.mj;
                     }
                  }
                  break;
               case mj:
                  if (this.dH(AutoMinePlus.vN)) {
                     if (!this.dF(Items.EXPERIENCE_BOTTLE)) {
                        this.fr = 10;
                     } else {
                        this.fr = (Integer)this.eN.get() * (int)4L;
                        this.us = AutoMinePlus.hE;
                     }
                  }
                  break;
               case hE:
                  if (this.dH(AutoMinePlus.vN)) {
                     if (this.dV() < 128) {
                        this.dG((Integer)this.uV.get());
                        this.fr = (Integer)this.eN.get() * (int)3L;
                     } else {
                        this.mc.player.method_7346();
                        this.fr = 15;
                        this.us = AutoMinePlus.zB;
                     }
                  }
                  break;
               case zB:
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  ChatUtils.sendPlayerMsg(Registries.ITEM.method_10221((Item)this.ix.get()).toString() + "");
                  this.fr = 60;
                  this.us = AutoMinePlus.FA;
                  break;
               case FA:
                  if (!this.dO()) {
                     if (this.dM() >= (Integer)this.i.get()) {
                        this.us = AutoMinePlus.oe;
                     }
                  } else if (this.dP()) {
                     this.us = AutoMinePlus.oe;
                  }

                  int f = this.dV();
                  if (f < this.iu || this.mc.player.method_6047().getItem() == Items.EXPERIENCE_BOTTLE) {
                     ChatUtils.sendPlayerMsg("#stop");
                     this.wE = (int)0L;
                     this.us = AutoMinePlus.mv;
                  }

                  this.iu = f;
                  break;
               case mv:
                  int g = this.dV();
                  if (g >= this.iu) {
                     this.wE++;
                  }

                  this.iu = g;
                  if (this.wE >= (Integer)this.bm.get() || g == 0) {
                     this.us = AutoMinePlus.zB;
                  }
                  break;
               case oe:
                  ChatUtils.sendPlayerMsg("#stop");
                  this.fr = (int)40L;
                  this.us = AutoMinePlus.sZ;
                  break;
               case sZ:
                  this.us = this.dQ() ? AutoMinePlus.mM : AutoMinePlus.by;
                  break;
               case mM:
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  ChatUtils.sendPlayerMsg("/sell");
                  this.fr = (int)40L;
                  this.us = AutoMinePlus.jH;
                  break;
               case jH:
                  if (!(this.mc.currentScreen instanceof HandledScreen)) {
                     this.us = AutoMinePlus.by;
                  } else if (!this.dD((HandledScreen<?>)this.mc.currentScreen)) {
                     this.mc.player.method_7346();
                     this.fr = (int)15L;
                     this.us = AutoMinePlus.by;
                  }
                  break;
               case by:
                  this.dC();
                  break;
               case aI:
                  if (this.dS() != -1) {
                     this.us = AutoMinePlus.qG;
                  } else {
                     this.us = this.dR() ? AutoMinePlus.yU : AutoMinePlus.Bq;
                  }
                  break;
               case qG:
                  int h = this.dS();
                  if (h != (int)-1L) {
                     InvUtils.swap(h, (boolean)((int)0L));
                     this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
                     this.fr = 4;
                  } else {
                     this.us = AutoMinePlus.aI;
                  }
                  break;
               case yU:
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  ChatUtils.sendPlayerMsg("/sell");
                  this.fr = 40;
                  this.us = AutoMinePlus.BX;
                  break;
               case BX:
                  if (!(this.mc.currentScreen instanceof HandledScreen)) {
                     this.us = AutoMinePlus.Bq;
                  } else {
                     ScreenHandler k = ((HandledScreen)this.mc.currentScreen).method_17577();
                     int l = k.slots.size() - (int)36L;
                     boolean m = false;
                     int[] var10000 = new int[2];
                     var10000[(int)0L] = (int)7L;
                     var10000[1] = 8;

                     for (int j : var10000) {
                        int i = l + 27 + j;
                        if (i < k.slots.size() && k.getSlot(i).hasStack()) {
                           this.mc.interactionManager.clickSlot(k.syncId, i, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                           this.fr = (Integer)this.eN.get();
                           m = true;
                           break;
                        }
                     }

                     if (!m) {
                        this.mc.player.method_7346();
                        this.fr = (int)15L;
                        this.us = AutoMinePlus.Bq;
                     }
                  }
                  break;
               case Bq:
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  ChatUtils.sendPlayerMsg("/shop");
                  this.fr = 50;
                  this.us = AutoMinePlus.rx;
                  break;
               case rx:
                  if (this.dH(AutoMinePlus.Bq)) {
                     this.dG((Integer)this.ks.get());
                     this.fr = (Integer)this.eN.get() * (int)4L;
                     this.us = this.dU() ? AutoMinePlus.ba : AutoMinePlus.bz;
                  }
                  break;
               case bz:
                  if (this.dH(AutoMinePlus.Bq)) {
                     this.dG((Integer)this.xy.get());
                     this.fr = (Integer)this.eN.get() * (int)2L;
                     this.us = AutoMinePlus.ny;
                  }
                  break;
               case ny:
                  if (this.dX((int)7L)) {
                     this.us = AutoMinePlus.mM;
                  } else {
                     this.us = AutoMinePlus.ya;
                  }
                  break;
               case ya:
                  if (this.dH(AutoMinePlus.Bq)) {
                     this.dG((Integer)this.uV.get());
                     this.fr = (Integer)this.eN.get() * (int)4L;
                     this.us = AutoMinePlus.xf;
                  }
                  break;
               case xf:
                  if (this.dH(AutoMinePlus.Bq)) {
                     this.dG((Integer)this.pB.get());
                     this.fr = (Integer)this.eN.get() * (int)4L;
                     this.us = AutoMinePlus.ba;
                  }
                  break;
               case ba:
                  if (this.dH(AutoMinePlus.Bq)) {
                     this.dG((Integer)this.vJ.get());
                     this.fr = (Integer)this.eN.get() * 2;
                     this.us = AutoMinePlus.uI;
                  }
                  break;
               case uI:
                  if (this.dX((int)8L)) {
                     this.us = AutoMinePlus.mM;
                  } else {
                     this.us = AutoMinePlus.lj;
                  }
                  break;
               case lj:
                  if (this.dH(AutoMinePlus.Bq)) {
                     this.dG((Integer)this.uV.get());
                     this.fr = (Integer)this.eN.get() * (int)4L;
                     this.us = AutoMinePlus.r;
                  }
                  break;
               case r:
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.fr = 15;
                  this.us = AutoMinePlus.iG;
                  break;
               case iG:
                  this.hq = this.dL();
                  if (this.hq == null) {
                     this.fr = (int)60L;
                  } else {
                     this.us = AutoMinePlus.nh;
                  }
                  break;
               case nh:
                  if (this.hq == null) {
                     this.us = AutoMinePlus.iG;
                  } else {
                     FindItemResult n = InvUtils.findInHotbar(a -> this.ec(a));
                     if (!n.found()) {
                        this.toggle();
                        return;
                     }

                     InvUtils.swap(n.slot(), (boolean)((int)0L));
                     this.dI(this.hq);
                     this.fr = 15;
                     this.us = AutoMinePlus.pY;
                  }
                  break;
               case pY:
                  if (this.hq != null && this.ed(this.hq)) {
                     this.dK(this.hq);
                     this.fr = (int)25L;
                     this.us = AutoMinePlus.bL;
                  } else {
                     if (this.hq != null) {
                        this.db.add(this.hq);
                     }

                     this.hq = null;
                     this.us = AutoMinePlus.iG;
                  }
                  break;
               case bL:
                  if (this.mc.currentScreen instanceof HandledScreen && !this.dE((HandledScreen<?>)this.mc.currentScreen)) {
                     this.mc.player.method_7346();
                     this.fr = 15;
                     this.us = AutoMinePlus.Dr;
                  }
                  break;
               case Dr:
                  ChatUtils.sendPlayerMsg("#mine minecraft:shulker_box");
                  this.cv = (int)200L;
                  this.us = AutoMinePlus.mN;
                  break;
               case mN:
                  if (this.dT()) {
                     ChatUtils.sendPlayerMsg("#stop");
                     this.us = AutoMinePlus.dT;
                  } else if ((this.cv -= (int)1L) <= 0) {
                     this.us = AutoMinePlus.rH;
                  }
                  break;
               case rH:
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  ChatUtils.sendPlayerMsg("/sell");
                  this.fr = 40;
                  this.us = AutoMinePlus.cd;
                  break;
               case cd:
                  if (!(this.mc.currentScreen instanceof HandledScreen)) {
                     this.cv = (int)100L;
                     this.us = AutoMinePlus.mN;
                  } else if (!this.dD((HandledScreen<?>)this.mc.currentScreen)) {
                     this.mc.player.method_7346();
                     this.fr = 15;
                     this.cv = 100;
                     this.us = AutoMinePlus.mN;
                  }
                  break;
               case dT:
                  this.M = this.dL();
                  if (this.M == null) {
                     this.fr = (int)60L;
                  } else {
                     this.us = AutoMinePlus.uA;
                  }
                  break;
               case uA:
                  if (this.M == null) {
                     this.us = AutoMinePlus.dT;
                  } else {
                     FindItemResult o = InvUtils.findInHotbar(a -> (boolean)(a.getItem() == Items.ENDER_CHEST ? (int)1L : (int)0L));
                     if (!o.found()) {
                        this.toggle();
                        return;
                     }

                     InvUtils.swap(o.slot(), (boolean)((int)0L));
                     this.dI(this.M);
                     this.fr = 25;
                     this.us = AutoMinePlus.Cv;
                  }
                  break;
               case Cv:
                  if (this.M != null && this.mc.world.method_8320(this.M).method_26204() == Blocks.ENDER_CHEST) {
                     this.dK(this.M);
                     this.fr = (int)25L;
                     this.us = AutoMinePlus.ev;
                  } else {
                     if (this.M != null) {
                        this.db.add(this.M);
                     }

                     this.M = null;
                     this.us = AutoMinePlus.dT;
                  }
                  break;
               case ev:
                  if (this.mc.currentScreen instanceof HandledScreen) {
                     ScreenHandler q = ((HandledScreen)this.mc.currentScreen).method_17577();
                     int r = q.slots.size() - 36;
                     boolean s = false;

                     for (int p = r; p < q.slots.size(); p++) {
                        if (this.ec(q.getSlot(p).getStack())) {
                           this.mc.interactionManager.clickSlot(q.syncId, p, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                           this.fr = (Integer)this.eN.get();
                           s = true;
                           break;
                        }
                     }

                     if (!s) {
                        this.mc.player.method_7346();
                        this.fr = 15;
                        this.us = AutoMinePlus.xP;
                     }
                  }
                  break;
               case xP:
                  this.db.clear();
                  this.us = AutoMinePlus.by;
            }
         }
      }
   }

   private void dC() {
      if (this.dO()) {
         this.us = AutoMinePlus.dJ;
      } else {
         switch (this.nb) {
            case 0:
               this.ox.clear();
               this.Y = 0;
               this.lR = -1;
               int e = (int)1L;
               int b = 9;

               for (; b <= (int)35L; b++) {
                  ItemStack a = this.mc.player.method_31548().method_5438(b);
                  if (a.isEmpty()) {
                     this.ox.add(b);
                  }
               }

               for (int d = (int)0L; d <= 35; d++) {
                  ItemStack c = this.mc.player.method_31548().method_5438(d);
                  if (c.getItem() == this.dY() && c.getCount() > e) {
                     e = c.getCount();
                     this.lR = d < 9 ? d + 36 : d;
                  }
               }

               if (this.ox.isEmpty() || this.lR == -1) {
                  this.nb = (int)0L;
                  this.us = AutoMinePlus.dJ;
                  return;
               }

               this.nb = 1;
               break;
            case 1:
               this.mc.interactionManager.clickSlot(this.mc.player.field_7498.field_7763, this.lR, (int)0L, SlotActionType.PICKUP, this.mc.player);
               this.nb = (int)2L;
               this.fr = (Integer)this.eN.get();
               break;
            case 2:
               if (this.Y < this.ox.size()) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7498.field_7763, this.ox.get(this.Y), 1, SlotActionType.PICKUP, this.mc.player);
                  this.Y++;
                  this.fr = (Integer)this.eN.get();
               } else {
                  this.nb = (int)3L;
               }
               break;
            case 3:
               if (!this.mc.player.field_7498.method_34255().isEmpty()) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7498.field_7763, this.lR, (int)0L, SlotActionType.PICKUP, this.mc.player);
               }

               this.nb = (int)4L;
               break;
            case 4:
               boolean g = (boolean)((int)0L);

               for (int f = 9; f <= (int)35L; f++) {
                  if (this.mc.player.method_31548().method_5438(f).isEmpty()) {
                     g = (boolean)((int)1L);
                     break;
                  }
               }

               if (g != 0) {
                  this.nb = 0;
                  this.lR = (int)-1L;
                  this.ox.clear();
                  this.Y = (int)0L;
                  this.fr = (Integer)this.eN.get();
               } else {
                  this.nb = (int)0L;
                  this.us = AutoMinePlus.dJ;
               }
         }
      }
   }

   private boolean dD(HandledScreen<?> screen) {
      ScreenHandler d = c.method_17577();
      int e = d.slots.size() - 36;

      for (int b = e; b < d.slots.size(); b++) {
         ItemStack a = d.getSlot(b).getStack();
         if (!a.isEmpty() && ((List)this.aw.get()).contains(a.getItem())) {
            this.mc.interactionManager.clickSlot(d.syncId, b, 0, SlotActionType.QUICK_MOVE, this.mc.player);
            this.fr = (Integer)this.eN.get();
            return (boolean)((int)1L);
         }
      }

      return (boolean)((int)0L);
   }

   private boolean dE(HandledScreen<?> screen) {
      ScreenHandler g = f.method_17577();
      int h = g.slots.size() - (int)36L;
      boolean i = (boolean)((int)0L);

      for (int b = (int)0L; b < h; b++) {
         ItemStack a = g.getSlot(b).getStack();
         if (a.isEmpty() || a.getItem() == this.dY() && a.getCount() < a.getMaxCount()) {
            i = (boolean)1;
            break;
         }
      }

      if (i == 0) {
         return (boolean)((int)0L);
      }

      int j = Math.max(27, (Integer)this.hl.get());

      for (int e = h; e < g.slots.size(); e++) {
         ItemStack d = g.getSlot(e).getStack();
         if (d.getItem() == this.dY()) {
            int c = this.dM();
            if (c - d.getCount() >= j) {
               this.mc.interactionManager.clickSlot(g.syncId, e, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
               this.fr = (Integer)this.eN.get();
               return (boolean)((int)1L);
            }
         }
      }

      return (boolean)((int)0L);
   }

   private boolean dF(Item target) {
      if (!(this.mc.currentScreen instanceof HandledScreen)) {
         return false;
      }

      ScreenHandler c = ((HandledScreen)this.mc.currentScreen).method_17577();
      int d = c.slots.size() - 36;

      for (int a = 0; a < d; a++) {
         if (c.getSlot(a).getStack().isOf(b)) {
            this.mc.interactionManager.clickSlot(c.syncId, a, (int)0L, SlotActionType.PICKUP, this.mc.player);
            return true;
         }
      }

      return (boolean)((int)0L);
   }

   private void dG(int slot) {
      if (this.mc.currentScreen instanceof HandledScreen) {
         ScreenHandler b = ((HandledScreen)this.mc.currentScreen).method_17577();
         this.mc.interactionManager.clickSlot(b.syncId, a, (int)0L, SlotActionType.PICKUP, this.mc.player);
      }
   }

   private boolean dH(AutoMinePlus retryState) {
      if (!(this.mc.currentScreen instanceof HandledScreen)) {
         this.us = a;
         this.fr = 10;
         return false;
      } else {
         return (boolean)((int)1L);
      }
   }

   private void dI(BlockPos pos) {
      Vec3d b = new Vec3d(a.method_10263() + 0.5, a.method_10264(), a.method_10260() + 0.5);
      double c = b.x - this.mc.player.method_23317();
      double d = b.y - this.mc.player.method_23320();
      double e = b.z - this.mc.player.method_23321();
      double f = Math.sqrt(c * c + e * e);
      float g = (float)Math.toDegrees(Math.atan2(e, c)) - 90.0F;
      float h = (float)(-Math.toDegrees(Math.atan2(d, f)));
      this.mc.player.method_36456(g);
      this.mc.player.method_36457(h);
      this.mc.getNetworkHandler().method_52787(new LookAndOnGround(g, h, this.mc.player.method_24828(), this.mc.player.field_5976));
      this.dJ(a);
   }

   private void dJ(BlockPos pos) {
      BlockPos b = a.down();
      Vec3d c = Vec3d.ofCenter(a).subtract(0.0, 0.5, 0.0);
      this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(c, Direction.UP, b, (boolean)((int)0L)));
      this.mc.player.method_6104(Hand.MAIN_HAND);
   }

   private void dK(BlockPos pos) {
      Vec3d b = Vec3d.ofCenter(a);
      this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(b, Direction.UP, a, false));
   }

   private BlockPos dL() {
      BlockPos g = this.mc.player.method_24515();

      for (int f = -3; f <= (int)3L; f++) {
         for (int e = -3; e <= (int)3L; e++) {
            for (int d = -1; d <= 1; d++) {
               BlockPos a = g.add(f, d, e);
               if (!a.equals(g) && !a.equals(g.up())) {
                  BlockState b = this.mc.world.method_8320(a);
                  BlockState c = this.mc.world.method_8320(a.up());
                  if (!this.mc.world.method_8320(a.down()).method_26215() && b.method_26215() && c.method_26215() && !this.db.contains(a)) {
                     return a;
                  }
               }
            }
         }
      }

      return null;
   }

   private int dM() {
      Item c = this.dY();
      int d = 0;

      for (int b = (int)0L; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.getItem() == c) {
            d += a.getCount();
         }
      }

      return d;
   }

   private int dN() {
      Item c = this.dY();
      int d = 0;

      for (int b = (int)9L; b <= (int)35L; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.getItem() == c) {
            d += a.getCount();
         }
      }

      return d;
   }

   private boolean dO() {
      Item c = this.dY();

      for (int b = (int)9L; b <= (int)35L; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.isEmpty() || a.getItem() != c) {
            return false;
         }
      }

      return true;
   }

   private boolean dP() {
      for (int b = 9; b <= 35; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.isEmpty() || a.getCount() < a.getMaxCount()) {
            return false;
         }
      }

      return true;
   }

   private boolean dQ() {
      for (int b = (int)9L; b <= 35; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && ((List)this.aw.get()).contains(a.getItem())) {
            return (boolean)((int)1L);
         }
      }

      return false;
   }

   private boolean dR() {
      int[] var10000 = new int[2];
      var10000[(int)0L] = (int)7L;
      var10000[1] = 8;

      for (int b : var10000) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() != Items.ENDER_CHEST && !this.ec(a)) {
            return (boolean)((int)1L);
         }
      }

      return (boolean)((int)0L);
   }

   private int dS() {
      int[] var10000 = new int[(int)2L];
      var10000[0] = (int)7L;
      var10000[1] = 8;

      for (int b : var10000) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() == Items.EXPERIENCE_BOTTLE) {
            return b;
         }
      }

      return (int)-1L;
   }

   private boolean dT() {
      for (int a = (int)0L; a < this.mc.player.method_31548().method_5439(); a++) {
         if (this.ec(this.mc.player.method_31548().method_5438(a))) {
            return true;
         }
      }

      return false;
   }

   private boolean dU() {
      for (int a = (int)0L; a < (int)9L; a++) {
         if (this.mc.player.method_31548().method_5438(a).getItem() == Items.ENDER_CHEST) {
            return (boolean)((int)1L);
         }
      }

      return false;
   }

   private int dV() {
      int c = (int)0L;
      int[] var10000 = new int[(int)2L];
      var10000[0] = (Integer)this.eW.get();
      var10000[(int)1L] = (Integer)this.rD.get();
      int[] var2 = var10000;
      int var3 = var2.length;

      for (int var4 = (int)0L; var4 < var3; var4++) {
         int b = var2[var4];
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.getItem() == Items.EXPERIENCE_BOTTLE) {
            c += a.getCount();
         }
      }

      return c;
   }

   private boolean dW() {
      for (int b : new int[]{(Integer)this.eW.get(), (Integer)this.rD.get()}) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() != Items.EXPERIENCE_BOTTLE) {
            return (boolean)((int)1L);
         }
      }

      return false;
   }

   private boolean dX(int hotbarIndex) {
      ItemStack b = this.mc.player.method_31548().method_5438(a);
      if (b.isEmpty()) {
         return false;
      } else if (b.getItem() == Items.ENDER_CHEST) {
         return (boolean)((int)0L);
      } else if (this.ec(b)) {
         return false;
      } else {
         return (boolean)(b.getItem() == Items.EXPERIENCE_BOTTLE ? (int)0L : (int)1L);
      }
   }

   private Item dY() {
      if (!(Boolean)this.bj.get()) {
         return (Item)this.bi.get();
      } else {
         return this.ea() ? (Item)this.ix.get() : eb((Item)this.ix.get());
      }
   }

   private boolean dZ() {
      for (int e = (int)0L; e < (int)9L; e++) {
         ItemStack a = this.mc.player.method_31548().method_5438(e);
         if (!a.isEmpty() && a.isDamageable()) {
            int b = a.getMaxDamage();
            int c = a.getDamage();
            int d = (b - c) * 100 / b;
            if (d <= (Integer)this.ek.get()) {
               return (boolean)((int)1L);
            }
         }
      }

      return false;
   }

   private boolean ea() {
      if (this.mc.player != null && this.mc.world != null) {
         for (int d = (int)0L; d < 9; d++) {
            ItemStack b = this.mc.player.method_31548().method_5438(d);
            if (!b.isEmpty()) {
               for (RegistryEntry<Enchantment> a : EnchantmentHelper.getEnchantments(b).getEnchantments()) {
                  if (a.getIdAsString().toLowerCase().contains("silk_touch")) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static Item eb(Item oreBlock) {
      if (a == Items.DIAMOND_ORE || a == Items.DEEPSLATE_DIAMOND_ORE) {
         return Items.DIAMOND;
      } else if (a == Items.IRON_ORE || a == Items.DEEPSLATE_IRON_ORE) {
         return Items.RAW_IRON;
      } else if (a == Items.GOLD_ORE || a == Items.DEEPSLATE_GOLD_ORE || a == Items.NETHER_GOLD_ORE) {
         return Items.RAW_GOLD;
      } else if (a == Items.COPPER_ORE || a == Items.DEEPSLATE_COPPER_ORE) {
         return Items.RAW_COPPER;
      } else if (a == Items.COAL_ORE || a == Items.DEEPSLATE_COAL_ORE) {
         return Items.COAL;
      } else if (a == Items.EMERALD_ORE || a == Items.DEEPSLATE_EMERALD_ORE) {
         return Items.EMERALD;
      } else if (a == Items.LAPIS_ORE || a == Items.DEEPSLATE_LAPIS_ORE) {
         return Items.LAPIS_LAZULI;
      } else if (a == Items.REDSTONE_ORE || a == Items.DEEPSLATE_REDSTONE_ORE) {
         return Items.REDSTONE;
      } else if (a == Items.NETHER_QUARTZ_ORE) {
         return Items.QUARTZ;
      } else {
         return a == Items.ANCIENT_DEBRIS ? Items.NETHERITE_SCRAP : a;
      }
   }

   private boolean ec(ItemStack s) {
      if (a.isEmpty()) {
         return (boolean)((int)0L);
      } else {
         return (boolean)(a.getItem() instanceof BlockItem && ((BlockItem)a.getItem()).getBlock() instanceof ShulkerBoxBlock ? true : (int)0L);
      }
   }

   private boolean ed(BlockPos pos) {
      return this.mc.world.method_8320(a).method_26204() instanceof ShulkerBoxBlock;
   }

   private static CallSite eh(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "AutoMine Cycle: stuck at ";
      var10004[1] = ", resetting to IDLE.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite ei(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"#mine "};
   }

   static {
      ek();
   }

   private static String ej(char[] var0, long var1, int var3) {
      int var4 = (int)-919225653L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void ek() {
      qm[0] = ej("쏱퀨馞럼悹ℴ\ue4b0㳚\uf8cf琚昗ꉼ䔀羪\ud974盿\ue843ᖯ\ue1cf摰⧜\uf33f䯿阋\uebbc".toCharArray(), 33520L, (int)-1978962860L);
      qm[1] = ej("锦緇隽\ue996끍ʀ㵢庣혃숓ꬭ갻ꯘ㗂፟\u0bd6뎚廕쌿\ud815".toCharArray(), 82523L, -137258646);
      qm[(int)2L] = ej("\ue5e1싆痳\u05fc恎".toCharArray(), 6295L, (int)-978049878L);
      qm[3] = ej("瑭⺈\ued8e\ued5b炱双訊\ue03aタ庀苴\ueb1a⊀嶺".toCharArray(), 67011L, (int)1587333406L);
      qm[4] = ej("䎉䇟\ue0c6잎젴ꖭ仕ṷ欛뮺禋灻\uecdd윌\ue8ab䐪ꕹ῞䝀Ꭶ㻜Նꃚ趘峪尿鄶\uf851烜䐲ޭᚷ肉\ud957\udacaꁓ㭄\ue6c8ᦟ\ue3d9⠊㻊᥇ᘞ\ud9d8ꛄ\u0090".toCharArray(), 53491L, 1217991212);
      qm[(int)5L] = ej("ዥ\udddd\uf432澴촀噺\uf32b觺\u2e7f".toCharArray(), 96961L, -186165001);
      qm[6] = ej("\ued42\uda33ꆚ⼦㵆♥⽥䫇吹ﮌૻꫛ삵絻\uaafb읢漴巌ꀓ\uedf0䖠韗\ue1fe䈱哾麮๖쒴쟮⼽ϗ䄏缙㭌\ue999㵓痃偝飃끋頕쟑".toCharArray(), 18701L, 910998721);
      qm[7] = ej(
         "饡謤\uebb1䃦鱩⨛\ue6d6▨췩\u0cbbų抿Ꮹ䬠샍怯乤\ue9bc蕚᜔拳받\uee7a鄚栿뵫螺闙麚銻碱媭ⓙ\uf443榍专늋ꋍꙎ⻞㠁⩞쵎캞节꒛┞䃜瘃\ue590同๋㱝⥑⤑꺗䢌\ue14f⢑きᄞ㜘ቛ㆟㺤ᘠ⌭\uf5a7䔵؆涔蒲樻Ꜳ\ue6b5እ秢".toCharArray(),
         14688L,
         (int)-1789746984L
      );
      qm[(int)8L] = ej(
         "试Ỷ\ue6ba끴\ue602鹄婂騎蚜鏌\u0006쇧⬵忏蝝\uf607ࡵ㖔䍑ן⒞ț嚒汷㉺睊艧ࣛ\udd0d膽셍ᜋ\uf68eⰎ叝ꃈ骄䙀䃘숟䕹ꁡꄮ賛묅椓流㯀Ꮯ롂\uf292狜\ue700\uef0e\ue1d6⮁荜\uf85c儔㏟府猊⼐".toCharArray(),
         24640L,
         (int)665419991L
      );
      qm[(int)9L] = ej(
         "鸔봓ꪇ詜ᬯ\udcc7癏侣\udaedꮲ䍭\u16ffꢘ\ued55硿逋懓ᑂቓ\ue553䔐᳕ꡔ\uec52囻뷨赲\ue4b6梹覫嚳ꔼ뉟撘짍ꛈ㚂น텞ཞ\ue9c5ᢍ\udd51\uf14b縉릕ꘋ鱟\u0c5cৄ供ꑗ⭘⭕Ⓓ匪淲䉝ꍊ햔坜攌君ꅓ炌ُ".toCharArray(),
         29900L,
         (int)-1215089208L
      );
      qm[(int)10L] = ej(
         "睻\uf154ḛ栵\uf13f桽핮寤㶠\udce4霋핻Ⲇ畀㉒眻瞙⽗睐袓\ue79b⫭\ud9ce擗㞩ᅯ彞챜\ue197됽\u1f4e蘭ﴂʉ굟헁┝\uee40\ue143廓尜뤝ԃ̏괇뒁䦚뼑\ue7d8閘눑\ue2db枑\u20c7ଖ笂䃗\ue813".toCharArray(),
         50419L,
         (int)-1728225077L
      );
      qm[(int)11L] = ej("\uf065䕖瑾걧\u2029펆啒㑚䧤넍땛㚖".toCharArray(), 1074L, -787329665);
      qm[12] = ej(
         "\uea60\uf3f7⻗䟣⪖㯙\ue788폼륗薩戼\udde0䬾\uf74d坜ᾮ\uf30e眼陼\ue454岒賰坶륔\uffd1锔몴难馼᳕埿䳳䁁ꘈ奞ᮄ姖볞ଐꘟ鰅␉쁋緋⨌ᕓ幀ꞌ쨓끃؛衻炵\ueb7c傳폸꽲ｹ潠⠰䷬㶸缒䏟ྭ\uf3bf氍㌭肫\ud93a喵頚\ue552◧糴䙦죬捹Ȿኺ蘏纰얖泛ᘚ鮺켤\uebd7\ue011猔亴뜲햲蒚\ueff2奔禘踆ഓ䯗疐ಐ颌쑟\uf389쐔\ued1b涅긚쨖傁࢈껖"
            .toCharArray(),
         13241L,
         1102503253
      );
      qm[13] = ej("䮅櫝㣷괘휼ᆥ\uef3f䇛אָ䢰\uddac".toCharArray(), 80049L, (int)1689046819L);
      qm[14] = ej(
         "ᡉ類갓욛럺漴䴔음ꄭﮉ垎Ⳕ鏾鎪쬞䩦⾈ǹࣴ踴钌쬽\uf1e4敲蕌ᴜ끶쟭俜穕\ud933跚ᬀ삗蒇獅䠛背梆ᩍ趏余緄\udd4d\uda59昍泙㸀邊韒כ鞝霛ᐝ栟鬟רּ\udddaⓊ释踎秓⊟碋ꐋ契\ue886萒褠픴礙鎀ꅰ".toCharArray(), 22821L, (int)-1390209988L
      );
      qm[(int)15L] = ej("퀡\udb83碟烈ꇗ췺埄휏㑎蜔곣\u18af饵棫噻飲읲炤띛轐䜂蝟翗⪹\uf8da욪毖༐修\u16ff娷쏯≙⯌㨌䗟ᦁ陟ᨚ㌋멁䒑".toCharArray(), 35861L, 1972139982);
      qm[(int)16L] = ej("ꬁꚔ벂㟐\uf189込썰鋢屏㎈謶⽜".toCharArray(), 88984L, -1718890608);
      qm[17] = ej("ಲ蕀锥ୌ\uf3f3㾇슔곊⩎辢⛵툚瞾㏯⏞룮纞䡺⸶菄븘㟐⛢쁿̑쁕튾鿌揕즒௮⍿瀙砕⯛柚㎓⌓貛粏\ue21c핛ꟓ\ud841".toCharArray(), 11838L, -78027288);
      qm[18] = ej("쫦戰硘磮㯆ꪞ궒筶冹ৄ䯃秿櫔\uffdf宻푌迵Ⲑ㉺\ued33".toCharArray(), 51058L, -1688006731);
      qm[19] = ej("Ӧ懜蚷촺긽䥥\uf8ab얐룹蹲웮\ue8f2듒븄。䡖殂".toCharArray(), 82003L, -1815742028);
      qm[20] = ej("\ude2c疔悙唖똊\uf2e7踭氺휎媮踶䄹ꘒ惟킌곺✞鋵㩖ḛ⡗煑搻ሷ畭﹋왐㻉ꑽ忺㝚ꉿ頇\uec9aꢃ餐葋҆\uf043鮖볃뢓폏㌈鯇叞၂鲚璜".toCharArray(), 56089L, -1168119173);
      qm[(int)21L] = ej("벫秤䤮\ue113ﲹ면⩲雸薙\ue0a7훮".toCharArray(), 68897L, (int)-1030568384L);
      qm[(int)22L] = ej("\u1ae1Ꞽ▒⸠䁩뇿簛\uf4f6褡璬樆薫".toCharArray(), 60404L, -483318686);
      qm[23] = ej(
         "㷪㏃굢傺䲆闻\ud8f8\uf16f帝ꎐ⺪\ueb55㶨⇀戝ᄛ둱¯깿쳛Ἣ䗝⨛솹᭸恜棯杏뛑⦒뵛\ueafaえ\u2458屌\ue44b\u1b4e㼄죄拇×緛茙沕騌詸믁䢈ᴚ瀟䃳柲᰷࠲꽸ᆱ磾✙\ue09d浐갎䑟⁹䩐㚚✩粚熑ᾫॻ᭟␣䮇綞䤲ኔ\udcb2鴫⎱ꬠڌ֘镺༝Ჳﲇ\u1f5e\ude04䀱梑\uf4b1杛Ī\ufb10堊ܼ焔❓"
            .toCharArray(),
         12791L,
         -453248417
      );
      qm[(int)24L] = ej("Ş\uf134\ue3f3\ue5f6わ㵝毯⸫ዃ靚䱤诼⩷뫿\u20fd\uaa3a罨ꧪ峒┞ꋸ\udff5鶌뷳饵͍䌿稼渒丶佼㪔增퇘蕙箃宗ꃊ⩁∔⽄".toCharArray(), 84185L, -819057218);
      qm[(int)25L] = ej(
         "龎ﺴ먯魡㼁刧䨎㗨㿾퀍㱇ⲯ\u2d69缰姝啟˅ꊰ恲妼땑ﺘ\uf76eꦿ咖㢑㣺썓퍽⭳࡚隿\ue890\udc1b굚⻒蒏颅硅㟓긗㚟짇醑ꞛቝꆗ㞁㲘璉ᬞ㛖범敦룖⸊뙕穀䠟閍荜쌕ꄌ꿈\ue553廷੶᭣刐︺胎쬤﮷얃쐚ଲ财섨䦋偟\udc95\udb36\uf5a1殣ꌆ且礼겪猍檖ᘵ팕\udd75僳"
            .toCharArray(),
         71430L,
         (int)438539552L
      );
      qm[(int)26L] = ej(
         "\ud9dc禬০ክ暅ષ鶎깴䂓桶⿊郿禤鹢ॢ謻寵鿝媑鍷䀲䲍䨮ᅗ졫팯ఛ萸聴氽ڬ\ueadfᶈ큅䣇ළꁅ\ud892\uf8c2ퟋꕏꌞ䭒ﳛ驅틑┛謁\uf8d7ᶖ蜘\ued53딑ꮅ\udade\ua8c9節\udf13".toCharArray(), 15080L, (int)-1322253699L
      );
      qm[27] = ej("䁊䡍វᢳ夓髞ᢾ䋲顀ᶢ牏섩岓䛾줲ꧠঈ".toCharArray(), 10037L, (int)-1984917049L);
      qm[28] = ej("紓鋙᳝龳腲͠亠蕋ͭ⚯뀽륳씊Ӯ\ud83a߲뉤䫗캕\udd4f".toCharArray(), 42656L, 1999707016);
      qm[(int)29L] = ej(
         "튿텘弶䕤鳱\udae1ೂ騳⌋藞ጏ\ue131㳜쾞\u2067⎃Ꝼ\udf11偆\u2ffc䇡\udf5e閞⁷ᢑ䉷\ued3e駗ﱳ\uf4e9猜\uddbe☂\ud95b憠桛钇졊躊᱁潜帉刄㸉静ꐟᝌ蹃芟鉒ख़㡀咍㠕㹘㚐夘૨⤓褓嶗\ue59d꯫렐烈鰦梊㡋ӎ䫥즄㨨뼛貓㺏셫ʘ欿‡ꎟ꜠蜔퀶濳섽蔉䮓ᖺ㢋艹۶憻ﰕ\uf49c\ue933㰐ಾ䨿罞[钶젤㚨㢰꼡옻✤䀵㽒\ue8d1㝀蹆ﻞ"
            .toCharArray(),
         46427L,
         806027294
      );
      qm[30] = ej("ﺂ뇟ꈊ胨⩶퍐珞ጳ侉挲\uecdd".toCharArray(), 44117L, -1613599926);
      qm[(int)31L] = ej("ષṽ┏ீκᆀ\udbab휢첾".toCharArray(), 35801L, (int)1248047829L);
      qm[32] = ej("\uf3b4ⳏ疉艧ﭩ⿆编ᖻ礙憘ខ창쳇ᕠ뢜ཱི媱䒅".toCharArray(), 16499L, (int)1358045823L);
      qm[33] = ej("⨛胞滬\ud8a6\uf263⼕舃逨ಉ짂".toCharArray(), 68819L, 116789478);
      qm[(int)34L] = ej("ቷ蕑擹\udadb杉\ude67\ued07⯌ꆃ䦔\uedd9㰗㴢ﻙ".toCharArray(), 89202L, 1076694762);
      qm[35] = ej("\u0fec씩뗰鷛㡔푶輂ȫ퐜㊄ꔁ䉌紭".toCharArray(), 97141L, (int)-1500827135L);
      qm[36] = ej(
         "뚂蟴ꅻ﨣앉亅倾駗馻\uf743䩎\udf45쬬풌㳮亇汑ꦉ夘Ṓ㵆\ud8d5⸃쓘ᤕ㏱\u209d㇈엜瞛《뤍쮙囓芊⛗䫗蚉疟춗偘鯌秗㞎峇鯃栖楑잙瀕ᡟ䢉ꔑ쁅椌䎟\ue3daỜㅓ藔\ue989\ue5dd籊\u12d7掩랲䅢勉Ⱙ䞯䀍餒殢슟䓅".toCharArray(),
         54201L,
         (int)396934720L
      );
      qm[37] = ej("ꥷ뵒䥦᭠멝ㇸ奻툡친﵄㜤ᰘ淼瞥⾻뭷놩좴".toCharArray(), 19198L, (int)-1139221119L);
      qm[(int)38L] = ej("᭙\uf855뺙넗ྸ릤鏡뭹㼟ꃀ缨蓢鑡摬\udba2｀⛤".toCharArray(), 2926L, (int)660209399L);
      qm[(int)39L] = ej("甴滤퇔ꥼⲤ꣄喝䊚갘켊\uf5b1쩵齫℔뻬院晵㲄䍚㦰ᦀ칽꾿놹찝\uf548姖㟔怭⌽ⶖ\udf0f✈⿒钄谋샙ྜྷ駋ဃ矔\uf701".toCharArray(), 85786L, 1787941346);
      qm[(int)40L] = ej("㼥탾탆쏾刑↻\ue9e2ᦣ\ue65d곧쩺Ｂ".toCharArray(), 62395L, (int)874246532L);
      qm[(int)41L] = ej("恓溲鳣ⷼ㣹詻㪒ሳᔝ娚ݯ邦偸뭝ퟠ\uf6cf".toCharArray(), 81355L, -795213262);
      qm[42] = ej("⦓쉺踖ḧ툘".toCharArray(), 48751L, -1019573748);
      qm[43] = ej("ꧫ꽄벇ᙝꚒ㓥∳\ud9ee\ueb75ᣘ欽ꉹξᑋ앺ៅ롣꼵챧ி\uef9c뫐넌ڠ毺뙒뮦".toCharArray(), 90028L, 2081816637);
      qm[44] = ej("꠶뒂\ue4d7䑘\uf296".toCharArray(), 4101L, -281765737);
      qm[(int)45L] = ej("旬\uf7ea쑮剹ோ䅿".toCharArray(), 53951L, -1763087181);
      qm[46] = ej("剓늨\uee56\ua62c露始鄑灂嵫睳".toCharArray(), 70536L, (int)-5856760L);
   }
}
