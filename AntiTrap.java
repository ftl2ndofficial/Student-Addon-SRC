import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.entity.EntityAddedEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;

public class AntiTrap extends Module {
   private final SettingGroup ei = this.settings.getDefaultGroup();
   private final Setting<Boolean> yz = this.ei
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("remove-existing")).description("Remove existing trap entities when enabled."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> FS = this.ei
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("prevent-spawn")).description("Prevent new trap entities from spawning.")).defaultValue(true))
            .build()
      );
   private final Setting<Boolean> bT = this.ei
      .add(((Builder)((Builder)((Builder)new Builder().name("armor-stands")).description("Target armor stands.")).defaultValue(true)).build());
   private final Setting<Boolean> nF = this.ei
      .add(((Builder)((Builder)((Builder)new Builder().name("chest-minecarts")).description("Target chest minecarts.")).defaultValue(true)).build());
   private static String[] wF = new String[(int)11L];

   public AntiTrap() {
      super(StudentAddon3.tq, "Antitrap", "");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         if ((Boolean)this.yz.get()) {
            this.bN();
         }
      }
   }

   @EventHandler
   private void bL(EntityAddedEvent event) {
      if ((Boolean)this.FS.get()) {
         Entity b = a.entity;
         if (this.bO(b)) {
            b.discard();
         }
      }
   }

   @EventHandler
   private void bM(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null) {
         if (this.mc.player.field_6012 % (int)20L == 0) {
            List<Entity> c = new ArrayList<>();

            for (Entity a : this.mc.world.getEntities()) {
               if (this.bO(a)) {
                  c.add(a);
               }
            }

            for (Entity b : c) {
               b.discard();
            }
         }
      }
   }

   private void bN() {
      if (this.mc.world != null) {
         List<Entity> c = new ArrayList<>();

         for (Entity a : this.mc.world.getEntities()) {
            if (this.bO(a)) {
               c.add(a);
            }
         }

         for (Entity b : c) {
            b.discard();
         }

         if (!c.isEmpty()) {
            Object[] var10002 = new Object[(int)1L];
            var10002[(int)0L] = c.size();
            this.info("Removed %d trap entities", var10002);
         }
      }
   }

   private boolean bO(Entity entity) {
      if (a == null) {
         return false;
      } else {
         EntityType<?> b = a.getType();
         if ((Boolean)this.bT.get() && b == EntityType.ARMOR_STAND) {
            return (boolean)((int)1L);
         } else {
            return (boolean)(this.nF.get() && b == EntityType.CHEST_MINECART ? (int)1L : (int)0L);
         }
      }
   }

   static {
      bQ();
   }

   private static String bP(char[] var0, long var1, int var3) {
      int var4 = -1803542520 ^ var3;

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

   private static void bQ() {
      wF[(int)0L] = bP("鞀㜄둓䌜ⰳ凂萂\u082f\udb58⧍뇮欫䬎䁌ꉮ혯쑸쭑\uf1a2\ue7beⲩ᎔畓溄".toCharArray(), 94914L, (int)245056310L);
      wF[1] = bP("츻틟ꎪ锚漉䗍闯\uf277".toCharArray(), 59498L, (int)-1127274562L);
      wF[2] = bP("".toCharArray(), 84490L, 308808620);
      wF[3] = bP("\udc10쮙랗\udea0傘蔢傛䒞鵵ຈ\uf119\uda9a\ue94e嵋ꛝ".toCharArray(), 80588L, 411823575);
      wF[(int)4L] = bP("\uee7a\uf710ᣳ\ue754ᐘ曐蠃\ue05a録瀀৩䒛풥㛣䅉".toCharArray(), 14319L, (int)170199829L);
      wF[(int)5L] = bP("獀ޙ롺즅잫ꗩ䘻Ჟ䰐纬ờឋ驘掯低뽿汐狸굝鮃莵꜁䗿ꆚ칉㒿\udad8؉共㓰뾟\ud8ec辆\ued96嘕⨙\udd95\ue859浈⧙".toCharArray(), 9999L, -191733598);
      wF[(int)6L] = bP("몚㷈幵밤\uf15b麑迿✼횒伸ᆬ뀏ࣞ卐並ﮁ폟Ȟ\uf1dbꓥ㕪螆ﭑ".toCharArray(), 83329L, -279993797);
      wF[7] = bP("蛸占\ue278진糐쁹蓾鼖䂚\uef22럵푩㕌Ἦ懺櫞깓䨛嘩郝".toCharArray(), 86754L, (int)370700548L);
      wF[(int)8L] = bP("颫䩷\ud997\ue1f4ߥ駱襅\uf38b\ue37dᨧ鎞\uf3ec".toCharArray(), 44604L, (int)-1516857630L);
      wF[9] = bP("Ḳ㕤쎯ᶬ莂㍈殶㲂樤庠埼쪟聅髃ę䴯匂삥샻ů秞\udcd0媱롫⊗椫\ue273촚\ued0d䄝\ue648㝷萙騏泂\udf86῀觎회궛\ue5d9黉酑".toCharArray(), 86755L, 326904136);
      wF[10] = bP("럐ꃣ\ue467䠱윑郻Ћ໊蔯\ue10b厞\ueedc\u0a50".toCharArray(), 19163L, (int)1384881992L);
   }
}
