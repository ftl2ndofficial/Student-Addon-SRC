import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public class AnchorMacro1 extends Module {
   private final SettingGroup uo = this.settings.getDefaultGroup();
   private final SettingGroup um = this.settings.createGroup("Shield Block");
   private final Setting<Double> Aq = this.uo
      .add(
         ((Builder)((Builder)new Builder().name("switch-delay")).description("Delay (ticks) before switching items."))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Double> jT = this.uo
      .add(
         ((Builder)((Builder)new Builder().name("glowstone-delay")).description("Delay (ticks) before placing glowstone."))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Boolean> si = this.uo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-explode"))
                  .description("Automatically explode the anchor after charging."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Double> lQ = this.uo
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("explode-delay")).description("Delay (ticks) before exploding the anchor."))
               .defaultValue(0.0)
               .min(0.0)
               .max(20.0)
               .sliderMax(20.0)
               .visible(this.si::get))
            .build()
      );
   private final Setting<Boolean> sy = this.uo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("place-anchor"))
                     .description("Automatically replace the anchor after exploding and continue the loop."))
                  .defaultValue(Boolean.valueOf((boolean)((int)0L))))
               .visible(this.si::get))
            .build()
      );
   private final Setting<Double> zb = this.uo
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("place-anchor-delay"))
                  .description("Delay (ticks) to wait after exploding before replacing the anchor."))
               .defaultValue(2.0)
               .min(0.0)
               .max(20.0)
               .sliderMax(20.0)
               .visible(() -> (Boolean)this.si.get() && (Boolean)this.sy.get()))
            .build()
      );
   private final Setting<Integer> Ey = this.uo
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("totem-slot"))
                  .description("Hotbar slot containing totems (1-9)."))
               .defaultValue((int)1L))
            .min((int)1L)
            .max((int)9L)
            .build()
      );
   private final Setting<Boolean> gf = this.uo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-fill-totem"))
                  .description("Automatically move totems into the designated slot if empty."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> pn = this.uo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("stop-on-kill"))
                  .description("Pauses the module when a nearby player dies, then resumes after 5 seconds."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> ql = this.uo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Rotate to face the anchor when placing glowstone and exploding (within 180°)."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> FM = this.uo
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("silent-rotate"))
                     .description("Only send rotation packets, without changing the player's client-side camera angle."))
                  .defaultValue(Boolean.valueOf((boolean)((int)0L))))
               .visible(this.ql::get))
            .build()
      );
   private final Setting<Boolean> ig = this.um
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("place-shield"))
                  .description("Place a shield block between the player and the anchor before charging."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Double> kH = this.um
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("shield-delay")).description("Delay (ticks) before placing the shield block."))
               .defaultValue(0.0)
               .min(0.0)
               .max(20.0)
               .sliderMax(20.0)
               .visible(this.ig::get))
            .build()
      );
   private final Setting<List<Item>> wb = this.um
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                     .name("shield-blocks"))
                  .description("List of blocks to use as a shield. Automatically searches for available ones in the hotbar."))
               .defaultValue(new Item[]{Items.OBSIDIAN})
               .visible(this.ig::get))
            .build()
      );
   private AnchorMacro rW = AnchorMacro.sb;
   private int iA = (int)0L;
   private int lp = 0;
   private BlockPos Cw = null;
   private boolean tB = false;
   private final Set<PlayerEntity> hn = new HashSet<>();
   private boolean V = (boolean)((int)0L);
   private long tM = 0L;
   private static String[] dG = new String[33];

   public AnchorMacro1() {
      super(StudentAddon3.fB, "AnchorMacro", "Automatically scans, charges, explodes, and replaces the respawn anchor. Hold RMB to activate.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.bn();
      }
   }

   public void onDeactivate() {
      this.bn();
   }

   private void bn() {
      this.rW = AnchorMacro.sb;
      this.iA = 0;
      this.lp = 0;
      this.Cw = null;
      this.tB = (boolean)((int)0L);
      this.hn.clear();
      this.V = false;
      this.tM = 0L;
   }

   @EventHandler
   private void bo(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.currentScreen == null) {
         if (!this.bw()) {
            if (this.V && System.currentTimeMillis() >= this.tM) {
               this.V = (boolean)((int)0L);
               this.mc.player.method_7353(Text.literal("§7[§bAnchorMacro§7] §aResumed after stop-on-kill"), (boolean)((int)0L));
            }

            if (!this.V) {
               if ((Boolean)this.pn.get() && this.bz()) {
                  this.bn();
                  this.V = true;
                  this.tM = System.currentTimeMillis() + 5000L;
                  this.mc.player.method_7353(Text.literal("§7[§bAnchorMacro§7] §cPaused due to player death (resuming in 5s)"), false);
               } else {
                  boolean f = (boolean)(GLFW.glfwGetMouseButton(this.mc.getWindow().getHandle(), (int)1L) == (int)1L ? 1 : (int)0L);
                  if (f == 0) {
                     this.bn();
                  } else {
                     BlockPos g = null;
                     if (this.rW == AnchorMacro.sb || this.Cw == null) {
                        if (this.mc.crosshairTarget instanceof BlockHitResult a) {
                           if (this.mc.world.method_8320(a.getBlockPos()).method_26204() != Blocks.RESPAWN_ANCHOR) {
                              return;
                           }

                           this.Cw = a.getBlockPos();
                           g = this.Cw;
                        } else {
                           if (this.Cw == null) {
                              return;
                           }

                           g = this.Cw;
                        }
                     } else if (this.rW == AnchorMacro.xY) {
                        if (this.mc.crosshairTarget instanceof BlockHitResult c) {
                           this.Cw = c.getBlockPos();
                           g = this.Cw;
                        } else {
                           g = this.Cw;
                        }
                     } else {
                        g = this.Cw;
                     }

                     if (g != null) {
                        this.mc.options.useKey.setPressed(false);
                        this.br(this.bx(g));
                     }
                  }
               }
            }
         }
      }
   }

   private int bp() {
      for (int a = (int)0L; a < (int)9L; a++) {
         if (this.mc.player.method_31548().method_5438(a).isOf(Items.RESPAWN_ANCHOR)) {
            return a;
         }
      }

      return -1;
   }

   private int bq() {
      List<Item> c = (List<Item>)this.wb.get();

      for (int b = 0; b < (int)9L; b++) {
         Item a = this.mc.player.method_31548().method_5438(b).getItem();
         if (c.contains(a) && a instanceof BlockItem) {
            return b;
         }
      }

      return (int)-1L;
   }

   private void br(BlockHitResult hit) {
      switch (this.rW) {
         case sb:
            boolean a = BlockUtil.xr(i.getBlockPos());
            boolean b = BlockUtil.xq(i.getBlockPos());
            if (!a && !b) {
               return;
            }

            this.rW = this.bu() ? AnchorMacro.fi : (b ? AnchorMacro.oH : AnchorMacro.O);
            this.br(i);
            break;
         case fi:
            if (!this.bu()) {
               this.iA = (int)0L;
               this.tB = (boolean)((int)0L);
               this.rW = BlockUtil.xq(i.getBlockPos()) ? AnchorMacro.oH : AnchorMacro.O;
               this.br(i);
               return;
            }

            FindItemResult c = InvUtils.find(a -> a.isOf(Items.TOTEM_OF_UNDYING), (int)0L, 39);
            if (!c.found()) {
               this.iA = 0;
               this.tB = (boolean)((int)0L);
               this.rW = BlockUtil.xq(i.getBlockPos()) ? AnchorMacro.oH : AnchorMacro.O;
               return;
            }

            if (!this.tB) {
               this.tB = true;
               return;
            }

            this.tB = false;
            InvUtils.move().from(c.slot()).to((Integer)this.Ey.get() - 1);
            break;
         case O:
            if (this.bu()) {
               this.rW = AnchorMacro.fi;
               this.br(i);
               return;
            }

            if (i.getBlockPos().method_10264() != this.mc.player.method_24515().method_10264()) {
               this.iA = (int)0L;
               this.rW = AnchorMacro.on;
               this.br(i);
               return;
            }

            if (!(Boolean)this.ig.get()) {
               this.iA = 0;
               this.rW = AnchorMacro.on;
               this.br(i);
               return;
            }

            if (this.iA++ < Math.round((Double)this.kH.get())) {
               return;
            }

            this.iA = (int)0L;
            this.by(i.getBlockPos(), () -> this.bs(i));
            this.rW = AnchorMacro.on;
            if (Math.round((Double)this.kH.get()) > 0L) {
               return;
            }

            this.br(i);
            break;
         case on:
            if (!this.mc.player.method_6047().isOf(Items.GLOWSTONE)) {
               int var12 = this.iA;
               this.iA += (int)1L;
               if (var12 < Math.round((Double)this.Aq.get())) {
                  return;
               }

               this.iA = 0;
               Item[] var13 = new Item[1];
               var13[(int)0L] = Items.GLOWSTONE;
               FindItemResult d = InvUtils.findInHotbar(var13);
               if (!d.found()) {
                  this.bn();
                  return;
               }

               this.bv(d.slot());
               if (Math.round((Double)this.Aq.get()) > 0L) {
                  this.rW = AnchorMacro.sx;
                  return;
               }
            }

            this.iA = (int)0L;
            this.rW = AnchorMacro.sx;
            this.br(i);
            break;
         case sx:
            int var11 = this.iA;
            this.iA += (int)1L;
            if (var11 < Math.round((Double)this.jT.get())) {
               return;
            }

            this.iA = (int)0L;
            this.by(i.getBlockPos(), () -> {
               BlockUtil.xs(i, true);
               this.mc.player.method_6104(Hand.MAIN_HAND);
            });
            this.lp = (int)0L;
            this.rW = AnchorMacro.oH;
            break;
         case oH:
            if (!BlockUtil.xq(i.getBlockPos())) {
               if ((this.lp += (int)1L) > 5) {
                  this.lp = (int)0L;
                  this.bn();
               }

               return;
            }

            this.lp = (int)0L;
            if (this.bu()) {
               Item[] var10000 = new Item[(int)1L];
               var10000[0] = Items.TOTEM_OF_UNDYING;
               if (InvUtils.find(var10000).found()) {
                  this.rW = AnchorMacro.fi;
                  this.br(i);
                  return;
               }
            }

            int e = (Integer)this.Ey.get() - 1;
            if (VersionUtil.ay(this.mc.player) != e) {
               int var10 = this.iA;
               this.iA += (int)1L;
               if (var10 < Math.round((Double)this.Aq.get())) {
                  return;
               }

               this.iA = 0;
               this.by(i.getBlockPos(), () -> this.bv(e));
               if (Math.round((Double)this.Aq.get()) > 0L) {
                  this.rW = AnchorMacro.hQ;
                  return;
               }
            }

            this.iA = (int)0L;
            this.rW = AnchorMacro.hQ;
            this.br(i);
            break;
         case hQ:
            if (!BlockUtil.xq(i.getBlockPos())) {
               this.bn();
               return;
            }

            if (this.iA++ < Math.round((Double)this.lQ.get())) {
               return;
            }

            this.iA = 0;
            this.by(i.getBlockPos(), () -> {
               BlockUtil.xs(i, true);
               this.mc.player.method_6104(Hand.MAIN_HAND);
            });
            this.iA = (int)0L;
            this.lp = 0;
            if ((Boolean)this.sy.get()) {
               this.rW = AnchorMacro.xY;
            } else {
               int f = this.bp();
               if (f != -1) {
                  this.bv(f);
               }

               this.Cw = null;
               this.rW = AnchorMacro.sb;
            }
            break;
         case xY:
            if (this.mc.world.method_8320(i.getBlockPos()).method_26204() == Blocks.RESPAWN_ANCHOR) {
               if (++this.lp > 10) {
                  this.lp = (int)0L;
                  this.bn();
               }

               return;
            }

            this.lp = 0;
            if (this.iA++ < Math.round((Double)this.zb.get())) {
               return;
            }

            this.iA = 0;
            int g = this.bp();
            if (g == -1) {
               this.bn();
               return;
            }

            int h = VersionUtil.ay(this.mc.player);
            this.by(i.getBlockPos(), () -> {
               this.bv(g);
               BlockUtil.xs(i, true);
               this.mc.player.method_6104(Hand.MAIN_HAND);
               this.bv(h);
            });
            this.iA = 0;
            this.lp = (int)0L;
            this.rW = AnchorMacro.sb;
            if (Math.round((Double)this.zb.get()) == 0L) {
               this.br(i);
            }
      }
   }

   private void bs(BlockHitResult anchorHit) {
      List<BlockPos> j = this.bt(i.getBlockPos());
      int k = this.bq();
      if (k != -1) {
         int l = VersionUtil.ay(this.mc.player);
         this.bv(k);
         Direction[] var10000 = new Direction[]{Direction.DOWN, null, null, null, null, null};
         var10000[(int)1L] = Direction.NORTH;
         var10000[(int)2L] = Direction.SOUTH;
         var10000[(int)3L] = Direction.EAST;
         var10000[(int)4L] = Direction.WEST;
         var10000[(int)5L] = Direction.UP;
         Direction[] m = var10000;

         for (BlockPos h : j) {
            if (this.mc.world.method_8320(h).method_45474()) {
               Direction c = null;
               BlockPos d = null;
               Direction[] e = m;
               int f = e.length;

               for (int g = (int)0L; g < f; g++) {
                  Direction b = e[g];
                  BlockPos a = h.offset(b);
                  if (!this.mc.world.method_8320(a).method_45474()) {
                     c = b;
                     d = a;
                     break;
                  }
               }

               if (c != null) {
                  Direction ex = c.getOpposite();
                  Vec3d fx = Vec3d.ofCenter(d).add(Vec3d.of(ex.getVector()).multiply(0.5));
                  BlockHitResult g = new BlockHitResult(fx, ex, d, (boolean)((int)0L));
                  BlockUtil.xs(g, (boolean)((int)1L));
               }
            }
         }

         this.bv(l);
      }
   }

   private List<BlockPos> bt(BlockPos anchorPos) {
      BlockPos b = this.mc.player.method_24515();
      int c = a.method_10263() - b.method_10263();
      int d = a.method_10260() - b.method_10260();
      int e = Integer.compare(c, 0);
      int f = Integer.compare(d, (int)0L);
      List<BlockPos> g = new ArrayList<>();
      boolean h = e != 0;
      boolean i = f != 0;
      if (h && i) {
         g.add(a.add(-e, 0, (int)0L));
         g.add(a.add((int)0L, (int)0L, -f));
      } else if (h) {
         g.add(a.add(-e, 0, (int)0L));
      } else if (i) {
         g.add(a.add((int)0L, (int)0L, -f));
      } else {
         g.add(a.add(0, 0, -1));
      }

      return g;
   }

   private boolean bu() {
      if (!(Boolean)this.gf.get()) {
         return false;
      } else {
         return this.mc.player.method_31548().method_5438((Integer)this.Ey.get() - (int)1L).isOf(Items.TOTEM_OF_UNDYING)
            ? false
            : InvUtils.find(a -> a.isOf(Items.TOTEM_OF_UNDYING), 0, 39).found();
      }
   }

   private void bv(int slot) {
      this.mc.player.method_31548().setSelectedSlot(a);
      this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(a));
   }

   private boolean bw() {
      boolean a = this.mc.player.method_6047().getItem().getComponents().contains(DataComponentTypes.FOOD)
         || this.mc.player.method_6079().getItem().getComponents().contains(DataComponentTypes.FOOD);
      boolean b = (boolean)(!(this.mc.player.method_6047().getItem() instanceof ShieldItem) && !(this.mc.player.method_6079().getItem() instanceof ShieldItem)
         ? (int)0L
         : (int)1L);
      boolean c = GLFW.glfwGetMouseButton(this.mc.getWindow().getHandle(), 1) == 1;
      return (boolean)((a || b != 0) && c ? true : (int)0L);
   }

   private BlockHitResult bx(BlockPos pos) {
      if (this.mc.crosshairTarget instanceof BlockHitResult a && a.getBlockPos().equals(b)) {
         return a;
      } else {
         Vec3d c = Vec3d.ofCenter(b);
         return new BlockHitResult(c, Direction.UP, b, false);
      }
   }

   private void by(BlockPos pos, Runnable action) {
      if (!(Boolean)this.ql.get()) {
         b.run();
      } else {
         Vec3d c = new Vec3d(a.method_10263() + 0.5, a.method_10264() + 1.0, a.method_10260() + 0.5);
         float d = (float)Rotations.getYaw(c);
         float e = (float)Rotations.getPitch(c);
         if ((Boolean)this.FM.get()) {
            Rotations.rotate(d, e, (int)0L, b);
         } else {
            this.mc.player.method_36456(d);
            this.mc.player.method_36457(e);
            Rotations.rotate(d, e, 0, b);
         }
      }
   }

   private boolean bz() {
      if (this.mc.world == null) {
         return (boolean)((int)0L);
      }

      for (PlayerEntity a : this.mc.world.method_18456()) {
         if (a != this.mc.player && (a.method_29504() || a.method_6032() <= 0.0F) && !this.hn.contains(a)) {
            this.hn.add(a);
            return (boolean)((int)1L);
         }
      }

      this.hn.removeIf(ax -> !ax.method_29504() && ax.method_6032() > 0.0F);
      return false;
   }

   static {
      bK();
   }

   private static String bJ(char[] var0, long var1, int var3) {
      int var4 = -1961834788 ^ var3;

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

   private static void bK() {
      dG[(int)0L] = bJ(
         "暗莞냠㐴ﯮ怴汑\u0c74\ue346銦\ud96d蚆쎏㽾螬⟠ꋷㆮ晏\uedd3묓\u0b34짏髶쬩溈藚ট\u0ebeﰹᝫၺꎞ♑망⤗淄োᨗ绞䠟儛쭏괏沋牜㉚ೇ툒ꔙ\ue680貒䕍곈ṛ삞ㅒ\ue95c\uee9a⡒㔒㣟໊⣌\ue745".toCharArray(),
         47247L,
         (int)-1105575844L
      );
      dG[(int)1L] = bJ("髍ដ\ud819ꁸಝ\ua7de茸\ude24癃컀\ue08c폲탎ჼ挜畀\uf3d7蓎\ue2c7㽿»컜饬婺\uf56f畬됓졞䬘㣽쐿鱹䘔痜▘膋⿌쿓坙増眑뭆ﱔ蝆꜔\ue406\uea82닓".toCharArray(), 28756L, -424907622);
      dG[2] = bJ("髡䳣꼼콫冉\uefb5蓲\uf366붟㚛\ua7e1".toCharArray(), 95699L, -2016246326);
      dG[(int)3L] = bJ("糄鵝弛㲴玂′土㝱촨\uf635짵띍ㅲ⺋䐛➳ₑೢ".toCharArray(), 364L, 1163634932);
      dG[4] = bJ(
         "鄼ꮤ殊ᶶ쐠竢◦㯓턣츍詌\ue17e鮯\ue9c8\ued3e↫还\uf1dcﺚ\uf3f6粱\u05fc腾ꓸ飪웝\ue04d襷毹㦱萞튏\uea03ꄒ͙䠎᎑噂ꌎ沀쯔䂂ⴉ뭌\udecb䵀牀좊嘗艘䀔ﴗ栟\uf690ꍆ漏\udf93ྖᬞ쮖⇑䛚ᾞ鸗⬋虜\ue536⮫됭궹뉖뱖迴\udc5d塚荶ୢ"
            .toCharArray(),
         95632L,
         -1286618074
      );
      dG[5] = bJ("\ue4f0ňᬺ⏞ヮ讟\ue7c6㩳詂棪閥ቈ瘆㲍\ueb1cᢺᣝ龾ﬀ煞椷ෆ\uf2e1ശ\u05ec刜綖꒖䧒৺甾\ufff6懀⫖䲃蚐倊".toCharArray(), 19348L, -286653676);
      dG[(int)6L] = bJ("床ј뢧\ued8a\ud9bf맥oꤋ죧㢺记٨㮇⁍∽\uf45a鸖㪖\ue485❾긾봥彺ᐖ伿\u0010絕⥜ｾ찚폲ðɕ씖䷛媜⡈暘ֈ".toCharArray(), 69273L, -863319571);
      dG[7] = bJ("\uf74f뵇ﮂ驶궒쓡쪒捕\ue9c4칤\uf7b9崴캯".toCharArray(), 2015L, (int)-196662769L);
      dG[8] = bJ(
         "Ꮕ첀\ue632\ue0ca澎ꌝṞ㕃\udfa6卬聕䈸몥၍⒚栐댟礬鷓쥚쨃嘿ﺷ\ue391䞬夸鎈ꜻ횹ꍅ絎ړ\u0a58䙇ᾇ\uf251\u0d53అ䣜臚쭚\ue886峈뾊ਏ\uf08fꑛ䇟鐐帞\u181d웒㈚蒚䨞ᒃܔ\uda1e闞澚᳒표壖䍐\uf38d䱹".toCharArray(),
         40552L,
         -1373549795
      );
      dG[(int)9L] = bJ("ߊ흽\uf643\udc04锁∲\ueb87휙髚萑侅艙".toCharArray(), 30910L, (int)-2008985218L);
      dG[(int)10L] = bJ("鹡\ue9e0㟛䤨獃ƒ醴㳷т켐⅞䉺".toCharArray(), 47779L, (int)-1436337636L);
      dG[(int)11L] = bJ(
         "虐칭뱣聠傹琿ᕿ\uf737כּ\ue067\uda23⟾끠ホ똾苽ꈔ鮘\u0095\uf61cﴴ罟ųꉣ묏펜\u09db㑵\ue75c䂉Ŗ᭚꜐냇\uf052ẞᮍ茘ፔ抗꣘䭃\ue08e\udadb츈鏅\ue2cb鑟Ꝑꗓ噙䉛㇚쁇ಞ㐕ʜ鵟\ue991ꙍ灘᭝そ\ue057␡츳밥耪ܲ꺸僰"
            .toCharArray(),
         50894L,
         427172352
      );
      dG[12] = bJ(
         "ퟡꊯ슞쩢\u18ac\ua48e徫夑㆞Ὑ蓽둔٘觮ᴫﲆ᷷竽卛ഇＷ屾잽\uf4f2썌楊⋶쵿⦉腴Ṋ嵗엇氎ᵗ鄛␍ｍ︎昙ꘝ⧀儅匜풞⫙졗拚ผ맇얒\ue252溇뿐❌領恏逛辘짗\uf515\ue018䨐ኋ흫ᆊ䐫ꆿ\ue1a9㳝嶭栞蔗錜稽帚Ὄ辮ࢱ␈픴渶䉕".toCharArray(),
         56181L,
         288218619
      );
      dG[13] = bJ("ಮ㥋ʥ\ue1bc\ud964䥩䟱賹\u20cd㝒뜞㔾鿰\ue78c\ud8c7".toCharArray(), 93340L, -1501237111);
      dG[14] = bJ(
         "戀⬺솚ꉰ凣줞\u1ad6藃ㇲ殊㯾젲꜓̩\ud9eaέη룝⽭㵷ױ茻Ꟗ㨶彞냗䧿躾奌\uf4bf螆衟潀韝늃谚\udfd3铏ᙞ\ue313䩃쾎蹜\ud807걌\ue119\uf646갊⾜澝ꀈ㳒\udd87딈ﲛ娒迉⮟苛ﳝ\uf88a꺘\ue74dⓟ板雽딈ἲ䢵㺒댘妓킩챁".toCharArray(),
         20067L,
         -447732371
      );
      dG[15] = bJ("蜶庴胺펄澪⯣丿\uf4bb⎓驐嬊韔⚛顈鞣".toCharArray(), 83528L, -304410309);
      dG[(int)16L] = bJ("뱩ℤ灆抠ͺ饄\uf67a췦牏囨怶ꃃᵵ省뺳䬐\uf18dኖ礖뾇\u009b驩ⱻ惚㝨歝浳\ud831鈫귒\uda3e+禓⣎彚渋푑㍞瓗ᚘ\ued06⛈ﱚ핚ﰛ䲏躍鏃五沋⅒\u0b5a⸑魕\ue59b瓒왌꧍뿇ᛕ".toCharArray(), 21876L, 793211880);
      dG[17] = bJ("⩓轨宇垺退结छ뜍䌓\udf69錫䴻ྛ".toCharArray(), 22477L, (int)-665515888L);
      dG[18] = bJ("룎黤\ueebb쎆䅈獺".toCharArray(), 74073L, (int)-1835589046L);
      dG[(int)19L] = bJ("\ue056먄됓볝姝ঢ়꾮莌因ꈄ볫䅿眝땀䌐\ue96bㄷﱘ鶑\ued76杰\u1afaⴶ\ue803旓\udc0b︿錶ꔍ璿㆖粮쑅퀆䧓푙".toCharArray(), 7749L, -794997813);
      dG[20] = bJ("龺쉟쫺ㇻﺻ添四航ꠟ邼\u0a46씪鈅".toCharArray(), 6052L, -1447772649);
      dG[(int)21L] = bJ(
         "풻\ued78勶谤挱繜⥻税嫟\ue2c8柆㎗䟅荿ͬ쬺ꈄ큟\ue0b3☘ꆓ뱽帢긟㨙\u17df蓻≕ⲟ熗灱菍Ṛ쯐\ude85阇얛●\ueece睂\udbd6㖙鿃灔ᱚ\udfc4ꀑꐘꯘ皘爕䤟\uf254ཞ\u09d1㇑Č᠐돑퀊镛\uf09d鱊\udd57䪵♏蚢＄\uea13锍仡"
            .toCharArray(),
         72509L,
         95931469
      );
      dG[(int)22L] = bJ("箑練䈖ࣞ豝엵\udbb6⻣㡱ꃎ맱ᡬ\uf605ฝ顼괪濹Ὸ쥈ꬺ惴뎥䲚\udd5e溻瀔걐ￜᣟ跉ꆖ捚눀ꅒ\uf4ca硫品썃╂䛗\ude0e䣅愕ₘ橇☃".toCharArray(), 37192L, 556303169);
      dG[(int)23L] = bJ("\u197c롒哇鐊汋⼨\ue83c簫乷᪉".toCharArray(), 73803L, -931948613);
      dG[24] = bJ("\ue92c捧湍\ue70fސ麸ᚨ谪惒ꋆ䂶봧".toCharArray(), 57494L, 1877961917);
      dG[25] = bJ("츶祝⯣酨滁ܰ\u206d\u2dd7⸂\uef8e뚦酏".toCharArray(), 20052L, (int)-247275882L);
      dG[(int)26L] = bJ("妄\udc3c\uee4e┞\uf537풷쓆釃蝅\uf45c猠\ue0bc䏗斯⊍꺺㉾⠖ᫍ낖㪞걸Ȧ\uece7\uecb0嫲\ue99f⾶禍ⴘ尿ﺫ㟔큈䡒騆Ṉ͌Þ䀈콎夓".toCharArray(), 66331L, 1492941048);
      dG[(int)27L] = bJ("Ԃ骣쭳\ue072〓鲻\udf0b暛反侥政庶".toCharArray(), 9524L, (int)-1778923447L);
      dG[(int)28L] = bJ(
         "椣㎘脺䫔변櫾촚鵆脻馌⛶◗ꇴ䕏牽ὼ▱唻藉嬻櫝\ue894剖⾖⅊Ⲛ᰿厈\ue2f1猽峻\uf047霅췁蚍纛⚑ណែ첟Ōﴑ䨞榟ಞ⊈돞燓줔Œ⋟俀ଡ଼捉嫞\ue15a\uf2dd餉ኛ\ue9c8읍隞훉႑\uf868㞸࠰율휕㠀琌乁\udc78鼥킵↗⨩䟏쌜֒얒⣵膎딸͝횖尝䨃쪑\uf58b綻鮏ꔸ⭳"
            .toCharArray(),
         4298L,
         (int)2004590830L
      );
      dG[(int)29L] = bJ(
         "婙̈\uda96\uf4c0\u20f1ꌾ诋\uf4be\uffdd萘勦竳矕\uf38d惪流타⸳硼ⲛ嗻\uda3dὫⅿ\ue459伙磿\ue4f1\ueadd강쇱㪭덒ኊ폌\ue357ᖉ硝ᘞ퍔⪐⠎ꮉ乌찕蚓墙ꐁ".toCharArray(), 11269L, 1384256956
      );
      dG[30] = bJ("\udba3櫕\udeab๖辪嗫멦⻕뭶ㄲᎬꅴ".toCharArray(), 58099L, 1169798357);
      dG[(int)31L] = bJ(
         "覒\ue290輁핟\ue35e⁂죸늟띜\ue9d5괰觜霧\ue23e\ue3ef똛\u0df9槝엏紬᧙퇝慨돬\uf1ba茜喛껈礔斖ச\ue493\ue40c徑땓䆢镙䝓鵉駊㾙䱟鏃嚘\udf9f\uef81גඖ\ue0d2収遞貚菌쌖砗級♋\ue699뼜ዐ꽌嗝얟蹉즁ﮮ쒺뀪圜䖁瞻ꛟ\udb91䮗Ὰ몌陬⮤먡䏏¢\ue395\uf19f煿\ued94뢒ਫ튽벻撏髕"
            .toCharArray(),
         64577L,
         (int)463058529L
      );
      dG[(int)32L] = bJ("갴꧔豻ד铦\udfc5⤣늳✍숗庿氦".toCharArray(), 52454L, -1251231387);
   }
}
