import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class AutoBuff2 extends Module {
   private final SettingGroup z = this.settings.getDefaultGroup();
   private final Setting<Boolean> eC = this.z.add(((Builder)((Builder)new Builder().name("Strength")).defaultValue(true)).build());
   private final Setting<Boolean> yY = this.z.add(((Builder)((Builder)new Builder().name("Speed")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
   private final Setting<Boolean> iW = this.z
      .add(((Builder)((Builder)new Builder().name("FireResistance")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
   private final Setting<Boolean> bd = this.z
      .add(((Builder)((Builder)new Builder().name("InstantHealing")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
   private final Setting<Integer> yF = this.z
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("HealHP"))
                  .defaultValue((int)8L))
               .min((int)0L)
               .max((int)20L)
               .visible(() -> (Boolean)this.bd.get()))
            .build()
      );
   private final Setting<Boolean> pF = this.z.add(((Builder)((Builder)new Builder().name("Regeneration")).defaultValue(true)).build());
   private final Setting<AutoBuff1> vy = this.z
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("RegenTrigger"))
                  .defaultValue(AutoBuff1.Dw))
               .visible(() -> (Boolean)this.pF.get()))
            .build()
      );
   private final Setting<Integer> jj = this.z
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("RegenHP"))
                  .defaultValue((int)8L))
               .min(0)
               .max(20)
               .visible(() -> (Boolean)this.pF.get() && this.vy.get() == AutoBuff1.vD))
            .build()
      );
   private final Setting<Boolean> qp = this.z
      .add(((Builder)((Builder)new Builder().name("OnlyOnGround")).defaultValue(Boolean.valueOf((boolean)((int)1L)))).build());
   private final Setting<Boolean> br = this.z.add(((Builder)((Builder)new Builder().name("Refill")).defaultValue(true)).build());
   private final Setting<Integer> tN = this.z
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                     .name("RefillSlot"))
                  .defaultValue(8))
               .min((int)0L)
               .max((int)8L)
               .visible(() -> (Boolean)this.br.get()))
            .build()
      );
   private final Timer iZ = new Timer();
   private static String[] DB = new String[(int)13L];

   public AutoBuff2() {
      super(StudentAddon3.fB, "AutoBuff", "Automatically throws splash potions to buff yourself");
   }

   @EventHandler
   public void cb(Pre e) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (!(Boolean)this.qp.get() || this.mc.player.method_24828()) {
            if (this.mc.player.field_6012 > (int)80L) {
               if (this.iZ.xO(1000L)) {
                  if (this.ce()) {
                     this.mc
                        .getNetworkHandler()
                        .method_52787(
                           new Full(
                              this.mc.player.method_23317(),
                              this.mc.player.method_23318(),
                              this.mc.player.method_23321(),
                              this.mc.player.method_36454(),
                              90.0F,
                              this.mc.player.method_24828(),
                              this.mc.player.field_5976
                           )
                        );
                     if (!this.mc.player.method_6059(StatusEffects.SPEED) && (Boolean)this.yY.get() && (this.cg(AutoBuff.nx) || this.ch(AutoBuff.nx))) {
                        this.cc(AutoBuff.nx);
                     }

                     if (!this.mc.player.method_6059(StatusEffects.STRENGTH) && (Boolean)this.eC.get() && (this.cg(AutoBuff.bM) || this.ch(AutoBuff.bM))) {
                        this.cc(AutoBuff.bM);
                     }

                     if (!this.mc.player.method_6059(StatusEffects.FIRE_RESISTANCE) && (Boolean)this.iW.get() && (this.cg(AutoBuff.mg) || this.ch(AutoBuff.mg))
                        )
                      {
                        this.cc(AutoBuff.mg);
                     }

                     if (this.mc.player.method_6032() + this.mc.player.method_6067() < ((Integer)this.yF.get()).intValue()
                        && (Boolean)this.bd.get()
                        && (this.cg(AutoBuff.vA) || this.ch(AutoBuff.vA))) {
                        this.cc(AutoBuff.vA);
                     }

                     if ((Boolean)this.pF.get() && (this.cg(AutoBuff.un) || this.ch(AutoBuff.un))) {
                        boolean a = (boolean)(!this.mc.player.method_6059(StatusEffects.REGENERATION) && this.vy.get() == AutoBuff1.Dw ? (int)1L : (int)0L);
                        boolean b = (boolean)(this.mc.player.method_6032() + this.mc.player.method_6067() < ((Integer)this.jj.get()).intValue()
                              && this.vy.get() == AutoBuff1.vD
                           ? (int)1L
                           : 0);
                        if (a != 0 || b != 0) {
                           this.cc(AutoBuff.un);
                        }
                     }

                     this.mc
                        .getNetworkHandler()
                        .method_52787(
                           new Full(
                              this.mc.player.method_23317(),
                              this.mc.player.method_23318(),
                              this.mc.player.method_23321(),
                              this.mc.player.method_36454(),
                              this.mc.player.method_36455(),
                              this.mc.player.method_24828(),
                              this.mc.player.field_5976
                           )
                        );
                     this.mc.getNetworkHandler().method_52787(new UpdateSelectedSlotC2SPacket(this.mc.player.method_31548().getSelectedSlot()));
                     this.iZ.xS();
                  }
               }
            }
         }
      }
   }

   private void cc(AutoBuff potion) {
      int b = this.cf(a);
      if (b == (int)-1L) {
         if ((Boolean)this.br.get()) {
            b = this.cd(a);
         }

         if (b == -1) {
            return;
         }
      }

      this.mc.getNetworkHandler().method_52787(new UpdateSelectedSlotC2SPacket(b));
      this.mc.getNetworkHandler().method_52787(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, this.mc.player.method_36454(), 90.0F));
   }

   private int cd(AutoBuff potion) {
      for (int c = 9; c < 36; c++) {
         ItemStack a = this.mc.player.method_31548().method_5438(c);
         if (this.ci(a, d)) {
            int b = (Integer)this.tN.get();
            this.mc.interactionManager.clickSlot(this.mc.player.field_7512.syncId, c, b, SlotActionType.SWAP, this.mc.player);
            return b;
         }
      }

      return (int)-1L;
   }

   private boolean ce() {
      return (boolean)((this.mc.player.method_6059(StatusEffects.SPEED) || !this.yY.get() || !this.cg(AutoBuff.nx) && !this.ch(AutoBuff.nx))
            && (this.mc.player.method_6059(StatusEffects.STRENGTH) || !this.eC.get() || !this.cg(AutoBuff.bM) && !this.ch(AutoBuff.bM))
            && (this.mc.player.method_6059(StatusEffects.FIRE_RESISTANCE) || !this.iW.get() || !this.cg(AutoBuff.mg) && !this.ch(AutoBuff.mg))
            && (
               !(this.mc.player.method_6032() + this.mc.player.method_6067() < ((Integer)this.yF.get()).intValue())
                  || !this.bd.get()
                  || !this.cg(AutoBuff.vA) && !this.ch(AutoBuff.vA)
            )
            && (
               this.mc.player.method_6059(StatusEffects.REGENERATION)
                  || this.vy.get() != AutoBuff1.Dw
                  || !this.pF.get()
                  || !this.cg(AutoBuff.un) && !this.ch(AutoBuff.un)
            )
            && (
               !(this.mc.player.method_6032() + this.mc.player.method_6067() < ((Integer)this.jj.get()).intValue())
                  || this.vy.get() != AutoBuff1.vD
                  || !this.pF.get()
                  || !this.cg(AutoBuff.un) && !this.ch(AutoBuff.un)
            )
         ? (int)0L
         : (int)1L);
   }

   public int cf(AutoBuff potion) {
      for (int a = 0; a < (int)9L; a++) {
         if (this.ci(this.mc.player.method_31548().method_5438(a), b)) {
            return a;
         }
      }

      return (int)-1L;
   }

   public boolean cg(AutoBuff potion) {
      return this.cf(a) != (int)-1L;
   }

   public boolean ch(AutoBuff potion) {
      if (!(Boolean)this.br.get()) {
         return false;
      }

      for (int a = 9; a < (int)36L; a++) {
         if (this.ci(this.mc.player.method_31548().method_5438(a), b)) {
            return true;
         }
      }

      return false;
   }

   public boolean ci(ItemStack stack, AutoBuff potion) {
      if (b == null) {
         return (boolean)((int)0L);
      }

      if (!(b.getItem() instanceof SplashPotionItem)) {
         return (boolean)((int)0L);
      }

      PotionContentsComponent d = (PotionContentsComponent)b.method_58695(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);

      RegistryEntry<StatusEffect> e = switch (c) {
         case bM -> StatusEffects.STRENGTH;
         case nx -> StatusEffects.SPEED;
         case mg -> StatusEffects.FIRE_RESISTANCE;
         case vA -> StatusEffects.INSTANT_HEALTH;
         case un -> StatusEffects.REGENERATION;
      };

      for (StatusEffectInstance a : d.getEffects()) {
         if (a.getEffectType() == e) {
            return true;
         }
      }

      return false;
   }

   static {
      co();
   }

   private static String cn(char[] var0, long var1, int var3) {
      int var4 = (int)1333559475L ^ var3;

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

   private static void co() {
      DB[0] = cn("ꯢ뷔盌䣶鶛캹\uf4cd㾻鞧홋".toCharArray(), 62608L, 1413429900);
      DB[1] = cn("ꇺ醦攫骿ￎ噧".toCharArray(), 60301L, (int)1319332814L);
      DB[2] = cn("佖\uda24ｵꤚ㥩蟩綄㠮ᒈ隬渋\ueccd".toCharArray(), 80456L, (int)-177234561L);
      DB[(int)3L] = cn("䮃旫\udc86\ue46e鶒㣁\ue589\ue3ad㏂靈㤴㬋".toCharArray(), 75842L, (int)-1783586922L);
      DB[4] = cn("⌤倭쪉폏⻕暋ၲ仧駫妼뚦ែ糢ᵚ".toCharArray(), 3873L, 1126195455);
      DB[(int)5L] = cn("ጒ\u1c89႙ࢲᓸ턚繲䴯".toCharArray(), 77413L, (int)-62815321L);
      DB[(int)6L] = cn("옕䔰\uf38aꌘ殾ﾺ⾨論".toCharArray(), 98398L, (int)1929157286L);
      DB[(int)7L] = cn("Ӟୄ孌ᓦ쏖姚礵㹾啟곙㑋\uf671吏樨".toCharArray(), 97720L, 595245282);
      DB[(int)8L] = cn(
         "剳㰴錦탴⸠ꇬ⪪嶞ꩺ\uedec擖搇\ue2d5ᇿ៚鶷䉣ꅘ\ue029⁀龴⚤\uf72eꮻ\ue2f8诊쀲濟㙌漣\ue80a쪶뺖꿕\uefc5뗛䩈谚ﮞ唕ꂝ\ue94dẜ㷛驔䆐手\ue5cd嬃촞⼚돝".toCharArray(), 67334L, (int)504353563L
      );
      DB[(int)9L] = cn("㹦茩璖㮚矸".toCharArray(), 21475L, (int)-475292763L);
      DB[(int)10L] = cn("똜䴖\uf3dcᲶ蕐\uda08핔䤖굊テ뛕ꮵ".toCharArray(), 28611L, -685723602);
      DB[(int)11L] = cn("煮迎ᤴ훮瘐呹".toCharArray(), 20998L, (int)-243296329L);
      DB[(int)12L] = cn("鑟\ueb0e蝁ܖ鼀䶍\uf09e".toCharArray(), 78997L, (int)1851298475L);
   }
}
