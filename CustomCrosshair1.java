import java.util.HashSet;
import java.util.Set;
import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.pressable.WButton;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ColorSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;

public class CustomCrosshair1 extends Module {
   private final SettingGroup CX = this.settings.getDefaultGroup();
   public final Setting<SettingColor> DI = this.CX.add(((Builder)new Builder().name("color")).defaultValue(new SettingColor(255, 255, 255)).build());
   public final Setting<Integer> mm = this.CX
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("scale"))
               .defaultValue(2))
            .min(1)
            .sliderMax(10)
            .build()
      );
   public final Set<String> xS = new HashSet<>();
   private static String[] EU = new String[(int)7L];

   public CustomCrosshair1() {
      super(StudentAddon3.Df, "custom-crosshair", "Draw your own crosshair.");
   }

   public WWidget getWidget(GuiTheme theme) {
      WButton b = a.button("Open Editor");
      b.action = () -> this.mc.setScreen(new CustomCrosshair(this));
      return b;
   }

   public void ki(DrawContext context) {
      if (!this.xS.isEmpty() && !this.mc.getDebugHud().shouldShowDebugHud()) {
         float h = this.mc.getWindow().getScaledWidth() / 2.0F;
         float i = this.mc.getWindow().getScaledHeight() / 2.0F;
         int j = (Integer)this.mm.get();
         int k = ((SettingColor)this.DI.get()).getPacked();

         for (String f : this.xS) {
            String[] a = f.split(",");
            int b = Integer.parseInt(a[(int)0L]);
            int c = Integer.parseInt(a[1]);
            int d = (int)(h + b * j - j / 2.0F);
            int e = (int)(i + c * j - j / 2.0F);
            g.fill(d, e, d + j, e + j, k);
         }
      }
   }

   public NbtCompound toTag() {
      NbtCompound b = super.toTag();
      NbtList c = new NbtList();

      for (String a : this.xS) {
         c.add(NbtString.of(a));
      }

      b.put("pixels", c);
      return b;
   }

   public Module fromTag(NbtCompound tag) {
      super.fromTag(a);
      this.xS.clear();
      a.getList("pixels").ifPresent(b -> {
         for (int ax = (int)0L; ax < b.size(); ax++) {
            b.getString(ax).ifPresent(this.xS::add);
         }
      });
      return this;
   }

   static {
      km();
   }

   private static String kl(char[] var0, long var1, int var3) {
      int var4 = -1304414132 ^ var3;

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

   private static void km() {
      EU[0] = kl("膺∇簾\ue790Ḟ㫄꽸\ud802컌岿빰ุའ㌟鸼龝ﷳ厤䎁\ue1bb豿䩖辌녱".toCharArray(), 6681L, (int)-378561155L);
      EU[1] = kl("湙裰ꠛ泌ᡎ".toCharArray(), 21617L, -1215114429);
      EU[2] = kl("聁\ue114썏ਫ蓚".toCharArray(), 81852L, 1572619602);
      EU[(int)3L] = kl("ﹹᘾ噠㻓쬡ײ颺蹴ﵜ떦䭍抬붖\ue08c햖擝".toCharArray(), 28793L, -1684894729);
      EU[4] = kl("⺄䎂뫾誎洲⿔".toCharArray(), 60511L, (int)1971468633L);
      EU[5] = kl("ᕏ秱㭮ꙭꩼ仈썋늮\ue1bc㞆㘝".toCharArray(), 83747L, (int)-1078016720L);
      EU[(int)6L] = kl("彲".toCharArray(), 2765L, -1007575825);
   }
}
