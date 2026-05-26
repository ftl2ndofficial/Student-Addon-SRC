package com.example.addon.modules;

import com.example.addon.AddonTemplate;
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
   private static final String SCOREBOARD_NAME = "Student_custom";
   private ScoreboardObjective customObjective;
   private ScoreboardObjective originalObjective;
   private final List<String> teamNames = new ArrayList<>();
   private long keyStartTime = 0L;
   private long keyInitialSeconds = 0L;
   private long lastScoreboardUpdate = 0L;
   private final SettingGroup sgGeneral = this.settings.getDefaultGroup();
   private final Setting<String> title = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("title")).defaultValue("KingSMP")).onChanged(s -> this.safeUpdate())).build());
   private final Setting<String> money = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("money")).defaultValue("36")).onChanged(s -> this.safeUpdate())).build());
   private final Setting<String> shards = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("shards")).defaultValue("36")).onChanged(s -> this.safeUpdate())).build());
   private final Setting<String> kills = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("kills")).defaultValue("36")).onChanged(s -> this.safeUpdate())).build());
   private final Setting<String> deaths = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("deaths")).defaultValue("36")).onChanged(s -> this.safeUpdate())).build());
   private final Setting<String> playtime = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("playtime")).defaultValue("3d 6h")).onChanged(s -> this.safeUpdate())).build());
   private final Setting<String> team = this.sgGeneral
      .add(((Builder)((Builder)((Builder)new Builder().name("team")).defaultValue("StudentAddon")).onChanged(s -> this.safeUpdate())).build());

   public FakeScoreboard() {
      super(AddonTemplate.Student_esp, "Fake-Scoreboard", "Fake scoreboard overlay.");
   }

   private void safeUpdate() {
      if (this.isActive() && this.mc.world != null && this.mc.player != null) {
         this.updateScoreboard();
      }
   }

   public void onActivate() {
      if (this.mc.world != null && this.mc.player != null) {
         Scoreboard scoreboard = this.mc.world.method_8428();
         this.originalObjective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         this.keyStartTime = System.currentTimeMillis();
         this.keyInitialSeconds = 3599L;
         this.updateScoreboard();
      }
   }

   public void onDeactivate() {
      if (this.mc.world != null) {
         try {
            Scoreboard scoreboard = this.mc.world.method_8428();
            this.cleanupTeams(scoreboard);
            if (this.customObjective != null) {
               try {
                  scoreboard.removeObjective(this.customObjective);
               } catch (Exception var4) {
               }

               this.customObjective = null;
            }

            if (this.originalObjective != null) {
               try {
                  scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.originalObjective);
               } catch (Exception e) {
                  scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, null);
               }
            } else {
               scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, null);
            }

            this.originalObjective = null;
         } catch (Exception var5) {
         }
      }
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.world != null && this.mc.player != null) {
         long now = System.currentTimeMillis();
         if (now - this.lastScoreboardUpdate >= 1000L) {
            this.updateScoreboard();
            this.lastScoreboardUpdate = now;
         }
      }
   }

   private void cleanupTeams(Scoreboard scoreboard) {
      for (String teamName : this.teamNames) {
         try {
            Team t = scoreboard.getTeam(teamName);
            if (t != null) {
               scoreboard.removeTeam(t);
            }
         } catch (Exception var5) {
         }
      }

      this.teamNames.clear();
   }

   private void updateScoreboard() {
      if (this.mc.world != null && this.mc.player != null) {
         Scoreboard scoreboard = this.mc.world.method_8428();
         this.cleanupTeams(scoreboard);
         if (this.customObjective != null) {
            try {
               scoreboard.removeObjective(this.customObjective);
            } catch (Exception var9) {
            }
         }

         this.customObjective = scoreboard.addObjective(
            "Student_custom", ScoreboardCriterion.DUMMY, this.gradientTitle((String)this.title.get()), RenderType.INTEGER, false, BlankNumberFormat.INSTANCE
         );
         scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.customObjective);
         List<MutableText> entries = this.generateEntries();

         for (int i = 0; i < entries.size(); i++) {
            String teamName = "Student_team_" + i;
            this.teamNames.add(teamName);
            Team t = scoreboard.getTeam(teamName);
            if (t != null) {
               scoreboard.removeTeam(t);
            }

            t = scoreboard.addTeam(teamName);
            t.setPrefix((Text)entries.get(i));
            String holderName = "§" + Integer.toHexString(i);
            ScoreHolder holder = ScoreHolder.fromName(holderName);
            scoreboard.removeScore(holder, this.customObjective);
            ScoreAccess score = scoreboard.getOrCreateScore(holder, this.customObjective);
            score.setScore(entries.size() - i);
            scoreboard.addScoreHolderToTeam(holderName, t);
         }
      }
   }

   private List<MutableText> generateEntries() {
      return List.of(
         this.text(" "),
         this.colored("$ ", 64512).append(this.colored("ᴍᴏɴᴇʏ ", 16777215)).append(this.colored((String)this.money.get(), 64512)),
         this.colored("★ ", 10683385).append(this.colored("ꜱʜᴀʀᴅ ", 16777215)).append(this.colored((String)this.shards.get(), 10683385)),
         this.colored("\ud83d\udde1 ", 16515072).append(this.colored("ᴋɪʟʟꜱ ", 16777215)).append(this.colored((String)this.kills.get(), 16515072)),
         this.colored("☠ ", 16348675).append(this.colored("ᴅᴇᴀᴛʜꜱ ", 16777215)).append(this.colored((String)this.deaths.get(), 16348675)),
         this.colored("\ud83d\udd11 ", 16763904).append(this.colored("ᴋᴇʏ ", 16777215)).append(this.colored(this.getKeyTimer(), 16763904)),
         this.colored("⌚ ", 16573184).append(this.colored("ᴘʟᴀʏᴇᴅ ", 16777215)).append(this.colored((String)this.playtime.get(), 16573184)),
         this.colored("\ud83e\ude93 ", 16776960).append(this.colored("ᴛᴇᴀᴍ ", 16777215)).append(this.colored((String)this.team.get(), 16776960)),
         this.text(" "),
         this.bold("ᴋɪɴɢᴍᴄ.ᴠɴ", 16776960)
      );
   }

   private String getKeyTimer() {
      long elapsed = System.currentTimeMillis() - this.keyStartTime;
      long remaining = Math.max(0L, this.keyInitialSeconds - elapsed / 1000L);
      return String.format("%dm %ds", remaining / 60L, remaining % 60L);
   }

   private MutableText gradientTitle(String text) {
      int[] colors = new int[]{16772608, 16770816, 16768768, 16766976, 16763136, 16761088, 16759296};
      MutableText result = Text.empty();

      for (int i = 0; i < text.length(); i++) {
         int color = i < colors.length ? colors[i] : colors[colors.length - 1];
         result.append(Text.literal(String.valueOf(text.charAt(i))).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(color)).withBold(true)));
      }

      return result;
   }

   private MutableText colored(String text, int rgb) {
      return Text.literal(text).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(rgb)));
   }

   private MutableText bold(String text, int rgb) {
      return Text.literal(text).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(rgb)).withBold(true));
   }

   private MutableText text(String s) {
      return Text.literal(s);
   }
}
