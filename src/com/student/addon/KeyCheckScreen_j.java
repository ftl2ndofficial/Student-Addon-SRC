package com.student.addon;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JButton;

/* JADX INFO: renamed from: j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:j.class */
class KeyCheckScreen_j extends JButton {
    private boolean wf;
    private boolean EA;
    final /* synthetic */ Color CQ;
    final /* synthetic */ Color En;
    final /* synthetic */ Color jY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    KeyCheckScreen_j(String a, Color color, Color color2, Color color3) {
        super(a);
        this.CQ = color;
        this.En = color2;
        this.jY = color3;
        this.wf = 0;
        this.EA = 0;
        addMouseListener(new KeyCheckScreen_i(this));
    }

    protected void paintComponent(Graphics g) {
        Graphics2D b = g.create();
        b.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color c = this.EA ? this.CQ : this.wf ? this.En : this.jY;
        b.setColor(isEnabled() ? c : new Color(30, 30, 45));
        b.fill(new RoundRectangle2D.Float(0.0f, 0.0f, getWidth(), getHeight(), 10.0f, 10.0f));
        b.setColor(new Color(100, 100, 150, 80));
        b.setStroke(new BasicStroke(1.0f));
        b.draw(new RoundRectangle2D.Float(0.0f, 0.0f, getWidth() - 1, getHeight() - 1L, 10.0f, 10.0f));
        b.dispose();
        super.paintComponent(g);
    }
}
