package com.example.addon.modules;

import com.example.addon.AddonTemplate;
import java.io.FileWriter;
import java.io.IOException;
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
   private boolean dumped = false;

   public ScoreboardDump() {
      super(AddonTemplate.Student_esp, "Scoreboard-Dump", "Dump scoreboard to chat.");
   }

   public void onActivate() {
      this.dumped = false;
   }

   @EventHandler
   private void onTick(Post event) {
      if (this.mc.world != null && this.mc.player != null && !this.dumped) {
         Scoreboard scoreboard = this.mc.world.method_8428();
         ScoreboardObjective sidebar = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (sidebar == null) {
            this.mc.player.method_7353(Text.literal("§cKhông có scoreboard sidebar!"), false);
            this.dumped = true;
            this.toggle();
         } else {
            StringBuilder sb = new StringBuilder();
            sb.append("========== TITLE ==========\n");
            this.dumpTextRecursive(sb, sidebar.getDisplayName(), 0);
            sb.append("\n");
            scoreboard.getKnownScoreHolders().stream().filter(holder -> scoreboard.getScore(holder, sidebar) != null).sorted((a, b) -> {
               ReadableScoreboardScore sa = scoreboard.getScore(a, sidebar);
               ReadableScoreboardScore sb2 = scoreboard.getScore(b, sidebar);
               return Integer.compare(sb2.getScore(), sa.getScore());
            }).forEach(holder -> {
               ReadableScoreboardScore s = scoreboard.getScore(holder, sidebar);
               Team team = scoreboard.getScoreHolderTeam(holder.getNameForScoreboard());
               sb.append("========== [score=").append(s.getScore()).append("] ==========\n");
               sb.append("holder: ").append(holder.getNameForScoreboard()).append("\n");
               if (team != null) {
                  sb.append("  -- PREFIX --\n");
                  this.dumpTextRecursive(sb, team.getPrefix(), 1);
                  sb.append("  -- SUFFIX --\n");
                  this.dumpTextRecursive(sb, team.getSuffix(), 1);
                  sb.append("  -- TEAM OPTIONS --\n");
                  sb.append("  nameVisible: ").append(team.method_1199()).append("\n");
                  sb.append("  color: ").append(team.method_1202()).append("\n");
               } else {
                  sb.append("  (no team)\n");
               }

               sb.append("\n");
            });
            Path path = this.mc.runDirectory.toPath().resolve("scoreboard_dump.txt");

            try (FileWriter fw = new FileWriter(path.toFile())) {
               fw.write(sb.toString());
               this.mc.player.method_7353(Text.literal("§aSaved: " + path), false);
            } catch (IOException e) {
               this.mc.player.method_7353(Text.literal("§cLỗi ghi file: " + e.getMessage()), false);
            }

            this.dumped = true;
            this.toggle();
         }
      }
   }

   private void dumpTextRecursive(StringBuilder sb, Text text, int depth) {
      String indent = "  ".repeat(depth);
      String content = text.getString();
      TextColor color = text.getStyle().getColor();
      String hex = color != null ? String.format("#%06X", color.getRgb()) : "none";
      sb.append(indent)
         .append("[\"")
         .append(content)
         .append("\"")
         .append(" color=")
         .append(hex)
         .append(text.getStyle().isBold() ? " BOLD" : "")
         .append(text.getStyle().isItalic() ? " ITALIC" : "")
         .append(text.getStyle().isUnderlined() ? " UNDERLINE" : "")
         .append(text.getStyle().isStrikethrough() ? " STRIKETHROUGH" : "")
         .append(text.getStyle().isObfuscated() ? " OBFUSCATED" : "")
         .append("]\n");

      for (Text sibling : text.getSiblings()) {
         this.dumpTextRecursive(sb, sibling, depth + 1);
      }
   }
}
