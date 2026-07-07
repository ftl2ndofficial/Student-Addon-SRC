import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.OpenScreenEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.screen.slot.SlotActionType;

public class AutoInvTotem extends Module {
   private final SettingGroup tE = this.settings.getDefaultGroup();
   private final Setting<Integer> rp = this.tE
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("delay")).description("Delay in ticks before moving totem")).defaultValue((int)3L))
            .min((int)1L)
            .max(20)
            .sliderMin((int)1L)
            .sliderMax((int)20L)
            .build()
      );
   private final Setting<Boolean> gD = this.tE
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("move-from-hotbar"))
                  .description("Also move totems from hotbar slots"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> uu = this.tE
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("open-inv"))
                  .description("Automatically open inventory when totem pops"))
               .defaultValue(Boolean.valueOf((boolean)((int)0L))))
            .build()
      );
   private final Setting<Integer> U = this.tE
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("inv-open-delay")).description("Ticks to wait before opening inventory after totem pop"))
                  .defaultValue((int)2L))
               .min((int)1L)
               .max(10)
               .sliderMin((int)1L)
               .sliderMax(10)
               .visible(() -> (Boolean)this.uu.get()))
            .build()
      );
   private final Setting<Integer> re = this.tE
      .add(
         ((Builder)((Builder)((Builder)((Builder)new Builder().name("inv-close-delay")).description("Ticks to wait before closing inventory after opening"))
                  .defaultValue(8))
               .min(5)
               .max((int)20L)
               .sliderMin((int)5L)
               .sliderMax(20)
               .visible(() -> (Boolean)this.uu.get()))
            .build()
      );
   private boolean Bn = (boolean)((int)0L);
   private int EH = (int)0L;
   private boolean cC = false;
   private boolean lq = (boolean)((int)0L);
   private int cD = 0;
   private int ok = 0;
   private boolean pH = false;
   private static String[] tL = new String[12];

   public AutoInvTotem() {
      super(StudentAddon3.fB, "Auto-Inv-Totem", "Auto fill totem to offhand when open inventory.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.cK();
      }
   }

   public void onDeactivate() {
      this.cL();
   }

   private void cK() {
      if (this.mc.player != null) {
         this.cC = this.cU();
         this.Bn = false;
         this.EH = (int)0L;
         this.cL();
      }
   }

   private void cL() {
      this.lq = false;
      this.cD = 0;
      this.ok = 0;
      this.pH = false;
   }

   @EventHandler
   private void cM(GameJoinedEvent event) {
      this.cK();
   }

   @EventHandler
   private void cN(Receive event) {
      if (b.packet instanceof EntityStatusS2CPacket a
         && a.getStatus() == (int)35L
         && this.mc.player != null
         && a.getEntity(this.mc.world) == this.mc.player
         && (Boolean)this.uu.get()
         && this.mc.currentScreen == null) {
         this.lq = (boolean)((int)1L);
         this.cD = (Integer)this.U.get();
      }
   }

   @EventHandler
   private void cO(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null) {
         this.cP();
         boolean b = this.cU();
         if (this.cC && !b) {
            this.Bn = (boolean)((int)1L);
            if (this.mc.currentScreen instanceof InventoryScreen) {
               this.EH = (Integer)this.rp.get();
            }
         }

         this.cC = b;
         if (b && this.Bn) {
            this.Bn = (boolean)((int)0L);
            this.EH = (int)0L;
         }
      }
   }

   private void cP() {
      if (this.lq && this.cD > 0) {
         this.cD--;
         if (this.cD == 0 && this.mc.currentScreen == null) {
            this.mc.setScreen(new InventoryScreen(this.mc.player));
            this.pH = (boolean)((int)1L);
            this.ok = (Integer)this.re.get();
            this.lq = false;
         }
      }

      if (this.pH && this.ok > 0) {
         this.ok -= (int)1L;
         if (this.ok == 0 && this.mc.currentScreen instanceof InventoryScreen) {
            this.mc.setScreen(null);
            this.pH = false;
         }
      }

      if (this.pH && !(this.mc.currentScreen instanceof InventoryScreen)) {
         this.pH = false;
         this.ok = 0;
      }
   }

   @EventHandler
   private void cQ(OpenScreenEvent event) {
      if (a.screen instanceof InventoryScreen && this.Bn && this.mc.player != null) {
         this.EH = (Integer)this.rp.get();
      }
   }

   @EventHandler
   private void cR(Post event) {
      if (this.EH > 0 && this.mc.player != null) {
         this.EH -= (int)1L;
         if (this.EH == 0) {
            this.cS();
         }
      }
   }

   private void cS() {
      int c = this.cT();
      if (c != -1) {
         try {
            int a = c < (int)9L ? c + (int)36L : c;
            ItemStack b = this.mc.player.method_6079();
            if (b.isEmpty()) {
               this.mc.interactionManager.clickSlot((int)0L, a, (int)40L, SlotActionType.SWAP, this.mc.player);
            } else {
               this.mc.interactionManager.clickSlot((int)0L, a, 0, SlotActionType.PICKUP, this.mc.player);
               this.mc.interactionManager.clickSlot(0, 45, 0, SlotActionType.PICKUP, this.mc.player);
               this.mc.interactionManager.clickSlot((int)0L, a, 0, SlotActionType.PICKUP, this.mc.player);
            }

            this.Bn = (boolean)((int)0L);
         } catch (Exception var4) {
         }
      }
   }

   private int cT() {
      for (int a = (int)9L; a < (int)36L; a++) {
         if (this.mc.player.method_31548().method_5438(a).getItem() == Items.TOTEM_OF_UNDYING) {
            return a;
         }
      }

      if ((Boolean)this.gD.get()) {
         for (int b = (int)0L; b < (int)9L; b++) {
            if (this.mc.player.method_31548().method_5438(b).getItem() == Items.TOTEM_OF_UNDYING) {
               return b;
            }
         }
      }

      return -1;
   }

   private boolean cU() {
      if (this.mc.player == null) {
         return false;
      }

      ItemStack a = this.mc.player.method_6079();
      return (boolean)(!a.isEmpty() && a.getItem() == Items.TOTEM_OF_UNDYING ? true : (int)0L);
   }

   static {
      cY();
   }

   private static String cX(char[] var0, long var1, int var3) {
      int var4 = 731294232 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void cY() {
      tL[(int)0L] = cX("㟄咼䦼箜孇웗酳颰䓜꾺Ξ艢ླྀ녝穭趚볔퍼燉뱖뻼\uaaf8푏ය︰侲嗔果\uee1e棶葱ᄉ練I洃\ue588年\u000eꖟ㞎邊鐋⋛\u171d㑞穉지毋⤓Ғ皟\udb0f씛踍".toCharArray(), 71735L, (int)-1027690829L);
      tL[(int)1L] = cX("䗗科괷쾍힐\ue1bcˀ㐡".toCharArray(), 56090L, 610421224);
      tL[2] = cX("煞⪢폒㋖瀮".toCharArray(), 89076L, -725444894);
      tL[(int)3L] = cX("祱禔ₖ銌\ue9a6陳煯窛Ẅ䄩哪㵄㘨\uf6e8랲쳯֨쐲\ue313脼\uec98孱켗ꃞ青\ue999脟缈賶僺쉐胟잁⊏赟쩝츌♌律ᑙ伋㙇翚\ud840鯌泖㭀".toCharArray(), 4067L, (int)168906676L);
      tL[(int)4L] = cX("됀都㢫֖燥묿뇿茙ꏜ㢹ꆧ拌耥훎＾札ꎿǳ閜籍ﺓ䷗㉺塐ꬪ堲뉴\ud91c淾퓩憱넫ᤕ帜".toCharArray(), 40289L, (int)-1817164854L);
      tL[5] = cX("⮕熌\uda0e\udd34ዲ▾匢籎췜ᛜﲲ窷蝦퍝䋱ܯ屙컟\uea5e\ueb9a\u1c39\uf7e3㴛\ue311ఋ䏔裨\ue6e2玟즨쵶ꮺŎ닁ᖖ孌貈᧐䮓兗恜籆Ḋ믜".toCharArray(), 53496L, 1302338132);
      tL[(int)6L] = cX("评옔ॼ퍼⩗궏㎻쏠蘘\uf38e嘊횲龚ꦏ躭ĺ깔䝐얥\udafe\uf1d6㵼\u0893\ueed0\uf589ㇴ夔呜䤞頶몰䊩⒓뻁ᆆ㬌㑄\uf886\ue756Ⳇ쩊㾍\ue21f戍틞ﺀ沞聊ஐ辒墕怔".toCharArray(), 35051L, -2100668748);
      tL[7] = cX("㟖刏硜萒趷䛁軉ꓴ챭辦\udefeಎ䷠벼悷".toCharArray(), 28688L, 861377927);
      tL[8] = cX("巷㸽铕㏐ᙟᩘ臑ԑ\uecce槝呾僤ꓻꭘ퉣㾌嵰舝ᭈ䞴蔲懕\udc9e류朏떻電\uf449絟켮탲돐셗\u10cc".toCharArray(), 65980L, (int)1158533374L);
      tL[9] = cX("齃₇㸴ꀆ뭂ﲯ瀫\udea1皅㱍캛ᇇ엍䤄".toCharArray(), 16646L, 211169327);
      tL[10] = cX("णꫜ堺루⢚⎾㠘ꯩ翦싍q囫\ueb9aﮒ".toCharArray(), 98316L, (int)2088224346L);
      tL[(int)11L] = cX("\uec2e젴㴨\ua87a鏁\ua83b貜\ued40Ѐﾒ㷆⒰ᖹ쁭Ⓩ帽".toCharArray(), 27362L, (int)-239440039L);
   }
}
