import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

class CocoaFarm {
   final BlockPos dc;
   final Direction oi;

   CocoaFarm(BlockPos logPos, Direction face) {
      this.dc = a;
      this.oi = b;
   }

   BlockPos hY() {
      return this.dc.offset(this.oi);
   }
}
