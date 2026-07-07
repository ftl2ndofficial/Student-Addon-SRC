import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;

public class VersionUtil {
   public static ItemStack aw(ClientPlayerEntity player, int slot) {
      return a.method_31548().method_5438(b);
   }

   public static ItemStack ax(ClientPlayerEntity player, int armorType) {
      return a.method_31548().method_5438(b);
   }

   public static int ay(ClientPlayerEntity player) {
      return a.method_31548().getSelectedSlot();
   }

   public static void az(ClientPlayerEntity player, int slot) {
      a.method_31548().setSelectedSlot(b);
   }

   public static double aA(Entity entity) {
      return a.lastRenderX;
   }

   public static double aB(Entity entity) {
      return a.lastRenderY;
   }

   public static double aC(Entity entity) {
      return a.lastRenderZ;
   }

   public static DefaultedList<ItemStack> aD(ClientPlayerEntity player) {
      return null;
   }
}
