import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class ShopBuyer5 extends Module {
   private final SettingGroup CQ = this.settings.getDefaultGroup();
   private final Setting<Integer> uh = this.CQ
      .add(((Builder)((Builder)new Builder().name("delay")).defaultValue((int)10L)).min((int)1L).max((int)100L).build());
   private final Setting<Boolean> Ct = this.CQ
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("infinite"))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Integer> wi = this.CQ
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("buy-amount")).defaultValue((int)5L))
               .min(1)
               .sliderMax(100)
               .visible(() -> (boolean)(!this.Ct.get() ? (int)1L : (int)0L)))
            .build()
      );
   private final Setting<ShopBuyer> Gq = this.CQ
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("category"))
               .defaultValue(ShopBuyer.tu))
            .build()
      );
   private final Setting<ShopBuyer1> hf = this.CQ
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("end-items"))
                  .visible(() -> this.Gq.get() == ShopBuyer.tu))
               .defaultValue(ShopBuyer1.yj))
            .build()
      );
   private final Setting<ShopBuyer4> jb = this.CQ
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("nether-items"))
                  .visible(() -> (boolean)(this.Gq.get() == ShopBuyer.uL ? (int)1L : false)))
               .defaultValue(ShopBuyer4.bA))
            .build()
      );
   private final Setting<ShopBuyer3> lC = this.CQ
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("gear-items"))
                  .visible(() -> (boolean)(this.Gq.get() == ShopBuyer.X ? true : (int)0L)))
               .defaultValue(ShopBuyer3.EF))
            .build()
      );
   private final Setting<ShopBuyer2> wc = this.CQ
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("food-items"))
                  .visible(() -> (boolean)(this.Gq.get() == ShopBuyer.ur ? true : (int)0L)))
               .defaultValue(ShopBuyer2.zM))
            .build()
      );
   private int pI = (int)0L;
   private int rJ = 0;
   private int EP = 0;
   private boolean zz = false;
   private int Bs = 0;
   private static String[] vv = new String[13];

   public ShopBuyer5() {
      super(StudentAddon3.Df, "Shop Buyer", "Auto buy shop.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.pI = (int)0L;
         this.rJ = 0;
         this.EP = 0;
         this.zz = false;
         this.Bs = 0;
      }
   }

   @EventHandler
   private void rk(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         this.rt();
         if (this.ru()) {
            ChatUtils.info("Inventory full! Module stopped.", new Object[0]);
            this.toggle();
         } else if (!(Boolean)this.Ct.get() && this.EP >= (Integer)this.wi.get()) {
            this.toggle();
         } else if (this.pI > 0) {
            this.pI -= (int)1L;
         } else {
            ScreenHandler g = this.mc.player.field_7512;
            if (this.rJ != 0 && !(g instanceof GenericContainerScreenHandler)) {
               ChatUtils.info("Shop GUI closed. Module stopped.", new Object[(int)0L]);
               this.toggle();
            } else if (!(g instanceof GenericContainerScreenHandler h)) {
               ChatUtils.sendPlayerMsg("/shop");
               this.pI = (Integer)this.uh.get();
            } else if (this.rJ == 0) {
               this.rn(h);
               this.rJ = (int)1L;
               this.pI = (Integer)this.uh.get();
            } else if (this.rJ == 1) {
               if (this.rl(h, this.rm()) == -1) {
                  this.pI = (Integer)this.uh.get();
               } else {
                  this.ro(h);
                  this.rJ = (int)2L;
                  this.pI = (Integer)this.uh.get();
               }
            } else {
               if (this.rJ == 2) {
                  if (!h.method_7611(13).getStack().isOf(this.rm())) {
                     this.rJ = (int)0L;
                     this.zz = false;
                     this.pI = (Integer)this.uh.get();
                     return;
                  }

                  if (!this.zz) {
                     this.mc.interactionManager.clickSlot(h.field_7763, (int)17L, 0, SlotActionType.PICKUP, this.mc.player);
                     this.zz = (boolean)((int)1L);
                     this.pI = (Integer)this.uh.get();
                     return;
                  }

                  this.rJ = (int)3L;
               }

               if (this.rJ == (int)3L) {
                  if (!h.method_7611((int)13L).getStack().isOf(this.rm())) {
                     this.rJ = (int)0L;
                     this.zz = false;
                     this.pI = (Integer)this.uh.get();
                     return;
                  }

                  if (!(Boolean)this.Ct.get() && this.Bs >= (Integer)this.wi.get()) {
                     this.toggle();
                  } else {
                     this.mc.interactionManager.clickSlot(h.field_7763, 23, (int)0L, SlotActionType.PICKUP, this.mc.player);
                     Item e = this.rm();

                     for (int d = 0; d < this.mc.player.method_31548().method_5439(); d++) {
                        ItemStack b = this.mc.player.method_31548().method_5438(d);
                        if (!b.isEmpty() && b.isOf(e)) {
                           int c = -1;

                           for (int a = (int)0L; a < this.mc.player.field_7512.slots.size(); a++) {
                              if (((Slot)this.mc.player.field_7512.slots.get(a)).inventory == this.mc.player.method_31548()
                                 && ((Slot)this.mc.player.field_7512.slots.get(a)).getIndex() == d) {
                                 c = a;
                                 break;
                              }
                           }

                           if (c != (int)-1L) {
                              this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, c, (int)1L, SlotActionType.THROW, this.mc.player);
                           }
                        }
                     }

                     this.Bs += (int)1L;
                     this.pI = (Integer)this.uh.get();
                  }
               }
            }
         }
      }
   }

   private int rl(GenericContainerScreenHandler handler, Item target) {
      for (int a = (int)0L; a < b.getRows() * 9; a++) {
         if (b.method_7611(a).getStack().isOf(c)) {
            return a;
         }
      }

      return (int)-1L;
   }

   private Item rm() {
      return switch ((ShopBuyer)this.Gq.get()) {
         case tu -> this.rp();
         case uL -> this.rq();
         case X -> this.rr();
         case ur -> this.rs();
      };
   }

   private void rn(GenericContainerScreenHandler handler) {
      Item c = switch ((ShopBuyer)this.Gq.get()) {
         case tu -> Items.END_STONE;
         case uL -> Items.NETHERRACK;
         case X -> Items.TOTEM_OF_UNDYING;
         case ur -> Items.COOKED_BEEF;
      };

      for (int a = (int)0L; a < b.getRows() * 9; a++) {
         if (b.method_7611(a).getStack().isOf(c)) {
            this.mc.interactionManager.clickSlot(b.field_7763, a, (int)0L, SlotActionType.PICKUP, this.mc.player);
            return;
         }
      }
   }

   private void ro(GenericContainerScreenHandler handler) {
      Item b = this.rm();
      int c = this.rl(a, b);
      if (c != (int)-1L) {
         this.mc.interactionManager.clickSlot(a.field_7763, c, (int)0L, SlotActionType.PICKUP, this.mc.player);
      }
   }

   private Item rp() {
      return switch ((ShopBuyer1)this.hf.get()) {
         case yj -> Items.ENDER_CHEST;
         case mu -> Items.ENDER_PEARL;
         case yZ -> Items.END_STONE;
         case gB -> Items.DRAGON_BREATH;
         case gC -> Items.END_ROD;
         case nR -> Items.CHORUS_FRUIT;
         case iq -> Items.POPPED_CHORUS_FRUIT;
         case wz -> Items.SHULKER_SHELL;
         case BB -> Items.SHULKER_BOX;
      };
   }

   private Item rq() {
      return switch ((ShopBuyer4)this.jb.get()) {
         case bA -> Items.BLAZE_ROD;
         case vR -> Items.NETHER_WART;
         case kf -> Items.GLOWSTONE_DUST;
         case e -> Items.MAGMA_CREAM;
         case Bp -> Items.GHAST_TEAR;
         case sH -> Items.QUARTZ;
         case ES -> Items.SOUL_SAND;
         case we -> Items.MAGMA_BLOCK;
         case aj -> Items.CRYING_OBSIDIAN;
      };
   }

   private Item rr() {
      return switch ((ShopBuyer3)this.lC.get()) {
         case EF -> Items.OBSIDIAN;
         case ys -> Items.END_CRYSTAL;
         case CZ -> Items.RESPAWN_ANCHOR;
         case tT -> Items.GLOWSTONE;
         case fb -> Items.TOTEM_OF_UNDYING;
         case D -> Items.ENDER_PEARL;
         case rz -> Items.GOLDEN_APPLE;
         case yw -> Items.EXPERIENCE_BOTTLE;
         case uO -> Items.TIPPED_ARROW;
      };
   }

   private Item rs() {
      return switch ((ShopBuyer2)this.wc.get()) {
         case zM -> Items.POTATO;
         case gv -> Items.SWEET_BERRIES;
         case xw -> Items.MELON_SLICE;
         case bY -> Items.CARROT;
         case gk -> Items.APPLE;
         case wp -> Items.COOKED_CHICKEN;
         case qz -> Items.COOKED_BEEF;
         case Fn -> Items.GOLDEN_CARROT;
         case dx -> Items.GOLDEN_APPLE;
      };
   }

   private void rt() {
      int b = this.mc.player.method_31548().getSelectedSlot();
      if (!this.mc.player.method_31548().method_5438(b).isEmpty()) {
         for (int a = (int)0L; a < 9; a++) {
            if (this.mc.player.method_31548().method_5438(a).isEmpty()) {
               this.mc.player.method_31548().setSelectedSlot(a);
               return;
            }
         }
      }
   }

   private boolean ru() {
      for (int a = (int)0L; a < this.mc.player.method_31548().method_5439(); a++) {
         if (this.mc.player.method_31548().method_5438(a).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   static {
      rB();
   }

   private static String rA(char[] var0, long var1, int var3) {
      int var4 = (int)1101215216L ^ var3;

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

   private static void rB() {
      vv[0] = rA("趽㩖쮣愒亡ੰ弤\uf67e".toCharArray(), 44977L, -1932426737);
      vv[1] = rA("\uf318滐셖ᤢ\uf3dd".toCharArray(), 68942L, (int)1783730052L);
      vv[(int)2L] = rA("ጶ䎮\udb69ᦛਖ਼\udcbc㸺ᮺ핶瘮".toCharArray(), 34380L, -259527280);
      vv[3] = rA("\u1ccdｕ\udc35\uf8ea\udafa\ue46eซ앢".toCharArray(), 82779L, (int)-789622149L);
      vv[(int)4L] = rA("ν㠓赕횻፤⊭뇣㡎Ⱙ⽏".toCharArray(), 92645L, 1167092549);
      vv[(int)5L] = rA("铈︄䇓㤯㚫\uec57䗺嫖脌灼聧ᜬ".toCharArray(), 35589L, -1962533623);
      vv[6] = rA("䒷\ue944衇ᔍ䧹䴤㒚惢뿠썜".toCharArray(), 33034L, (int)-1558473360L);
      vv[7] = rA("秾\uf084\ue473㟎\uf6f6㲐孙깂븦⾟".toCharArray(), 58252L, 371271372);
      vv[8] = rA("⒵ꁌ諺岰饜蟯릛딖梍⡜懶\udd60\udb9c궃".toCharArray(), 90L, (int)-1837755684L);
      vv[(int)9L] = rA("\uf754\ueb49饶츲\u0e5dᵩ∳⼒\uec4a".toCharArray(), 14302L, 1667310751);
      vv[10] = rA("始栰ఛꚜ僤".toCharArray(), 19963L, -565731629);
      vv[(int)11L] = rA("툙뙿ⲉ砾ﾠ륙㇠럅\ud9b1힙\u197c\udd9a蹂玑\ue86f\uf86fᣓ㴾鸾\udace鯺榐ᗾ桄鎨郖踏퀫닙ﺻ䰐".toCharArray(), 45677L, -1981331880);
      vv[12] = rA("㴳흥\uec04ﴃꨆ贚莊밦ȸ嶘먂讔쟍㇈\uf6daꙑ濞屸숴ⰷ禣爙궳╗䈍삋삑ꔋమⷸ溚∑".toCharArray(), 95143L, (int)-1261249148L);
   }
}
