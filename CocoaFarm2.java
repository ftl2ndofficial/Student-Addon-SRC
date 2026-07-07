import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.meteorclient.utils.world.BlockUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CocoaBlock;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.PlayerListEntry;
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

public class CocoaFarm2 extends Module {
   private final SettingGroup rK = this.settings.getDefaultGroup();
   private final SettingGroup Ak = this.settings.createGroup("Auto Features");
   private final SettingGroup eS = this.settings.createGroup("Stuck Detection");
   private static final int zf = 1;
   private static final int wB = 0;
   private static final double CJ = 2.0;
   private static final int oM = 3;
   private static final double zJ = 1.2;
   private static final double fh = 12.0;
   private static final int oO = 100;
   private final Setting<Integer> Ao = this.rK
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("repair-target-durability")).description("Repair hoe until durability remaining reaches this value."))
               .defaultValue(200))
            .min(1)
            .max((int)5000L)
            .sliderMax(2500)
            .build()
      );
   private final Setting<Integer> oC = this.rK
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("hoe-repair-threshold")).description("Durability remaining before throwing XP bottle to repair hoe."))
               .defaultValue(10))
            .min(1)
            .max(2500)
            .sliderMax(2500)
            .build()
      );
   private final Setting<Boolean> BF = this.rK
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Rotate to look at blocks when interacting."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> yo = this.rK
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("client-look"))
                  .description("Also rotate the client camera (visual)."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Boolean> vj = this.rK
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("use-bone-meal"))
                  .description("Use bone meal to instantly grow cocoa pods."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> lW = this.rK
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("range")).description("Range to scan for jungle logs.")).defaultValue((int)5L))
            .min((int)1L)
            .max((int)10L)
            .sliderMax((int)10L)
            .build()
      );
   private final Setting<Boolean> mH = this.rK
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("chat-feedback"))
                  .description("Send status messages."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> tj = this.Ak
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-order"))
                  .description("Automatically order cocoa beans and bone meal when inventory is empty."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> wV = this.Ak
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("order-delay")).description("Extra delay ticks added on top of smart delay for order actions."))
               .defaultValue((int)10L))
            .min(0)
            .max((int)100L)
            .sliderMax(60)
            .build()
      );
   private final Setting<Boolean> so = this.eS
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-stuck-detection"))
                  .description("Enable automatic stuck detection and recovery."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> gl = this.eS
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("stuck-time-seconds")).description("Seconds before considering the bot stuck.")).defaultValue(30))
            .min((int)10L)
            .max((int)120L)
            .sliderMax((int)120L)
            .build()
      );
   private final List<CocoaFarm> xD = new ArrayList<>();
   private int ol = 0;
   private CocoaFarm1 eb;
   private boolean ds;
   private int kk = 0;
   private int op = 0;
   private boolean bN = false;
   private boolean pM = false;
   private int jt = (int)0L;
   private int ma = (int)0L;
   private long Ax = 0L;
   private int oN = -1;
   private int iD = (int)0L;
   private boolean fG = false;
   private int jG = 0;
   private CocoaFarm1 qH = CocoaFarm1.lu;
   private int ea = 0;
   private int pQ = (int)0L;
   private int lB = 0;
   private long fZ = 0L;
   private CocoaFarm1 Eo = null;
   private int AR = (int)-1L;
   private final Random oQ = new Random();
   private static String[] oy = new String[(int)56L];

   public CocoaFarm2() {
      super(StudentAddon3.Df, "Cocoa-Farm", "Automatically plants and harvests cocoa pods on jungle logs.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.ic();
         this.eb = CocoaFarm1.nm;
         this.ds = false;
         this.id();
         this.iA("CocoaFarm activated.");
      }
   }

   public void onDeactivate() {
      this.iA("CocoaFarm deactivated.");
   }

   private void ic() {
      this.xD.clear();
      this.ol = (int)0L;
      this.kk = 0;
      this.op = (int)0L;
      this.bN = (boolean)((int)0L);
      this.pM = (boolean)((int)0L);
      this.jt = 0;
      this.ma = 0;
      this.Ax = System.currentTimeMillis();
      this.fG = (boolean)((int)0L);
      this.jG = (int)0L;
      this.oN = (int)-1L;
      this.iD = (int)0L;
      this.ds = false;
      this.qH = CocoaFarm1.lu;
      this.ea = 0;
      this.pQ = 0;
      this.lB = 0;
   }

   private void id() {
      this.fZ = System.currentTimeMillis();
      this.Eo = null;
      this.AR = (int)-1L;
   }

   private boolean ie() {
      for (int b = (int)0L; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() == Items.COCOA_BEANS) {
            return false;
         }
      }

      return true;
   }

   private boolean if() {
      for (int b = 0; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() == Items.BONE_MEAL) {
            return false;
         }
      }

      return true;
   }

   private boolean ig() {
      return (boolean)(this.eb != CocoaFarm1.Fd
            && this.eb != CocoaFarm1.Be
            && this.eb != CocoaFarm1.eV
            && this.eb != CocoaFarm1.bf
            && this.eb != CocoaFarm1.rh
            && this.eb != CocoaFarm1.Cq
            && this.eb != CocoaFarm1.nS
            && this.eb != CocoaFarm1.EN
            && this.eb != CocoaFarm1.aH
         ? false
         : (int)1L);
   }

   private long ih() {
      if (this.mc.getNetworkHandler() == null) {
         return 0L;
      }

      PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667());
      return a != null ? a.getLatency() : 0L;
   }

   private int ii() {
      long e = this.ih();
      int a;
      if (e < 50L) {
         a = 2;
      } else if (e < 100L) {
         a = 3;
      } else if (e < 200L) {
         a = (int)5L;
      } else if (e < 300L) {
         a = 8;
      } else {
         a = (int)12L;
      }

      return a + (Integer)this.wV.get();
   }

   @EventHandler
   private void ij(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.iC();
         if (this.pM) {
            if (--this.jt <= 0) {
               this.pM = (boolean)((int)0L);
            }
         } else {
            if (this.eb == CocoaFarm1.up && !this.xD.isEmpty()) {
               for (CocoaFarm d : this.xD) {
                  BlockPos a = d.hY();
                  BlockState b = this.mc.world.method_8320(a);
                  if (b.method_26204() == Blocks.COCOA && (Integer)b.method_11654(CocoaBlock.AGE) >= 2 && !this.iw(a)) {
                     FindItemResult c = InvUtils.find(ax -> ax.getItem() instanceof AxeItem);
                     if (c.found()) {
                        InvUtils.swap(c.slot(), (boolean)((int)0L));
                     }

                     if ((Boolean)this.BF.get()) {
                        Rotations.rotate(Rotations.getYaw(Vec3d.ofCenter(a)), Rotations.getPitch(Vec3d.ofCenter(a)), 50, () -> BlockUtils.breakBlock(a, true));
                     } else {
                        BlockUtils.breakBlock(a, (boolean)((int)1L));
                     }
                     break;
                  }
               }
            }

            this.kk++;
            int f = this.bN ? (int)1L : this.iz((int)1L);
            if (this.kk >= f) {
               if (!this.bN && this.ix()) {
                  this.iy();
                  return;
               }

               this.kk = 0;
               if (this.op > 0) {
                  this.op -= (int)1L;
                  return;
               }

               this.ik();
            }
         }
      }
   }

   private void ik() {
      if (this.bN) {
         this.bN = false;
      }

      if (this.jG > 0) {
         this.jG--;
      } else if (this.fG) {
         FindItemResult b = InvUtils.find(a -> a.getItem() instanceof HoeItem);
         if (b.found()) {
            ItemStack a = this.mc.player.method_31548().method_5438(b.slot());
            if (a.getMaxDamage() - a.getDamage() >= (Integer)this.Ao.get()) {
               this.iA("Repair complete!");
               this.it();
               this.fG = false;
               this.iD = 0;
               return;
            }
         }

         this.is();
      } else if (this.ir()) {
         this.fG = true;
         this.iD = 0;
         this.oN = (int)-1L;
         this.iA("Hoe durability low! Starting repair...");
         this.is();
      } else {
         if ((Boolean)this.tj.get() && (this.ie() || (Boolean)this.vj.get() && this.if()) && !this.ig()) {
            this.qH = this.eb;
            this.ea = (int)0L;
            this.pQ = 0;
            this.lB = 0;
            this.eb = CocoaFarm1.Fd;
         }

         switch (this.eb) {
            case nm:
               if (!this.ds) {
                  this.il();
                  this.ds = true;
               }
               break;
            case fH:
               this.im();
               if (!this.xD.isEmpty()) {
                  this.eb = CocoaFarm1.lu;
                  this.iA(this.xD.size() + "");
               } else {
                  this.iB("No jungle logs found in range!");
               }
               break;
            case lu:
               if (this.in()) {
                  this.eb = this.vj.get() ? CocoaFarm1.hP : CocoaFarm1.aP;
                  this.iA("All slots planted.");
               }
               break;
            case hP:
               if (this.io()) {
                  this.eb = CocoaFarm1.up;
                  this.iA("Bone meal done, harvesting.");
               }
               break;
            case aP:
               boolean e = (boolean)((int)0L);

               for (CocoaFarm d : this.xD) {
                  BlockState c = this.mc.world.method_8320(d.hY());
                  if (c.method_26204() == Blocks.COCOA && (Integer)c.method_11654(CocoaBlock.AGE) >= 2) {
                     e = (boolean)1;
                     break;
                  }
               }

               if (e != 0) {
                  this.eb = CocoaFarm1.up;
                  this.kk = 0;
                  this.bN = true;
               }
               break;
            case up:
               boolean h = false;

               for (CocoaFarm g : this.xD) {
                  BlockState f = this.mc.world.method_8320(g.hY());
                  if (f.method_26204() == Blocks.COCOA && (Integer)f.method_11654(CocoaBlock.AGE) >= (int)2L) {
                     h = true;
                     break;
                  }
               }

               if (!h) {
                  this.ol = 0;
                  this.iq();
                  this.eb = CocoaFarm1.lu;
                  this.bN = (boolean)((int)1L);
                  this.iA("Harvest done, replanting.");
               }
               break;
            case Fd:
               this.mc.player.networkHandler.sendChatCommand(this.mc.player.method_5477().getString() + "");
               this.ea = 0;
               this.pQ = (int)0L;
               this.eb = CocoaFarm1.Be;
               break;
            case Be:
               if (++this.pQ > (int)100L) {
                  this.eb = this.qH;
                  this.pQ = (int)0L;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.eb = CocoaFarm1.eV;
                  this.ea = (int)0L;
               }
               break;
            case eV:
               if (!(this.mc.currentScreen instanceof GenericContainerScreen i)) {
                  this.eb = this.qH;
                  return;
               }

               if (++this.ea < this.ii()) {
                  return;
               }

               GenericContainerScreenHandler k = (GenericContainerScreenHandler)i.method_17577();
               if ((int)51L < k.field_7761.size()) {
                  this.mc.interactionManager.clickSlot(k.field_7763, (int)51L, 0, SlotActionType.PICKUP, this.mc.player);
               }

               this.ea = 0;
               this.pQ = 0;
               this.eb = CocoaFarm1.bf;
               break;
            case bf:
               if ((this.pQ += (int)1L) > (int)100L) {
                  this.eb = this.qH;
                  this.pQ = 0;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.eb = CocoaFarm1.rh;
                  this.ea = (int)0L;
               }
               break;
            case rh:
               if (++this.pQ > (int)100L) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.eb = this.qH;
                  this.pQ = 0;
                  return;
               }

               if (!(this.mc.currentScreen instanceof GenericContainerScreen l)) {
                  this.eb = this.qH;
                  return;
               }

               if (++this.ea < this.ii()) {
                  return;
               }

               GenericContainerScreenHandler p = (GenericContainerScreenHandler)l.method_17577();

               for (int n = 0; n < p.field_7761.size(); n++) {
                  if (((Slot)p.field_7761.get(n)).inventory != this.mc.player.method_31548()) {
                     Item m = ((Slot)p.field_7761.get(n)).getStack().getItem();
                     if (m == Items.COCOA_BEANS || m == Items.BONE_MEAL) {
                        this.mc.interactionManager.clickSlot(p.field_7763, n, 0, SlotActionType.PICKUP, this.mc.player);
                        this.ea = (int)0L;
                        this.pQ = (int)0L;
                        this.eb = CocoaFarm1.Cq;
                        return;
                     }
                  }
               }

               if (this.ea > (int)100L) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.eb = this.qH;
               }
               break;
            case Cq:
               if ((this.pQ += (int)1L) > (int)100L) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.eb = this.qH;
                  this.pQ = (int)0L;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.eb = CocoaFarm1.nS;
                  this.ea = (int)0L;
               }
               break;
            case nS:
               if ((this.ea += (int)1L) < this.ii()) {
                  return;
               }

               this.mc
                  .player
                  .networkHandler
                  .method_52787(new LookAndOnGround(this.mc.player.method_36454(), 90.0F, this.mc.player.method_24828(), (boolean)((int)0L)));
               if ((Boolean)this.yo.get()) {
                  this.mc.player.method_36457(90.0F);
               }

               this.ea = (int)0L;
               this.pQ = (int)0L;
               this.eb = CocoaFarm1.EN;
               break;
            case EN:
               if (!(this.mc.currentScreen instanceof GenericContainerScreen q)) {
                  this.eb = this.qH;
                  return;
               }

               if ((this.ea += (int)1L) < this.ii()) {
                  return;
               }

               GenericContainerScreenHandler s = (GenericContainerScreenHandler)q.method_17577();
               if ((int)15L < s.field_7761.size()) {
                  this.mc.interactionManager.clickSlot(s.field_7763, (int)15L, 0, SlotActionType.PICKUP, this.mc.player);
               }

               this.ea = 0;
               this.pQ = 0;
               this.lB = (int)0L;
               this.eb = CocoaFarm1.aH;
               break;
            case aH:
               if (this.lB >= 3) {
                  this.lB = (int)0L;
                  this.pQ = (int)0L;
                  this.eb = this.qH;
                  this.iA("Order complete.");
                  return;
               }

               if (this.mc.currentScreen != null) {
                  if ((this.ea += (int)1L) < this.ii()) {
                     return;
                  }

                  this.ea = (int)0L;
                  this.pQ = (int)0L;
                  this.mc.player.method_7346();
                  this.lB += (int)1L;
               } else {
                  this.ea = 0;
                  if ((this.pQ += (int)1L) > (int)100L) {
                     this.lB = (int)0L;
                     this.pQ = 0;
                     this.eb = this.qH;
                  }
               }
         }
      }
   }

   private void il() {
      this.iA("Analyzing farm...");
      this.im();
      if (this.xD.isEmpty()) {
         this.iB("No jungle logs found in range!");
         this.eb = CocoaFarm1.fH;
      } else {
         this.ol = (int)0L;
         this.eb = CocoaFarm1.lu;
         this.iA(this.xD.size() + "");
      }
   }

   private void im() {
      this.xD.clear();
      BlockPos h = this.mc.player.method_24515();
      int i = (Integer)this.lW.get();

      for (int g = -i; g <= i; g++) {
         for (int f = -3; f <= 10; f++) {
            for (int e = -i; e <= i; e++) {
               BlockPos d = h.add(g, f, e);
               if (this.mc.world.method_8320(d).method_26204() == Blocks.JUNGLE_LOG) {
                  Direction[] var10000 = new Direction[]{Direction.NORTH, null, null, null};
                  var10000[(int)1L] = Direction.SOUTH;
                  var10000[2] = Direction.EAST;
                  var10000[(int)3L] = Direction.WEST;

                  for (Direction c : var10000) {
                     BlockPos a = d.offset(c);
                     Block b = this.mc.world.method_8320(a).method_26204();
                     if (b == Blocks.AIR || b == Blocks.COCOA) {
                        this.xD.add(new CocoaFarm(d, c));
                     }
                  }
               }
            }
         }
      }
   }

   private boolean in() {
      boolean d = (boolean)1;

      for (CocoaFarm c : this.xD) {
         Block a = this.mc.world.method_8320(c.hY()).method_26204();
         if (a != Blocks.COCOA && a == Blocks.AIR && this.mc.world.method_8320(c.dc).method_26204() == Blocks.JUNGLE_LOG && !this.iw(c.hY())) {
            Item[] var10000 = new Item[(int)1L];
            var10000[0] = Items.COCOA_BEANS;
            FindItemResult b = InvUtils.find(var10000);
            if (!b.found()) {
               this.iB("No cocoa beans! Stopping.");
               this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F));
               this.toggle();
               return (boolean)((int)0L);
            }

            InvUtils.swap(b.slot(), false);
            if ((Boolean)this.BF.get()) {
               this.iu(Vec3d.ofCenter(c.dc));
            }

            this.mc
               .getNetworkHandler()
               .method_52787(
                  new PlayerInteractBlockC2SPacket(
                     Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(c.dc).add(Vec3d.of(c.oi.getVector()).multiply(0.5)), c.oi, c.dc, (boolean)((int)0L)), 0
                  )
               );
            this.iv();
            d = (boolean)((int)0L);
            return (boolean)((int)0L);
         }
      }

      return d;
   }

   private boolean io() {
      for (CocoaFarm c : this.xD) {
         BlockState a = this.mc.world.method_8320(c.hY());
         if (a.method_26204() == Blocks.COCOA && (Integer)a.method_11654(CocoaBlock.AGE) < 2 && !this.iw(c.hY())) {
            Item[] var10000 = new Item[(int)1L];
            var10000[(int)0L] = Items.BONE_MEAL;
            FindItemResult b = InvUtils.find(var10000);
            if (!b.found()) {
               this.iB("No bone meal!");
               return true;
            }

            InvUtils.swap(b.slot(), false);
            if ((Boolean)this.BF.get()) {
               this.iu(Vec3d.ofCenter(c.hY()));
            }

            this.mc
               .interactionManager
               .interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(c.hY()), c.oi.getOpposite(), c.hY(), false));
            this.iv();
            return false;
         }
      }

      return true;
   }

   private void ip() {
      this.ol += (int)1L;
      this.bN = (boolean)((int)1L);
      if (this.ol >= this.xD.size()) {
         this.ol = 0;
         this.iq();
      }

      this.iA("" + (this.ol + (int)1L) + this.xD.size());
   }

   private void iq() {
      int a = this.xD.size();
      this.im();
      if (this.xD.isEmpty()) {
         this.iB("No cocoa slots found. Waiting...");
         this.eb = CocoaFarm1.fH;
      }

      if (this.ol >= this.xD.size()) {
         this.ol = 0;
      }

      if (this.xD.size() != a) {
         this.iA(this.xD.size() + "");
      }
   }

   private boolean ir() {
      FindItemResult a = InvUtils.find(ax -> ax.getItem() instanceof HoeItem);
      if (!a.found()) {
         return false;
      } else {
         ItemStack b = this.mc.player.method_31548().method_5438(a.slot());
         if (!b.isDamageable()) {
            return false;
         } else {
            return (boolean)(b.getMaxDamage() - b.getDamage() <= this.oC.get() ? (int)1L : false);
         }
      }
   }

   private void is() {
      Item[] var10000 = new Item[(int)1L];
      var10000[0] = Items.EXPERIENCE_BOTTLE;
      FindItemResult e = InvUtils.find(var10000);
      if (!e.found()) {
         this.iB("No XP bottle found! Stopping.");
         this.it();
         this.toggle();
      } else if (this.oN != (int)-1L) {
         if (!this.mc.player.method_6079().isOf(Items.EXPERIENCE_BOTTLE)) {
            var10000 = new Item[(int)1L];
            var10000[(int)0L] = Items.EXPERIENCE_BOTTLE;
            FindItemResult c = InvUtils.find(var10000);
            if (!c.found()) {
               this.iB("No XP bottle found! Stopping.");
               this.it();
               this.toggle();
            } else {
               InvUtils.move().from(c.slot()).toOffhand();
               this.jG = (int)3L;
            }
         } else {
            FindItemResult f = InvUtils.find(a -> a.getItem() instanceof HoeItem);
            if (f.found()) {
               InvUtils.swap(f.slot(), (boolean)((int)0L));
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
            this.iD += (int)1L;
            FindItemResult g = InvUtils.find(a -> a.getItem() instanceof HoeItem);
            if (g.found()) {
               ItemStack d = this.mc.player.method_31548().method_5438(g.slot());
               if (d.getMaxDamage() - d.getDamage() >= (Integer)this.Ao.get()) {
                  this.iA(d.getMaxDamage() - d.getDamage() + "");
                  this.it();
                  this.iD = (int)0L;
                  this.fG = false;
               }
            }

            this.jG = 0;
         }
      } else {
         ItemStack b = this.mc.player.method_6079();
         if (!b.isEmpty()) {
            for (int a = 0; a < this.mc.player.method_31548().method_5439(); a++) {
               if (this.mc.player.method_31548().method_5438(a) == b) {
                  this.oN = a;
                  break;
               }
            }
         }

         InvUtils.move().from(e.slot()).toOffhand();
         this.jG = 3;
      }
   }

   private void it() {
      if (this.oN != -1) {
         InvUtils.move().from(this.oN).toOffhand();
         this.oN = (int)-1L;
      }
   }

   private void iu(Vec3d base) {
      if (this.oQ.nextDouble() * 100.0 < 12.0) {
         a = a.add(this.oQ.nextInt((int)3L) - (int)1L, this.oQ.nextBoolean() ? -1.0 : 0.0, this.oQ.nextInt(3) - (int)1L);
      }

      Vec3d b = a.add((this.oQ.nextDouble() - 0.5) * 1.2, (this.oQ.nextDouble() - 0.5) * 1.2 * 0.5, (this.oQ.nextDouble() - 0.5) * 1.2);
      double c = Rotations.getYaw(b);
      double d = Rotations.getPitch(b);
      Rotations.rotate(c, d, (int)50L, () -> {});
      if ((Boolean)this.yo.get()) {
         this.mc.player.method_36456((float)c);
         this.mc.player.method_36457((float)d);
      }
   }

   private void iv() {
      long a = System.currentTimeMillis();
      this.ma = a - this.Ax < 150L ? this.ma + (int)1L : (int)0L;
      this.Ax = a;
   }

   private boolean iw(BlockPos pos) {
      return this.mc.player.method_73189().distanceTo(Vec3d.ofCenter(a)) > ((Integer)this.lW.get()).intValue() + 2.0;
   }

   private boolean ix() {
      return this.oQ.nextDouble() * 100.0 < 2.0 && !this.pM && this.ma > (int)3L;
   }

   private void iy() {
      this.pM = true;
      this.jt = this.oQ.nextInt((int)3L) + (int)5L;
      this.ma = (int)0L;
   }

   private int iz(int base) {
      return Math.max((int)1L, a + this.oQ.nextInt((int)1L) - (int)0L);
   }

   private void iA(String msg) {
      if ((Boolean)this.mH.get()) {
         this.info(a, new Object[0]);
      }
   }

   private void iB(String msg) {
      if ((Boolean)this.mH.get()) {
         this.warning(a, new Object[(int)0L]);
      }
   }

   private void iC() {
      this.iD(Items.BONE_MEAL, 5);
      this.iD(Items.COCOA_BEANS, 4);
      if ((Boolean)this.so.get()) {
         long a = System.currentTimeMillis();
         boolean b = false;
         if (this.Eo != this.eb) {
            this.Eo = this.eb;
            b = (boolean)((int)1L);
         }

         if (this.AR != this.ol) {
            this.AR = this.ol;
            b = (boolean)1;
         }

         if (b != 0) {
            this.fZ = a;
         }

         if (a - this.fZ > ((Integer)this.gl.get()).intValue() * 1000L) {
            this.iE();
         }
      }
   }

   private void iD(Item targetItem, int minAmount) {
      try {
         int h = 0;

         for (int b = (int)0L; b < (int)9L; b++) {
            ItemStack a = this.mc.player.method_31548().method_5438(b);
            if (!a.isEmpty() && a.getItem() == i) {
               h += a.getCount();
            }
         }

         if (h > j) {
            return;
         }

         for (int g = (int)9L; g < this.mc.player.method_31548().method_5439(); g++) {
            ItemStack e = this.mc.player.method_31548().method_5438(g);
            if (!e.isEmpty() && e.getItem() == i) {
               int f = -1;

               for (int d = 0; d < this.mc.player.field_7512.slots.size(); d++) {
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
      } catch (Exception var9) {
      }
   }

   private void iE() {
      this.iB("Stuck detected! Recovering...");
      switch (this.eb) {
         case lu:
            this.ip();
            this.eb = CocoaFarm1.lu;
            break;
         case hP:
            this.eb = CocoaFarm1.up;
            break;
         case aP:
            this.eb = CocoaFarm1.up;
            break;
         case up:
            this.ip();
            this.eb = CocoaFarm1.lu;
            break;
         default:
            this.eb = CocoaFarm1.nm;
            this.ds = false;
      }

      this.fZ = System.currentTimeMillis();
      this.op = 0;
      this.kk = 0;
      this.bN = true;
   }

   public String getInfoString() {
      if (this.pM) {
         return "Paused";
      }

      if (this.fG) {
         return "Repairing hoe...";
      }

      String a = this.eb.toString().toLowerCase().replace("_", " ");
      return a + (this.ol + 1) + Math.max((int)1L, this.xD.size());
   }

   private static CallSite iM(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[1];
      var10004[(int)0L] = "order ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite iN(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"Found ", " cocoa slots."};
   }

   private static CallSite iO(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[0] = "Found ";
      var10004[(int)1L] = " cocoa slots.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite iP(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[0] = "Slot ";
      var10004[(int)1L] = "/";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite iQ(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "Refreshed: ";
      var10004[1] = " slots.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite iR(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "Hoe repaired to ";
      var10004[(int)1L] = " durability.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite iS(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[3];
      var10004[(int)0L] = " [";
      var10004[1] = "/";
      var10004[2] = " slots]";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      iU();
   }

   private static String iT(char[] var0, long var1, int var3) {
      int var4 = -1107339303 ^ var3;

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

   private static void iU() {
      oy[0] = iT("㉵굓熦\ud8a6ⷥꑗ".toCharArray(), 77312L, -142153567);
      oy[(int)1L] = iT("째䔌鼎靬蚰龮챁晾\uf6cc\udb3d蘿ᛪᯁ\ue63c큟欯\uf1c4\uf4ad쏽喣舄\uecfe䐐\ue6b0✱".toCharArray(), 75016L, (int)1687666595L);
      oy[2] = iT("櫟찒⯍㽱⇑ᬶ젫및\ue3c8艖탥즮쏲\uf61d䒝\ue3fa垦ᵽ唶꺑阈竔델䴸盲".toCharArray(), 65823L, -1398063695);
      oy[3] = iT("旅\udfae\ud9dcⶒ毶穀嵊毞痐쮙央晤┒▪뿂\ue31f펴굲㱌ځ쇑냌ౢﶶ\udf70ཚ\ue0b1".toCharArray(), 47961L, 704081217);
      oy[(int)4L] = iT("熓ꃋꋇ᷇沅觹ꉐ騛䫿\uf819\ue56e佗\ue3bf䗑ສ\udcfa䨜块".toCharArray(), 58385L, -1999153086);
      oy[(int)5L] = iT("⻗⿁䧲亂툾씏⸭믨\udf25닯儒쒾䑩௨먠".toCharArray(), 96786L, 1347520578);
      oy[(int)6L] = iT("ж灤璆踶촅𢡊粎樤깧㭐惮좃뎪\ue9a9\uf4ab\uf3ee".toCharArray(), 42084L, (int)2033395726L);
      oy[(int)7L] = iT("狫⫄푢홗ਗ਼ퟐ鑬\ufdee礮ꇆꚇ\ue6c6ᮊ軆⏎訣삽똮\uea56啿꜅뤃玷䯅澎\uead2鐱눸|苍ꮻ\ueccf\uec47딀엝訁쩐犉".toCharArray(), 12243L, (int)-1741039927L);
      oy[(int)8L] = iT("ꢆ鶮蕢㎩綺㘣ґ갫㜚瞽\udc26땤錻ᨮ\ud8ae뒹\u007f垊側\ude17ⰷ嚔ퟰ磿索䦚⥐\ue838떹䰼".toCharArray(), 89616L, -1076756332);
      oy[9] = iT("掋".toCharArray(), 42936L, 689176586);
      oy[10] = iT("쪧⩸蔾问\ue79d\ue83f⏞胡\u009d叭ꤗ臰ω㨃갱腁".toCharArray(), 59033L, (int)1124038837L);
      oy[(int)11L] = iT("苤搔з퐈컩찑".toCharArray(), 52304L, -886785134);
      oy[12] = iT("〾".toCharArray(), 78552L, -1124769137);
      oy[13] = iT("偱泒ⷂ吴⩒덌옲".toCharArray(), 83563L, 1466903531);
      oy[(int)14L] = iT("正".toCharArray(), 85796L, -1007997094);
      oy[(int)15L] = iT("ᑻ띶".toCharArray(), 90357L, (int)-517984601L);
      oy[(int)16L] = iT("㛮蕾옿㲥\u1978植".toCharArray(), 75886L, 198960275);
      oy[17] = iT("죄\uf6da풰ኘ㡳\uec14䓷ꗼॢꭶ텚䝸ꏂ".toCharArray(), 32627L, (int)-827170132L);
      oy[(int)18L] = iT("쮡䩓誛㝟몔洵麇䌹卟펻\uf0fc㛪猾ے魀㌁⚷".toCharArray(), 63870L, -1084668532);
      oy[(int)19L] = iT("䳂毟链῭ᾚ맂헢ꬴ퀺編\uf10d\ue680篳샩ꛊƛﳝ턚\udf4a첒뀙躑".toCharArray(), 59137L, -1198360193);
      oy[20] = iT("\uf7b1⃔ℳ澬ǌ픩榒\uf726㒾ㆈ\u19cd㔎剿".toCharArray(), 88259L, -268814640);
      oy[(int)21L] = iT("馭䕆퓧ӛ꽦鵘幈ㄺ\ud95cఠ凫ᓪᑣ\u0fbd\uedfa窠龻ꥸ髐动㭋\ue334댘\uda6b\ue617ꀄ\ue27a巼˭鯲됉檿ꨘᡖ䘝쫔鑆底ﾎ存恟碞鍀".toCharArray(), 45876L, -1061569052);
      oy[(int)22L] = iT("뉈\u0eee霋ꬊ爟ꮐ㝆⸎㚐ṹᅓᰋ䝕ടᇛꓬ崘䧔Ἒ댟".toCharArray(), 31550L, -176800236);
      oy[23] = iT("냘啐澹㞸왹".toCharArray(), 12025L, -1609733782);
      oy[(int)24L] = iT(
         "燂큄앟\ue936镵ट릦覗聗䒾ꟻ荞䔲\ueb79馆夳⇲\uda5d\ue88e铁\ued5dɿ罟茛䕷㷉욧螻验ᢘ璓踞툑㫟鵖\u0ad5ⳑ\uefd5추즊ⳏ큎谖\uedde폝\u171dꊚ㨗픗\uf406飞\udf45⇟ଙ橋扚\u0c52".toCharArray(),
         12355L,
         (int)-250047056L
      );
      oy[25] = iT(
         "ტࠦᛘ닢\uf4e6၎ࠒီ쟼\uf050妎쯍\ue359닒豟ᱦយ㕸樐滛㾗숿疳\uf1b1脰೫ᡟ\uf5bf⫈⑵킬呐탈樒婜ዄ똇옥Ặ\u20c7쭚碀㏎鵟寀᧚䗞ཋ졟\ue49bŀखڄ൞뜗₍མ\ue211磑횞ܑ".toCharArray(), 95344L, (int)-2142691961L
      );
      oy[(int)26L] = iT("黔㽓䠋Ḧج땒\ue1c2맂媖본输".toCharArray(), 6379L, -2040491431);
      oy[27] = iT("ᖵ㦛舿\uf7d9胨빰䀣↸汻涋ꁏᩭ".toCharArray(), 27262L, -1157130222);
      oy[(int)28L] = iT("瑹鍵훩檜╬龥裁ጓ\uda39率⡛汋㧨䩅\u17ebĿ䯲Ჵൿₒ蜳ᎉﬞ৴鿸䵐˟\ue789\ued3c읝\ued76齉ぁ쵈\ue453ꂎꑐ僔傀".toCharArray(), 66782L, -1822273049);
      oy[29] = iT("탰于瞱Ⳅ젪벹탵ᨇ줪僌雸䬠ꔞ藸겿쫬띵\ue87b륡\ue532酸혘뱤셖件ꗘ⟺宯墖⨘\ued3e⤽༅牁⨆슘갂\uee80뙅\uefcc늄".toCharArray(), 27207L, (int)17892989L);
      oy[(int)30L] = iT("梬兄婷덺띠䧲".toCharArray(), 40631L, (int)-1401583102L);
      oy[(int)31L] = iT("㮹ꦲ༮禍ꓶ\ue4da耸\ud8fa皡\u09d0䝺ॊ噂".toCharArray(), 95821L, -1314033252);
      oy[(int)32L] = iT("䂳ৱ嗫ʜﳞ\uf060ચ\ue9b6ꭵ完弗刬ᧈᏮ랁俁눴䲦".toCharArray(), 47078L, (int)-808507773L);
      oy[(int)33L] = iT(
         "鞯湏愮ѥ棎\uda0d餲뎲蝗㰘\u0ad7\ue35b㲸뫔\ude5d냄'鲑鹗嘻㠐軐㪺生喴\udef1㡾磋\ued10튏먞\uddb0䳍\ue681籑Њ럍\uf747㿂㥗\uf618얌稖ညЕ͝레ϐউ鈓挕辅⫐嘐즌跗뛚萞尊䷒⹐ᩓ慍嬑".toCharArray(),
         79348L,
         (int)-1755211053L
      );
      oy[34] = iT("\uef52笩弯ꁪ苈謫謲ꑫ㔕\ue544ꕴ".toCharArray(), 3459L, 920541795);
      oy[(int)35L] = iT("ꭇ衏\uf0a7翃\uf1e9\ue3b3빳自\ue928帍㥿畬䁤".toCharArray(), 39612L, (int)1760759078L);
      oy[36] = iT("\u0d49텘Ꞷ\uf140ᱨਖ\uebb2翮ㄫ닮逦Ⴣ\uf124✟\ue01eݣ讼ₓ\ue162焄쨵椴㙐궛⺸ꈗ╟秭㗫趸ᾍꬋ鸋蟑꩙㰌懆ㆊᯇࡇ탍댆篎ќ柌ᒀぐ瓏傒⁊䚜詐觙䱚ざ톛\ufb12畚痉ક".toCharArray(), 72818L, -191101626);
      oy[37] = iT("껚袰歘Ꞁ䔉㎅芊艘兌⼚퓽뽞\ue082帯\uf0a8筰翂䉵巸໎\ue4d1ے瀺劺ḻ\ue8f1ﵕ쌼\uec4c骱".toCharArray(), 59676L, -1976043284);
      oy[(int)38L] = iT("恥뎄\ue714ꍗ휆큞ᒚŮ幎蟚㯜䥯ᎁ냨⪼靌\uf193㤸\ue237ퟨﻺ".toCharArray(), 71385L, (int)991537718L);
      oy[39] = iT("겲瘝\ufdd2㫢叽缷࠳灓兀⭻乩\u171e߸祀᪺㬪䩯已缜\ue79e▐훾\uf18a岎".toCharArray(), 37090L, 170548688);
      oy[(int)40L] = iT("ৃ욮\ua97d㗄䄍\ue650ꌐ撦\ud93a褄".toCharArray(), 21874L, -73791712);
      oy[41] = iT("렕猯\u137f똅芋Ⓜᨦ撆㘎㸝죥瓲䟭ꉩ\u0cd7戴琔껮\ud9a2㗎밗ﺖ\udb5e顓\uf11d覩ட궜苋苔艑ေ偄恜盐㇓༟睅\ude0b璉꺃ᢟ枟慄ᕕ鳃".toCharArray(), 6924L, (int)-2035642760L);
      oy[(int)42L] = iT(
         "૩蚤笞览态권䷲Ṇ\ueeee뮌ꥂ㩓䛅ɝ蘁鲭\uf0fc\ue494筨鵿탷揲ঢ়冐물䯿懜嫞㟝㨓▭뉟\uf084쮗\ue35e젋軟剚\ud890粂\uf71d氆迟袊⑁ﺟ撙잇慕踗㟖據枛좉윛㽑ɉʐㄌ㖆雜榔튍岟\uf325\ue10c⒪冃괕ꣃ".toCharArray(),
         69242L,
         (int)-1331733478L
      );
      oy[43] = iT("\ue0ce㷢鄶醊큙꘢婾\ud94b⧲笛軖콰ᜣ\udac6氮\ueaeeౡ劳\ua63c替ꍚ鐼㘵䟌䮝ཪ놖娾郲똝棗豑ཛྷ\udfcc㮄뱎\u008eꯙ\udf47\ue6d9\u0ccf\ue2c3".toCharArray(), 954L, (int)373595967L);
      oy[44] = iT("⪓髵콂\b廅싵≢픺轸眾蟙总畧孢뙀".toCharArray(), 48213L, -551434816);
      oy[45] = iT("㗦爆ﲢꡠℙ쨄㶐챶阘秜շ銠ঘ㒾뱞䙉ݕ\ue4ca뱕≻컰\udf75ै\udcb6⍳筫㻒舱駙꽑沑죑".toCharArray(), 2045L, 519010952);
      oy[(int)46L] = iT("\u1f5e讼椇蕟\ue94e隨ཾ\ue4f6穁澋Ⴏ\udbab行㲹\u0ff1䖿".toCharArray(), 23220L, (int)-1432368691L);
      oy[(int)47L] = iT("驝믯踞ᵅ픍\u218f;\ue11b巳൯\u1717䓕".toCharArray(), 41595L, -298323617);
      oy[48] = iT("껮㻦辺\ue823훬걗皌\u0380ੌ끽즢ᰪ䮌艩ↁ䀪\uee1e晗\uefdb◷拧〣烹嚯⌭詰ᖴټ褲".toCharArray(), 97354L, -1947288952);
      oy[(int)49L] = iT("쵈⬶ퟲ\uf0c8藡ꁶ﮸".toCharArray(), 8494L, -26827533);
      oy[50] = iT("唲睨疰褁皩⦜肮ﮂ陝䈃О".toCharArray(), 32686L, (int)-1872108908L);
      oy[51] = iT("槧兆ဍ奠陮ꬫ癇䘍⮲️\uee0fศ붫丆ⴈ䟮㤄༰憞脵".toCharArray(), 17152L, (int)1698178266L);
      oy[(int)52L] = iT("轼믧ᄋ놨鲷厥冃睲표ꂌ쯨엿鵩ฉ\uef1f槿ↈ\ue3bc爔ᗼ\uebc8扚㫄覞鶖牾꒴ࢵ麐".toCharArray(), 70837L, (int)336322443L);
      oy[53] = iT("鰯⊚\ud985ⷘᱜ⇛휧\uf1a5꩕圹丹鷞\uda8d붞쎪뗖蛋䦚펪連浐崻".toCharArray(), 48690L, 636367841);
      oy[54] = iT("銴社㍪곙쬓咳㲂휇푕∘ㄚ틳⨍".toCharArray(), 73217L, (int)1699374218L);
      oy[55] = iT("㽏败ᦡ轇\uaacc".toCharArray(), 99538L, -379897683);
   }
}
