import net.minecraft.entity.EntityType;
import net.minecraft.util.math.BlockPos;

public record SpawnerESP1(BlockPos pos, String mobLabel, double distanceBlocks, EntityType<?> spawnedType, boolean isSMP) {
   private final BlockPos vz;
   private final String kj;
   private final double fN;
   private final EntityType<?> oz;
   private final boolean cx;

   public SpawnerESP1(BlockPos pos, String mobLabel, double distanceBlocks, EntityType<?> spawnedType, boolean isSMP) {
      this.vz = pos;
      this.kj = mobLabel;
      this.fN = distanceBlocks;
      this.oz = spawnedType;
      this.cx = isSMP;
   }

   public BlockPos rZ() {
      return this.vz;
   }

   public String sa() {
      return this.kj;
   }

   public double sb() {
      return this.fN;
   }

   public EntityType<?> sc() {
      return this.oz;
   }

   public boolean sd() {
      return this.cx;
   }
}
