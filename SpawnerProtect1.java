import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class SpawnerProtect1 extends Module {
   private final SettingGroup eD = this.settings.getDefaultGroup();
   private final Setting<Integer> zj = this.eD
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("spawner-range")).description("Range to scan for spawners around player.")).defaultValue(16))
            .range((int)1L, (int)50L)
            .sliderRange(1, 50)
            .build()
      );
   private final Setting<Boolean> Eg = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-disconnect"))
                  .description("Disconnect when finished."))
               .defaultValue(true))
            .build()
      );
   private final Setting<List<String>> aW = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                  .name("whitelist"))
               .description("Players allowed nearby."))
            .build()
      );
   private final Setting<Boolean> Aw = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("proximity-skip"))
                  .description("Skip mining if an unknown player is within proximity range."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Double> vq = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("proximity-range"))
               .description("If proximity-skip ON: skip mining if player is within this range."))
            .defaultValue(20.0)
            .range(1.0, 100.0)
            .sliderRange(1.0, 100.0)
            .build()
      );
   private final Setting<Double> j = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("loot-range"))
               .description("Range to pick up items (blocks)."))
            .defaultValue(6.0)
            .range(1.0, 20.0)
            .sliderRange(1.0, 20.0)
            .build()
      );
   private final Setting<List<Item>> FQ = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                  .name("store-items"))
               .description("Only these items will be moved into Ender Chest."))
            .build()
      );
   private final Setting<List<Item>> Fb = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                  .name("drop-items"))
               .description("Items to drop while looting."))
            .build()
      );
   private final Setting<Boolean> pe = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-loot"))
                  .description("Enable item looting."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> aD = this.eD
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("enable-store"))
                  .description("Enable storing items into Ender Chest."))
               .defaultValue(true))
            .build()
      );
   private final Setting<Integer> dm = this.eD
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("ender-chest-range")).description("Range to search for Ender Chest. 0 = skip store."))
               .defaultValue((int)16L))
            .range(0, 50)
            .sliderRange((int)0L, 50)
            .build()
      );
   private SpawnerProtect CO = SpawnerProtect.sz;
   private final List<BlockPos> pj = new ArrayList<>();
   private int jS = 0;
   private int uP = (int)0L;
   private int nX = 0;
   private static final int BO = 5;
   private BlockPos jz = null;
   private int Ed = (int)0L;
   private static String[] pf = new String[26];

   public SpawnerProtect1() {
      super(StudentAddon3.tq, "spawner-protect", "Protects spawners from unknown players.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.CO = SpawnerProtect.sz;
         this.uP = (int)0L;
         this.pj.clear();
         this.jS = 0;
         this.nX = 0;
         this.jz = null;
         this.Ed = (int)0L;
      }
   }

   public void onDeactivate() {
      this.to();
   }

   @EventHandler
   private void tc(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.CO == SpawnerProtect.EO && this.mc.currentScreen != null && this.uP < 3) {
            this.mc.player.closeScreen();
            this.uP += (int)1L;
         }

         if (this.CO == SpawnerProtect.EO) {
            this.tg();
         } else if (this.CO == SpawnerProtect.dC) {
            this.ti();
         } else {
            int var10000 = this.Ed;
            this.Ed += (int)1L;
            if (var10000 >= 20) {
               this.Ed = 0;
               if (this.CO == SpawnerProtect.sz) {
                  if (!this.td()) {
                     return;
                  }

                  if (this.mc.currentScreen != null) {
                     this.mc.player.closeScreen();
                  }

                  this.CO = SpawnerProtect.xH;
               }

               switch (this.CO) {
                  case xH:
                     this.tf();
                     break;
                  case my:
                     this.tj();
               }
            }
         }
      }
   }

   private boolean td() {
      if (this.mc.player != null && this.mc.world != null) {
         for (PlayerEntity a : this.mc.world.method_18456()) {
            if (a != this.mc.player && !((List)this.aW.get()).contains(a.getGameProfile().name())) {
               return true;
            }
         }

         return false;
      } else {
         return (boolean)((int)0L);
      }
   }

   private boolean te() {
      if (this.mc.player != null && this.mc.world != null) {
         for (PlayerEntity a : this.mc.world.method_18456()) {
            if (a != this.mc.player && !((List)this.aW.get()).contains(a.getGameProfile().name()) && a.method_5739(this.mc.player) <= (Double)this.vq.get()) {
               return (boolean)((int)1L);
            }
         }

         return false;
      } else {
         return (boolean)((int)0L);
      }
   }

   private void tf() {
      this.pj.clear();
      this.jS = (int)0L;
      this.jz = null;
      BlockPos d = this.mc.player.method_24515();
      int e = (Integer)this.zj.get();
      double f = Double.MAX_VALUE;

      for (BlockPos c : BlockPos.iterate(d.add(-e, -e, -e), d.add(e, e, e))) {
         if (this.mc.world.getChunkManager().method_12123(c.method_10263() >> 4, c.method_10260() >> 4)) {
            if (this.mc.world.method_8320(c).method_26204() == Blocks.SPAWNER) {
               this.pj.add(c.toImmutable());
            }

            if (this.mc.world.method_8320(c).method_26204() == Blocks.ENDER_CHEST) {
               double a = (Integer)this.dm.get() * (Integer)this.dm.get();
               double b = c.method_19770(this.mc.player.method_73189());
               if (b <= a && b < f) {
                  f = b;
                  this.jz = c.toImmutable();
               }
            }
         }
      }

      this.pj.sort(Comparator.comparingDouble(ax -> ax.method_19770(this.mc.player.method_73189())));
      if (!this.pj.isEmpty()) {
         this.nX = 0;
         if ((Boolean)this.Aw.get() && this.te()) {
            this.CO = this.pe.get() ? SpawnerProtect.dC : SpawnerProtect.my;
         } else {
            this.CO = SpawnerProtect.EO;
         }
      }
   }

   private void tg() {
      if ((Boolean)this.Aw.get() && this.te()) {
         this.to();
         this.CO = this.pe.get() ? SpawnerProtect.dC : SpawnerProtect.my;
      } else if (this.jS >= this.pj.size()) {
         this.tf();
         if (this.pj.isEmpty()) {
            this.nX++;
            if (this.nX >= 5) {
               this.tn();
               this.mc.options.sneakKey.setPressed((boolean)((int)0L));
               this.CO = this.pe.get() ? SpawnerProtect.dC : SpawnerProtect.my;
            }
         } else {
            this.nX = (int)0L;
            this.jS = 0;
         }
      } else {
         BlockPos a = this.pj.get(this.jS);
         if (!this.mc.world.method_22340(a)) {
            this.jS++;
         } else if (this.mc.player.method_5707(Vec3d.ofCenter(a)) > 20.0) {
            this.tm(a);
         } else {
            this.mc.options.sneakKey.setPressed(true);
            this.tl();
            this.tp(a);
            this.mc.interactionManager.updateBlockBreakingProgress(a, this.th(a));
            this.mc.player.method_6104(Hand.MAIN_HAND);
            if (this.mc.world.method_8320(a).method_26215()) {
               this.jS++;
               this.tn();
            }
         }
      }
   }

   private Direction th(BlockPos pos) {
      Vec3d b = this.mc.player.method_33571();
      Vec3d c = Vec3d.ofCenter(a);
      Vec3d d = b.subtract(c);
      double e = Math.abs(d.x);
      double f = Math.abs(d.y);
      double g = Math.abs(d.z);
      if (f >= e && f >= g) {
         return d.y > 0.0 ? Direction.UP : Direction.DOWN;
      } else if (e >= g) {
         return d.x > 0.0 ? Direction.EAST : Direction.WEST;
      } else {
         return d.z > 0.0 ? Direction.SOUTH : Direction.NORTH;
      }
   }

   private void ti() {
      this.mc.player.closeScreen();
      double h = (Double)this.j.get();
      ItemEntity i = null;
      double j = Double.MAX_VALUE;

      for (Entity c : this.mc.world.getEntities()) {
         if (c instanceof ItemEntity b && ((List)this.FQ.get()).contains(b.getStack().getItem())) {
            double a = b.method_73189().distanceTo(this.mc.player.method_73189());
            if (a < h && a < j) {
               j = a;
               i = b;
            }
         }
      }

      if (i == null) {
         this.tn();
         this.CO = SpawnerProtect.my;
      } else if (j > 2.5) {
         this.tp(i.method_24515());
         this.mc.options.forwardKey.setPressed(true);
      } else {
         this.tn();

         for (int g = 0; g < this.mc.player.method_31548().method_5439(); g++) {
            ItemStack e = this.mc.player.method_31548().method_5438(g);
            if (!e.isEmpty() && ((List)this.Fb.get()).contains(e.getItem())) {
               int f = -1;

               for (int d = 0; d < this.mc.player.field_7512.slots.size(); d++) {
                  if (((Slot)this.mc.player.field_7512.slots.get(d)).inventory == this.mc.player.method_31548()
                     && ((Slot)this.mc.player.field_7512.slots.get(d)).getIndex() == g) {
                     f = d;
                     break;
                  }
               }

               if (f != -1) {
                  this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, f, 1, SlotActionType.THROW, this.mc.player);
               }
            }
         }
      }
   }

   private void tj() {
      if ((Boolean)this.aD.get() && this.jz != null) {
         if (this.mc.player.method_5707(Vec3d.ofCenter(this.jz)) > 16.0) {
            this.tm(this.jz);
         } else {
            this.tp(this.jz);
            this.tn();
            if (!(this.mc.player.field_7512 instanceof GenericContainerScreenHandler e)) {
               this.mc
                  .interactionManager
                  .interactBlock(this.mc.player, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofCenter(this.jz), Direction.UP, this.jz, false));
            } else {
               int f = e.getRows() * 9;

               for (int b = f; b < e.field_7761.size(); b++) {
                  if (e.method_7611(b).hasStack()) {
                     ItemStack a = e.method_7611(b).getStack();
                     if (((List)this.FQ.get()).contains(a.getItem())) {
                        this.mc.interactionManager.clickSlot(e.field_7763, b, 0, SlotActionType.QUICK_MOVE, this.mc.player);
                     }
                  }
               }

               for (int d = (int)0L; d < f; d++) {
                  if (e.method_7611(d).hasStack() && e.method_7611(d).inventory == this.mc.player.method_31548()) {
                     ItemStack c = e.method_7611(d).getStack();
                     if (((List)this.FQ.get()).contains(c.getItem())) {
                        this.mc.interactionManager.clickSlot(e.field_7763, d, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
                     }
                  }
               }

               this.mc.player.closeScreen();
               this.tk();
            }
         }
      } else {
         if ((Boolean)this.Eg.get()) {
            this.mc.player.networkHandler.getConnection().disconnect(Text.literal("SpawnerProtect: No Ender Chest found"));
            this.toggle();
         } else {
            this.tk();
         }
      }
   }

   private void tk() {
      if ((Boolean)this.Eg.get()) {
         this.mc.player.networkHandler.getConnection().disconnect(Text.literal("SpawnerProtect"));
      }

      this.toggle();
   }

   private void tl() {
      for (int b = 0; b < 9; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.isIn(ItemTags.PICKAXES)) {
            this.mc.player.method_31548().setSelectedSlot(b);
            break;
         }
      }
   }

   private void tm(BlockPos pos) {
      this.tp(a);
      this.mc.options.forwardKey.setPressed((boolean)((int)1L));
   }

   private void tn() {
      this.mc.options.forwardKey.setPressed((boolean)((int)0L));
   }

   private void to() {
      this.tn();
      this.mc.options.sneakKey.setPressed(false);
      if (this.mc.interactionManager != null) {
         this.mc.interactionManager.cancelBlockBreaking();
      }
   }

   private void tp(BlockPos pos) {
      Vec3d b = this.mc.player.method_33571();
      Vec3d c = Vec3d.ofCenter(a);
      Vec3d d = c.subtract(b);
      double e = Math.toDegrees(Math.atan2(-d.x, d.z));
      double f = Math.toDegrees(-Math.asin(d.y / d.length()));
      this.mc.player.method_36456((float)e);
      this.mc.player.method_36457((float)f);
   }

   static {
      ts();
   }

   private static String tr(char[] var0, long var1, int var3) {
      int var4 = (int)-1251718049L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void ts() {
      pf[0] = tr("勘宭춵Σﰹ牖⋊놂昦䞞".toCharArray(), 55748L, (int)-898694791L);
      pf[(int)1L] = tr("\ud91bᙓ䴦\udaeaስ渧ᴛꥨ䢌櫽尽⼄톎㽿菱\ude97㧵\ue07f摲ꓛᖐ퀐힘鏃撱熕鲸㯱".toCharArray(), 31375L, -1703215950);
      pf[2] = tr("硣襧蒐쓫妗↘\uf82f瑃׳ꪰ컜負ߧ약".toCharArray(), 91141L, (int)-1138967383L);
      pf[3] = tr("\uf045걟焓诽〣ш컋\udc1c顿᭶ꔘ᧺".toCharArray(), 38404L, -2046137032);
      pf[4] = tr("酪뤍◰䮿筙嵔\uf033⠌\udcbc噈减挺砩篓쯫㒍蔇鹟솹\ue509鯳ð솷䚪뛒狲\ud914헰颩飓辞ﺏ띎᱈\uf48b\ueede豞Ⰾ컙".toCharArray(), 69485L, -741404269);
      pf[5] = tr("\ue124櫓䷇䥳\uf6ab씡쇦狤鎪".toCharArray(), 18655L, 1506192339);
      pf[(int)6L] = tr("ᚲ饀槼\udfc7濃ﻭ쪧ﻡȉ猘".toCharArray(), 25537L, -930765726);
      pf[(int)7L] = tr("略窢\udc80蘄譀ꃯ\udf22ᚨ䱭䈌哹讀蝒積願煰鬇⏹\u242d\uf5a7\ue51c梂瓰ﹲ娯믬\ue81eꍞ킏沰웋ꨑ\ue00c墕醊ﾏ\ueac4ｎ翓Ვ낓".toCharArray(), 98666L, 376706518);
      pf[(int)8L] = tr("장⦱曫횸鹲䩂凔\ue77a䣝ﷻ튡\u05cf\uf309塎Ҫ".toCharArray(), 20906L, -1183700015);
      pf[(int)9L] = tr("ꄣᐭ鍫卸㖡氐ꢄ癪齙꾘㬐嬨㦩".toCharArray(), 23964L, (int)766003092L);
      pf[10] = tr("ະ┌ᇘ웘연앿锂嗸Щꮝ藃ྌ㙆菿㒛㘏\ue5b8鿔\uf662咲䃱\udbc6\uf65e䧿غㄓ圕뵼놶砎胗漑".toCharArray(), 4398L, (int)1454932601L);
      pf[(int)11L] = tr("罗纍\u18ae\ue3ed\ue078崠줮\uda4c휺哆\ufded䍂悰鮘şᬆᣂ疔씟뉄㤞\uf734啘苃ᙓ괿ꥻ뱕ꂸธ닭ꝿ婯蚅\udd97ᗘ蠈⫋".toCharArray(), 67195L, (int)-1876135638L);
      pf[12] = tr(
         "阏苜⩷䈇䵄䷢稯눙곰็镉뭛ꯤ铛\ue4ceཎ谞꧓칋\ua6fd鬶粻\ueb59퓈⬷찝截騳\uf4fc㕄蔻魍\ue188Ṃ厅᥇\ue4da뎌硚⸏Ñ\u0bd1闞ћ鑏囂ꅖῆ揔䘜ꄎ鄆⌜ꆇꉗ㣑速\ude1a檔".toCharArray(), 54998L, (int)-1045799338L
      );
      pf[13] = tr("癇躵༌ṛ匥檰惯싓齧ㅲ\ueb68劺塀⸚睺".toCharArray(), 17915L, (int)-1629429333L);
      pf[14] = tr("婝溂\ud87a\u0bac귱䠡ﱗ樄ቫ盐䱀ퟅ獹\u0ffeﯺ".toCharArray(), 6702L, 416337934);
      pf[(int)15L] = tr("쇩㔿赎椑歺\uf448咂暣\udeb1릖⹋".toCharArray(), 69079L, (int)-2027024852L);
      pf[(int)16L] = tr("碑밮湵ꝸ\uf519齅ㅋⷈ\ueabc\ue69e镮ⶪ嗬㥼\uf3c6쏏㟺ꕐ쪠右\uf7f1碓ず႒馪䈿䠹ᝳ⨹䎬꾪⾑䃂ן杂\ued5e攜Ⱄᾍ税屜仙씙\ue55b䞓녏⼋롁".toCharArray(), 8285L, -987823039);
      pf[(int)17L] = tr("覸푟ꥼ棙כּ새誾맃\udb3b \uf0f9".toCharArray(), 58869L, (int)-583548831L);
      pf[18] = tr("\ue7ad䨿禞䆚\ue534㕹嵦샒ㅎ㑺ᖮ账櫹\ue7aa會哬\uf4d8蛦竳뉛甹芟쀴ᯚ럘或ၱ\ue2a9湙ⱻ恾퇶䀞녕輝襟笸̛閂\ue89a\udecf홛뤽㹓윙玌퍊ు".toCharArray(), 34690L, (int)-524770273L);
      pf[19] = tr("䈊糹\ueb8b뺙㽸틠쫞샶\ue818媌㦲✻됀虒渡\ud84b\u1779귕ꨕ痝".toCharArray(), 47365L, (int)823989533L);
      pf[(int)20L] = tr("쇵樋쒧ﾆ䌁য\u0ffd圇잛瞱䭣玄\ue7ebᡘ춻昏캜燰\udc1e푁뼞梬ꖱ".toCharArray(), 13129L, (int)849975971L);
      pf[21] = tr("녂ꌷ｢⍫딌젘ꖷ\uee46壓鄀᛫뵲ᘁ펮ꔴ쵖텂\ua7f1ḕ뻑⥌ﱕ玭ᅔ៕\ue749ޛ侖õг虷\uf131ᶁ쥑㌊퐅褖狝퉒䨞㦃៚ᤉᮋ\ueb07뮎㰏麘꒑➁蒟\ue91e歐ǝꄃ\ude97ⓑ灎㋛⡍㾟롓す蠚\ue072".toCharArray(), 16957L, 150904633);
      pf[22] = tr("䘬獘퍱♌쯉揣\uf789\ueb2a\ueabbꓽ⃚\uf538\uf756槨᧠\udfff嶲♖ꇱ뫞蕍栽ळᯛ댐".toCharArray(), 64963L, 1776428936);
      pf[23] = tr("\uf46d\uf6eb䈮굾\uf1c6⪠ᡕ爯⾜䉚藎勢\uf4be\uee5cﭰ璘ଜ".toCharArray(), 43142L, -1575764076);
      pf[(int)24L] = tr("\ud97d\ue8cf녲싈瘒Ⱡእ\u0fe7怸暴ᚫ藊꒭㏻".toCharArray(), 29011L, -1323688346);
      pf[25] = tr("ߋㆹᴖ\ue8a0\ueb60抢䲌鰯␜髒냏半ˏ巛\ude24唏껐쟶轚惞뙰승岻䲭⨞罘\ue937̺熭홋㮞\ue5b9厃錀揕䯏".toCharArray(), 62375L, -128132520);
   }
}
