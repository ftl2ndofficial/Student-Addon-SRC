import java.io.FileWriter;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.nio.file.Path;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public class ScoreboardDump extends Module {
   private boolean id = (boolean)((int)0L);
   private static String[] jB = new String[30];

   public ScoreboardDump() {
      super(StudentAddon3.tq, "Scoreboard-Dump", "Dump scoreboard to chat.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.id = (boolean)((int)0L);
      }
   }

   @EventHandler
   private void qC(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null && this.mc.player != null && !this.id) {
         Scoreboard d = this.mc.world.method_8428();
         ScoreboardObjective e = d.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (e == null) {
            this.mc.player.method_7353(Text.literal("§cKhông có scoreboard sidebar!"), (boolean)((int)0L));
            this.id = true;
            this.toggle();
         } else {
            StringBuilder f = new StringBuilder();
            f.append("========== TITLE ==========\n");
            this.qD(f, e.getDisplayName(), 0);
            f.append("\n");
            d.getKnownScoreHolders().stream().filter(cx -> (boolean)(d.getScore(cx, e) != null ? (int)1L : (int)0L)).sorted((cx, dx) -> {
               ReadableScoreboardScore ex = d.getScore(cx, e);
               ReadableScoreboardScore fx = d.getScore(dx, e);
               return Integer.compare(fx.getScore(), ex.getScore());
            }).forEach(dx -> {
               ReadableScoreboardScore ex = d.getScore(dx, e);
               Team fx = d.getScoreHolderTeam(dx.getNameForScoreboard());
               f.append("========== [score=").append(ex.getScore()).append("] ==========\n");
               f.append("holder: ").append(dx.getNameForScoreboard()).append("\n");
               if (fx != null) {
                  f.append("  -- PREFIX --\n");
                  this.qD(f, fx.getPrefix(), (int)1L);
                  f.append("  -- SUFFIX --\n");
                  this.qD(f, fx.getSuffix(), 1);
                  f.append("  -- TEAM OPTIONS --\n");
                  f.append("  nameVisible: ").append(fx.method_1199()).append("\n");
                  f.append("  color: ").append(fx.method_1202()).append("\n");
               } else {
                  f.append("  (no team)\n");
               }

               f.append("\n");
            });
            Path g = this.mc.runDirectory.toPath().resolve("scoreboard_dump.txt");

            try (FileWriter a = new FileWriter(g.toFile())) {
               a.write(f.toString());
               this.mc.player.method_7353(Text.literal(g + ""), (boolean)((int)0L));
            } catch (IOException b) {
               this.mc.player.method_7353(Text.literal(b.getMessage() + ""), (boolean)((int)0L));
            }

            this.id = (boolean)((int)1L);
            this.toggle();
         }
      }
   }

   private void qD(StringBuilder sb, Text text, int depth) {
      String e = "  ".repeat(d);
      String f = c.getString();
      TextColor g = c.getStyle().getColor();
      String var10000;
      if (g != null) {
         Object[] var10001 = new Object[(int)1L];
         var10001[0] = g.getRgb();
         var10000 = String.format("#%06X", var10001);
      } else {
         var10000 = "none";
      }

      String h = var10000;
      b.append(e)
         .append("[\"")
         .append(f)
         .append("\"")
         .append(" color=")
         .append(h)
         .append(c.getStyle().isBold() ? " BOLD" : "")
         .append(c.getStyle().isItalic() ? " ITALIC" : "")
         .append(c.getStyle().isUnderlined() ? " UNDERLINE" : "")
         .append(c.getStyle().isStrikethrough() ? " STRIKETHROUGH" : "")
         .append(c.getStyle().isObfuscated() ? " OBFUSCATED" : "")
         .append("]\n");

      for (Text a : c.getSiblings()) {
         this.qD(b, a, d + (int)1L);
      }
   }

   private static CallSite qH(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "§aSaved: ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite qI(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "§cLỗi ghi file: ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      qK();
   }

   private static String qJ(char[] var0, long var1, int var3) {
      int var4 = -940216117 ^ var3;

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

   private static void qK() {
      jB[(int)0L] = qJ("\uedcf綖镱办眑\ue800\uf262\udaf5캘".toCharArray(), 97248L, (int)-1006570290L);
      jB[1] = qJ("枵芩ዪܮ竔❩ᶒ❞잗걹ᡥⶋ场䁶࠰淑蟉嵱㯲紺瞜".toCharArray(), 94565L, -2041081861);
      jB[(int)2L] = qJ("ᰴ\uf60d䯷뇅\ue9bb㐷\u0fe2惢젹\uf130ଶ閵".toCharArray(), 45785L, -229779940);
      jB[3] = qJ("媬訛鲻핮ᨵ濖웻ﯹ藟❀৶鿋瑑\ue162ご".toCharArray(), 17046L, 103393690);
      jB[(int)4L] = qJ("㺆".toCharArray(), 62699L, -1943311092);
      jB[5] = qJ("씼າሾ\uf1e3\ue869죷鶤䎏".toCharArray(), 98242L, -1976416478);
      jB[(int)6L] = qJ("䯉䈫璇＞뉮떟掵⯲杌愢枲賿ﯡ釐쒤".toCharArray(), 93815L, 964057757);
      jB[(int)7L] = qJ("吲항䬭얂䚱䉂龈즶圯Ꙁ爈☗㸛弧㉾".toCharArray(), 54469L, -975851314);
      jB[(int)8L] = qJ("\ue4fb躹\u0c5b㻮⫘킀槃軂暰\uf246\ueeb3Ꮖ駦".toCharArray(), 78162L, 488333215);
      jB[(int)9L] = qJ("झቼ3㑪젩Ƙ氳쭪똖ⵆﻊᨔ\uebff⡞ु\ue0ed世뢬".toCharArray(), 71020L, -1867491564);
      jB[10] = qJ("䝢隭翕Ѭ쐈᮸蝬곥헨".toCharArray(), 66838L, (int)1117145711L);
      jB[(int)11L] = qJ("巡硆圖∘ꩄ뗵옉箷ﷁ鉩稘泒\ud881鰸ⴴ誯".toCharArray(), 11650L, (int)1193799079L);
      jB[12] = qJ("ﻵ銦\udebbཱི偞\udd9c繅㗨姼ᾘ\ufe6d﵀ꭏろ몊怟✊葚⢟㭐勼趼Ɗ\uec79".toCharArray(), 46059L, 1147689361);
      jB[(int)13L] = qJ("\u31e7贂䮸턍亙\uf4bf쮡㼎⸎㵩继ᢻ\uf4db茒臎".toCharArray(), 64599L, (int)-1297762236L);
      jB[(int)14L] = qJ("\uee82溳叅뛫⭐".toCharArray(), 78829L, 812005774);
      jB[(int)15L] = qJ("盌".toCharArray(), 11150L, (int)1357000733L);
      jB[(int)16L] = qJ("".toCharArray(), 17132L, (int)2031497558L);
      jB[(int)17L] = qJ("\u244c㓲伥s㎫\u0effퟻ".toCharArray(), 36416L, -499202007);
      jB[18] = qJ("딎啊\ueb04뛿\uf1e8栥䌺쓞휧苜".toCharArray(), 64262L, 260984785);
      jB[19] = qJ("갘\u0adc鲻䦕ฤ".toCharArray(), 14465L, (int)-1833396783L);
      jB[20] = qJ("鸞䝒ഖ㵕ᝍ뜎␣ꭃ톐\uf639튕࢞\ue7cb糗".toCharArray(), 2136L, -1735929536);
      jB[(int)21L] = qJ("녎쒞\ud8dcᴶ".toCharArray(), 82888L, (int)871192136L);
      jB[(int)22L] = qJ("\udbd4\udbff".toCharArray(), 23869L, (int)415021353L);
      jB[23] = qJ("崶錗".toCharArray(), 5854L, 1093706369);
      jB[24] = qJ("\udaa8\uef98랼敥ᵱ찄鐕鮞鈌⼬ꩪ".toCharArray(), 93496L, (int)314074826L);
      jB[(int)25L] = qJ("\u17ed\uda99".toCharArray(), 5668L, 873106357);
      jB[(int)26L] = qJ("㶣㚚ᴫ뤚\ue7faᝬꞤ".toCharArray(), 31857L, (int)-39409191L);
      jB[(int)27L] = qJ("鬚陨៦瞎旉妢뿪\uea9a쥱\ueca0㙺邯ή쓉育蔺觚㉊곫\ue34a\u09a9펂镊ﭢ찁∢棇\ude71".toCharArray(), 40583L, -1024216765);
      jB[(int)28L] = qJ("襀泼久\uf6cb⸘烃ꔨ\ueb5f䝭阌敟㛨ʍ菀틼꿺\ueaf0镔ﾒ홍ぐꘝ\u0a0c\ue8b6㲜̘礝윺⑮⚼".toCharArray(), 83159L, (int)2144210643L);
      jB[(int)29L] = qJ("봿潤♱឵\uf799땇\ufbd1\uf896\ued1a쩍鬵実\u1ae8ꩠ\uf6de팁ᭌ\u19cd锂".toCharArray(), 58562L, 1932080878);
   }
}
