import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;

public class ChatColorPicker extends Module {
   private final SettingGroup qW = this.settings.getDefaultGroup();
   private final Setting<Boolean> wK = this.qW.add(((Builder)((Builder)new Builder().name("copy-to-clipboard")).defaultValue(true)).build());
   private final Setting<Boolean> nj = this.qW
      .add(((Builder)((Builder)new Builder().name("auto-disable")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
   private volatile Style DK = null;
   private boolean ac = false;
   private boolean Ad = (boolean)((int)0L);
   private static String[] lM = new String[6];

   public ChatColorPicker() {
      super(StudentAddon3.Df, "Chat-Color-Picker", "Click vào text trong chat để lấy màu HEX.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.DK = null;
         this.ac = (boolean)((int)0L);
         this.Ad = (boolean)((int)0L);
      }
   }

   public void gI(Style style) {
      this.DK = a;
   }

   public boolean gJ() {
      return true;
   }

   public void gK() {
      if (this.DK != null) {
         TextColor a = this.DK.getColor();
         if (a != null) {
            int b = a.getRgb() & (int)16777215L;
            Object[] var10001 = new Object[(int)1L];
            var10001[(int)0L] = b;
            String c = String.format("%06X", var10001) + "";
            if ((Boolean)this.wK.get()) {
               this.mc.keyboard.setClipboard(c);
            }

            if ((Boolean)this.nj.get()) {
               this.toggle();
            }

            this.DK = null;
         }
      }
   }

   private static CallSite gL(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[1];
      var10004[(int)0L] = "&#";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      gN();
   }

   private static String gM(char[] var0, long var1, int var3) {
      int var4 = (int)-1699375354L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void gN() {
      lM[0] = gM("퉋ॢ響瞂゛晴㭑Ṻ⿋㘱畳쭯樮\ue6c2ꌟ廝ᷚ".toCharArray(), 10845L, 1010047878);
      lM[(int)1L] = gM("Ꮷ튴韂㉼褑熁푇⍄⍼⍩ᗦ゚".toCharArray(), 36106L, -214327778);
      lM[2] = gM("뽠亹ﴓ⼫蘸쥎뎑ꌻﶂ埻廃\ufbcb⋵枎躵\u05fa\ued6f".toCharArray(), 56754L, (int)-1523117705L);
      lM[(int)3L] = gM("䍟姑ে皐蝇䨅圈㏟謧\uedbf뱺\uf0faత뿫䧞놛\ue48a\udc36땘溔ؕ\uef56\ue756䒶މ\uf299炯常垜⾓䌻坦墍灚\udd56伞閝⺽搳\ue577扆".toCharArray(), 21554L, (int)-1473274324L);
      lM[(int)4L] = gM("㚟㱏퐰䣛".toCharArray(), 62567L, (int)1231184749L);
      lM[(int)5L] = gM("䭂謒".toCharArray(), 95404L, (int)-719749588L);
   }
}
