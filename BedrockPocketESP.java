import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

class BedrockPocketESP implements Toast {
   private final Text ce;
   private final Text lP;
   private long uT = -1L;
   private Visibility vT = Visibility.SHOW;

   public BedrockPocketESP(Text title, Text message) {
      this.ce = a;
      this.lP = b;
   }

   public Visibility method_61988() {
      return this.vT;
   }

   public void method_61989(ToastManager manager, long time) {
      if (this.uT == -1L) {
         this.uT = b;
      }

      if (b - this.uT >= 5000L) {
         this.vT = Visibility.HIDE;
      }
   }

   public void method_1986(DrawContext context, TextRenderer textRenderer, long currentTime) {
      a.fill(0, (int)0L, (int)160L, 32, (int)-1152759222L);
      a.fill((int)0L, 0, 160, 1, (int)-7829368L);
      a.fill((int)0L, (int)31L, (int)160L, 32, (int)-7829368L);
      a.fill((int)0L, (int)1L, 1, 31, -7829368);
      a.fill(159, (int)1L, (int)160L, (int)31L, (int)-7829368L);
      a.drawItem(new ItemStack(Items.BEDROCK), (int)8L, 8);
      if (this.ce != null) {
         a.drawText(b, this.ce, 32, 7, (int)-2236963L, (boolean)((int)0L));
      }

      if (this.lP != null) {
         a.drawText(b, this.lP, 32, 18, -5592406, (boolean)((int)0L));
      }
   }
}
