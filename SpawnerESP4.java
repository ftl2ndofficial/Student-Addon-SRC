import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.Renderer2D;
import meteordevelopment.meteorclient.renderer.text.TextRenderer;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import meteordevelopment.meteorclient.utils.render.NametagUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Vector3d;

public class SpawnerESP4 extends Module {
   private final SettingGroup iP = this.settings.getDefaultGroup();
   private final Setting<SpawnerESP> mD = this.iP
      .add(((Builder)((Builder)((Builder)new Builder().name("filter-mode")).description("Which spawners to display.")).defaultValue(SpawnerESP.l)).build());
   private final Setting<SettingColor> ym = this.iP
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("natural-pill-color"))
               .description("Pill color for natural spawners."))
            .defaultValue(new SettingColor(20, (int)80L, 20, 200))
            .build()
      );
   private final Setting<SettingColor> jk = this.iP
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("smp-pill-color"))
               .description("Pill color for SMP spawners."))
            .defaultValue(new SettingColor(80, 20, (int)20L, 200))
            .build()
      );
   private final Setting<SettingColor> eF = this.iP
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("text-color"))
               .description("Text color of the mob label."))
            .defaultValue(new SettingColor(255, (int)255L, (int)255L, 255))
            .build()
      );
   private final Setting<Double> fT = this.iP
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("label-scale"))
               .description("Scale of the world label."))
            .defaultValue(0.75)
            .min(0.5)
            .sliderMax(2.5)
            .build()
      );
   private final Vector3d jK = new Vector3d();
   private final Color zL = new Color((int)0L, (int)0L, 0, (int)0L);
   private final Color rF = new Color(255, 255, (int)255L, (int)255L);
   private static String[] dK = new String[20];

   public SpawnerESP4() {
      super(StudentAddon3.Df, "SpawnerESP", "Displays mob type labels above nearby spawners.");
   }

   public void onDeactivate() {
      SpawnerESP2.sf(List.of());
   }

   private boolean sh(NbtCompound nbt) {
      short b = a.getShort("MinSpawnDelay", (short)((int)0L));
      short c = a.getShort("MaxSpawnDelay", (short)0);
      short d = a.getShort("MaxNearbyEntities", (short)((int)0L));
      return (boolean)(b == 32767 && c == 32767 && d == 0 ? (int)1L : (int)0L);
   }

   @EventHandler
   private void si(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (meteordevelopment.meteorclient.utils.Utils.canUpdate() && this.mc.world != null && this.mc.player != null) {
         BlockPos e = this.mc.player.method_24515();
         World f = this.mc.world;
         List<SpawnerESP1> g = new ArrayList<>();
         SpawnerESP h = (SpawnerESP)this.mD.get();
         int i = e.method_10263() - 512 >> 4;
         int j = e.method_10263() + (int)512L >> (int)4L;
         int k = e.method_10260() - (int)512L >> (int)4L;
         int l = e.method_10260() + 512 >> (int)4L;

         for (int c = i; c <= j; c++) {
            for (int b = k; b <= l; b++) {
               if (f.method_8393(c, b)) {
                  WorldChunk a = f.getChunk(c, b);
                  a.getBlockEntities().values().forEach(ex -> {
                     if (ex instanceof MobSpawnerBlockEntity ax) {
                        NbtCompound gx = ax.method_16887(f.method_30349());
                        boolean hx = this.sh(gx);
                        if (h != SpawnerESP.xu || !hx) {
                           if (h != SpawnerESP.gU || hx) {
                              BlockPos ix = ax.method_11016();
                              double jx = PlayerUtils.squaredDistanceTo(ix.method_10263() + 0.5, ix.method_10264() + 0.5, ix.method_10260() + 0.5);
                              Entity kx = ax.getLogic().getRenderedEntity(f, ix);
                              EntityType<?> lx = kx != null ? kx.getType() : null;
                              String m = kx != null ? kx.getType().getName().getString() : "Unknown";
                              String n = (hx ? "[SMP] " : "[Natural] ") + m;
                              g.add(new SpawnerESP1(ix, n, Math.sqrt(jx), lx, hx));
                           }
                        }
                     }
                  });
               }
            }
         }

         g.sort((ax, bx) -> Double.compare(ax.sb(), bx.sb()));
         SpawnerESP2.sf(g);
      }
   }

   @EventHandler
   private void sj(Render2DEvent event) {
      if (meteordevelopment.meteorclient.utils.Utils.canUpdate() && this.mc.world != null) {
         TextRenderer q = TextRenderer.get();
         double r = (Double)this.fT.get() - 0.2;
         DrawContext s = p.drawContext;
         SettingColor t = (SettingColor)this.eF.get();
         this.rF.set(t.r, t.g, t.b, t.a);

         for (SpawnerESP1 o : SpawnerESP2.se()) {
            BlockPos a = o.rZ();
            double b = a.method_10263() + 0.5;
            double c = a.method_10264() - 0.58;
            double d = a.method_10260() + 0.5;
            this.jK.set(b, c, d);
            if (NametagUtils.to2D(this.jK, r)) {
               NametagUtils.begin(this.jK, s);
               SettingColor e = o.sd() ? (SettingColor)this.jk.get() : (SettingColor)this.ym.get();
               this.zL.set(e.r, e.g, e.b, e.a);
               String f = o.sa() + "";
               q.begin(1.75);
               double g = q.getWidth(f, true);
               double h = q.getHeight((boolean)((int)1L));
               double i = 8.0;
               double j = 5.0;
               double k = g + i * 2.0;
               double l = h + j * 2.0;
               double m = -k / 2.0;
               double n = -l / 2.0;
               Renderer2D.COLOR.begin();
               SpawnerESP3.sg(Renderer2D.COLOR, m, n, k, l, this.zL);
               Renderer2D.COLOR.render();
               q.render(f, -g / 2.0, -h / 2.0, this.rF, (boolean)((int)1L));
               q.end();
               NametagUtils.end(s);
            }
         }
      }
   }

   public String getInfoString() {
      return String.valueOf(SpawnerESP2.se().size());
   }

   private static CallSite sm(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)2L];
      var10004[(int)0L] = "[";
      var10004[1] = "]";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      so();
   }

   private static String sn(char[] var0, long var1, int var3) {
      int var4 = 643958417 ^ var3;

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

   private static void so() {
      dK[0] = sn("훟뇾靫ョ쭺膍".toCharArray(), 5460L, 1338069846);
      dK[(int)1L] = sn("᱄赕ዿ\uebd3徻యᩗ\udcfb逥ኋ".toCharArray(), 94235L, 1431385917);
      dK[2] = sn("媰ᳳ랁\uef4d絳禠䛸".toCharArray(), 58465L, 550260533);
      dK[3] = sn("颦".toCharArray(), 54485L, (int)-734391745L);
      dK[(int)4L] = sn("ἓ".toCharArray(), 20576L, (int)535543748L);
      dK[5] = sn("樴堎䄠㵠還뚜䱙ꁹ㻨\uf25c뙳苮\uf0a5".toCharArray(), 81193L, (int)1122862273L);
      dK[6] = sn("\ue8fd稈敾汀若ꏶ㢡䂩쳛✎튲뵾败".toCharArray(), 36312L, -1834163336);
      dK[(int)7L] = sn("躡쳾샊\ude71꞉\udb2c\uf784璭釡ﲊ廀癛鬆⧙⌷蹚骣".toCharArray(), 39304L, -640985906);
      dK[(int)8L] = sn("Ԇ阣尣\u1738㠪쏲\ue86c㊲嵍㖍".toCharArray(), 91177L, (int)1907218813L);
      dK[(int)9L] = sn("鋠笈拺\ue383弡⛜쿰\ue3bb뒇⺙".toCharArray(), 70613L, (int)630939524L);
      dK[10] = sn("\ue915⁸䷨ꥒ\uf670\ue552쪤⛴傽彅蠞".toCharArray(), 20301L, (int)1180588621L);
      dK[11] = sn("ᯰ\u0e72嗆욓讅綖\uece9蝃䤧臻⫺똭㧒板藾\ude7c\ued94ꇭᰞ\ueb8c嵄颶ꭩ㽙뙜短쥉婱".toCharArray(), 44046L, 1144323433);
      dK[12] = sn("煓㵪䑿\ue3bb鹐뻭㣉汱챨ⳏ\ue8b2햮ᾬ쬈꿱鹽㷴룳篶䫷畕씗鈛\u19db\ue297".toCharArray(), 57486L, (int)-1214760440L);
      dK[(int)13L] = sn("펔\uf670邾ꓫᝥᘶ\ue849\uf043鼆仯酺뵔ଫ䝿拺㡧ಕ牓\ueb53꾘坾㶕\udbf2࠾䓻龘䡶鐱".toCharArray(), 54734L, 1162419898);
      dK[(int)14L] = sn("冞瑀巑揣⯀갼焟睔ᤛ悴⍕涹\uec2f哹憧ş\u169eᖑ냒푶陝⚘ݒ召豻ﳜ쓘帔䖪侘\udc3e蝱ڎ⽜셈⛑걍⫇ጅ芟扝륌✄ꍎ㌞\uf64eﴀ".toCharArray(), 98980L, -882003561);
      dK[(int)15L] = sn("ཚ異醢\uf8f3죐\ue0f7㓃䬪䶢蚹좏".toCharArray(), 55434L, (int)1950274425L);
      dK[16] = sn("롘ﭑᔢ勰⍌\uecd5拌ʧ䈟ў\ua635螮㞌럞僯箛卑祝\ueb72ﮞ풏횏뚚ᐾ苧ֵ".toCharArray(), 99573L, -261099677);
      dK[(int)17L] = sn("輣閤穾↊쌝\u0eec\ueb0a廣ᖴ鴎\uee45旗㞃䙟".toCharArray(), 15734L, (int)-1120788046L);
      dK[(int)18L] = sn("哠옄퍚⫷⭌麌ꓩﴛ꽇\ue71d涞⡩긢龿癞늁궰ụ\uf5a7쌩꒝\uf3d9➾졤캈殼깍룵Ꙙ\ue5ef\ue76d毑".toCharArray(), 42470L, (int)-261937718L);
      dK[19] = sn("⾢蝴ꆖ톶蜎덴൚\uec7aⷜ䏤ꗇ\uf5e7⯱ꛌꊑ퍃֛땭".toCharArray(), 80177L, 393792588);
   }
}
