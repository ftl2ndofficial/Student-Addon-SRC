package com.student.addon;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.pressable.WButton;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.client.gui.DrawContext;

/* JADX INFO: renamed from: ax, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomCrosshair.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ax.class */
public class CustomCrosshair extends Module {
    private final SettingGroup uC;
    public final Setting<SettingColor> ya;
    public final Setting<Integer> c;
    public final Set<String> gi;
    

    

    

    public CustomCrosshair() {
        super(StudentAddon_o.ql, "custom-crosshair", "Draw your own crosshair.");
        this.uC = this.settings.getDefaultGroup();
        this.ya = this.uC.add(((ColorSetting.Builder) new ColorSetting.Builder().name("color")).defaultValue(new SettingColor(255, 255, 255)).build());
        this.c = this.uC.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("scale")).defaultValue(Integer.valueOf(2))).min(1).sliderMax(10).build());
        this.gi = new HashSet();
    }

    public WWidget getWidget(GuiTheme theme) {
        WButton b = theme.button("Open Editor");
        b.action = () -> {
            this.mc.setScreen(new CustomCrosshair_aw(this));
        };
        return b;
    }

    public void kh(DrawContext context) {
        if (this.gi.isEmpty() || this.mc.getDebugHud().shouldShowDebugHud()) {
            return;
        }
        float h = this.mc.getWindow().getScaledWidth() / 2.0f;
        float i = this.mc.getWindow().getScaledHeight() / 2.0f;
        int j = ((Integer) this.c.get()).intValue();
        int k = ((SettingColor) this.ya.get()).getPacked();
        for (String f : this.gi) {
            String[] a = f.split(",");
            int b = Integer.parseInt(a[0]);
            int c = Integer.parseInt(a[1]);
            int d = (int) ((h + (b * j)) - (j / 2.0f));
            int e = (int) ((i + (c * j)) - (j / 2.0f));
            context.fill(d, e, d + j, e + j, k);
        }
    }

    public NbtCompound toTag() {
        NbtCompound b = super.toTag();
        NbtList c = new NbtList();
        for (String a : this.gi) {
            c.add(NbtString.of(a));
        }
        b.put("pixels", c);
        return b;
    }

    /* JADX INFO: renamed from: fromTag, reason: merged with bridge method [inline-methods] */
    public Module m70fromTag(NbtCompound tag) {
        super.fromTag(tag);
        this.gi.clear();
        tag.getList("pixels").ifPresent(list -> {
            for (int a = 0; a < list.size(); a++) {
                Optional optionalMethod_10608 = list.getString(a);
                Set<String> set = this.gi;
                Objects.requireNonNull(set);
                optionalMethod_10608.ifPresent((v1) -> {
                    r1.add(v1);
                });
            }
        });
        return this;
    }
}
