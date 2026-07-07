import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.EnchantmentScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;

public class AutoEnchant1 extends Module {
   public final SettingGroup hB = this.settings.getDefaultGroup();
   private final Setting<Integer> pg = this.hB
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("delay")).description("The tick delay between enchanting items.")).defaultValue(50))
            .sliderMax((int)500L)
            .min((int)0L)
            .build()
      );
   private final Setting<Integer> st = this.hB
      .add(((Builder)((Builder)((Builder)new Builder().name("level")).description("Choose enchantment level 1-3.")).defaultValue(3)).max(3).min(1).build());
   private final Setting<Boolean> Bw = this.hB
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("drop"))
                  .description("Automatically drops enchanted items."))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<List<Item>> bE = this.hB
      .add(
         ((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)((meteordevelopment.meteorclient.settings.ItemListSetting.Builder)new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
                  .name("item-whitelist"))
               .description("Items that require enchantment."))
            .defaultValue(new Item[(int)0L])
            .filter(a -> a.equals(Items.BOOK) || new ItemStack(a).isEnchantable())
            .build()
      );
   private AutoEnchant uJ = AutoEnchant.gS;
   private int nl = (int)0L;
   private static String[] qU = new String[13];

   public AutoEnchant1() {
      super(StudentAddon3.Df, "auto-enchant", "Automatically enchants items.");
   }

   public void onDeactivate() {
      this.uJ = AutoEnchant.gS;
      this.nl = (int)0L;
   }

   @EventHandler
   private void cw(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (!(this.mc.player.field_7512 instanceof EnchantmentScreenHandler a)) {
         this.uJ = AutoEnchant.gS;
      } else if (this.mc.player.field_7520 < 30) {
         this.info("Not enough experience levels.", new Object[0]);
         this.toggle();
      } else if (this.nl > 0) {
         this.nl -= (int)1L;
      } else {
         switch (this.uJ) {
            case gS:
               if (this.cx(a) > 2 || (Boolean)this.Bw.get()) {
                  this.uJ = AutoEnchant.fQ;
               }
               break;
            case fQ:
               if (a.getLapisCount() >= (Integer)this.st.get()) {
                  this.uJ = AutoEnchant.bH;
                  return;
               }

               Item[] var10000 = new Item[1];
               var10000[(int)0L] = Items.LAPIS_LAZULI;
               FindItemResult b = InvUtils.find(var10000);
               if (!b.found()) {
                  this.info("Lapis lazuli not found.", new Object[0]);
                  this.toggle();
                  return;
               }

               InvUtils.shiftClick().slot(b.slot());
               this.nl = (Integer)this.pg.get();
               this.uJ = AutoEnchant.bH;
               break;
            case bH:
               if (a.method_7611((int)0L).hasStack()) {
                  this.uJ = AutoEnchant.qg;
                  return;
               }

               FindItemResult c = InvUtils.find(ax -> ((List)this.bE.get()).contains(ax.getItem()));
               if (!c.found()) {
                  this.info("No items found to enchant.", new Object[0]);
                  this.toggle();
                  return;
               }

               InvUtils.shiftClick().slot(c.slot());
               this.nl = (Integer)this.pg.get();
               this.uJ = AutoEnchant.qg;
               break;
            case qg:
               if (!a.method_7611(0).hasStack()) {
                  this.uJ = AutoEnchant.bH;
                  return;
               }

               this.mc.interactionManager.clickButton(a.field_7763, (Integer)this.st.get() - 1);
               this.nl = (Integer)this.pg.get();
               this.uJ = AutoEnchant.nv;
               break;
            case nv:
               if (!a.method_7611((int)0L).hasStack()) {
                  this.uJ = AutoEnchant.gS;
                  return;
               }

               if ((Boolean)this.Bw.get()) {
                  InvUtils.drop().slotId(0);
               } else {
                  InvUtils.shiftClick().slotId(0);
               }

               this.nl = (Integer)this.pg.get();
               this.uJ = AutoEnchant.gS;
         }
      }
   }

   private int cx(ScreenHandler handler) {
      int c = 0;

      for (int a = (int)0L; a < b.slots.size(); a++) {
         if (((Slot)b.slots.get(a)).getStack().getItem().equals(Items.AIR)) {
            c++;
         }
      }

      return c;
   }

   static {
      cB();
   }

   private static String cA(char[] var0, long var1, int var3) {
      int var4 = (int)-1086622080L ^ var3;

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

   private static void cB() {
      qU[0] = cA("ㆹ䧅놇䩊叕뙕\ue702蒿뮿\uf25d굚ѽ㋹猬駚⻦௪恒ꇲ㼺㵐㢶뒶솖뭖쑯Ỳ쉞\uea92\u0dc9廰".toCharArray(), 309L, 1295112296);
      qU[(int)1L] = cA("②毺\uef4f፤ᣩ䙌촋뱆鋫䰸恦\uef37ཥﵝ翪䖽⫗ⶁ쪁풓觛\udc73↕\ue67f綛\uf817ﭮ;\uf2d8檿ᙖ֫迓㫒᳘ꡝ".toCharArray(), 67119L, (int)-797775866L);
      qU[2] = cA("\uf7bd驎㮗쫜斫ꯜ㮳\ueb36\ue74b＞羳ç秧ᠽ\uf88b唡ط菳釶徽犨窮쐶騶聊㷜猶穈\ude70".toCharArray(), 59499L, -1185180531);
      qU[(int)3L] = cA("蔠\uf2d6䐪隐ꘁ\ue0f8а툴ະﴊ\ud870詯".toCharArray(), 76502L, (int)-1700352985L);
      qU[(int)4L] = cA("钨罻\uef81\ud84f".toCharArray(), 25040L, (int)-2046399220L);
      qU[(int)5L] = cA("⥊쓖\ue75aꂮᔝ".toCharArray(), 91116L, 1611400998);
      qU[6] = cA("똜臍嬧Ӈ둪臶筕࿄\udcde㙉\uf25a歧\uda3d설삏垍ﭵ춅\ufae5㬖쩱ᅑ懗啺ꮰ\udc38꙳√躲蛩掖⠱ﾛᤛ㰓ꌏ᷑蘚꽝\uf791".toCharArray(), 11705L, 1336766580);
      qU[(int)7L] = cA("脌\u0b31赿罢繺䢐䣖\ue586퐛撘濒⒖⏬酹".toCharArray(), 43632L, 1202846645);
      qU[(int)8L] = cA("遃끩讙猬痴及쯆ʢꡦn樦䦪禑⽙棣⫺\ud87e켁\ufb12ളⁱ柁㺻塻㙿ᑪ郓(Ⅎ".toCharArray(), 91184L, -143028224);
      qU[9] = cA("Ⱍ\uf58a\ue7d0ᣞ\uf8f9".toCharArray(), 42634L, (int)-1934141709L);
      qU[(int)10L] = cA("炮釈ቒ澾㯪薺㩚⮤轌惫ꓵ睊ᢰ㣉讯첋噙᪻稜菵瞵\udcfd\uec1e츱쁨⃗".toCharArray(), 5551L, (int)1257714362L);
      qU[(int)11L] = cA("ᴖƠ엂᳖倽ᨭ⣫⨦䧖癜െ箖驼ਣ펱酫\udf7e暗໐\uddae\uddf2伙\ue130".toCharArray(), 85501L, (int)763561619L);
      qU[12] = cA("跬∨氪뻣ἡ孛ᙹ鵢鈺໓臾㏪㴵젏ꋫ큭ﻴ汜곴䠸Ӑ罗๚趺\ue60b謼硖\uec6cꅳ".toCharArray(), 71090L, (int)2052053974L);
   }
}
