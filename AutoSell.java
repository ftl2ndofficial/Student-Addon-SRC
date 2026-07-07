import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class AutoSell extends Module {
   private final SettingGroup qX = this.settings.getDefaultGroup();
   private final Setting<List<Item>> df = this.qX.add(((Builder)((Builder)new Builder().name("items")).description("Item list")).build());
   private final Setting<Integer> zw = this.qX
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("delay"))
                  .description(""))
               .defaultValue((int)5L))
            .min(1)
            .sliderMax((int)40L)
            .build()
      );
   private int eq = 0;
   private int fo = (int)0L;
   private static String[] Cr = new String[(int)6L];

   public AutoSell() {
      super(StudentAddon3.Df, "Auto Sell", "");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.eq = 0;
         this.fo = 0;
         if (this.mc.player != null) {
            this.mc.player.networkHandler.sendChatCommand("sell");
         }
      }
   }

   public void onDeactivate() {
      this.eq = 0;
      this.fo = (int)0L;
   }

   private boolean eB() {
      if (this.mc.player == null) {
         return (boolean)((int)0L);
      }

      for (int b = (int)0L; b < this.mc.player.method_31548().method_5439(); b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (((List)this.df.get()).contains(a.getItem())) {
            return (boolean)((int)1L);
         }
      }

      return false;
   }

   @EventHandler
   private void eC(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.fo > 0) {
            this.fo -= (int)1L;
         } else if (this.mc.currentScreen instanceof GenericContainerScreen a) {
            GenericContainerScreenHandler var9 = (GenericContainerScreenHandler)a.method_17577();
            if (this.eq == 0) {
               if (!this.eB()) {
                  this.mc.player.method_7346();
                  this.toggle();
                  return;
               }

               int e = var9.field_7761.size() - this.mc.player.method_31548().method_5439();
               int f = 0;

               for (int b = 0; b < e; b++) {
                  if (((Slot)var9.field_7761.get(b)).getStack().isEmpty()) {
                     f++;
                  }
               }

               if (f == 0) {
                  this.mc.player.method_7346();
                  this.toggle();
                  return;
               }

               boolean g = false;

               for (int d = e; d < var9.field_7761.size(); d++) {
                  Slot c = (Slot)var9.field_7761.get(d);
                  if (((List)this.df.get()).contains(c.getStack().getItem())) {
                     this.mc.interactionManager.clickSlot(var9.field_7763, d, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
                     g = (boolean)((int)1L);
                     this.fo = (Integer)this.zw.get();
                  }
               }

               if (g == 0) {
                  this.mc.player.method_7346();
                  this.toggle();
               }
            }
         }
      }
   }

   static {
      eE();
   }

   private static String eD(char[] var0, long var1, int var3) {
      int var4 = 369545813 ^ var3;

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

   private static void eE() {
      Cr[0] = eD("".toCharArray(), 88644L, 252225743);
      Cr[1] = eD("⼊\ue0eb䴞ꍾ㱏".toCharArray(), 50925L, -2050240773);
      Cr[(int)2L] = eD("\uec6e槮弎珂ꂆ".toCharArray(), 48056L, (int)-1618920989L);
      Cr[3] = eD("䨙軸\ua7de絜潵풎ᾣ폓少".toCharArray(), 84290L, (int)-21234951L);
      Cr[4] = eD("邍ꎿ벋ꋮ牯\uefcb\u0fdfጜ븟".toCharArray(), 84764L, 509955898);
      Cr[(int)5L] = eD("\uec46칠뵗\uf13f".toCharArray(), 76309L, -1590110475);
   }
}
