import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class DropHotbar1 extends Module {
   private final SettingGroup BY = this.settings.getDefaultGroup();
   private final Setting<Item> lh = this.BY
      .add(((Builder)((Builder)((Builder)new Builder().name("item")).description("Item to drop.")).defaultValue(Items.DIRT)).build());
   private final Setting<DropHotbar> cN = this.BY
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("mode"))
                  .description("Hotbar: switch & drop 1 stack/tick. Inventory: drop all matching stacks in 1 tick."))
               .defaultValue(DropHotbar.mP))
            .build()
      );
   private final Setting<Boolean> sn = this.BY
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("auto-refill"))
                  .description("Automatically refill hotbar from inventory (Hotbar mode only)."))
               .defaultValue(true))
            .build()
      );
   private static String[] oL = new String[8];

   public DropHotbar1() {
      super(StudentAddon3.Df, "drop-hotbar", "Auto switch & drop selected item.");
   }

   @EventHandler
   private void kI(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.interactionManager != null) {
         Item e = (Item)this.lh.get();
         if (e != null && e != Items.AIR) {
            if (this.cN.get() == DropHotbar.dv) {
               for (int a = (int)0L; a < this.mc.player.method_31548().method_5439(); a++) {
                  if (this.mc.player.method_31548().method_5438(a).isOf(e)) {
                     this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, this.kJ(a), 1, SlotActionType.THROW, this.mc.player);
                  }
               }
            } else {
               int c = this.kK(e);
               if (c == (int)-1L && (Boolean)this.sn.get()) {
                  int b = this.kL(e);
                  if (b != (int)-1L) {
                     this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, b, (int)0L, SlotActionType.QUICK_MOVE, this.mc.player);
                  }

                  return;
               }

               if (c != (int)-1L) {
                  this.mc.player.method_31548().setSelectedSlot(c);
                  if (!this.mc.player.method_6047().isEmpty()) {
                     this.mc.player.dropSelectedItem(true);
                  }
               }
            }
         }
      }
   }

   private int kJ(int inventorySlot) {
      return a < 9 ? (int)36L + a : a;
   }

   private int kK(Item item) {
      for (int a = (int)0L; a < (int)9L; a++) {
         if (this.mc.player.method_31548().method_5438(a).isOf(b)) {
            return a;
         }
      }

      return -1;
   }

   private int kL(Item item) {
      for (int a = 9; a < this.mc.player.method_31548().method_5439(); a++) {
         if (this.mc.player.method_31548().method_5438(a).isOf(b)) {
            return a;
         }
      }

      return (int)-1L;
   }

   static {
      kN();
   }

   private static String kM(char[] var0, long var1, int var3) {
      int var4 = (int)-1388552287L ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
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

   private static void kN() {
      oL[(int)0L] = kM("鶈倳灬蟋\udd7b頕躈ͫ㎺ᗨࡽ".toCharArray(), 99611L, -79697660);
      oL[(int)1L] = kM("ｅ炱䥏筺췭诹ၑ窟㡹\uea59氵;䟳".toCharArray(), 8810L, (int)2134665841L);
      oL[(int)2L] = kM(
         "쐈語婾勭떄䍅ꂌ呯뒚\ue8dc氳\ud8af텿\ue2a5Ξ調\uf2b8옹◨掐詬瘕\u2427\uf897ᾊ韭㽿ꆜ渗趲뎊眖ￋ䩂䬔턃矬ᗛ䒘쏊ﮗጏᢕ磝압쿗Ꙟᖛ\udb0b뭚ۆퟟ联\u0c5bꏒ釟\uf8d4믘昊凜썔籔࣐跘ᗐ\ue802ꀾᮮ\udc06\ued1cꮅᣯ㰀撅\uf8fa⣪鿼椹䬗궼풳⫳"
            .toCharArray(),
         82582L,
         -1749281736
      );
      oL[(int)3L] = kM("赢ㆫ栢뭪".toCharArray(), 92305L, (int)-1740607237L);
      oL[(int)4L] = kM("굮鮌䑫ꢲ".toCharArray(), 36037L, (int)-1697637305L);
      oL[5] = kM(
         "\uf6da\ud7fc丢ꓔ\uee99ኼ쬃敞\ue349\ua95cഓ瀃퍥첟賭ﭪ堐䂶⇖\ued5fʴ㩕ꍰ㘣>縘Ⓢؿ㡚\uf58f࠱ᜒ볚㋆⢄ổ熙䗓밋區脚珐\udbceﶇ溴冒บ㺝\u0bd3ᰇ濒ᛚ抑缛떚\ue9df雓믑\uef96쇂쇕\ud9d3".toCharArray(),
         51549L,
         (int)1107956599L
      );
      oL[(int)6L] = kM("㿟敶揶螤\udda4ႎⰱ\u13feቼ䎪鋶♯꺉䵭뭚翝韘숧쎞䔤ﹱ⺳㣓䥴偈ȘӞ﴿\uf6b5摫촛섲鱂".toCharArray(), 46888L, (int)-204839165L);
      oL[7] = kM("·轼\ue487脴桱\udd3f㲓澩䉧ㄵ\uf723".toCharArray(), 17459L, -1392902766);
   }
}
