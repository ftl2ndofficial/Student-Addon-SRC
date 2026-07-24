package com.student.addon;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/* JADX INFO: renamed from: d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:d.class */
class KeyCheckScreen_d extends JPanel {
    KeyCheckScreen_d(LayoutManager arg0) {
        super(arg0);
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D b = g.create();
        b.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        GradientPaint c = new GradientPaint(0.0f, 0.0f, new Color(13, 13, 20), 0.0f, getHeight(), new Color(22, 22, 35));
        b.setPaint(c);
        b.fillRect(0, 0, getWidth(), getHeight());
        b.setColor(new Color(70, 70, 100, 140));
        b.setStroke(new BasicStroke(1.5f));
        b.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
        b.dispose();
    }
}
