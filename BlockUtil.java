import java.util.Objects;
import java.util.stream.Stream;
import meteordevelopment.meteorclient.MeteorClient;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public final class BlockUtil {
   private static String[] Bm = new String[(int)1L];

   public static Stream<WorldChunk> xo() {
      int a = Math.max((int)2L, MeteorClient.mc.options.getClampedViewDistance()) + (int)3L;
      int b = a * (int)2L + 1;
      ChunkPos c = MeteorClient.mc.player.method_31476();
      ChunkPos d = new ChunkPos(c.x - a, c.z - a);
      ChunkPos e = new ChunkPos(c.x + a, c.z + a);
      return Stream.<ChunkPos>iterate(d, cx -> {
            int dx = cx.x;
            int ex = cx.z;
            if (++dx > e.x) {
               dx = d.x;
               ex++;
            }

            if (ex > e.z) {
               throw new IllegalStateException("Stream limit didn't work.");
            } else {
               return new ChunkPos(dx, ex);
            }
         })
         .limit((long)b * b)
         .filter(ax -> MeteorClient.mc.world.method_8393(ax.x, ax.z))
         .map(ax -> MeteorClient.mc.world.method_8497(ax.x, ax.z))
         .filter(Objects::nonNull);
   }

   public static boolean xp(BlockPos blockPos, Block block) {
      return (boolean)(MeteorClient.mc.world.method_8320(a).method_26204() == b ? (int)1L : false);
   }

   public static boolean xq(BlockPos blockPos) {
      return (boolean)(xp(a, Blocks.RESPAWN_ANCHOR) && MeteorClient.mc.world.method_8320(a).method_11654(RespawnAnchorBlock.CHARGES) != 0 ? (int)1L : (int)0L);
   }

   public static boolean xr(BlockPos blockPos) {
      return (boolean)(xp(a, Blocks.RESPAWN_ANCHOR) && MeteorClient.mc.world.method_8320(a).method_11654(RespawnAnchorBlock.CHARGES) == 0 ? (int)1L : (int)0L);
   }

   public static void xs(BlockHitResult blockHitResult, boolean shouldSwingHand) {
      ActionResult c = MeteorClient.mc.interactionManager.interactBlock(MeteorClient.mc.player, Hand.MAIN_HAND, a);
      if (c.isAccepted() && b) {
         MeteorClient.mc.player.method_6104(Hand.MAIN_HAND);
      }
   }

   static {
      xx();
   }

   private static String xw(char[] var0, long var1, int var3) {
      int var4 = (int)88055930L ^ var3;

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

   private static void xx() {
      Bm[0] = xw("呣뜅ﻐ簖サ㻺蹮褛\ude92\ue052諣㖻\ud92c䡛ᰇ踻ㇵ샰⛊眳伣\u0af8쩌拜蘵".toCharArray(), 58724L, (int)831878608L);
   }
}
