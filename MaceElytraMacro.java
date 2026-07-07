import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.Rotations;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class MaceElytraMacro extends Module {
   private final SettingGroup rk = this.settings.getDefaultGroup();
   private final SettingGroup hN = this.settings.createGroup("Rotation");
   private final Setting<Double> Cu = this.rk
      .add(((Builder)((Builder)new Builder().name("range")).description("Range to detect entities.")).defaultValue(4.0).min(1.0).sliderMax(10.0).build());
   private final Setting<Integer> AV = this.rk
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("re-equip-delay"))
                  .description("Ticks to wait before re-equipping elytra after attack."))
               .defaultValue((int)5L))
            .min(0)
            .sliderMax((int)40L)
            .build()
      );
   private final Setting<List<Item>> oR;
   private final Setting<Set<EntityType<?>>> sB;
   private final Setting<Boolean> ew;
   private final Setting<Boolean> Ft;
   private int eT;
   private int DV;
   private Entity mb;
   private static String[] yG = new String[(int)15L];

   public MaceElytraMacro() {
      super(StudentAddon3.fB, "Mace-Elytra-Macro", "Support pvp mace with elytra");
      SettingGroup var10001 = this.rk;
      meteordevelopment.meteorclient.settings.ItemListSetting.Builder var10002 = (meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
            .name("attack-items"))
         .description("Items to use for attacking (uses first match found in hotbar).");
      Item[] var10003 = new Item[1];
      var10003[(int)0L] = Items.MACE;
      this.oR = var10001.add(var10002.defaultValue(var10003).build());
      var10001 = this.rk;
      meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder var2 = (meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)new meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder()
            .name("entities"))
         .description("Entities to target.");
      EntityType[] var3 = new EntityType[(int)1L];
      var3[(int)0L] = EntityType.PLAYER;
      this.sB = var10001.add(var2.defaultValue(var3).build());
      this.ew = this.hN
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("rotate"))
                     .description("Rotate toward target before attacking."))
                  .defaultValue(true))
               .build()
         );
      this.Ft = this.hN
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                           .name("silent-rotate"))
                        .description("Send rotation packet only, no visual change."))
                     .defaultValue(Boolean.valueOf((boolean)((int)0L))))
                  .visible(this.ew::get))
               .build()
         );
      this.eT = (int)0L;
      this.DV = (int)0L;
      this.mb = null;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.eT = 0;
         this.DV = 0;
         this.mb = null;
      }
   }

   public void onDeactivate() {
      this.eT = 0;
      this.DV = (int)0L;
      this.mb = null;
   }

   @EventHandler
   private void nR(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null) {
         if (this.mb != null && !this.mb.method_31481() && this.eT < 2) {
            this.nT(this.mb);
         }

         if (this.DV > 0) {
            this.DV--;
         } else {
            switch (this.eT) {
               case 0:
                  if (!this.mc.player.method_6128()) {
                     return;
                  }

                  Entity a = this.nS();
                  if (a == null) {
                     return;
                  }

                  this.mb = a;
                  int b = this.nV();
                  if (b == (int)-1L) {
                     return;
                  }

                  PlayerScreenHandler c = this.mc.player.field_7498;
                  this.mc.interactionManager.clickSlot(c.field_7763, b, 0, SlotActionType.PICKUP, this.mc.player);
                  this.mc.interactionManager.clickSlot(c.field_7763, (int)6L, 0, SlotActionType.PICKUP, this.mc.player);
                  this.mc.interactionManager.clickSlot(c.field_7763, b, (int)0L, SlotActionType.PICKUP, this.mc.player);
                  this.eT = (int)1L;
                  this.DV = 2;
                  break;
               case 1:
                  int d = this.nU();
                  if (d != (int)-1L) {
                     this.mc.player.method_31548().setSelectedSlot(d);
                  }

                  if (this.mb != null && !this.mb.method_31481()) {
                     this.mc.interactionManager.attackEntity(this.mc.player, this.mb);
                     this.mc.player.method_6104(Hand.MAIN_HAND);
                  }

                  this.eT = 2;
                  this.DV = (Integer)this.AV.get();
                  break;
               case 2:
                  int f = this.nW();
                  if (f != (int)-1L) {
                     PlayerScreenHandler e = this.mc.player.field_7498;
                     this.mc.interactionManager.clickSlot(e.field_7763, f, 0, SlotActionType.PICKUP, this.mc.player);
                     this.mc.interactionManager.clickSlot(e.field_7763, 6, 0, SlotActionType.PICKUP, this.mc.player);
                     this.mc.interactionManager.clickSlot(e.field_7763, f, (int)0L, SlotActionType.PICKUP, this.mc.player);
                  }

                  this.mb = null;
                  this.eT = (int)0L;
            }
         }
      }
   }

   private Entity nS() {
      double d = (Double)this.Cu.get();
      Entity e = null;
      double f = Double.MAX_VALUE;

      for (Entity c : this.mc.world.getEntities()) {
         if (c != this.mc.player && c instanceof LivingEntity a && !a.isDead() && ((Set)this.sB.get()).contains(c.getType())) {
            double b = this.mc.player.method_5739(c);
            if (b <= d && b < f) {
               f = b;
               e = c;
            }
         }
      }

      return e;
   }

   private void nT(Entity target) {
      if ((Boolean)this.ew.get()) {
         Vec3d b = a.method_5829().getCenter();
         float c = (float)Rotations.getYaw(b);
         float d = (float)Rotations.getPitch(b);
         if ((Boolean)this.Ft.get()) {
            Rotations.rotate(c, d, 0, null);
         } else {
            this.mc.player.method_36456(c);
            this.mc.player.method_36457(d);
            Rotations.rotate(c, d, (int)0L, null);
         }
      }
   }

   private int nU() {
      for (Item b : (List)this.oR.get()) {
         for (int a = 0; a < (int)9L; a++) {
            if (this.mc.player.method_31548().method_5438(a).getItem() == b) {
               return a;
            }
         }
      }

      return (int)-1L;
   }

   private int nV() {
      for (int b = (int)0L; b < (int)9L; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (this.nX(a.getItem())) {
            return b + 36;
         }
      }

      for (int d = (int)9L; d < 36; d++) {
         ItemStack c = this.mc.player.method_31548().method_5438(d);
         if (this.nX(c.getItem())) {
            return d;
         }
      }

      return (int)-1L;
   }

   private int nW() {
      for (int b = 0; b < (int)9L; b++) {
         ItemStack a = this.mc.player.method_31548().method_5438(b);
         if (a.getItem() == Items.ELYTRA) {
            return b + 36;
         }
      }

      for (int d = 9; d < 36; d++) {
         ItemStack c = this.mc.player.method_31548().method_5438(d);
         if (c.getItem() == Items.ELYTRA) {
            return d;
         }
      }

      return (int)-1L;
   }

   private boolean nX(Item item) {
      return (boolean)(a != Items.NETHERITE_CHESTPLATE
            && a != Items.DIAMOND_CHESTPLATE
            && a != Items.IRON_CHESTPLATE
            && a != Items.GOLDEN_CHESTPLATE
            && a != Items.CHAINMAIL_CHESTPLATE
            && a != Items.LEATHER_CHESTPLATE
         ? false
         : (int)1L);
   }

   static {
      nZ();
   }

   private static String nY(char[] var0, long var1, int var3) {
      int var4 = (int)1162271629L ^ var3;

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

   private static void nZ() {
      yG[(int)0L] = nY("艡څ籦丞┏撮윫\uec7e䧙챎崃餜".toCharArray(), 22770L, -216234020);
      yG[1] = nY("㴠쵄ᥡ㺤䇟尷☂ჰㄊ䶜ꖻꎒ终樽놝\udf6a\u181a䚒흠톶바ﮍ䎓柚Ȼⷨ⓯䊲讌䡭骶\ue491\udfc3宕قៗ⁍咉㟄⺞㿎\ue9ca穌\ue29f㣛\uf38d풏틎俀䊉萞࢜ᓟƓ".toCharArray(), 98509L, (int)1639048308L);
      yG[(int)2L] = nY("ៈܨ㰣\udeee글確".toCharArray(), 25431L, -1049305266);
      yG[(int)3L] = nY("⣇枔\uaad6ħ跀줿ᥢ\ueec7\ue6e8ퟏ\uf40e\ueb0b瑱ꖜ茝疊䠜璆躷फ跿㲽⬳滳ṡ䕍짨\ueabe".toCharArray(), 73768L, (int)778111566L);
      yG[4] = nY("⼓\u0aa9㙣㟒技砞\u0a4a쬤".toCharArray(), 77947L, -1112296774);
      yG[5] = nY("苻먜焨嫻栗옿鞱쒳䳞㍭ぃ쏐♒焽툞騮ി鼚빳\udacb鿷债稸⣛盆\udc13ᗺ芑᠓摝\u2d28ྖ纔㑆됃觗\uead7輎⾞ￖ魁䑜鋟㷕".toCharArray(), 42040L, (int)-2059436484L);
      yG[6] = nY("ⲑ嫞ꌡ醄馓\udc75礋\uf190⧺뒽\ude1f쭏ꫫﳮ\ue24b㐯醛⟻暋怺묨殶ὲ泬᠔".toCharArray(), 59619L, -1214062099);
      yG[7] = nY("鞶핂踶ꃲ攐\uedb0ʞﱓ꛷쟪䎛\u2fd9䲩裭㕊鲞쨫鸞ⳳྣ뒴ꛟ㒻롹䭖윍諿Ἓ쌼鋉把郞֚㞂窋᪙곛骛".toCharArray(), 9894L, 1487925579);
      yG[8] = nY("㻫龄ྎﰺ갻\uda29톳莅㻗줫⢛㍏⻘".toCharArray(), 14650L, -4799771);
      yG[9] = nY("ᬨ鷨쭈彰\ue021".toCharArray(), 47836L, 1135240037);
      yG[10] = nY("\udc47ꗌ銬䎾㓣\udbb0暣쥞俪\udacb\uf5da篖睁锎딼ꂽꊻ".toCharArray(), 74383L, (int)-917556050L);
      yG[(int)11L] = nY("\u0dcc鬻㳏\u0a7a慊㼤ఊ榬\uf53c碝莵䓋蛚ꗌﾜ揈༿㛥㣱".toCharArray(), 27001L, -811099195);
      yG[12] = nY("鮀\uf368腣츲䦦ै䰯큧뮵쟍윯ࡳ唾\uebf4".toCharArray(), 10152L, 1174590787);
      yG[13] = nY(
         "鬇\u3101浳휊쩔\u09ff摺ꋈ召ᛮ遭ꪪ\u088f⬋ّ봝鐗덒쫂鼫\uec5eാퟝఖ扖蜸摚꒗ꎪ怎ṻ経嘏쥅㜓땑챌轁\ue4de㞚\uf51e﹉ꡍ閗骟吉鱑溚韒坟級ᨒ榑匝\u0016酐킋\ue859梟贉ꂕ\uf6d1".toCharArray(), 30392L, -21114907
      );
      yG[(int)14L] = nY("嶲ዎ\ue4d6⿺\udd2b팆릉얁".toCharArray(), 52164L, 1455425584);
   }
}
