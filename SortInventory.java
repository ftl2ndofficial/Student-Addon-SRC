import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.mixin.HandledScreenAccessor;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.KeybindSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.InventorySorter;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;

public class SortInventory extends Module {
   private final SettingGroup pc = this.settings.getDefaultGroup();
   private final Setting<Keybind> ed = this.pc
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("sort-key")).description("Nhan phim nay de sort vung chuot dang o.")).defaultValue(Keybind.none()))
            .build()
      );
   private boolean xj = false;
   private InventorySorter Fz;
   private static String[] zD = new String[4];

   public SortInventory() {
      super(StudentAddon3.Df, "Sort-Inventory", "Sort items A-Z theo vung chuot dang o.");
   }

   @EventHandler
   private void rC(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.interactionManager != null) {
         while (this.Fz != null && !this.Fz.tick((int)0L)) {
         }

         if (this.Fz != null && this.Fz.tick(0)) {
            this.Fz = null;
         }

         if (this.mc.currentScreen instanceof HandledScreen) {
            boolean b = ((Keybind)this.ed.get()).isPressed();
            if (!b) {
               this.xj = (boolean)((int)0L);
            } else if (!this.xj) {
               this.xj = true;
               if (this.Fz == null) {
                  HandledScreen<?> c = (HandledScreen<?>)this.mc.currentScreen;
                  Slot d = ((HandledScreenAccessor)c).meteor$getFocusedSlot();
                  if (d != null) {
                     this.Fz = new InventorySorter(c, d);
                  }
               }
            }
         }
      }
   }

   static {
      rE();
   }

   private static String rD(char[] var0, long var1, int var3) {
      int var4 = -1482436189 ^ var3;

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

   private static void rE() {
      zD[(int)0L] = rD("მ䬾靔룧\ueb62\uf3a4嘛錎".toCharArray(), 36872L, 478637822);
      zD[1] = rD("ᵛ섦쑐姫゜禖ᔻヂ䆷\ueb7cﾯ畺것襕፟켻\ueefa엔퓕㘿䔠䔂숸堰쿚⺾쬲\ue8ae䣱쑫涞뭛\ue343標쁐ꀟꨃ袉".toCharArray(), 21127L, 1615765096);
      zD[2] = rD("诋ⅶ巵뷟ꎱ\ue1f4⳨용ਯ牅⊮\udee4⚜秄".toCharArray(), 89755L, (int)-1360670632L);
      zD[(int)3L] = rD("晎\uf6e9푻\udb49\uef47闏\ued9e\uf146粥浙豔⒮綶뤝⛊優᷐抪ﱵⳭ鱠\ude55⮀븪ક\u209e\uf75a께曗ꄪ櫓磫\uf694㻝뱟뭅恈談㶉乁".toCharArray(), 32676L, (int)-963445568L);
   }
}
