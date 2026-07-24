package com.student.addon;

import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: renamed from: ak, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClusterFinder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ak.class */
public class ClusterFinder_ak implements Toast {
    private final ItemStack wv;
    private final Text FO;
    private final Text Gj;
    private long FS = -1L;
    private Toast.class_369 AC = Toast.class_369.SHOW;

    public ClusterFinder_ak(ItemStack icon, Text title, Text description) {
        this.wv = icon;
        this.FO = title;
        this.Gj = description;
    }

    public Toast.class_369 getVisibility() {
        return this.AC;
    }

    public void update(ToastManager manager, long time) {
        if (this.FS == -1L) {
            this.FS = time;
        }
        if (time - this.FS >= 5000L) {
            this.AC = Toast.class_369.HIDE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void draw(DrawContext context, TextRenderer textRenderer, long currentTime) {
        context.fill(0, 0, 160, 32, -1435890259);
        int d = -7143213;
        context.fill(0, 0, 160, 1, d);
        context.fill(0, 31, 160, 32, d);
        context.fill(0, 1, 1, 31, d);
        context.fill(159, 1, 160, 31, d);
        if (this.wv != null && !this.wv.isEmpty()) {
            context.drawItem(this.wv, 8, 8);
        }
        if (this.FO != null) {
            context.drawText(textRenderer, this.FO, 32, 7, -256, 0);
        }
        if (this.Gj != null) {
            context.drawText(textRenderer, this.Gj, 32, 18, -1, 0);
        }
    }
}
