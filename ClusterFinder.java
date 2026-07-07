import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

class ClusterFinder implements Toast {
   private final ItemStack mx;
   private final Text yV;
   private final Text xI;
   private long Cb = -1L;
   private Visibility G = Visibility.SHOW;

   public ClusterFinder(ItemStack icon, Text title, Text description) {
      this.mx = a;
      this.yV = b;
      this.xI = c;
   }

   public Visibility method_61988() {
      return this.G;
   }

   public void method_61989(ToastManager manager, long time) {
      if (this.Cb == -1L) {
         this.Cb = b;
      }

      if (b - this.Cb >= 5000L) {
         this.G = Visibility.HIDE;
      }
   }

   public void method_1986(DrawContext context, TextRenderer textRenderer, long currentTime) {
      a.fill((int)0L, (int)0L, 160, 32, -1435890259);
      int d = -7143213;
      a.fill(0, (int)0L, 160, (int)1L, d);
      a.fill((int)0L, 31, (int)160L, (int)32L, d);
      a.fill(0, 1, 1, (int)31L, d);
      a.fill((int)159L, 1, 160, (int)31L, d);
      if (this.mx != null && !this.mx.isEmpty()) {
         a.drawItem(this.mx, 8, (int)8L);
      }

      if (this.yV != null) {
         a.drawText(b, this.yV, 32, 7, (int)-256L, false);
      }

      if (this.xI != null) {
         a.drawText(b, this.xI, (int)32L, 18, -1, (boolean)((int)0L));
      }
   }
}
