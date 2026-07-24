package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.text.Text;
import net.minecraft.text.Style;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.text.MutableText;
import net.minecraft.text.TextColor;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreAccess;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.number.BlankNumberFormat;

/* JADX INFO: compiled from: FakeScoreboard.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:FakeScoreboard.class */
public class FakeScoreboard extends Module {
    private static final String R = "Student_custom";
    private ScoreboardObjective EL;
    private ScoreboardObjective vf;
    private final List<String> zw;
    private long aP;
    private long bS;
    private long kR;
    private final SettingGroup cZ;
    private final Setting<String> sE;
    private final Setting<String> ar;
    private final Setting<String> DK;
    private final Setting<String> vu;
    private final Setting<String> BY;
    private final Setting<String> gY;
    private final Setting<String> sQ;
    private static CallSite mi(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Student_team_";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite mj(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "§";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    public FakeScoreboard() {
        super(StudentAddon_o.fQ, "Fake-Scoreboard", "Fake scoreboard overlay.");
        this.zw = new ArrayList();
        this.aP = 0L;
        this.bS = 0L;
        this.kR = 0L;
        this.cZ = this.settings.getDefaultGroup();
        this.sE = this.cZ.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("title")).defaultValue("KingSMP")).onChanged(s -> {
            lR();
        })).build());
        this.ar = this.cZ.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("money")).defaultValue("36")).onChanged(s2 -> {
            lR();
        })).build());
        this.DK = this.cZ.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("shards")).defaultValue("36")).onChanged(s3 -> {
            lR();
        })).build());
        this.vu = this.cZ.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("kills")).defaultValue("36")).onChanged(s4 -> {
            lR();
        })).build());
        this.BY = this.cZ.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("deaths")).defaultValue("36")).onChanged(s5 -> {
            lR();
        })).build());
        this.gY = this.cZ.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("playtime")).defaultValue("3d 6h")).onChanged(s6 -> {
            lR();
        })).build());
        this.sQ = this.cZ.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("team")).defaultValue("StudentAddon")).onChanged(s7 -> {
            lR();
        })).build());
    }

    private void lR() {
        if (!isActive() || this.mc.world == null || this.mc.player == null) {
            return;
        }
        lU();
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null || this.mc.player == null) {
            return;
        }
        Scoreboard a = this.mc.world.getScoreboard();
        this.vf = a.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        this.aP = System.currentTimeMillis();
        this.bS = 3599L;
        lU();
    }

    public void onDeactivate() {
        if (this.mc.world == null) {
            return;
        }
        try {
            Scoreboard b = this.mc.world.getScoreboard();
            lT(b);
            if (this.EL != null) {
                try {
                    b.removeObjective(this.EL);
                } catch (Exception e) {
                }
                this.EL = null;
            }
            if (this.vf != null) {
                try {
                    b.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.vf);
                } catch (Exception e2) {
                    b.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, (ScoreboardObjective) null);
                }
            } else {
                b.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, (ScoreboardObjective) null);
            }
            this.vf = null;
        } catch (Exception e3) {
        }
    }

    @EventHandler
    private void lS(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null || this.mc.player == null) {
            return;
        }
        long b = System.currentTimeMillis();
        if (b - this.kR >= 1000L) {
            lU();
            this.kR = b;
        }
    }

    private void lT(Scoreboard scoreboard) {
        for (String b : this.zw) {
            try {
                Team a = scoreboard.getTeam(b);
                if (a != null) {
                    scoreboard.removeTeam(a);
                }
            } catch (Exception e) {
            }
        }
        this.zw.clear();
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    private void lU() {
        if (this.mc.world == null || this.mc.player == null) {
            return;
        }
        Scoreboard g = this.mc.world.getScoreboard();
        lT(g);
        if (this.EL != null) {
            try {
                g.removeObjective(this.EL);
            } catch (Exception e) {
            }
        }
        this.EL = g.addObjective("Student_custom", ScoreboardCriterion.DUMMY, lX((String) this.sE.get()), ScoreboardCriterion.class_275.INTEGER, 0, BlankNumberFormat.INSTANCE);
        g.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.EL);
        List<MutableText> h = lV();
        for (int f = 0; f < h.size(); f++) {
            String a = (String) mi(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE), "\u0002\u0001").dynamicInvoker().invoke(f) /* invoke-custom */;
            this.zw.add(a);
            Team b = g.getTeam(a);
            if (b != null) {
                g.removeTeam(b);
            }
            Team b2 = g.addTeam(a);
            b2.setPrefix(h.get(f));
            String c = (String) mj(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(Integer.toHexString(f)) /* invoke-custom */;
            ScoreHolder d = ScoreHolder.fromName(c);
            g.removeScore(d, this.EL);
            ScoreAccess e2 = g.getOrCreateScore(d, this.EL);
            e2.setScore(h.size() - f);
            g.addScoreHolderToTeam(c, b2);
        }
    }

    private List<MutableText> lV() {
        return List.of(ma(" "), lY("$ ", 64512).append(lY("ᴍᴏɴᴇʏ ", 16777215)).append(lY((String) this.ar.get(), 64512)), lY("★ ", 10683385).append(lY("ꜱʜᴀʀᴅ ", 16777215)).append(lY((String) this.DK.get(), 10683385)), lY("\ud83d\udde1 ", 16515072).append(lY("ᴋɪʟʟꜱ ", 16777215)).append(lY((String) this.vu.get(), 16515072)), lY("☠ ", 16348675).append(lY("ᴅᴇᴀᴛʜꜱ ", 16777215)).append(lY((String) this.BY.get(), 16348675)), lY("\ud83d\udd11 ", 16763904).append(lY("ᴋᴇʏ ", 16777215)).append(lY(lW(), 16763904)), lY("⌚ ", 16573184).append(lY("ᴘʟᴀʏᴇᴅ ", 16777215)).append(lY((String) this.gY.get(), 16573184)), lY("\ud83e\ude93 ", 16776960).append(lY("ᴛᴇᴀᴍ ", 16777215)).append(lY((String) this.sQ.get(), 16776960)), ma(" "), lZ("ᴋɪɴɢᴍᴄ.ᴠɴ", 16776960));
    }

    private String lW() {
        long a = System.currentTimeMillis() - this.aP;
        long b = Math.max(0L, this.bS - (a / 1000L));
        String str = "%dm %ds";
        Object[] objArr = new Object[2];
        objArr[0] = Long.valueOf(b / 60L);
        objArr[1] = Long.valueOf(b % 60L);
        return String.format(str, objArr);
    }

    /* JADX WARN: Type inference failed for: r3v39, types: [boolean, int] */
    private MutableText lX(String text) {
        int[] d = new int[7];
        d[0] = 16772608;
        d[1] = 16770816;
        d[2] = 16768768;
        d[3] = 16766976;
        d[4] = 16763136;
        d[5] = 16761088;
        d[6] = 16759296;
        MutableText e = Text.empty();
        int b = 0;
        while (b < text.length()) {
            int a = b < d.length ? d[b] : d[d.length - 1];
            e.append(Text.literal(String.valueOf(text.charAt(b))).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(a)).withBold(Boolean.valueOf(1L))));
            b++;
        }
        return e;
    }

    private MutableText lY(String text, int rgb) {
        return Text.literal(text).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(rgb)));
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    private MutableText lZ(String text, int rgb) {
        return Text.literal(text).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(rgb)).withBold(Boolean.valueOf(1L)));
    }

    private MutableText ma(String s) {
        return Text.literal(s);
    }
}
