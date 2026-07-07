import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.meteor.MouseClickEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BlockListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.input.KeyAction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class PhantomHand extends Module {
   private final SettingGroup pw = this.settings.getDefaultGroup();
   private final Setting<List<Block>> hJ = this.pw
      .add(((Builder)((Builder)new Builder().name("blocks")).description("Blocks to mine or interact with through walls.")).build());
   private final Set<BlockPos> tD = new ObjectOpenHashSet();
   private BlockPos ki = null;
   private boolean sg = false;
   private boolean cF = false;
   private static String[] uH = new String[(int)4L];

   public PhantomHand() {
      super(StudentAddon3.Df, "Phantom-Hand", "Mines or interacts with selected blocks through walls.");
   }

   public void onDeactivate() {
      if (this.ki != null) {
         this.mc.interactionManager.cancelBlockBreaking();
      }

      this.ki = null;
      this.sg = false;
      this.cF = false;
   }

   @EventHandler
   private void pC(MouseClickEvent event) {
      if (this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null) {
         boolean b = this.mc.options.attackKey.matchesMouse(a.click);
         boolean c = this.mc.options.useKey.matchesMouse(a.click);
         if (b || c) {
            if (this.mc.currentScreen == null) {
               if (b && this.mc.player.method_5715() && this.pG() != null) {
                  this.sg = (boolean)(a.action != KeyAction.Release ? (int)1L : (int)0L);
                  if (!this.sg) {
                     this.mc.interactionManager.cancelBlockBreaking();
                     this.ki = null;
                  }

                  a.cancel();
               }

               if (c && a.action == KeyAction.Press) {
                  if (this.pG() != null) {
                     this.cF = (boolean)((int)1L);
                     this.pF();
                     a.cancel();
                  } else {
                     this.cF = false;
                  }
               } else if (c && a.action == KeyAction.Release) {
                  this.cF = false;
               }
            }
         }
      }
   }

   @EventHandler
   private void pD(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null) {
         if (this.sg && this.mc.player.method_5715()) {
            this.pE();
         } else if (this.sg && !this.mc.player.method_5715()) {
            this.sg = false;
            this.mc.interactionManager.cancelBlockBreaking();
            this.ki = null;
         }
      }
   }

   private void pE() {
      if (this.ki != null) {
         BlockState b = this.mc.world.method_8320(this.ki);
         if (!b.method_26215() && ((List)this.hJ.get()).contains(b.method_26204())) {
            Direction a = this.pH(this.ki);
            this.mc.interactionManager.updateBlockBreakingProgress(this.ki, a);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            return;
         }

         this.mc.interactionManager.cancelBlockBreaking();
         this.ki = null;
      }

      BlockPos c = this.pG();
      if (c != null) {
         this.ki = c;
         Direction d = this.pH(this.ki);
         this.mc.interactionManager.attackBlock(this.ki, d);
         this.mc.interactionManager.updateBlockBreakingProgress(this.ki, d);
         this.mc.player.method_6104(Hand.MAIN_HAND);
      }
   }

   private void pF() {
      BlockPos a = this.pG();
      if (a != null) {
         BlockState b = this.mc.world.method_8320(a);
         if (((List)this.hJ.get()).contains(b.method_26204())) {
            Direction c = this.pH(a);
            this.mc
               .interactionManager
               .interactBlock(
                  this.mc.player,
                  Hand.MAIN_HAND,
                  new BlockHitResult(new Vec3d(a.method_10263() + 0.5, a.method_10264() + 0.5, a.method_10260() + 0.5), c, a, true)
               );
         }
      }
   }

   private BlockPos pG() {
      Vec3d d = new Vec3d(0.0, 0.0, 0.1)
         .rotateX(-((float)Math.toRadians(this.mc.player.method_36455())))
         .rotateY(-((float)Math.toRadians(this.mc.player.method_36454())));
      this.tD.clear();

      for (int c = 1; c < this.mc.player.method_55754() * 10.0; c++) {
         BlockPos a = BlockPos.ofFloored(this.mc.player.method_5836(this.mc.getRenderTickCounter().getTickProgress((boolean)((int)1L))).add(d.multiply(c)));
         if (!this.tD.contains(a)) {
            this.tD.add(a);
            BlockState b = this.mc.world.method_8320(a);
            if (!b.method_26215() && ((List)this.hJ.get()).contains(b.method_26204())) {
               return a;
            }
         }
      }

      return null;
   }

   private Direction pH(BlockPos pos) {
      Vec3d b = this.mc.player.method_5836(this.mc.getRenderTickCounter().getTickProgress(true));
      Vec3d c = new Vec3d(a.method_10263() + 0.5, a.method_10264() + 0.5, a.method_10260() + 0.5);
      Vec3d d = b.subtract(c);
      double e = Math.abs(d.x);
      double f = Math.abs(d.y);
      double g = Math.abs(d.z);
      if (e > f && e > g) {
         return d.x > 0.0 ? Direction.EAST : Direction.WEST;
      } else if (f > e && f > g) {
         return d.y > 0.0 ? Direction.UP : Direction.DOWN;
      } else {
         return d.z > 0.0 ? Direction.SOUTH : Direction.NORTH;
      }
   }

   static {
      pJ();
   }

   private static String pI(char[] var0, long var1, int var3) {
      int var4 = 1476447677 ^ var3;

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

   private static void pJ() {
      uH[0] = pI("观Ήᖫ꺭팚쮲頛\udf42샂㐼句\u18ff".toCharArray(), 70637L, 425267698);
      uH[(int)1L] = pI("\ud8ee읥\u0ee1㯤爆㩔".toCharArray(), 81478L, (int)-2054524195L);
      uH[(int)2L] = pI("郈뢣ዅ쇘ꊝ\uf80e㡆㈃\uf047⠟讧\udf52폒瘨䅎\uf2b0⌈ꐻ\uee12礵\ue10aẘ豄鴞뎽赋㡿珬ݗ\uf82b㽷\u1a9fἘ朅\udb8d䅔\uf35b᧒梏生혟從폃쐇衍đ".toCharArray(), 645L, 1037363930);
      uH[3] = pI(
         "ලീ\u0bc4辒둧㓍뿩㠥\u2458㵰闔砏큩瓯㺟鍜⡤\ue942ꤖ琬ご㈩ﹾ\u1b7f\ue70e楺沲᪾⌟짉䖻\u18fb\u0ec5嗋熒ⵀ\uf61f丞㢍ጏ䅙踓\uf11c\uf014㛘㵈外ᇟ힂䋖닞\uab17எ⒑".toCharArray(), 14746L, -1591750106
      );
   }
}
