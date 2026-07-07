import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

class ChunkFinder1 implements Toast {
   private final Text tI;
   private final Text aR;
   private long FD = -1L;
   private Visibility jC = Visibility.SHOW;

   public ChunkFinder1(Text title, Text message) {
      this.tI = a;
      this.aR = b;
   }

   public Visibility method_61988() {
      return this.jC;
   }

   public void method_61989(ToastManager manager, long time) {
      if (this.FD == -1L) {
         this.FD = b;
      }

      if (b - this.FD >= 5000L) {
         this.jC = Visibility.HIDE;
      }
   }

   public void method_1986(DrawContext context, TextRenderer textRenderer, long currentTime) {
      a.fill((int)0L, 0, (int)160L, 32, (int)-1436796386L);
      int d = (int)-7644118L;
      a.fill(0, (int)0L, 160, 1, d);
      a.fill((int)0L, 31, (int)160L, (int)32L, d);
      a.fill((int)0L, (int)1L, 1, (int)31L, d);
      a.fill(159, 1, 160, (int)31L, d);
      a.drawItem(new ItemStack(Items.CHEST), 8, (int)8L);
      if (this.tI != null) {
         a.drawText(b, this.tI, 32, 7, -10496, (boolean)((int)0L));
      }

      if (this.aR != null) {
         a.drawText(b, this.aR, (int)32L, (int)18L, (int)-1L, false);
      }
   }
}
