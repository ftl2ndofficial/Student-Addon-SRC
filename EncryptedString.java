import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.CharBuffer;
import java.security.SecureRandom;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;

public class EncryptedString implements AutoCloseable, CharSequence {
   private final char[] fq;
   private final char[] kN;
   private final int aV;
   private static final SecureRandom hd = new SecureRandom();
   private boolean kq = (boolean)((int)0L);
   private static String[] uM = new String[10];

   public EncryptedString(String string) {
      if (a == null) {
         throw new IllegalArgumentException("Input string cannot be null");
      }

      this.aV = a.length();
      this.fq = xA(Math.min(this.aV, 128));
      this.kN = new char[this.aV];
      a.getChars(0, this.aV, this.kN, (int)0L);
      xB(this.kN, this.fq, (int)0L, this.aV);
   }

   public EncryptedString(char[] original, char[] original2) {
      if (a == null || b == null) {
         throw new IllegalArgumentException("Neither encrypted value nor key can be null");
      }

      if (b.length == 0) {
         throw new IllegalArgumentException("Encryption key cannot be empty");
      }

      this.aV = a.length;
      this.kN = Arrays.copyOf(a, a.length);
      this.fq = Arrays.copyOf(b, b.length);
   }

   public static EncryptedString xy(String s) {
      return new EncryptedString(a);
   }

   public static EncryptedString xz(String s, String s2) {
      if (a != null && b != null) {
         return new EncryptedString(a.toCharArray(), b.toCharArray());
      } else {
         throw new IllegalArgumentException("Neither encrypted data nor key can be null");
      }
   }

   private static char[] xA(int n) {
      char[] c = new char[b];

      for (int a = (int)0L; a < b; a++) {
         c[a] = (char)hd.nextInt(65536);
      }

      return c;
   }

   private static void xB(char[] array, char[] array2, int n, int n2) {
      for (int b = (int)0L; b < f; b++) {
         int a = e + b;
         c[a] ^= d[b % d.length];
      }
   }

   @Override
   public int length() {
      this.xE();
      return this.aV;
   }

   @Override
   public char charAt(int n) {
      this.xE();
      if (a >= 0 && a < this.aV) {
         return (char)(this.kN[a] ^ this.fq[a % this.fq.length]);
      } else {
         throw new IndexOutOfBoundsException("" + a + this.aV);
      }
   }

   @NotNull
   @Override
   public CharSequence subSequence(int n, int n2) {
      this.xE();
      if (b >= 0 && c <= this.aV && b <= c) {
         int d = c - b;
         char[] e = new char[d];
         System.arraycopy(this.kN, b, e, (int)0L, d);
         char[] f = new char[d];

         for (int a = (int)0L; a < d; a++) {
            f[a] = this.fq[(b + a) % this.fq.length];
         }

         xB(e, this.fq, 0, d);
         xB(e, f, 0, d);
         return new EncryptedString(e, f);
      } else {
         throw new IndexOutOfBoundsException("" + b + c + this.aV);
      }
   }

   @NotNull
   @Override
   public String toString() {
      this.xE();
      char[] b = new char[this.aV];

      for (int a = (int)0L; a < this.aV; a++) {
         b[a] = this.charAt(a);
      }

      String c = new String(b);
      Arrays.fill(b, (char)((int)0L));
      return c;
   }

   @NotNull
   public String xC() {
      this.xE();
      return this.toString();
   }

   public CharBuffer xD() {
      this.xE();
      CharBuffer b = CharBuffer.allocate(this.aV);

      for (int a = 0; a < this.aV; a++) {
         b.put(a, this.charAt(a));
      }

      b.flip();
      return b.asReadOnlyBuffer();
   }

   @Override
   public void close() {
      if (!this.kq) {
         Arrays.fill(this.kN, '\u0000');
         Arrays.fill(this.fq, (char)((int)0L));
         this.kq = true;
      }
   }

   private void xE() {
      if (this.kq) {
         throw new IllegalStateException("This EncryptedString has been closed and cannot be used");
      }
   }

   @Override
   public boolean equals(Object o) {
      this.xE();
      if (this == b) {
         return true;
      }

      if (!(b instanceof CharSequence)) {
         return (boolean)((int)0L);
      }

      if (this.aV != ((CharSequence)b).length()) {
         return false;
      }

      for (int a = (int)0L; a < this.aV; a++) {
         if (this.charAt(a) != ((CharSequence)b).charAt(a)) {
            return (boolean)((int)0L);
         }
      }

      return true;
   }

   @Override
   public int hashCode() {
      this.xE();
      int b = (int)0L;

      for (int a = (int)0L; a < this.aV; a++) {
         b = (int)31L * b + this.charAt(a);
      }

      return b;
   }

   static {
      xI();
   }

   private static CallSite xF(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"Index: ", ", Length: "};
   }

   private static CallSite xG(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)3L];
      var10004[0] = "Invalid subsequence range: ";
      var10004[1] = " to ";
      var10004[(int)2L] = " (length: ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static String xH(char[] var0, long var1, int var3) {
      int var4 = 1868739716 ^ var3;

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

   private static void xI() {
      uM[0] = xH("䚥့혬靶ῲ粜⨂ㅧ줯쾺\uec98猜襹똌壻㬚원达ྲྀꉻ斬\uf414鍑成\uf8dfᐧ뱛".toCharArray(), 6665L, (int)992028634L);
      uM[1] = xH("\uaa3e㋅턙ﺯ".toCharArray(), 11294L, 1229010234);
      uM[(int)2L] = xH("慀쾁罎鷎⊢\ueb7a邪ᯯ려汯".toCharArray(), 24959L, (int)1848181672L);
      uM[(int)3L] = xH("ﭛ酛虬ꯑ䞥륗\ua4cb櫶\u0bd1㛃囎ꊰ컛\ue304\ud8ffꗼ_す\ud934킔䧊眵ᒴ䳒➾\udc9e퇗鵏ᴈ獤".toCharArray(), 90437L, (int)-980228497L);
      uM[4] = xH("㬣䫈Ӄ묧쫥\ue4b8蟴쭧鉘䖇鏽쩽ꨥʭ哊䴊죔ࢻ쯀社Ⴐﴂⲻ⣗\ue896퀒엨ꎛ㏶᷸蛧恟ো턞캐慏\udc06꼚ถ蝙뜈㹅︖".toCharArray(), 59322L, -1782693293);
      uM[(int)5L] = xH("鴹☣꺢\ude36簪\udb0f窍棋⾎\ue7b4薅ᒼ䘬郞귟왁钸ᰐࠎ䤻ꂶ뙰끷筹嘭䚵礲".toCharArray(), 61235L, 939014466);
      uM[(int)6L] = xH(
         "퐅轗\ufe53\uef80㘤䧒䘐ꈴⶉ\uf270䕞巏遹讙穽慛폩衸\ufff0㙼\uf5f4\ud95d\u18f7\u242c㛻龟蝟慞Ͳ疽쉝㓳⌔᥆퐋\ue78bྗꋔ蚀ﺃ\ue45b䩚ट쵅镑ዒ䳊茟㱒톘\ued5a獆㴇凐炒".toCharArray(), 57284L, (int)13726993L
      );
      uM[(int)7L] = xH("\uef82삇\ue8bf刺쌪Ꞻ踫ࠗ嚤\uf30d".toCharArray(), 30785L, (int)-234710787L);
      uM[8] = xH("눫䔭㞊鎖張﨏ᧆ".toCharArray(), 79802L, (int)1720348446L);
      uM[(int)9L] = xH("親ﻔ숛䧣且쟲པ쓟쿻䉓\ue879쉽\ude47톝\uf08a哪䯰떝\ud8bb뻞᪠셶쉶孱\ue1b7㹉鄻釰祙㟦調応ん胃홂詙颛촇\uf2c9࿊چ묃".toCharArray(), 23071L, 1284601055);
   }
}
