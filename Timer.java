public class Timer {
   private long nz;

   public Timer() {
      this.xS();
   }

   public boolean xN(double s) {
      return (boolean)(this.xT(System.nanoTime() - this.nz) >= (long)(a * 1000.0) ? (int)1L : (int)0L);
   }

   public boolean xO(long ms) {
      return this.xT(System.nanoTime() - this.nz) >= a;
   }

   public boolean xP(long ms) {
      boolean b = (boolean)(this.xT(System.nanoTime() - this.nz) >= a ? (int)1L : (int)0L);
      if (b != 0) {
         this.xS();
      }

      return b;
   }

   public void xQ(long ms) {
      this.nz = System.nanoTime() - a * 1000000L;
   }

   public long xR() {
      return this.xT(System.nanoTime() - this.nz);
   }

   public void xS() {
      this.nz = System.nanoTime();
   }

   public long xT(long time) {
      return a / 1000000L;
   }

   public long xU() {
      return this.xT(System.nanoTime() - this.nz);
   }
}
