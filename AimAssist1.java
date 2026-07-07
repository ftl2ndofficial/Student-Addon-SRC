import java.util.Random;
import java.util.Set;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.entity.EntityUtils;
import meteordevelopment.meteorclient.utils.entity.SortPriority;
import meteordevelopment.meteorclient.utils.entity.Target;
import meteordevelopment.meteorclient.utils.entity.TargetUtils;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AimAssist1 extends Module {
   private final SettingGroup ub = this.settings.getDefaultGroup();
   private final SettingGroup fa = this.settings.createGroup("Aim Speed");
   private final SettingGroup FT = this.settings.createGroup("Grim Bypass");
   private final Setting<Set<EntityType<?>>> kz = this.ub
      .add(((Builder)((Builder)((Builder)new Builder().name("entities")).description("Entities to aim at.")).defaultValue(Set.of(EntityType.PLAYER))).build());
   private final Setting<Double> eY = this.ub
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder().name("range"))
            .defaultValue(5.0)
            .min(0.0)
            .sliderRange(0.0, 10.0)
            .build()
      );
   private final Setting<Double> qe = this.ub
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder().name("fov"))
            .defaultValue(360.0)
            .min(0.0)
            .max(360.0)
            .sliderRange(0.0, 360.0)
            .build()
      );
   private final Setting<Boolean> uj = this.ub
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("ignore-walls"))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<SortPriority> lt = this.ub
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("priority"))
               .defaultValue(SortPriority.LowestHealth))
            .build()
      );
   private final Setting<Boolean> Fx = this.ub
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("lock-target"))
                  .description("Keep target until dead or out of range."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Target> ms = this.ub
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("aim-target"))
               .defaultValue(Target.Body))
            .build()
      );
   private final Setting<Boolean> vC = this.fa
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("instant-look"))
               .defaultValue(false))
            .build()
      );
   private final Setting<Double> yT = this.fa
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("speed"))
               .defaultValue(5.0)
               .min(0.0)
               .sliderRange(0.0, 20.0)
               .visible(() -> (boolean)(!this.vC.get() ? (int)1L : false)))
            .build()
      );
   private final Setting<Boolean> eM = this.FT
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("randomize-rotation"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Double> nI = this.FT
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("random-noise"))
               .defaultValue(0.5)
               .min(0.0)
               .max(3.0)
               .sliderRange(0.0, 3.0)
               .visible(this.eM::get))
            .build()
      );
   private final Setting<Double> vb = this.FT
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
               .name("max-rotation-delta"))
            .defaultValue(2.5)
            .min(0.5)
            .max(10.0)
            .sliderRange(0.5, 10.0)
            .build()
      );
   private final Random ER = new Random();
   private Entity mr;
   public float sr;
   public float rt;
   private static String[] tv = new String[(int)18L];

   public AimAssist1() {
      super(StudentAddon3.fB, "aim-assist", "Automatically aims at entities.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.mr = null;
         if (this.mc.player != null) {
            this.sr = this.mc.player.method_36454();
            this.rt = this.mc.player.method_36455();
         }
      }
   }

   public void onDeactivate() {
      this.mr = null;
   }

   public boolean aZ() {
      return (boolean)(this.mr != null ? (int)1L : (int)0L);
   }

   @EventHandler
   private void ba(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (!(Boolean)this.Fx.get()
            || this.mr == null
            || !this.mr.isAlive()
            || !PlayerUtils.isWithin(this.mr, (Double)this.eY.get())
            || !(Boolean)this.uj.get() && !PlayerUtils.canSeeEntity(this.mr)) {
            this.mr = TargetUtils.get(ax -> {
               if (!ax.isAlive()) {
                  return false;
               } else if (!PlayerUtils.isWithin(ax, (Double)this.eY.get())) {
                  return (boolean)((int)0L);
               } else if (!(Boolean)this.uj.get() && !PlayerUtils.canSeeEntity(ax)) {
                  return (boolean)((int)0L);
               } else if (ax == this.mc.player || !((Set)this.kz.get()).contains(ax.getType())) {
                  return false;
               } else {
                  return (boolean)(ax instanceof PlayerEntity && !Friends.get().shouldAttack((PlayerEntity)ax) ? (int)0L : this.bf(ax, (Double)this.qe.get()));
               }
            }, (SortPriority)this.lt.get());
         }

         if (this.mr != null) {
            float f = this.bc(this.mr);
            float g = this.bd(this.mr);
            if ((Boolean)this.eM.get()) {
               f = (float)(f + (this.ER.nextFloat() - 0.5F) * (Double)this.nI.get() * 2.0);
               g = (float)(g + (this.ER.nextFloat() - 0.5F) * (Double)this.nI.get() * 2.0);
            }

            if ((Boolean)this.vC.get()) {
               this.sr = f;
               this.rt = g;
            } else {
               float a = MathHelper.wrapDegrees(f - this.sr);
               float b = MathHelper.wrapDegrees(g - this.rt);
               float c = (float)Math.min(Math.abs(a), (Double)this.vb.get());
               float d = (float)Math.min(Math.abs(b), (Double)this.vb.get());
               this.sr = this.sr + Math.copySign(c, a);
               this.rt = this.rt + Math.copySign(d, b);
               this.rt = MathHelper.clamp(this.rt, -90.0F, 90.0F);
            }
         }
      }
   }

   @EventHandler
   private void bb(Send event) {
      if (this.mr != null && this.mc.player != null) {
         if (a.packet instanceof PlayerMoveC2SPacket) {
            this.mc.player.method_36456(this.sr);
            this.mc.player.method_36457(this.rt);
         }
      }
   }

   private float bc(Entity target) {
      Vec3d b = this.be(a);
      double c = b.x - this.mc.player.method_23317();
      double d = b.z - this.mc.player.method_23321();
      return (float)Math.toDegrees(Math.atan2(d, c)) - 90.0F;
   }

   private float bd(Entity target) {
      Vec3d b = this.be(a);
      double c = b.x - this.mc.player.method_23317();
      double d = b.y - this.mc.player.method_23320();
      double e = b.z - this.mc.player.method_23321();
      double f = Math.sqrt(c * c + e * e);
      return (float)(-Math.toDegrees(Math.atan2(d, f)));
   }

   private Vec3d be(Entity target) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lmeteordevelopment/meteorclient/utils/entity/Target; with value 2
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:85)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 00: aload 1
      // 01: fconst_1
      // 02: invokevirtual net/minecraft/entity/Entity.getLerpedPos (F)Lnet/minecraft/util/math/Vec3d;
      // 05: astore 2
      // 06: getstatic AimAssist.eJ [I
      // 09: aload 0
      // 0a: getfield AimAssist1.ms Lmeteordevelopment/meteorclient/settings/Setting;
      // 0d: invokevirtual meteordevelopment/meteorclient/settings/Setting.get ()Ljava/lang/Object;
      // 10: checkcast meteordevelopment/meteorclient/utils/entity/Target
      // 13: invokevirtual meteordevelopment/meteorclient/utils/entity/Target.ordinal ()I
      // 16: iaload
      // 17: lookupswitch 65 2 1 25 2 43
      // 30: aload 2
      // 31: dconst_0
      // 32: aload 1
      // 33: aload 1
      // 34: invokevirtual net/minecraft/entity/Entity.getPose ()Lnet/minecraft/entity/EntityPose;
      // 37: invokevirtual net/minecraft/entity/Entity.getEyeHeight (Lnet/minecraft/entity/EntityPose;)F
      // 3a: f2d
      // 3b: dconst_0
      // 3c: invokevirtual net/minecraft/util/math/Vec3d.add (DDD)Lnet/minecraft/util/math/Vec3d;
      // 3f: goto 59
      // 42: aload 2
      // 43: dconst_0
      // 44: aload 1
      // 45: aload 1
      // 46: invokevirtual net/minecraft/entity/Entity.getPose ()Lnet/minecraft/entity/EntityPose;
      // 49: invokevirtual net/minecraft/entity/Entity.getEyeHeight (Lnet/minecraft/entity/EntityPose;)F
      // 4c: f2d
      // 4d: ldc2_w 2.0
      // 50: ddiv
      // 51: dconst_0
      // 52: invokevirtual net/minecraft/util/math/Vec3d.add (DDD)Lnet/minecraft/util/math/Vec3d;
      // 55: goto 59
      // 58: aload 2
      // 59: areturn
   }

   private boolean bf(Entity entity, double fov) {
      if (b >= 360.0) {
         return (boolean)((int)1L);
      }

      Vec3d c = a.method_73189().subtract(this.mc.player.method_33571()).normalize();
      double d = Math.toDegrees(Math.atan2(c.z, c.x)) - 90.0;
      double e = -Math.toDegrees(Math.asin(c.y));
      double f = MathHelper.wrapDegrees(d - this.mc.player.method_36454());
      double g = MathHelper.wrapDegrees(e - this.mc.player.method_36455());
      return (boolean)(Math.sqrt(f * f + g * g) <= b / 2.0 ? (int)1L : false);
   }

   public String getInfoString() {
      return EntityUtils.getName(this.mr);
   }

   static {
      bj();
   }

   private static String bi(char[] var0, long var1, int var3) {
      int var4 = (int)2054737870L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void bj() {
      tv[(int)0L] = bi("뜁輖ۼ篼炵翰肣咠㕪搱脂ঘ".toCharArray(), 57060L, 1330176568);
      tv[(int)1L] = bi("ᖵⓜ면矘⁉".toCharArray(), 86686L, (int)-1339171945L);
      tv[(int)2L] = bi("ꅜ\ud7a4୰䳛ꯂ䑸䝷픍＝\ue370ż拴\u0f48팼㟊\uf796ූ샻".toCharArray(), 48990L, (int)873891150L);
      tv[3] = bi("酷蜃螋姴⟖挴띚䥾".toCharArray(), 75644L, 1654052957);
      tv[4] = bi("ᄩ\ude24髬ᩛ\u2d2b굘ස廁练㯠㡍兺".toCharArray(), 12592L, -1013233243);
      tv[(int)5L] = bi("ꕜﳴꡎ\uedac\u1ad8\uf0e4膢䛞얛䂞\ua7e6控។ᇭ毟\ue9e6祜몢\uf49e컲䦁抵觳\uf279㯬쬰ﺊ沖典膮뛰".toCharArray(), 52278L, (int)1812917061L);
      tv[(int)6L] = bi("聫쬚ᨫ㦗ࣷ흵쳫⡒焍".toCharArray(), 50934L, 994767738);
      tv[7] = bi("㖋찤㓧ꔋ曇袡期❍쓯푨㠮踫燪ጳ䷊ꩶ峷ڕ욲ꗒ縵៱⣾潘屉❙們㈮鐫䄝ựㇹ蕋嚗痏\ue41d곐鮀꺈".toCharArray(), 31668L, 1567692096);
      tv[(int)8L] = bi("揶㋎聴".toCharArray(), 18071L, (int)628845032L);
      tv[(int)9L] = bi("擻釘贆谾\ue336껰ꓒꆖ짿䉀蔑ꦵቁ咋\ueabb퓃䱧⾶".toCharArray(), 72972L, (int)173880242L);
      tv[(int)10L] = bi("骡꿜鬶\uee76ᒢ攆\ud88d纐鎻慄".toCharArray(), 69233L, (int)-844458883L);
      tv[(int)11L] = bi("`鹩\udbc7愶黢鈖楛鲴".toCharArray(), 7463L, (int)-347213039L);
      tv[12] = bi("ˡ⍡考ம鼥⢧ힿ皷\uf518ﶚ䔽".toCharArray(), 38998L, (int)-2043443306L);
      tv[13] = bi("羹윏\ueb51\udbb7뚵ᒫ\udf9a뼢ᴷ᱆歵篤".toCharArray(), 5724L, (int)1531454192L);
      tv[14] = bi("É歈됿铺衍卶ꍍ\ue696帨ࣻ".toCharArray(), 15164L, (int)1485031096L);
      tv[(int)15L] = bi("ኘ㗒䀙풸憁\ud9b9끧籵챿蕚⍺".toCharArray(), 58426L, -383384924);
      tv[16] = bi("宍狇Ǿᬺ㤊ꏌڛꈄ쟮楽\uefb4\uea5b妽\uf556\u0a12뒟\uf7d9謏ⴼ".toCharArray(), 9501L, (int)152840298L);
      tv[17] = bi("㈗亱\uf102\udb3a鞐".toCharArray(), 78595L, (int)-1373996546L);
   }
}
