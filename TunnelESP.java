import net.minecraft.util.math.Box;

record TunnelESP(Box box, TunnelESP1 type) {
   private final Box vx;
   private final TunnelESP1 oa;

   private TunnelESP(Box box, TunnelESP1 type) {
      this.vx = box;
      this.oa = type;
   }

   public Box wD() {
      return this.vx;
   }

   public TunnelESP1 wE() {
      return this.oa;
   }
}
