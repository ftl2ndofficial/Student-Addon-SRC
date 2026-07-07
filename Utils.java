import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3d;

public final class Utils {
   private static String[] pi = new String[2];

   public static Color b(int alpha, int offset) {
      return new Color((int)255L, 255, (int)255L, a);
   }

   public static File c() throws URISyntaxException {
      return new File(Utils.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath());
   }

   public static void d(String urlString, File targetFile) {
      try {
         URL e = new URL(h);
         HttpURLConnection f = (HttpURLConnection)e.openConnection();
         f.setRequestMethod("GET");
         f.setConnectTimeout(5000);
         f.setReadTimeout((int)10000L);

         try (
            InputStream d = f.getInputStream();
            FileOutputStream c = new FileOutputStream(i);
         ) {
            byte[] a = new byte[1024];

            int b;
            while ((b = d.read(a)) != -1) {
               c.write(a, (int)0L, b);
            }

            c.flush();
         }

         f.disconnect();
      } catch (Exception g) {
         System.err.println(g.getMessage() + "");
         g.printStackTrace();
      }
   }

   public static void e(Vector3d destination, Vec3d source) {
      a.x = b.x;
      a.y = b.y;
      a.z = b.z;
   }

   public static void f(Vector3d destination, Vector3d source) {
      a.x = b.x;
      a.y = b.y;
      a.z = b.z;
   }

   public static Vector3d g(Vec3d vec3d) {
      return new Vector3d(a.x, a.y, a.z);
   }

   public static Vec3d h(Vector3d vector3d) {
      return new Vec3d(a.x, a.y, a.z);
   }

   public static double i(double start, double end, double progress) {
      return a + (b - a) * c;
   }

   public static Vector3d j(Vector3d start, Vector3d end, double progress) {
      return new Vector3d(i(a.x, b.x, c), i(a.y, b.y, c), i(a.z, b.z, c));
   }

   public static double k(double value, double min, double max) {
      return Math.max(b, Math.min(c, a));
   }

   public static float l(float value, float min, float max) {
      return Math.max(b, Math.min(c, a));
   }

   public static int m(int value, int min, int max) {
      return Math.max(b, Math.min(c, a));
   }

   private static CallSite n(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"Error downloading file: "};
   }

   static {
      p();
   }

   private static String o(char[] var0, long var1, int var3) {
      int var4 = (int)-1782903639L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void p() {
      pi[(int)0L] = o("叇ሀᒲ".toCharArray(), 41910L, -867597188);
      pi[(int)1L] = o("旉艕钤녔풗ﮗ㼺ἐ貯鉕⊲爐\u0fed䔻皇ᄁ伲\u05f7藜ﲲⳘ唺⍬䯗".toCharArray(), 31146L, (int)536148387L);
   }
}
