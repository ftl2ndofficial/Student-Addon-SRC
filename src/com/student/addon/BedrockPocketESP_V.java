package com.student.addon;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: compiled from: BedrockPocketESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:BedrockPocketESP_V.class */
public class BedrockPocketESP_V implements Toast {
    private final Text mu;
    private final Text Fw;
    private long vq = -1L;
    private Toast.class_369 Gd = Toast.class_369.SHOW;

    public BedrockPocketESP_V(Text title, Text message) {
        this.mu = title;
        this.Fw = message;
    }

    public Toast.class_369 getVisibility() {
        return this.Gd;
    }

    public void update(ToastManager manager, long time) {
        if (this.vq == -1L) {
            this.vq = time;
        }
        if (time - this.vq >= 5000L) {
            this.Gd = Toast.class_369.HIDE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v16, types: [boolean, int] */
    public void draw(DrawContext context, TextRenderer textRenderer, long currentTime) {
        context.fill(0, 0, 160, 32, -1152759222);
        context.fill(0, 0, 160, 1, -7829368);
        context.fill(0, 31, 160, 32, -7829368);
        context.fill(0, 1, 1, 31, -7829368);
        context.fill(159, 1, 160, 31, -7829368);
        context.drawItem(new ItemStack(Items.BEDROCK), 8, 8);
        if (this.mu != null) {
            context.drawText(textRenderer, this.mu, 32, 7, -2236963, 0);
        }
        if (this.Fw != null) {
            context.drawText(textRenderer, this.Fw, 32, 18, -5592406, 0);
        }
    }
}
