import com.student.addon.mixin.IHandledScreen;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.KeybindSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Item;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class DropItem extends Module {
   private final SettingGroup vs = this.settings.getDefaultGroup();
   private final Setting<Keybind> kP = this.vs
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("drop-key")).description("Phím nhấn để drop hết item đang hover.")).defaultValue(Keybind.none()))
            .action(this::kO)
            .build()
      );
   private static String[] iM = new String[4];

   public DropItem() {
      super(StudentAddon3.Df, "Drop-Item", "Tự động drop toàn bộ item được chọn.");
   }

   private void kO() {
      if (this.mc.player != null && this.mc.interactionManager != null) {
         if (this.mc.currentScreen instanceof HandledScreen) {
            Slot b = ((IHandledScreen)this.mc.currentScreen).getFocusedSlot();
            if (b != null && b.hasStack()) {
               Item c = b.getStack().getItem();

               for (Slot a : this.mc.player.field_7512.slots) {
                  if (a.hasStack() && a.getStack().getItem() == c) {
                     this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, a.id, (int)1L, SlotActionType.THROW, this.mc.player);
                  }
               }
            }
         }
      }
   }

   static {
      kQ();
   }

   private static String kP(char[] var0, long var1, int var3) {
      int var4 = (int)-1739973608L ^ var3;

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

   private static void kQ() {
      iM[0] = kP("\udfc4\ue773\u2d6dᨛ暋䏔怊뮢쉁".toCharArray(), 42909L, (int)1831081280L);
      iM[(int)1L] = kP("湺໋覀絇᫁㐌ቚꚶ".toCharArray(), 40973L, (int)-1790729843L);
      iM[(int)2L] = kP("⥜ꢰ춂尖틝\uf389㟹빏㰉蘭趱畫\ud98c祫捑\ueddf⽞䊱Ꞑ麆\uef14妼훪ꯒ䙐劙崯૯俞ા\ue6de㗜沍臾彌ҝ".toCharArray(), 76138L, (int)-1739083560L);
      iM[(int)3L] = kP("ꉄ㮗龗둶邼㈉霆Ϻ⌠ⓟꖞჸ톌煋媝ꖐ뱎\ueddf䜲ᑤ䁊톕솞⧫借ퟰ診禮\ue11d❱듸ꮟ漄혚␈\uf54a㓄ꎓ".toCharArray(), 21165L, 582560574);
   }
}
