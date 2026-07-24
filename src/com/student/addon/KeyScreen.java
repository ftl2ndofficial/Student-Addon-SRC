package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;

/* JADX INFO: renamed from: l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:l.class */
public class KeyScreen extends Screen {
    private final String Au;
    private final TitleScreen oW;
    private TextFieldWidget CY;
    private String jA;
    private boolean qK;
    private static CallSite P(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "HWID: ";
        objArr[1] = "...";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite Q(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "✗ Invalid key: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite R(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Invalid key: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite S(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "http://93.115.101.149:15869/?hwid=";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public KeyScreen(String hwid, TitleScreen parent) {
        super(Text.literal("Student Addon - License"));
        this.jA = xw[6];
        this.qK = 0;
        this.Au = hwid;
        this.oW = parent;
    }

    protected void init() {
        this.CY = new TextFieldWidget(this.textRenderer, (this.width / 2) - 150, (this.height / 2) - 10, 300, 20, Text.literal(xw[6]));
        this.CY.setMaxLength(64);
        this.CY.setPlaceholder(Text.literal("Enter Key here..."));
        addDrawableChild(this.CY);
        addDrawableChild(ButtonWidget.builder(Text.literal("Copy Get Key Link"), btn -> {
            String b = (String) S(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(this.Au) /* invoke-custom */;
            this.client.keyboard.setClipboard(b);
            this.jA = "Key link copied to clipboard!";
            this.qK = 1;
        }).dimensions((this.width / 2L) - 155, (this.height / 2L) + 20L, 150, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Check Key"), btn2 -> {
            String b = this.CY.getText().trim();
            if (b.isEmpty()) {
                this.jA = "Please enter your key first!";
                this.qK = 0;
            } else {
                this.jA = "Verifying...";
                this.qK = 0;
                new Thread(() -> {
                    boolean b2 = StudentAddon_o.al(b);
                    MinecraftClient.getInstance().execute(() -> {
                        if (b2) {
                            StudentAddon_o.ab(b);
                            SystemToast.add(MinecraftClient.getInstance().getToastManager(), SystemToast.class_9037.NARRATOR_TOGGLE, Text.literal("Student Addon"), Text.literal("License verified! Welcome."));
                            MinecraftClient.getInstance().setScreen(this.oW);
                        } else {
                            this.jA = (String) Q(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(StudentAddon_o.aa()) /* invoke-custom */;
                            this.qK = 0;
                            SystemToast.add(MinecraftClient.getInstance().getToastManager(), SystemToast.class_9037.NARRATOR_TOGGLE, Text.literal("Student Addon"), Text.literal((String) R(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(StudentAddon_o.aa()) /* invoke-custom */));
                        }
                    });
                }, "student-key-verify").start();
            }
        }).dimensions((this.width / 2L) + 5L, (this.height / 2) + 20L, 150, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Quit"), btn3 -> {
            System.exit(0);
        }).dimensions((this.width / 2) - 50L, (this.height / 2L) + 50, 100, 20).build());
    }

    protected void applyBlur(DrawContext context) {
    }

    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.drawCenteredTextWithShadow(this.textRenderer, "Student Addon - License", this.width / 2, (this.height / 2) - 40, 16777215);
        context.drawCenteredTextWithShadow(this.textRenderer, (String) P(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001\u0002").dynamicInvoker().invoke(this.Au.substring(0, 12)) /* invoke-custom */, this.width / 2, (this.height / 2) - 25L, 8947848);
        this.CY.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.jA, this.width / 2, (this.height / 2) + 15, this.qK ? 5635925: 16733525);
        super.render(context, mouseX, mouseY, delta);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean shouldCloseOnEsc() {
        return 0;
    }
}
