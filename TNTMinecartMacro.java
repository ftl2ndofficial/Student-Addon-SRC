import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class TNTMinecartMacro extends Module {
   private final SettingGroup mt = this.settings.getDefaultGroup();
   private final SettingGroup vn = this.settings.createGroup("Shield Block");
   private final Setting<Double> lx = this.mt.add(((Builder)new Builder().name("range")).defaultValue(10.0).min(1.0).sliderMax(30.0).build());
   private final Setting<Boolean> bp = this.mt
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("rotate"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> tw = this.mt
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("silent-rotate"))
                  .defaultValue(Boolean.valueOf((boolean)((int)0L))))
               .visible(this.bp::get))
            .build()
      );
   private final Setting<Boolean> go = this.vn
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("place-shield"))
                  .description("Place shield block between player and target before placing rail/TNT."))
               .defaultValue(false))
            .build()
      );
   private final Setting<List<Item>> gd;
   private boolean hM;
   private int vB;
   private BlockPos fC;
   private boolean jc;
   private BlockPos Ce;
   private int bG;
   private static String[] gu = new String[10];

   public TNTMinecartMacro() {
      super(StudentAddon3.fB, "tnt-minecart-macro", "Auto places rail and TNT minecart where arrow will land");
      SettingGroup var10001 = this.vn;
      meteordevelopment.meteorclient.settings.ItemListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
            .name("shield-blocks"))
         .description("Blocks to use as shield. Picks first available in hotbar.");
      Item[] var10003 = new Item[1];
      var10003[(int)0L] = Items.OBSIDIAN;
      this.gd = var10001.add(((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)var10002.defaultValue(var10003).visible(this.go::get)).build());
      this.hM = false;
      this.vB = 0;
      this.fC = null;
      this.jc = (boolean)((int)0L);
      this.Ce = null;
   }

   private void uq(Vec3d target) {
      if ((Boolean)this.bp.get()) {
         float b = (float)Rotations.getYaw(a);
         float c = (float)Rotations.getPitch(a);
         if ((Boolean)this.tw.get()) {
            Rotations.rotate(b, c, 0, null);
         } else {
            this.mc.player.method_36456(b);
            this.mc.player.method_36457(c);
            Rotations.rotate(b, c, (int)0L, null);
         }
      }
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.jc = false;
         this.Ce = null;
         this.hM = false;
         this.vB = 0;
         this.fC = null;
      }
   }

   public void onDeactivate() {
      this.jc = false;
      this.hM = false;
      this.vB = (int)0L;
      this.fC = null;
   }

   @EventHandler
   private void ur(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         this.us();
         if (this.jc) {
            this.ut();
         }
      }
   }

   private void us() {
      if (!this.uz()) {
         this.hM = (boolean)((int)0L);
         this.vB = (int)0L;
      } else {
         boolean a = this.mc.options.useKey.isPressed();
         if (a) {
            this.hM = true;
            this.vB++;
         }

         if (this.hM && !a && !this.jc) {
            this.fC = this.ux(this.vB);
            if (this.fC != null && this.uA(Items.TNT_MINECART) != (int)-1L && (this.uA(Items.RAIL) != -1 || this.uA(Items.POWERED_RAIL) != (int)-1L)) {
               this.Ce = this.fC;
               this.bG = this.mc.player.method_31548().getSelectedSlot();
               this.jc = (boolean)((int)1L);
            }

            this.hM = (boolean)((int)0L);
            this.vB = 0;
            this.fC = null;
         }
      }
   }

   private void ut() {
      if (this.Ce == null) {
         this.uy();
      } else {
         int a = this.uA(Items.POWERED_RAIL) != (int)-1L ? this.uA(Items.POWERED_RAIL) : this.uA(Items.RAIL);
         int b = this.uA(Items.TNT_MINECART);
         if (a != -1 && b != -1) {
            BlockPos c = this.Ce.down();
            if (this.mc.world.method_8320(c).method_26215()) {
               this.uy();
            } else {
               if ((Boolean)this.go.get()) {
                  this.uu(this.Ce);
               }

               this.uq(Vec3d.ofCenter(c).add(0.0, 0.5, 0.0));
               this.mc.player.method_31548().setSelectedSlot(a);
               this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(a));
               BlockHitResult d = new BlockHitResult(Vec3d.ofCenter(c).add(0.0, 0.5, 0.0), Direction.UP, c, false);
               this.mc.player.networkHandler.method_52787(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, d, 0));
               this.mc.player.method_31548().setSelectedSlot(b);
               this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(b));
               BlockHitResult e = new BlockHitResult(Vec3d.ofCenter(this.Ce).add(0.0, 0.5, 0.0), Direction.UP, this.Ce, (boolean)((int)0L));
               this.mc.player.networkHandler.method_52787(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, e, (int)0L));
               this.uy();
            }
         } else {
            this.uy();
         }
      }
   }

   private void uu(BlockPos anchorPos) {
      List<BlockPos> k = this.uv(j);
      int l = this.uw();
      if (l != (int)-1L) {
         int m = this.mc.player.method_31548().getSelectedSlot();
         this.mc.player.method_31548().setSelectedSlot(l);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(l));
         Direction[] var10000 = new Direction[(int)6L];
         var10000[(int)0L] = Direction.DOWN;
         var10000[(int)1L] = Direction.NORTH;
         var10000[2] = Direction.SOUTH;
         var10000[(int)3L] = Direction.EAST;
         var10000[(int)4L] = Direction.WEST;
         var10000[5] = Direction.UP;
         Direction[] n = var10000;

         for (BlockPos i : k) {
            if (this.mc.world.method_8320(i).method_45474()) {
               Box c = new Box(i);
               if (!this.mc.player.method_5829().intersects(c)) {
                  Direction d = null;
                  BlockPos e = null;
                  Direction[] f = n;
                  int g = f.length;

                  for (int h = (int)0L; h < g; h++) {
                     Direction b = f[h];
                     BlockPos a = i.offset(b);
                     if (!this.mc.world.method_8320(a).method_45474()) {
                        d = b;
                        e = a;
                        break;
                     }
                  }

                  if (d != null) {
                     Direction fx = d.getOpposite();
                     Vec3d gx = Vec3d.ofCenter(e).add(Vec3d.of(fx.getVector()).multiply(0.5));
                     BlockHitResult h = new BlockHitResult(gx, fx, e, false);
                     this.mc.player.networkHandler.method_52787(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, h, (int)0L));
                     this.mc.player.method_6104(Hand.MAIN_HAND);
                  }
               }
            }
         }

         this.mc.player.method_31548().setSelectedSlot(m);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(m));
      }
   }

   private List<BlockPos> uv(BlockPos anchorPos) {
      List<BlockPos> b = new ArrayList<>();
      float c = this.mc.player.method_36454();
      double d = Math.toRadians(c);
      int e = (int)Math.round(-Math.sin(d));
      int f = (int)Math.round(Math.cos(d));
      BlockPos g = this.mc.player.method_24515();
      b.add(g.add(e, (int)0L, f));
      return b;
   }

   private int uw() {
      List<Item> c = (List<Item>)this.gd.get();

      for (int b = 0; b < (int)9L; b++) {
         Item a = this.mc.player.method_31548().method_5438(b).getItem();
         if (c.contains(a) && a instanceof BlockItem) {
            return b;
         }
      }

      return -1;
   }

   private BlockPos ux(int chargeTime) {
      if (this.mc.player != null && this.mc.world != null) {
         float k = j / 20.0F;
         if (k > 1.0F) {
            k = 1.0F;
         }

         double l = (k * k + k * 2.0F) / 3.0F * 3.0F;
         float m = this.mc.player.method_36454();
         float n = this.mc.player.method_36455();
         double o = Math.toRadians(m);
         double p = Math.toRadians(n);
         double q = -Math.sin(o) * Math.cos(p) * l;
         double r = -Math.sin(p) * l;
         double s = Math.cos(o) * Math.cos(p) * l;
         double t = this.mc.player.method_23317();
         double u = this.mc.player.method_23320() - 0.1;
         double v = this.mc.player.method_23321();

         for (int i = (int)0L; i < (int)500L; i++) {
            for (int h = (int)0L; h < (int)4L; h++) {
               double b = t + q / 4.0;
               double c = u + r / 4.0;
               double d = v + s / 4.0;
               Vec3d e = new Vec3d(t, u, v);
               Vec3d f = new Vec3d(b, c, d);
               BlockHitResult g = this.mc.world.method_17742(new RaycastContext(e, f, ShapeType.COLLIDER, FluidHandling.NONE, this.mc.player));
               if (g.method_17783() == Type.BLOCK) {
                  BlockPos a = g.getBlockPos();
                  if (a.method_10264() <= this.mc.world.method_31607()) {
                     return null;
                  }

                  return a.up();
               }

               t = b;
               u = c;
               v = d;
               if (u < this.mc.world.method_31607()) {
                  return null;
               }
            }

            r -= 0.05;
            q *= 0.99;
            r *= 0.99;
            s *= 0.99;
         }

         return null;
      } else {
         return null;
      }
   }

   private void uy() {
      if (this.mc.player != null) {
         this.mc.player.method_31548().setSelectedSlot(this.bG);
         this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(this.bG));
      }

      this.jc = false;
      this.Ce = null;
   }

   private boolean uz() {
      return this.mc.player.method_6047().getItem() == Items.BOW;
   }

   private int uA(Item item) {
      for (int a = 0; a < (int)9L; a++) {
         if (this.mc.player.method_31548().method_5438(a).getItem() == b) {
            return a;
         }
      }

      return -1;
   }

   static {
      uC();
   }

   private static String uB(char[] var0, long var1, int var3) {
      int var4 = -915260318 ^ var3;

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

   private static void uC() {
      gu[(int)0L] = uB("\ue8d9蒲菊ۊ뮩햻ƃ꒕亠祭㜯ﱋ㠪".toCharArray(), 69704L, -807582978);
      gu[1] = uB("諱\uee74ꏾ秒⩫헨".toCharArray(), 59720L, (int)-858840055L);
      gu[2] = uB("㷘ጏ猋䶺ᆨ딹孃仅鶓⒆䴩頔㘼".toCharArray(), 4056L, (int)-502929711L);
      gu[3] = uB(
         "ᱍ꼃瞽ⴰ㍤뼤菾王凗\udeff\ua8df시ప菏拏\u1f5c숐ࢂ♲\udff2✒㔙\uead2逹鄟湩❗蘼濔슬鍞딙嵖鮕⩅㻇ퟗ⯖喈㡖\ue845\uf885\ue28bﴙऐ꼚ƞ嗆㏑橙顚됐묋겕扗뼅\uefd2".toCharArray(), 10784L, (int)1735373893L
      );
      gu[(int)4L] = uB("\uddf5漨㚮᰼\uf2df桍բ䩖ﮏ僪똉\ua8cb\ueb6d㛜욧䓳珻璴뉴耿厷偩䇐\ueccbᔛ컔篳ꍕ摚ཞ忿뿭쥀緛ゑ⚟࿊䫟\ue703盗ᚉ쟙嶜⤄܈笝ꖉꖆ湗᳕\uf7de缓튞᚛᳚".toCharArray(), 68148L, 2101802860);
      gu[5] = uB("㞇砯璛\udda6픨\ud861ۏ᪽僔䄰៙睄".toCharArray(), 75425L, (int)366367877L);
      gu[(int)6L] = uB("䨸償\ud9ca춼뚩釺麝㰯䆡⎊쮳ꏛ".toCharArray(), 80265L, (int)-1751534058L);
      gu[7] = uB("䯸說⻘Ꮴ嬑".toCharArray(), 63696L, (int)164147022L);
      gu[(int)8L] = uB("㤤Ⴍ縏䑮\uf211ᘆ㵑᳒佟蠪㓈\udfaf䑓噠羚燜욊퐞".toCharArray(), 2533L, -173901750);
      gu[(int)9L] = uB(
         "閈⎱ꦂ\ue244媩䞽\ue395ฯ䷱㟘騆\ue15b\ud93e\ued3d溂°쒱佚櫗﹝봑鷩늀ଲ֝虓롚雫틲\uf8fc\ud847뱚䈆巑Ⰺ્\ue80a峕䯋㈆ᦘ\udb18✏Ï李ﰏꠊ務툕甃툒筓氌逑Ꮮ᭔\ud857ﳗ悜躟\ud88c殜肖\uda13噅㈕ḹ뜧䵂".toCharArray(),
         94089L,
         -491414910
      );
   }
}
