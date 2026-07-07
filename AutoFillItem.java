import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoFillItem extends Module {
   private final SettingGroup fp = this.settings.getDefaultGroup();
   private final Setting<Integer> pV = this.fp
      .add(((Builder)((Builder)((Builder)new Builder().name("hotbar-slot")).description("Fill item into hotbar")).defaultValue(1)).min((int)1L).max(9).build());
   private final Setting<List<Item>> iJ = this.fp
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                     .name("items"))
                  .description("Fill item."))
               .defaultValue(List.of(Items.DIRT)))
            .build()
      );
   private static String[] cq = new String[(int)6L];

   public AutoFillItem() {
      super(StudentAddon3.fB, "item-fill", "Fill");
   }

   @EventHandler
   private void cC(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.interactionManager != null) {
         int d = (Integer)this.pV.get() - 1;
         Item e = this.mc.player.method_31548().method_5438(d).getItem();
         if (!((List)this.iJ.get()).contains(e)) {
            for (int b = 9; b < this.mc.player.method_31548().method_5439(); b++) {
               Item a = this.mc.player.method_31548().method_5438(b).getItem();
               if (((List)this.iJ.get()).contains(a)) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, b, d, SlotActionType.SWAP, this.mc.player);
                  break;
               }
            }
         }
      }
   }

   static {
      cE();
   }

   private static String cD(char[] var0, long var1, int var3) {
      int var4 = -1743389941 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void cE() {
      cq[(int)0L] = cD("铏鋭禮濚琹ۛ㌿뇓늤".toCharArray(), 72061L, -1066392566);
      cq[1] = cD("⠽뀸꜃椁\udd2f\ue397뢛旬嘦㿒氾".toCharArray(), 32757L, -1196314965);
      cq[2] = cD("ࢊ\uf0d0䋒䯫\uee25ᱼ䰲鏺\ueba5큧".toCharArray(), 35182L, (int)-838982142L);
      cq[(int)3L] = cD("㍳質ퟗ\u244f".toCharArray(), 40755L, -1213128995);
      cq[4] = cD("ꔥᄨ燃쓯\ue46cꝼ긺썂戡쌭鍓\uf621ཪ蝐酞欷髗䱥Ᏸ㡞䠤".toCharArray(), 11877L, -1268499123);
      cq[(int)5L] = cD("靤湥\ueaa3錪\udfbf".toCharArray(), 43115L, (int)1330597677L);
   }
}
