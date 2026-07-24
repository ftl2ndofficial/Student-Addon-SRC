package com.student.addon;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.text.Text;
import net.minecraft.text.MutableText;
import net.minecraft.client.network.PlayerListEntry;

/* JADX INFO: compiled from: FakeNotifier.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:FakeNotifier.class */
public class FakeNotifier extends Module {
    private final SettingGroup cy;
    private final Setting<String> qg;
    private final Setting<Boolean> Fh;
    private final Setting<String> AB;
    private final Setting<Boolean> wK;
    private final Setting<Integer> yj;
    private final Setting<Double> kA;
    private final Random nd;
    private int qJ;
    private double rx;
    

    

    

    /* JADX WARN: Type inference failed for: r3v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v31, types: [boolean, int] */
    public FakeNotifier() {
        super(StudentAddon_o.ql, "Fake Notifier", "Custom colored fake notifier.");
        this.cy = this.settings.getDefaultGroup();
        this.qg = this.cy.add(((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("TEXT")).defaultValue("Student addon on top")).build());
        this.Fh = this.cy.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("use-online-players")).defaultValue(Boolean.valueOf(1L))).build());
        this.AB = this.cy.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("custom-names (,)")).defaultValue("Player1,Player2")).visible(() -> {
            return !((Boolean) this.Fh.get()).booleanValue() ? 1: 0;
        })).build());
        this.wK = this.cy.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("loop")).defaultValue(Boolean.valueOf(0L))).build());
        SettingGroup settingGroup = this.cy;
        IntSetting.Builder builderSliderMax = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("repeat-times (-1 = infinite)")).defaultValue(Integer.valueOf(1))).min(-1).sliderMax(50);
        Setting<Boolean> setting = this.wK;
        Objects.requireNonNull(setting);
        this.yj = settingGroup.add(((IntSetting.Builder) builderSliderMax.visible(setting::get)).build());
        SettingGroup settingGroup2 = this.cy;
        DoubleSetting.Builder builderSliderMax2 = ((DoubleSetting.Builder) new DoubleSetting.Builder().name("delay-seconds")).defaultValue(1.0d).min(0.1d).sliderMin(0.1d).sliderMax(10.0d);
        Setting<Boolean> setting2 = this.wK;
        Objects.requireNonNull(setting2);
        this.kA = settingGroup2.add(((DoubleSetting.Builder) builderSliderMax2.visible(setting2::get)).build());
        this.nd = new Random();
        this.qJ = 0;
        this.rx = 0.0d;
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.qJ = 0;
        this.rx = 0.0d;
        if (!((Boolean) this.wK.get()).booleanValue()) {
            lA();
            toggle();
        }
    }

    @EventHandler
    private void lz(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (((Boolean) this.wK.get()).booleanValue() && this.mc.player != null) {
            this.rx += 1.0d;
            if (this.rx >= ((Double) this.kA.get()).doubleValue() * 20.0d) {
                this.rx = 0.0d;
                if (((Integer) this.yj.get()).intValue() != -1) {
                    if (this.qJ >= ((Integer) this.yj.get()).intValue()) {
                        toggle();
                        return;
                    }
                    this.qJ += 1;
                }
                lA();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void lA() {
        String a = lB();
        String b = ((String) this.qg.get()).replace("{player}", a);
        this.mc.player.sendMessage(lC(b), 0);
    }

    private String lB() {
        if (((Boolean) this.Fh.get()).booleanValue() && this.mc.getNetworkHandler() != null) {
            List<PlayerListEntry> a = new ArrayList<>((Collection<? extends PlayerListEntry>) this.mc.getNetworkHandler().getPlayerList());
            if (!a.isEmpty()) {
                return a.get(this.nd.nextInt(a.size())).getProfile().name();
            }
        }
        String[] b = ((String) this.AB.get()).split(",");
        return b[this.nd.nextInt(b.length)].trim();
    }

    private MutableText lC(String input) {
        MutableText f = Text.empty();
        int g = 16777215;
        StringBuilder h = new StringBuilder();
        int c = 0;
        while (c < input.length()) {
            char b = input.charAt(c);
            if (b == (38) && c + 1< input.length()) {
                if (h.length() > 0) {
                    int a = g;
                    f.append(Text.literal(h.toString()).styled(style -> {
                        return style.withColor(a);
                    }));
                    h.setLength(0);
                }
                g = lD(input.charAt(c + 1));
                c++;
            } else {
                h.append(b);
            }
            c++;
        }
        if (h.length() > 0) {
            int d = g;
            f.append(Text.literal(h.toString()).styled(style2 -> {
                return style2.withColor(d);
            }));
        }
        return f;
    }

    private int lD(char code) {
        switch (Character.toLowerCase(code)) {
            case '0':
                return 0;
            case '1':
                return 170;
            case '2':
                return 43520;
            case '3':
                return 43690;
            case '4':
                return 11141120;
            case '5':
                return 11141290;
            case '6':
                return 16755200;
            case '7':
                return 11184810;
            case '8':
                return 5592405;
            case '9':
                return 5592575;
            case ':':
            case ';':
            case '<':
            case '=':
            case '>':
            case '?':
            case '@':
            case 'A':
            case 'B':
            case 'C':
            case 'D':
            case 'E':
            case 'F':
            case 'G':
            case 'H':
            case 'I':
            case 'J':
            case 'K':
            case 'L':
            case 'M':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
            case 'R':
            case 'S':
            case 'T':
            case 'U':
            case 'V':
            case 'W':
            case 'X':
            case 'Y':
            case 'Z':
            case '[':
            case '\\':
            case ']':
            case '^':
            case '_':
            case '`':
            default:
                return 16777215;
            case 'a':
                return 5635925;
            case 'b':
                return 5636095;
            case 'c':
                return 16733525;
            case 'd':
                return 16733695;
            case 'e':
                return 16777045;
            case 'f':
                return 16777215;
        }
    }
}
