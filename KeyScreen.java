import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.toast.SystemToast.Type;
import net.minecraft.text.Text;

public class KeyScreen extends Screen {
   private final String oU;
   private final TitleScreen eI;
   private TextFieldWidget xt;
   private String xe = "";
   private boolean hb = false;
   private static String[] mq = new String[17];

   public KeyScreen(String hwid, TitleScreen parent) {
      super(Text.literal("Student Addon - License"));
      this.oU = a;
      this.eI = b;
   }

   protected void method_25426() {
      this.xt = new TextFieldWidget(this.field_22793, this.field_22789 / 2 - 150, this.field_22790 / 2 - (int)10L, 300, (int)20L, Text.literal(""));
      this.xt.setMaxLength(64);
      this.xt.setPlaceholder(Text.literal("Enter Key here..."));
      this.method_37063(this.xt);
      this.method_37063(ButtonWidget.builder(Text.literal("Copy Get Key Link"), a -> {
         String b = this.oU + "";
         this.field_22787.keyboard.setClipboard(b);
         this.xe = "Key link copied to clipboard!";
         this.hb = (boolean)((int)1L);
      }).dimensions(this.field_22789 / (int)2L - 155, this.field_22790 / 2 + 20, (int)150L, (int)20L).build());
      this.method_37063(
         ButtonWidget.builder(
               Text.literal("Check Key"),
               a -> {
                  String b = this.xt.getText().trim();
                  if (b.isEmpty()) {
                     this.xe = "Please enter your key first!";
                     this.hb = (boolean)((int)0L);
                  } else {
                     this.xe = "Verifying...";
                     this.hb = false;
                     new Thread(
                           () -> {
                              boolean bx = StudentAddon3.al(b);
                              MinecraftClient.getInstance()
                                 .execute(
                                    () -> {
                                       if (bx) {
                                          StudentAddon3.ab(b);
                                          SystemToast.add(
                                             MinecraftClient.getInstance().getToastManager(),
                                             Type.NARRATOR_TOGGLE,
                                             Text.literal("Student Addon"),
                                             Text.literal("License verified! Welcome.")
                                          );
                                          MinecraftClient.getInstance().setScreen(this.eI);
                                       } else {
                                          this.xe = StudentAddon3.aa() + "";
                                          this.hb = false;
                                          SystemToast.add(
                                             MinecraftClient.getInstance().getToastManager(),
                                             Type.NARRATOR_TOGGLE,
                                             Text.literal("Student Addon"),
                                             Text.literal(StudentAddon3.aa() + "")
                                          );
                                       }
                                    }
                                 );
                           },
                           "student-key-verify"
                        )
                        .start();
                  }
               }
            )
            .dimensions(this.field_22789 / (int)2L + 5, this.field_22790 / 2 + 20, 150, 20)
            .build()
      );
      this.method_37063(
         ButtonWidget.builder(Text.literal("Quit"), a -> System.exit(0))
            .dimensions(this.field_22789 / (int)2L - 50, this.field_22790 / (int)2L + (int)50L, 100, (int)20L)
            .build()
      );
   }

   protected void method_57734(DrawContext context) {
   }

   public void method_25394(DrawContext context, int mouseX, int mouseY, float delta) {
      a.drawCenteredTextWithShadow(this.field_22793, "Student Addon - License", this.field_22789 / 2, this.field_22790 / 2 - 40, (int)16777215L);
      a.drawCenteredTextWithShadow(
         this.field_22793, this.oU.substring((int)0L, (int)12L) + "", this.field_22789 / (int)2L, this.field_22790 / (int)2L - (int)25L, 8947848
      );
      this.xt.method_25394(a, b, c, d);
      a.drawCenteredTextWithShadow(this.field_22793, this.xe, this.field_22789 / 2, this.field_22790 / 2 + (int)15L, this.hb ? 5635925 : (int)16733525L);
      super.method_25394(a, b, c, d);
   }

   public boolean method_25422() {
      return (boolean)((int)0L);
   }

   private static CallSite P(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "HWID: ";
      var10004[(int)1L] = "...";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite Q(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"✗ Invalid key: "};
   }

   private static CallSite R(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "Invalid key: ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite S(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[0] = "http://93.115.101.149:15869/?hwid=";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      U();
   }

   private static String T(char[] var0, long var1, int var3) {
      int var4 = 1187120234 ^ var3;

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

   private static void U() {
      mq[(int)0L] = T("䖨ᢍ繜".toCharArray(), 36176L, (int)-675551182L);
      mq[1] = T("砊뻴−琣㛤좕".toCharArray(), 29943L, (int)-1959118705L);
      mq[(int)2L] = T("⊞᤻ꄄ\udcda앹讌乊\ue72f쫒뫼訧궑\uabfc".toCharArray(), 15014L, (int)-2076303309L);
      mq[(int)3L] = T("灺䦀긏\ue663썻ӆੰ\u0ee4ʯ㳈腕糧濖䤺循䥏茤鉺篲카珸춼荎쳵ꮷ岜\ue5cc㪻㿾".toCharArray(), 28448L, (int)-53557005L);
      mq[(int)4L] = T("\uec5b鬵ꮾ譧\u2fdb놁ힳệ\ue1a9먭㗺瓔▐\u1b4d䈓㪿僸곴ꪴ冾娘쑬絒".toCharArray(), 13483L, (int)-1762433916L);
      mq[5] = T("䚗ṍǖ྇⛣\uf61b\u0b4a諯ⅹ틩綿廤\ue8c0".toCharArray(), 89793L, -1104598765);
      mq[(int)6L] = T("흰\uecc0勵\ue53a敺㦶孻汧㵻壼델\ueb16Ǫ퉤\ud9fb\u20fb\ue439\ue431\ue3cd餶\uee39勶荑ｲ䴸讷".toCharArray(), 71978L, -1207567300);
      mq[7] = T("\uf5c1캯헆⬶뾤輅〥ꡢ嫷껍☢嵎慾\ue8eaⶱ혡᷒".toCharArray(), 4171L, 358964386);
      mq[(int)8L] = T("沍힂厶⎃".toCharArray(), 23745L, -800197339);
      mq[9] = T("俅⭰ￎ跞῟\udad8⢛䰳藋ⷲ\uf12f℆靌瑑\uf727胡켰".toCharArray(), 86452L, 803112250);
      mq[10] = T("⍉釵◣\u0cf8뇯ꦭ敝쑊꿅".toCharArray(), 25551L, 319112775);
      mq[11] = T("".toCharArray(), 18812L, -59255292);
      mq[12] = T("蔴꛵鋃阻樜䃒凈朮㜻ଵ\uefab뷪䜻䴱挿\u09ffꝁ턵壣緯≥㊥ᛆ㨢蕠Å䥂龐蓣䬕焉郖䔒埐".toCharArray(), 89793L, -1429762043);
      mq[13] = T("쫣䀘\ueaf6압䒀䓬\uebabఖ丮䮉\ue444絾㳧❷ຯ".toCharArray(), 85777L, (int)-1946207965L);
      mq[14] = T("좋\ue937\udaff鸷聣聃䐋섚禕蠪ヂꨒ엪\uefca蓽䇶꿔\u2e66".toCharArray(), 24625L, (int)1511664242L);
      mq[(int)15L] = T("\uf638\uf079玮䮶⛧\ue8e2ҧ饲歴\u008b쥞ℹ볾㏆ᝰ湊핈瘝廐\uf436牭躗\ue438뺶莊呌鸯铺".toCharArray(), 56007L, (int)-1393917460L);
      mq[(int)16L] = T("Į㳂麝헪\u0602\uf084㫯ⳉ橝螵裴贱".toCharArray(), 94369L, (int)-1527483862L);
   }
}
