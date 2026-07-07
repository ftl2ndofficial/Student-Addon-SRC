import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class AutoJoin extends Module {
   private final SettingGroup vd = this.settings.getDefaultGroup();
   private final Setting<Integer> sR = this.vd
      .add(((Builder)((Builder)((Builder)new Builder().name("target-slot")).description("Slot")).defaultValue((int)22L)).min(0).sliderMax((int)53L).build());
   private int oD = 0;
   private int gA = (int)0L;
   private int jd = 0;
   private static String[] fX = new String[4];

   public AutoJoin() {
      super(StudentAddon3.Df, "Auto-Join", "Only for Student");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.oD = 100;
         this.gA = 0;
         this.jd = 0;
      }
   }

   @EventHandler
   private void cZ(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.oD > 0) {
            this.oD -= (int)1L;
         } else if (this.gA == 0) {
            int c = (int)-1L;

            for (int a = (int)0L; a < 9; a++) {
               if (this.mc.player.method_31548().method_5438(a).isOf(Items.CLOCK)) {
                  c = a;
                  break;
               }
            }

            if (c == (int)-1L) {
               FindItemResult b = InvUtils.find(new Item[]{Items.CLOCK});
               if (b.found()) {
                  InvUtils.move().from(b.slot()).toHotbar((int)0L);
                  c = (int)0L;
                  this.oD = 2;
               }
            } else {
               int d = this.mc.player.method_31548().getSelectedSlot();
               this.mc.player.method_31548().setSelectedSlot(c);
               this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(c));
               this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
               this.mc.player.method_6104(Hand.MAIN_HAND);
               this.mc.player.method_31548().setSelectedSlot(d);
               this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(d));
               this.gA = 1;
               this.oD = 20;
            }
         } else if (this.gA == (int)1L) {
            if (this.mc.currentScreen instanceof GenericContainerScreen e) {
               GenericContainerScreenHandler var10 = (GenericContainerScreenHandler)e.method_17577();

               for (int f = (int)0L; f < var10.field_7761.size(); f++) {
                  if (((Slot)var10.field_7761.get(f)).getStack().isOf(Items.LIME_STAINED_GLASS_PANE)) {
                     this.mc.interactionManager.clickSlot(var10.field_7763, f, 0, SlotActionType.PICKUP, this.mc.player);
                     this.jd += (int)1L;
                     if (this.jd < (int)3L) {
                        this.oD = 20;
                     } else {
                        this.gA = (int)2L;
                        this.oD = (int)2L;
                        this.jd = 0;
                     }

                     return;
                  }
               }

               this.jd += (int)1L;
               if (this.jd < 3) {
                  this.oD = (int)20L;
               } else {
                  this.gA = (int)2L;
                  this.oD = (int)2L;
                  this.jd = 0;
               }
            } else {
               this.oD = (int)5L;
            }
         } else {
            if (this.gA == 2) {
               if (!(this.mc.currentScreen instanceof GenericContainerScreen i)) {
                  return;
               }

               GenericContainerScreenHandler var8 = (GenericContainerScreenHandler)i.method_17577();
               this.mc.interactionManager.clickSlot(var8.field_7763, (Integer)this.sR.get(), 0, SlotActionType.PICKUP, this.mc.player);
               this.gA = (int)0L;
               this.oD = 100;
               this.jd = 0;
            }
         }
      }
   }

   static {
      db();
   }

   private static String da(char[] var0, long var1, int var3) {
      int var4 = -184229971 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void db() {
      fX[(int)0L] = da("㤉㋑㒆ᗪ㕜枣䃙졭ᥨ襚꽾ꏺ㯋\uf0c8ᱠ揋".toCharArray(), 41528L, (int)-402307447L);
      fX[(int)1L] = da("⏖墀䚴\ueb6c흡蓉삫瞤\ue0a0罶သ".toCharArray(), 87072L, -649917529);
      fX[(int)2L] = da("ꈕᣣ쓍\u1f1f".toCharArray(), 3511L, 1785879346);
      fX[3] = da("Ꚅ䦂쓊僴鎣湭沀Ⱎт".toCharArray(), 7065L, (int)719293009L);
   }
}
