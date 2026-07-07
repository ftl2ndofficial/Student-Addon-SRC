import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class WindPearlMacro extends Module {
   private final SettingGroup bl = this.settings.getDefaultGroup();
   private final Setting<Integer> qQ = this.bl
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("delay")).description("Delay in ticks between pearl throw and wind charge.")).defaultValue(8))
            .min(1)
            .sliderMax(20)
            .build()
      );
   private int uc = 0;
   private boolean Dv = false;
   private static String[] cX = new String[(int)4L];

   public WindPearlMacro() {
      super(StudentAddon3.fB, "Wind-Pearl-Macro", "Throws an ender pearl then uses a wind charge after a delay.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player == null) {
         this.toggle();
      } else {
         int a = this.xl(Items.ENDER_PEARL);
         if (a == (int)-1L) {
            this.toggle();
         } else {
            InvUtils.swap(a, true);
            this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            InvUtils.swapBack();
            this.Dv = (boolean)((int)1L);
            this.uc = 0;
         }
      }
   }

   public void onDeactivate() {
      this.Dv = false;
      this.uc = 0;
   }

   @EventHandler
   private void xk(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.Dv && this.mc.player != null) {
         this.uc += (int)1L;
         if (this.uc >= (Integer)this.qQ.get()) {
            int b = this.xl(Items.WIND_CHARGE);
            if (b == (int)-1L) {
               this.toggle();
            } else {
               InvUtils.swap(b, true);
               this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
               this.mc.player.method_6104(Hand.MAIN_HAND);
               InvUtils.swapBack();
               this.toggle();
            }
         }
      }
   }

   private int xl(Item item) {
      for (int a = (int)0L; a < 9; a++) {
         if (this.mc.player.method_31548().method_5438(a).isOf(b)) {
            return a;
         }
      }

      return -1;
   }

   static {
      xn();
   }

   private static String xm(char[] var0, long var1, int var3) {
      int var4 = -1708571515 ^ var3;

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

   private static void xn() {
      cX[(int)0L] = xm("ꇫ䵢넸ಋ鉩躷攃墖ᾚ笥⧇龲\ud90dれ䕬⽠".toCharArray(), 47894L, (int)-2142799421L);
      cX[(int)1L] = xm("၈\ue22c逛쭂鑽".toCharArray(), 58827L, (int)-275994092L);
      cX[(int)2L] = xm(
         "県\ue0cd\ufaecꛀ퓛襆ඎ\ue0feᇗ뼛닏扵\u0a29梁镬颏ঠ啾\uf8f7ᨉ耐鵝쏊⩟綽䨵멞랪兎츚肍ሟ\ue0c0֕蔙檚་㚉㒖勜㓑\uee0a\uf4d8쌘ႉ佝䶟웙賍ꂒ게䬟枝蓟ﾒ圚怕䦘峃\ue311".toCharArray(), 11086L, (int)-82203054L
      );
      cX[3] = xm("ꥐ먆㐊驂㟽棷얯衉郿뷝ӓ꺸\ue834ﾎ뉎⠽騹︥줁㪞ꣲﱓ\ue1be\ue5ef澽㤼꜌໓ͼ\ud909揖幍칀ﾚ摚抚䓊ﮉ栎\ue748䙖㶇ꔊ\ud99b規峗脏枝蝗ﲚ\u09d4".toCharArray(), 11440L, (int)1356825150L);
   }
}
