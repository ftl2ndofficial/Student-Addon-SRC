package com.student.addon;

import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JTextField;

/* JADX INFO: renamed from: e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:e.class */
class KeyCheckScreen_e extends FocusAdapter {
    final /* synthetic */ JTextField aG;
    

    

    

    KeyCheckScreen_e(JTextField jTextField) {
        this.aG = jTextField;
    }

    public void focusGained(FocusEvent e) {
        if (this.Dupe.getText().startsWith("Enter Key")) {
            this.Dupe.setText(yK[1]);
            this.Dupe.setForeground(Color.WHITE);
        }
    }

    public void focusLost(FocusEvent e) {
        if (this.Dupe.getText().trim().isEmpty()) {
            this.Dupe.setText("Enter Key here...............");
            this.Dupe.setForeground(new Color(120, 120, 145));
        }
    }
}
