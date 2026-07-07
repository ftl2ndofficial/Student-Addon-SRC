import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;

public class ItemSwap extends Module {
   private final SettingGroup pz = this.settings.getDefaultGroup();
   private final Setting<Integer> gp = this.pz
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("swap-slot")).description("Slot to swap to when attacking.")).defaultValue((int)1L))
            .min(0)
            .max((int)8L)
            .build()
      );
   private static String[] DS = new String[4];

   public ItemSwap() {
      super(StudentAddon3.fB, "item-swap", "Swaps to a slot when attacking, works with Kill Aura.");
   }

   @EventHandler
   private void nw(AttackEntityEvent event) {
      if (this.mc.player != null) {
         int b = this.mc.player.method_31548().getSelectedSlot();
         int c = (Integer)this.gp.get();
         if (b != c) {
            this.mc.player.method_31548().setSelectedSlot(c);
            this.mc.interactionManager.attackEntity(this.mc.player, a.entity);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            this.mc.player.method_31548().setSelectedSlot(b);
         }
      }
   }

   static {
      ny();
   }

   private static String nx(char[] var0, long var1, int var3) {
      int var4 = -581802046 ^ var3;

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

   private static void ny() {
      DS[(int)0L] = nx("锋\u0dfd낰鵋끼䣹ៀ츯㍝輾\ue09a䕋箬\uf809坑䃿황厹\ueb57漑폶賶ể㾃㍙䒞䏐酶\uf8b0Ⱥ欱".toCharArray(), 73663L, (int)-828442028L);
      DS[1] = nx(
         "\ue7b3걂\ue0bbꞗ菕뾗䮂蛰\uefd8ᵘ踺߸ࢠ⮢\uea2aᦟ徥뵻\uf79b㒵࡞蛞綢鯋椽\uee9e䨐䣒\u09d2\ua83a끲䃿\ue31b\ufdceﶀ碐违\uffdf맘橎ᢌ풑맏軠\uaac5흁ဒ鷟榽섀있̒Œ".toCharArray(),
         12493L,
         (int)961826654L
      );
      DS[2] = nx("躥\u1249楇循瞃㑖\uee59䞎诺".toCharArray(), 27321L, (int)967701549L);
      DS[(int)3L] = nx("㵷\uf1d6塂ȓ㓙㱜聓撰㓞".toCharArray(), 77239L, (int)-1043903642L);
   }
}
