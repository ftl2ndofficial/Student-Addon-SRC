import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

public class AutoLogin extends Module {
   private final SettingGroup qJ = this.settings.getDefaultGroup();
   private final Setting<String> kb = this.qJ
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("file-name"))
                  .description("Tên file txt trong thư mục .minecraft (ví dụ: accounts.txt). Để trống nếu không dùng file."))
               .defaultValue("accounts.txt"))
            .build()
      );
   private final Setting<List<String>> yD = this.qJ
      .add(
         ((meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
                  .name("accounts"))
               .description("Manual accounts, format: name:password"))
            .build()
      );
   private List<String[]> gr = new ArrayList<>();
   private boolean eP = (boolean)((int)0L);
   private static String[] FF = new String[(int)9L];

   public AutoLogin() {
      super(StudentAddon3.Df, "Auto Login", "Auto login when join server.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.eP = false;
         this.gr = new ArrayList<>();
         String h = ((String)this.kb.get()).trim();
         if (!h.isEmpty()) {
            Path e = MinecraftClient.getInstance().runDirectory.toPath().resolve(h);
            if (Files.exists(e)) {
               try {
                  for (String c : Files.readAllLines(e)) {
                     String a = c.trim();
                     if (!a.isEmpty()) {
                        String[] b = a.split(":", 2);
                        if (b.length == 2) {
                           List var10000 = this.gr;
                           String[] var10001 = new String[(int)2L];
                           var10001[(int)0L] = b[(int)0L].trim();
                           var10001[(int)1L] = b[1].trim();
                           var10000.add(var10001);
                        }
                     }
                  }
               } catch (IOException var8) {
               }
            }
         }

         for (String g : (List)this.yD.get()) {
            String[] f = g.trim().split(":", (int)2L);
            if (f.length == 2) {
               List var12 = this.gr;
               String[] var13 = new String[(int)2L];
               var13[(int)0L] = f[(int)0L].trim();
               var13[1] = f[(int)1L].trim();
               var12.add(var13);
            }
         }

         if (this.gr.isEmpty()) {
            this.toggle();
         }
      }
   }

   @EventHandler
   private void dc(Pre event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         if (!this.eP) {
            this.eP = true;
            String b = this.mc.player.method_5477().getString();
            String c = this.dd(b);
            if (c != null) {
               this.mc.player.networkHandler.sendChatCommand(c + "");
            }
         }
      }
   }

   private String dd(String name) {
      for (String[] a : this.gr) {
         if (a[(int)0L].equalsIgnoreCase(b)) {
            return a[1];
         }
      }

      return null;
   }

   private static CallSite de(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "l ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      dg();
   }

   private static String df(char[] var0, long var1, int var3) {
      int var4 = (int)-506168795L ^ var3;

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

   private static void dg() {
      FF[(int)0L] = df("\ue1e3틴탚Űㆤ臩ਡ䟘⧖\u0ad7".toCharArray(), 51248L, (int)-2128371949L);
      FF[1] = df("ᄲ騐晟㼮\uefa3决ꛮ쬒褋".toCharArray(), 8855L, -1532327076);
      FF[(int)2L] = df("暐㦐䈵ⱨ凉\uda3b\udfea\uebbc".toCharArray(), 99403L, 1812242591);
      FF[3] = df(
         "紤츋퓈띗ộ쇮哂暂ꔫ䚽欂泫ꧬ졩⥬㒠ᡞ㚚뼲穃⦴钇뇞䷺\udcbeᐜ\ue87eṱ\udfd1憔눰続\ue7c0鯙⫗⽑巘∅艞蜁舖\ueb4d\ue28eﾎ업\uf1cf鞏堜翗찞㭃齙鹀벆逘틃̀\ue18f檓ต\u125f檭螽蓟媔甓䒷ؙ㚘逸풀Ộ䌾\ue4e9░·㸸︳✹ⷯ鸔ﲄ謼㦐燼᪑\uf497;\uef3e嫑"
            .toCharArray(),
         11132L,
         -1907230568
      );
      FF[(int)4L] = df("뫃뫀⌄꿀烋\ued03騲籴\ueb82ꩽ䉖౿".toCharArray(), 73453L, -1183760238);
      FF[5] = df("騋ᔺ澕ൢ穟\ue099\uf77e\uec56跛盨\uede1됺ᯂث릌ᓳ퀖\uf53bዽ﯁ᐑ首濫청仼넗⠛䆖\ue81b\u0ae5ⱎ闾䔗ᢖ洞㆐쭖\ue683".toCharArray(), 89759L, -734769806);
      FF[(int)6L] = df("矔㥼牂脼\udda6躉ꖩ\ueda0\uf6f7】瞚\u2e68궄袸떱厯傖ΰ뮛ꦱ璖\ud844뾚᳅\ue24e捞嘉ऱ".toCharArray(), 59097L, (int)1784714361L);
      FF[(int)7L] = df("\ue731溣".toCharArray(), 69809L, -1446469719);
      FF[(int)8L] = df("♂".toCharArray(), 83918L, (int)-335516806L);
   }
}
