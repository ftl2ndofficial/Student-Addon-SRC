package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;

/* JADX INFO: renamed from: ad, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatColorPicker.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ad.class */
public class ChatColorPicker extends Module {
    private final SettingGroup s;
    private final Setting<Boolean> nP;
    private final Setting<Boolean> tM;
    private volatile Style Da;
    private boolean em;
    private boolean jr;
    private static CallSite gK(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "&#";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean, int] */
    public ChatColorPicker() {
        super(StudentAddon_o.ql, "Chat-Color-Picker", "Click vào text trong chat để lấy màu HEX.");
        this.s = this.settings.getDefaultGroup();
        this.nP = this.s.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("copy-to-clipboard")).defaultValue(Boolean.valueOf(1L))).build());
        this.tM = this.s.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("auto-disable")).defaultValue(Boolean.valueOf(1))).build());
        this.Da = null;
        this.em = 0;
        this.jr = 0;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.Da = null;
        this.em = 0;
        this.jr = 0;
    }

    public void gH(Style style) {
        this.Da = style;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean gI() {
        return 1;
    }

    public void gJ() {
        TextColor a;
        if (this.Da == null || (a = this.Da.getColor()) == null) {
            return;
        }
        int b = a.getRgb() & 16777215L;
        String str = "%06X";
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(b);
        String c = (String) gK(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(String.format(str, objArr)) /* invoke-custom */;
        if (((Boolean) this.nP.get()).booleanValue()) {
            this.mc.keyboard.setClipboard(c);
        }
        if (((Boolean) this.tM.get()).booleanValue()) {
            toggle();
        }
        this.Da = null;
    }
}
