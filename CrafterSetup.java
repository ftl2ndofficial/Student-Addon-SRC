import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.containers.WTable;
import meteordevelopment.meteorclient.gui.widgets.pressable.WCheckbox;
import meteordevelopment.meteorclient.systems.modules.Module;

public class CrafterSetup extends Module {
   public final boolean[] sc = new boolean[(int)9L];
   private static String[] BD = new String[(int)2L];

   public CrafterSetup() {
      super(StudentAddon3.Df, "crafter-setup", "Crafter slot pattern auto-apply.");
   }

   public WWidget getWidget(GuiTheme theme) {
      WTable f = e.table();

      for (int d = (int)0L; d < (int)3L; d++) {
         for (int c = 0; c < (int)3L; c++) {
            int a = d * 3 + c;
            WCheckbox b = (WCheckbox)f.add(e.checkbox(this.sc[a])).widget();
            b.action = () -> this.sc[a] = b.checked;
         }

         f.row();
      }

      return f;
   }

   public boolean je(int slot) {
      return (boolean)(a >= 0 && a < 9 && this.sc[a] ? (int)1L : false);
   }

   public boolean jf() {
      return this.isActive();
   }

   static {
      ji();
   }

   private static String jh(char[] var0, long var1, int var3) {
      int var4 = 1457312047 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void ji() {
      BD[0] = jh("\ud88f컇\uf1a7抽酘沐褴ⱟ\ue39a〣챕鄋\u206d茝亿롛帬ⱴ贈鍙例ሜꈫ\ud80b땗썴榻ꇯ镍⇱叧딱".toCharArray(), 68534L, -259955970);
      BD[1] = jh("뇼䕿\ueb2b칑杨켰硥顪胛\uec78덻巺ꅼ".toCharArray(), 57741L, (int)542015189L);
   }
}
