package com.student.addon;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.UIManager;
import javax.swing.border.LineBorder;

/* JADX INFO: renamed from: k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyCheckScreen.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:k.class */
public class KeyCheckScreen_k {
    private static CallSite E(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Network error: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite F(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "http://93.115.101.149:15869/api/verify?key=";
        objArr[1] = "&hwid=";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite G(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "✗ ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite H(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "http://93.115.101.149:15869/?hwid=";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public static String[] u(String hwid) {
        String[] b = new String[2];
        b[0] = null;
        b[1] = null;
        Object c = new Object();
        Thread thread = new Thread(() -> {
            v(hwid, b, c);
        }, "student-gui");
        thread.setDaemon(0);
        thread.start();
        synchronized (c) {
            while (b[1] == null) {
                try {
                    c.wait(100L);
                } catch (InterruptedException e) {
                }
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v78, types: [boolean, int] */
    public static void v(String hwid, String[] out, Object lock) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        JFrame d = new JFrame("Student Addon - License");
        d.setUndecorated(1);
        d.setSize(420, 330);
        d.setLocationRelativeTo((Component) null);
        d.setDefaultCloseOperation(0);
        d.addWindowListener(new KeyCheckScreen(lock, out, d));
        JPanel e2 = new KeyCheckScreen_d(null);
        e2.setBackground(new Color(13, 13, 20));
        d.setContentPane(e2);
        d.setBackground(new Color(13, 13, 20));
        JLabel f = new JLabel("\ud83c\udf93", 0);
        f.setFont(new Font("Segoe UI Emoji", 0, 52));
        f.setBounds(155, 18, 110, 65);
        e2.add(f);
        JLabel g = new JLabel("Student Addon", 0);
        g.setFont(new Font("Segoe UI", 1, 20));
        g.setForeground(new Color(210, 210, 255));
        g.setBounds(0, 84, 420, 30);
        e2.add(g);
        JLabel h = new JLabel("Enter your license key to continue", 0);
        h.setFont(new Font("Segoe UI", 0, 11));
        h.setForeground(new Color(100, 100, 130));
        h.setBounds(0, 114, 420, 20);
        e2.add(h);
        JTextField i = new JTextField("Enter Key here...............");
        i.setFont(new Font("Consolas", 0, 13));
        i.setForeground(new Color(120, 120, 145));
        i.setBackground(new Color(28, 28, 42));
        i.setCaretColor(new Color(180, 180, 255));
        i.setSelectionColor(new Color(70, 70, 130));
        i.setBorder(BorderFactory.createCompoundBorder(new LineBorder(new Color(60, 60, 85), 1, 1), BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        i.setBounds(40, 148, 340, 42);
        i.addFocusListener(new KeyCheckScreen_e(i));
        e2.add(i);
        JLabel j = new JLabel(iP[15], 0);
        j.setFont(new Font("Segoe UI", 0, 11));
        j.setForeground(new Color(180, 80, 80));
        j.setBounds(0, 196, 420, 18);
        e2.add(j);
        JButton k = w("\ud83d\udd17  Copy Get Key Link", new Color(38, 38, 58), new Color(55, 55, 82), new Color(70, 70, 110));
        k.setBounds(40, 224, 160, 44);
        k.addActionListener(e3 -> {
            String d2 = (String) H(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(hwid) /* invoke-custom */;
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(d2), (ClipboardOwner) null);
            j.setForeground(new Color(80, 200, 120));
            j.setText("✓ Key link copied to clipboard!");
        });
        e2.add(k);
        JButton l = w("✔  Check Key", new Color(45, 55, 130), new Color(60, 75, 170), new Color(80, 100, 210));
        l.setBounds(220, 224, 160, 44);
        l.addActionListener(e4 -> {
            String j2 = i.getText().trim();
            if (j2.isEmpty() || j2.startsWith("Enter Key")) {
                j.setForeground(new Color(210, 80, 80));
                j.setText("✗ Please enter your key first!");
                return;
            }
            l.setEnabled(0);
            k.setEnabled(0);
            j.setForeground(new Color(130, 130, 200));
            j.setText("Verifying key...");
            new Thread(() -> {
                String[] i2 = x(j2, hwid);
                SwingUtilities.invokeLater(() -> {
                    if ("ok".equals(i2[1])) {
                        j.setForeground(new Color(80, 220, 120));
                        j.setText("✓ Valid! Loading Student Addon...");
                        synchronized (lock) {
                            out[0] = j2;
                            out[1] = "ok";
                            lock.notifyAll();
                        }
                        Timer a = new Timer(900, ev -> {
                            d.dispose();
                        });
                        a.setRepeats(0);
                        a.start();
                        return;
                    }
                    j.setForeground(new Color(220, 70, 70));
                    j.setText((String) G(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(i2[1]) /* invoke-custom */);
                    l.setEnabled(1);
                    k.setEnabled(1);
                });
            }, "student-key-verify").start();
        });
        e2.add(l);
        i.addKeyListener(new KeyCheckScreen_f(l));
        int[] m = new int[2];
        m[0] = 0;
        m[1] = 0;
        e2.addMouseListener(new KeyCheckScreen_g(m));
        e2.addMouseMotionListener(new KeyCheckScreen_h(d, m));
        d.setVisible(1);
        d.toFront();
        d.requestFocus();
        i.requestFocusInWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    private static JButton w(String text, Color bg, Color hover, Color active) {
        JButton e = new KeyCheckScreen_j(text, active, hover, bg);
        e.setForeground(new Color(200, 200, 240));
        e.setFont(new Font("Segoe UI", 0, 12));
        e.setFocusPainted(0);
        e.setBorderPainted(0);
        e.setContentAreaFilled(0);
        e.setCursor(Cursor.getPredefinedCursor(12));
        e.setHorizontalAlignment(0);
        return e;
    }

    private static String[] x(String key, String hwid) {
        try {
            HttpClient a = HttpClient.newHttpClient();
            HttpRequest b = HttpRequest.newBuilder().uri(URI.create((String) F(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, String.class), "\u0002\u0001\u0002\u0001").dynamicInvoker().invoke(URLEncoder.encode(key, StandardCharsets.UTF_8), URLEncoder.encode(hwid, StandardCharsets.UTF_8)) /* invoke-custom */)).GET().build();
            HttpResponse<String> c = a.send(b, HttpResponse.BodyHandlers.ofString());
            String d = (String) c.body();
            if (d.contains("\"valid\":true")) {
                String[] strArr = new String[2];
                strArr[0] = key;
                strArr[1] = "ok";
                return strArr;
            }
            if (d.contains("key_expired")) {
                String[] strArr2 = new String[2];
                strArr2[0] = null;
                strArr2[1] = "Key expired";
                return strArr2;
            }
            if (d.contains("hwid_mismatch")) {
                String[] strArr3 = new String[2];
                strArr3[0] = null;
                strArr3[1] = "HWID mismatch";
                return strArr3;
            }
            if (d.contains("key_not_found")) {
                String[] strArr4 = new String[2];
                strArr4[0] = null;
                strArr4[1] = "Key not found";
                return strArr4;
            }
            String[] strArr5 = new String[2];
            strArr5[0] = null;
            strArr5[1] = "Server error";
            return strArr5;
        } catch (Exception e) {
            String[] strArr6 = new String[2];
            strArr6[0] = null;
            strArr6[1] = (String) E(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(e.getMessage()) /* invoke-custom */;
            return strArr6;
        }
    }
}
