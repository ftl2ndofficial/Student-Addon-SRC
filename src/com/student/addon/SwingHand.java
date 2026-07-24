package com.student.addon;

import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;

/* JADX INFO: compiled from: SwingHand.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SwingHand.class */
public class SwingHand extends Module {
    private final SettingGroup op;
    public final Setting<Double> cA;
    public final Setting<Double> ja;
    public final Setting<Double> Dq;
    public final Setting<Double> EG;
    public final Setting<Double> Eg;
    public final Setting<Double> pi;
    public final Setting<Double> jN;
    public final Setting<Double> dT;
    public final Setting<Double> aW;
    public final Setting<Double> FV;
    public final Setting<Double> lD;
    

    

    

    public SwingHand() {
        super(StudentAddon_o.ql, "swing-hand", "Tuỳ chỉnh swing tay.");
        this.op = this.settings.getDefaultGroup();
        this.cA = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("scale")).description("Kích cỡ tay.")).defaultValue(0.75d).min(0.1d).sliderMax(2.0d).build());
        this.ja = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("speed")).description("Tốc độ swing.")).defaultValue(100.0d).min(1.0d).sliderMax(2000.0d).build());
        this.Dq = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("x-pos")).description("Vị trí X.")).defaultValue(0.7d).sliderMin(-2.0d).sliderMax(2.0d).build());
        this.EG = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("y-pos")).description("Vị trí Y.")).defaultValue(-0.4d).sliderMin(-2.0d).sliderMax(2.0d).build());
        this.Eg = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("z-pos")).description("Vị trí Z.")).defaultValue(-0.85d).sliderMin(-2.0d).sliderMax(2.0d).build());
        this.pi = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("rot-x")).description("Xoay X.")).defaultValue(0.0d).sliderMin(-180.0d).sliderMax(180.0d).build());
        this.jN = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("rot-y")).description("Xoay Y.")).defaultValue(-13.0d).sliderMin(-180.0d).sliderMax(180.0d).build());
        this.dT = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("rot-z")).description("Xoay Z.")).defaultValue(8.0d).sliderMin(-180.0d).sliderMax(180.0d).build());
        this.aW = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("x-swing-rot")).description("Xoay swing X.")).defaultValue(-55.0d).sliderMin(-180.0d).sliderMax(180.0d).build());
        this.FV = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("y-swing-rot")).description("Xoay swing Y.")).defaultValue(0.0d).sliderMin(-180.0d).sliderMax(180.0d).build());
        this.lD = this.op.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("z-swing-rot")).description("Xoay swing Z.")).defaultValue(90.0d).sliderMin(-180.0d).sliderMax(180.0d).build());
    }
}
