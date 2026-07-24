package com.student.addon;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: compiled from: GrownFarmEsp.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:GrownFarmEsp_aR.class */
public class GrownFarmEsp_aR implements Toast {
    private final Text bb;
    private final Text iG;
    private long CP = -1L;
    private Toast.class_369 zU = Toast.class_369.SHOW;

    public GrownFarmEsp_aR(Text title, Text message) {
        this.bb = title;
        this.iG = message;
    }

    public Toast.class_369 getVisibility() {
        return this.zU;
    }

    public void update(ToastManager manager, long time) {
        if (this.CP == -1L) {
            this.CP = time;
        }
        if (time - this.CP >= 5000L) {
            this.zU = Toast.class_369.HIDE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean, int] */
    public void draw(DrawContext context, TextRenderer textRenderer, long currentTime) {
        context.fill(0, 0, 160, 32, -1428905961);
        int d = -10496;
        context.fill(0, 0, 160, 1, d);
        context.fill(0, 31, 160, 32, d);
        context.fill(0, 1, 1, 31, d);
        context.fill(159, 1, 160, 31, d);
        context.drawItem(new ItemStack(Items.WHEAT), 8, 8);
        if (this.bb != null) {
            context.drawText(textRenderer, this.bb, 32, 7, -10496, 0);
        }
        if (this.iG != null) {
            context.drawText(textRenderer, this.iG, 32, 18, -1, 0);
        }
    }
}
