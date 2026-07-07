import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.KeybindSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class KeyPearl extends Module {
   private final Setting<Keybind> hC = this.settings
      .getDefaultGroup()
      .add(((Builder)((Builder)new Builder().name("throw-key")).description("Throw pearl from inventory.")).build());
   private boolean vZ;
   private static String[] oT = new String[(int)4L];

   public KeyPearl() {
      super(StudentAddon3.fB, "key-pear", "Throw pearl even if not in hotbar.");
   }

   @EventHandler
   private void nN(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (((Keybind)this.hC.get()).isPressed()) {
            if (!this.vZ) {
               this.nO();
               this.vZ = (boolean)((int)1L);
            }
         } else {
            this.vZ = (boolean)((int)0L);
         }
      }
   }

   private void nO() {
      Item[] var10000 = new Item[(int)1L];
      var10000[(int)0L] = Items.ENDER_PEARL;
      FindItemResult a = InvUtils.find(var10000);
      if (a.found()) {
         int b = this.mc.player.method_31548().getSelectedSlot();
         if (a.slot() >= 9) {
            InvUtils.move().from(a.slot()).toHotbar(b);
         } else {
            InvUtils.swap(a.slot(), (boolean)((int)0L));
         }

         this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
         InvUtils.swap(b, false);
      }
   }

   static {
      nQ();
   }

   private static String nP(char[] var0, long var1, int var3) {
      int var4 = 153728234 ^ var3;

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

   private static void nQ() {
      oT[(int)0L] = nP("夔䠙퍰쌼Ⓓ㧏ⶾ㜪\udb69嶏\ue867ꌻཀྵ\u1259돛ӱ츘\uf1de\udefc뻟\u0a92䲲뮋ꌷ⼓ꝕ䖟禎꺳䅩洝퐾吂ݟ".toCharArray(), 36025L, (int)1583948048L);
      oT[1] = nP("\u2456⓳箔\uf3b0匫จ࿕셊柁".toCharArray(), 43088L, (int)2014890822L);
      oT[2] = nP("㿅⨖\uda77৮쇼뀒溯악".toCharArray(), 80391L, 549831329);
      oT[(int)3L] = nP("鎐똍뻀䗜ꏣ䜍㧶赒뫛缛돂笟涨㛿ﺑ២\u2e70詸ࣙ争菳芻쩢鋘缬䎂淴".toCharArray(), 72131L, 1079022554);
   }
}
