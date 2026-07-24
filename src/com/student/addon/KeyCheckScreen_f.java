package com.student.addon;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JButton;

/* JADX INFO: renamed from: f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:f.class */
class KeyCheckScreen_f extends KeyAdapter {
    final /* synthetic */ JButton rV;

    KeyCheckScreen_f(JButton jButton) {
        this.rV = jButton;
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == 10) {
            this.rV.doClick();
        }
    }
}
