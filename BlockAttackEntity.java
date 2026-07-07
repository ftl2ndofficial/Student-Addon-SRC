import java.util.Set;
import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.EntityType;

public class BlockAttackEntity extends Module {
   private final SettingGroup fx = this.settings.getDefaultGroup();
   private final Setting<Boolean> xx = this.fx
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("enabled")).description("Enable block attack")).defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Set<EntityType<?>>> Dx = this.fx
      .add(
         ((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)((meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder)new meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder()
                  .name("blocked-entities"))
               .description("Entities that cannot be attacked"))
            .defaultValue(new EntityType[0])
            .build()
      );
   private static String[] yX = new String[(int)6L];

   public BlockAttackEntity() {
      super(StudentAddon3.Df, "block-attack-entity", "Block attacking selected entities.");
   }

   @EventHandler
   private void gF(AttackEntityEvent event) {
      if ((Boolean)this.xx.get()) {
         if (((Set)this.Dx.get()).contains(a.entity.getType())) {
            a.cancel();
         }
      }
   }

   static {
      gH();
   }

   private static String gG(char[] var0, long var1, int var3) {
      int var4 = (int)798597507L ^ var3;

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

   private static void gH() {
      yX[0] = gG("Ᏽ飩栿\ue0a1妋븠漏䢝昷燒\u009d῀铬㜾䮺\udc6b쇵\u0bd6翝".toCharArray(), 6676L, (int)607967794L);
      yX[(int)1L] = gG("⚭뮻糇촭뛘ᕺ晊".toCharArray(), 62L, (int)-1151687396L);
      yX[(int)2L] = gG("半쓅್Ṭझ됟멧輳ݮ眚Ș쟠諅㋳㲘ⲯ\uef07\uf4fe咷軲念쏣蝒叓\uebf8\u0fdcᙔ聯慵냉\uee57쩚‟ና".toCharArray(), 11063L, (int)918324200L);
      yX[3] = gG("偿嫃\ud945൜浅\udcf8偗\ue743쥪ꈨ䛈\ueac4摣≘述賻ឝ듁☎".toCharArray(), 13035L, (int)1713955989L);
      yX[(int)4L] = gG("匇멱吧讞\udda0⽞\uec42閜㻪ꪹ䎃屚莺真\ue39cﳮ춞▿\u0a7d刋Ꝗ㥕갳俷鉻혉쓎☾旿６ꓚ摛".toCharArray(), 52869L, (int)-1067737042L);
      yX[5] = gG("㺁⏗衄혐寽\uf500䶻앢\uea39ৡᰋ洆発蔦\u0edb軼".toCharArray(), 67225L, -1475716135);
   }
}
