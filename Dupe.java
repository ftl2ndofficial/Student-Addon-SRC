import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

public class Dupe extends Module {
   public static final ThreadLocal<Boolean> nq = ThreadLocal.withInitial(() -> false);
   private Identifier eg = null;
   private Text vc = null;
   private List<Text> rV = null;
   private int yR = -1;
   private int fv = 0;
   private long An = 0L;
   private int wr = (int)0L;
   public String bW = null;
   public boolean xr = (boolean)((int)0L);
   private static String[] ih = new String[12];

   @EventHandler
   private void kV(Render2DEvent event) {
      if (this.bW != null) {
         int b = this.mc.getWindow().getScaledWidth();
         int c = this.mc.getWindow().getScaledHeight();
         Text d = Text.literal(this.bW);
         float e = 2.5F;
         a.drawContext.getMatrices().pushMatrix();
         a.drawContext.getMatrices().scale(e, e);
         a.drawContext.drawCenteredTextWithShadow(this.mc.textRenderer, d, (int)(b / (int)2L / e), (int)(c / (int)2L / e), (int)16777215L);
         a.drawContext.getMatrices().popMatrix();
      }
   }

   public Dupe() {
      super(StudentAddon3.Df, "Dupe", "Dupe item safe");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         ItemStack c = this.mc.player.method_6047();
         Set<Item> d = new HashSet<>();

         for (int b = 0; b < this.mc.player.method_31548().method_5439(); b++) {
            ItemStack a = this.mc.player.method_31548().method_5438(b);
            if (!a.isEmpty()) {
               d.add(a.getItem());
            }
         }

         if (c.isEmpty()) {
            this.toggle();
         } else {
            this.eg = Registries.ITEM.method_10221(c.getItem());
            this.vc = c.getName();
            Formatting e = c.getRarity().getFormatting();
            this.yR = e.getColorValue() != null ? e.getColorValue() : (int)16777215L;
            List<Text> f = c.getTooltip(TooltipContext.DEFAULT, this.mc.player, TooltipType.BASIC);
            this.rV = f.size() > (int)1L ? f.subList((int)1L, f.size()) : null;
            this.xr = (boolean)((int)0L);
            this.fv = 1;
            this.An = System.currentTimeMillis();
            String g = this.mc.getCurrentServerEntry() != null ? this.mc.getCurrentServerEntry().address : "localhost";
            this.bW = "§e[Loading] §fConnecting...";
            new Thread(() -> {
               try {
                  this.bW = this.vc.getString() + "";
                  Thread.sleep(5000L);
                  this.bW = g + "";
                  Thread.sleep(1000L);
                  this.wr = (Integer)this.mc.options.getMaxFps().getValue();
                  this.mc.execute(() -> {
                     this.mc.options.getMaxFps().setValue((int)5L);
                     this.mc.getInactivityFpsLimiter().setMaxFps(5);
                     this.mc.options.write();
                  });
                  String[] var10000 = new String[]{".", null, null};
                  var10000[(int)1L] = "..";
                  var10000[2] = "...";
                  String[] b = var10000;

                  for (int a = 0; a < 20; a++) {
                     this.bW = b[a % 3] + "";
                     Thread.sleep(500L);
                  }

                  this.mc.execute(() -> {
                     this.mc.options.getMaxFps().setValue(this.wr);
                     this.mc.getInactivityFpsLimiter().setMaxFps(this.wr);
                     this.mc.options.write();
                  });
                  boolean cx = (boolean)(Math.random() > 0.0 ? (int)1L : (int)0L);
                  if (cx == 0) {
                     this.bW = "§c[FAILED] §fAnti-cheat detected!";
                     this.mc.execute(() -> this.mc.player.method_5783(SoundEvents.ENTITY_VILLAGER_NO, 1.0F, 1.0F));
                     this.xr = false;
                     Thread.sleep(1500L);
                     this.bW = null;
                     this.mc.execute(() -> this.toggle());
                     return;
                  }

                  this.bW = "§a[SUCCESS] §fDupe complete!";
                  this.mc.execute(() -> this.mc.player.method_5783(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F));
                  this.xr = true;
                  Thread.sleep(1500L);
                  this.bW = null;
               } catch (InterruptedException var4x) {
               }
            }).start();
         }
      }
   }

   public void onDeactivate() {
      this.eg = null;
      this.vc = null;
      this.rV = null;
      this.yR = -1;
      this.xr = false;
      this.bW = null;
      this.fv = (int)0L;
      if (this.wr > 0) {
         this.mc.execute(() -> {
            this.mc.options.getMaxFps().setValue(this.wr);
            this.mc.getInactivityFpsLimiter().setMaxFps(this.wr);
            this.mc.options.write();
         });
      }
   }

   public Identifier kW() {
      return this.xr ? this.eg : null;
   }

   public Text kX() {
      return this.xr ? this.vc : null;
   }

   public List<Text> kY() {
      return this.xr ? this.rV : null;
   }

   public int kZ() {
      return this.xr ? this.yR : 16777215;
   }

   static {
      lm();
   }

   private static CallSite li(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"§e[SCAN] §fScanning vulnerabilities"};
   }

   private static CallSite lj(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"§e[INFO] §fDetected item: §b"};
   }

   private static CallSite lk(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"§e[INFO] §fServer: §c"};
   }

   private static String ll(char[] var0, long var1, int var3) {
      int var4 = 1653860701 ^ var3;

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

   private static void lm() {
      ih[0] = ll("鿱\u2e78\ueed5⣈槄賤覨쩚\u1afb\uf57a啈ᰈ皬鰜캐㤡跙媟㍹ꂛⅪ拓㑚閑\ue0fe큏\ue0db啽凌\ue731\uf5d7ګ麉屌嬍".toCharArray(), 40252L, (int)-177679205L);
      ih[1] = ll("攱ພ䫖慾".toCharArray(), 15955L, 1239407419);
      ih[2] = ll("뷝鮦◢稖⢦搆\ue933慊왱⓹鱌\ue9caꜚ蟚".toCharArray(), 17561L, 445333957);
      ih[(int)3L] = ll("뢚\u0b91賰".toCharArray(), 68772L, 496405986);
      ih[(int)4L] = ll("挂㢋".toCharArray(), 64989L, (int)-36807380L);
      ih[(int)5L] = ll("멑僔伥볽옾욦႒廲阌瓒ي伜⬩\uf08e준戛ʚ롺Խ\ue1f7\uec51蘾ᑢ\u1ad7篟亼\ue38aﯚ⊿㗫嬛욛䓁".toCharArray(), 78844L, (int)1699527435L);
      ih[6] = ll("ヒ⧰䊍⠘叙\uec5e뀅뙲\uef0b\uf5fc乢\ud96bᏋ\ue40b쿊藚橎뜚⧷턼∙⪸⛏\udc1b玟뢏\u0fdf䟚".toCharArray(), 48849L, (int)641478281L);
      ih[7] = ll("♝".toCharArray(), 77347L, (int)-678528243L);
      ih[(int)8L] = ll("떟༰ᓍ肖\ue4b2惙\u1779뫲栉퀼㐨곛讘儹썋〜\uf7c5㔸ペ仓⬽\uf503颓겚좢㵝逽ꁝ".toCharArray(), 46486L, -110729862);
      ih[(int)9L] = ll("首ॊ來⸆憈฿䁹\u193c鈟".toCharArray(), 3484L, (int)593844253L);
      ih[(int)10L] = ll("\ueb21ꄤ稤はᝉ㓶뻋䞆쩒ꈊ⎳홿珋䦻ʍᗰ孔\udebf䐷䍐Ḡ䲴䫑宐䊰蚕좔".toCharArray(), 24895L, -428353982);
      ih[(int)11L] = ll("穏典\uf065ꑎ庁\ue239ͱ縢䩻㴜\ue33cꡬ먊桭ኈ쎊㎦직篒慘\udbf4".toCharArray(), 24044L, (int)-581479788L);
   }
}
