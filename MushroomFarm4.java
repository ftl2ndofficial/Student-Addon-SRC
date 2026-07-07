import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.meteorclient.utils.world.BlockUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class MushroomFarm4 extends Module {
   private final SettingGroup qP = this.settings.getDefaultGroup();
   private final SettingGroup dA = this.settings.createGroup("Auto Features");
   private final SettingGroup iX = this.settings.createGroup("Stuck Detection");
   private static final int ye = 1;
   private static final int jo = 1;
   private static final int qc = 2;
   private static final int rP = 1;
   private static final int hK = 1;
   private static final double fM = 2.0;
   private static final int zU = 3;
   private static final double jU = 1.2;
   private static final double ni = 12.0;
   private static final long Fw = 3000L;
   private static final int rv = 100;
   private final Setting<MushroomFarm3> At = this.qP
      .add(((Builder)((Builder)((Builder)new Builder().name("mushroom-type")).description("Type of mushroom to farm.")).defaultValue(MushroomFarm3.cV)).build());
   private final Setting<Integer> ul = this.qP
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("repair-target-durability"))
                  .description("Repair axe until durability remaining reaches this value."))
               .defaultValue((int)200L))
            .min((int)1L)
            .max((int)5000L)
            .sliderMax(2500)
            .build()
      );
   private final Setting<Integer> FP = this.qP
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("axe-repair-threshold"))
                  .description("Durability remaining before throwing XP bottle to repair axe."))
               .defaultValue(10))
            .min((int)1L)
            .max(2500)
            .sliderMax(2500)
            .build()
      );
   private final Setting<Boolean> AU = this.qP
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Rotate to look at blocks when interacting."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> at = this.qP
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("client-look"))
                  .description("Also rotate the client camera (visual), not just server-side."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Boolean> qb = this.qP
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("use-bone-meal"))
                  .description("Use bone meal to instantly grow giant mushrooms."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> EC = this.qP
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("range"))
                  .description("Range to work within."))
               .defaultValue((int)5L))
            .min((int)1L)
            .max((int)10L)
            .sliderMax(10)
            .build()
      );
   private final Setting<Boolean> kF = this.qP
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("chat-feedback"))
                  .description("Send status messages."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> tA = this.dA
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-order"))
                  .description("Automatically order mushrooms and bone meal when hotbar is empty."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> xK = this.iX
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-stuck-detection"))
                  .description("Enable automatic stuck detection and recovery."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> Dd = this.iX
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("stuck-time-seconds"))
                  .description("Seconds before considering the bot stuck."))
               .defaultValue((int)30L))
            .min((int)10L)
            .max(120)
            .sliderMax(120)
            .build()
      );
   private int gO = -1;
   private int dd = (int)0L;
   private boolean nD = (boolean)((int)0L);
   private int rs = 0;
   private int jV = 0;
   private int s = (int)0L;
   private List<BlockPos> jr = new ArrayList<>();
   private int eG = (int)0L;
   private MushroomFarm nH = MushroomFarm.xO;
   private boolean kV = (boolean)((int)0L);
   private int jy = 0;
   private BlockPos gR = null;
   private boolean Go = (boolean)((int)0L);
   private long BC = 0L;
   private boolean aB = (boolean)((int)0L);
   private final Random pJ = new Random();
   private int Bt = (int)0L;
   private boolean Dj = false;
   private List<BlockPos> cm = new ArrayList<>();
   private int vK = 0;
   private int uW = 0;
   private int Cx = 0;
   private long uB = 0L;
   private boolean xR = false;
   private MushroomFarm kn = MushroomFarm.ED;
   private int rL = 0;
   private int zX = (int)0L;
   private int wn = 0;
   private long jh = 0L;
   private MushroomFarm hp = null;
   private int uz = -1;
   private int A = 0;
   private int m = 0;
   private static String[] jO = new String[(int)70L];

   public MushroomFarm4() {
      super(StudentAddon3.Df, "Mushroom-Farm", "Automatically farms giant red or brown mushrooms.");
   }

   private Item on() {
      return this.At.get() == MushroomFarm3.wg ? Items.RED_MUSHROOM : Items.BROWN_MUSHROOM;
   }

   private Block oo() {
      return this.At.get() == MushroomFarm3.wg ? Blocks.RED_MUSHROOM : Blocks.BROWN_MUSHROOM;
   }

   private boolean op(Block block) {
      return (boolean)(a != Blocks.RED_MUSHROOM_BLOCK && a != Blocks.BROWN_MUSHROOM_BLOCK && a != Blocks.MUSHROOM_STEM ? false : (int)1L);
   }

   private boolean oq(Block block) {
      return (boolean)(a != Blocks.MYCELIUM
            && a != Blocks.PODZOL
            && a != Blocks.DIRT
            && a != Blocks.GRASS_BLOCK
            && a != Blocks.COARSE_DIRT
            && a != Blocks.SOUL_SAND
            && a != Blocks.NETHERRACK
         ? (int)0L
         : (int)1L);
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.or();
         this.nH = MushroomFarm.xO;
         this.kV = false;
         this.os();
         this.oZ(this.At.get() + "");
      }
   }

   public void onDeactivate() {
      this.oT();
      this.oU();
      this.oZ("AutoMushroomFarmer deactivated.");
   }

   private void or() {
      this.nD = (boolean)((int)0L);
      this.rs = (int)0L;
      this.gO = -1;
      this.dd = 0;
      this.jr.clear();
      this.eG = 0;
      this.jV = (int)0L;
      this.s = 0;
      this.jy = (int)0L;
      this.gR = null;
      this.Go = false;
      this.BC = 0L;
      this.aB = false;
      this.Bt = (int)0L;
      this.Dj = false;
      this.cm.clear();
      this.vK = (int)0L;
      this.uW = 0;
      this.Cx = 0;
      this.uB = System.currentTimeMillis();
      this.kV = false;
      this.xR = (boolean)((int)0L);
      this.kn = MushroomFarm.ED;
      this.rL = 0;
      this.zX = 0;
      this.wn = 0;
   }

   private void os() {
      this.jh = System.currentTimeMillis();
      this.hp = null;
      this.uz = -1;
      this.A = (int)0L;
      this.m = (int)0L;
   }

   private boolean ot() {
      FindItemResult a = InvUtils.find(ax -> ax.getItem() instanceof AxeItem);
      if (!a.found()) {
         return false;
      } else {
         ItemStack b = this.mc.player.method_31548().method_5438(a.slot());
         if (!b.isDamageable()) {
            return false;
         } else {
            return (boolean)(b.getMaxDamage() - b.getDamage() <= this.FP.get() ? (int)1L : (int)0L);
         }
      }
   }

   private void ou() {
      FindItemResult f = InvUtils.find(new Item[]{Items.EXPERIENCE_BOTTLE});
      if (!f.found()) {
         this.pa("No XP bottle found! Stopping.");
         this.ov();
         this.toggle();
      } else if (this.gO != (int)-1L) {
         if (!this.mc.player.method_6079().isOf(Items.EXPERIENCE_BOTTLE)) {
            Item[] var10000 = new Item[(int)1L];
            var10000[0] = Items.EXPERIENCE_BOTTLE;
            FindItemResult c = InvUtils.find(var10000);
            if (!c.found()) {
               this.pa("No XP bottle found! Stopping.");
               this.ov();
               this.toggle();
            } else {
               InvUtils.move().from(c.slot()).toOffhand();
               this.rs = (int)3L;
            }
         } else {
            FindItemResult g = InvUtils.find(a -> a.getItem() instanceof AxeItem);
            if (g.found()) {
               InvUtils.swap(g.slot(), false);
            }

            this.mc
               .getNetworkHandler()
               .method_52787(
                  new Full(
                     this.mc.player.method_23317(),
                     this.mc.player.method_23318(),
                     this.mc.player.method_23321(),
                     this.mc.player.method_36454(),
                     90.0F,
                     this.mc.player.method_24828(),
                     this.mc.player.field_5976
                  )
               );
            this.mc.getNetworkHandler().method_52787(new PlayerInteractItemC2SPacket(Hand.OFF_HAND, (int)0L, this.mc.player.method_36454(), 90.0F));
            this.mc
               .getNetworkHandler()
               .method_52787(
                  new Full(
                     this.mc.player.method_23317(),
                     this.mc.player.method_23318(),
                     this.mc.player.method_23321(),
                     this.mc.player.method_36454(),
                     this.mc.player.method_36455(),
                     this.mc.player.method_24828(),
                     this.mc.player.field_5976
                  )
               );
            this.dd += (int)1L;
            FindItemResult h = InvUtils.find(a -> a.getItem() instanceof AxeItem);
            if (h.found()) {
               ItemStack d = this.mc.player.method_31548().method_5438(h.slot());
               int e = d.getMaxDamage() - d.getDamage();
               if (e >= (Integer)this.ul.get()) {
                  this.oZ(e + "");
                  this.ov();
                  this.dd = (int)0L;
                  this.nD = (boolean)((int)0L);
               }
            }

            this.rs = (int)0L;
         }
      } else {
         ItemStack b = this.mc.player.method_6079();
         if (!b.isEmpty()) {
            for (int a = (int)0L; a < this.mc.player.method_31548().method_5439(); a++) {
               if (this.mc.player.method_31548().method_5438(a) == b) {
                  this.gO = a;
                  break;
               }
            }
         }

         InvUtils.move().from(f.slot()).toOffhand();
         this.rs = (int)3L;
      }
   }

   private void ov() {
      if (this.gO != -1) {
         InvUtils.move().from(this.gO).toOffhand();
         this.gO = (int)-1L;
      }
   }

   private boolean ow() {
      Item c = this.on();

      for (int b = 0; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() == c) {
            return (boolean)((int)0L);
         }
      }

      return (boolean)((int)1L);
   }

   private boolean ox() {
      for (int b = (int)0L; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() == Items.BONE_MEAL) {
            return false;
         }
      }

      return (boolean)((int)1L);
   }

   private boolean oy() {
      return (boolean)(this.nH != MushroomFarm.th
            && this.nH != MushroomFarm.iw
            && this.nH != MushroomFarm.dE
            && this.nH != MushroomFarm.ob
            && this.nH != MushroomFarm.oS
            && this.nH != MushroomFarm.mB
            && this.nH != MushroomFarm.ad
            && this.nH != MushroomFarm.kx
            && this.nH != MushroomFarm.ml
         ? (int)0L
         : (int)1L);
   }

   private String oz() {
      return this.At.get() == MushroomFarm3.wg ? "red mushroom" : "brown mushroom";
   }

   @EventHandler
   private void oA(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.pb();
         if (this.Dj) {
            if ((this.Bt -= (int)1L) <= 0) {
               this.Dj = false;
            }
         } else {
            if (this.Go && this.gR != null) {
               if (this.mc.world.method_8320(this.gR).method_26215()) {
                  this.oT();
               } else if (System.currentTimeMillis() - this.BC > 3000L) {
                  ChatUtils.warning("Block breaking timeout.", new Object[(int)0L]);
                  this.oT();
               }
            }

            this.jV += (int)1L;
            this.oN(Items.BONE_MEAL, 5);
            this.oN(this.on(), (int)4L);
            if (this.nH != MushroomFarm.yJ && this.aB) {
               this.oU();
            }

            int b = this.xR ? this.oY() : this.oX(2);
            if (this.jV >= b) {
               if (!this.xR && this.oV()) {
                  this.oW();
                  return;
               }

               this.jV = 0;
               if (this.s > 0) {
                  this.s--;
                  return;
               }

               this.oB();
            }
         }
      }
   }

   private void oB() {
      if (this.xR) {
         this.xR = false;
      }

      if (this.rs > 0) {
         this.rs -= (int)1L;
      } else if (this.nD) {
         FindItemResult b = InvUtils.find(a -> a.getItem() instanceof AxeItem);
         if (b.found()) {
            ItemStack a = this.mc.player.method_31548().method_5438(b.slot());
            if (a.getMaxDamage() - a.getDamage() >= (Integer)this.ul.get()) {
               this.oZ("Repair complete!");
               this.ov();
               this.nD = false;
               this.dd = 0;
               return;
            }
         }

         this.ou();
      } else if (this.ot()) {
         this.nD = true;
         this.dd = 0;
         this.gO = -1;
         this.oZ("Axe durability low! Starting repair...");
         this.ou();
      } else {
         if ((Boolean)this.tA.get() && (this.ow() || (Boolean)this.qb.get() && this.ox()) && !this.oy()) {
            this.kn = this.nH;
            this.rL = 0;
            this.zX = 0;
            this.wn = 0;
            this.nH = MushroomFarm.th;
         }

         switch (this.nH) {
            case xO:
               if (!this.kV) {
                  this.oE();
                  this.kV = true;
               }
               break;
            case jR:
               this.oF();
               if (!this.jr.isEmpty()) {
                  this.nH = MushroomFarm.ED;
                  this.oZ(this.jr.size() + "");
               }
               break;
            case ED:
               if (this.oH()) {
                  this.s = this.oX(1);
                  this.nH = this.qb.get() && InvUtils.find(new Item[]{Items.BONE_MEAL}).found() ? MushroomFarm.cQ : MushroomFarm.wt;
                  this.jy = 0;
                  this.Cx++;
               }
               break;
            case cQ:
               if (this.oI()) {
                  this.nH = MushroomFarm.wt;
                  this.Cx++;
               }
               break;
            case wt:
               if (this.oJ()) {
                  this.oK();
                  this.nH = MushroomFarm.yJ;
                  this.s = (int)0L;
                  this.jV = (int)0L;
                  this.xR = (boolean)((int)1L);
                  this.oZ("Mushroom grown! Starting harvest.");
               }
               break;
            case yJ:
               if (this.oL()) {
                  this.s = this.oX(1);
                  this.oM();
                  this.nH = MushroomFarm.ED;
                  this.Cx += (int)1L;
                  this.xR = true;
               }
               break;
            case th:
               this.mc.player.networkHandler.sendChatCommand(this.mc.player.method_5477().getString() + "");
               this.rL = (int)0L;
               this.zX = 0;
               this.nH = MushroomFarm.iw;
               break;
            case iw:
               if ((this.zX += (int)1L) > (int)100L) {
                  this.nH = this.kn;
                  this.zX = (int)0L;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.nH = MushroomFarm.dE;
                  this.rL = 0;
               }
               break;
            case dE:
               if (!(this.mc.currentScreen instanceof GenericContainerScreen c)) {
                  this.nH = this.kn;
                  return;
               }

               if (++this.rL < this.oD()) {
                  return;
               }

               GenericContainerScreenHandler e = (GenericContainerScreenHandler)c.method_17577();
               if ((int)51L < e.field_7761.size()) {
                  this.mc.interactionManager.clickSlot(e.field_7763, 51, (int)0L, SlotActionType.PICKUP, this.mc.player);
               }

               this.rL = (int)0L;
               this.zX = (int)0L;
               this.nH = MushroomFarm.ob;
               break;
            case ob:
               if ((this.zX += (int)1L) > 100) {
                  this.nH = this.kn;
                  this.zX = (int)0L;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.nH = MushroomFarm.oS;
                  this.rL = (int)0L;
               }
               break;
            case oS:
               if (++this.zX > 100) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.nH = this.kn;
                  this.zX = 0;
                  return;
               }

               if (!(this.mc.currentScreen instanceof GenericContainerScreen f)) {
                  this.nH = this.kn;
                  return;
               }

               if ((this.rL += (int)1L) < this.oD()) {
                  return;
               }

               GenericContainerScreenHandler j = (GenericContainerScreenHandler)f.method_17577();
               Item k = this.on();

               for (int h = (int)0L; h < j.field_7761.size(); h++) {
                  if (((Slot)j.field_7761.get(h)).inventory != this.mc.player.method_31548()) {
                     Item g = ((Slot)j.field_7761.get(h)).getStack().getItem();
                     if (g == k || g == Items.BONE_MEAL) {
                        this.mc.interactionManager.clickSlot(j.field_7763, h, 0, SlotActionType.PICKUP, this.mc.player);
                        this.rL = (int)0L;
                        this.zX = 0;
                        this.nH = MushroomFarm.mB;
                        return;
                     }
                  }
               }

               if (this.rL > 100) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.nH = this.kn;
               }
               break;
            case mB:
               if ((this.zX += (int)1L) > 100) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.nH = this.kn;
                  this.zX = 0;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.nH = MushroomFarm.ad;
                  this.rL = 0;
               }
               break;
            case ad:
               if (++this.rL < this.oD()) {
                  return;
               }

               this.mc.player.networkHandler.method_52787(new LookAndOnGround(this.mc.player.method_36454(), 90.0F, this.mc.player.method_24828(), false));
               if ((Boolean)this.at.get()) {
                  this.mc.player.method_36457(90.0F);
               }

               this.rL = (int)0L;
               this.zX = (int)0L;
               this.nH = MushroomFarm.kx;
               break;
            case kx:
               if (!(this.mc.currentScreen instanceof GenericContainerScreen l)) {
                  this.nH = this.kn;
                  return;
               }

               if ((this.rL += (int)1L) < this.oD()) {
                  return;
               }

               GenericContainerScreenHandler n = (GenericContainerScreenHandler)l.method_17577();
               if (15 < n.field_7761.size()) {
                  this.mc.interactionManager.clickSlot(n.field_7763, (int)15L, 0, SlotActionType.PICKUP, this.mc.player);
               }

               this.rL = 0;
               this.zX = 0;
               this.wn = 0;
               this.nH = MushroomFarm.ml;
               break;
            case ml:
               if (this.wn >= 3) {
                  this.wn = 0;
                  this.zX = (int)0L;
                  this.nH = this.kn;
                  this.oZ("Order complete.");
                  return;
               }

               if (this.mc.currentScreen != null) {
                  if (++this.rL < this.oD()) {
                     return;
                  }

                  this.rL = 0;
                  this.zX = 0;
                  this.mc.player.method_7346();
                  this.wn += (int)1L;
               } else {
                  this.rL = 0;
                  if ((this.zX += (int)1L) > 100) {
                     this.wn = 0;
                     this.zX = 0;
                     this.nH = this.kn;
                  }
               }
         }
      }
   }

   private long oC() {
      if (this.mc.getNetworkHandler() == null) {
         return 0L;
      }

      PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667());
      return a != null ? a.getLatency() : 0L;
   }

   private int oD() {
      long a = this.oC();
      if (a < 50L) {
         return 2;
      } else if (a < 100L) {
         return 3;
      } else if (a < 200L) {
         return 5;
      } else {
         return a < 300L ? (int)8L : 12;
      }
   }

   private void oE() {
      this.oZ("Analyzing current farm state...");
      this.oF();
      if (this.jr.isEmpty()) {
         this.oZ("No valid farm positions found.");
         this.nH = MushroomFarm.jR;
      } else {
         this.eG = (int)0L;
         this.nH = MushroomFarm.ED;
         this.oZ(this.jr.size() + "");
      }
   }

   private void oF() {
      this.jr.clear();
      BlockPos e = this.mc.player.method_24515();

      for (int d = -(Integer)this.EC.get(); d <= this.EC.get(); d++) {
         for (int c = -(Integer)this.EC.get(); c <= this.EC.get(); c++) {
            for (int b = (int)0L; b >= (int)-3L; b--) {
               BlockPos a = e.add(d, b, c);
               if (this.oG(a)) {
                  this.jr.add(a);
                  break;
               }
            }
         }
      }

      Collections.shuffle(this.jr, this.pJ);
   }

   private boolean oG(BlockPos pos) {
      Block b = this.mc.world.method_8320(a.down()).method_26204();
      if (!this.oq(b)) {
         return false;
      }

      Block c = this.mc.world.method_8320(a).method_26204();
      return (boolean)(c != Blocks.AIR && c != this.oo() && !this.op(c) && !this.op(this.mc.world.method_8320(a.up()).method_26204()) ? (int)0L : true);
   }

   private boolean oH() {
      if (this.eG >= this.jr.size()) {
         return true;
      }

      BlockPos a = this.jr.get(this.eG);
      if (this.op(this.mc.world.method_8320(a).method_26204())) {
         this.oZ(this.eG + (int)1L + "");
         this.oK();
         this.nH = MushroomFarm.yJ;
         this.s = 0;
         return (boolean)((int)0L);
      }

      Block b = this.mc.world.method_8320(a).method_26204();
      if (b == this.oo()) {
         return true;
      }

      if (b != Blocks.AIR) {
         this.pa(this.eG + 1 + "");
         return (boolean)((int)1L);
      }

      Item[] var10000 = new Item[(int)1L];
      var10000[(int)0L] = this.on();
      FindItemResult c = InvUtils.find(var10000);
      if (!c.found()) {
         this.pa("No mushrooms found! Disabling module.");
         this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F));
         this.toggle();
         return true;
      }

      if (!this.oq(this.mc.world.method_8320(a.down()).method_26204())) {
         this.pa(this.eG + (int)1L + "");
         return true;
      }

      if (this.mc.player.method_73189().distanceTo(Vec3d.ofCenter(a)) > ((Integer)this.EC.get()).intValue() + 1.5) {
         return (boolean)((int)1L);
      }

      if ((Boolean)this.AU.get()) {
         this.oP(a);
      }

      if (this.s <= 0) {
         InvUtils.swap(c.slot(), (boolean)((int)0L));
         this.mc
            .getNetworkHandler()
            .method_52787(
               new PlayerInteractBlockC2SPacket(
                  Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(a.down()).add(0.0, 0.5, 0.0), Direction.UP, a.down(), false), 0
               )
            );
         this.s = this.oX((int)1L);
         this.oO();
         return false;
      } else {
         return false;
      }
   }

   private boolean oI() {
      if (!(Boolean)this.qb.get()) {
         return (boolean)((int)1L);
      }

      if (this.eG >= this.jr.size()) {
         return (boolean)((int)1L);
      }

      Item[] var10000 = new Item[1];
      var10000[(int)0L] = Items.BONE_MEAL;
      FindItemResult a = InvUtils.find(var10000);
      if (!a.found()) {
         this.pa("No bone meal found!");
         return true;
      }

      BlockPos b = this.jr.get(this.eG);
      Block c = this.mc.world.method_8320(b).method_26204();
      if (this.op(c)) {
         return (boolean)((int)1L);
      }

      if (c != this.oo()) {
         return (boolean)((int)1L);
      }

      if (this.mc.player.method_73189().distanceTo(Vec3d.ofCenter(b)) > ((Integer)this.EC.get()).intValue() + 1.5) {
         return true;
      }

      if ((Boolean)this.AU.get()) {
         this.oP(b);
      }

      InvUtils.swap(a.slot(), (boolean)((int)0L));
      this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(b), Direction.UP, b, false));
      this.oO();
      return (boolean)((int)0L);
   }

   private boolean oJ() {
      if (this.eG >= this.jr.size()) {
         return true;
      }

      BlockPos a = this.jr.get(this.eG);
      return (boolean)(!this.op(this.mc.world.method_8320(a).method_26204()) && !this.op(this.mc.world.method_8320(a.up()).method_26204()) ? false : (int)1L);
   }

   private void oK() {
      this.cm.clear();
      this.vK = 0;
      this.uW = 0;
      BlockPos f = this.mc.player.method_24515();
      int g = (Integer)this.EC.get() + 3;

      for (int e = -g; e <= g; e++) {
         for (int d = (int)-3L; d <= 20; d++) {
            for (int c = -g; c <= g; c++) {
               BlockPos a = f.add(e, d, c);
               Block b = this.mc.world.method_8320(a).method_26204();
               if (this.op(b) && !this.cm.contains(a)) {
                  this.cm.add(a);
                  this.vK += (int)1L;
               }
            }
         }
      }

      this.cm.sort((ax, bx) -> Integer.compare(bx.method_10264(), ax.method_10264()));
      this.oZ(this.vK + "");
   }

   private boolean oL() {
      if (!this.cm.isEmpty()) {
         BlockPos a = this.cm.get((int)0L);
         double b = this.mc.player.method_33571().y;
         double c = a.method_10264() + 0.5;
         if (c > b + 3.0) {
            if (!this.aB) {
               KeyBinding.setKeyPressed(this.mc.options.jumpKey.getDefaultKey(), true);
               this.aB = (boolean)((int)1L);
            }
         } else {
            this.oU();
         }
      } else {
         this.oU();
      }

      this.oT();
      if (this.eG >= this.jr.size()) {
         this.oZ("All farms processed.");
         return (boolean)((int)1L);
      }

      FindItemResult i = InvUtils.find(a -> a.getItem() instanceof AxeItem);
      FindItemResult j = i.found() ? i : InvUtils.find(a -> a.getItem() instanceof HoeItem);
      this.cm.removeIf(a -> this.mc.world.method_8320(a).method_26215());
      if (this.cm.isEmpty()) {
         this.oK();
      }

      if (this.cm.isEmpty()) {
         this.oZ("" + this.uW + this.vK);
         this.oU();
         return (boolean)((int)1L);
      }

      BlockPos k = this.cm.get(0);
      if (this.mc.world.method_8320(k).method_26215()) {
         this.cm.remove(0);
         this.uW += (int)1L;
         this.s = (int)0L;
         return (boolean)((int)0L);
      }

      if (!(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(k)) > ((Integer)this.EC.get()).intValue() + 2.5)
         && !(this.mc.player.method_33571().distanceTo(Vec3d.ofCenter(k)) < 0.5)) {
         BlockPos l = k;
         if ((Boolean)this.AU.get()) {
            Vec3d d = this.mc.player.method_33571();
            Vec3d e = Vec3d.ofCenter(k);
            Vec3d f = new Vec3d(e.x, Math.min(e.y + 0.499, e.y + (d.y < e.y ? -0.499 : 0.499)), e.z);
            double g = Rotations.getYaw(f);
            double h = Rotations.getPitch(f);
            Rotations.rotate(g, h, 50, () -> {
               if ((Boolean)this.at.get()) {
                  this.mc.player.method_36456((float)g);
                  this.mc.player.method_36457((float)h);
               }

               if (j.found()) {
                  InvUtils.swap(j.slot(), false);
               }

               this.oR(l);
               this.cm.remove(l);
               this.uW++;
               this.oO();
            });
         } else {
            if (j.found()) {
               InvUtils.swap(j.slot(), (boolean)((int)0L));
            }

            this.oR(k);
            this.cm.remove(k);
            this.uW += (int)1L;
            this.oO();
         }

         return (boolean)((int)0L);
      } else {
         ChatUtils.warning("Block too far, skipping.", new Object[(int)0L]);
         this.cm.remove((int)0L);
         this.s = (int)0L;
         return (boolean)((int)0L);
      }
   }

   private void oM() {
      this.eG++;
      this.jy = (int)0L;
      this.oU();
      this.cm.clear();
      this.vK = 0;
      this.uW = 0;
      this.xR = true;
      if (this.eG >= this.jr.size()) {
         this.eG = (int)0L;
         this.oF();
         if (this.jr.isEmpty()) {
            this.nH = MushroomFarm.jR;
         }
      }

      this.oZ("" + (this.eG + (int)1L) + this.jr.size());
   }

   private void oN(Item targetItem, int minAmount) {
      try {
         int h = 0;

         for (int b = 0; b < 9; b++) {
            ItemStack a = this.mc.player.method_31548().method_5438(b);
            if (!a.isEmpty() && a.getItem() == i) {
               h += a.getCount();
            }
         }

         if (h > j) {
            return;
         }

         for (int g = 9; g < this.mc.player.method_31548().method_5439(); g++) {
            ItemStack e = this.mc.player.method_31548().method_5438(g);
            if (!e.isEmpty() && e.getItem() == i) {
               int f = (int)-1L;

               for (int d = (int)0L; d < this.mc.player.field_7512.slots.size(); d++) {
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
      } catch (Exception var9) {
      }
   }

   private void oO() {
      long a = System.currentTimeMillis();
      this.Cx = a - this.uB < 150L ? this.Cx + 1 : 0;
      this.uB = a;
   }

   private void oP(BlockPos pos) {
      if (this.pJ.nextDouble() * 100.0 < 12.0) {
         this.oQ(a.add(this.pJ.nextInt((int)3L) - (int)1L, this.pJ.nextBoolean() ? -1 : (int)0L, this.pJ.nextInt(3) - 1));
      } else {
         this.oQ(a);
      }
   }

   private void oQ(BlockPos pos) {
      Vec3d b = Vec3d.ofCenter(a);
      Vec3d c = b.add((this.pJ.nextDouble() - 0.5) * 1.2, (this.pJ.nextDouble() - 0.5) * 1.2 * 0.5, (this.pJ.nextDouble() - 0.5) * 1.2);
      double d = Rotations.getYaw(c);
      double e = Rotations.getPitch(c);
      Rotations.rotate(d, e, (int)50L, () -> {});
      if ((Boolean)this.at.get()) {
         this.mc.player.method_36456((float)d);
         this.mc.player.method_36457((float)e);
      }
   }

   private void oR(BlockPos pos) {
      Direction b = this.oS(a);
      if (this.mc.interactionManager.isBreakingBlock()) {
         this.mc.interactionManager.updateBlockBreakingProgress(a, b);
      } else {
         this.mc.interactionManager.attackBlock(a, b);
      }

      this.mc.player.method_6104(Hand.MAIN_HAND);
      BlockUtils.breaking = true;
      this.Go = true;
      this.gR = a;
      this.BC = System.currentTimeMillis();
   }

   private Direction oS(BlockPos pos) {
      Vec3d b = this.mc.player.method_33571();
      Vec3d c = Vec3d.ofCenter(a);
      double d = b.x - c.x;
      double e = b.y - c.y;
      double f = b.z - c.z;
      double g = Math.abs(d);
      double h = Math.abs(e);
      double i = Math.abs(f);
      if (h >= g && h >= i) {
         return e > 0.0 ? Direction.UP : Direction.DOWN;
      } else if (g >= i) {
         return d > 0.0 ? Direction.EAST : Direction.WEST;
      } else {
         return f > 0.0 ? Direction.SOUTH : Direction.NORTH;
      }
   }

   private void oT() {
      this.Go = (boolean)((int)0L);
      this.gR = null;
      this.BC = 0L;
   }

   private void oU() {
      if (this.aB) {
         KeyBinding.setKeyPressed(this.mc.options.jumpKey.getDefaultKey(), false);
         this.aB = (boolean)((int)0L);
      }
   }

   private boolean oV() {
      return (boolean)(this.pJ.nextDouble() * 100.0 < 2.0 && !this.Dj && this.Cx > (int)3L ? (int)1L : false);
   }

   private void oW() {
      this.Dj = true;
      this.Bt = this.pJ.nextInt(3) + (int)5L;
      this.Cx = 0;
   }

   private int oX(int base) {
      return Math.max((int)1L, a + this.pJ.nextInt((int)3L) - (int)1L);
   }

   private int oY() {
      return Math.max(1, (int)1L);
   }

   private void oZ(String msg) {
      if ((Boolean)this.kF.get()) {
         this.info(a, new Object[0]);
      }
   }

   private void pa(String msg) {
      if ((Boolean)this.kF.get()) {
         this.warning(a, new Object[0]);
      }
   }

   private void pb() {
      if ((Boolean)this.xK.get()) {
         long a = System.currentTimeMillis();
         boolean b = (boolean)((int)0L);
         if (this.hp != this.nH) {
            this.hp = this.nH;
            b = (boolean)1;
         }

         if (this.uz != this.eG) {
            this.uz = this.eG;
            b = (boolean)((int)1L);
         }

         if (this.A != this.vK || this.m != this.uW) {
            this.A = this.vK;
            this.m = this.uW;
            b = (boolean)((int)1L);
         }

         if (b != 0) {
            this.jh = a;
         }

         if (a - this.jh > ((Integer)this.Dd.get()).intValue() * 1000L) {
            this.pc();
         }
      }
   }

   private void pc() {
      this.pa("Stuck detected! Recovering...");
      switch (this.nH) {
         case ED:
            this.oM();
            this.nH = MushroomFarm.ED;
            break;
         case cQ:
            if (this.oJ()) {
               this.oK();
               this.nH = MushroomFarm.yJ;
            } else {
               this.nH = MushroomFarm.wt;
            }
            break;
         case wt:
            Block a = this.mc.world.method_8320(this.eG < this.jr.size() ? this.jr.get(this.eG) : this.mc.player.method_24515()).method_26204();
            if (a != this.oo()) {
               this.nH = MushroomFarm.ED;
            } else {
               this.oM();
               this.nH = MushroomFarm.ED;
            }
            break;
         case yJ:
            this.oM();
            this.nH = MushroomFarm.ED;
            break;
         default:
            this.nH = MushroomFarm.xO;
            this.kV = false;
      }

      this.jh = System.currentTimeMillis();
      this.s = 0;
      this.jV = (int)0L;
      this.xR = (boolean)((int)1L);
   }

   public String getInfoString() {
      if (this.Dj) {
         return "Paused";
      }

      if (this.nD) {
         return "Repairing axe...";
      }

      String a = this.nH.toString().toLowerCase().replace("_", " ");
      if (this.nH == MushroomFarm.yJ && this.vK > 0) {
         a = a + this.uW + this.vK;
      }

      return this.At.get() + a + (this.eG + 1) + Math.max(1, this.jr.size());
   }

   private static CallSite pn(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"AutoMushroomFarmer activated [", "]."};
   }

   private static CallSite po(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "Axe repaired to ";
      var10004[(int)1L] = " durability.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite pp(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "Found ";
      var10004[(int)1L] = " farm positions.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite pq(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "order ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite pr(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "Starting with ";
      var10004[(int)1L] = " farms.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite ps(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"Giant mushroom already present at farm ", null};
      var10004[(int)1L] = ", harvesting.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite pt(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "Unexpected block at farm ";
      var10004[1] = ", skipping.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite pu(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "Invalid ground at farm ";
      var10004[(int)1L] = ", skipping.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite pv(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"Found ", null};
      var10004[(int)1L] = " mushroom blocks to harvest.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite pw(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "Harvest complete. Blocks: ";
      var10004[(int)1L] = "/";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite px(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "Moving to farm ";
      var10004[(int)1L] = "/";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite py(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[3];
      var10004[(int)0L] = " (";
      var10004[1] = "/";
      var10004[2] = " blocks)";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite pz(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[5];
      var10004[(int)0L] = "[";
      var10004[(int)1L] = "] ";
      var10004[2] = " [";
      var10004[(int)3L] = "/";
      var10004[4] = " farms]";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      pB();
   }

   private static String pA(char[] var0, long var1, int var3) {
      int var4 = (int)-1172430749L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void pB() {
      jO[(int)0L] = pA("ꨠ鬣讖\uf34b태䊰᭵遫\ue34b蠽蝻㋙̒隲댬휤䀶买䅯覛툰\ue8bcĤ⑺甜".toCharArray(), 95375L, (int)-1330855255L);
      jO[1] = pA("瑠\uddbf뇱⋸랕顗錎䎎冦齸哐".toCharArray(), 90530L, -1851346714);
      jO[(int)2L] = pA("䎴灰\ue352ឋ⾐滘坭⎏톚\uea74䉵㜢".toCharArray(), 14630L, 2136189377);
      jO[3] = pA("䃕捉ᘨⲘᒊ\udb4d돣筊硉\ueee7Ⱙ\u0e70\ue273媲".toCharArray(), 58435L, (int)-303470121L);
      jO[4] = pA("\u1754麌퀃쵤뺬\uead7\ue689皘ٲ\ue38dᄌ⃧\ueed0걞걵\uda8c⚼ꍍ꺝\u171bთѴ\ue4ec\ue409⚹প奎錑".toCharArray(), 76896L, -1032360227);
      jO[(int)5L] = pA("舾绒型㿽헃\uf19f".toCharArray(), 32216L, 121834050);
      jO[(int)6L] = pA("寅ᑋ䝨背㍯湍薢ꄨ\uecf7됫ᶍ츊\u173c벃䁾ꂜ蟛\uf2d2膪涃슗蜳艸숙".toCharArray(), 70033L, (int)-420724451L);
      jO[(int)7L] = pA("\ud841\ue06d确䣳ﴚ彤펄湺㫻\ue6bfೊⷩퟂ㴌ￋ\uf6ec쿫糒⭾솕".toCharArray(), 25898L, (int)1931344896L);
      jO[(int)8L] = pA("非魾⮳껡鋽㺡þ飳\uddbe☹髮\uf37d晁䘏鈾푐筡\u0bba\ue647\ueb5a埛檑㵤튟耞迖\udd8f䧕㵸濑".toCharArray(), 39303L, -502560304);
      jO[9] = pA("敞䄭⒟㼧翝쌽䱶僩雉搩륹퉊僎⾿빚䎁泌ዿ\ue651〚얌㰘鬞㬌ﾌ쪾\ue76e픞绰ᶳ祐".toCharArray(), 31529L, (int)91358461L);
      jO[10] = pA("攠圛嘊䯈\ud8dc밾꼭ᱦ".toCharArray(), 36636L, 1009267574);
      jO[(int)11L] = pA("衼".toCharArray(), 60591L, -52713057);
      jO[(int)12L] = pA("ꠔ\ue5f3".toCharArray(), 28336L, 1466115065);
      jO[(int)13L] = pA("\ud97c諄뺠ﲉ䐃ഌୢ뤿덿갂鹆ᮯꌲ㴚̛쭊\uf554ꔿ鮑㩿晴宜ኔ\ue084檠꒛".toCharArray(), 29555L, (int)2074664436L);
      jO[(int)14L] = pA("錫拕ы褐阔斿鋒˲貏\ua6fe綹ẏ郹ཙ쏿软苉\u0a56⺹栐\uf6a9垚찬瑖编螘闔וּ㟱".toCharArray(), 93156L, -1780626977);
      jO[15] = pA("䱑\ue791鱏鯧逝픘ꈖ蕦烶鯙饯퀟올뼙Ꮱ㐟".toCharArray(), 55768L, (int)608263996L);
      jO[(int)16L] = pA("柛╱◒㯍鎗갏\uf50f㗳덅螛∣撡".toCharArray(), 62987L, -1176459581);
      jO[17] = pA("刧ԍ澗顭뉰顴쎀⿀\uf1b8圞瓇헯蟤릍".toCharArray(), 20374L, -1437297522);
      jO[18] = pA("쌼䛥㯿뽙Ⳓ渆\u0a80".toCharArray(), 49056L, -445244361);
      jO[19] = pA("\uf82dᑰẬ\uf602뗒차弆砣挳ﶻ┨曺\udffe뽒犾".toCharArray(), 57164L, -1142281758);
      jO[20] = pA("\ud8df㭨脮聬镩㰨䅵ᠯ\ue65a섖톱缒㮺ꦞޜ\ue0b2磼\ue5e7\u0892迗飱滜됝۫钐鵏듻\u19cfჹ亻\ud8d0".toCharArray(), 59726L, (int)167056649L);
      jO[(int)21L] = pA("\udbfb㢧貴\udca0\uaa37ƍဤ䆍位뫬㤁玒\uf5d2\uf26a镮媛䑿鏒\u0fff‸夁㸉癙".toCharArray(), 98623L, (int)-475942387L);
      jO[(int)22L] = pA("뜈".toCharArray(), 91717L, -861703343);
      jO[23] = pA("ꢆ닪枓Ā倈륙".toCharArray(), 43122L, 1328314835);
      jO[(int)24L] = pA("氙仢㰊奾傧ᖿ✟⑩\ue0df\ue3dd⓪䋓\ue749輁囀១".toCharArray(), 78933L, 1214776973);
      jO[(int)25L] = pA("鴴".toCharArray(), 61373L, (int)1353676140L);
      jO[26] = pA("ꩮ仮퇷믥돛㷻\ued9bࣷ\udcd3\u0bbc锞\ud817ผ⬋\ue9d0쭪쭼ᡳᐚ".toCharArray(), 8847L, (int)-1016238432L);
      jO[(int)27L] = pA("\udab8ซ嵏ꢩ둲劥螾캸\ue5a8殤\u128e獖\ue6b0옑쪭劁".toCharArray(), 94564L, 1434181363);
      jO[(int)28L] = pA("㤾ꉪ漢凛뭄澿칼\uf800迋㛽뇒⾮훬鸉광澚\uf0f2ﵙ䬟짷ꭄ䒫繹倯塈鏲ዴ䛸讲".toCharArray(), 36224L, (int)195513916L);
      jO[29] = pA("⦏ᆮᶶ醮私Ḍღᣵ\uf2e3涔䳦죘\ued1c曆\ue740咊퀰䬵㈗䫛ᬘㄜꊍ㉖㵼뵵킒⫕賙ﭝ\ue612艰ᷜ\u0b84ྛㄚᚂ".toCharArray(), 50483L, 1037607281);
      jO[30] = pA("璠\udf90䋣콄\ud9c3\uedca搴舯류传ꑕㅢ퓪ꀮ଼즲袕正ớ萲\uef37\u0ee9헖ઉ좻减\ue41f岻䏾鏆".toCharArray(), 10615L, -408545379);
      jO[31] = pA("ｯ䖱".toCharArray(), 74158L, (int)-19338369L);
      jO[(int)32L] = pA("펧쏹뒒웊\uf78eꌳ\ue89b睼ꨪ솠밑ﰌ鴂".toCharArray(), 19337L, (int)1191735009L);
      jO[33] = pA("ᯨ燂㿗샭ዪ⊥痺蜚듛娣❽蟀ꞓ擄\u0c4eၞ\uf4f2̓ᰞ즲⯒\uec64퍾ᖇ鈎쓜珨䅾㬐♩馾粞遒잍鱁削㿞뾂뗆".toCharArray(), 65189L, (int)2020316121L);
      jO[(int)34L] = pA("\uf51f䄟é„㩒䠼夋䰟ꐏퟋ٤즎漣\ud809䉟肾卆釙䐐沈\uecee챘ʷ".toCharArray(), 67959L, -971044482);
      jO[(int)35L] = pA("䑇㈱ꔂ\uda6e蒖돗엵瘸鸂ử\ud956∮⍘\ueb88ᐐ".toCharArray(), 43800L, 595804478);
      jO[36] = pA("\uf339∬⸱癇묜鯚ヸ㡒坾蟮濨忔띹볣ꈯꝿ貣亯ᜳ鵁㑢踼礘垸詸ꚑ\ue9fe꼉캪\ude98烬\ue6eb⩖".toCharArray(), 15515L, 1227042836);
      jO[37] = pA("ʯƷ\ue8af\uea83Ѣ璂哜臖\uebf8\udf84駒㢒鵈깴椿죣軝肈㭶矻\ue32f\ue70b\uebf6\ude25蝪䰐㪵嘼侞醭ᦺ寏韍톄득溍ኒჁ".toCharArray(), 74405L, (int)1253357474L);
      jO[(int)38L] = pA("䐵\ue308ﾧ⮚놯꽭\ue206﷼ᤥ邢뫎朣뿹ꌉ悫鬞".toCharArray(), 51099L, -613390497);
      jO[39] = pA("ᄚ憊䲠\uf024༢".toCharArray(), 72208L, (int)2135460258L);
      jO[40] = pA("⍅\uea85㸖ꓖ⣆瑘ᄧ뮎鷳᷏驖ⷯ䈤࣭鶛䐼揶윰\u209fｷ".toCharArray(), 84983L, (int)-1038160492L);
      jO[41] = pA("㌚첒锔㪴쓱ᭇ耪\uf068餫ቼﮅ⒉嘤省솹ᛶ㐯飑ꭟ\udb39썚".toCharArray(), 47268L, 1917847505);
      jO[(int)42L] = pA("斥⍉\u0097\uf805狸⽪❮䰆몽江棱矆ମ鳋⽗\udadc棓饄\u0e6eၢ햜࿖Ზ輓뱞䮏䃿꒸妨\uee36앱篱\ued44毜䠀킏箏借[鞔괃榍够퐙ᓆ亓".toCharArray(), 42300L, 1927995149);
      jO[(int)43L] = pA("隁㽌\udfd6\ud948螒㦬\uf232簞⌯\uf16c挖ꄓ㾆䛏懸獮裩ꏚ寅銳牛鈞殟뿑蟨鯙苨蛞닻⯿ሱ㦍\uf00b妕ࠜ洀풀剑놞筊\ue35d\uf088츂\ue69d褓芀훃邌ᦕ".toCharArray(), 58196L, (int)-846876824L);
      jO[(int)44L] = pA("\u2d9aៜ῭픟鵜疖蕻뺮\ue80c䄈䁌ꚟ쎃粺\ue3bd押\ue1f3됸\ude57\uf8e4豲".toCharArray(), 78929L, -1579181549);
      jO[45] = pA("彽\uefe3ᗦ䶼尗巒ꌂƎ柳〺䕷済䉋\ued6c\uee50訁䍴ꐂ".toCharArray(), 84201L, -1599835926);
      jO[46] = pA("犙흄䍚綤ꈗ嘑፳鬞礟狎슈ꗞ\ue8af".toCharArray(), 64580L, (int)-1244481441L);
      jO[47] = pA("⎂폜涢鐂㋽鑧ଞ蘞쐡쳬嵚걪Ꞣ鍊痷釓㽙減㿏䠍뾕놟⾟앳⺑ޏ㡇坛ꉏग़ꞓ샞\uf219᥇\udd1bI雂냟㕌⾊僉퓈ᡖ␚鉞ឝӚ뿗䩘㍌샚퀁橝蚙友ۚ㻖".toCharArray(), 85990L, (int)728264696L);
      jO[(int)48L] = pA("곤☌豖鬮鶜➟譓ꏻૈኯ눹즾ɩ흠ꅊꛚ༣\uf23cΜ풺맑埶榢儦".toCharArray(), 18734L, 1294315965);
      jO[(int)49L] = pA("⡓ᣍ猇荈愔\ue98d\uf2fa俪\u0adf㯘餙㔯敦촲\ue300".toCharArray(), 81564L, (int)1878107608L);
      jO[(int)50L] = pA("ക\ue8cf㸻\ue85d鰸ᶲ\ue9a3\ude9cਫꏾᆭᛐ뎢ԋ㟫ㇻ觵ᔰᬆ㪖⹐奙".toCharArray(), 11688L, 1768386612);
      jO[(int)51L] = pA("Ƚᎌⓕĳ묷爪\uddf9\ue53a嗤즟㐷瀞\ue009".toCharArray(), 66062L, -1783055336);
      jO[52] = pA("秶钴몡㱛㆖\ue462ݸ๚弁褻엻缭㎱".toCharArray(), 40261L, 1424417613);
      jO[(int)53L] = pA("컒ხ佗⬲梲㉠庆ᰓ胧䛛⌇瘠䫡ሖ\uf42eࠞ븈䐕콝\ufeff拏뉞ꀝ餄騘\ue4ea蒗꒾䪐\u07bfᅷ洑褔ດ凜訒芍ꆛ짏币\uef9b㕓".toCharArray(), 95245L, -1127392896);
      jO[54] = pA("筩技먱鯔拪ℑ鲕嫇쩺㊚锼敠®ꚸ\ud99e㴌፟⠷뢥鸞\ue751䰐\udfec糶偶嚼踞ꆯ땵㕺ﵾ瀝️\ue887귞簌촙䴚젅롌遗".toCharArray(), 27846L, -1456066993);
      jO[(int)55L] = pA("ʍᖢ\uf327㩢⋶唰蓰ꇢ\ueb03ቤ쩻엪ꀲ".toCharArray(), 6751L, (int)1104533080L);
      jO[(int)56L] = pA(
         "ᙁ\ue2fb䳍죬錟\udd2f\udd79鱫妍黛譋䠋Ѩ헇堫閯먐\ua7df絟⁶밑橣㧶直潙啖\ue0df袩\ud9bd뾿欖瞉Ǌ⤘\u1a5f婞橘仌\ue942杇徒懂摞律投淊ˍ郛틓니軛\uf389䳊딚⋄쑚ވ깐\ue6de횞푒".toCharArray(), 3228L, -1624650962
      );
      jO[57] = pA("ă䬉\udcdb㢢ꝑ⭱쓓\u0a63ᠤ᠒\uf245".toCharArray(), 93908L, -22875212);
      jO[58] = pA("\u0ff3飷死ᖭ샀\udce0鿫ﵐ㷪㑋郿꽽".toCharArray(), 49234L, -209624189);
      jO[59] = pA(
         "䫴仸\u0af7뺜ṋ쁤厢ዾ䗍拈퍖鿧䒇鐍⾰潽젚᧼黎\ue35b\uf87bꡈ跬熟뢪㫒畐缒軭⧿풟琱鱐戉㝅\uf41c첒ᡈፏ࿊뮋\ue998眇ᣋ\uda59䊅䡊敁\udf1a┑﹔뢃盖ﾜⷅ⻗\uf153ꦊ뷚栞隓ᖍ컋龆꽠".toCharArray(), 93373L, -1431206165
      );
      jO[60] = pA(
         "飆㭤켘㐞\ue85e㪌묋儆䝾픐㠏\u1259蚩饀溎胆\ue4de딸얝꧸醾╿˛杹皓\uf16f菟\udd1b浊瑵㯬\ue110ˁⵖᲈ菌Ȍửṿﰗꜚ苆ꈏ㡋봐Ῐ赎\uf3db功閑蟀\uea16ᎆ䗖诟\u098dஞ࿘쿂硞ﳒ".toCharArray(), 28997L, (int)1700466862L
      );
      jO[(int)61L] = pA("垶⣪䕶瀲䫀哨".toCharArray(), 87413L, (int)1115293916L);
      jO[(int)62L] = pA("\uf865㺉弒凇廓ꦑ쭲鋊昺䇻偛帼荥".toCharArray(), 14965L, (int)-288998934L);
      jO[63] = pA("憅출㔃騶\ue27c튢禠쬇㸡\ue9ceᩙ众㿾鹐ධ訂\uef52適擘\u009bᆚ\ue774ㅅᵒ헶".toCharArray(), 76487L, (int)-543912259L);
      jO[(int)64L] = pA("ᣥ櫢酪ᷛ\ue01e\ua630䒩磺赸퍲劻\uf4baꞠꗍ菋\uf7b0鹸贰ሜ톨ຈ≞䟸〣媔䲄蜚왼\ue0ecꁰ\uef89搿ད氎ꉚ쳙늊җᰋ눚\ueadd픁뇈峄鏑좀퍍혁".toCharArray(), 78783L, (int)-506296208L);
      jO[(int)65L] = pA("᮳".toCharArray(), 41988L, -169846095);
      jO[66] = pA("ꕭ\ud84d".toCharArray(), 15876L, (int)-384856770L);
      jO[(int)67L] = pA("\u1afc\udb16".toCharArray(), 95473L, -879722700);
      jO[68] = pA("\uf75c\ue6a7菆⻅\ue4c1\uf11e\u2073".toCharArray(), 25975L, -222990196);
      jO[(int)69L] = pA("í\ue389ెឦ盤ᾭ".toCharArray(), 3767L, 353596282);
   }
}
