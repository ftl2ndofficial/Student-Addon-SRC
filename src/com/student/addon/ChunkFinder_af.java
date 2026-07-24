package com.student.addon;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: renamed from: af, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChunkFinder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:af.class */
public class ChunkFinder_af implements Toast {
    private final Text gd;
    private final Text bq;
    private long Ge = -1L;
    private Toast.class_369 Er = Toast.class_369.SHOW;

    public ChunkFinder_af(Text title, Text message) {
        this.gd = title;
        this.bq = message;
    }

    public Toast.class_369 getVisibility() {
        return this.Er;
    }

    public void update(ToastManager manager, long time) {
        if (this.Ge == -1L) {
            this.Ge = time;
        }
        if (time - this.Ge >= 5000L) {
            this.Er = Toast.class_369.HIDE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean, int] */
    public void draw(DrawContext context, TextRenderer textRenderer, long currentTime) {
        context.fill(0, 0, 160, 32, -1436796386);
        int d = -7644118;
        context.fill(0, 0, 160, 1, d);
        context.fill(0, 31, 160, 32, d);
        context.fill(0, 1, 1, 31, d);
        context.fill(159, 1, 160, 31, d);
        context.drawItem(new ItemStack(Items.CHEST), 8, 8);
        if (this.gd != null) {
            context.drawText(textRenderer, this.gd, 32, 7, -10496, 0);
        }
        if (this.bq != null) {
            context.drawText(textRenderer, this.bq, 32, 18, -1, 0);
        }
    }
}
