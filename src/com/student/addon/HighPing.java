package com.student.addon;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.packet.Packet;

/* JADX INFO: compiled from: HighPing.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:HighPing.class */
public class HighPing extends Module {
    private final SettingGroup tU;
    private final Setting<Boolean> nZ;
    private final Setting<Double> rB;
    private final Setting<Double> xb;
    private boolean fK;
    private double eS;
    private final List<Packet<?>> jV;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public HighPing() {
        super(StudentAddon_o.xS, "High Ping", "Fake high ping.");
        this.tU = this.settings.getDefaultGroup();
        this.nZ = this.tU.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("loop-mode")).description("Lag")).defaultValue(Boolean.valueOf(0))).build());
        SettingGroup settingGroup = this.tU;
        DoubleSetting.Builder builderSliderMax = ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("loop-lag-seconds")).description("Lag")).defaultValue(1.0d).min(0.1d).sliderMin(0.1d).sliderMax(10.0d);
        Setting<Boolean> setting = this.nZ;
        Objects.requireNonNull(setting);
        this.rB = settingGroup.add(((DoubleSetting.Builder) builderSliderMax.visible(setting::get)).build());
        SettingGroup settingGroup2 = this.tU;
        DoubleSetting.Builder builderSliderMax2 = ((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("loop-normal-seconds")).description("Lag")).defaultValue(1.0d).min(0.1d).sliderMin(0.1d).sliderMax(10.0d);
        Setting<Boolean> setting2 = this.nZ;
        Objects.requireNonNull(setting2);
        this.xb = settingGroup2.add(((DoubleSetting.Builder) builderSliderMax2.visible(setting2::get)).build());
        this.fK = 1;
        this.eS = 0.0d;
        this.jV = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.fK = 1;
        this.eS = 0.0d;
        this.jV.clear();
    }

    public void onDeactivate() {
        ni();
        this.jV.clear();
    }

    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @EventHandler
    private void ng(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player != null && ((Boolean) this.nZ.get()).booleanValue()) {
            this.eS += 1.0d;
            double b = ((Double) this.rB.get()).doubleValue() * 20.0d;
            double c = ((Double) this.xb.get()).doubleValue() * 20.0d;
            if (this.fK && this.eS >= b) {
                this.fK = 0;
                this.eS = 0.0d;
                ni();
            }
            if (!this.fK && this.eS >= c) {
                this.fK = 1;
                this.eS = 0.0d;
            }
        }
    }

    @EventHandler
    private void nh(PacketEvent.Send event) {
        if (this.fK) {
            this.jV.add(event.packet);
            event.cancel();
        }
    }

    private void ni() {
        if (this.mc.getNetworkHandler() == null) {
            return;
        }
        for (Packet<?> a : this.jV) {
            this.mc.getNetworkHandler().sendPacket(a);
        }
        this.jV.clear();
    }
}
