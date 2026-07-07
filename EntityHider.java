import java.util.Set;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.entity.EntityType;

public class EntityHider extends Module {
   private static EntityHider Cf;
   private final SettingGroup hU = this.settings.getDefaultGroup();
   private final Setting<Set<EntityType<?>>> hT = this.hU
      .add(((Builder)((Builder)new Builder().name("hidden-entities")).description("Entities to hide")).defaultValue(new EntityType[0]).build());
   private static String[] wX = new String[4];

   public EntityHider() {
      super(StudentAddon3.Df, "entity-hider", "Hides selected entities client-side.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         Cf = this;
      }
   }

   public void onDeactivate() {
      Cf = null;
   }

   public static boolean ln(EntityType<?> entityType) {
      return Cf != null && Cf.isActive() ? ((Set)Cf.hT.get()).contains(a) : false;
   }

   static {
      lp();
   }

   private static String lo(char[] var0, long var1, int var3) {
      int var4 = -534829674 ^ var3;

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

   private static void lp() {
      wX[(int)0L] = lo("\u1fd5\uda87絖䥊䱂쟞诊귯輡囯ӿ\ufff9".toCharArray(), 74719L, (int)660747512L);
      wX[1] = lo("똍㣣\udd0f\ue5ae꺨葼ኳ剔矾렿퉁盫ᠤ\udd74愫釺".toCharArray(), 86807L, -483359196);
      wX[(int)2L] = lo("⯬⸸瘎⤒䦧銗譍攺\u0ad4⎬뿙뗛겈λ롾췪Ŷ级淓壇ၼ䜰귥晗䎺쾓\uf197潺Ꚓ廓蘓ఌ퐀ޙ\uf813薍".toCharArray(), 4694L, 1240036516);
      wX[3] = lo("崑퓂㶺敗㗢깛벋❚늵臽穷骛뒥켸ᗭ".toCharArray(), 83444L, (int)115800947L);
   }
}
