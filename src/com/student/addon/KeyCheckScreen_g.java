package com.student.addon;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/* JADX INFO: renamed from: g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:g.class */
class KeyCheckScreen_g extends MouseAdapter {
    final /* synthetic */ int[] rL;

    KeyCheckScreen_g(int[] iArr) {
        this.rL = iArr;
    }

    public void mousePressed(MouseEvent e) {
        this.rL[0] = e.getX();
        this.rL[1] = e.getY();
    }
}
