public enum ShopBuyer4 {
   bA,
   vR,
   kf,
   e,
   Bp,
   sH,
   ES,
   we,
   aj;

   private static String[] dM = new String[(int)9L];

   static {
      rj();
   }

   private static String ri(char[] var0, long var1, int var3) {
      int var4 = 1911249096 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void rj() {
      dM[(int)0L] = ri("ﴤﶥ\uf725窨鱜ꜳ뿁\ude19溉䘰堚\u31ee溿鎹".toCharArray(), 23724L, -1115952601);
      dM[(int)1L] = ri("塝奥ꨛ\uf568᭐\uebaa鮢筒ﳉ۟".toCharArray(), 32470L, -101293914);
      dM[(int)2L] = ri("ぞ塛꼫阝꛳䧂궅뙈鈸".toCharArray(), 99515L, 1482592883);
      dM[(int)3L] = ri("ْۤ煋ꦃણ寧\udcc9ᖨ̫ﲏ姾".toCharArray(), 85429L, -1093548430);
      dM[(int)4L] = ri("Ẑ\uf521\uf873糮ꭃ猲뜹\ue1b0鍺嚺\udbd7⭛礵䩌晠".toCharArray(), 6578L, (int)-1211171703L);
      dM[5] = ri("柪ꢤ覓汽釨ꊇ".toCharArray(), 13548L, (int)-73707937L);
      dM[(int)6L] = ri("ꬍ䛀瞅⺖騭秺䅭ꌋ⍅೪\uf425".toCharArray(), 11143L, (int)1847034468L);
      dM[7] = ri("븰\uf0ea帿ᓗ퉪⊾雿ᵁ\ue58d".toCharArray(), 33022L, (int)1594907957L);
      dM[8] = ri("\uea45纀쟁其娽衺Ŭ\ue48d轍\ud888帖".toCharArray(), 21263L, 255848457);
   }
}
