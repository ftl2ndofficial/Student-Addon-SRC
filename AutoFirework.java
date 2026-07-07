import java.lang.reflect.Field;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;

public class AutoFirework extends Module {
   private final SettingGroup vm = this.settings.getDefaultGroup();
   private final Setting<Integer> BJ = this.vm
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("delay-ticks")).description("Thời gian giữa mỗi lần dùng firework (ticks).")).defaultValue(20))
            .min(1)
            .sliderMax(5000)
            .build()
      );
   private final Setting<Integer> vG = this.vm
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("hotbar-slot")).description("Slot hotbar để giữ firework (1-9).")).defaultValue((int)1L))
            .min(1)
            .max(9)
            .build()
      );
   private int Az = 0;
   private static String[] mO = new String[(int)7L];

   public AutoFirework() {
      super(StudentAddon3.Df, "Auto Firework", "Auto refill and use firework rockets.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.Az = 0;
      }
   }

   private int cF() {
      try {
         Field a = this.mc.player.method_31548().getClass().getDeclaredField("selectedSlot");
         a.setAccessible((boolean)((int)1L));
         return (Integer)a.get(this.mc.player.method_31548());
      } catch (Exception b) {
         b.printStackTrace();
         return (int)0L;
      }
   }

   private void cG(int slot) {
      try {
         Field a = this.mc.player.method_31548().getClass().getDeclaredField("selectedSlot");
         a.setAccessible((boolean)((int)1L));
         a.set(this.mc.player.method_31548(), c);
      } catch (Exception b) {
         b.printStackTrace();
      }
   }

   @EventHandler
   private void cH(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (this.mc.player.method_6128()) {
            int c = (Integer)this.vG.get() - (int)1L;
            if (!this.mc.player.method_31548().method_5438(c).isOf(Items.FIREWORK_ROCKET)) {
               FindItemResult a = InvUtils.find(new Item[]{Items.FIREWORK_ROCKET});
               if (a.found()) {
                  InvUtils.move().from(a.slot()).toHotbar(c);
               }
            } else {
               this.Az++;
               if (this.Az >= (Integer)this.BJ.get()) {
                  this.Az = 0;
                  int d = this.cF();
                  this.cG(c);
                  this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(c));
                  this.mc.interactionManager.interactItem(this.mc.player, Hand.MAIN_HAND);
                  this.mc.player.method_6104(Hand.MAIN_HAND);
                  this.cG(d);
                  this.mc.player.networkHandler.method_52787(new UpdateSelectedSlotC2SPacket(d));
               }
            }
         }
      }
   }

   static {
      cJ();
   }

   private static String cI(char[] var0, long var1, int var3) {
      int var4 = (int)1098618016L ^ var3;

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

   private static void cJ() {
      mO[(int)0L] = cI("䆍䥘窣\uedf4쬴剗⤲\uf361懥婱㽦혻⫏◓쐊\ue66f쒯ᧂ跚⫗┲筴뒅唲ꝉ轰壨뷔㍞⟭┰ߜ៕圊㘇묈釀".toCharArray(), 37125L, -1493962814);
      mO[1] = cI("쇝躪䱞櫓奈ᭇ₃࣌띄驶퉪".toCharArray(), 21082L, -148636913);
      mO[(int)2L] = cI(
         "毱ᷳꪯ卲\ue755❪7矦\uf0c6땛秙\uf2a2쌃⃬朮\u0012\u2d2a鋚✺〿\ueb5aﲛ\udfbe\uf8fbޡᷱ\ud99d鬟멛\uf696⿌돺炟⢜\uf7dc멈傝\udf07\ue1d2㶎㋋밂ꬍ楒뉒".toCharArray(),
         88626L,
         (int)933627879L
      );
      mO[3] = cI("띒⑴ꃆ\uef34뛼⨁죇䲍\ue32c㖜\uf701탙ㆆ".toCharArray(), 19494L, (int)2063494165L);
      mO[4] = cI("㯣뇍烽宧\ue2e5鐇\u07b9뺫砫࡚쯈嵿ᓜ츾蘞\uda78\uef58첺ꏾ㧽勵鐏뮳헠\uea36佯빵ۛ獵匮䙓Ά᫁文".toCharArray(), 55982L, -461588144);
      mO[(int)5L] = cI("ﰪ쇨\uf75e僖늅ᐘ읚臮\uea2b尢⑸".toCharArray(), 86425L, 579368595);
      mO[(int)6L] = cI("ꥰ뮒釦䯊뿏䷡겋떻\ue55a햕髅㶻".toCharArray(), 10742L, (int)1530296885L);
   }
}
