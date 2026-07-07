import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.Packet;

public class HighPing extends Module {
   private final SettingGroup kC = this.settings.getDefaultGroup();
   private final Setting<Boolean> zF = this.kC
      .add(((Builder)((Builder)((Builder)new Builder().name("loop-mode")).description("Lag")).defaultValue(Boolean.valueOf((boolean)((int)0L)))).build());
   private final Setting<Double> yH = this.kC
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                     .name("loop-lag-seconds"))
                  .description("Lag"))
               .defaultValue(1.0)
               .min(0.1)
               .sliderMin(0.1)
               .sliderMax(10.0)
               .visible(this.zF::get))
            .build()
      );
   private final Setting<Double> qE = this.kC
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                     .name("loop-normal-seconds"))
                  .description("Lag"))
               .defaultValue(1.0)
               .min(0.1)
               .sliderMin(0.1)
               .sliderMax(10.0)
               .visible(this.zF::get))
            .build()
      );
   private boolean do = (boolean)((int)1L);
   private double rd = 0.0;
   private final List<Packet<?>> jW = new ArrayList<>();
   private static String[] Dz = new String[6];

   public HighPing() {
      super(StudentAddon3.fB, "High Ping", "Fake high ping.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.do = true;
         this.rd = 0.0;
         this.jW.clear();
      }
   }

   public void onDeactivate() {
      this.nj();
      this.jW.clear();
   }

   @EventHandler
   private void nh(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         if ((Boolean)this.zF.get()) {
            this.rd++;
            double b = (Double)this.yH.get() * 20.0;
            double c = (Double)this.qE.get() * 20.0;
            if (this.do && this.rd >= b) {
               this.do = (boolean)((int)0L);
               this.rd = 0.0;
               this.nj();
            }

            if (!this.do && this.rd >= c) {
               this.do = (boolean)((int)1L);
               this.rd = 0.0;
            }
         }
      }
   }

   @EventHandler
   private void ni(Send event) {
      if (this.do) {
         this.jW.add(a.packet);
         a.cancel();
      }
   }

   private void nj() {
      if (this.mc.getNetworkHandler() != null) {
         for (Packet<?> a : this.jW) {
            this.mc.getNetworkHandler().method_52787(a);
         }

         this.jW.clear();
      }
   }

   static {
      nl();
   }

   private static String nk(char[] var0, long var1, int var3) {
      int var4 = -1025218658 ^ var3;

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

   private static void nl() {
      Dz[(int)0L] = nk("噗혘埑".toCharArray(), 30828L, (int)-927653063L);
      Dz[1] = nk("ⷶ嫘\udec0룮구碷ꠟ貀ⰴ䤟ﷺ\ude16쑐녪삐".toCharArray(), 22153L, -750477358);
      Dz[2] = nk("\uf320ꈎ龸砋枡㾘㼨छꐍ".toCharArray(), 16085L, (int)-472911999L);
      Dz[3] = nk("螴\ud826鐽ၟꑹ弉ﰁ尝縅ჾ弢尦ɿ磘轍曰\uea35놕⊡".toCharArray(), 55348L, 702750600);
      Dz[4] = nk("Ꮬꨮ\uf08dꒇ䵐䙛\ue0df래♐ૼ邛龸\uf832嵱\u0abaᔼ".toCharArray(), 87882L, (int)1723735280L);
      Dz[(int)5L] = nk("蒳饈ᦵ\uf0b3鼔◕껗챱郏".toCharArray(), 26002L, -533804761);
   }
}
