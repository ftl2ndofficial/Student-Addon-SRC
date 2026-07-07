import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class DropItemGui extends Module {
   private final SettingGroup ay = this.settings.getDefaultGroup();
   private final Setting<List<Item>> ng = this.ay
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("items")).description("Items to drop in spawner GUI")).defaultValue(List.of(Items.ARROW, Items.BONE)))
            .build()
      );
   private final Setting<Boolean> AP = this.ay
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("all-gui"))
                  .description("Work on all GUIs"))
               .defaultValue(false))
            .build()
      );
   private final Setting<List<String>> aY = this.ay
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                  .name("gui-titles"))
               .description("GUI titles to match (case-insensitive)"))
            .defaultValue(new String[]{"spawner"})
            .build()
      );
   private final Setting<Integer> Ew = this.ay
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("delay-ticks"))
                  .description("Delay between each drop (ticks)"))
               .defaultValue((int)2L))
            .min((int)1L)
            .sliderMax((int)500L)
            .build()
      );
   private int DZ = (int)0L;
   private static String[] gy = new String[11];

   public DropItemGui() {
      super(StudentAddon3.Df, "Drop-Item-Gui", "Auto drop item in GUI");
   }

   @EventHandler
   private void kR(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.currentScreen != null) {
         if (this.mc.currentScreen instanceof GenericContainerScreen e) {
            String f = e.method_25440().getString();
            if (!(Boolean)this.AP.get()) {
               boolean a = ((List)this.aY.get()).stream().anyMatch(bx -> f.toLowerCase().contains(bx.toLowerCase()));
               if (!a) {
                  return;
               }
            }

            if (this.DZ > 0) {
               this.DZ -= (int)1L;
            } else {
               GenericContainerScreenHandler g = (GenericContainerScreenHandler)e.method_17577();
               boolean h = (boolean)((int)0L);

               for (Slot c : g.field_7761) {
                  if (c.inventory != this.mc.player.method_31548() && !c.getStack().isEmpty() && c.id != (int)45L && c.id != (int)53L) {
                     Item b = c.getStack().getItem();
                     if (((List)this.ng.get()).contains(b)) {
                        this.mc.interactionManager.clickSlot(g.field_7763, c.id, 1, SlotActionType.THROW, this.mc.player);
                        h = (boolean)((int)1L);
                     }
                  }
               }

               if (h != 0) {
                  this.DZ = (Integer)this.Ew.get();
               }
            }
         }
      }
   }

   static {
      kU();
   }

   private static String kT(char[] var0, long var1, int var3) {
      int var4 = (int)-473096830L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void kU() {
      gy[0] = kT("ꅜ軺\ue1f8䐜䘤\uf5a2컘⃧神쎱汶ꭻ\ufdd8ᷚ㍇褬".toCharArray(), 59192L, (int)-778512911L);
      gy[(int)1L] = kT("蟌\ud990䋾\ue7ac椯냃﨤萀賛袛⸷賟륙ર몮覶︕\udb9b鶵ᑮ愕".toCharArray(), 11380L, (int)368914843L);
      gy[(int)2L] = kT("\ud92f㚶豾來殨喝걢ꨛ\ue60b髬".toCharArray(), 353L, -1598732574);
      gy[3] = kT("\ue82b㎱ᅂ瑰緢雘൴".toCharArray(), 33363L, -1595899060);
      gy[4] = kT("跁驯䦊핊戁ɰ\ued7f".toCharArray(), 66653L, 1241845251);
      gy[(int)5L] = kT("ﷀ挷ӡ㾋࠱냴쐒캪굵ꑆ⬭\ud9eeܴ".toCharArray(), 99970L, (int)-364834428L);
      gy[(int)6L] = kT("㌰\u1978짣혖棷ᤗ퉔࿂ꔞ擾厎謮鉢筝⢊䪮눓忙䬛韛央퀲ⅆﳗ燲䒍\ud9b2⺼꽷ﴎ恶".toCharArray(), 77787L, -934485790);
      gy[7] = kT("\ueac3漖༫生豐㠌溒⪛韛ⰸ\uf16bﳟݡ⼯\udca2꣮腀봜諸\ua83f\uf41e䘶\ufff7볤쯹膒䎶ṱᛯ\ueffa彑䁬 먙爛猍ꕓ剜".toCharArray(), 3687L, 1843147830);
      gy[(int)8L] = kT("ꬆ\uebdd漟ɮ쌧⨥礚\ue140\u07bb沯蒜ꩰ泬즍捧嵁瑰⠢噂헞ۣⶳ䘻曍橜匾뀋\uda12".toCharArray(), 98748L, -1467061007);
      gy[9] = kT("䒁顝䍗䇮爎".toCharArray(), 30742L, (int)81536840L);
      gy[(int)10L] = kT("\ufdd4澼㬆聒罝燊⭫ᵶ屟\ue392\uea29".toCharArray(), 68725L, 636921546);
   }
}
