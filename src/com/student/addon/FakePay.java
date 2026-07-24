package com.student.addon;

import java.util.List;
import java.util.Objects;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.SoundEventListSetting;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.text.Text;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;

/* JADX INFO: compiled from: FakePay.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:FakePay.class */
public class FakePay extends Module {
    private final SettingGroup mC;
    private final Setting<String> Bi;
    private final Setting<Boolean> kZ;
    private final Setting<List<SoundEvent>> BD;
    private final Setting<Double> un;
    private final Setting<Double> EF;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public FakePay() {
        super(StudentAddon_o.ql, "fake-pay", "Fakes pay message.");
        this.mC = this.settings.getDefaultGroup();
        this.Bi = this.mC.add(((StringSetting.Builder) ((StringSetting.Builder) ((StringSetting.Builder) new StringSetting.Builder().name("format")).description("Use {name} for player, {money} for amount. Supports & color codes.")).defaultValue("Bạn đã chuyển cho &#FFCC00{name} &#00FC00${money}")).build());
        this.kZ = this.mC.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("play-sound")).description("Play sound when faking pay.")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup = this.mC;
        SoundEventListSetting.Builder builder = (SoundEventListSetting.Builder) ((SoundEventListSetting.Builder) new SoundEventListSetting.Builder().name("sound")).description("Sound to play when faking pay.");
        SoundEvent[] class_3414VarArr = new SoundEvent[1];
        class_3414VarArr[0] = SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
        SoundEventListSetting.Builder builderDefaultValue = builder.defaultValue(class_3414VarArr);
        Setting<Boolean> setting = this.kZ;
        Objects.requireNonNull(setting);
        this.BD = settingGroup.add(((SoundEventListSetting.Builder) builderDefaultValue.visible(setting::get)).build());
        SettingGroup settingGroup2 = this.mC;
        DoubleSetting.Builder builderSliderMax = ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("volume")).description("Volume of the sound.")).defaultValue(1.2d).min(0.1d).sliderMin(0.1d).sliderMax(2.0d);
        Setting<Boolean> setting2 = this.kZ;
        Objects.requireNonNull(setting2);
        this.un = settingGroup2.add(((DoubleSetting.Builder) builderSliderMax.visible(setting2::get)).build());
        SettingGroup settingGroup3 = this.mC;
        DoubleSetting.Builder builderSliderMax2 = ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("pitch")).description("Pitch of the sound. Higher = more high-pitched.")).defaultValue(1.0d).min(0.5d).sliderMin(0.5d).sliderMax(2.0d);
        Setting<Boolean> setting3 = this.kZ;
        Objects.requireNonNull(setting3);
        this.EF = settingGroup3.add(((DoubleSetting.Builder) builderSliderMax2.visible(setting3::get)).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void lJ(PacketEvent.Send event) {
        CommandExecutionC2SPacket class_7472Var = event.packet;
        if (class_7472Var instanceof CommandExecutionC2SPacket) {
            CommandExecutionC2SPacket g = class_7472Var;
            String f = g.comp_808();
            if (f != null && f.toLowerCase().startsWith("pay ")) {
                String[] e = f.split(" ");
                if (e.length >= 3L) {
                    String a = e[1];
                    String b = e[2];
                    event.cancel();
                    String c = ((String) this.Bi.get()).replace("{name}", a).replace("{money}", b);
                    MutableText d = lK(c);
                    if (this.mc.inGameHud != null) {
                        this.mc.inGameHud.getChatHud().addMessage(d);
                    }
                    if (this.mc.player != null) {
                        this.mc.player.sendMessage(d, 1);
                        if (((Boolean) this.kZ.get()).booleanValue() && this.mc.player != null && !((List) this.BD.get()).isEmpty()) {
                            this.mc.player.playSound((SoundEvent) ((List) this.BD.get()).get(0), ((Double) this.un.get()).floatValue(), ((Double) this.EF.get()).floatValue());
                        }
                    }
                }
            }
        }
    }

    private MutableText lK(String input) {
        MutableText h = Text.empty();
        int i = 16777215;
        StringBuilder j = new StringBuilder();
        int e = 0;
        while (e < input.length()) {
            char d = input.charAt(e);
            if (d == (38) && e + 1L< input.length()) {
                if (input.charAt(e + 1) == (35) && e + 7< input.length()) {
                    if (j.length() > 0) {
                        int a = i;
                        h.append(Text.literal(j.toString()).styled(style -> {
                            return style.withColor(a);
                        }));
                        j.setLength(0);
                    }
                    try {
                        i = Integer.parseInt(input.substring(e + 2L, e + 8), 16);
                    } catch (NumberFormatException e2) {
                    }
                    e += 7;
                } else {
                    if (j.length() > 0) {
                        int b = i;
                        h.append(Text.literal(j.toString()).styled(style2 -> {
                            return style2.withColor(b);
                        }));
                        j.setLength(0);
                    }
                    char c = input.charAt(e + 1L);
                    i = c == 114L? 16777215: lL(c);
                    e++;
                }
            } else {
                j.append(d);
            }
            e++;
        }
        if (j.length() > 0) {
            int f = i;
            h.append(Text.literal(j.toString()).styled(style3 -> {
                return style3.withColor(f);
            }));
        }
        return h;
    }

    private int lL(char code) {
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
        }
    }
}
