package com.student.addon;

import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import javax.swing.JFrame;

/* JADX INFO: renamed from: h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:h.class */
class KeyCheckScreen_h extends MouseMotionAdapter {
    final /* synthetic */ JFrame gc;
    final /* synthetic */ int[] gu;

    KeyCheckScreen_h(JFrame jFrame, int[] iArr) {
        this.gc = jFrame;
        this.gu = iArr;
    }

    public void mouseDragged(MouseEvent e) {
        Point b = this.gc.getLocation();
        this.gc.setLocation((b.x + e.getX()) - this.gu[0], (b.y + e.getY()) - this.gu[1]);
    }
}
