import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;

public class MaceKiller extends Module {
   private final SettingGroup jw = this.settings.getDefaultGroup();
   private final Setting<Integer> jx = this.jw
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("fake-fall-blocks")).description("Số block rơi giả gửi lên server.")).defaultValue(50))
            .min((int)1L)
            .sliderMax((int)20000L)
            .build()
      );
   private static String[] dq = new String[4];

   public MaceKiller() {
      super(StudentAddon3.fB, "Mace Killer", "Spoof fall distance for mace one-shot.");
   }

   @EventHandler
   private void oa(AttackEntityEvent event) {
      if (this.mc.player != null) {
         double b = this.mc.player.method_23317();
         double c = this.mc.player.method_23318();
         double d = this.mc.player.method_23321();
         float e = this.mc.player.method_36454();
         float f = this.mc.player.method_36455();
         this.mc.player.networkHandler.method_52787(new Full(b, c + ((Integer)this.jx.get()).intValue(), d, e, f, false, (boolean)((int)0L)));
         this.mc.player.networkHandler.method_52787(new Full(b, c, d, e, f, false, (boolean)((int)0L)));
      }
   }

   static {
      oc();
   }

   private static String ob(char[] var0, long var1, int var3) {
      int var4 = (int)-1339549558L ^ var3;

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

   private static void oc() {
      dq[0] = ob("\udacb\uebf2㵝\uf34e┇䍮ꘗ\uf463節纈\ue068".toCharArray(), 72060L, 1149548586);
      dq[(int)1L] = ob("縥곪䭮蠡肠闐덵\ue824헺\udfad긪\ue252諜㿘峗긼캔န\ud852ਸ਼ꞔƛ㟵ﴙ⩸跈抟邉⣈㿚\uf58c虑".toCharArray(), 39071L, (int)581471121L);
      dq[2] = ob("䜬ᰘ㨁蛪酃畣탷Γ⿐\uf452⩨ᦣ좣涾ᔕ二".toCharArray(), 77591L, (int)904176203L);
      dq[(int)3L] = ob("䤓♱렁筄⯂纟㤘튎\uda84쉱\uedfe띫ꂥ磜楪阮苞뭲ﷻÿꅲ뉐\ue5a4䉟纖䖸\uf57dڞ\ua8dfꊐＰ\uec9a劎求咞䀀䃈ᓁ".toCharArray(), 16732L, -1602791232);
   }
}
