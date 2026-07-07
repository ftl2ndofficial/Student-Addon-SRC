import meteordevelopment.meteorclient.events.game.OpenScreenEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.SlotUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.HopperScreen;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.HopperScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class HopperSetup1 extends Module {
   private final SettingGroup AE = this.settings.getDefaultGroup();
   private final Setting<HopperSetup> kQ = this.AE
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("mode")).description("Auto = fill when hopper opens. Keybind = press key to fill."))
               .defaultValue(HopperSetup.nG))
            .build()
      );
   private final Setting<Keybind> rR = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)((meteordevelopment.meteorclient.settings.KeybindSetting.Builder)new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
                     .name("fill-key"))
                  .description("Key to trigger hopper fill."))
               .visible(() -> (boolean)(this.kQ.get() == HopperSetup.ty ? true : (int)0L)))
            .build()
      );
   private final Setting<Item> E = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                     .name("slot-1-item"))
                  .description("Item for hopper slot 1"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<Integer> bQ = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("slot-1-count"))
               .defaultValue((int)1L))
            .min((int)1L)
            .sliderMax(64)
            .build()
      );
   private final Setting<Item> ar = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                     .name("slot-2-item"))
                  .description("Item for hopper slot 2"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<Integer> ut = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("slot-2-count"))
               .defaultValue((int)1L))
            .min((int)1L)
            .sliderMax((int)64L)
            .build()
      );
   private final Setting<Item> ry = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                     .name("slot-3-item"))
                  .description("Item for hopper slot 3"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<Integer> jL = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("slot-3-count"))
               .defaultValue(1))
            .min((int)1L)
            .sliderMax(64)
            .build()
      );
   private final Setting<Item> oA = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                     .name("slot-4-item"))
                  .description("Item for hopper slot 4"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<Integer> qI = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("slot-4-count"))
               .defaultValue((int)1L))
            .min(1)
            .sliderMax(64)
            .build()
      );
   private final Setting<Item> Cy = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                     .name("slot-5-item"))
                  .description("Item for hopper slot 5"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<Integer> hc = this.AE
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                  .name("slot-5-count"))
               .defaultValue((int)1L))
            .min((int)1L)
            .sliderMax((int)64L)
            .build()
      );
   private boolean qF = false;
   private static String[] Ac = new String[(int)21L];

   public HopperSetup1() {
      super(StudentAddon3.Df, "hopper-setup", "Place items into hopper slots automatically.");
   }

   @EventHandler
   private void np(OpenScreenEvent event) {
      if (this.isActive()) {
         if (this.kQ.get() == HopperSetup.nG) {
            if (a.screen instanceof HopperScreen) {
               this.nr();
            }
         }
      }
   }

   @EventHandler
   private void nq(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.isActive()) {
         if (this.kQ.get() == HopperSetup.ty) {
            if (this.mc.player != null) {
               if (this.mc.player.field_7512 instanceof HopperScreenHandler) {
                  if (((Keybind)this.rR.get()).isPressed()) {
                     if (!this.qF) {
                        this.nr();
                        this.qF = true;
                     }
                  } else {
                     this.qF = (boolean)((int)0L);
                  }
               }
            }
         }
      }
   }

   private void nr() {
      Item[] var10000 = new Item[(int)5L];
      var10000[0] = (Item)this.E.get();
      var10000[1] = (Item)this.ar.get();
      var10000[2] = (Item)this.ry.get();
      var10000[3] = (Item)this.oA.get();
      var10000[(int)4L] = (Item)this.Cy.get();
      Item[] b = var10000;
      int[] var4 = new int[]{(Integer)this.bQ.get(), (Integer)this.ut.get(), 0, 0, 0};
      var4[(int)2L] = (Integer)this.jL.get();
      var4[3] = (Integer)this.qI.get();
      var4[4] = (Integer)this.hc.get();
      int[] c = var4;

      for (int a = 0; a < (int)5L; a++) {
         if (b[a] != null && b[a] != Items.AIR) {
            this.ns(a, b[a], c[a]);
         }
      }
   }

   private void ns(int hopperSlot, Item item, int amount) {
      if (this.mc.player != null && this.mc.interactionManager != null) {
         int j = i;

         for (int f = 0; f <= (int)35L && j > 0; f++) {
            if (this.mc.player.method_31548().method_5438(f).getItem() == h) {
               int c = this.mc.player.method_31548().method_5438(f).getCount();
               int d = this.mc.player.field_7512.syncId;
               int a;
               if (SlotUtils.isHotbar(f)) {
                  a = 32 + f;
               } else {
                  if (!SlotUtils.isMain(f)) {
                     continue;
                  }

                  a = (int)5L + (f - (int)9L);
               }

               if (c <= j) {
                  this.mc.interactionManager.clickSlot(d, a, (int)0L, SlotActionType.PICKUP, this.mc.player);
                  this.mc.interactionManager.clickSlot(d, g, 0, SlotActionType.PICKUP, this.mc.player);
                  j -= c;
               } else {
                  this.mc.interactionManager.clickSlot(d, a, (int)0L, SlotActionType.PICKUP, this.mc.player);

                  for (int b = 0; b < j; b++) {
                     this.mc.interactionManager.clickSlot(d, g, (int)1L, SlotActionType.PICKUP, this.mc.player);
                  }

                  this.mc.interactionManager.clickSlot(d, a, 0, SlotActionType.PICKUP, this.mc.player);
                  j = (int)0L;
               }
            }
         }
      }
   }

   static {
      nv();
   }

   private static String nu(char[] var0, long var1, int var3) {
      int var4 = (int)73318527L ^ var3;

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

   private static void nv() {
      Ac[(int)0L] = nu("폡ꟓ\uf4bf燐蜏\ue591帙鉥寯ꞃ듵堯焏柸转ᩯ\uf5e3㕳\uf89d㮯\uf5dc㫋".toCharArray(), 75784L, -676366277);
      Ac[(int)1L] = nu("艭鸏ﶅ᷏禣ﵬ⑂됼⦡\uf87eꈄ曯".toCharArray(), 37773L, (int)746824426L);
      Ac[2] = nu("Ὑ⫩㻅捛⼀\uf291깳圆풽̗᫈".toCharArray(), 5958L, (int)932273753L);
      Ac[3] = nu("∺\udf07멌ꨫ树뎇昊\ud8b6돪匌\uec82".toCharArray(), 51229L, (int)-166998941L);
      Ac[(int)4L] = nu("잞♎液┿᪺栺橷に喸ℐ㸬ꛨ岉뷯愎ࠇﭟᮁ쵃⏶၆ⓕ鱐⣶\ue1d4꡵韑".toCharArray(), 83943L, (int)-375654499L);
      Ac[(int)5L] = nu("樥\uf06d懟歮䈝꥓㯡鸵驈赅랡잟ꈝ\ue96aל춯ⱋ癑䡕⺏\uf054ⲧ".toCharArray(), 65378L, -1336214);
      Ac[6] = nu("舰및쵧ꃲ쭾↑蓘㚅벨䒣\u09c5ᴛᦜ甈庬\uedff\u0e69跽㻼鈏\uaa3cl".toCharArray(), 9853L, 2138241747);
      Ac[7] = nu("柗稂㾷\uecd3獻٤稚\u008e".toCharArray(), 44771L, -2008832219);
      Ac[(int)8L] = nu("諧\ue449襢铌鰙﵅뽞쿻\udeed얐㼈ѿ锷꼣䠋诰먾˓혝\ueb8bꨦ\udcb2龥璿欯韓카钋澍瞿䛿\uea6a믆᚜\uec9f\udc4a\ue902\uf09e⢌ഖ㣆ﳑ◓殕".toCharArray(), 20927L, (int)-1636939145L);
      Ac[(int)9L] = nu("㐷\ue971櫅ﺟ塙䑒\uec3bﳮ晈퓌ⓣ".toCharArray(), 75948L, (int)-1870003475L);
      Ac[(int)10L] = nu("좞㱲⦻䗪".toCharArray(), 70475L, -1217148793);
      Ac[11] = nu("ꐎ凖숗祠叄\ued38릷㭹ｑ婳\ue813ꋋᤙ磅퓻蜑ꌔ颛癹㿋橌\ua630থ⽷푕紭﷿ᜱ\ue74f뢳煟薴࢛\uea88탙郖２涙桖褒㡞⨍쬘㡎陝灎㾟뎄隓㟄しḇ鼑㊕䇐\uead6\ue316\uf295န".toCharArray(), 81981L, -205807355);
      Ac[12] = nu("컗컁抍ꇷﶡ헮\udddb礔ꞗ撼槠껫".toCharArray(), 47837L, 106013964);
      Ac[(int)13L] = nu("꜡뿝톥悛鏙矋ᨣᙤ甧繈㪔➟".toCharArray(), 31334L, -1594883571);
      Ac[14] = nu("害巵恡䅷葊訸褓\udeb4믓톬憴흛".toCharArray(), 42928L, (int)-1100305044L);
      Ac[(int)15L] = nu("ⅻ碹兹ឿ첁鎗\ue8e3ꏔꊷᔘ縰\ude1f".toCharArray(), 65128L, 431024715);
      Ac[16] = nu("杩襵ᨗ剎脤㡋蹑袥ኌ彗\ue0c5ഏ浼ᯨ匬냯꿧탿垑㺇Ⴔ禈".toCharArray(), 86316L, 833272488);
      Ac[(int)17L] = nu("妤軿觏嵾듌삙퓘窽蝸己펰ᣯᑬ옚\uf4acꧯ蠩芟ပ\udae7㗞\ue54e".toCharArray(), 76185L, 117091083);
      Ac[(int)18L] = nu("樮몟浰燿\ud8eb衬ѻ욖\uabfc鞼굦".toCharArray(), 41673L, (int)-1949517941L);
      Ac[(int)19L] = nu("芿쫵褽䡛允赼䑂쇶랬ܜ鉦".toCharArray(), 59945L, (int)1651174420L);
      Ac[20] = nu("\ud8cc\ueec2뱃皋㨣\uda9f䂻\u2b74\uda6f\uaacb\uebbe聛".toCharArray(), 4997L, -310868820);
   }
}
