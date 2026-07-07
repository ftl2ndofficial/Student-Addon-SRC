import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.entity.SortPriority;
import meteordevelopment.meteorclient.utils.entity.TargetUtils;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class StudentAura1 extends Module {
   private final SettingGroup xQ = this.settings.getDefaultGroup();
   private final SettingGroup lE = this.settings.createGroup("Crit");
   private final SettingGroup cb = this.settings.createGroup("Bypass");
   private final Setting<Double> DY = this.xQ
      .add(((Builder)((Builder)new Builder().name("range")).description("Attack range.")).defaultValue(3.1).min(1.0).sliderMax(10.0).build());
   private final Setting<Double> hZ = this.xQ
      .add(((Builder)((Builder)new Builder().name("wall-range")).description("Through-wall range.")).defaultValue(0.0).min(0.0).sliderMax(10.0).build());
   private final Setting<Set<EntityType<?>>> iV;
   private final Setting<SortPriority> b;
   private final Setting<Boolean> DC;
   private final Setting<Boolean> dk;
   private final Setting<Boolean> qV;
   private final Setting<StudentAura> zQ;
   private final Setting<Double> lm;
   private final Setting<Boolean> uD;
   private final Setting<Boolean> kA;
   private final Setting<Boolean> jg;
   private final Setting<Double> fe;
   private final Setting<Boolean> zY;
   private final Setting<Boolean> hx;
   private final Setting<Boolean> jQ;
   private final Setting<Boolean> eR;
   private final List<Entity> FV;
   private float Ek;
   private float bs;
   private Entity mY;
   private int ja;
   private int CU;
   private static final int BR = 1;
   private static String[] fA = new String[(int)36L];

   public StudentAura1() {
      super(StudentAddon3.fB, "Student-Aura", "Better Kill Aura.");
      SettingGroup var10001 = this.xQ;
      meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)new meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder()
            .name("targets"))
         .description("Entities to attack.");
      EntityType[] var10003 = new EntityType[1];
      var10003[(int)0L] = EntityType.PLAYER;
      this.iV = var10001.add(var10002.defaultValue(var10003).build());
      this.b = this.xQ
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("priority"))
                  .defaultValue(SortPriority.ClosestAngle))
               .build()
         );
      this.DC = this.xQ
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("only-weapon"))
                     .description("Only attack with sword/axe in hand."))
                  .defaultValue(false))
               .build()
         );
      this.dk = this.xQ
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("pause-on-use"))
                     .description("Pause while using item."))
                  .defaultValue(false))
               .build()
         );
      this.qV = this.xQ
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("lock-target"))
                     .description("Giữ nguyên target cho đến khi chết hoặc ra ngoài range."))
                  .defaultValue(true))
               .build()
         );
      this.zQ = this.xQ
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("rotate"))
                     .description("Khi nào rotate về phía target."))
                  .defaultValue(StudentAura.sQ))
               .build()
         );
      this.lm = this.xQ
         .add(
            ((Builder)((Builder)((Builder)new Builder().name("rotate-fov")).description("Góc tầm nhìn tối đa (độ) để rotate."))
                  .defaultValue(180.0)
                  .min(1.0)
                  .max(180.0)
                  .sliderMax(180.0)
                  .visible(() -> (boolean)(this.zQ.get() != StudentAura.ci ? (int)1L : false)))
               .build()
         );
      this.uD = this.xQ
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                           .name("rotate-client"))
                        .description("Xoay camera phía client (nhìn thấy được)."))
                     .defaultValue(Boolean.valueOf((boolean)((int)1L))))
                  .visible(() -> (boolean)(this.zQ.get() != StudentAura.ci ? true : (int)0L)))
               .build()
         );
      this.kA = this.xQ
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("ignore-creative"))
                     .description("Ignore creative mode players."))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .build()
         );
      this.jg = this.lE
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("smart-crit"))
                     .description("Only attack when can deal critical hit."))
                  .defaultValue(true))
               .build()
         );
      this.fe = this.lE.add(((Builder)new Builder().name("attack-cooldown")).defaultValue(0.9).min(0.5).sliderMax(1.0).build());
      this.zY = this.lE
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("auto-jump"))
                     .description("Auto jump to get critical hits."))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .build()
         );
      this.hx = this.cb
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("drop-sprint"))
                     .description("Stop sprinting before hit to get crits."))
                  .defaultValue(true))
               .build()
         );
      this.jQ = this.cb
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("return-sprint"))
                     .description("Re-enable sprint after hit."))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .build()
         );
      this.eR = this.cb
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("shield-breaker"))
                     .description("Silent swap to axe to break shields."))
                  .defaultValue(true))
               .build()
         );
      this.FV = new ArrayList<>();
      this.mY = null;
      this.ja = 0;
      this.CU = 0;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.Ek = this.mc.player.method_36454();
         this.bs = this.mc.player.method_36455();
         this.ja = 0;
         this.CU = 0;
      }
   }

   public void onDeactivate() {
      this.FV.clear();
      this.mY = null;
   }

   @EventHandler
   private void tO(Pre event) {
      if (this.zQ.get() == StudentAura.sQ) {
         if (this.mc.player.method_5805()) {
            if (this.mY == null) {
               this.FV.clear();
               TargetUtils.getList(this.FV, this::tT, (SortPriority)this.b.get(), (int)10L);
               if (this.FV.isEmpty()) {
                  return;
               }

               this.mY = this.FV.getFirst();
            }

            this.tQ(this.mY);
            if ((Boolean)this.uD.get()) {
               this.mc.player.method_36456(this.Ek);
               this.mc.player.method_36457(this.bs);
            }

            Rotations.rotate(this.Ek, this.bs);
         }
      }
   }

   @EventHandler
   private void tP(Pre event) {
      if (this.mc.player.method_5805()) {
         if (!(Boolean)this.dk.get() || !this.mc.player.method_6115()) {
            if (!(Boolean)this.DC.get() || this.tU()) {
               if (this.ja > 0) {
                  this.ja--;
               } else {
                  this.FV.clear();
                  TargetUtils.getList(this.FV, this::tT, (SortPriority)this.b.get(), 10);
                  if (this.FV.isEmpty()) {
                     this.mY = null;
                     this.CU = (int)0L;
                  } else {
                     if (this.mY == null || !this.FV.contains(this.mY) || !(Boolean)this.qV.get()) {
                        this.mY = this.FV.getFirst();
                     }

                     Entity b = this.mY;
                     this.tQ(b);
                     if (this.CU > 0) {
                        this.CU -= (int)1L;
                     } else if (this.tR(b)) {
                        this.CU = (int)1L;
                        switch ((StudentAura)this.zQ.get()) {
                           case sQ:
                              this.tS(b);
                              this.ja = (int)11L;
                              break;
                           case eB:
                              if ((Boolean)this.uD.get()) {
                                 this.mc.player.method_36456(this.Ek);
                                 this.mc.player.method_36457(this.bs);
                              }

                              Rotations.rotate(this.Ek, this.bs, 50, (boolean)((int)0L), () -> {
                                 this.tS(b);
                                 this.ja = (int)7L;
                              });
                              break;
                           case ci:
                              this.tS(b);
                              this.ja = (int)11L;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void tQ(Entity target) {
      Vec3d b = a.method_73189().add(0.0, a.getEyeHeight(a.getPose()) * 0.9, 0.0);
      float c = (float)(Math.toDegrees(Math.atan2(b.z - this.mc.player.method_23321(), b.x - this.mc.player.method_23317())) - 90.0);
      double d = Math.sqrt(Math.pow(b.x - this.mc.player.method_23317(), 2.0) + Math.pow(b.z - this.mc.player.method_23321(), 2.0));
      float e = (float)(-Math.toDegrees(Math.atan2(b.y - (this.mc.player.method_23318() + this.mc.player.method_18381(this.mc.player.method_18376())), d)));
      this.Ek = c;
      this.bs = MathHelper.clamp(e, -90.0F, 90.0F);
   }

   private boolean tR(Entity target) {
      if (!(Boolean)this.jg.get()) {
         return true;
      }

      if (this.mc.player.method_7261(0.5F) < ((Double)this.fe.get()).floatValue()) {
         return false;
      }

      if (this.mc.player.method_24828()) {
         if ((Boolean)this.zY.get()) {
            this.mc.player.method_6043();
         }

         return (boolean)((int)0L);
      } else {
         return this.mc.player.method_18798().y < 0.0;
      }
   }

   private void tS(Entity target) {
      if ((Boolean)this.eR.get() && d instanceof PlayerEntity c && c.method_6039()) {
         int b = this.tV();
         if (b != (int)-1L) {
            int a = this.mc.player.method_31548().getSelectedSlot();
            this.mc.getNetworkHandler().method_52787(new UpdateSelectedSlotC2SPacket(b));
            this.mc.interactionManager.attackEntity(this.mc.player, d);
            this.mc.player.method_6104(Hand.MAIN_HAND);
            this.mc.getNetworkHandler().method_52787(new UpdateSelectedSlotC2SPacket(a));
            return;
         }
      }

      boolean e = this.mc.player.method_5624();
      if (e && (Boolean)this.hx.get()) {
         this.mc.player.method_5728((boolean)((int)0L));
         this.mc.getNetworkHandler().method_52787(new ClientCommandC2SPacket(this.mc.player, Mode.STOP_SPRINTING));
      }

      this.mc.interactionManager.attackEntity(this.mc.player, d);
      this.mc.player.method_6104(Hand.MAIN_HAND);
      if (e && (Boolean)this.hx.get() && (Boolean)this.jQ.get()) {
         this.mc.player.method_5728((boolean)((int)1L));
         this.mc.getNetworkHandler().method_52787(new ClientCommandC2SPacket(this.mc.player, Mode.START_SPRINTING));
      }
   }

   private boolean tT(Entity entity) {
      if (c.equals(this.mc.player)) {
         return false;
      } else if (c instanceof ArmorStandEntity) {
         return false;
      } else if (!(c instanceof LivingEntity a)) {
         return (boolean)((int)0L);
      } else if (!a.isDead() && c.isAlive()) {
         if (!((Set)this.iV.get()).contains(c.getType())) {
            return (boolean)((int)0L);
         }

         Box e = c.method_5829();
         boolean f = PlayerUtils.isWithin(
            MathHelper.clamp(this.mc.player.method_23317(), e.minX, e.maxX),
            MathHelper.clamp(this.mc.player.method_23318(), e.minY, e.maxY),
            MathHelper.clamp(this.mc.player.method_23321(), e.minZ, e.maxZ),
            (Double)this.DY.get()
         );
         boolean g = (boolean)(this.hZ.get() > 0.0 && PlayerUtils.isWithin(c, (Double)this.hZ.get()) ? (int)1L : 0);
         if (!f && g == 0) {
            return false;
         }

         if (!PlayerUtils.canSeeEntity(c) && g == 0) {
            return (boolean)((int)0L);
         }

         if (c instanceof PlayerEntity b) {
            if ((Boolean)this.kA.get() && b.isCreative()) {
               return (boolean)((int)0L);
            }

            if (!Friends.get().shouldAttack(b)) {
               return false;
            }
         }

         return (boolean)((int)1L);
      } else {
         return false;
      }
   }

   private boolean tU() {
      ItemStack a = this.mc.player.method_6047();
      return (boolean)(!a.isIn(ItemTags.SWORDS) && !(a.getItem() instanceof AxeItem) ? (int)0L : (int)1L);
   }

   private int tV() {
      for (int a = 0; a < (int)9L; a++) {
         if (this.mc.player.method_31548().method_5438(a).getItem() instanceof AxeItem) {
            return a;
         }
      }

      return -1;
   }

   public String getInfoString() {
      return this.mY == null ? null : this.mY.method_5477().getString();
   }

   static {
      ua();
   }

   private static String tZ(char[] var0, long var1, int var3) {
      int var4 = (int)1776180004L ^ var3;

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

   private static void ua() {
      fA[0] = tZ("౹חᡎ\u0ade왒᪼멛쵄ᒎ\uf729쮵㈋൝\ue38b請옎ꗽ\ue29a秽".toCharArray(), 12241L, (int)678698746L);
      fA[(int)1L] = tZ("䀓죮籚\uec34\ued3f㥷\udbc3셒爋Ωꯊ멤恼ꐸ땛ᒫ尐䣶\udf68筚袀쏾ꖝ䍞䧔铝䒲࿒䶈\ua4cc픐".toCharArray(), 78276L, (int)-2067149678L);
      fA[(int)2L] = tZ("∊㠜잶ዒ繤죛逊\ue774爊슋ዶ\udf25Ǫ".toCharArray(), 49391L, 2029762666);
      fA[(int)3L] = tZ("꧕爫Ꞽセ績准\udd0f昽瀁慇䎯樢占㸚羽矽昑鎿䂰\uda49匓첕팾칶蝮ⲹ㺏⅔봾肚\udbba둋䉂鞞㎑펆蕂졖ᮀ".toCharArray(), 27377L, -867451511);
      fA[(int)4L] = tZ("㛣癧Ớ䢦⍏퓔䒫\ue40c潢撢雲活챂Ὴ恀".toCharArray(), 8858L, (int)1399805438L);
      fA[(int)5L] = tZ("瀐\ue508Ⰲ⠴㑫\uf16a烐캙햑㫬㎼ൎ".toCharArray(), 18807L, (int)-1785754184L);
      fA[(int)6L] = tZ("ꛪ㲴\ueed6ㅇ䞙\u16fd녮ﳔ䟱\u0015稆⒛江죨迍㓾컲".toCharArray(), 77255L, (int)1675951098L);
      fA[7] = tZ("ሯ㕂疖გ궰㧐\ued6b帑⨣\uf2cf".toCharArray(), 23164L, -1054583643);
      fA[(int)8L] = tZ("뵆내䰉ਠ\ue0f9찱娏ཽ쨯忬車".toCharArray(), 17264L, (int)-1993942398L);
      fA[9] = tZ("㋄\uf86c悢䩲姒㹪⫋䶴벲귀끏壥㳈".toCharArray(), 73569L, 1232180073);
      fA[(int)10L] = tZ("綗ꇈ趘\uea24䆖뜨⫗ٜጺ䱬㽛土﵅\u000b\ue85b\ue79f鳓\uf3b6鐛Β՞갅\uef12პ\ue581잜䒨动铰".toCharArray(), 99805L, 72584155);
      fA[11] = tZ("ꆫ㔋홲稺筛䑺洂鏎『ꡖ꙰".toCharArray(), 37127L, (int)724790441L);
      fA[12] = tZ("펮ὡ긒몦蕜覎\uf35aﾃé苼闥麫䯛퀖㺚鬧ﵰꦪ䎥僜閅艱ᔹ\udd5e삧\ud9bc\ueb3eĲ⨲晿秖\uf61e쐒熗뤈".toCharArray(), 24192L, -1445046131);
      fA[13] = tZ("蟰ꀱ᮷쇢\uf309䆩棃\uf0e5ꔛ皎䭟ￄ忸┿".toCharArray(), 47038L, (int)-551380167L);
      fA[(int)14L] = tZ("ꗟ췎绲⋬㺨\ud9c5맣纺櫉".toCharArray(), 42414L, (int)1852405498L);
      fA[15] = tZ("돜\ue304\uf682먎爷밦".toCharArray(), 76798L, -1988360646);
      fA[16] = tZ("㻔즈ሦ靬Ȼ贈炰\ue62f犑첳늻ᝋ쨫╎榗忱뎓淟\u2e7f䶏䓹\ue532걸".toCharArray(), 95009L, (int)-1189655274L);
      fA[(int)17L] = tZ("\ue5e3۰ඖ\udfab檩䣇캧ߩ㳜\u2fd8".toCharArray(), 56588L, (int)1082237812L);
      fA[18] = tZ("ꋊ꿽Ĺ턯瀂ൾ꙾鄅斑\udf15걪".toCharArray(), 40280L, (int)-28379450L);
      fA[(int)19L] = tZ("⽠瓦僊\uf542끊鸹␞蟴\uf77f\uf3ec䅊䎿娘猲묮ⷮ꣏\u2452\udd72㠧識\uf01d\u2ef4居蕹\ue418㚵첟톯\ue855⏗Ლ\ude4c꼅႑噝".toCharArray(), 2128L, -1689228537);
      fA[(int)20L] = tZ("茁㹮\uf81c뽌ሤ휸슂⎴畺奊⬟㠋씕厛換".toCharArray(), 36309L, (int)429026900L);
      fA[21] = tZ("䶠\uf8ad㕥먄\ue8a3\ue9b8썾\udf3a兩쭈\uf702楷旜盟\uf79fᲁ\uef71鱔傘".toCharArray(), 52487L, (int)-355420843L);
      fA[22] = tZ("꾍\ude02憩퐃鄲൪\uf3a2戏\uf0f2얡锧ㄑ㈌ꑋ팯嫆윾ឤ䘻翗\ue2feୄᖧ㪾柞汈\uf1fc忻㽮ಐ쒋姞瀂\uf008裄".toCharArray(), 15573L, (int)704538189L);
      fA[23] = tZ("\uf85a㭅桖銐笌믔⥒᠖".toCharArray(), 75321L, -316871397);
      fA[24] = tZ("꿤犽洫\uda7f".toCharArray(), 30548L, (int)-1400862313L);
      fA[25] = tZ("鲟⩿腎놎촤\ud8a6鞲ஓ雮₾睅뻫⛈澵\u0b7b팑㱟ᝲ\ueebf㩝\ue0f4뀑⊓⩖\udcf4핝\ue3fdᇉ괕ᰋꝷࡼ택\udad7ࣆꃓ뫖㛁몀".toCharArray(), 24400L, (int)1624133520L);
      fA[26] = tZ("툨噾럳♊쀶增뎖뺺ၽ䬻鎛ⱋ斌큵喃誾᧺\uef3a㴺쓶宙\ue6b1⚋箿䮲ꘓ핳贷\ue852ᵿ솪歷ﵛ\ud994竛봪꼄瓎슌쮆䉔".toCharArray(), 96291L, (int)199417102L);
      fA[(int)27L] = tZ("\ud820\uf8a4帮苂ಀ\uea32".toCharArray(), 4941L, 1118600869);
      fA[(int)28L] = tZ("㿸计⒋ᱣ꭫\ueedd壉춇띿乔辺㲞\t㿘ᖎ썙ؑ튙鿆\ueab7鉐䦜\ueb7e핃\uf75c嗫팹秚\uf7c8脓".toCharArray(), 7082L, -453846883);
      fA[29] = tZ("뤿㥄蠩䳟쏒珂\ue923浆ꬠ\ue1c7ꇿ͟擟踽惩骪\ueecc嵝ᱰᦗʓ綽㍆\ue2a8뱒\uedbd바\uf773嘕ḝㅽ냗냃㱅敃ᗇ菁רּ霔靇礈耈麟泅醛Ȓ牎\ued06ࣜ䔋ﵟ枙⸓᭘萑".toCharArray(), 44707L, 1868352479);
      fA[30] = tZ("☸쑼⋨戠⣩ꖡ꽥".toCharArray(), 48022L, (int)1221496452L);
      fA[(int)31L] = tZ("㢳命ݗ飏鋩劻\ue57b釲闋乪퓩븮".toCharArray(), 13911L, (int)792697752L);
      fA[32] = tZ("ꁾ\udca7\uee3aꬒ탬Ꝿ䠆\udf35쵝䣷퍍蹎騡".toCharArray(), 94040L, 1958703211);
      fA[(int)33L] = tZ("擅궆\uf12f躮\uec2a೬ބ탫栭䌝孹뽟\ud8ce苔\ueda0⨫턽嗸龼ꊣ剑䑏ㇶ좿ຑ捯㤐".toCharArray(), 35858L, -1177367135);
      fA[34] = tZ("\ue43f硈衻뾱쓢靸딄ཕ女榹".toCharArray(), 79559L, (int)341002731L);
      fA[35] = tZ("⧤\ue99a㻝פ꯳".toCharArray(), 15057L, (int)-2012446095L);
   }
}
