import java.util.HashMap;
import java.util.Map;
import meteordevelopment.meteorclient.utils.render.color.Color;

class RegionMap {
   private static final int kr = 9;
   private static final double es = 50000.0;
   private static final double aO = 225000.0;
   private final Map<Integer, RegionMap1> pG = new HashMap<>();
   private final String[] tV;
   private final Color[] iY;
   private static String[] Fj = new String[(int)7L];

   public RegionMap() {
      String[] var10001 = new String[6];
      var10001[(int)0L] = "EU Central";
      var10001[(int)1L] = "EU West";
      var10001[(int)2L] = "NA East";
      var10001[3] = "NA West";
      var10001[4] = "Asia";
      var10001[(int)5L] = "Oceania";
      this.tV = var10001;
      Color[] var3 = new Color[6];
      var3[(int)0L] = new Color(159, 206, 99, (int)255L);
      var3[(int)1L] = new Color((int)0L, (int)166L, (int)99L, (int)255L);
      var3[(int)2L] = new Color((int)79L, (int)173L, 234, (int)255L);
      var3[(int)3L] = new Color((int)47L, 110, (int)186L, 255);
      var3[4] = new Color(245, (int)194L, (int)66L, (int)255L);
      var3[5] = new Color((int)252L, 136, (int)3L, 255);
      this.iY = var3;
      int[][] var10000 = new int[(int)81L][];
      int[] var10003 = new int[]{82, 0};
      var10003[(int)1L] = 5;
      var10000[0] = var10003;
      int var10002 = (int)1L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 100;
      var10003[(int)1L] = 3;
      var10000[var10002] = var10003;
      var10000[(int)2L] = new int[]{(int)101L, 3};
      var10003 = new int[]{102, 0};
      var10003[(int)1L] = (int)3L;
      var10000[3] = var10003;
      var10003 = new int[2];
      var10003[(int)0L] = (int)103L;
      var10003[1] = 2;
      var10000[4] = var10003;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 104;
      var10003[1] = (int)2L;
      var10000[5] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = (int)105L;
      var10003[1] = 2;
      var10000[6] = var10003;
      var10002 = (int)7L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 106;
      var10003[1] = (int)2L;
      var10000[var10002] = var10003;
      var10002 = (int)8L;
      var10003 = new int[2];
      var10003[(int)0L] = (int)91L;
      var10003[1] = 2;
      var10000[var10002] = var10003;
      var10002 = (int)9L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 83;
      var10003[(int)1L] = (int)5L;
      var10000[var10002] = var10003;
      var10002 = (int)10L;
      var10003 = new int[2];
      var10003[(int)0L] = 44;
      var10003[(int)1L] = 3;
      var10000[var10002] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = (int)75L;
      var10003[1] = (int)3L;
      var10000[11] = var10003;
      var10002 = (int)12L;
      var10003 = new int[]{42, 0};
      var10003[(int)1L] = (int)3L;
      var10000[var10002] = var10003;
      var10000[13] = new int[]{(int)41L, 2};
      var10002 = (int)14L;
      var10003 = new int[2];
      var10003[(int)0L] = 40;
      var10003[(int)1L] = (int)2L;
      var10000[var10002] = var10003;
      var10002 = (int)15L;
      var10003 = new int[]{39, 0};
      var10003[(int)1L] = 2;
      var10000[var10002] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = (int)38L;
      var10003[(int)1L] = (int)2L;
      var10000[16] = var10003;
      var10000[(int)17L] = new int[]{(int)92L, 2};
      var10003 = new int[(int)2L];
      var10003[0] = (int)84L;
      var10003[1] = (int)5L;
      var10000[18] = var10003;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 45;
      var10003[1] = (int)3L;
      var10000[19] = var10003;
      var10002 = (int)20L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)14L;
      var10003[1] = 3;
      var10000[var10002] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = 13;
      var10003[1] = (int)3L;
      var10000[21] = var10003;
      var10002 = (int)22L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 12;
      var10003[1] = (int)2L;
      var10000[var10002] = var10003;
      var10000[23] = new int[]{(int)11L, 2};
      var10003 = new int[2];
      var10003[(int)0L] = 10;
      var10003[1] = 2;
      var10000[24] = var10003;
      var10002 = (int)25L;
      var10003 = new int[2];
      var10003[(int)0L] = (int)37L;
      var10003[1] = 2;
      var10000[var10002] = var10003;
      var10002 = (int)26L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)93L;
      var10003[1] = (int)2L;
      var10000[var10002] = var10003;
      var10002 = (int)27L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 85;
      var10003[1] = 5;
      var10000[var10002] = var10003;
      var10000[28] = new int[]{(int)46L, 5};
      var10003 = new int[2];
      var10003[(int)0L] = (int)74L;
      var10003[1] = (int)5L;
      var10000[29] = var10003;
      var10002 = (int)30L;
      var10003 = new int[2];
      var10003[(int)0L] = (int)3L;
      var10003[(int)1L] = (int)3L;
      var10000[var10002] = var10003;
      var10003 = new int[]{2, 0};
      var10003[(int)1L] = (int)2L;
      var10000[31] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = 1;
      var10003[1] = (int)2L;
      var10000[32] = var10003;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)25L;
      var10003[1] = 2;
      var10000[33] = var10003;
      var10002 = (int)34L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)36L;
      var10003[1] = 2;
      var10000[var10002] = var10003;
      var10002 = (int)35L;
      var10003 = new int[]{(int)94L, 0};
      var10003[(int)1L] = (int)2L;
      var10000[var10002] = var10003;
      var10002 = (int)36L;
      var10003 = new int[]{(int)86L, 0};
      var10003[(int)1L] = 4;
      var10000[var10002] = var10003;
      var10002 = (int)37L;
      var10003 = new int[(int)2L];
      var10003[0] = 47;
      var10003[(int)1L] = 4;
      var10000[var10002] = var10003;
      var10002 = (int)38L;
      var10003 = new int[2];
      var10003[(int)0L] = (int)72L;
      var10003[(int)1L] = (int)4L;
      var10000[var10002] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = 71;
      var10003[(int)1L] = (int)4L;
      var10000[39] = var10003;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)5L;
      var10003[1] = (int)2L;
      var10000[40] = var10003;
      var10000[(int)41L] = new int[]{(int)4L, 2};
      var10002 = (int)42L;
      var10003 = new int[(int)2L];
      var10003[0] = 24;
      var10003[1] = (int)2L;
      var10000[var10002] = var10003;
      var10002 = (int)43L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 35;
      var10003[1] = 2;
      var10000[var10002] = var10003;
      var10002 = (int)44L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)95L;
      var10003[1] = (int)2L;
      var10000[var10002] = var10003;
      var10000[45] = new int[]{(int)87L, 4};
      var10003 = new int[2];
      var10003[(int)0L] = 51;
      var10003[1] = 1;
      var10000[46] = var10003;
      var10002 = (int)47L;
      var10003 = new int[2];
      var10003[(int)0L] = 17;
      var10003[(int)1L] = (int)1L;
      var10000[var10002] = var10003;
      var10002 = (int)48L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)9L;
      var10003[1] = (int)0L;
      var10000[var10002] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = 8;
      var10003[(int)1L] = 0;
      var10000[49] = var10003;
      var10002 = (int)50L;
      var10003 = new int[(int)2L];
      var10003[0] = (int)7L;
      var10003[(int)1L] = 0;
      var10000[var10002] = var10003;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 23;
      var10003[(int)1L] = 0;
      var10000[51] = var10003;
      var10003 = new int[]{34, 0};
      var10003[(int)1L] = (int)0L;
      var10000[52] = var10003;
      var10002 = (int)53L;
      var10003 = new int[2];
      var10003[(int)0L] = 96;
      var10003[1] = 2;
      var10000[var10002] = var10003;
      var10002 = (int)54L;
      var10003 = new int[]{(int)88L, 0};
      var10003[(int)1L] = 4;
      var10000[var10002] = var10003;
      var10002 = (int)55L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)54L;
      var10003[(int)1L] = (int)1L;
      var10000[var10002] = var10003;
      var10002 = (int)56L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)18L;
      var10003[1] = 1;
      var10000[var10002] = var10003;
      var10002 = (int)57L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 61;
      var10003[1] = 0;
      var10000[var10002] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = 62;
      var10003[(int)1L] = 0;
      var10000[58] = var10003;
      var10003 = new int[2];
      var10003[(int)0L] = 21;
      var10003[(int)1L] = 0;
      var10000[59] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = 22;
      var10003[(int)1L] = 0;
      var10000[60] = var10003;
      var10003 = new int[]{(int)33L, 0};
      var10003[(int)1L] = (int)0L;
      var10000[61] = var10003;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 97;
      var10003[(int)1L] = 0;
      var10000[62] = var10003;
      var10002 = (int)63L;
      var10003 = new int[2];
      var10003[(int)0L] = 89;
      var10003[(int)1L] = (int)0L;
      var10000[var10002] = var10003;
      var10002 = (int)64L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 26;
      var10003[1] = 1;
      var10000[var10002] = var10003;
      var10002 = (int)65L;
      var10003 = new int[2];
      var10003[(int)0L] = 27;
      var10003[1] = (int)0L;
      var10000[var10002] = var10003;
      var10000[66] = new int[]{(int)28L, (int)0L};
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 29;
      var10003[(int)1L] = 0;
      var10000[67] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = (int)30L;
      var10003[(int)1L] = 0;
      var10000[68] = var10003;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)59L;
      var10003[(int)1L] = (int)0L;
      var10000[69] = var10003;
      var10003 = new int[]{32, 0};
      var10003[(int)1L] = 0;
      var10000[70] = var10003;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = 98;
      var10003[(int)1L] = (int)0L;
      var10000[71] = var10003;
      var10002 = (int)72L;
      var10003 = new int[]{(int)90L, 0};
      var10003[(int)1L] = 0;
      var10000[var10002] = var10003;
      var10002 = (int)73L;
      var10003 = new int[(int)2L];
      var10003[(int)0L] = (int)107L;
      var10003[(int)1L] = 1;
      var10000[var10002] = var10003;
      var10002 = (int)74L;
      var10003 = new int[2];
      var10003[(int)0L] = 108;
      var10003[(int)1L] = 1;
      var10000[var10002] = var10003;
      var10002 = (int)75L;
      var10003 = new int[2];
      var10003[(int)0L] = 109;
      var10003[(int)1L] = (int)1L;
      var10000[var10002] = var10003;
      var10003 = new int[2];
      var10003[(int)0L] = (int)110L;
      var10003[(int)1L] = (int)1L;
      var10000[76] = var10003;
      var10003 = new int[(int)2L];
      var10003[0] = (int)111L;
      var10003[(int)1L] = (int)1L;
      var10000[77] = var10003;
      var10002 = (int)78L;
      var10003 = new int[(int)2L];
      var10003[0] = 112;
      var10003[1] = 1;
      var10000[var10002] = var10003;
      var10002 = (int)79L;
      var10003 = new int[(int)2L];
      var10003[0] = (int)113L;
      var10003[(int)1L] = (int)1L;
      var10000[var10002] = var10003;
      var10003 = new int[2];
      var10003[(int)0L] = 99;
      var10003[1] = 0;
      var10000[80] = var10003;
      int[][] b = var10000;

      for (int a = (int)0L; a < b.length; a++) {
         this.pG.put(a, new RegionMap1(b[a][0], b[a][1]));
      }
   }

   public RegionMap1 qg(int idx) {
      return this.pG.get(a);
   }

   public int qh() {
      return (int)9L;
   }

   public Color qi(int type) {
      return this.iY[a];
   }

   public String[] qj() {
      return this.tV;
   }

   public Color[] qk() {
      return this.iY;
   }

   public int ql(double x, double z) {
      int[] c = this.qn(a, b);
      return c[(int)0L] >= 0 && c[(int)0L] < (int)9L && c[(int)1L] >= 0 && c[1] < (int)9L ? this.pG.get(c[1] * (int)9L + c[(int)0L]).eZ : (int)-1L;
   }

   public String qm(double x, double z) {
      int[] c = this.qn(a, b);
      return c[0] >= 0 && c[0] < (int)9L && c[1] >= 0 && c[(int)1L] < 9 ? this.tV[this.pG.get(c[(int)1L] * (int)9L + c[0]).if] : "Unknown";
   }

   public int[] qn(double x, double z) {
      int[] var10000 = new int[(int)2L];
      var10000[0] = (int)((a + 225000.0) / 50000.0);
      var10000[(int)1L] = (int)((b + 225000.0) / 50000.0);
      return var10000;
   }

   public double[] qo(double x, double z) {
      double[] var10000 = new double[(int)2L];
      var10000[0] = (a + 225000.0) % 50000.0 / 50000.0;
      var10000[(int)1L] = (b + 225000.0) % 50000.0 / 50000.0;
      return var10000;
   }

   static {
      qq();
   }

   private static String qp(char[] var0, long var1, int var3) {
      int var4 = (int)771579901L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void qq() {
      Fj[0] = qp("矲䝀痢ᘆ㉷憾혋".toCharArray(), 44623L, 633058132);
      Fj[1] = qp("崁螾뻺瀜ᠡ鍶秺".toCharArray(), 29072L, (int)-1070107794L);
      Fj[2] = qp("꣭퇴ﲖ뤬⊈铻顪氝䵘暱".toCharArray(), 39950L, (int)-198051854L);
      Fj[3] = qp("䖑솢迾殮".toCharArray(), 86079L, -453995024);
      Fj[4] = qp("ꀾ\udb76ꁖ\u0f70\ueae0䦆K".toCharArray(), 38994L, -806002459);
      Fj[(int)5L] = qp("搯\ud9ea湏ْᙒ۴楇".toCharArray(), 26574L, -1732161672);
      Fj[(int)6L] = qp("ᆝ낷鿍\uf40d\ue803氂成".toCharArray(), 74922L, (int)859484651L);
   }
}
