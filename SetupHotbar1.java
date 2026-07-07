import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class SetupHotbar1 extends Module {
   private final SettingGroup od = this.settings.getDefaultGroup();
   private final Setting<SetupHotbar> qK = this.od
      .add(((Builder)((Builder)((Builder)new Builder().name("profile")).description("Chọn hotbar profile muốn áp dụng.")).defaultValue(SetupHotbar.qB)).build());
   private final List<List<Setting<Item>>> FR = new ArrayList<>();
   private static String[] f = new String[(int)7L];

   public SetupHotbar1() {
      super(StudentAddon3.fB, "setup-hotbar", "Fill hotbar with selected profile.");

      for (int e = 0; e < 5; e++) {
         int b = e;
         SettingGroup c = this.settings.createGroup(e + (int)1L + "");
         List<Setting<Item>> d = new ArrayList<>();

         for (int a = 1; a <= 9; a++) {
            d.add(
               c.add(
                  ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                                 .name(a + ""))
                              .description(a + ""))
                           .defaultValue(Items.AIR))
                        .visible(() -> (boolean)(((SetupHotbar)this.qK.get()).ordinal() == b ? true : (int)0L)))
                     .build()
               )
            );
         }

         this.FR.add(d);
      }
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         int b = ((SetupHotbar)this.qK.get()).ordinal();
         List<Setting<Item>> c = this.FR.get(b);

         for (int a = (int)0L; a < (int)9L; a++) {
            this.qO(a, (Item)c.get(a).get());
         }

         this.toggle();
      }
   }

   private void qO(int hotbarSlot, Item item) {
      if (b != null && b != Items.AIR) {
         Item[] var10000 = new Item[(int)1L];
         var10000[0] = b;
         int c = InvUtils.find(var10000).slot();
         if (c != -1) {
            InvUtils.move().from(c).toHotbar(a);
         }
      }
   }

   private static CallSite qQ(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[0] = "Profile ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite qR(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"slot-"};
   }

   private static CallSite qS(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[0] = "Item cho slot ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      qU();
   }

   private static String qT(char[] var0, long var1, int var3) {
      int var4 = (int)1755426762L ^ var3;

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

   private static void qU() {
      f[(int)0L] = qT("\uf611\uea71┻蔆㲬咼鱦鏀䂞䞞뇒\uf474ᶘ\ueedd".toCharArray(), 52413L, (int)1154832741L);
      f[1] = qT("⊸\uee4f⻝ꁝﬧ塉㝂\udf27".toCharArray(), 84899L, 957528612);
      f[(int)2L] = qT("朷\uee6dꖷ\udf65蝬峿㾹ꃳ⁞\udacc㏜攟䔼沭쮡潉䄽쇷ӻ닛鈺뛢ꑯⴹ魼䴾谊ꠟ\ue41bИ⽐\ueb98矎".toCharArray(), 15660L, 979657324);
      f[3] = qT("℉妸쮷㰚\uf714㭰藏扰㕈\uf2eb\udcfb訩".toCharArray(), 2567L, -2124271941);
      f[4] = qT("즂㵎\ue98e퐿暼쿵徹ꍳ偼錮䜩봛荫ᧆ\udd9bᲷ⽺室왿脟灳論\u0be2䓲琾\ua63f䵊텍\ue6d3㲛䚶\ue773ꝝୗ".toCharArray(), 52145L, (int)1361588847L);
      f[(int)5L] = qT("翮贡竁䒵袍齙↻".toCharArray(), 17008L, (int)712054266L);
      f[6] = qT("谗肉\ue0f5㤗\ue710".toCharArray(), 28750L, (int)2132516372L);
   }
}
