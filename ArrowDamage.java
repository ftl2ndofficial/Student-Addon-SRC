import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.math.Vec3d;

public class ArrowDamage extends Module {
   private final SettingGroup el = this.settings.getDefaultGroup();
   private final Setting<Double> sm = this.el
      .add(
         ((Builder)((Builder)new Builder().name("strength")).description("Strength of arrow damage boost."))
            .defaultValue(10.0)
            .min(0.1)
            .sliderMax(100.0)
            .build()
      );
   private static String[] kh = new String[4];

   public ArrowDamage() {
      super(StudentAddon3.fB, "arrow-damage", "Boosts arrow damage using position packet spoofing.");
   }

   @EventHandler
   private void bR(Send event) {
      if (this.mc.player != null) {
         if (c.packet instanceof PlayerActionC2SPacket a) {
            if (a.getAction() == Action.RELEASE_USE_ITEM) {
               if (this.mc.player.method_6047().getItem() == Items.BOW) {
                  this.mc.player.networkHandler.method_52787(new ClientCommandC2SPacket(this.mc.player, Mode.START_SPRINTING));
                  double e = this.mc.player.method_23317();
                  double f = this.mc.player.method_23318();
                  double g = this.mc.player.method_23321();
                  double h = (Double)this.sm.get() / 10.0 * Math.sqrt(500.0);
                  Vec3d i = this.mc.player.method_5828(1.0F).multiply(h);

                  for (int b = 0; b < 4; b++) {
                     this.bS(e, f, g, (boolean)((int)1L));
                  }

                  this.bS(e - i.x, f, g - i.z, true);
                  this.bS(e, f, g, false);
               }
            }
         }
      }
   }

   private void bS(double x, double y, double z, boolean onGround) {
      this.mc.player.networkHandler.method_52787(new PositionAndOnGround(a, b, c, d, this.mc.player.field_5976));
   }

   static {
      bU();
   }

   private static String bT(char[] var0, long var1, int var3) {
      int var4 = (int)-3409293L ^ var3;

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

   private static void bU() {
      kh[(int)0L] = bT("Ǫ볢\udfd5언훩\ue7fe턆䴎燚Ᾱ⛕뎌ꐌ㗹䶯掂↴蠖䯻뮿\udbe0\u2066﮷빹旚ᯙ梊揰텏猴퉪둶ꋏ\udc0f抂聓馔硖㈝餂\ue28c䦟\ue219桟ꩃ咐ﴘଖﶛ\u0b5aഘ".toCharArray(), 53402L, 767565572);
      kh[(int)1L] = bT("䨇\ue13d輀讞൚Һည⠏ℯ侶쨌᰿ᯎ\uf37f\uf58c厀랋\ufdd7䓒\uf832ꅹ鬜站먲꺟닻\udf95㢴\u208fㆩ닰".toCharArray(), 97120L, (int)-889039343L);
      kh[(int)2L] = bT("\uf743緽梤\ue9ba킑ᑊ狊翯".toCharArray(), 8884L, -583239466);
      kh[3] = bT("㎯㲉邘\ud7ac冣쮈⥢導笱棞\ue05d誮".toCharArray(), 67613L, 349263890);
   }
}
