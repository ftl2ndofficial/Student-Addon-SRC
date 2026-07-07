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
import net.minecraft.item.BlockItem;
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

public class TreeFarm5 extends Module {
   private final SettingGroup Ff = this.settings.getDefaultGroup();
   private final SettingGroup BP = this.settings.createGroup("Auto Features");
   private final SettingGroup zZ = this.settings.createGroup("Stuck Detection");
   private static final int wx = 1;
   private static final int AK = 2;
   private static final int jY = 1;
   private static final int zG = 1;
   private static final double CF = 2.0;
   private static final int uv = 3;
   private static final double le = 1.2;
   private static final double Gs = 12.0;
   private final Setting<TreeFarm2> qj = this.Ff
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("farm-mode")).description("1x1 for single-sapling trees, 2x2 for large trees."))
               .defaultValue(TreeFarm2.kM))
            .build()
      );
   private final Setting<Integer> la = this.Ff
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("repair-target-durability"))
                  .description("Repair axe until durability remaining reaches this value."))
               .defaultValue(200))
            .min(1)
            .max((int)5000L)
            .sliderMax((int)2500L)
            .build()
      );
   private final Setting<Integer> kd = this.Ff
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("axe-repair-threshold"))
                  .description("Durability remaining before throwing XP bottle to repair axe."))
               .defaultValue((int)10L))
            .min((int)1L)
            .max((int)2500L)
            .sliderMax((int)2500L)
            .build()
      );
   private final Setting<TreeFarm4> bK = this.Ff
      .add(((Builder)((Builder)((Builder)new Builder().name("sapling-type")).description("Type of sapling to farm.")).defaultValue(TreeFarm4.AZ)).build());
   private final Setting<Boolean> gP = this.Ff
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Rotate to look at blocks when interacting."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> rg = this.Ff
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("client-look"))
                  .description("Also rotate the client camera (visual), not just server-side."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Boolean> Cj = this.Ff
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("use-bone-meal"))
                  .description("Whether to use bone meal to instantly grow trees."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> aK = this.Ff
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("range"))
                  .description("Range to work within."))
               .defaultValue(4))
            .min(1)
            .max((int)6L)
            .sliderMax((int)6L)
            .build()
      );
   private final Setting<Boolean> Fs = this.Ff
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("chat-feedback"))
                  .description("Send or don't send messages."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> mX = this.BP
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-drop"))
                  .description("Automatically drop unwanted items after placing saplings."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> FK = this.BP
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-order"))
                  .description("Automatically order saplings and bone meal when hotbar is empty."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> gN = this.BP
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("order-delay"))
                  .description("Extra delay ticks added on top of smart delay for order actions."))
               .defaultValue(10))
            .min((int)0L)
            .max((int)100L)
            .sliderMax(60)
            .build()
      );
   private final Setting<Boolean> Fi = this.zZ
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-stuck-detection"))
                  .description("Enable automatic stuck detection and recovery."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> wh = this.zZ
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("stuck-time-seconds"))
                  .description("Time in seconds before considering the bot stuck."))
               .defaultValue(30))
            .min((int)10L)
            .max(120)
            .sliderMax((int)120L)
            .build()
      );
   private int ha = 0;
   private int Fe = (int)-1L;
   private int gF = (int)0L;
   private boolean Ee = (boolean)((int)0L);
   private int dY = 0;
   private int CS = 0;
   private int vH = (int)0L;
   private List<BlockPos> hL = new ArrayList<>();
   private int aa = 0;
   private TreeFarm3 yv = TreeFarm3.tJ;
   private BlockPos tt = null;
   private boolean AN = (boolean)((int)0L);
   private int aZ = (int)0L;
   private final Random sj = new Random();
   private int ow = (int)0L;
   private boolean DQ = (boolean)((int)0L);
   private List<BlockPos> Cd = new ArrayList<>();
   private int AS = 0;
   private long dS = 0L;
   private boolean lr = (boolean)((int)0L);
   private int rb = (int)0L;
   private int kU = (int)0L;
   private boolean vh = false;
   private boolean ez = (boolean)((int)0L);
   private boolean Ck = (boolean)((int)0L);
   private int jX = 0;
   private int js = (int)0L;
   private static final int mh = 100;
   private int aM = 0;
   private TreeFarm3 yI = TreeFarm3.wO;
   private BlockPos ho = null;
   private long Ba = 0L;
   private TreeFarm3 CH = null;
   private int oG = (int)-1L;
   private long xB = 0L;
   private int kO = (int)0L;
   private int pa = (int)0L;
   private static String[] bo = new String[(int)84L];

   public TreeFarm5() {
      super(StudentAddon3.Df, "Tree-Farm", "Automatically farms trees with 1x1 and 2x2 mode support.");
   }

   private BlockPos[] vb(BlockPos basePos) {
      return this.qj.get() == TreeFarm2.vr ? this.vc(a) : this.vd(a);
   }

   private BlockPos[] vc(BlockPos basePos) {
      BlockPos[] var10000 = new BlockPos[1];
      var10000[(int)0L] = a;
      return var10000;
   }

   private BlockPos[] vd(BlockPos basePos) {
      BlockPos[] var10000 = new BlockPos[]{a, null, null, null};
      var10000[(int)1L] = a.add((int)1L, 0, (int)0L);
      var10000[(int)2L] = a.add(0, (int)0L, 1);
      var10000[(int)3L] = a.add((int)1L, (int)0L, 1);
      return var10000;
   }

   private Item ve() {
      return switch ((TreeFarm4)this.bK.get()) {
         case hm -> Items.OAK_SAPLING;
         case dn -> Items.BIRCH_SAPLING;
         case AZ -> Items.SPRUCE_SAPLING;
         case fc -> Items.JUNGLE_SAPLING;
         case wT -> Items.ACACIA_SAPLING;
         case S -> Items.DARK_OAK_SAPLING;
         case xU -> Items.MANGROVE_PROPAGULE;
         case nZ -> Items.CHERRY_SAPLING;
         case Gm -> Items.PALE_OAK_SAPLING;
      };
   }

   private Block vf() {
      return switch ((TreeFarm4)this.bK.get()) {
         case hm -> Blocks.OAK_LOG;
         case dn -> Blocks.BIRCH_LOG;
         case AZ -> Blocks.SPRUCE_LOG;
         case fc -> Blocks.JUNGLE_LOG;
         case wT -> Blocks.ACACIA_LOG;
         case S -> Blocks.DARK_OAK_LOG;
         case xU -> Blocks.MANGROVE_LOG;
         case nZ -> Blocks.CHERRY_LOG;
         case Gm -> Blocks.PALE_OAK_LOG;
      };
   }

   private Item vg() {
      return switch ((TreeFarm4)this.bK.get()) {
         case hm -> Items.OAK_LOG;
         case dn -> Items.BIRCH_LOG;
         case AZ -> Items.SPRUCE_LOG;
         case fc -> Items.JUNGLE_LOG;
         case wT -> Items.ACACIA_LOG;
         case S -> Items.DARK_OAK_LOG;
         case xU -> Items.MANGROVE_LOG;
         case nZ -> Items.CHERRY_LOG;
         case Gm -> Items.PALE_OAK_LOG;
      };
   }

   private Block vh() {
      return switch ((TreeFarm4)this.bK.get()) {
         case hm -> Blocks.OAK_LEAVES;
         case dn -> Blocks.BIRCH_LEAVES;
         case AZ -> Blocks.SPRUCE_LEAVES;
         case fc -> Blocks.JUNGLE_LEAVES;
         case wT -> Blocks.ACACIA_LEAVES;
         case S -> Blocks.DARK_OAK_LEAVES;
         case xU -> Blocks.MANGROVE_LEAVES;
         case nZ -> Blocks.CHERRY_LEAVES;
         case Gm -> Blocks.PALE_OAK_LEAVES;
      };
   }

   private Item vi() {
      return switch ((TreeFarm4)this.bK.get()) {
         case hm -> Items.OAK_LEAVES;
         case dn -> Items.BIRCH_LEAVES;
         case AZ -> Items.SPRUCE_LEAVES;
         case fc -> Items.JUNGLE_LEAVES;
         case wT -> Items.ACACIA_LEAVES;
         case S -> Items.DARK_OAK_LEAVES;
         case xU -> Items.MANGROVE_LEAVES;
         case nZ -> Items.CHERRY_LEAVES;
         case Gm -> Items.PALE_OAK_LEAVES;
      };
   }

   private boolean vj(Block block) {
      if (this.bK.get() == TreeFarm4.xU) {
         return (boolean)(!a.equals(Blocks.GRASS_BLOCK)
               && !a.equals(Blocks.DIRT)
               && !a.equals(Blocks.COARSE_DIRT)
               && !a.equals(Blocks.PODZOL)
               && !a.equals(Blocks.MYCELIUM)
               && !a.equals(Blocks.MUD)
            ? (int)0L
            : true);
      } else {
         return (boolean)(!a.equals(Blocks.GRASS_BLOCK)
               && !a.equals(Blocks.DIRT)
               && !a.equals(Blocks.COARSE_DIRT)
               && !a.equals(Blocks.PODZOL)
               && !a.equals(Blocks.MYCELIUM)
            ? false
            : (int)1L);
      }
   }

   private boolean vk(Block block) {
      return a.equals(this.vf());
   }

   private boolean vl(Block block) {
      return a.equals(this.vh());
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.vp();
         this.yv = TreeFarm3.tJ;
         this.lr = false;
         this.vq();
         this.vy("" + this.qj.get() + this.bK.get());
      }
   }

   private boolean vm() {
      FindItemResult a = InvUtils.find(ax -> ax.getItem() instanceof AxeItem);
      if (!a.found()) {
         return (boolean)((int)0L);
      } else {
         ItemStack b = this.mc.player.method_31548().method_5438(a.slot());
         if (!b.isDamageable()) {
            return false;
         } else {
            return (boolean)(b.getMaxDamage() - b.getDamage() <= this.kd.get() ? (int)1L : false);
         }
      }
   }

   private void vn() {
      Item[] var10000 = new Item[(int)1L];
      var10000[(int)0L] = Items.EXPERIENCE_BOTTLE;
      FindItemResult f = InvUtils.find(var10000);
      if (!f.found()) {
         this.vz("No XP bottle found! Stopping.");
         this.vo();
         this.toggle();
      } else if (this.Fe != (int)-1L) {
         if (!this.mc.player.method_6079().isOf(Items.EXPERIENCE_BOTTLE)) {
            var10000 = new Item[1];
            var10000[(int)0L] = Items.EXPERIENCE_BOTTLE;
            FindItemResult c = InvUtils.find(var10000);
            if (!c.found()) {
               this.vz("No XP bottle found! Stopping.");
               this.vo();
               this.toggle();
            } else {
               InvUtils.move().from(c.slot()).toOffhand();
               this.dY = (int)3L;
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
            this.mc.getNetworkHandler().method_52787(new PlayerInteractItemC2SPacket(Hand.OFF_HAND, 0, this.mc.player.method_36454(), 90.0F));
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
            this.gF += (int)1L;
            this.vy(this.gF + "");
            FindItemResult h = InvUtils.find(a -> a.getItem() instanceof AxeItem);
            if (h.found()) {
               ItemStack d = this.mc.player.method_31548().method_5438(h.slot());
               int e = d.getMaxDamage() - d.getDamage();
               if (e >= (Integer)this.la.get()) {
                  this.vy(e + "");
                  this.vo();
                  this.gF = (int)0L;
                  this.Ee = false;
               }
            }

            this.dY = (int)0L;
         }
      } else {
         ItemStack b = this.mc.player.method_6079();
         if (!b.isEmpty()) {
            for (int a = 0; a < this.mc.player.method_31548().method_5439(); a++) {
               if (this.mc.player.method_31548().method_5438(a) == b) {
                  this.Fe = a;
                  break;
               }
            }
         }

         InvUtils.move().from(f.slot()).toOffhand();
         this.dY = (int)3L;
      }
   }

   private void vo() {
      if (this.Fe != (int)-1L) {
         InvUtils.move().from(this.Fe).toOffhand();
         this.Fe = -1;
      }
   }

   public void onDeactivate() {
      this.vM();
      this.ez = (boolean)((int)0L);
      this.Ck = (boolean)((int)0L);
      this.ho = null;
      this.vy("AutoTreeFarmer deactivated!");
   }

   private void vp() {
      this.ha = 0;
      this.Ee = (boolean)((int)0L);
      this.dY = (int)0L;
      this.Fe = (int)-1L;
      this.gF = 0;
      this.hL.clear();
      this.aa = 0;
      this.CS = 0;
      this.vH = (int)0L;
      this.AN = (boolean)((int)0L);
      this.aZ = (int)0L;
      this.ow = (int)0L;
      this.DQ = false;
      this.Cd.clear();
      this.AS = 0;
      this.dS = System.currentTimeMillis();
      this.lr = false;
      this.rb = (int)0L;
      this.kU = 0;
      this.vh = false;
      this.ez = (boolean)((int)0L);
      this.Ck = (boolean)((int)0L);
      this.jX = (int)0L;
      this.ho = null;
      this.aM = (int)0L;
      this.js = 0;
   }

   private void vq() {
      this.Ba = System.currentTimeMillis();
      this.CH = null;
      this.oG = (int)-1L;
      this.xB = System.currentTimeMillis();
      this.kO = (int)0L;
      this.pa = (int)0L;
   }

   private void vr() {
      if ((Boolean)this.Fi.get()) {
         long a = System.currentTimeMillis();
         boolean b = false;
         if (this.CH != this.yv) {
            this.CH = this.yv;
            this.Ba = a;
            b = (boolean)((int)1L);
         }

         if (this.oG != this.aa) {
            this.oG = this.aa;
            b = (boolean)1;
         }

         if (this.yv == TreeFarm3.tg && (this.kO != this.rb || this.pa != this.kU)) {
            this.kO = this.rb;
            this.pa = this.kU;
            b = (boolean)1;
         }

         if (b != 0) {
            this.xB = a;
         }

         if (a - this.xB > ((Integer)this.wh.get()).intValue() * 1000L) {
            this.vs();
         }
      }
   }

   private void vs() {
      this.vz("Stuck detected! Attempting recovery...");
      this.ho = null;
      switch (this.yv) {
         case wO:
            this.vU();
            this.yv = TreeFarm3.wO;
            break;
         case ae:
            if (this.vX()) {
               this.vY();
               this.yv = TreeFarm3.tg;
            } else {
               this.yv = TreeFarm3.eE;
            }
            break;
         case eE:
            if (this.aa < this.hL.size()) {
               Block b = ((BlockItem)this.ve()).getBlock();
               boolean c = false;

               for (BlockPos a : this.vb(this.hL.get(this.aa))) {
                  if (this.mc.world.method_8320(a).method_26204().equals(b)) {
                     c = (boolean)((int)1L);
                     break;
                  }
               }

               if (c == 0) {
                  this.yv = TreeFarm3.wO;
               } else {
                  this.vU();
                  this.yv = TreeFarm3.wO;
               }
            } else {
               this.yv = TreeFarm3.du;
            }
            break;
         case tg:
            this.vU();
            this.yv = TreeFarm3.wO;
            break;
         default:
            this.yv = TreeFarm3.tJ;
            this.lr = false;
      }

      this.xB = System.currentTimeMillis();
      this.vH = 0;
      this.CS = (int)0L;
      this.vh = (boolean)((int)1L);
   }

   private double vt() {
      return 1.0;
   }

   private boolean vu() {
      return false;
   }

   private int vv(int baseDelay) {
      return this.vu() && this.vh ? 0 : Math.max(1, (int)Math.round(a * this.vt()));
   }

   private int vw() {
      return this.vv((int)1L);
   }

   private int vx(int baseDelay) {
      int b = this.vv(a);
      int c = (int)Math.round(1.0 * this.vt());
      return b + this.sj.nextInt(c * 2 + 1) - c;
   }

   private void vy(String message) {
      if ((Boolean)this.Fs.get()) {
         this.info(a, new Object[(int)0L]);
      }
   }

   private void vz(String message) {
      if ((Boolean)this.Fs.get()) {
         this.warning(a, new Object[(int)0L]);
      }
   }

   private long vA() {
      if (this.mc.getNetworkHandler() == null) {
         return 0L;
      }

      PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667());
      return a != null ? a.getLatency() : 0L;
   }

   private int vB() {
      long e = this.vA();
      int a;
      if (e < 50L) {
         a = 2;
      } else if (e < 100L) {
         a = 3;
      } else if (e < 200L) {
         a = 5;
      } else if (e < 300L) {
         a = (int)8L;
      } else {
         a = (int)12L;
      }

      return a + (Integer)this.gN.get();
   }

   @EventHandler
   private void vC(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.vr();
         if (this.DQ) {
            this.ow -= (int)1L;
            if (this.ow > 0) {
               return;
            }

            this.DQ = (boolean)((int)0L);
         }

         if (this.Ck) {
            this.vD();
         } else {
            if (this.yv == TreeFarm3.tg && !this.Cd.isEmpty()) {
               this.Cd.removeIf(a -> this.mc.world.method_8320(a).method_26215());
               if (!this.Cd.isEmpty()) {
                  FindItemResult a = InvUtils.find(ax -> ax.getItem() instanceof AxeItem);
                  if (a.found()) {
                     InvUtils.swap(a.slot(), false);
                  }

                  BlockPos b = this.Cd.get((int)0L);
                  if ((Boolean)this.gP.get()) {
                     Rotations.rotate(
                        Rotations.getYaw(Vec3d.ofCenter(b)), Rotations.getPitch(Vec3d.ofCenter(b)), 50, () -> BlockUtils.breakBlock(b, (boolean)((int)1L))
                     );
                  } else {
                     BlockUtils.breakBlock(b, true);
                  }
               }
            }

            this.CS += (int)1L;
            this.vH(Items.BONE_MEAL, (int)5L);
            this.vH(this.ve(), (int)4L);
            if (this.yv != TreeFarm3.ae && this.AN) {
               this.vM();
            }

            int d = this.vh ? (this.vu() ? (int)1L : this.vw()) : this.vx((int)2L);
            if (this.CS >= d) {
               if (!this.vh && this.vF()) {
                  this.vG();
                  return;
               }

               this.CS = 0;
               if (this.vH > 0) {
                  this.vH--;
                  return;
               }

               this.vS();
            }
         }
      }
   }

   private void vD() {
      if (this.jX > 0) {
         this.jX--;
      } else {
         boolean f = false;

         for (int e = (int)0L; e < this.mc.player.method_31548().method_5439(); e++) {
            ItemStack c = this.mc.player.method_31548().method_5438(e);
            if (!c.isEmpty() && this.vE(c.getItem())) {
               int d = -1;

               for (int b = 0; b < this.mc.player.field_7512.slots.size(); b++) {
                  Slot a = (Slot)this.mc.player.field_7512.slots.get(b);
                  if (a.inventory == this.mc.player.method_31548() && a.getIndex() == e) {
                     d = b;
                     break;
                  }
               }

               if (d != -1) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, d, (int)1L, SlotActionType.THROW, this.mc.player);
                  f = true;
                  this.jX = (int)3L;
                  break;
               }
            }
         }

         if (!f) {
            this.Ck = (boolean)((int)0L);
            this.ez = false;
            this.vy("Auto drop completed.");
         }
      }
   }

   private boolean vE(Item item) {
      return (boolean)(a != this.vg() && a != this.vi() && a != Items.STICK ? (int)0L : true);
   }

   private boolean vF() {
      return (boolean)(this.sj.nextDouble() * 100.0 < 2.0 * this.vt() && !this.DQ && this.AS > 3 ? true : (int)0L);
   }

   private void vG() {
      this.DQ = true;
      int a = (int)Math.round(3.0 * this.vt());
      this.ow = this.sj.nextInt(a) + Math.max(1, (int)(5.0 * this.vt()));
      this.AS = (int)0L;
   }

   private void vH(Item targetItem, int minAmount) {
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
               int f = (int)-1L;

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
      } catch (Exception var9) {
      }
   }

   private void vI() {
      long a = System.currentTimeMillis();
      if (a - this.dS < 150L) {
         this.AS++;
      } else {
         this.AS = 0;
      }

      this.dS = a;
   }

   private void vJ(BlockPos pos) {
      if (this.sj.nextDouble() * 100.0 < 12.0) {
         this.vK(a.add(this.sj.nextInt(3) - (int)1L, this.sj.nextBoolean() ? -1 : 0, this.sj.nextInt((int)3L) - 1));
      } else {
         this.vK(a);
      }
   }

   private void vK(BlockPos pos) {
      Vec3d b = Vec3d.ofCenter(a);
      Vec3d c = b.add((this.sj.nextDouble() - 0.5) * 1.2, (this.sj.nextDouble() - 0.5) * 1.2 * 0.5, (this.sj.nextDouble() - 0.5) * 1.2);
      double d = Rotations.getYaw(c);
      double e = Rotations.getPitch(c);
      Rotations.rotate(d, e, 50, () -> {});
      if ((Boolean)this.rg.get()) {
         this.mc.player.method_36456((float)d);
         this.mc.player.method_36457((float)e);
      }
   }

   private Direction vL(BlockPos pos) {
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

   private void vM() {
      if (this.AN) {
         KeyBinding.setKeyPressed(this.mc.options.jumpKey.getDefaultKey(), (boolean)((int)0L));
         this.AN = false;
      }
   }

   private void vN() {
      this.hL.clear();
      BlockPos e = this.mc.player.method_24515();

      for (int d = -(Integer)this.aK.get(); d <= this.aK.get(); d++) {
         for (int c = -(Integer)this.aK.get(); c <= this.aK.get(); c++) {
            for (int b = -1; b <= (int)1L; b++) {
               BlockPos a = e.add(d, b, c);
               if (this.vO(a)) {
                  this.hL.add(a);
                  break;
               }
            }
         }
      }

      Collections.shuffle(this.hL, this.sj);
   }

   private boolean vO(BlockPos pos) {
      BlockPos[] d = this.vb(c);
      int e = (int)0L;
      boolean f = (boolean)((int)0L);
      Block g = ((BlockItem)this.ve()).getBlock();

      for (BlockPos b : d) {
         if (this.vj(this.mc.world.method_8320(b.down()).method_26204())) {
            e++;
         }

         Block a = this.mc.world.method_8320(b).method_26204();
         if (a.equals(Blocks.AIR) || a.equals(g) || this.vk(a)) {
            f = (boolean)1;
         }
      }

      return (boolean)(e == d.length && f != 0 ? (int)1L : (int)0L);
   }

   private boolean vP() {
      Item c = this.ve();

      for (int b = (int)0L; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() == c) {
            return false;
         }
      }

      return (boolean)((int)1L);
   }

   private boolean vQ() {
      for (int b = 0; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (!a.isEmpty() && a.getItem() == Items.BONE_MEAL) {
            return (boolean)((int)0L);
         }
      }

      return (boolean)((int)1L);
   }

   private boolean vR() {
      return (boolean)(this.yv != TreeFarm3.dr
            && this.yv != TreeFarm3.C
            && this.yv != TreeFarm3.CD
            && this.yv != TreeFarm3.cZ
            && this.yv != TreeFarm3.Br
            && this.yv != TreeFarm3.nB
            && this.yv != TreeFarm3.sS
            && this.yv != TreeFarm3.wG
            && this.yv != TreeFarm3.Cz
         ? (int)0L
         : true);
   }

   private void vS() {
      if (this.vh) {
         this.vh = (boolean)((int)0L);
      }

      if (this.dY > 0) {
         this.dY -= (int)1L;
      } else if (this.Ee) {
         if (!this.vm() && InvUtils.find(a -> a.getItem() instanceof AxeItem).found()) {
            FindItemResult a = InvUtils.find(ax -> ax.getItem() instanceof AxeItem);
            ItemStack b = this.mc.player.method_31548().method_5438(a.slot());
            int c = b.getMaxDamage() - b.getDamage();
            if (c >= (Integer)this.la.get()) {
               this.vy("Repair complete!");
               this.vo();
               this.Ee = false;
               this.gF = 0;
               return;
            }
         }

         this.vn();
      } else if (this.vm()) {
         this.Ee = true;
         this.gF = 0;
         this.Fe = -1;
         this.vy("Axe durability low! Starting repair...");
         this.vn();
      } else {
         if (this.ez && (this.yv == TreeFarm3.ae || this.yv == TreeFarm3.eE)) {
            if ((Boolean)this.mX.get()) {
               this.vy("Starting auto drop...");
               this.Ck = true;
               this.jX = 2;
               return;
            }

            this.ez = false;
         }

         if ((Boolean)this.FK.get() && (this.vP() || (Boolean)this.Cj.get() && this.vQ()) && !this.vR()) {
            this.yI = this.yv;
            this.aM = 0;
            this.js = (int)0L;
            this.yv = TreeFarm3.dr;
         }

         switch (this.yv) {
            case tJ:
               if (!this.lr) {
                  this.vT();
                  this.lr = true;
               }
               break;
            case du:
               this.vN();
               if (!this.hL.isEmpty()) {
                  this.yv = TreeFarm3.wO;
                  this.vy(this.hL.size() + "");
               }
               break;
            case wO:
               if (this.vV()) {
                  this.vH = this.vx(1);
                  if ((Boolean)this.mX.get()) {
                     this.ez = (boolean)((int)1L);
                  }

                  TreeFarm3 var16;
                  label176: {
                     if ((Boolean)this.Cj.get()) {
                        Item[] var10001 = new Item[1];
                        var10001[(int)0L] = Items.BONE_MEAL;
                        if (InvUtils.find(var10001).found()) {
                           var16 = TreeFarm3.ae;
                           break label176;
                        }
                     }

                     var16 = TreeFarm3.eE;
                  }

                  this.yv = var16;
                  this.aZ = (int)0L;
                  this.AS += (int)1L;
               }
               break;
            case ae:
               if (this.vW()) {
                  this.yv = TreeFarm3.eE;
                  this.AS++;
               }
               break;
            case eE:
               if (this.vX()) {
                  this.vY();
                  this.yv = TreeFarm3.tg;
                  this.vH = (int)0L;
                  this.CS = 0;
                  this.vh = (boolean)((int)1L);
                  this.vy("Tree grown! Starting harvest.");
               }
               break;
            case tg:
               if (this.wa()) {
                  this.vH = this.vx(1);
                  this.vU();
                  this.yv = TreeFarm3.wO;
                  this.AS += (int)1L;
                  this.vh = (boolean)((int)1L);
               }
               break;
            case dr:
               this.mc.player.networkHandler.sendChatCommand(this.mc.player.method_5477().getString() + "");
               this.aM = (int)0L;
               this.js = 0;
               this.yv = TreeFarm3.C;
               break;
            case C:
               if (++this.js > (int)100L) {
                  this.yv = this.yI;
                  this.js = (int)0L;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.yv = TreeFarm3.CD;
                  this.aM = 0;
               }
               break;
            case CD:
               if (!(this.mc.currentScreen instanceof GenericContainerScreen d)) {
                  this.yv = this.yI;
                  return;
               }

               if (++this.aM < this.vB()) {
                  return;
               }

               GenericContainerScreenHandler f = (GenericContainerScreenHandler)d.method_17577();
               if (51 < f.field_7761.size()) {
                  this.mc.interactionManager.clickSlot(f.field_7763, (int)51L, (int)0L, SlotActionType.PICKUP, this.mc.player);
               }

               this.aM = (int)0L;
               this.js = (int)0L;
               this.yv = TreeFarm3.cZ;
               break;
            case cZ:
               if ((this.js += (int)1L) > (int)100L) {
                  this.yv = this.yI;
                  this.js = 0;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.yv = TreeFarm3.Br;
                  this.aM = (int)0L;
               }
               break;
            case Br:
               if ((this.js += (int)1L) > (int)100L) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.yv = this.yI;
                  this.js = (int)0L;
                  return;
               }

               if (!(this.mc.currentScreen instanceof GenericContainerScreen g)) {
                  this.yv = this.yI;
                  return;
               }

               if ((this.aM += (int)1L) < this.vB()) {
                  return;
               }

               GenericContainerScreenHandler k = (GenericContainerScreenHandler)g.method_17577();
               Item l = this.ve();

               for (int i = (int)0L; i < k.field_7761.size(); i++) {
                  if (((Slot)k.field_7761.get(i)).inventory != this.mc.player.method_31548()) {
                     Item h = ((Slot)k.field_7761.get(i)).getStack().getItem();
                     if (h == l || h == Items.BONE_MEAL) {
                        this.mc.interactionManager.clickSlot(k.field_7763, i, 0, SlotActionType.PICKUP, this.mc.player);
                        this.aM = 0;
                        this.js = (int)0L;
                        this.yv = TreeFarm3.nB;
                        return;
                     }
                  }
               }

               if ((this.aM += (int)1L) > (int)100L) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.yv = this.yI;
               }
               break;
            case nB:
               if ((this.js += (int)1L) > (int)100L) {
                  if (this.mc.currentScreen != null) {
                     this.mc.player.method_7346();
                  }

                  this.yv = this.yI;
                  this.js = 0;
                  return;
               }

               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.yv = TreeFarm3.sS;
                  this.aM = 0;
               }
               break;
            case sS:
               if ((this.aM += (int)1L) < this.vB()) {
                  return;
               }

               this.mc
                  .player
                  .networkHandler
                  .method_52787(new LookAndOnGround(this.mc.player.method_36454(), 90.0F, this.mc.player.method_24828(), (boolean)((int)0L)));
               if ((Boolean)this.rg.get()) {
                  this.mc.player.method_36457(90.0F);
               }

               this.aM = (int)0L;
               this.js = 0;
               this.yv = TreeFarm3.wG;
               break;
            case wG:
               if (!(this.mc.currentScreen instanceof GenericContainerScreen m)) {
                  this.yv = this.yI;
                  return;
               }

               if (++this.aM < this.vB()) {
                  return;
               }

               GenericContainerScreenHandler o = (GenericContainerScreenHandler)m.method_17577();
               if (15 < o.field_7761.size()) {
                  this.mc.interactionManager.clickSlot(o.field_7763, 15, 0, SlotActionType.PICKUP, this.mc.player);
               }

               this.aM = (int)0L;
               this.js = 0;
               this.ha = (int)0L;
               this.yv = TreeFarm3.Cz;
               break;
            case Cz:
               if (this.ha >= (int)3L) {
                  this.ha = (int)0L;
                  this.js = 0;
                  this.yv = this.yI;
                  this.vy("Order complete.");
                  return;
               }

               if (this.mc.currentScreen != null) {
                  if ((this.aM += (int)1L) < this.vB()) {
                     return;
                  }

                  this.aM = 0;
                  this.js = 0;
                  this.mc.player.method_7346();
                  this.ha += (int)1L;
               } else {
                  this.aM = 0;
                  if ((this.js += (int)1L) > (int)100L) {
                     this.ha = (int)0L;
                     this.js = (int)0L;
                     this.yv = this.yI;
                  }
               }
         }
      }
   }

   private void vT() {
      this.vy("Analyzing current farm state...");
      this.vN();
      if (this.hL.isEmpty()) {
         this.vy("No valid farm positions found.");
         this.yv = TreeFarm3.du;
      } else {
         this.aa = (int)0L;
         this.yv = TreeFarm3.wO;
         this.vy(this.hL.size() + "");
      }
   }

   private void vU() {
      this.aa += (int)1L;
      this.aZ = 0;
      this.Cd.clear();
      this.rb = 0;
      this.kU = 0;
      this.ho = null;
      this.vh = (boolean)((int)1L);
      if (this.aa >= this.hL.size()) {
         this.aa = (int)0L;
         this.vN();
         if (this.hL.isEmpty()) {
            this.yv = TreeFarm3.du;
         }
      }

      this.vy("" + (this.aa + 1) + this.hL.size());
   }

   private boolean vV() {
      if (this.aa >= this.hL.size()) {
         return (boolean)((int)1L);
      }

      BlockPos e = this.hL.get(this.aa);
      BlockPos[] f = this.vb(e);

      for (BlockPos a : f) {
         if (this.vk(this.mc.world.method_8320(a).method_26204())) {
            this.vy(this.aa + 1 + "");
            this.vY();
            this.yv = TreeFarm3.tg;
            this.vH = (int)0L;
            return false;
         }
      }

      Item[] var10000 = new Item[(int)1L];
      var10000[0] = this.ve();
      FindItemResult g = InvUtils.find(var10000);
      if (!g.found()) {
         this.vz("No saplings found! Disabling module.");
         this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F));
         this.toggle();
         return (boolean)((int)1L);
      }

      List<BlockPos> h = new ArrayList<>();
      int i = 0;
      Block j = ((BlockItem)this.ve()).getBlock();

      for (BlockPos c : f) {
         if (!this.vj(this.mc.world.method_8320(c.down()).method_26204())) {
            this.vz(this.aa + 1 + "");
            return true;
         }

         Block b = this.mc.world.method_8320(c).method_26204();
         if (b.equals(Blocks.AIR)) {
            h.add(c);
         } else if (b.equals(j)) {
            i++;
         }
      }

      if (h.isEmpty()) {
         this.vy("" + (this.aa + (int)1L) + i);
         return (boolean)((int)1L);
      }

      Collections.shuffle(h, this.sj);

      for (BlockPos d : h) {
         this.tt = d;
         if (!(
            this.mc.player.method_73189().distanceTo(new Vec3d(d.method_10263() + 0.5, d.method_10264(), d.method_10260() + 0.5))
               > ((Integer)this.aK.get()).intValue() + 1.5
         )) {
            if ((Boolean)this.gP.get()) {
               this.vJ(d);
            }

            if (this.vH <= 0) {
               InvUtils.swap(g.slot(), false);
               this.mc
                  .getNetworkHandler()
                  .method_52787(
                     new PlayerInteractBlockC2SPacket(
                        Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(d.down()).add(0.0, 0.5, 0.0), Direction.UP, d.down(), (boolean)((int)0L)), 0
                     )
                  );
               this.vH = this.vx((int)1L);
               this.vI();
            }

            return false;
         }
      }

      return (boolean)((int)1L);
   }

   private boolean vW() {
      if (!(Boolean)this.Cj.get()) {
         this.vM();
         return (boolean)((int)1L);
      }

      if (this.aa >= this.hL.size()) {
         this.vM();
         return true;
      }

      Item[] var10000 = new Item[(int)1L];
      var10000[(int)0L] = Items.BONE_MEAL;
      FindItemResult b = InvUtils.find(var10000);
      if (!b.found()) {
         this.vz("No bone meal found!");
         this.vM();
         return true;
      }

      Block c = ((BlockItem)this.ve()).getBlock();
      BlockPos d = null;
      BlockPos[] var4 = this.vb(this.hL.get(this.aa));
      int var5 = var4.length;

      for (int var6 = (int)0L; var6 < var5; var6++) {
         BlockPos a = var4[var6];
         if (this.mc.world.method_8320(a).method_26204() == c) {
            d = a;
            break;
         }
      }

      if (d == null) {
         this.vM();
         return (boolean)((int)1L);
      }

      if (this.mc.player.method_73189().distanceTo(new Vec3d(d.method_10263() + 0.5, d.method_10264(), d.method_10260() + 0.5))
         > ((Integer)this.aK.get()).intValue() + 1.5) {
         this.vM();
         return true;
      }

      this.tt = d;
      if ((Boolean)this.gP.get()) {
         this.vJ(d);
      }

      InvUtils.swap(b.slot(), false);
      this.mc
         .interactionManager
         .interactBlock(
            this.mc.player,
            Hand.MAIN_HAND,
            new BlockHitResult(new Vec3d(d.method_10263() + 0.5, d.method_10264() + 0.5, d.method_10260() + 0.5), Direction.UP, d, (boolean)((int)0L))
         );
      this.vI();
      return (boolean)((int)0L);
   }

   private boolean vX() {
      if (this.aa >= this.hL.size()) {
         return (boolean)((int)1L);
      }

      for (BlockPos a : this.vb(this.hL.get(this.aa))) {
         if (this.vk(this.mc.world.method_8320(a).method_26204())) {
            return true;
         }
      }

      return false;
   }

   private void vY() {
      this.vZ(this.aa);
   }

   private void vZ(int farmIndex) {
      this.Cd.clear();
      this.rb = 0;
      this.kU = 0;
      this.ho = null;
      if (e < this.hL.size()) {
         BlockPos[] var2 = this.vb(this.hL.get(e));
         int var3 = var2.length;

         for (int var4 = (int)0L; var4 < var3; var4++) {
            BlockPos d = var2[var4];

            for (int c = (int)1L; c <= 25; c++) {
               BlockPos a = d.up(c);
               Block b = this.mc.world.method_8320(a).method_26204();
               if (this.vk(b)) {
                  this.Cd.add(a);
                  this.rb++;
               } else if (!this.vl(b) && !b.equals(Blocks.AIR)) {
                  break;
               }
            }
         }

         this.Cd.sort((ax, bx) -> Integer.compare(ax.method_10264(), bx.method_10264()));
         this.vy(this.rb + "");
      }
   }

   private boolean wa() {
      if (this.aa >= this.hL.size()) {
         this.vy("All farms processed.");
         return (boolean)((int)1L);
      } else {
         FindItemResult a = InvUtils.find(ax -> ax.getItem() instanceof AxeItem);
         if (!a.found()) {
            ChatUtils.warning("No axe found!", new Object[(int)0L]);
            return true;
         } else {
            this.Cd.removeIf(ax -> this.mc.world.method_8320(ax).method_26215());
            if (this.Cd.isEmpty()) {
               this.vy("" + this.kU + this.rb);
               this.ho = null;
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public String getInfoString() {
      if (this.DQ) {
         return "Paused (Human-like)";
      }

      if (this.Ee) {
         return "Repairing axe...";
      }

      if (this.Ck) {
         return "Auto dropping items...";
      }

      String a = this.qj.get() == TreeFarm2.vr ? "1x1" : "2x2";
      String b = this.yv.toString().toLowerCase().replace("_", " ");
      if (this.yv == TreeFarm3.tg && this.rb > 0) {
         b = b + this.kU + this.rb;
      }

      return a + b + (this.aa + (int)1L) + this.hL.size();
   }

   private static CallSite wn(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)3L];
      var10004[0] = "AutoTreeFarmer activated [";
      var10004[1] = " / ";
      var10004[(int)2L] = "].";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wo(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "Threw XP bottle #";
      var10004[(int)1L] = ".";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wp(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "Axe repaired to ";
      var10004[1] = " durability.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wq(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "Found ";
      var10004[1] = " farm positions.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wr(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"order "};
   }

   private static CallSite ws(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "Starting farming cycle with ";
      var10004[(int)1L] = " farms.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wt(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "Moving to farm ";
      var10004[1] = "/";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wu(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"Invalid ground at farm ", null};
      var10004[(int)1L] = ", skipping.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wv(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[3];
      var10004[(int)0L] = "Farm ";
      var10004[(int)1L] = " complete with ";
      var10004[2] = " saplings.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite ww(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"Found grown tree at farm ", ", switching to harvest."};
   }

   private static CallSite wx(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"Found tree with ", null};
      var10004[(int)1L] = " logs.";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wy(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"Harvest complete. Logs: ", null};
      var10004[(int)1L] = "/";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wz(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)5L];
      var10004[0] = "[";
      var10004[1] = "] ";
      var10004[(int)2L] = " [";
      var10004[(int)3L] = "/";
      var10004[4] = " farms]";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite wA(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{" (", "/", null};
      var10004[(int)2L] = " logs)";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      wC();
   }

   private static String wB(char[] var0, long var1, int var3) {
      int var4 = 591521868 ^ var3;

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

   private static void wC() {
      bo[0] = wB("쥠鍿⧐\ue488̍鯃".toCharArray(), 82803L, (int)-700680871L);
      bo[(int)1L] = wB("է\udd80㙳ꛍ䈰\udae5\uf5da䕵\ue07aⷸ\uf00eޘ鞶\udddb폦\ua9ff".toCharArray(), 73200L, (int)1357416757L);
      bo[(int)2L] = wB("⅂ㆇ㽯뿝醨剏믾疘婎湴阊ꁲᐢ䳱褍쐱".toCharArray(), 28290L, 1442750718);
      bo[(int)3L] = wB("틘⠦ྦ韩璨袝".toCharArray(), 74661L, -519978061);
      bo[(int)4L] = wB("촽\uda93䆂闢ꣶ⼗".toCharArray(), 56L, (int)-2091794998L);
      bo[5] = wB("烈뽩".toCharArray(), 19976L, 648253384);
      bo[6] = wB("巈뒝\uee9d䙔ㆎ䨤".toCharArray(), 68722L, (int)902826008L);
      bo[(int)7L] = wB("ꦗ".toCharArray(), 38425L, -1032228716);
      bo[(int)8L] = wB("徴⼶⥮ৱ\uf066㻓曗釃ⱋ쟉ⱏ㙝ᙡ椏訮Ა\uef83高峂類\uf0d3徛㕥㎿Ⓔ럔+脵稻ᨑ".toCharArray(), 29084L, (int)613885146L);
      bo[9] = wB("\uf121\uf8ef緣ꫯ雏쇯ದ䰁녻賉덼樚첼㊭\uf81b㷱䝪褙ꭑ찞렄臸ⴞᨬ\uf2ce駸冷籚훲躳ㅰ".toCharArray(), 28231L, (int)1152260808L);
      bo[10] = wB("묎簾索袀ꚰ줿⋳踢퓾ﻜ宬雒氨⣟覎飻\uf0fdᲰ衽撣\ue53dΣ\ue217\uf46b\ue19d⢛\u0e7b".toCharArray(), 86874L, 1089127561);
      bo[11] = wB("\ue4a2剆幷ℯ툱ࢾ礰\uda38骎鈓".toCharArray(), 274L, -844607298);
      bo[12] = wB("ዶ\uea56湨툞㍜".toCharArray(), 71299L, 1831711351);
      bo[(int)13L] = wB("貴\u1bfa葥鳞뗜옻鿓鳫쵍揿崸퀒ኸ蘷憾".toCharArray(), 74657L, 904663430);
      bo[14] = wB("\uda99煄鹛뾸ꄘ㞵刣흒頬쵬袸鼒챩닏\ue8ce迮哟껫\u009b\ueced눗傣컛ᘳ\ue05a♤".toCharArray(), 89259L, (int)-575546281L);
      bo[(int)15L] = wB("Ⳇ늞\u0be2".toCharArray(), 31829L, 1650344575);
      bo[(int)16L] = wB("\uea9f腻".toCharArray(), 68106L, (int)1265479214L);
      bo[(int)17L] = wB("㡞\uec9b뙏".toCharArray(), 99474L, 1687361137);
      bo[(int)18L] = wB("ꉂ囅\uea85".toCharArray(), 27723L, (int)-197513906L);
      bo[19] = wB("裹\uf0a2㶆\uf460爜ᙩ암\udf98ီ鼯肋䆱効䦽䍷ث忱酒⍬㱵鰺쀙".toCharArray(), 87479L, 1646367954);
      bo[20] = wB("䑊".toCharArray(), 64002L, (int)-1594954634L);
      bo[21] = wB("㧬⊜䖏侜䂘ऑ뎞뉗胱﹈⎇ﱎꯂ糲ꂂ怦ᔛ䷲엟".toCharArray(), 33374L, (int)1046173396L);
      bo[(int)22L] = wB("폨㨒⡪\ueaeaᮽ\uf46f᮶ᶁ⻫醽\uf6fe탳쐹枃룀ꖱ".toCharArray(), 60833L, (int)1912565963L);
      bo[23] = wB("\ued81".toCharArray(), 12590L, (int)484102154L);
      bo[(int)24L] = wB("牧荾恪꽒␔罀넞ℙ\udd74応ᬤ➿ꥎ".toCharArray(), 44828L, (int)-348686503L);
      bo[(int)25L] = wB("峟묑ꢊ컛\uf849弴倔譊욻ᅙ栮颩揰醾쇛\ue95cநڰ㭶濹".toCharArray(), 99764L, 1278632206);
      bo[(int)26L] = wB("ᖨ嚥\uf735覰\uf636瓝ꐖ츆냡\uf80e᱔".toCharArray(), 74816L, (int)-1916725612L);
      bo[(int)27L] = wB("\ue449\uf46f꡴쁢\ueaeb㢜늢ฟꕯ䁻〵\ue27e聢쑋\ueb4e堎필\uef1b\ue4dc⺒恦즺\uebfe".toCharArray(), 94604L, (int)250471424L);
      bo[28] = wB("䨺\uee76滢릯㰵䱡嚉⾺鱼溔巊➎".toCharArray(), 11670L, -377703509);
      bo[29] = wB("䃭抳瓣⍽\udfd8롺ॳ䵨酼娹筛\uea19".toCharArray(), 15185L, 1102418300);
      bo[30] = wB("껯␈䅔䵷\u16fc黲⽬∧糪Ȱﯥ鿈ꒈ\udf7f\ue8edꦊ挺鄑뫲\uebf6囑⣮鳍冶㞹⌼鲌鏵".toCharArray(), 71079L, (int)490230877L);
      bo[31] = wB("蕹뿬\u1977ꃎമ䣒硹仚꺱ஂ蔯ꓪÐ".toCharArray(), 89311L, 859040839);
      bo[32] = wB("非㘈\ue703ꖞꖽ虏걧憾ৢ硼冪뤪즰⽋薶쀳ﶸ屵Ⲋ꣥ഗ鄷殿͓笓펏鏣䮛\ud94c舘ꮒꚾ侏魇诓⥑\ud949ﯝ㜝힂䴝撞\udb13텎䎟\uea4d䡚㛗┙\udf42鷟\ue00d䙕ۑ皋듒ꈒ".toCharArray(), 19233L, -1059702614);
      bo[(int)33L] = wB("蝝뿾\ua82eഐ콹朋⌵㝸쓺".toCharArray(), 15583L, (int)1129716451L);
      bo[(int)34L] = wB("몋퓱\ufbc3㭏궀É+࠲囹䆛伏\ud8b8ᗧ".toCharArray(), 46354L, -1913698792);
      bo[(int)35L] = wB("ﲋḩ↢༚所䁙\udfeb泋酇㳦찴".toCharArray(), 64199L, (int)-729195138L);
      bo[36] = wB(
         "币ⵔ枓䍜\u0e79\u1f1eﱺ\u218eﵙ垊䪳膗\ue877⳯\uf639\ue43e퉄詒票錻ᕈ劉ﳒ莺\uf62f嚻⠍㋲《\ue077宾\udf6e\u3040烘렂ⱂ럐ᡓ뛆멅栆ട샊ធ뼃⽉༊♟ᢍࢊⳂ奇嬙䅅\ue283蒑".toCharArray(),
         42709L,
         (int)-1285022816L
      );
      bo[37] = wB("⚗윊犾ࢂ♣铢鄖ⱳ皇矉絒䟠젠敖\ue55e뾾⧄몓㮸嘛\ue0b8揶ꘕ챬\ue838ê㨲裚䳱읟卷꒱诔ꛄ᠐ག㶔祓濟\u0b11쿛퀇".toCharArray(), 59596L, -849345467);
      bo[38] = wB("㽫\ued89䘷ސ\udeef겥₢䭪昘瓬闝ཏḅ舒俱".toCharArray(), 23735L, (int)34678450L);
      bo[(int)39L] = wB(
         "铡䪭戱槌ꡄ誷㚩\ue80b쮫㸻阏瑿躘⸥蕚\ue5bf\ued9b쿑쒲惲칚⮁驷ߴ陝⎴ꘟ⽩㴟┽\uf716\uf209\ue659픖❗䟊畚䍜襚麇鉂큖韎ഋ㈆ᖘ鸍훋\ue25a쑂⹚鼅攂떐ୌ纒褍\ue592箛聞\ue350".toCharArray(), 31569L, 1925269680
      );
      bo[(int)40L] = wB("抱쩝暫峰\uf46f\u03a2ⓢᱶؒ竌ꇳ绬黎從叁Б\u0e74ぢ".toCharArray(), 93480L, (int)15291546L);
      bo[41] = wB(
         "\u0a0cꅫ䵂蝽沽瓅ⷊ儊乴㡞輣抟ឨ뤄怍⻔듃\uea3f揗븿࠰诐蠺䜷\ud9b6\uf777ᔺ癫ᖓ圍\uebde坐\ue757仑廑殺烅\uee87揊壏刍왎劖嬎⼕梍消\u0c50섃ᰙ惑\u1fc5\ue9d8梐㣌漗様찚㽊䀒醓ﴓ뚍똑".toCharArray(),
         43022L,
         (int)-1726891901L
      );
      bo[42] = wB("\uf0d6剨တ⫺ㄹ됐缰㋃탹".toCharArray(), 48223L, (int)1094091580L);
      bo[43] = wB("\uf162⅏崟ᄾ渮橰켞쨮\ude66\uea4bᝇᇏ騷\uec2d㬋뿌潸띺难쑳".toCharArray(), 27288L, 1508483191);
      bo[44] = wB("熭궥\uf66e३⟂ﳲ䴦ꛦ࣯钏簥熖ⵟᐩ\ue0f6쵼᮲㞠\uf3a6붂巽癖왗䞻᪽戉귾\ue1dcﮪ崴㐑\uddb1Ɩ\uf4d0㰌䆇但灗⹋ᎄ隃霏\ude0a\ue759ꊕ귁".toCharArray(), 89579L, -1161755031);
      bo[45] = wB("ר琨衪ꛒ䦍\ue890僠㪟䭋噊谚\ue007\udd55\ue723氩䋟봬晞䵖뺵ሔ䩇䈳ู".toCharArray(), 77634L, -1800700284);
      bo[46] = wB(
         "㿏蝤\uef22凘븩剤蹒壖旛稺靆炧鼥衟\uf411疍甔ﬔ\ue9a8ള얧\ue714삎堻\udad4욕嫹\udaacڼ఼즐\ue1bb畕ꋍ썁\udcd5ᎉ\ueecd㺋隂\uda59꧗㪚穈⒄楈뷀䙏䀘⊞\ue7c6뼕꩔充傞䀖Ǝ龎ఛ憒ﮌꁉഇฑ".toCharArray(),
         3658L,
         -1741746046
      );
      bo[47] = wB("ꕢ躦溫ꐦ뽗뮭\ued8b᠃聯⫽渹薪\uf22a킲ꘫ뜊賄ᡘ熘\uebf2鎐4谊셆".toCharArray(), 57931L, -1739232734);
      bo[48] = wB("脘伞嬸\uf57c\uec91厍\ue15a⭨訛\uf37cᄑ쏽횧\uf01d檩欶\uf320ӷᴗ鄕럲".toCharArray(), 73460L, -1323120998);
      bo[(int)49L] = wB("ḯ⯋ᯚ㣎抜꿚㴪쮚忤\u10cc\ue496".toCharArray(), 62963L, (int)415839887L);
      bo[50] = wB("裤\uedbd즳푫\uf862鮂ٜ剿ୌ\ud8f0\ue0c4蜈懀\uf518妃觬퍽뻭쿚籾훺\uefda蕞䝃\udc4e\u1f5c몟⁈鱳㽝뱌ᢇ\uf412܁ౌ█埕瘇͒僆驚잊뫋靟˘峟\uf49b攚䙏鍓".toCharArray(), 86760L, (int)42511985L);
      bo[51] = wB("⛳柂ዤ縆䬭繴眲ꙮ泿㢲䛞\ude19鳺⏂룯ࡆ\ue41e刐텼擴ᨗ\u0b97뤻铹䭗쟫羟慻聨\uddd7♌ゐ䤄鼊ﺔ獔뉌잽ꬾߟ\ue68a\ude06㘞\uf68f噀腚孎ᡛ镜쨑່櫚祐淪뢗섅כᵚ\ue486绚炒".toCharArray(), 64972L, 1997375543);
      bo[(int)52L] = wB("\udab2왡葻埖๛Ῑ䟶\uec55묳".toCharArray(), 78205L, (int)1567245803L);
      bo[(int)53L] = wB(
         "䯿\ue791啿⌃㲽姨잔뷗츹탰\uf78a혚寏尸\uea0e\uf41d浿煿콳饳˙\ue430\uf2bf桛̘盭㕵腛\ue974퐓ᖭ똋최ӑẞ\udc4f\uee5d\ue347噙뒍ḇ⻊짊ჟ鼟瓘䦛\uab1c\uf3d3".toCharArray(),
         87586L,
         (int)-1123597608L
      );
      bo[54] = wB("檊㖤≟뽶ᓸꝐ".toCharArray(), 99295L, (int)-870064666L);
      bo[55] = wB("ퟆ衇䬗㉙\uda40ꖈ彣翤抌爼犩ꕐ釁鯩锫퓻兽＾\ue0ae茶깚\ufd91".toCharArray(), 18698L, 467166405);
      bo[(int)56L] = wB("婁쥴쌗壘✃ڬㇻᣦ戋据㈆\uf893檕ꅽᦚꮝ몹楅\u0dd7붊\uddda䌢瘖䥙䪎ꬸ趺硻样鋩悛胲\uf3d5ᝅ\udd06浍ꇐꢐ㙔玗姎넅钋䬘ඇᇃ襘彟綉㸜쭏欗鞕䈑쐘⒌앖".toCharArray(), 39407L, (int)-157117824L);
      bo[57] = wB("늟靺⨄ꇄ䎀".toCharArray(), 61050L, (int)917683707L);
      bo[(int)58L] = wB("\u05ceᓪ匆ᾖ紮\ue20c墩휧\uddff阘焙ⱔ姐⁛兽⏟㮰졞㟙흔\uf4ac솺\uaad7뫴枱䓱刨\udad2햚辸萍粶ﾘ袎⍗ꮛ␎ᘒ욏ポﶕꋍ\ueb0fퟜ誚뿚\uf24c\udac4수".toCharArray(), 46857L, -273225009);
      bo[59] = wB("\uee0b圮舋㐈৴ᒓᣋ⭆৺䏼뒨많\uda5d".toCharArray(), 42277L, -1054513999);
      bo[60] = wB("嘾甒뾦ⲹꘫƫ\ue492౧灃\u20cc\uedca屗圼ൻ駡\u0eea硘믟\ue55b".toCharArray(), 5923L, 21961233);
      bo[(int)61L] = wB("ᐍ훊锬껝奰간땺餗\u0aca晴饳ᇿᖰ퇈矪灪紖뚿芲鰜䂒纄⬌랟".toCharArray(), 33686L, (int)904104543L);
      bo[62] = wB("\uf4a5᪦辅꺲竐䊢෯ᚋ鹵딙昌\ueafaኜꠠ澟".toCharArray(), 67497L, -659321668);
      bo[63] = wB("Ϧ掎輷鮉촫웕猁\udf55雳꽾쵴욫琫匝촫\u0eda갳\uf7b8퐊㹓쥲┞䨤\udaba䚛".toCharArray(), 39180L, (int)2089122720L);
      bo[64] = wB("䩄⩩賡饔ⱄ搡쥅\u193fະኣ㕭烏鞸\uf320鰞鍷\u2cf8\ue3af쉄죶댯㹉հ".toCharArray(), 57998L, 622122360);
      bo[65] = wB("ೳ뛥兒Ⴝ\uec18\uf7dc䓩\uee98姾戜훛폫迁쎝毪\u1aed庙\ue36d砽⸕ಸ".toCharArray(), 50487L, -1584220712);
      bo[(int)66L] = wB("ᣈ퀗❏ू雟輸쥴퓈ӿ宵벟孛杌驻漿벝㵋飰\u0f98⧘﨟挟\ud817ᙥ\ue08a냘鑭贋᧒".toCharArray(), 43008L, (int)-734729972L);
      bo[67] = wB("焃걵㺃\uf78f滨패㟼䦮䪏ᄠ\uf4e2罆삸쁤냮\ue853贷＂\uf19f긟\ue606\uedebಿ붍ᤉ⨶\u3130\ueb38霽ｏ뻛辏幉숀깐ᥙⰃ䈓".toCharArray(), 67746L, -1960395042);
      bo[(int)68L] = wB("ꎱ\uf36f滾௺腔\udee5囝㧠䮓丙癃ꊺየᏘ顁".toCharArray(), 99245L, 1579734767);
      bo[69] = wB("\u07ba沤鹂單\uef24㴕놆\udcb4𥳐\ue340\udafa酃⒨䘙ﹻᏮ".toCharArray(), 72038L, 1173590968);
      bo[70] = wB("뀑砙".toCharArray(), 80458L, (int)-1652585900L);
      bo[(int)71L] = wB("\ueeaf曑毯\uf4a1럘ｆ\ud94b".toCharArray(), 85442L, (int)-2038061311L);
      bo[72] = wB("\uf152洎".toCharArray(), 50537L, -488663293);
      bo[(int)73L] = wB("\ued9b".toCharArray(), 96425L, 596923808);
      bo[74] = wB("\uefa3쬭ֺ뻔뮗뾍ퟓ\uebbaᗘ稜燜↯ᩛ压㞯靏쟷ᔯ甎⾞潓は貃鷖Ꝑ㧚\uf17a䩉븹\ue3be풐﬩␗鎛捗渑⩒僃".toCharArray(), 23361L, (int)-2041878968L);
      bo[(int)75L] = wB("颐뙿䴿︩䌓紦\uec98".toCharArray(), 14947L, (int)733224057L);
      bo[(int)76L] = wB("ሑ㎵ឯ羁ꚨఆ礸\ue7e8Ę榍妛⬹洑뉖\uf8d0ឨꤑ鑐斯\udb9c㻱羘釾侈흑ﱍ\uef96夻".toCharArray(), 73622L, (int)306660198L);
      bo[77] = wB("什ﵕ\uea1a̝原鍅㴦蓋Ꮗ饍羳薅".toCharArray(), 98741L, (int)-1949886416L);
      bo[(int)78L] = wB("\udf21暩\uf8e7∣ᠾ\ue43a൮⚶\ue965饻趏慛㗬䤻賑쟏".toCharArray(), 27009L, (int)128298192L);
      bo[79] = wB("\uec46儖زಷ圧䲏뫌\uf040卼⢫㵦큪槏鱛ँᲺ\uf57e瘱퓻ࢿધᇡ\ue6b9\ued8f䦫猐쌔라✲".toCharArray(), 79436L, (int)1548352520L);
      bo[(int)80L] = wB("労\udd6a叛濠\ue24d؇뱃랦햆㣼轜滛鑘噰缛ꡡ춶纐녗쑷絕\uf8ee篷\ud8fd⺰풲䔔歜둾⋰丱壻羏暗쀂벑".toCharArray(), 79253L, -529546543);
      bo[(int)81L] = wB("儝\ueb80ꚞ燬\ue7deᯙ浥溸躾뉛⧌凄\uea73悯븳貪⤊쨐둾鱽".toCharArray(), 90119L, 1742351661);
      bo[(int)82L] = wB("⏩".toCharArray(), 8920L, (int)318061035L);
      bo[83] = wB("鲮Ƈ헸ⰾﾒ\udcaf콆芯뾸褋鱡䇯鏸숱師縿筓".toCharArray(), 51910L, -2072692690);
   }
}
