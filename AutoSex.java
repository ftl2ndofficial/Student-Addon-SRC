import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.util.math.Vec3d;

public class AutoSex extends Module {
   private final SettingGroup gH = this.settings.getDefaultGroup();
   private final Setting<Set<EntityType<?>>> gh = this.gH
      .add(
         ((Builder)((Builder)new Builder().name("entities")).description("Entity cần follow và troll."))
            .defaultValue(new EntityType[]{EntityType.PLAYER})
            .build()
      );
   private final Setting<List<String>> I = this.gH
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                  .name("whitelist"))
               .description("Tên player không bị troll."))
            .build()
      );
   private final Setting<Double> fj = this.gH
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("stop-distance"))
               .description("Khoảng cách dừng lại khi đến gần entity."))
            .defaultValue(2.0)
            .min(0.5)
            .sliderMax(10.0)
            .build()
      );
   private final Setting<Boolean> qO = this.gH
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("silent-rotation"))
                  .description("Xoay hướng server-side, client nhìn hướng cũ."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> fk = this.gH
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("sneak-spam"))
                  .description("Spam sneak khi đến gần entity."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> zu = this.gH
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("sneak-interval"))
                  .description("Tick giữa mỗi lần sneak/unsneak."))
               .defaultValue((int)3L))
            .range(1, 20)
            .sliderRange(1, 20)
            .build()
      );
   private int uR = (int)0L;
   private boolean pb = (boolean)((int)0L);
   private float rY = 0.0F;
   private float fO = 0.0F;
   private float xC = 0.0F;
   private float Ag = 0.0F;
   private boolean xJ = (boolean)((int)0L);
   private static String[] hh = new String[(int)14L];

   public AutoSex() {
      super(StudentAddon3.Df, "auto-sex", "Suspicious.");
   }

   private void eF(boolean value) {
      this.mc.options.sneakKey.setPressed(a);
      this.pb = a;
   }

   public void onDeactivate() {
      this.mc.options.forwardKey.setPressed((boolean)((int)0L));
      this.eF((boolean)((int)0L));
      this.uR = (int)0L;
      if (this.xJ && this.mc.player != null) {
         this.mc.player.method_36456(this.xC);
         this.mc.player.method_36457(this.Ag);
         this.mc.player.field_6241 = this.xC;
      }

      this.xJ = (boolean)((int)0L);
   }

   @EventHandler
   private void eG(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         Entity b = this.eI();
         if (b == null) {
            this.mc.options.forwardKey.setPressed((boolean)((int)0L));
            this.eF((boolean)((int)0L));
            this.uR = (int)0L;
            if (this.xJ) {
               this.mc.player.method_36456(this.xC);
               this.mc.player.method_36457(this.Ag);
               this.mc.player.field_6241 = this.xC;
               this.xJ = false;
            }
         } else {
            double c = this.mc.player.method_5739(b);
            Vec3d d = this.mc.player.method_33571();
            Vec3d e = b.method_73189().add(0.0, b.getHeight() / 2.0, 0.0);
            double f = e.x - d.x;
            double g = e.y - d.y;
            double h = e.z - d.z;
            double i = Math.sqrt(f * f + h * h);
            float j = (float)Math.toDegrees(Math.atan2(-f, h));
            float k = (float)(-Math.toDegrees(Math.atan2(g, i)));
            if (c > (Double)this.fj.get()) {
               if ((Boolean)this.qO.get()) {
                  if (!this.xJ) {
                     this.xC = this.mc.player.method_36454();
                     this.Ag = this.mc.player.method_36455();
                  }

                  this.rY = j;
                  this.fO = k;
                  this.xJ = true;
                  this.mc.player.method_36456(j);
                  this.mc.player.field_6241 = j;
                  this.mc.options.forwardKey.setPressed(true);
               } else {
                  this.xJ = false;
                  this.mc.player.method_36456(j);
                  this.mc.player.field_6241 = j;
                  this.mc.options.forwardKey.setPressed((boolean)((int)1L));
               }
            } else {
               this.mc.options.forwardKey.setPressed(false);
               if (this.xJ) {
                  this.mc.player.method_36456(this.xC);
                  this.mc.player.method_36457(this.Ag);
                  this.mc.player.field_6241 = this.xC;
                  this.xJ = false;
               }
            }

            if ((Boolean)this.fk.get() && c <= (Double)this.fj.get() + 3.0) {
               this.uR += (int)1L;
               if (this.uR >= (Integer)this.zu.get()) {
                  this.eF((boolean)(!this.pb ? (int)1L : false));
                  this.uR = (int)0L;
               }
            } else {
               this.eF((boolean)((int)0L));
               this.uR = (int)0L;
            }
         }
      }
   }

   @EventHandler
   private void eH(Send event) {
      if ((Boolean)this.qO.get() && this.xJ) {
         if (this.mc.player != null) {
            if (b.packet instanceof PlayerMoveC2SPacket a && a.changesLook()) {
               b.packet = new Full(
                  a.getX(this.mc.player.method_23317()),
                  a.getY(this.mc.player.method_23318()),
                  a.getZ(this.mc.player.method_23321()),
                  this.rY,
                  this.fO,
                  a.isOnGround(),
                  a.horizontalCollision()
               );
               this.mc.player.method_36456(this.xC);
               this.mc.player.method_36457(this.Ag);
               this.mc.player.field_6241 = this.xC;
            }
         }
      }
   }

   private Entity eI() {
      if (this.mc.world != null && this.mc.player != null) {
         Entity d = null;
         double e = Double.MAX_VALUE;

         for (Entity c : this.mc.world.getEntities()) {
            if (c != this.mc.player
               && ((Set)this.gh.get()).contains(c.getType())
               && !(c instanceof PlayerEntity a && ((List)this.I.get()).contains(a.method_5477().getString()))) {
               double b = this.mc.player.method_5739(c);
               if (b < e) {
                  e = b;
                  d = c;
               }
            }
         }

         return d;
      } else {
         return null;
      }
   }

   static {
      eK();
   }

   private static String eJ(char[] var0, long var1, int var3) {
      int var4 = 1845416724 ^ var3;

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

   private static void eK() {
      hh[(int)0L] = eJ("삋䟻瀭\ued00ᡒ⼀없麤\uf3ab揞荧犫䬈끄\uf210긨괰⯛\udeb3ᚒ虴⻖鿿₾蛸넎넠⑱⧞夺䚹胑鹞ₒ뻐ￇ唍ᅉ覎눁".toCharArray(), 14923L, 1052311634);
      hh[1] = eJ("ⓗ懧䏀⤋㤥姃㝯숾攍\uf07f䍾楰췅㟻Ჰᐨ㽽淟빕ꊿ냡\ud9a5硑똛뙱Ⱅ".toCharArray(), 80626L, (int)1550218501L);
      hh[(int)2L] = eJ("洳朥鮳\uedda掜좔편隢嶍᜶ꪫ௴裴㖆뫞雞≧\uebdfₒ应䟙⸙믶ْ\ue192ꡍ⏓猫熧\uf791".toCharArray(), 81603L, 814282820);
      hh[(int)3L] = eJ("ﰷꤐ訿㈞̸軩⊪ꎭ疑흽틺\ueadb塧ꛂ㵱".toCharArray(), 38465L, -1947334042);
      hh[(int)4L] = eJ("Ⰱ韋黟ᕗ䵡⛹ꭗ폜⋼".toCharArray(), 58410L, 38337546);
      hh[5] = eJ("㱔ᯘ육◰儦掺曮ꅈ\udb8f玭컢洸ၧ稝\uf3c2믈噰뤽ʩꓝ䣑\uee54慜꾐歭챕婉\ue3b5墙譼\uf774骱".toCharArray(), 92331L, (int)1194275344L);
      hh[6] = eJ("\ued9b㗰䂸\ue82bྭ\uf37e槾诨ᄏ汘\ud925".toCharArray(), 307L, (int)-41171227L);
      hh[7] = eJ("犠꿅ꊎ럆賁塚힓袌".toCharArray(), 98106L, -1115893941);
      hh[8] = eJ("솫휕풝䊓\uf481㭡\ud8ff㝤ᩌ䗬䌄舨譹".toCharArray(), 64937L, (int)1343316628L);
      hh[(int)9L] = eJ("\uedc3뚹\u1afe劲⻠鰼駖⠴佫吇ま軭\uf413舳셒ᐠꒌ㏱몀\u0ff3칷鑁㢬\uf3d0Դ캑샰".toCharArray(), 10724L, (int)-1877014042L);
      hh[10] = eJ("䤉헛幓\uf8d2屭ᇊ涖\ue321L钘\uf6b8⸭햝扱".toCharArray(), 3313L, 530805903);
      hh[11] = eJ("첢\uedda굆ᆌ䊰뒬コ照".toCharArray(), 92574L, (int)1707005353L);
      hh[12] = eJ("敦祤觧\uf48e\uf31f잷\uffde惌淵㗮㆞듘\uf50a胝\udd58\ue42a\uf6c9⛞爩鳒ћ璚팚绷숸稕匳㒾㴲㌋诞\ue5b1撃⾏괌\ue043⚄\u2fdfϭ⁉䐋ഝ넍ꮖ㺑".toCharArray(), 70180L, (int)1164802462L);
      hh[13] = eJ("稙\uf0edသ⣂툭웪\uf2dd놟ﳻ⮔".toCharArray(), 48701L, (int)-1130765279L);
   }
}
