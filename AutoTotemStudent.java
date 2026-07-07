import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoTotemStudent extends Module {
   private final SettingGroup jf = this.settings.getDefaultGroup();
   private final Setting<Integer> zI = this.jf
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("delay")).description("Delay in ticks before moving totem")).defaultValue((int)0L))
            .min(0)
            .max((int)5L)
            .sliderMin((int)0L)
            .sliderMax(5)
            .build()
      );
   private final Setting<Boolean> en = this.jf
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("move-from-hotbar"))
                  .description("Also move totems from hotbar slots"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> vt = this.jf
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("swap-cooldown")).description("Ticks to wait between swaps to simulate human input"))
               .defaultValue((int)4L))
            .min((int)0L)
            .max(40)
            .sliderMin(0)
            .sliderMax(40)
            .build()
      );
   private boolean Aa = false;
   private int sC = 0;
   private boolean Ea = (boolean)((int)0L);
   public boolean zy = false;
   private int tH = (int)0L;
   private int FL = 0;
   private boolean tn = false;
   private boolean yA = false;
   private boolean J = (boolean)((int)0L);
   private boolean nJ = (boolean)((int)0L);
   private boolean zc = (boolean)((int)0L);
   private static String[] mE = new String[(int)10L];

   public AutoTotemStudent() {
      super(StudentAddon3.fB, "Student-Totem", "Automatically equips totem to offhand using silent inventory.");
   }

   public boolean eL() {
      return this.Ea;
   }

   public boolean eM() {
      return (boolean)(this.isActive() && this.zy ? true : (int)0L);
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.eN();
      }
   }

   public void onDeactivate() {
      this.eR();
      this.Ea = (boolean)((int)0L);
      this.zy = (boolean)((int)0L);
      this.Aa = (boolean)((int)0L);
      this.sC = (int)0L;
      this.FL = (int)0L;
   }

   private void eN() {
      this.Aa = (boolean)((int)0L);
      this.sC = (int)0L;
      this.Ea = (boolean)((int)0L);
      this.zy = false;
      this.FL = 0;
      this.tn = false;
   }

   @EventHandler(priority = 200)
   private void eO(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         if (this.mc.player.field_7512 == this.mc.player.field_7498) {
            boolean b = this.eU();
            this.tH = this.eT() != -1 ? 1 : 0;
            this.zy = (boolean)(this.tH <= 0 && !b ? 0 : (int)1L);
            if (!b && this.eT() != (int)-1L && !this.Aa && this.sC <= 0 && this.FL <= 0) {
               this.Aa = (boolean)((int)1L);
               this.Ea = (boolean)((int)0L);
               this.sC = (Integer)this.zI.get();
            }

            if (b && this.Aa) {
               this.Aa = false;
               this.sC = 0;
               this.Ea = false;
            }
         }
      }
   }

   @EventHandler
   private void eP(Post event) {
      if (this.FL > 0) {
         this.FL--;
      }

      if (this.mc.player != null) {
         if (this.sC > 0 || this.Ea) {
            if (this.sC > 0) {
               this.sC--;
            }

            if (this.sC == 0) {
               if (!this.Ea) {
                  this.Ea = true;
                  this.yA = this.mc.options.forwardKey.isPressed();
                  this.J = this.mc.options.backKey.isPressed();
                  this.nJ = this.mc.options.leftKey.isPressed();
                  this.zc = this.mc.options.rightKey.isPressed();
                  this.mc.options.forwardKey.setPressed(false);
                  this.mc.options.backKey.setPressed(false);
                  this.mc.options.leftKey.setPressed(false);
                  this.mc.options.rightKey.setPressed((boolean)((int)0L));
                  this.eQ();
                  this.sC = (int)1L;
               } else {
                  this.Ea = (boolean)((int)0L);
                  this.eS();
                  this.eR();
                  this.mc.options.forwardKey.setPressed(this.yA);
                  this.mc.options.backKey.setPressed(this.J);
                  this.mc.options.leftKey.setPressed(this.nJ);
                  this.mc.options.rightKey.setPressed(this.zc);
                  this.FL = (Integer)this.vt.get();
               }
            }
         }
      }
   }

   private void eQ() {
      this.tn = true;
   }

   private void eR() {
      this.tn = (boolean)((int)0L);
   }

   private void eS() {
      if (this.mc.player != null) {
         if (this.mc.player.field_7512 == this.mc.player.field_7498) {
            int c = this.eT();
            if (c != (int)-1L) {
               try {
                  int a = c < (int)9L ? c + (int)36L : c;
                  ItemStack b = this.mc.player.method_6079();
                  if (b.isEmpty()) {
                     this.mc.interactionManager.clickSlot(this.mc.player.field_7498.field_7763, a, (int)40L, SlotActionType.SWAP, this.mc.player);
                  } else {
                     this.mc.interactionManager.clickSlot(this.mc.player.field_7498.field_7763, a, (int)0L, SlotActionType.PICKUP, this.mc.player);
                     this.mc.interactionManager.clickSlot(this.mc.player.field_7498.field_7763, 45, (int)0L, SlotActionType.PICKUP, this.mc.player);
                     this.mc.interactionManager.clickSlot(this.mc.player.field_7498.field_7763, a, (int)0L, SlotActionType.PICKUP, this.mc.player);
                  }

                  this.Aa = false;
               } catch (Exception var4) {
               }
            }
         }
      }
   }

   private int eT() {
      if (this.mc.player == null) {
         return (int)-1L;
      }

      for (int a = (int)9L; a < (int)36L; a++) {
         if (this.mc.player.method_31548().method_5438(a).getItem() == Items.TOTEM_OF_UNDYING) {
            return a;
         }
      }

      if ((Boolean)this.en.get()) {
         for (int b = (int)0L; b < 9; b++) {
            if (this.mc.player.method_31548().method_5438(b).getItem() == Items.TOTEM_OF_UNDYING) {
               return b;
            }
         }
      }

      return -1;
   }

   private boolean eU() {
      if (this.mc.player == null) {
         return false;
      }

      ItemStack a = this.mc.player.method_6079();
      return !a.isEmpty() && a.getItem() == Items.TOTEM_OF_UNDYING;
   }

   public String getInfoString() {
      return this.tH > 0 ? "✓" : "✗";
   }

   static {
      eW();
   }

   private static String eV(char[] var0, long var1, int var3) {
      int var4 = (int)-1146648006L ^ var3;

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

   private static void eW() {
      mE[(int)0L] = eV("\ufae1礬\ue58d뫂\ue8db꠩洼뚐뱕₠\uf1e6붰肚諿Ə囍".toCharArray(), 91681L, -822866811);
      mE[(int)1L] = eV("\udb25⬳ᫀ㴨增\ueb2a葡廱韩衏ク궄橘᪨ꛓꒌ橒瓗ꈭྸ\uf5d9ᴟ꩞ꜸẮ긟囚鉍਼䃬\uf5f2◰ㅈ뙞".toCharArray(), 91851L, -639871294);
      mE[2] = eV("\ue847⡂嬛\uedf3\ue192\ue916艱\uf738Ɠ竭껵磬\ueea2".toCharArray(), 77808L, 112300572);
      mE[3] = eV("헔䢘\ue6dc氘琟玟뻲塀梎\ue92e䥛ꇆ睊塭항쳚⡌싌㓷\ue152킸绕蝅좨㠿롩풩\ua87f侈愲ట텬ꆉ탌獗\ue9d7跇\ue0d1羋巟᷄浌畆ꑊ\ue192뿍蝗昑\ude80ꦄ戎".toCharArray(), 31221L, -985634760);
      mE[4] = eV(
         "⌀\ue1b8즲塀\uf869銜ꔲ뙶䲌豘ꋆ吃ユ焝⩻\udbceꍉペ\ue886冤囜鞋淙\ud9c3ල刴瀺︯汰푿병蔙\ud959츛။㺍\uf203礏殓骔쓖\uf717瑙줋\uda1f珆읒䩊멙蝅䃖殖⁒\uda83鏛村榌\ue494ﴈୂ\ue052".toCharArray(),
         46504L,
         -1053061541
      );
      mE[(int)5L] = eV("妯\ue602ྺ\uf81e쥾㱿榯備丿싫❗蕸\ue4c4ඎ\ue35eŝ旺\ue333졙㗍緑銵敓趐훮\u2b74௴㪜䩿ꈉ㵱餫͒\ufbca".toCharArray(), 70720L, (int)1466765137L);
      mE[(int)6L] = eV("\udeb4裴ſ訚勯".toCharArray(), 41783L, -634562728);
      mE[(int)7L] = eV("攳\ud8c5쐾⻗\ufbc9ቫꏂ钒갼谦\u209eƞ탃".toCharArray(), 58109L, -2037302388);
      mE[8] = eV("\ue3a3".toCharArray(), 83081L, 185351004);
      mE[9] = eV("\ue427".toCharArray(), 58293L, -324459349);
   }
}
