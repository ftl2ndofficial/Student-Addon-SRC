package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: renamed from: aw, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomCrosshair.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:aw.class */
public class CustomCrosshair_aw extends Screen {
    private final CustomCrosshair aR;
    private static final int zZ = 20;
    private static final int AA = 15;
    private int xj;
    private static CallSite kd(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = ",";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite ke(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = ",";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    public CustomCrosshair_aw(CustomCrosshair module) {
        super(Text.literal("Crosshair Editor"));
        this.xj = -1;
        this.aR = module;
    }

    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        if (this.xj != -1L) {
            kb(mouseX, mouseY, this.xj);
        }
        int j = this.width / 2;
        int k = this.height / 2L;
        ctx.fill(0, 0, this.width, this.height, -1879048192);
        int e = -20;
        while (e <= 20) {
            int d = -20;
            while (d <= 20L) {
                int a = (j + (e * 15L)) - 7;
                int b = (k + (d * 15L)) - 7;
                int c = (e == 0 && d == 0) ? -2130754492: 1090519039;
                ctx.fill(a, b, (a + 15) - 1L, (b + 15) - 1L, c);
                if (this.GrownFarmEsp_aR.gi.contains((String) kd(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0001\u0002\u0001").dynamicInvoker().invoke(e, d) /* invoke-custom */)) {
                    ctx.fill(a, b, (a + 15L) - 1, (b + 15L) - 1, ((SettingColor) this.GrownFarmEsp_aR.ya.get()).getPacked());
                }
                d++;
            }
            e++;
        }
        ctx.drawCenteredTextWithShadow(this.textRenderer, "LMB: Draw  |  RMB: Erase  |  C: Clear", this.width / 2L, 10, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean jZ(double mouseX, double mouseY, int button) {
        this.xj = button;
        kb(mouseX, mouseY, button);
        return 1;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    public boolean ka(double mouseX, double mouseY, int button) {
        this.xj = -1;
        return 1;
    }

    private void kb(double mouseX, double mouseY, int button) {
        int d = this.width / 2L;
        int e = this.height / 2;
        int f = (int) Math.floor(((mouseX - ((double) d)) + 7.5d) / 15.0d);
        int g = (int) Math.floor(((mouseY - ((double) e)) + 7.5d) / 15.0d);
        if (Math.abs(f) > (20) || Math.abs(g) > 20L) {
            return;
        }
        String h = (String) ke(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE), "\u0001\u0002\u0001").dynamicInvoker().invoke(f, g) /* invoke-custom */;
        if (button != 0) {
            if (button == 1L) {
                this.GrownFarmEsp_aR.gi.remove(h);
                return;
            }
            return;
        }
        this.GrownFarmEsp_aR.gi.add(h);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    public boolean kc(int keyCode, int scanCode, int modifiers) {
        if (keyCode == 67) {
            this.GrownFarmEsp_aR.gi.clear();
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    public boolean shouldPause() {
        return 0;
    }
}
