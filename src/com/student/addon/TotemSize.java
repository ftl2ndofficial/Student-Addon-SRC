package com.student.addon;

import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;

/* JADX INFO: compiled from: TotemSize.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TotemSize.class */
public class TotemSize extends Module {
    private final SettingGroup iM;
    public final Setting<Double> vC;
    

    

    

    public TotemSize() {
        super(StudentAddon_o.xS, "totem-size", "Size totem pop.");
        this.iM = this.settings.getDefaultGroup();
        this.vC = this.iM.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("scale")).description("Size totem pop.")).defaultValue(1.0d).min(0.1d).sliderMax(2.0d).build());
    }
}
