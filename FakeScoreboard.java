import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.scoreboard.ScoreAccess;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.ScoreboardCriterion.RenderType;
import net.minecraft.scoreboard.number.BlankNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public class FakeScoreboard extends Module {
   private static final String ux = "Student_custom";
   private ScoreboardObjective po;
   private ScoreboardObjective vg;
   private final List<String> T = new ArrayList<>();
   private long Ef = 0L;
   private long Gj = 0L;
   private long mp = 0L;
   private final SettingGroup CP = this.settings.getDefaultGroup();
   private final Setting<String> tC = this.CP
      .add(((Builder)((Builder)((Builder)new Builder().name("title")).defaultValue("KingSMP")).onChanged(a -> this.lS())).build());
   private final Setting<String> nt = this.CP
      .add(((Builder)((Builder)((Builder)new Builder().name("money")).defaultValue("36")).onChanged(a -> this.lS())).build());
   private final Setting<String> xn = this.CP
      .add(((Builder)((Builder)((Builder)new Builder().name("shards")).defaultValue("36")).onChanged(a -> this.lS())).build());
   private final Setting<String> iL = this.CP
      .add(((Builder)((Builder)((Builder)new Builder().name("kills")).defaultValue("36")).onChanged(a -> this.lS())).build());
   private final Setting<String> mQ = this.CP
      .add(((Builder)((Builder)((Builder)new Builder().name("deaths")).defaultValue("36")).onChanged(a -> this.lS())).build());
   private final Setting<String> mR = this.CP
      .add(((Builder)((Builder)((Builder)new Builder().name("playtime")).defaultValue("3d 6h")).onChanged(a -> this.lS())).build());
   private final Setting<String> xa = this.CP
      .add(((Builder)((Builder)((Builder)new Builder().name("team")).defaultValue("StudentAddon")).onChanged(a -> this.lS())).build());
   private static String[] je = new String[(int)33L];

   public FakeScoreboard() {
      super(StudentAddon3.tq, "Fake-Scoreboard", "Fake scoreboard overlay.");
   }

   private void lS() {
      if (this.isActive() && this.mc.world != null && this.mc.player != null) {
         this.lV();
      }
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null && this.mc.player != null) {
         Scoreboard a = this.mc.world.method_8428();
         this.vg = a.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         this.Ef = System.currentTimeMillis();
         this.Gj = 3599L;
         this.lV();
      }
   }

   public void onDeactivate() {
      if (this.mc.world != null) {
         try {
            Scoreboard b = this.mc.world.method_8428();
            this.lU(b);
            if (this.po != null) {
               try {
                  b.removeObjective(this.po);
               } catch (Exception var4) {
               }

               this.po = null;
            }

            if (this.vg != null) {
               try {
                  b.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.vg);
               } catch (Exception a) {
                  b.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, null);
               }
            } else {
               b.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, null);
            }

            this.vg = null;
         } catch (Exception var5) {
         }
      }
   }

   @EventHandler
   private void lT(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null && this.mc.player != null) {
         long b = System.currentTimeMillis();
         if (b - this.mp >= 1000L) {
            this.lV();
            this.mp = b;
         }
      }
   }

   private void lU(Scoreboard scoreboard) {
      for (String b : this.T) {
         try {
            Team a = c.getTeam(b);
            if (a != null) {
               c.removeTeam(a);
            }
         } catch (Exception var5) {
         }
      }

      this.T.clear();
   }

   private void lV() {
      if (this.mc.world != null && this.mc.player != null) {
         Scoreboard g = this.mc.world.method_8428();
         this.lU(g);
         if (this.po != null) {
            try {
               g.removeObjective(this.po);
            } catch (Exception var9) {
            }
         }

         this.po = g.addObjective(
            "Student_custom", ScoreboardCriterion.DUMMY, this.lY((String)this.tC.get()), RenderType.INTEGER, (boolean)((int)0L), BlankNumberFormat.INSTANCE
         );
         g.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.po);
         List<MutableText> h = this.lW();

         for (int f = 0; f < h.size(); f++) {
            String a = f + "";
            this.T.add(a);
            Team b = g.getTeam(a);
            if (b != null) {
               g.removeTeam(b);
            }

            b = g.addTeam(a);
            b.setPrefix((Text)h.get(f));
            String c = Integer.toHexString(f) + "";
            ScoreHolder d = ScoreHolder.fromName(c);
            g.removeScore(d, this.po);
            ScoreAccess e = g.getOrCreateScore(d, this.po);
            e.setScore(h.size() - f);
            g.addScoreHolderToTeam(c, b);
         }
      }
   }

   private List<MutableText> lW() {
      return List.of(
         this.mb(" "),
         this.lZ("$ ", (int)64512L).append(this.lZ("ᴍᴏɴᴇʏ ", (int)16777215L)).append(this.lZ((String)this.nt.get(), (int)64512L)),
         this.lZ("★ ", (int)10683385L).append(this.lZ("ꜱʜᴀʀᴅ ", 16777215)).append(this.lZ((String)this.xn.get(), (int)10683385L)),
         this.lZ("\ud83d\udde1 ", 16515072).append(this.lZ("ᴋɪʟʟꜱ ", (int)16777215L)).append(this.lZ((String)this.iL.get(), 16515072)),
         this.lZ("☠ ", (int)16348675L).append(this.lZ("ᴅᴇᴀᴛʜꜱ ", 16777215)).append(this.lZ((String)this.mQ.get(), (int)16348675L)),
         this.lZ("\ud83d\udd11 ", 16763904).append(this.lZ("ᴋᴇʏ ", 16777215)).append(this.lZ(this.lX(), 16763904)),
         this.lZ("⌚ ", (int)16573184L).append(this.lZ("ᴘʟᴀʏᴇᴅ ", 16777215)).append(this.lZ((String)this.mR.get(), (int)16573184L)),
         this.lZ("\ud83e\ude93 ", 16776960).append(this.lZ("ᴛᴇᴀᴍ ", 16777215)).append(this.lZ((String)this.xa.get(), 16776960)),
         this.mb(" "),
         this.ma("ᴋɪɴɢᴍᴄ.ᴠɴ", (int)16776960L)
      );
   }

   private String lX() {
      long a = System.currentTimeMillis() - this.Ef;
      long b = Math.max(0L, this.Gj - a / 1000L);
      Object[] var10001 = new Object[(int)2L];
      var10001[(int)0L] = b / 60L;
      var10001[(int)1L] = b % 60L;
      return String.format("%dm %ds", var10001);
   }

   private MutableText lY(String text) {
      int[] var10000 = new int[7];
      var10000[(int)0L] = 16772608;
      var10000[1] = 16770816;
      var10000[(int)2L] = 16768768;
      var10000[(int)3L] = 16766976;
      var10000[(int)4L] = 16763136;
      var10000[(int)5L] = 16761088;
      var10000[6] = 16759296;
      int[] d = var10000;
      MutableText e = Text.empty();

      for (int b = (int)0L; b < c.length(); b++) {
         int a = b < d.length ? d[b] : d[d.length - (int)1L];
         e.append(Text.literal(String.valueOf(c.charAt(b))).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(a)).withBold(Boolean.valueOf((boolean)((int)1L)))));
      }

      return e;
   }

   private MutableText lZ(String text, int rgb) {
      return Text.literal(a).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(b)));
   }

   private MutableText ma(String text, int rgb) {
      return Text.literal(a).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(b)).withBold(true));
   }

   private MutableText mb(String s) {
      return Text.literal(a);
   }

   private static CallSite mj(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "§";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite mk(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[1];
      var10004[(int)0L] = "Student_team_";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      mm();
   }

   private static String ml(char[] var0, long var1, int var3) {
      int var4 = (int)2045697691L ^ var3;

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

   private static void mm() {
      je[(int)0L] = ml("⢵鲥烯\uf263ᡛ砛쉭".toCharArray(), 41043L, (int)1978948624L);
      je[(int)1L] = ml("\u177eꟀ紩푾⤹ᑾ\uf595Ẩ䑚⪬弩俠\ued7f斝鷛".toCharArray(), 38523L, 1097721400);
      je[2] = ml("\ud969镙㴳伣⣐\ue5cb楲ﯖ\uf609줯쳑䀥".toCharArray(), 97546L, (int)1998753333L);
      je[(int)3L] = ml("䨦뀀◊힟ﲡ".toCharArray(), 15366L, (int)192623623L);
      je[4] = ml("鮇而鄐䛖獔".toCharArray(), 93066L, 533351693);
      je[(int)5L] = ml("㦀睄갷鞮".toCharArray(), 28648L, -1104443231);
      je[(int)6L] = ml("쥽ꈲ崠⻒꩜ꑶ藔\u0dc8⡘麨\uf768ఀ\ue97f熿彛ਏ戓ퟁ࣒ᵉ墰耜ퟏ줙".toCharArray(), 63425L, (int)-1862072927L);
      je[(int)7L] = ml("\ue5f7浬豞澻臇".toCharArray(), 19240L, 1375967651);
      je[(int)8L] = ml("킚毡ꑳ弆\ue2c1끦\uf3a3⪲".toCharArray(), 53598L, 637291975);
      je[9] = ml("狓ꉗ".toCharArray(), 71291L, (int)1299214048L);
      je[10] = ml("⺖齎\uf883咻❴麶".toCharArray(), 48962L, (int)-1474639043L);
      je[(int)11L] = ml("豞␊搙빼頿ⶺ誶".toCharArray(), 17785L, -176838233);
      je[(int)12L] = ml("ોῙꈪ붍\u20fd".toCharArray(), 68290L, 1168553196);
      je[13] = ml("飻⦃\ue1fb勱\udc13푼".toCharArray(), 65484L, 746257331);
      je[14] = ml("ﰟ".toCharArray(), 4940L, (int)1193694677L);
      je[15] = ml("켏㧣蹿톣㴈蟉㐂\uf778\u18fc쮺\u2d2f銖\udee3".toCharArray(), 86926L, (int)-1402864950L);
      je[16] = ml("\uf367彌咚".toCharArray(), 39945L, 733109630);
      je[17] = ml("囚\udf7c≊깴腚詀湎".toCharArray(), 78758L, -429419649);
      je[(int)18L] = ml("뺄".toCharArray(), 76075L, -1744980508);
      je[(int)19L] = ml("냣揿骚㋷仐쿗".toCharArray(), 2378L, (int)-966844415L);
      je[(int)20L] = ml("꿾⚂햂".toCharArray(), 46480L, 1912892240);
      je[(int)21L] = ml("\ue79d䅛".toCharArray(), 90305L, (int)-1982204293L);
      je[22] = ml("䦽焹".toCharArray(), 48883L, (int)422017784L);
      je[23] = ml("饽ዹ".toCharArray(), 33185L, -1109903675);
      je[24] = ml("麇⮧끭煮恕뛽".toCharArray(), 84011L, (int)1371993932L);
      je[25] = ml("㔿餐◖뇌ꟹﶼ\ue5ee".toCharArray(), 65478L, (int)-1213226253L);
      je[26] = ml("\udc00旍".toCharArray(), 91796L, (int)2029275298L);
      je[27] = ml("\udb81钪\uf622幞䟞".toCharArray(), 57923L, 396903210);
      je[28] = ml("瓏瘋\uf3e6歩丹㽙刁嶗났".toCharArray(), 82753L, (int)1121854092L);
      je[(int)29L] = ml("惵ᬒ䉚".toCharArray(), 11152L, -1381135130);
      je[(int)30L] = ml("\uda73ᘤ캺⼄活ቅ".toCharArray(), 91150L, (int)-471249187L);
      je[31] = ml("룁꣠崐\uf183".toCharArray(), 49547L, -174342870);
      je[(int)32L] = ml("몲攷ᚶ跫뇡Ⱁ竊㨠녟ꏜ漹憐ⳁ\ue482".toCharArray(), 26973L, -2031876073);
   }
}
