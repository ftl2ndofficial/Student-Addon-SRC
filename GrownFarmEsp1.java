import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

class GrownFarmEsp1 implements Toast {
   private final Text aN;
   private final Text nn;
   private long BK = -1L;
   private Visibility hu = Visibility.SHOW;

   public GrownFarmEsp1(Text title, Text message) {
      this.aN = a;
      this.nn = b;
   }

   public Visibility method_61988() {
      return this.hu;
   }

   public void method_61989(ToastManager manager, long time) {
      if (this.BK == -1L) {
         this.BK = b;
      }

      if (b - this.BK >= 5000L) {
         this.hu = Visibility.HIDE;
      }
   }

   public void method_1986(DrawContext context, TextRenderer textRenderer, long currentTime) {
      a.fill(0, (int)0L, (int)160L, (int)32L, -1428905961);
      int d = (int)-10496L;
      a.fill((int)0L, 0, (int)160L, 1, d);
      a.fill(0, 31, 160, 32, d);
      a.fill(0, 1, 1, 31, d);
      a.fill(159, 1, 160, 31, d);
      a.drawItem(new ItemStack(Items.WHEAT), (int)8L, (int)8L);
      if (this.aN != null) {
         a.drawText(b, this.aN, (int)32L, (int)7L, -10496, (boolean)((int)0L));
      }

      if (this.nn != null) {
         a.drawText(b, this.nn, (int)32L, 18, (int)-1L, false);
      }
   }
}
