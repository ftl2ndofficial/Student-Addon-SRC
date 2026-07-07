import java.util.HashSet;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.KeybindSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class CrystalLegit extends Module {
   private final SettingGroup R = this.settings.getDefaultGroup();
   private final Setting<Keybind> dO = this.R
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("activate-key")).description("Hold to activate.")).defaultValue(Keybind.fromButton((int)1L))).build()
      );
   private final Setting<Double> bF = this.R
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
               .name("place-delay"))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Double> hj = this.R
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
               .name("break-delay"))
            .defaultValue(0.0)
            .min(0.0)
            .max(20.0)
            .sliderMax(20.0)
            .build()
      );
   private final Setting<Boolean> DE = this.R
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("stop-on-kill"))
                  .description("Pauses the module when a nearby player dies, then resumes after 5 seconds."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> qT = this.R
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("place-obsidian-if-missing"))
                  .description("Tự động đặt obsidian nếu block nhìn vào không phải obsidian hoặc bedrock."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   public final Setting<Boolean> ui = this.R
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("rotate"))
                  .description("Xoay nhìn về rìa trên block trước khi đặt crystal."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Double> AJ = this.R
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                     .name("rotate-fov"))
                  .description("Góc tầm nhìn tối đa (độ) để rotate."))
               .defaultValue(90.0)
               .min(1.0)
               .max(180.0)
               .sliderMax(180.0)
               .visible(this.ui::get))
            .build()
      );
   private final Setting<Boolean> ju = this.R
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("silent-rotate"))
                     .description("Chỉ gửi packet rotation, không thay đổi góc nhìn thực của player."))
                  .defaultValue(false))
               .visible(this.ui::get))
            .build()
      );
   private int ji;
   private int td;
   private final Set<PlayerEntity> FJ = new HashSet<>();
   private boolean as = false;
   private long kS = 0L;
   private static String[] qy = new String[(int)18L];

   public CrystalLegit() {
      super(StudentAddon3.fB, "CrystalLegit", "Legit crystal place & break.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.ji = 0;
         this.td = 0;
         this.FJ.clear();
         this.as = (boolean)((int)0L);
         this.kS = 0L;
      }
   }

   public void onDeactivate() {
      this.ji = 0;
      this.td = 0;
      this.FJ.clear();
      this.as = false;
      this.kS = 0L;
   }

   @EventHandler
   private void jL(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.currentScreen == null) {
         this.jM();
         if (this.as && System.currentTimeMillis() >= this.kS) {
            this.as = false;
            this.mc.player.method_7353(Text.literal("§7[§bCrystalLegit§7] §aResumed after stop-on-kill"), false);
         }

         if (!this.as) {
            if (this.jN()) {
               if (this.mc.player.method_6047().isOf(Items.END_CRYSTAL)) {
                  if ((Boolean)this.DE.get() && this.jU()) {
                     this.as = true;
                     this.kS = System.currentTimeMillis() + 5000L;
                     this.mc.player.method_7353(Text.literal("§7[§bCrystalLegit§7] §cPaused due to player death (resuming in 5s)"), (boolean)((int)0L));
                  } else {
                     this.jP();
                  }
               }
            }
         }
      }
   }

   private void jM() {
      if (this.ji > 0) {
         this.ji -= (int)1L;
      }

      if (this.td > 0) {
         this.td--;
      }
   }

   private boolean jN() {
      return ((Keybind)this.dO.get()).isPressed();
   }

   private boolean jO(BlockPos pos) {
      if (!(Boolean)this.ui.get()) {
         return true;
      }

      Vec3d b = new Vec3d(a.method_10263() + 0.5, a.method_10264() + 1.0, a.method_10260() + 0.5);
      double c = Rotations.getYaw(b);
      double d = this.mc.player.method_36454();
      double e = Math.abs(MathHelper.wrapDegrees((float)(c - d)));
      if (e > (Double)this.AJ.get()) {
         return false;
      }

      float f = (float)c;
      float g = (float)Rotations.getPitch(b);
      if ((Boolean)this.ju.get()) {
         Rotations.rotate(f, g, 0, null);
      } else {
         this.mc.player.method_36456(f);
         this.mc.player.method_36457(g);
         Rotations.rotate(f, g, (int)0L, null);
      }

      return (boolean)((int)1L);
   }

   private void jP() {
      HitResult c = this.mc.crosshairTarget;
      if (c instanceof BlockHitResult a) {
         this.jQ(a);
         this.jR(a.getBlockPos());
      } else if (c instanceof EntityHitResult b) {
         this.jS(b);
      }
   }

   private void jQ(BlockHitResult hit) {
      if (this.ji <= 0) {
         if (this.jO(c.getBlockPos())) {
            BlockPos d = c.getBlockPos();
            boolean e = (boolean)(!BlockUtil.xp(d, Blocks.OBSIDIAN) && !BlockUtil.xp(d, Blocks.BEDROCK) ? (int)0L : 1);
            if (e == 0) {
               if ((Boolean)this.qT.get()) {
                  int a = this.jV();
                  int b = this.jW();
                  if (a != -1 && b != -1) {
                     this.mc.player.method_31548().setSelectedSlot(a);
                     this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(a));
                     this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, c);
                     this.mc.player.method_6104(Hand.MAIN_HAND);
                     this.ji = ((Double)this.bF.get()).intValue();
                     this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(b));
                     this.mc.player.method_31548().setSelectedSlot(b);
                  }
               }
            } else if (this.jT(d)) {
               this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, c);
               this.mc.player.method_6104(Hand.MAIN_HAND);
               this.ji = ((Double)this.bF.get()).intValue();
            }
         }
      }
   }

   private void jR(BlockPos blockPos) {
      if (this.td <= 0) {
         BlockPos c = b.up();
         Box d = new Box(c);

         for (Entity a : this.mc.world.method_8335(null, d)) {
            if (a instanceof EndCrystalEntity) {
               this.mc.interactionManager.attackEntity(this.mc.player, a);
               this.mc.player.method_6104(Hand.MAIN_HAND);
               this.td = ((Double)this.hj.get()).intValue();
               return;
            }
         }
      }
   }

   private void jS(EntityHitResult hit) {
      if (this.td <= 0) {
         Entity b = a.getEntity();
         if (b instanceof EndCrystalEntity || b instanceof SlimeEntity) {
            this.mc.interactionManager.attackEntity(this.mc.player, b);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            this.td = ((Double)this.hj.get()).intValue();
         }
      }
   }

   private boolean jT(BlockPos pos) {
      BlockPos b = a.up();
      return (boolean)(!this.mc.world.method_22347(b)
         ? (int)0L
         : this.mc
            .world
            .method_8335(
               null,
               new Box(b.method_10263(), b.method_10264(), b.method_10260(), b.method_10263() + (int)1L, b.method_10264() + (int)2L, b.method_10260() + (int)1L)
            )
            .isEmpty());
   }

   private boolean jU() {
      if (this.mc.world == null) {
         return (boolean)((int)0L);
      }

      for (PlayerEntity a : this.mc.world.method_18456()) {
         if (a != this.mc.player && (a.method_29504() || a.method_6032() <= 0.0F) && !this.FJ.contains(a)) {
            this.FJ.add(a);
            return true;
         }
      }

      this.FJ.removeIf(ax -> (boolean)(!ax.method_29504() && ax.method_6032() > 0.0F ? (int)1L : false));
      return (boolean)((int)0L);
   }

   private int jV() {
      for (int b = (int)0L; b < (int)9L; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.isOf(Items.OBSIDIAN)) {
            return b;
         }
      }

      return (int)-1L;
   }

   private int jW() {
      for (int b = (int)0L; b < 9; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.isOf(Items.END_CRYSTAL)) {
            return b;
         }
      }

      return -1;
   }

   static {
      jZ();
   }

   private static String jY(char[] var0, long var1, int var3) {
      int var4 = 1762942733 ^ var3;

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

   private static void jZ() {
      qy[(int)0L] = jY("䰅ؓᑺ獊\ue4dd圠ꖻ桒냂큨됓".toCharArray(), 27657L, -907807365);
      qy[1] = jY("堬嫀磶\uf54fᵧ毁攉꿿냮Ꮺ槚꜖헙뀌웺俊Ⳓ".toCharArray(), 128L, -443410882);
      qy[(int)2L] = jY("䬚늾显\u1976雠﹪툣ᡉ\ue7e7\ue97d".toCharArray(), 24144L, -1199826292);
      qy[3] = jY("ꒂⶾ횣卆ᑗᐱ䥞\uede3踂䜛ꗨⶺࣿắ㟒楎\uf550\u0ca9ቨ噽킒⨗㖜泛㨴ힼ蟕踟鹨昍돎\udce4믗闅\ude5d❇膎કዿ톐窏踍턍䯝츖앜ొသ⒘꒟".toCharArray(), 99908L, (int)2119367721L);
      qy[(int)4L] = jY(
         "텀躲葊ቖ欝ำ눹\ue037\ue3da骘徚ꅏਠ먯䤽ጆ뀴垸飓許㮔刓閡卂ꨛ퍛ꩶ侴쪼ᤔ䵾ꭑ뤃嚓懌늏횙땇鿑킗豇濁ဎ악⥘⥍鷞ｇ淓䗔\ue296焔\ueede\ue64e콗竓Ồꀞ⿐㩟肗䫒㕉韜\ue0f4渡䐏⾣鶶⾲\u173d\ue2bc詥".toCharArray(), 30036L, -252971790
      );
      qy[(int)5L] = jY("\udc70揪䓩쉢昡逍\ue31dऽ魀᛬␎ￊ竡吝㙞䵓\uf6f1쾰\uf1f7瘟靚⽷♔ꜥ嘝ﳸ貵稑".toCharArray(), 83038L, 1732591699);
      qy[(int)6L] = jY("⃯⣿≫⦐ꨘ땮粳米訯空즓뻯".toCharArray(), 60975L, 1052951908);
      qy[7] = jY("ꇗ숺ꤢ↴訁㯞袞왻髦\ue8ae⺟毢렁猻蔊聃⁗걳ᤉ⥟跹襑갿쭾牘寳\uf1fe諚\ued0eᨿ照ןཌ䏁讚촆팁⇗黆헛띁㱌ꂙ顃杞降槇繚ʚ쐗\uefc4筚ፏĂ푓\ue312蟍夛尞㗙仈俘漍砟륃뭭砐퐮蔟鼢炐쮫傽뉥".toCharArray(), 11947L, -1354986207);
      qy[(int)8L] = jY("蕇㢪♥땯토躰䳻⧗̖立삦ỵ\udc7d낹ꈏ\u2066꽽⪀ሷ箿◼\ue0a4㍏띶\ud8f8셨琽⣻繯\uddf2匪渾㕌ચ옜".toCharArray(), 94226L, -528555160);
      qy[(int)9L] = jY(
         "袪矗웏㗯ꗡ\uf120肆堗扌Μ\ue1e9ꄴꦙޙᨎ\ue69d⚙Ⰿ㻳㩯\ue83f\ud8d8\ude51䛓榚ꭲ岳큏咲ꁺ攟蹋燊什ꄃ棋꽧\uf0e0쮗㻗ꭍ塌\ue958澟楒\udb95当␁킒둍쫒蒂哟⹕͜躐僛뎟⦋랗螝䇄孚㹍忲".toCharArray(), 83037L, 790789657
      );
      qy[(int)10L] = jY("\ufb07\ufdcc䋶鉖쎫솋\uf693投\ue506軽灏\uf56f똸".toCharArray(), 32942L, (int)1330506453L);
      qy[(int)11L] = jY("㗇랷\uf3c7⦠甹蟸蝨ࣽᛋ剀넎鵦\uf4fd⒃寳Ⴖꬺ▰調㸾鬭\uf22c塾煱喻".toCharArray(), 12937L, (int)2006437131L);
      qy[12] = jY("凞㶚﷿\udcea⩀㒐".toCharArray(), 90809L, -1004439940);
      qy[13] = jY("뤙㯿㲹餫䁩\udea2\u1c38⩂꓃댠뫦鷧".toCharArray(), 95260L, 1897148109);
      qy[(int)14L] = jY("Ꜵᨲ닟『鶪狮⠒ᖂ冱疠磯\u1af2".toCharArray(), 48801L, (int)-1805639351L);
      qy[15] = jY("ઠ物髇㿰誡螐ᛚ⼊ụᤈঃ".toCharArray(), 81254L, -2126548644);
      qy[(int)16L] = jY(
         "ꐟὢ蝭\uefb8鰎谆毴ᆞ呋儍쾯㪇ﵐ諸帉㝖艤\uf596\uf145탮\uf0d5䮘⨽\ueb67\u20fcﾎ៍䲺\ue099㢽ʺ蜪뼐賕繎레呜씝䲊컎獑噈㹘\u0a4f㪈䫘옟䶋㧘\ue759祥㥅ፐ\uec04휋▚쓑愗\u0099\uda9f妔ɑ롞覊妦\ueb66".toCharArray(),
         14490L,
         -1469607219
      );
      qy[(int)17L] = jY("\udea0\u0c74ො汈坮图꒔Ꚗ牭伿\ue47a岃Ⳃ\u0cbaɸ㥖絮䗰ꩤ⬊Ö襒酞㏍풻㗪\udaef꩒ၻ\uf0fbࣟ㦞ﵒ瑅⣗呉\uf6ce旌찛ᒈڞ叆꺔フ㣑畖㝖⣃Ṓ".toCharArray(), 62565L, -747880465);
   }
}
