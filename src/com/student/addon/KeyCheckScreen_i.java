package com.student.addon;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/* JADX INFO: renamed from: i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:i.class */
class KeyCheckScreen_i extends MouseAdapter {
    final /* synthetic */ KeyCheckScreen_j Z;

    KeyCheckScreen_i(final KeyCheckScreen_j this$0) {
        this.Z = this$0;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void mouseEntered(MouseEvent e) {
        this.BerryFarm_Z.wf = 1;
        this.BerryFarm_Z.repaint();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void mouseExited(MouseEvent e) {
        this.BerryFarm_Z.wf = 0;
        this.BerryFarm_Z.repaint();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void mousePressed(MouseEvent e) {
        this.BerryFarm_Z.EA = 1;
        this.BerryFarm_Z.repaint();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    public void mouseReleased(MouseEvent e) {
        this.BerryFarm_Z.EA = 0;
        this.BerryFarm_Z.repaint();
    }
}
