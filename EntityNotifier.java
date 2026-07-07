import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;

public class EntityNotifier extends Module {
   private final SettingGroup gV = this.settings.getDefaultGroup();
   private final SettingGroup jZ = this.settings.createGroup("ESP");
   private final Setting<Set<EntityType<?>>> tK = this.gV
      .add(((Builder)((Builder)new Builder().name("entities")).description("Entity Notifier")).defaultValue(new EntityType[]{EntityType.PLAYER}).build());
   private final Setting<List<String>> pU = this.gV
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                  .name("whitelist"))
               .description("White List"))
            .build()
      );
   private final Setting<Boolean> bB = this.gV
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("disconnect-on-found"))
                  .description("Tự out game khi phát hiện entity."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<List<String>> sA = this.gV
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                  .name("disable-modules"))
               .description("Tắt các module này khi phát hiện entity (nhập tên module)."))
            .build()
      );
   private final Setting<List<SoundEvent>> ld;
   private final Setting<Boolean> Gk;
   private final Setting<ShapeMode> cP;
   private final Setting<Boolean> H;
   private final Setting<SettingColor> cJ;
   private final Setting<SettingColor> ec;
   private final Setting<Integer> nd;
   private long oF;
   private static final long sV = 500L;
   private final Color iH;
   private final Color jq;
   private static String[] DR = new String[(int)28L];

   public EntityNotifier() {
      super(StudentAddon3.Df, "entity-notifier", "Alert when entity appears.");
      SettingGroup var10001 = this.gV;
      meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder)((meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder)new meteordevelopment.meteorclient.settings.SoundEventListSetting.Builder()
            .name("alert-sounds"))
         .description("Sounds to play when entity is found.");
      SoundEvent[] var10003 = new SoundEvent[(int)1L];
      var10003[0] = SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
      this.ld = var10001.add(var10002.defaultValue(var10003).build());
      this.Gk = this.jZ
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("esp"))
                     .description("Vẽ box quanh entity."))
                  .defaultValue(Boolean.valueOf((boolean)((int)1L))))
               .build()
         );
      this.cP = this.jZ
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("shape-mode"))
                     .description("Cách render box."))
                  .defaultValue(ShapeMode.Both))
               .build()
         );
      this.H = this.jZ
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("tracers"))
                     .description("Vẽ line từ màn hình tới entity."))
                  .defaultValue(true))
               .build()
         );
      this.cJ = this.jZ
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("player-color"))
                  .description("Màu ESP cho player."))
               .defaultValue(new SettingColor((int)255L, (int)0L, (int)0L, (int)255L))
               .build()
         );
      this.ec = this.jZ
         .add(
            ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                     .name("mob-color"))
                  .description("Màu ESP cho mob."))
               .defaultValue(new SettingColor(255, 160, (int)0L, 255))
               .build()
         );
      this.nd = this.jZ
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                           .name("fill-opacity"))
                        .description("Độ trong suốt của fill box."))
                     .visible(() -> this.cP.get() != ShapeMode.Lines))
                  .defaultValue(40))
               .range(0, (int)255L)
               .sliderMax(255)
               .build()
         );
      this.oF = 0L;
      this.iH = new Color();
      this.jq = new Color();
   }

   @EventHandler
   private void lq(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null && this.mc.player != null) {
         long g = System.currentTimeMillis();
         if (g - this.oF >= 500L) {
            for (Entity e : this.mc.world.getEntities()) {
               if (e != this.mc.player && ((Set)this.tK.get()).contains(e.getType())) {
                  if (e instanceof PlayerEntity b) {
                     String a = b.method_5477().getString();
                     if (((List)this.pU.get()).contains(a)) {
                        continue;
                     }

                     this.ls(a + "");
                  } else {
                     this.ls(e.getType().getName().getString() + "");
                  }

                  for (SoundEvent c : (List)this.ld.get()) {
                     this.mc.player.method_5783(c, 1.0F, 1.0F);
                  }

                  this.oF = g;

                  for (String d : (List)this.sA.get()) {
                     Modules.get()
                        .getAll()
                        .stream()
                        .filter(bx -> (boolean)(bx.name.equalsIgnoreCase(d) && bx.isActive() ? (int)1L : (int)0L))
                        .forEach(Module::toggle);
                  }

                  if ((Boolean)this.bB.get()) {
                     this.mc.execute(() -> {
                        if (this.mc.getNetworkHandler() != null) {
                           this.toggle();
                           this.mc.getNetworkHandler().getConnection().disconnect(Text.literal("Entity found - auto disconnect"));
                        }
                     });
                  }
                  break;
               }
            }
         }
      }
   }

   @EventHandler
   private void lr(Render3DEvent event) {
      if (this.mc.world != null && this.mc.player != null) {
         if ((Boolean)this.Gk.get() || (Boolean)this.H.get()) {
            for (Entity g : this.mc.world.getEntities()) {
               if (g != this.mc.player
                  && ((Set)this.tK.get()).contains(g.getType())
                  && !(g instanceof PlayerEntity a && ((List)this.pU.get()).contains(a.method_5477().getString()))) {
                  SettingColor f = g instanceof PlayerEntity ? (SettingColor)this.cJ.get() : (SettingColor)this.ec.get();
                  this.iH.set(f);
                  this.jq.set(f);
                  this.jq.a = (Integer)this.nd.get();
                  if ((Boolean)this.H.get()) {
                     double b = g.getX();
                     double c = g.getY() + g.getHeight() / 2.0;
                     double d = g.getZ();
                     h.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, b, c, d, this.iH);
                  }

                  if ((Boolean)this.Gk.get()) {
                     Box e = g.method_5829();
                     h.renderer.box(e.minX, e.minY, e.minZ, e.maxX, e.maxY, e.maxZ, this.jq, this.iH, (ShapeMode)this.cP.get(), (int)0L);
                  }
               }
            }
         }
      }
   }

   private void ls(String message) {
      this.mc.player.method_7353(Text.literal(a), (boolean)((int)0L));
   }

   private static CallSite lw(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"Mob found: "};
   }

   private static CallSite lx(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "Player found: ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      lz();
   }

   private static String ly(char[] var0, long var1, int var3) {
      int var4 = 787640707 ^ var3;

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

   private static void lz() {
      DR[0] = ly("禾쌽녂䤎。\uf514ᤆ痙僁瓞횤缏\ue68cఠ\u19cf美䍫䅥剼㋟Ḑࣜ끭隔\udbd3東\uf354褚껽繋".toCharArray(), 55799L, (int)622906031L);
      DR[1] = ly("ᨚ붟\uf11f첺◐孧蘦텁緧풼甀ꉛ䊆盝".toCharArray(), 44334L, (int)1055013603L);
      DR[2] = ly("仁㣯䴇쭏\uede0\uf58b㕟\u1bf4䷌".toCharArray(), 63694L, (int)-136119763L);
      DR[3] = ly("\ue7c5\uf88fꦖ樲촐\uebde츦뛡袓䤝튓㍙໕ଚ졬".toCharArray(), 45856L, -1819330848);
      DR[4] = ly("\uf53cꆰ냶窇⛥\uf0e2㷠貸ﮨ줾譋봺ᬫ뢍羍蚨虜謵磸\uf692\u135b\uf4b1깶\ue7bd॓ḁ藺".toCharArray(), 10840L, (int)1452138893L);
      DR[(int)5L] = ly("먥ិ㝳ჷ䩐烀䒫㻐툽\u0ffc".toCharArray(), 21566L, -1897682123);
      DR[6] = ly("൴冀뛿ｍ䭪꡶\u0e3eﶫ\ue173♯\ue32b龇暽뻴ᵮ藨\uf0d8㐖仜ꕗ砹퉹蔋ဖ쌨\ue964ϛ䭲껯㚟鰸蠐죝ੑ醟퍙".toCharArray(), 61237L, (int)508400913L);
      DR[7] = ly("诉汷慆\ue552ᔓ躿뭢≼믥谡眵䁹".toCharArray(), 43135L, (int)-903669907L);
      DR[8] = ly("Ⲅ钘\uf701￠턺릫\udbc0귚렊竝薇ⓐ睲삢\uebf8闠묬혳湚".toCharArray(), 96998L, -2028587056);
      DR[9] = ly("돭燡\u1977ྯ摻䵄⋇㤧㓭聇\ue2d5쵏Ỏↁ遾궦졗蹃뙽".toCharArray(), 70475L, (int)2051163808L);
      DR[(int)10L] = ly("\udc51瘿튋̷댡\uec97毣䰖⨝⇹".toCharArray(), 63339L, 292791318);
      DR[11] = ly("\ue081卍\ueb9b䙡鶠퇥⺩ટ塞⠳\uf57e僺乑ﲩ媷磛損ଵ㇟㷫曤グ䏷輭뷫躱".toCharArray(), 48804L, (int)-901903816L);
      DR[12] = ly("ㇵ䲙梿\uf68f튢\uf5c6\uec8e쯟歟ꆵ蜵ᯋ쾒\udb50錜䌡".toCharArray(), 49640L, (int)-547721174L);
      DR[(int)13L] = ly("ᄔ᪢翱룫雼멝ꊋ\ue5a1駾ঌⱽফㄾ嵀꛷庡".toCharArray(), 66757L, (int)323537777L);
      DR[14] = ly("祛\ue962삈廬騮㉩⌊헂蚅貲㐺\u0b4a\ue8c2苘ẽ".toCharArray(), 71583L, -1372353013);
      DR[15] = ly(
         "訊蚀䁇\uf05fᬿ쟞㯍쥧ꏧ\uf454見휚⢀祥弟᱑䲺◌䯛默큜፶䯞\ud887徰翺\ue68bꙛ溴揖⛘밑\uda54\uf340܍㤗㍏仃⡎\ue00f谒ᣁ\uf253䄒攎嗏퀊氕묜㬕䶗䲐Ꚓ䱂ퟒ\udc12緕କ".toCharArray(), 69643L, (int)-44780050L
      );
      DR[16] = ly("툼荘\ue13f嫇ꀵ④뵒㻏ᶼ僰卪Ṇꢎ쏣▞㗷碰턟ߚ⩗얪噎雟갷狟橗༎鴶텈Ⴆ낑".toCharArray(), 46201L, -1870484194);
      DR[17] = ly("ූ\u18fc닎峹㦳ꝕ壦\ue9f6\ued09㴸\uf184⾓佟踈ᬰꌻộ幩㟋㪱".toCharArray(), 64048L, -339475232);
      DR[(int)18L] = ly("⋊뭽ᐃ뮜\udda0\uf7df鷭".toCharArray(), 78090L, -456958125);
      DR[(int)19L] = ly("\u180e핤\uf8b2".toCharArray(), 55995L, 547662755);
      DR[20] = ly("䄶屨㡚坋ୢ쯂\ueca6ᕞ\ue24f\u0de4⪾鰖".toCharArray(), 24116L, -1234418010);
      DR[(int)21L] = ly("\uf481畭洇鏱Ꞙ\ue568؍屘罈퉣\u0ace荈".toCharArray(), 70570L, (int)285625520L);
      DR[(int)22L] = ly("큟鷴驋ӌ嗋틃䪶ᇘ\u0b8bꕔ걟쪫싥陷뇖躟㲬統\udfd3꿧늖봵\u0a37䓸陰ኛ\ueb1e葑鿈औ߫鵦┎".toCharArray(), 59541L, (int)-1988775635L);
      DR[23] = ly("\uf111겿Է싖︀ᡬ셻⦙쀧䋽\uf712\uf5a9俕련䔍".toCharArray(), 96851L, (int)-1049781452L);
      DR[24] = ly("痕䯷☚\udad6ְ플ጫ\udfcc".toCharArray(), 77672L, -1429400700);
      DR[(int)25L] = ly("\u0ba1咖\u0896".toCharArray(), 36768L, (int)-301963735L);
      DR[(int)26L] = ly("촛릌缘霆欆坠Ḋ\ued30퐺".toCharArray(), 9350L, -1916666519);
      DR[(int)27L] = ly("ᡡ㥈껜⭯\uda83撚ͳꗱ齬\udb57襪".toCharArray(), 47162L, 1179625486);
   }
}
