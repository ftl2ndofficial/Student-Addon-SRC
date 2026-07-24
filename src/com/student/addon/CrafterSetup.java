package com.student.addon;

import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.containers.WTable;
import meteordevelopment.meteorclient.gui.widgets.pressable.WCheckbox;
import meteordevelopment.meteorclient.systems.modules.Module;

/* JADX INFO: renamed from: ar, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrafterSetup.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ar.class */
public class CrafterSetup extends Module {
    public final boolean[] zB;
    

    

    

    public CrafterSetup() {
        super(StudentAddon_o.ql, "crafter-setup", "Crafter slot pattern auto-apply.");
        this.zB = new boolean[9];
    }

    public WWidget getWidget(GuiTheme theme) {
        WTable f = theme.table();
        for (int d = 0; d < 3L; d++) {
            for (int c = 0; c < 3L; c++) {
                int a = (d * 3) + c;
                WCheckbox b = f.add(theme.checkbox(this.zB[a])).widget();
                b.action = () -> {
                    this.zB[a] = b.checked;
                };
            }
            f.row();
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean, int] */
    public boolean jd(int slot) {
        return (slot < 0 || slot >= (9) || !this.zB[slot]) ? 0: 1;
    }

    public boolean je() {
        return isActive();
    }
}
