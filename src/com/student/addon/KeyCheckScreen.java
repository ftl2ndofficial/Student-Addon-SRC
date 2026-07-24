package com.student.addon;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;

/* JADX INFO: renamed from: c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:c.class */
class KeyCheckScreen extends WindowAdapter {
    final /* synthetic */ Object ok;
    final /* synthetic */ String[] pj;
    final /* synthetic */ JFrame eU;
    

    

    

    KeyCheckScreen(Object obj, String[] strArr, JFrame jFrame) {
        this.ok = obj;
        this.pj = strArr;
        this.eU = jFrame;
    }

    public void windowClosing(WindowEvent e) {
        synchronized (this.ok) {
            this.pj[0] = null;
            this.pj[1] = "closed";
            this.ok.notifyAll();
        }
        this.eU.dispose();
        System.exit(0);
    }
}
