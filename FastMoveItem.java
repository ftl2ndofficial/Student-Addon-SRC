import com.student.addon.mixin.ICreativeSlot;
import com.student.addon.mixin.IHandledScreen;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.meteor.MouseClickEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.KeybindSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.misc.input.KeyAction;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.Item;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.slf4j.Logger;

public class FastMoveItem extends Module {
   private final SettingGroup xz = this.settings.getDefaultGroup();
   private final Setting<Keybind> cS = this.xz
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("hold-key")).description("Giữ phím này + click item để move hết cùng loại."))
               .defaultValue(Keybind.none()))
            .build()
      );
   private static String[] Ez = new String[(int)5L];

   public FastMoveItem() {
      super(StudentAddon3.Df, "Fast-Move-Item", "Giữ phím + click để move hết item cùng loại. Drag LMB để move hàng loạt.");
   }

   private boolean mn() {
      return (boolean)(!InputUtil.isKeyPressed(this.mc.getWindow(), (int)340L) && !InputUtil.isKeyPressed(this.mc.getWindow(), (int)344L) ? (int)0L : true);
   }

   @EventHandler
   private void mo(MouseClickEvent event) {
      if (this.mc.player != null && this.mc.interactionManager != null) {
         if (this.mc.currentScreen instanceof HandledScreen) {
            if (c.action == KeyAction.Press && c.button() == 0) {
               if (((Keybind)this.cS.get()).isPressed()) {
                  IHandledScreen d = (IHandledScreen)this.mc.currentScreen;
                  double e = this.mc.mouse.getX() * this.mc.getWindow().getScaledWidth() / this.mc.getWindow().getWidth();
                  double f = this.mc.mouse.getY() * this.mc.getWindow().getScaledHeight() / this.mc.getWindow().getHeight();
                  Slot g = d.invokeGetSlotAt(e, f);
                  if (g != null && g.hasStack()) {
                     Item h = g.getStack().getItem();
                     int i = this.mc.player.field_7512.slots.size();
                     int j = i - (int)36L;
                     boolean k = (boolean)(g.id >= j ? (int)1L : 0);

                     for (Slot b : this.mc.player.field_7512.slots) {
                        if (b.hasStack() && b.getStack().getItem() == h) {
                           if (this.mc.player.method_56992() && this.mc.currentScreen instanceof CreativeInventoryScreen) {
                              if (b.inventory != this.mc.player.method_31548()) {
                                 continue;
                              }
                           } else {
                              boolean a = (boolean)(b.id >= j ? (int)1L : 0);
                              if (a != k) {
                                 continue;
                              }
                           }

                           this.mp(b, (boolean)((int)1L));
                        }
                     }

                     c.cancel();
                  }
               }
            }
         }
      }
   }

   private void mp(Slot slot, boolean shiftDown) {
      if (this.mc.player.method_56992() && this.mc.currentScreen instanceof CreativeInventoryScreen) {
         if (d.inventory != this.mc.player.method_31548()) {
            return;
         }

         if (!e) {
            return;
         }

         boolean a = d instanceof ICreativeSlot;
         int b = a ? ((ICreativeSlot)d).getInnerSlot().id : d.id;
         Logger var10000 = MeteorClient.LOG;
         Object[] var10002 = new Object[3];
         var10002[(int)0L] = a;
         var10002[(int)1L] = d.id;
         var10002[2] = b;
         var10000.info("isCreativeSlot={} slot.id={} realId={}", var10002);
         if (b < 0 || b >= this.mc.player.field_7498.field_7761.size()) {
            return;
         }

         this.mc.player.field_7498.method_7601(this.mc.player, b);
         this.mc.player.field_7498.method_7623();
      } else {
         SlotActionType c = e ? SlotActionType.QUICK_MOVE : SlotActionType.PICKUP;
         this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, d.id, (int)0L, c, this.mc.player);
      }
   }

   static {
      mr();
   }

   private static String mq(char[] var0, long var1, int var3) {
      int var4 = -719888603 ^ var3;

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

   private static void mr() {
      Ez[0] = mq("ㅒ\u0b34鳌鏵丑제뱓듞፸䪈\uf78c貣㑳焛ꚣᶤ凡\u1adb涅ﷳꭹ夫ퟱ삖䃾ꄆ쀠ꡂ旾緍⍺菉ⵀ\uee68뮏ᙒ繝ᅘ".toCharArray(), 77207L, (int)-835982503L);
      Ez[(int)1L] = mq(
         "ꊵ溲瞅\u1cff⋔ꩽᒂ㥚齌蒳嫋\u0bd6\uf66c\u1af4嘎鉌踺⽴茘붘榜瑔鍊\uee12襑垛\udf6b뾜팞슲쇑ⓩ찃ಟ嶃\uf4c0\uec4a쿟垌樆\uf2c2\udf8aᣎ摓黑활\ue947집".toCharArray(), 96149L, (int)1142673042L
      );
      Ez[2] = mq("렌᜔넥橏꾪쳲\uda91⇩犉땒輣呻☉\udaf0".toCharArray(), 73712L, 498162095);
      Ez[(int)3L] = mq("㔽咨ᑻӟљ蒬짃蠆".toCharArray(), 92739L, -578523677);
      Ez[4] = mq(
         "휧\ueb2c䕅韇؝躵享겲स騂\ued0a◘둰ꀶ\uf42dᕄ튵芄쏑欗珐趲\uf6c0ꋒ針₷䂅튫䥜햔嗊\u009aᔈ萍ቅ騚༒蓚㙞廛삂ᓎᙗထ愝驹൜˞ᙒᆙ\uedf2惶뫷렗娯\u20fc﹘篐퍕⎍ᬘ覝腖﹟栖搲鋺刋节姼讲᧱".toCharArray(), 84138L, -2055376474
      );
   }
}
