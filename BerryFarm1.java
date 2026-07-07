import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CaveVines;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class BerryFarm1 extends Module {
   private final SettingGroup Bb = this.settings.getDefaultGroup();
   private final SettingGroup lL = this.settings.createGroup("Rotation");
   private final SettingGroup sP = this.settings.createGroup("Auto Features");
   private static final int tO = 100;
   private final Setting<BerryFarm2> Ej = this.Bb
      .add(((Builder)((Builder)((Builder)new Builder().name("farm-mode")).description("Which berry type to farm.")).defaultValue(BerryFarm2.nc)).build());
   private final Setting<Boolean> hz = this.Bb
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("use-bone-meal"))
                  .description("Auto use bone meal on unripe bushes."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> cw = this.Bb
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("bone-meal-delay"))
                  .description("Ticks between each bone meal use."))
               .defaultValue(0))
            .min(0)
            .max((int)20L)
            .sliderMax((int)20L)
            .build()
      );
   private final Setting<Boolean> Es = this.Bb
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-drop"))
                  .description("Auto drop harvested berries."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Double> wH = this.Bb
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
   private final Setting<Double> AT = this.Bb
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("delay"))
               .description("Ticks between each harvest."))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Boolean> By = this.lL
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Rotate toward berry bush before harvesting."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> zv = this.lL
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("silent-rotate"))
                     .description("Send rotation packet only, no visual change."))
                  .defaultValue(false))
               .visible(this.By::get))
            .build()
      );
   private final Setting<Boolean> bw = this.sP
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-order"))
                  .description("Automatically order berries and bone meal when inventory is empty."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> Dp = this.sP
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("order-delay"))
                  .description("Extra delay ticks added on top of smart delay for order actions."))
               .defaultValue(10))
            .min(0)
            .max(100)
            .sliderMax(60)
            .build()
      );
   private int ov = (int)0L;
   private boolean dP = (boolean)((int)0L);
   private int aL = 0;
   private boolean ht = (boolean)((int)0L);
   private BerryFarm ey = BerryFarm.kW;
   private BerryFarm np = BerryFarm.kW;
   private int cE = 0;
   private int Fk = 0;
   private int ln = (int)0L;
   private static String[] nO = new String[25];

   public BerryFarm1() {
      super(StudentAddon3.Df, "Berry-Farm", "Auto harvest ripe sweet berry bushes and glow berries.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.ht = (boolean)((int)0L);
         this.ov = (int)0L;
         this.dP = false;
         this.aL = (int)0L;
         this.ey = BerryFarm.kW;
         this.cE = (int)0L;
         this.Fk = 0;
         this.ln = (int)0L;
      }
   }

   private long gm() {
      if (this.mc.getNetworkHandler() == null) {
         return 0L;
      }

      PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667());
      return a != null ? a.getLatency() : 0L;
   }

   private int gn() {
      long e = this.gm();
      int a;
      if (e < 50L) {
         a = (int)2L;
      } else if (e < 100L) {
         a = (int)3L;
      } else if (e < 200L) {
         a = 5;
      } else if (e < 300L) {
         a = (int)8L;
      } else {
         a = 12;
      }

      return a + (Integer)this.Dp.get();
   }

   private boolean go() {
      for (int b = (int)0L; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty()) {
            if (this.gt() && a.isOf(Items.SWEET_BERRIES)) {
               return false;
            }

            if (this.gu() && a.isOf(Items.GLOW_BERRIES)) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean gp() {
      for (int b = (int)0L; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.isOf(Items.BONE_MEAL)) {
            return false;
         }
      }

      return true;
   }

   private boolean gq() {
      return (boolean)(this.ey != BerryFarm.vL
            && this.ey != BerryFarm.tr
            && this.ey != BerryFarm.vF
            && this.ey != BerryFarm.Cg
            && this.ey != BerryFarm.CA
            && this.ey != BerryFarm.or
            && this.ey != BerryFarm.lG
            && this.ey != BerryFarm.rr
            && this.ey != BerryFarm.cB
         ? (int)0L
         : true);
   }

   @EventHandler
   private void gr(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.gq()) {
            this.gs();
         } else if (!(Boolean)this.bw.get() || !this.go() && (!(Boolean)this.hz.get() || !this.gp())) {
            if (this.dP) {
               this.gz();
            } else if (this.ov > 0) {
               this.ov--;
            } else {
               this.gA(Items.BONE_MEAL, (int)5L);
               if (!this.ht) {
                  if ((Boolean)this.hz.get()) {
                     List<BlockPos> a = this.gw();
                     if (!a.isEmpty()) {
                        this.gy(a.get((int)0L));
                        return;
                     }
                  }

                  this.ht = true;
               }

               List<BlockPos> c = this.gv();
               if (!c.isEmpty()) {
                  this.gx(c.get((int)0L));
                  if ((Boolean)this.Es.get()) {
                     this.dP = (boolean)((int)1L);
                     this.aL = 2;
                  }
               } else {
                  this.ht = false;
               }
            }
         } else {
            this.np = BerryFarm.kW;
            this.cE = 0;
            this.Fk = (int)0L;
            this.ln = 0;
            this.ey = BerryFarm.vL;
         }
      }
   }

   private void gs() {
      switch (this.ey) {
         case vL:
            this.mc.player.networkHandler.sendChatCommand(this.mc.player.method_5477().getString() + "");
            this.cE = 0;
            this.Fk = (int)0L;
            this.ey = BerryFarm.tr;
            break;
         case tr:
            if ((this.Fk += (int)1L) > 100) {
               this.ey = this.np;
               this.Fk = (int)0L;
               return;
            }

            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.ey = BerryFarm.vF;
               this.cE = (int)0L;
            }
            break;
         case vF:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen a)) {
               this.ey = this.np;
               return;
            }

            if (++this.cE < this.gn()) {
               return;
            }

            GenericContainerScreenHandler c = (GenericContainerScreenHandler)a.method_17577();
            if ((int)51L < c.field_7761.size()) {
               this.mc.interactionManager.clickSlot(c.field_7763, 51, (int)0L, SlotActionType.PICKUP, this.mc.player);
            }

            this.cE = (int)0L;
            this.Fk = (int)0L;
            this.ey = BerryFarm.Cg;
            break;
         case Cg:
            if ((this.Fk += (int)1L) > 100) {
               this.ey = this.np;
               this.Fk = 0;
               return;
            }

            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.ey = BerryFarm.CA;
               this.cE = 0;
            }
            break;
         case CA:
            if ((this.Fk += (int)1L) > (int)100L) {
               if (this.mc.currentScreen != null) {
                  this.mc.player.method_7346();
               }

               this.ey = this.np;
               this.Fk = (int)0L;
               return;
            }

            if (!(this.mc.currentScreen instanceof GenericContainerScreen d)) {
               this.ey = this.np;
               return;
            }

            if (++this.cE < this.gn()) {
               return;
            }

            GenericContainerScreenHandler j = (GenericContainerScreenHandler)d.method_17577();

            for (int h = (int)0L; h < j.field_7761.size(); h++) {
               if (((Slot)j.field_7761.get(h)).inventory != this.mc.player.method_31548()) {
                  Item e = ((Slot)j.field_7761.get(h)).getStack().getItem();
                  boolean f = (boolean)((!this.gt() || e != Items.SWEET_BERRIES) && (!this.gu() || e != Items.GLOW_BERRIES) ? 0 : (int)1L);
                  boolean g = (boolean)(e == Items.BONE_MEAL ? (int)1L : 0);
                  if (f != 0 || g != 0) {
                     this.mc.interactionManager.clickSlot(j.field_7763, h, (int)0L, SlotActionType.PICKUP, this.mc.player);
                     this.cE = 0;
                     this.Fk = 0;
                     this.ey = BerryFarm.or;
                     return;
                  }
               }
            }

            if (this.cE > 100) {
               if (this.mc.currentScreen != null) {
                  this.mc.player.method_7346();
               }

               this.ey = this.np;
            }
            break;
         case or:
            if (++this.Fk > 100) {
               if (this.mc.currentScreen != null) {
                  this.mc.player.method_7346();
               }

               this.ey = this.np;
               this.Fk = 0;
               return;
            }

            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.ey = BerryFarm.lG;
               this.cE = 0;
            }
            break;
         case lG:
            if ((this.cE += (int)1L) < this.gn()) {
               return;
            }

            this.mc
               .player
               .networkHandler
               .method_52787(new LookAndOnGround(this.mc.player.method_36454(), 90.0F, this.mc.player.method_24828(), (boolean)((int)0L)));
            this.cE = (int)0L;
            this.Fk = (int)0L;
            this.ey = BerryFarm.rr;
            break;
         case rr:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen k)) {
               this.ey = this.np;
               return;
            }

            if (++this.cE < this.gn()) {
               return;
            }

            GenericContainerScreenHandler m = (GenericContainerScreenHandler)k.method_17577();
            if ((int)15L < m.field_7761.size()) {
               this.mc.interactionManager.clickSlot(m.field_7763, (int)15L, 0, SlotActionType.PICKUP, this.mc.player);
            }

            this.cE = (int)0L;
            this.Fk = (int)0L;
            this.ln = 0;
            this.ey = BerryFarm.cB;
            break;
         case cB:
            if (this.ln >= 3) {
               this.ln = (int)0L;
               this.Fk = 0;
               this.ey = this.np;
               return;
            }

            if (this.mc.currentScreen != null) {
               if ((this.cE += (int)1L) < this.gn()) {
                  return;
               }

               this.cE = 0;
               this.Fk = 0;
               this.mc.player.method_7346();
               this.ln += (int)1L;
            } else {
               this.cE = 0;
               if (++this.Fk > 100) {
                  this.ln = 0;
                  this.Fk = (int)0L;
                  this.ey = this.np;
               }
            }
      }
   }

   private boolean gt() {
      return (boolean)(this.Ej.get() != BerryFarm2.mI && this.Ej.get() != BerryFarm2.nc ? (int)0L : true);
   }

   private boolean gu() {
      return this.Ej.get() == BerryFarm2.hr || this.Ej.get() == BerryFarm2.nc;
   }

   private List<BlockPos> gv() {
      List<BlockPos> f = new ArrayList<>();
      BlockPos g = this.mc.player.method_24515();
      int h = (int)Math.ceil((Double)this.wH.get());

      for (int e = -h; e <= h; e++) {
         for (int d = -h; d <= h; d++) {
            for (int c = -h; c <= h; c++) {
               BlockPos a = g.add(e, d, c);
               if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(a)) > (Double)this.wH.get())) {
                  BlockState b = this.mc.world.method_8320(a);
                  if (this.gt() && b.method_27852(Blocks.SWEET_BERRY_BUSH)) {
                     if ((Integer)b.method_11654(SweetBerryBushBlock.AGE) >= (int)3L) {
                        f.add(a);
                     }
                  } else if (this.gu()) {
                     if (b.method_27852(Blocks.CAVE_VINES) && (Boolean)b.method_11654(CaveVines.BERRIES)) {
                        f.add(a);
                     } else if (b.method_27852(Blocks.CAVE_VINES_PLANT) && (Boolean)b.method_11654(CaveVines.BERRIES)) {
                        f.add(a);
                     }
                  }
               }
            }
         }
      }

      return f;
   }

   private List<BlockPos> gw() {
      List<BlockPos> f = new ArrayList<>();
      BlockPos g = this.mc.player.method_24515();
      int h = (int)Math.ceil((Double)this.wH.get());

      for (int e = -h; e <= h; e++) {
         for (int d = -h; d <= h; d++) {
            for (int c = -h; c <= h; c++) {
               BlockPos a = g.add(e, d, c);
               if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(a)) > (Double)this.wH.get())) {
                  BlockState b = this.mc.world.method_8320(a);
                  if (this.gt() && b.method_27852(Blocks.SWEET_BERRY_BUSH)) {
                     if ((Integer)b.method_11654(SweetBerryBushBlock.AGE) < 3) {
                        f.add(a);
                     }
                  } else if (this.gu()) {
                     if (b.method_27852(Blocks.CAVE_VINES) && !(Boolean)b.method_11654(CaveVines.BERRIES)) {
                        f.add(a);
                     } else if (b.method_27852(Blocks.CAVE_VINES_PLANT) && !(Boolean)b.method_11654(CaveVines.BERRIES)) {
                        f.add(a);
                     }
                  }
               }
            }
         }
      }

      return f;
   }

   private void gx(BlockPos target) {
      if ((Boolean)this.By.get()) {
         Vec3d a = Vec3d.ofCenter(d);
         float b = (float)Rotations.getYaw(a);
         float c = (float)Rotations.getPitch(a);
         if ((Boolean)this.zv.get()) {
            Rotations.rotate(b, c, (int)0L, null);
         } else {
            this.mc.player.method_36456(b);
            this.mc.player.method_36457(c);
            Rotations.rotate(b, c, 0, null);
         }
      }

      BlockHitResult e = new BlockHitResult(Vec3d.ofCenter(d), Direction.UP, d, (boolean)((int)0L));
      this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, e);
      this.mc.player.method_6104(Hand.MAIN_HAND);
      this.ov = ((Double)this.AT.get()).intValue();
   }

   private void gy(BlockPos target) {
      int e = this.gB();
      if (e != -1) {
         int f = this.mc.player.method_31548().getSelectedSlot();
         this.mc.player.method_31548().setSelectedSlot(f);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(e));
         if ((Boolean)this.By.get()) {
            Vec3d a = Vec3d.ofCenter(d);
            float b = (float)Rotations.getYaw(a);
            float c = (float)Rotations.getPitch(a);
            if ((Boolean)this.zv.get()) {
               Rotations.rotate(b, c, 0, null);
            } else {
               this.mc.player.method_36456(b);
               this.mc.player.method_36457(c);
               Rotations.rotate(b, c, 0, null);
            }
         }

         BlockHitResult g = new BlockHitResult(Vec3d.ofCenter(d), Direction.UP, d, false);
         this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, g);
         this.mc.player.method_6104(Hand.MAIN_HAND);
         this.mc.player.method_31548().setSelectedSlot(f);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(f));
         this.ov = (Integer)this.cw.get();
      }
   }

   private void gz() {
      if (this.aL > 0) {
         this.aL -= (int)1L;
      } else {
         boolean h = false;

         for (int g = 0; g < this.mc.player.method_31548().method_5439(); g++) {
            ItemStack c = this.mc.player.method_31548().method_5438(g);
            if (!c.isEmpty()) {
               boolean d = (boolean)(c.isOf(Items.SWEET_BERRIES) && this.gt() ? (int)1L : 0);
               boolean e = (boolean)(c.isOf(Items.GLOW_BERRIES) && this.gu() ? (int)1L : 0);
               if (d != 0 || e != 0) {
                  int f = -1;

                  for (int b = (int)0L; b < this.mc.player.field_7512.slots.size(); b++) {
                     Slot a = (Slot)this.mc.player.field_7512.slots.get(b);
                     if (a.inventory == this.mc.player.method_31548() && a.getIndex() == g) {
                        f = b;
                        break;
                     }
                  }

                  if (f != (int)-1L) {
                     this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, f, 1, SlotActionType.THROW, this.mc.player);
                     h = true;
                     this.aL = (int)3L;
                     break;
                  }
               }
            }
         }

         if (!h) {
            this.dP = false;
         }
      }
   }

   private void gA(Item targetItem, int minAmount) {
      int j = 0;

      for (int b = (int)0L; b < (int)9L; b++) {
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

               if (f != (int)-1L) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, f, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                  break;
               }
            }
         }
      }
   }

   private int gB() {
      for (int a = (int)0L; a < 9; a++) {
         if (this.mc.player.method_31548().method_5438(a).isOf(Items.BONE_MEAL)) {
            return a;
         }
      }

      return -1;
   }

   private static CallSite gC(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[1];
      var10004[(int)0L] = "order ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      gE();
   }

   private static String gD(char[] var0, long var1, int var3) {
      int var4 = (int)1229077055L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void gE() {
      nO[0] = gD("ᗠ༸菛\ud8e8卖䟥鸆퍭ﱪ\ue98a쬉壋뾮\ud82f㡦\ufb0f톷鉝\uf644䀬銓怒ᆢ茟룘\uf7feᆨ\udd09둇㎟锜⒪\udd05ᅓٖ䚜בֿ瘖蟈뜓샎粚\uecc3ഄ쉉柟矍ず캄渍퀗啒砏疙".toCharArray(), 49175L, -1524457799);
      nO[(int)1L] = gD("憡㊼\u05f6闼⿏䈱侳\u2efe푏琉얼뿊式".toCharArray(), 97724L, -1912989832);
      nO[(int)2L] = gD("市ℌ逳䚄⼹洋貴๘륮".toCharArray(), 2703L, -851434157);
      nO[3] = gD("\uabfd뫌졣쉦믭됐͠\uf4ba圑ਆᰛ拺顠".toCharArray(), 26004L, 762337830);
      nO[4] = gD("돰ꘂ『㧒䧊坘볶ꈃ\ud837憈儎ꀽꈨ熏뚬Ὢ\ue3c8䡧왋\u0a3b鯴뒠祭삿儞\uf25f㍾읝툓䰯䤚〿ꆌቈ\ued40⎉纛氆ﴛ\u200e\ue904\ueece쥅".toCharArray(), 31193L, 430734094);
      nO[5] = gD("烸ﵺ冭먀뷦ﴕ䭜\ud7ca\u0fed刎䨿Ἦ喓玏\uef1b\ue68e売秱虶ጝ钲몙ࢻ娟\ue794ⷼ퀛꜓痜쁪슍\uec9aသ".toCharArray(), 42998L, 1856928670);
      nO[6] = gD("\ue50a鋴칆㵮걐ꓫҊ낝줥䁍請儫㽹".toCharArray(), 41057L, 801521447);
      nO[7] = gD("\u008b뮨ઘ耆饛薒⬩辻潿".toCharArray(), 77229L, (int)1534186879L);
      nO[(int)8L] = gD("뇋៴㳘П䝧ܿ叁榳嫍䅙〷쒴밂깝㌞鲾꺗芒ꇓ捏\uf377罺霸芻\ued45Ե\uf49eẑ鋐삽Ĩᖖ\ude13\ue9cc枛ꭓ\ud847﹞飞⮆⫂䠎\udf0bρ".toCharArray(), 37292L, (int)1042572910L);
      nO[9] = gD("⌀ꆦ褹ಉ\uef15诪䅑鐮潎珠".toCharArray(), 4373L, (int)-744341306L);
      nO[10] = gD(
         "粑귵롶唥浿ꤵጋ\uf8d2敐쑬ϖ\uef3b\u2d28睦ઍ葴飫䮓须\uaad7녚讀⍓軟䔑ヱ㞿쥫㋓鈭諟\ud890꧔焛꺘ꦖ钍쎝≂\u2dcf\uf68aച媓ẞ\ude17꜏퇉踀蚌\uec19ꉝ䳅Ւ닐\ud804꾟꒝鍞賎䷒ᑓ\ude53蚍瞑".toCharArray(),
         33641L,
         1316675916
      );
      nO[(int)11L] = gD("皧ꢹ䴶ꪙ捺胚\uf38a碰䵚ة漢뾭".toCharArray(), 8595L, -641848822);
      nO[(int)12L] = gD("轻䚌䝞蒐뽭ꇉ쪜\uea10\ud979篩\uef52읺⁎拻漻᪼伅趚琺勓쩞캚穤ࣅᲰ書\ua8c9ี".toCharArray(), 79206L, -2045215311);
      nO[13] = gD(
         "̈́濪惟느䪩㒾꽋꽞싉釨蛶蠟좇\u2e6fꡠ븭\ue198ꐲ絨㗿䳜狸⏅翍䱑㸚鮩㪻\uea7d㤳出ȿ綔㐜鰔젆꿜\uf000緊⧆䬒介\ue898㰗趉釁艏囖㝘걉뺞됕骀⹐䣄\uea86뭞꣖\uec89畟귛╒쌏츋䐛\ud9fb".toCharArray(), 43697L, -135916245
      );
      nO[14] = gD("⾈႐ʮۂ켈\uf69c⤘恱".toCharArray(), 1489L, (int)584455110L);
      nO[15] = gD("\ud903ꇚ쳶璢\uf250ᗘ".toCharArray(), 30495L, 784806481);
      nO[16] = gD("㺇\ufd90䵶⠲鳽".toCharArray(), 5653L, (int)1144620073L);
      nO[17] = gD("葑幰\ud939訲熳闸幢뎾㎶歀贾ɞ﯂ᷜ猖".toCharArray(), 81989L, -1412289623);
      nO[(int)18L] = gD("焗룩뉫和秞㡥䒝\ud7aa偞삉釒❫慸䄶Ͼ❊\ue95a頩詙ﳛ큲⑼\ud984兒ﾒ".toCharArray(), 26463L, 957331776);
      nO[19] = gD("躱ত䘶屬氼쭺ꃵ훪甸瘽婱쩵놩ⱝ隲ꍪ僻⧻鋶ⰴ䏲⑿쏢꩑㦎扔≊餞籞縟\udc2a⟬逘ڔ嚌⩕".toCharArray(), 56791L, (int)852537712L);
      nO[(int)20L] = gD("蹺㱀\uedc1枠诧龜\ue69c畲ゼ㽪㪏쎮㨲✯㝻墎黖ꈝᏖ롻땔洯嚈퉲沫醋黔".toCharArray(), 98778L, 982886221);
      nO[21] = gD("\ue123䈻\uee96驆죎끘窢⺺칢\ue28c喳".toCharArray(), 20597L, 372544612);
      nO[(int)22L] = gD("ᢰ郓㯼ꒈ᧿\uf22f\udbce抙⮸扎뭽\uef2e\u1c8d\ue529纖䊐酔䂛῍ᚖ妒ㇲ匚愱".toCharArray(), 60447L, (int)-1366395214L);
      nO[(int)23L] = gD("ꄓ䋤෭텀\uf67b".toCharArray(), 35711L, -1519466463);
      nO[24] = gD("챇鿛㛚퍚㊏㽕".toCharArray(), 23786L, (int)-1659385028L);
   }
}
