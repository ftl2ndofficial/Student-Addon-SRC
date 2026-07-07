import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class AutoOrder1 extends Module {
   private final SettingGroup eU = this.settings.getDefaultGroup();
   private final Setting<AutoOrder> eu = this.eU
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("mode")).description("Search = duyệt trang, High Value = refresh và lấy item đắt nhất"))
               .defaultValue(AutoOrder.BH))
            .build()
      );
   private final Setting<String> nN = this.eU
      .add(
         ((meteordevelopment.meteorclient.settings.StringSetting.Builder)((meteordevelopment.meteorclient.settings.StringSetting.Builder)new meteordevelopment.meteorclient.settings.StringSetting.Builder()
                  .name("order-name"))
               .defaultValue(""))
            .build()
      );
   private final Setting<Boolean> kX = this.eU
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("click-cauldron"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Item> bn = this.eU
      .add(
         ((meteordevelopment.meteorclient.settings.ItemSetting.Builder)((meteordevelopment.meteorclient.settings.ItemSetting.Builder)new meteordevelopment.meteorclient.settings.ItemSetting.Builder()
                  .name("item"))
               .defaultValue(Items.AIR))
            .build()
      );
   private final Setting<Boolean> BS = this.eU
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("check-price"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Double> vV = this.eU
      .add(
         ((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)((meteordevelopment.meteorclient.settings.DoubleSetting.Builder)new meteordevelopment.meteorclient.settings.DoubleSetting.Builder()
                  .name("min-price"))
               .defaultValue(500.0)
               .min(0.0)
               .sliderMax(100000.0)
               .visible(this.BS::get))
            .build()
      );
   private final Setting<Boolean> lf = this.eU
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                  .name("loop"))
               .defaultValue(false))
            .build()
      );
   private final Setting<Integer> sq = this.eU
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("loop-count"))
                  .defaultValue((int)0L))
               .min((int)0L)
               .sliderMax((int)100L)
               .visible(this.lf::get))
            .build()
      );
   private int xN = (int)0L;
   private int tZ = (int)0L;
   private int yB = (int)0L;
   private int lF = 0;
   private int gI = -99;
   private static final int hH = 200;
   private int gM = (int)0L;
   private static String[] iN = new String[18];

   public AutoOrder1() {
      super(StudentAddon3.Df, "Auto-Order", "Automatically fulfills item orders.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.xN = -2;
         this.tZ = (int)10L;
         this.yB = (int)0L;
         this.lF = 0;
         this.gI = (int)-99L;
         this.gM = 0;
      }
   }

   public void onDeactivate() {
      this.xN = 0;
      this.tZ = 0;
      this.yB = (int)0L;
      this.lF = 0;
      this.gM = (int)0L;
   }

   private int eo() {
      if (this.mc.getNetworkHandler() == null) {
         return (int)5L;
      } else {
         int a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667()) != null
            ? this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667()).getLatency()
            : (int)100L;
         if (a < (int)50L) {
            return (int)2L;
         } else if (a < (int)100L) {
            return 3;
         } else if (a < 200) {
            return (int)5L;
         } else {
            return a < (int)300L ? 8 : 12;
         }
      }
   }

   private void ep() {
      if (this.mc.player != null) {
         this.mc.player.networkHandler.sendChatCommand((String)this.nN.get() + "");
      }
   }

   private double eq(String text) {
      try {
         d = d.trim();
         Matcher a = Pattern.compile("([0-9]+\\.?[0-9]*)([KkMmBb]?)").matcher(d);
         if (!a.find()) {
            return 0.0;
         }

         double b = Double.parseDouble(a.group((int)1L));
         String var5 = a.group(2).toUpperCase();
         int var6 = -1;
         switch (var5.hashCode()) {
            case 66:
               if (var5.equals("B")) {
                  var6 = (int)2L;
               }
               break;
            case 75:
               if (var5.equals("K")) {
                  var6 = (int)0L;
               }
               break;
            case 77:
               if (var5.equals("M")) {
                  var6 = 1;
               }
         }
         return switch (var6) {
            case 0 -> b * 1000.0;
            case 1 -> b * 1000000.0;
            case 2 -> b * 1.0E9;
            default -> b;
         };
      } catch (Exception c) {
         return 0.0;
      }
   }

   private double er(GenericContainerScreen screen, int slotIndex) {
      GenericContainerScreenHandler g = (GenericContainerScreenHandler)e.method_17577();
      if (f >= 0 && f < g.field_7761.size()) {
         ItemStack h = ((Slot)g.field_7761.get(f)).getStack();
         if (h.isEmpty()) {
            return 0.0;
         }

         LoreComponent i = (LoreComponent)h.method_58694(DataComponentTypes.LORE);
         if (i != null) {
            for (Text c : i.lines()) {
               String b = c.getString();
               if (b.contains("$")) {
                  double a = this.eq(b.replace("$", "").trim());
                  if (a > 0.0) {
                     return a;
                  }
               }
            }
         }

         String j = h.getName().getString();
         if (j.contains("$")) {
            double d = this.eq(j.replace("$", "").trim());
            if (d > 0.0) {
               return d;
            }
         }

         return 0.0;
      } else {
         return 0.0;
      }
   }

   private boolean es(double price) {
      if (!(Boolean)this.BS.get()) {
         return (boolean)((int)1L);
      } else {
         double b = (Double)this.vV.get();
         if (b <= 0.0) {
            return (boolean)((int)1L);
         } else {
            return (boolean)(a >= b ? (int)1L : (int)0L);
         }
      }
   }

   private int et(GenericContainerScreen screen) {
      GenericContainerScreenHandler e = (GenericContainerScreenHandler)d.method_17577();

      for (int c = (int)0L; c <= (int)44L && c < e.field_7761.size(); c++) {
         ItemStack a = ((Slot)e.field_7761.get(c)).getStack();
         if (!a.isEmpty() && (this.bn.get() == Items.AIR || a.getItem() == this.bn.get())) {
            double b = this.er(d, c);
            if (this.es(b)) {
               return c;
            }
         }
      }

      return (int)-1L;
   }

   private int eu(GenericContainerScreen screen) {
      GenericContainerScreenHandler e = (GenericContainerScreenHandler)d.method_17577();
      int f = (int)-1L;
      double g = -1.0;

      for (int c = (int)0L; c <= 44 && c < e.field_7761.size(); c++) {
         ItemStack a = ((Slot)e.field_7761.get(c)).getStack();
         if (!a.isEmpty() && (this.bn.get() == Items.AIR || a.getItem() == this.bn.get())) {
            double b = this.er(d, c);
            if (this.es(b) && b > g) {
               g = b;
               f = c;
            }
         }
      }

      return f;
   }

   private void ev() {
      this.yB += (int)1L;
      if (!(Boolean)this.lf.get()) {
         this.toggle();
      } else if ((Integer)this.sq.get() > 0 && this.yB >= (Integer)this.sq.get()) {
         this.toggle();
      } else {
         this.xN = (int)-2L;
         this.tZ = this.eo() * 3;
      }
   }

   private void ew(GenericContainerScreen screen) {
      GenericContainerScreenHandler c = (GenericContainerScreenHandler)b.method_17577();
      if (this.eu.get() == AutoOrder.pP) {
         int a = this.eu(b);
         if (a != (int)-1L) {
            this.mc.interactionManager.clickSlot(c.field_7763, a, (int)0L, SlotActionType.PICKUP, this.mc.player);
            this.xN = (int)2L;
            this.tZ = this.eo();
         } else {
            if ((int)49L < c.field_7761.size()) {
               this.mc.interactionManager.clickSlot(c.field_7763, 49, (int)0L, SlotActionType.PICKUP, this.mc.player);
            }

            this.tZ = this.eo() * (int)4L;
         }
      } else {
         int d = this.et(b);
         if (d != (int)-1L) {
            this.gM = (int)0L;
            this.mc.interactionManager.clickSlot(c.field_7763, d, (int)0L, SlotActionType.PICKUP, this.mc.player);
            this.xN = 2;
            this.tZ = this.eo();
         } else if (c.field_7761.size() > (int)53L && !((Slot)c.field_7761.get(53)).getStack().isEmpty()) {
            this.gM++;
            if (this.gM > 10) {
               this.gM = (int)0L;
               this.toggle();
               return;
            }

            this.mc.interactionManager.clickSlot(c.field_7763, 53, (int)0L, SlotActionType.PICKUP, this.mc.player);
            this.tZ = this.eo() * (int)3L * 2;
         } else {
            this.toggle();
         }
      }
   }

   @EventHandler
   private void ex(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.xN != this.gI) {
            this.gI = this.xN;
            this.lF = (int)0L;
         } else {
            this.lF++;
            if (this.lF >= 200) {
               this.lF = 0;
               this.xN = -2;
               this.tZ = this.eo() * 3;
               if (this.mc.currentScreen instanceof GenericContainerScreen) {
                  this.mc.player.method_7346();
               }

               return;
            }
         }

         if (this.tZ > 0) {
            this.tZ -= (int)1L;
         } else if (this.xN == -2) {
            this.ep();
            this.xN = -1;
            this.tZ = this.eo() * (int)3L;
         } else if (this.xN == (int)-1L) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.xN = (int)0L;
               this.tZ = this.eo();
            }
         } else if (this.xN == 10) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.gM = 0;
               this.xN = (int)1L;
               this.tZ = this.eo();
            }
         } else if (this.xN == (int)4L) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.xN = 5;
               this.tZ = this.eo();
            }
         } else if (this.xN == 6) {
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.xN = 3;
               this.tZ = this.eo();
            } else {
               this.tZ = this.eo();
            }
         } else if (this.xN == 7) {
            if (this.mc.currentScreen instanceof GenericContainerScreen d) {
               GenericContainerScreenHandler c = (GenericContainerScreenHandler)d.method_17577();

               for (int b = 0; b < c.field_7761.size(); b++) {
                  Slot a = (Slot)c.field_7761.get(b);
                  if (a.inventory == this.mc.player.method_31548()
                     && !a.getStack().isEmpty()
                     && (this.bn.get() == Items.AIR || a.getStack().getItem() == this.bn.get())) {
                     this.mc.interactionManager.clickSlot(c.field_7763, b, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
                  }
               }

               this.mc.player.method_7346();
               this.xN = 4;
               this.tZ = this.eo() * 3;
            } else {
               this.tZ = this.eo();
            }
         } else if (this.mc.currentScreen instanceof GenericContainerScreen e) {
            GenericContainerScreenHandler var8 = (GenericContainerScreenHandler)e.method_17577();
            if (this.xN == 0) {
               if (!(Boolean)this.kX.get()) {
                  this.xN = (int)1L;
                  this.tZ = this.eo();
                  return;
               }

               for (int f = (int)0L; f < var8.field_7761.size(); f++) {
                  if (((Slot)var8.field_7761.get(f)).getStack().getItem() == Items.CAULDRON) {
                     this.mc.interactionManager.clickSlot(var8.field_7763, f, (int)0L, SlotActionType.PICKUP, this.mc.player);
                     this.mc.player.method_7346();
                     this.xN = 10;
                     this.tZ = this.eo() * (int)3L;
                     return;
                  }
               }
            } else if (this.xN == (int)1L) {
               this.ew(e);
            } else if (this.xN == 2) {
               this.mc.interactionManager.clickSlot(var8.field_7763, 1, 0, SlotActionType.PICKUP, this.mc.player);
               this.xN = 3;
               this.tZ = this.eo();
            } else if (this.xN == (int)3L) {
               boolean i = (boolean)((int)0L);

               for (int h = 0; h < var8.field_7761.size(); h++) {
                  Slot g = (Slot)var8.field_7761.get(h);
                  if (g.inventory == this.mc.player.method_31548()
                     && !g.getStack().isEmpty()
                     && (this.bn.get() == Items.AIR || g.getStack().getItem() == this.bn.get())) {
                     this.mc.interactionManager.clickSlot(var8.field_7763, h, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
                     i = (boolean)((int)1L);
                  }
               }

               if (i != 0) {
                  this.xN = 7;
                  this.tZ = this.eo() * (int)4L;
               } else {
                  this.mc.player.method_7346();
                  this.xN = (int)4L;
                  this.tZ = this.eo() * 3;
               }
            } else if (this.xN == 5) {
               boolean k = (boolean)((int)0L);

               for (int j = (int)0L; j < var8.field_7761.size(); j++) {
                  if (((Slot)var8.field_7761.get(j)).getStack().getItem() == Items.LIME_STAINED_GLASS_PANE) {
                     this.mc.interactionManager.clickSlot(var8.field_7763, j, 0, SlotActionType.PICKUP, this.mc.player);
                     k = (boolean)1;
                     break;
                  }
               }

               if (k != 0) {
                  this.xN = (int)6L;
                  this.tZ = this.eo() * (int)4L;
               } else {
                  this.tZ = this.eo();
               }
            }
         }
      }
   }

   private static CallSite ey(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[0] = "order ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      eA();
   }

   private static String ez(char[] var0, long var1, int var3) {
      int var4 = (int)344013489L ^ var3;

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

   private static void eA() {
      iN[(int)0L] = ez("".toCharArray(), 85709L, 1074460088);
      iN[(int)1L] = ez("鶻".toCharArray(), 1297L, (int)-86059713L);
      iN[(int)2L] = ez("籋ि뗢鯒\ue59e㢥".toCharArray(), 99474L, -266071167);
      iN[3] = ez("钡".toCharArray(), 5787L, (int)767723049L);
      iN[(int)4L] = ez("ꉵ".toCharArray(), 13761L, 1374788024);
      iN[5] = ez("蟓".toCharArray(), 70031L, -270038424);
      iN[6] = ez("\ue85a\uef68ꠧ罚쵵庠ṕ楫坒ꥦ禄昻餳劤ꑲᵵ㌵몟\uab00체ᷗ䭺颲䇵\ueeba踠欤\uef72".toCharArray(), 74327L, -1890743362);
      iN[7] = ez("䀈탶섽㺟".toCharArray(), 86488L, (int)-112501078L);
      iN[(int)8L] = ez("ᩣ\ue0e9톳Ậꢾ澨ゾҥ튱蚜\uf81b".toCharArray(), 27578L, (int)-446810240L);
      iN[9] = ez("ꅍ曎\udb33\udace".toCharArray(), 29071L, -1601390880);
      iN[10] = ez("훐倠䠿爄槓ⓞ異\uf0d6\ue6dd\ue5f8ꌇ\uedb7낵毭婹級껒ꤽ䊺\u0dbf귐嶎ℶ냖䏬滛悒號퐑圯믛夺ⓞ熒ṍ".toCharArray(), 25483L, -370363741);
      iN[11] = ez("\ue5b1㟤╷Ӡ穋匘ꁵ쩓㘯\uec49".toCharArray(), 17279L, -1513199856);
      iN[(int)12L] = ez("翥菩煇⟮".toCharArray(), 97941L, 231818652);
      iN[(int)13L] = ez("醃挭㣇䉰Ᶎ纘ꭕ㥆箍\ue125돮\ue339\uf753僃".toCharArray(), 17726L, 202077582);
      iN[14] = ez("㌭\uf490Ӥ뤖ᄔ팍ﯿ䎤\uf51d".toCharArray(), 22926L, (int)1083407425L);
      iN[(int)15L] = ez(
         "⛺楈븶뎥䋗嘭岎䞊䵬銽\ueb3e\uf612︙卙ྞ蕋䖆\uf758窵燼ꪺǝ挞\ue036䀝͵◺싍ྟℱ偪硺蔈䝌㷏క侙댙퇌䑚\uea0f뗁胟ຝ\udd8e윍\u0012Ꚛ\uf8c5⺓ㄖ䙏打쓘渖鵦澑篍矚䌑儖単\uee4b".toCharArray(), 22269L, (int)-459759155L
      );
      iN[(int)16L] = ez("턆ো⤮뼒ܤꛚ㳘\ud8ae\ud8b7\ue42a".toCharArray(), 28003L, (int)1723418707L);
      iN[17] = ez("㏤自싑䁻鄉큮橁᯲魦寉".toCharArray(), 56614L, (int)-1202702325L);
   }
}
