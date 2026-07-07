enum SpawnerDropper {
   DA,
   o,
   Av,
   tc,
   AM,
   qa,
   p,
   eH,
   da;

   private static String[] tp = new String[9];

   static {
      rH();
   }

   private static String rG(char[] var0, long var1, int var3) {
      int var4 = (int)-1362085303L ^ var3;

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

   private static void rH() {
      tp[0] = rG("ᯝ땑验濛般\ud96e虉텀".toCharArray(), 72307L, (int)-239654341L);
      tp[(int)1L] = rG("痳랾挧᧙鍻Ό呠\uf8b0".toCharArray(), 75334L, (int)2102389210L);
      tp[(int)2L] = rG("璘夲홑㰷痀榧錓㰈\ue25a㕲\udeaa邎쌛莶䐁釱".toCharArray(), 54316L, (int)1410279431L);
      tp[(int)3L] = rG("왿峊⤎ꏺ⬚얱㔹罝䷴ḿ\uf76b렯鸩".toCharArray(), 33444L, (int)-1157351142L);
      tp[(int)4L] = rG("裝\ud80d롟遝綥\ue67b⿑".toCharArray(), 99813L, (int)280327450L);
      tp[(int)5L] = rG("У᠔Ꜥ᭾㟘篨".toCharArray(), 63035L, 1155353690);
      tp[6] = rG("◃벑뜑롰眕⻁䎙浐嫏쩼\uec73".toCharArray(), 31254L, (int)-1169887132L);
      tp[(int)7L] = rG("\u20c7嚸俛诣鄝\ueb09䘙䤸犏幖ꀭ鋃覺".toCharArray(), 50960L, 1400881768);
      tp[(int)8L] = rG("獎\uf3be댪\uf0f6\udaa8ꥫ㷸륍륳\ue989脪㶟ջ狰\ue55c୲ٟ\uf490\ud9cfﮗ".toCharArray(), 8271L, 1263210683);
   }
}
