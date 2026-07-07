import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class AhSniper2 extends Module {
   private final SettingGroup uZ = this.settings.getDefaultGroup();
   private final Setting<Double> Fl = this.uZ
      .add(
         ((Builder)((Builder)new Builder().name("max-price")).description("Maximum price to buy item. Supports K/M/B suffix (e.g. 1K = 1000)."))
            .defaultValue(1000000.0)
            .min(1.0)
            .sliderMax(1.0E10)
            .noSlider()
            .build()
      );
   private final Setting<AhSniper> Gi = this.uZ
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("list-mode"))
                  .description("Whitelist: only buy items in the list. Blacklist: buy all except items in the list."))
               .defaultValue(AhSniper.zn))
            .build()
      );
   private final Setting<List<Item>> CY = this.uZ
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                     .name("whitelist-items"))
                  .description("Only buy these items (Whitelist mode)."))
               .defaultValue(new Item[(int)0L])
               .visible(() -> (boolean)(this.Gi.get() == AhSniper.zn ? true : (int)0L)))
            .build()
      );
   private final Setting<List<Item>> av = this.uZ
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                     .name("blacklist-items"))
                  .description("Never buy these items (Blacklist mode)."))
               .defaultValue(new Item[0])
               .visible(() -> (boolean)(this.Gi.get() == AhSniper.bV ? true : (int)0L)))
            .build()
      );
   private AhSniper1 AC = AhSniper1.vI;
   private int Gb = (int)0L;
   private HandledScreen<?> sX = null;
   private static final Pattern iy = Pattern.compile("([0-9]+(?:[.,][0-9]+)*)([KkMmBb]?)");
   private static String[] an = new String[(int)25L];

   public AhSniper2() {
      super(StudentAddon3.Df, "ah-sniper", "Auto buy items from /ah.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.AC = AhSniper1.vI;
         this.Gb = (int)0L;
         this.sX = null;
         if (this.mc.currentScreen instanceof HandledScreen<?> a) {
            this.sX = a;
            this.AC = AhSniper1.bO;
         } else {
            this.aS();
            this.AC = AhSniper1.eQ;
            this.Gb = 40;
         }
      }
   }

   public void onDeactivate() {
      this.AC = AhSniper1.vI;
      this.sX = null;
   }

   @EventHandler
   private void aO(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.isActive() && this.mc.player != null) {
         if (this.Gb > 0) {
            this.Gb--;
         } else {
            switch (this.AC) {
               case eQ:
                  if (this.mc.currentScreen instanceof HandledScreen<?> a) {
                     this.sX = a;
                     this.AC = AhSniper1.bO;
                  } else {
                     this.aS();
                     this.Gb = (int)40L;
                  }
                  break;
               case bO:
                  if (!(this.mc.currentScreen instanceof HandledScreen<?> b)) {
                     this.aS();
                     this.AC = AhSniper1.eQ;
                     this.Gb = 40;
                     return;
                  }

                  ScreenHandler var15 = b.method_17577();
                  int var17 = 0;

                  for (int var18 = (int)0L; var18 < Math.min(45, var15.slots.size()); var18++) {
                     ItemStack c = ((Slot)var15.slots.get(var18)).getStack();
                     if (!c.isEmpty() && this.aP(c.getItem())) {
                        double d = this.aR(c);
                        if (!(d < 0.0) && !(d > (Double)this.Fl.get())) {
                           this.mc.interactionManager.clickSlot(var15.syncId, var18, (int)0L, SlotActionType.PICKUP, this.mc.player);
                           this.sX = b;
                           var17 = (int)1L;
                           this.AC = AhSniper1.gY;
                           this.Gb = 10;
                           break;
                        }
                     }
                  }

                  if (var17 == 0) {
                     this.mc.interactionManager.clickSlot(var15.syncId, 49, (int)0L, SlotActionType.PICKUP, this.mc.player);
                     this.Gb = 20;
                  }
                  break;
               case gY:
                  if (!(this.mc.currentScreen instanceof HandledScreen<?> i)) {
                     this.AC = AhSniper1.bO;
                     this.Gb = (int)10L;
                     return;
                  }

                  if (i != this.sX) {
                     this.AC = AhSniper1.sE;
                     this.Gb = 2;
                  } else {
                     this.Gb = (int)5L;
                  }
                  break;
               case sE:
                  if (!(this.mc.currentScreen instanceof HandledScreen<?> k)) {
                     this.AC = AhSniper1.bO;
                     this.Gb = 15;
                     return;
                  }

                  ScreenHandler var12 = k.method_17577();

                  for (int m = 0; m < var12.slots.size(); m++) {
                     ItemStack l = ((Slot)var12.slots.get(m)).getStack();
                     if (l.isOf(Items.LIME_STAINED_GLASS_PANE)) {
                        this.mc.interactionManager.clickSlot(var12.syncId, m, (int)0L, SlotActionType.PICKUP, this.mc.player);
                        break;
                     }
                  }

                  this.AC = AhSniper1.bO;
                  this.Gb = (int)15L;
            }
         }
      }
   }

   private boolean aP(Item item) {
      if (this.Gi.get() == AhSniper.zn) {
         return ((List)this.CY.get()).contains(a);
      } else {
         return (boolean)(!((List)this.av.get()).contains(a) ? (int)1L : (int)0L);
      }
   }

   private double aQ(String text) {
      e = e.trim();
      Matcher f = iy.matcher(e);
      if (!f.find()) {
         return -1.0;
      }

      String g = f.group(1);
      String h = f.group((int)2L);
      long i = g.chars().filter(a -> a == 46).count();
      long j = g.chars().filter(a -> (boolean)(a == 44 ? true : (int)0L)).count();

      try {
         if (!h.isEmpty()) {
            if (i > 1L) {
               g = g.replace(".", "").replace(",", "");
            } else if (j > 1L) {
               g = g.replace(",", "").replace(".", "");
            } else if (i == 1L && j == 1L) {
               int a = g.lastIndexOf(46);
               int b = g.lastIndexOf(44);
               if (a > b) {
                  g = g.replace(",", "");
               } else {
                  g = g.replace(".", "").replace(",", ".");
               }
            } else {
               g = g.replace(",", ".");
            }
         } else {
            g = g.replace(",", "").replace(".", "");
         }

         double c = Double.parseDouble(g);
         String var11 = h.toUpperCase();
         int var12 = -1;
         switch (var11.hashCode()) {
            case 66:
               if (var11.equals("B")) {
                  var12 = (int)2L;
               }
               break;
            case 75:
               if (var11.equals("K")) {
                  var12 = (int)0L;
               }
               break;
            case 77:
               if (var11.equals("M")) {
                  var12 = (int)1L;
               }
         }
         return switch (var12) {
            case 0 -> c * 1000.0;
            case 1 -> c * 1000000.0;
            case 2 -> c * 1.0E9;
            default -> c;
         };
      } catch (NumberFormatException d) {
         return -1.0;
      }
   }

   private double aR(ItemStack stack) {
      LoreComponent j = (LoreComponent)i.method_58694(DataComponentTypes.LORE);
      if (j == null) {
         return -1.0;
      }

      for (Text h : j.lines()) {
         String c = h.getString();
         String d = c.toLowerCase();
         boolean e = (boolean)(!d.contains("giá:") && !d.contains("ɢɪá:") && !d.contains("ɢɪÁ:") && !d.contains("price:") && !c.contains("$") ? 0 : (int)1L);
         if (e != 0) {
            Matcher f = Pattern.compile("([0-9]+(?:[.,][0-9]+)*)([KkMmBb])").matcher(c);
            if (f.find()) {
               double a = this.aQ(f.group(1) + f.group(2));
               if (a > 0.0) {
                  return a;
               }
            }

            Matcher g = Pattern.compile("([0-9]+(?:[.,][0-9]+)*)").matcher(c);
            if (g.find()) {
               double b = this.aQ(g.group((int)1L));
               if (b > 0.0) {
                  return b;
               }
            }
         }
      }

      return -1.0;
   }

   private void aS() {
      if (this.mc.player != null) {
         this.mc.player.networkHandler.sendChatCommand("ah");
      }
   }

   static {
      aY();
   }

   private static String aX(char[] var0, long var1, int var3) {
      int var4 = 1733366135 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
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

   private static void aY() {
      an[0] = aX("\ue75b扻曆猍".toCharArray(), 6317L, -2027664517);
      an[1] = aX("⦴껼✞㎦宔ᥘ䏭幷⡗\u1ff5髑\ue755ᮐ뤂\uf5f5끯㽐⇎ꦋ㡐억ßڷ\ude3f泃ݲ瞑藲覱尝М翂⻑".toCharArray(), 52354L, -1114895094);
      an[2] = aX("\u1c8e㎲즿\udead".toCharArray(), 14735L, 862912369);
      an[3] = aX("\u0a5dă撃Ꙝ뤳\ue325".toCharArray(), 31951L, (int)1806916117L);
      an[(int)4L] = aX("뽭\uf2c1쯢⾥".toCharArray(), 45657L, (int)-964654047L);
      an[(int)5L] = aX("\ue51e".toCharArray(), 18746L, -1369280101);
      an[6] = aX("ᗔ൚耇䡪㠅᳨\u0e6c拏떓鐗ℕⱅ좀례麴䦟盧䟆喇\ued10ఝ佷뷾".toCharArray(), 14183L, -13202884);
      an[7] = aX("\uee59ᦥ".toCharArray(), 74332L, (int)182820586L);
      an[8] = aX("皀".toCharArray(), 25958L, (int)-324525473L);
      an[9] = aX("꒤".toCharArray(), 74893L, (int)-994988264L);
      an[10] = aX("".toCharArray(), 75485L, (int)-749994994L);
      an[11] = aX("킍".toCharArray(), 42012L, (int)-1689001072L);
      an[12] = aX("\ue852".toCharArray(), 15580L, -9874676);
      an[(int)13L] = aX("즳".toCharArray(), 69449L, -1624627192);
      an[14] = aX("\uebe9囹봏㗴㫸啦ㄷ沈쳈".toCharArray(), 84129L, 1833652152);
      an[(int)15L] = aX("蠈냻銋䣴圆ࢩ줟脌勬ﾴ\uf4d7霯嶩옂鄍".toCharArray(), 66882L, (int)-1078276113L);
      an[(int)16L] = aX("蘱돵첃ᘇ팻\uf601㆖㌌Ḯ侮\uf322㝟衙籒綼".toCharArray(), 33737L, 1778284858);
      an[17] = aX("ᠺ\ue3c2舐㛂灝䏵휬\uf3ea콵ⴟ流덷幙翌넫㉯覽龍\u1bf7Ꙟ屌ﶵ癖딽ㄗ\ud8f8밝更\ueaf0㤔\ue62d戋\ue243풔⾅\uf807꼚༔䖘".toCharArray(), 96028L, -1525688665);
      an[18] = aX(
         "䳣쿱緻붗罩ᢓ춷虬ꗮ齳\ue6da퓀휲欓沶ုⶴ안㢣峟巟ᤩ팚ᆒ曩\udd59\ueb13ꉕ叼츋ᨷ렺\uf0c0騟\uf652䇔\ue41a哃圞㚭Ȑ\ue75a坈嗄吒齄흝껛\udac4掝Ø䎆齅끕\u1756㷛宐鍊᭞硃榟뭚俎ⴋ⑄聆徦趆\uf821䢌揾㺶\uec34ꩩ\ue68e脇猹ߟ澣\uf326긥瞉⿴"
            .toCharArray(),
         39109L,
         (int)373685884L
      );
      an[19] = aX("\uefd8銪ᬩ嗗\uf67a\u17ea⨱侓濩".toCharArray(), 19428L, 240375209);
      an[20] = aX(
         "7譊챦ꃾ藘\ufaeaȫ〯亨뗿룓\ufbc8\udeb9糽氺\uec30ℝ뭷ᲃ蹮\ue815ゴࡪ쒲\ue5d5Ϸ뗞냨榉帍\uf8eeঐ뵟\ud9c9龙웟䆯䙂䲳犈搯嶍\uf559띎➛ﲛ\ued87丗鼝켛㦛墙엚㭑騖ሎꭶ蛙ⵇ뤟䂌䙏\ud80e陏칤ك".toCharArray(),
         22418L,
         -1753235057
      );
      an[21] = aX("\uf587룫稢쎢㗏秝쌓㺦㡈멟鮲錞냟ꪘ箾ힶ逸\ue11e馳⽤ࣗ옝癩傟鋵Ы觿汗\uecd5\uf2ceᤪ郿Վ됊ﶚ\uf0d6\udb8d\udc43".toCharArray(), 96828L, -1250172538);
      an[22] = aX("쥾ꪀ∆쩖\uf0b4곧蓯洬\ueb7b".toCharArray(), 55903L, (int)305182171L);
      an[23] = aX("\ueac1열빶䰠隖ⓧ䖲䯖\uf148＆淺悞撣⾜甾䷹뗬现ྖﯗ望敞섶࢙".toCharArray(), 6359L, (int)1710742144L);
      an[(int)24L] = aX("錨駚䮂նᫍ諚赍䨟㝳步㬡戕ⷓ긠蜕䲿荑藢㷣战◵뢷䱷\u0e7fꈧ្黕芒轲祝\udc5c蚢\uf21f먈".toCharArray(), 92840L, 1908450920);
   }
}
