import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AutoMine1 extends Module {
   private final SettingGroup nT = this.settings.getDefaultGroup();
   private final SettingGroup ff = this.settings.createGroup("Target Positions");
   private final Setting<Integer> DG = this.ff
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("switch-delay")).description("Ticks to wait before switching to next block.")).defaultValue((int)5L))
            .min(0)
            .sliderMax((int)20L)
            .build()
      );
   private final Setting<AutoMine> fS = this.nT
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("mode"))
                  .description("Normal: mines block you look at. Pos: mines fixed coordinates."))
               .defaultValue(AutoMine.v))
            .build()
      );
   private final Setting<Boolean> iU = this.nT
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Rotate server-side toward the target block before mining."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> tb = this.nT
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("client-look"))
                  .description("Also rotate client camera visually."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<List<String>> md = this.ff
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                     .name("positions"))
                  .description("List of block positions to mine. Format: x,y,z"))
               .defaultValue(new ArrayList()))
            .build()
      );
   private final Setting<Keybind> ll = this.ff
      .add(
         ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                     .name("add-pos-key"))
                  .description("Press this key to add the block you're looking at to the positions list."))
               .defaultValue(Keybind.none()))
            .action(this::ds)
            .build()
      );
   private BlockPos oo = null;
   private Direction fn = null;
   private int zN = 0;
   private int xV = 0;
   private static String[] cG = new String[17];

   public AutoMine1() {
      super(StudentAddon3.Df, "Auto-Mine", "Simulates holding left click to mine blocks.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.zN = 0;
      }
   }

   @EventHandler
   private void dk(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.fS.get() == AutoMine.v) {
            this.dl();
         } else {
            this.dm();
         }
      }
   }

   private void dl() {
      if (this.mc.crosshairTarget != null && this.mc.crosshairTarget.getType() == Type.BLOCK) {
         BlockHitResult a = (BlockHitResult)this.mc.crosshairTarget;
         BlockPos b = a.getBlockPos();
         Direction c = a.getSide();
         if (this.mc.world.method_8320(b).method_26215()) {
            this.mc.options.attackKey.setPressed(false);
            this.oo = null;
            this.fn = null;
         } else {
            boolean d = (boolean)(!b.equals(this.oo) ? (int)1L : (int)0L);
            if (d != 0) {
               this.dr();
               this.oo = b;
               this.fn = c;
               this.mc.interactionManager.attackBlock(b, c);
            }

            this.dn(b, c);
         }
      } else {
         this.dr();
      }
   }

   private void dm() {
      List<String> a = (List<String>)this.md.get();
      if (!a.isEmpty()) {
         if (this.zN >= a.size()) {
            this.zN = (int)0L;
         }

         if (this.xV > 0) {
            this.xV -= (int)1L;
         } else {
            BlockPos b = this.dq(a.get(this.zN));
            if (b == null) {
               this.zN++;
            } else if (this.mc.world.method_8320(b).method_26215()) {
               this.dr();
               this.oo = null;
               this.fn = null;
               this.xV = (Integer)this.DG.get();
               this.zN += (int)1L;
            } else {
               Direction c = this.dp(b);
               boolean d = !b.equals(this.oo);
               if (d) {
                  this.dr();
                  this.oo = b;
                  this.fn = c;
                  this.mc.interactionManager.attackBlock(b, c);
               }

               this.dn(b, c);
            }
         }
      }
   }

   private void dn(BlockPos pos, Direction side) {
      if ((Boolean)this.iU.get()) {
         Vec3d a = Vec3d.ofCenter(d);
         double b = Rotations.getYaw(a);
         double c = Rotations.getPitch(a);
         Rotations.rotate(b, c, (int)50L, () -> this.do(d, e));
         if ((Boolean)this.tb.get()) {
            this.mc.player.method_36456((float)b);
            this.mc.player.method_36457((float)c);
         }
      } else {
         this.do(d, e);
      }
   }

   private void do(BlockPos pos, Direction side) {
      this.mc.options.attackKey.setPressed(true);
      this.mc.interactionManager.updateBlockBreakingProgress(a, b);
      this.mc.player.method_6104(Hand.MAIN_HAND);
   }

   private Direction dp(BlockPos pos) {
      Vec3d b = this.mc.player.method_33571();
      Vec3d c = Vec3d.ofCenter(a);
      double d = b.x - c.x;
      double e = b.y - c.y;
      double f = b.z - c.z;
      double g = Math.abs(d);
      double h = Math.abs(e);
      double i = Math.abs(f);
      if (h >= g && h >= i) {
         return e > 0.0 ? Direction.UP : Direction.DOWN;
      } else if (g >= i) {
         return d > 0.0 ? Direction.EAST : Direction.WEST;
      } else {
         return f > 0.0 ? Direction.SOUTH : Direction.NORTH;
      }
   }

   private BlockPos dq(String s) {
      try {
         String[] a = c.trim().split(",");
         return new BlockPos(Integer.parseInt(a[(int)0L].trim()), Integer.parseInt(a[1].trim()), Integer.parseInt(a[2].trim()));
      } catch (Exception b) {
         return null;
      }
   }

   private void dr() {
      if (this.oo != null) {
         this.mc.interactionManager.cancelBlockBreaking();
         this.mc.options.attackKey.setPressed(false);
      }

      this.oo = null;
      this.fn = null;
   }

   public void onDeactivate() {
      this.dr();
      this.zN = 0;
   }

   private void ds() {
      if (this.mc.crosshairTarget != null && this.mc.crosshairTarget.getType() == Type.BLOCK) {
         BlockPos a = ((BlockHitResult)this.mc.crosshairTarget).getBlockPos();
         String b = "" + a.method_10263() + a.method_10264() + a.method_10260();
         List<String> c = new ArrayList<>((Collection<? extends String>)this.md.get());
         c.add(b);
         this.md.set(c);
         this.info(b + "", new Object[(int)0L]);
      }
   }

   private static CallSite du(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"Added position: "};
   }

   private static CallSite dv(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{",", null};
      var10004[(int)1L] = ",";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      dx();
   }

   private static String dw(char[] var0, long var1, int var3) {
      int var4 = (int)631857633L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void dx() {
      cG[(int)0L] = dw("憿䮛즾\ue242獐⾭ﺧ撨ᐩ嚔躪͆뢣\uf5f3来辿".toCharArray(), 70713L, 1140047150);
      cG[(int)1L] = dw(
         "쎠랥␇ﬄ쓿ꪥ껚ﷷ\uf6f0\udd3e룞椄쎈뚄蠞챋⩖\udc59ꚗ㚷烐㏷ꨢ㎷뒽窟⏜刳\uecf3橜芵ꗿ똈귖玛逘街䕈Ǟ찃癆\ue2c0䢑\ueb46긃版﵎ꓞ첄㶟陆提䖜\udf4b\u1316ᶒ膙ꮋἑ恈㖕㿉엗ᦐ䜯ﴲ㝎ន䴵겶亚탱".toCharArray(),
         12942L,
         (int)1477535033L
      );
      cG[(int)2L] = dw("\uf695䎼늻䝌哉ፘ⣗埱骹".toCharArray(), 89899L, (int)-777153028L);
      cG[(int)3L] = dw("躾◪眦ﲆ槠砈".toCharArray(), 89619L, (int)1110766852L);
      cG[4] = dw("רּ촎ੈ⦞\uf658䉄子虉蒻".toCharArray(), 47605L, -497556392);
      cG[(int)5L] = dw("ཛྷ䤠椸虮㥯搉╍፧淵쪴䴠ᄞ迏ᖽ愬ꯃ캳ྺ㸙꺛\ue447\ue9b2畣㹗謔箐ﳰ䯐徼鄼ꀪ\ueb31ퟒࢷ嶅큐둞堕\ue712듎ﾐ轌ꪈ횟聚梖槗壘熜쿝⫑\uecdc帛繏⋒䡞\ue3d6䪜ᡎ룞♏簑".toCharArray(), 65965L, (int)1479672922L);
      cG[6] = dw("⤭\uf1da竧\u0db2䓛鉶Ｂ쟺涌߯䫆嶐\u2060ⷙ挗텁纗魹顲晖契欋\ue4de≴썐ꜰ㴽⥐\ue05c쯩闱\uf51f쪚ঀ㔀윎湇唕毒袐祜Đ࿉\uf555".toCharArray(), 86496L, (int)-1262637889L);
      cG[7] = dw("✸뮈蝑剈酷鞍蕓刘ߊ\uf6fe\u2d2e⹂胨猝攽㻺课͞ጀ͖芖↤墠줖黬컺ﭲ秖訒꒺첾軋뒙糙顅萊\ue446蕋᠆鳅ᑄ鯖\uf5dc沀伀".toCharArray(), 81189L, 56547452);
      cG[8] = dw("藘◘룜㗈깡퍡䜖掯롧踊懷㲯톥ꈒ悐꺜".toCharArray(), 22372L, -2081562942);
      cG[(int)9L] = dw("汄쨨⍣觊".toCharArray(), 35291L, -1812407573);
      cG[(int)10L] = dw("ꮻ\uf24fএ\udc3a氪\ue1e9㨫\ue3bb\ue587Ӕ\udd85".toCharArray(), 74138L, 687652426);
      cG[11] = dw("ⱹ\ue3c4⌖꿋⎯\ude3d渫㛣覉ⶣ兛\uf4b2".toCharArray(), 91461L, (int)-1541383230L);
      cG[12] = dw("ᕟ옜舢Ίᜒᯂㄯ년뒩溛₌鎞Ⓨ\uf140㳍⒆\u0016⤶\uab17⺃╳仢돿Ս푾荙囋起阛\uecdd쐫샞ཌ焈僋䣏⁎鲅\ued42渀湟窆\ud91a㔍䢙\uf70bထ\u1ccd䴕尕⋟⬞͒ᱜﳑ앐껒".toCharArray(), 25673L, (int)1229400773L);
      cG[(int)13L] = dw("\uf2a3퉝祡ດ罞ꄧᲈ\uee13\u1affﲝࠫ藯\ue23dѓ路囚Ő\uf38b\u0b7a⋘ᴵ꧐⮓Ꭵ폿왻\ue5c9吲桭⢨쳟ဳ\ue416ᨈ\u1941".toCharArray(), 31423L, (int)1236720222L);
      cG[(int)14L] = dw("ꢛ뤍帾\ue79e䟷\u008a\ue895循ꤣ詜꾳".toCharArray(), 46796L, (int)263131915L);
      cG[(int)15L] = dw("嚾ሞ럁\uf6b7\uddee╘\u1cc9䠿Ȯኅ\uf435﵈餗휏罿툠搣높筏귞△琓ܭ\uf3ff\uf20a渐刺\ude72廗飓\udffbꢑ塚띧訔\u0a5d쇙瓞졛鉝굘C剗檒愀햗".toCharArray(), 47815L, (int)100126910L);
      cG[(int)16L] = dw("兲".toCharArray(), 46388L, -56749107);
   }
}
