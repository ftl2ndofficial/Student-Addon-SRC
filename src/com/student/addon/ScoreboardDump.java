package com.student.addon;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.nio.file.Path;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.text.Text;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.text.TextColor;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ReadableScoreboardScore;

/* JADX INFO: renamed from: bo, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ScoreboardDump.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bo.class */
public class ScoreboardDump extends Module {
    private boolean wm;
    private static CallSite qG(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "§aSaved: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite qH(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "§cLỗi ghi file: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public ScoreboardDump() {
        super(StudentAddon_o.fQ, "Scoreboard-Dump", "Dump scoreboard to chat.");
        this.wm = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        if (StudentAddon_o.Z()) {
            this.wm = 0;
        } else {
            toggle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v24, types: [boolean, int] */
    @EventHandler
    private void qB(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null || this.mc.player == null || this.wm) {
            return;
        }
        Scoreboard d = this.mc.world.getScoreboard();
        ScoreboardObjective e = d.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (e == null) {
            this.mc.player.sendMessage(Text.literal("§cKhông có scoreboard sidebar!"), 0);
            this.wm = 1;
            toggle();
            return;
        }
        StringBuilder f = new StringBuilder();
        f.append("========== TITLE ==========\n");
        qC(f, e.getDisplayName(), 0);
        f.append("\n");
        d.getKnownScoreHolders().stream().filter(holder -> {
            return d.getScore(holder, e) != null ? 1: 0;
        }).sorted((a, b) -> {
            ReadableScoreboardScore e2 = d.getScore(a, e);
            ReadableScoreboardScore f2 = d.getScore(b, e);
            return Integer.compare(f2.getScore(), e2.getScore());
        }).forEach(holder2 -> {
            ReadableScoreboardScore e2 = d.getScore(holder2, e);
            Team f2 = d.getScoreHolderTeam(holder2.getNameForScoreboard());
            f.append("========== [score=").append(e2.getScore()).append("] ==========\n");
            f.append("holder: ").append(holder2.getNameForScoreboard()).append("\n");
            if (f2 != null) {
                f.append("  -- PREFIX --\n");
                qC(f, f2.getPrefix(), 1);
                f.append("  -- SUFFIX --\n");
                qC(f, f2.getSuffix(), 1);
                f.append("  -- TEAM OPTIONS --\n");
                f.append("  nameVisible: ").append(f2.shouldShowFriendlyInvisibles()).append("\n");
                f.append("  color: ").append(f2.getColor()).append("\n");
            } else {
                f.append("  (no team)\n");
            }
            f.append("\n");
        });
        Path g = this.mc.runDirectory.toPath().resolve("scoreboard_dump.txt");
        try {
            FileWriter a2 = new FileWriter(g.toFile());
            try {
                a2.write(f.toString());
                this.mc.player.sendMessage(Text.literal((String) qG(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(String.valueOf(g)) /* invoke-custom */), 0);
                a2.close();
            } finally {
            }
        } catch (IOException b2) {
            this.mc.player.sendMessage(Text.literal((String) qH(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(b2.getMessage()) /* invoke-custom */), 0);
        }
        this.wm = 1;
        toggle();
    }

    private void qC(StringBuilder sb, Text text, int depth) {
        String str;
        String e = "  ".repeat(depth);
        String f = text.getString();
        TextColor g = text.getStyle().getColor();
        if (g != null) {
            String str2 = "#%06X";
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(g.getRgb());
            str = String.format(str2, objArr);
        } else {
            str = "none";
        }
        String h = str;
        sb.append(e).append("[\"").append(f).append("\"").append(" color=").append(h).append(text.getStyle().isBold() ? " BOLD" : xL[17]).append(text.getStyle().isItalic() ? " ITALIC" : xL[17]).append(text.getStyle().isUnderlined() ? " UNDERLINE" : xL[17]).append(text.getStyle().isStrikethrough() ? " STRIKETHROUGH" : xL[17]).append(text.getStyle().isObfuscated() ? " OBFUSCATED" : xL[17]).append("]\n");
        for (Text a : text.getSiblings()) {
            qC(sb, a, depth + 1L);
        }
    }
}
