import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class AHSeller extends Module {
   private final SettingGroup za = this.settings.getDefaultGroup();
   private final Setting<Item> oE = this.za.add(((Builder)((Builder)new Builder().name("item")).defaultValue(Items.DIAMOND)).build());
   private final Setting<Integer> Dm = this.za
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("price"))
               .defaultValue((int)1000L))
            .min((int)1L)
            .sliderMax((int)10000000L)
            .build()
      );
   private final Setting<Integer> iE = this.za
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("amount"))
               .defaultValue((int)64L))
            .min((int)1L)
            .sliderMax(64)
            .build()
      );
   private final Setting<Integer> wm = this.za
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("delay"))
               .defaultValue((int)40L))
            .min(0)
            .sliderMax((int)200L)
            .build()
      );
   private int ij = (int)0L;
   private int Cs = 0;
   private static String[] wC = new String[(int)8L];

   public AHSeller() {
      super(StudentAddon3.Df, "AH Sell", "Auto sell item on ah");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.ij = 0;
         this.Cs = 0;
      }
   }

   @EventHandler
   private void aE(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         if (this.ij > 0) {
            this.ij -= (int)1L;
         } else if (this.Cs == 0) {
            Item[] var10000 = new Item[(int)1L];
            var10000[(int)0L] = (Item)this.oE.get();
            FindItemResult a = InvUtils.find(var10000);
            if (!a.found()) {
               this.toggle();
            } else {
               InvUtils.move().from(a.slot()).toHotbar(0);
               this.mc.player.method_31548().setSelectedSlot((int)0L);
               this.Cs = (int)1L;
               this.ij = (int)5L;
            }
         } else if (this.Cs == (int)1L) {
            this.mc.player.networkHandler.sendChatCommand("" + this.Dm.get() + this.iE.get());
            this.Cs = (int)2L;
            this.ij = (int)10L;
         } else {
            if (this.Cs == (int)2L) {
               if (this.mc.player.field_7512 == null) {
                  return;
               }

               ScreenHandler d = this.mc.player.field_7512;

               for (int c = (int)0L; c < d.slots.size(); c++) {
                  ItemStack b = d.getSlot(c).getStack();
                  if (!b.isEmpty() && b.getItem() == Items.LIME_STAINED_GLASS_PANE) {
                     this.mc.interactionManager.clickSlot(d.syncId, c, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                     this.Cs = 0;
                     this.ij = (Integer)this.wm.get();
                     return;
                  }
               }
            }
         }
      }
   }

   private static CallSite aF(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "ah sell ";
      var10004[1] = " ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      aH();
   }

   private static String aG(char[] var0, long var1, int var3) {
      int var4 = -292739624 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void aH() {
      wC[0] = aG("竡阹㵲턼蕙붩뇛䬏".toCharArray(), 83879L, (int)1616379505L);
      wC[(int)1L] = aG("ӓ".toCharArray(), 17452L, -519228857);
      wC[(int)2L] = aG("ꢭ\ue864\ue915熒䛸钣".toCharArray(), 11339L, 1272489143);
      wC[(int)3L] = aG("낕疍\uf2ff炞".toCharArray(), 18675L, (int)219219549L);
      wC[4] = aG("㭚퀖삞\ue322屽".toCharArray(), 6812L, -498504922);
      wC[(int)5L] = aG("\uf129\ue131䜿搈욁㥣헂".toCharArray(), 36693L, (int)-2106233940L);
      wC[(int)6L] = aG("⸾ꕩ䀟ᒸ啸".toCharArray(), 30302L, 626495170);
      wC[7] = aG("䛁\udc6c㈖賬뚞눌惋乣\uf8d4橍焂墛瓉챒쏮蕐覒돷쪷\uf713".toCharArray(), 77591L, 396135176);
   }
}
