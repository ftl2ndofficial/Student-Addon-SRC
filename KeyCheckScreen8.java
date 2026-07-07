import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.RoundRectangle2D.Float;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.LineBorder;

public class KeyCheckScreen8 {
   private static String[] xM = new String[32];

   public static String[] u(String hwid) {
      String[] var10000 = new String[(int)2L];
      var10000[0] = null;
      var10000[(int)1L] = null;
      String[] b = var10000;
      Object c = new Object();
      Thread d = new Thread(() -> v(a, b, c), "student-gui");
      d.setDaemon((boolean)((int)0L));
      d.start();
      synchronized (c) {
         while (b[(int)1L] == null) {
            try {
               c.wait(100L);
            } catch (InterruptedException var7) {
            }
         }

         return b;
      }
   }

   private static void v(String hwid, String[] out, Object lock) {
      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Exception var13) {
      }

      final JFrame d = new JFrame("Student Addon - License");
      d.setUndecorated(true);
      d.setSize((int)420L, (int)330L);
      d.setLocationRelativeTo(null);
      d.setDefaultCloseOperation((int)0L);
      d.addWindowListener(new WindowAdapter() {
         private static String[] EE = new String[1];

         @Override
         public void windowClosing(WindowEvent e) {
            synchronized (c) {
               b[(int)0L] = null;
               b[1] = "closed";
               c.notifyAll();
            }

            d.dispose();
            System.exit(0);
         }

         static {
            r();
         }

         private static String q(char[] var0, long var1, int var3) {
            int var4 = -1217546691 ^ var3;

            for (int var5 = 0; var5 < var0.length; var5++) {
               int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
               int var8 = var7 ^ var3 - var5 * var0.length;
               var4 = -var8 * var3 | var5;
               var0[var5] = (char)(var0[var5] ^ var4);
               int var6 = var5 & 0xFF;
               var3 = var3 << var6 | var3 >>> -var6;
               var1 ^= var6;
            }

            return new String(var0);
         }

         private static void r() {
            EE[(int)0L] = q("\ue219뗩♅솸䬂鱛".toCharArray(), 67460L, (int)210879457L);
         }
      });
      JPanel e = new JPanel(null) {
         @Override
         protected void paintComponent(Graphics g) {
            super.paintComponent(a);
            Graphics2D bx = (Graphics2D)a.create();
            bx.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint cx = new GradientPaint(0.0F, 0.0F, new Color((int)13L, (int)13L, 20), 0.0F, this.getHeight(), new Color(22, (int)22L, (int)35L));
            bx.setPaint(cx);
            bx.fillRect((int)0L, 0, this.getWidth(), this.getHeight());
            bx.setColor(new Color(70, 70, 100, 140));
            bx.setStroke(new BasicStroke(1.5F));
            bx.drawRect((int)0L, (int)0L, this.getWidth() - 1, this.getHeight() - 1);
            bx.dispose();
         }
      };
      e.setBackground(new Color((int)13L, 13, 20));
      d.setContentPane(e);
      d.setBackground(new Color(13, 13, (int)20L));
      JLabel f = new JLabel("\ud83c\udf93", (int)0L);
      f.setFont(new Font("Segoe UI Emoji", 0, (int)52L));
      f.setBounds(155, (int)18L, (int)110L, 65);
      e.add(f);
      JLabel g = new JLabel("Student Addon", (int)0L);
      g.setFont(new Font("Segoe UI", 1, 20));
      g.setForeground(new Color((int)210L, (int)210L, 255));
      g.setBounds(0, (int)84L, 420, 30);
      e.add(g);
      JLabel h = new JLabel("Enter your license key to continue", (int)0L);
      h.setFont(new Font("Segoe UI", 0, 11));
      h.setForeground(new Color((int)100L, (int)100L, (int)130L));
      h.setBounds(0, 114, 420, 20);
      e.add(h);
      final JTextField i = new JTextField("Enter Key here...............");
      i.setFont(new Font("Consolas", (int)0L, 13));
      i.setForeground(new Color((int)120L, 120, 145));
      i.setBackground(new Color(28, 28, 42));
      i.setCaretColor(new Color((int)180L, 180, 255));
      i.setSelectionColor(new Color((int)70L, 70, 130));
      i.setBorder(
         BorderFactory.createCompoundBorder(
            new LineBorder(new Color((int)60L, (int)60L, 85), (int)1L, true), BorderFactory.createEmptyBorder((int)8L, 12, 8, 12)
         )
      );
      i.setBounds((int)40L, 148, 340, (int)42L);
      i.addFocusListener(new FocusAdapter() {
         private static String[] Fq = new String[3];

         @Override
         public void focusGained(FocusEvent e) {
            if (i.getText().startsWith("Enter Key")) {
               i.setText("");
               i.setForeground(Color.WHITE);
            }
         }

         @Override
         public void focusLost(FocusEvent e) {
            if (i.getText().trim().isEmpty()) {
               i.setText("Enter Key here...............");
               i.setForeground(new Color((int)120L, (int)120L, 145));
            }
         }

         static {
            t();
         }

         private static String s(char[] var0, long var1, int var3) {
            int var4 = -2127712175 ^ var3;

            for (int var5 = 0; var5 < var0.length; var5++) {
               int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
               int var8 = var7 ^ var3 - var5 * var0.length;
               var4 = -var8 * var3 | var5;
               var0[var5] = (char)(var0[var5] ^ var4);
               int var6 = var5 & (int)255L;
               var3 = var3 << var6 | var3 >>> -var6;
               var1 ^= var6;
            }

            return new String(var0);
         }

         private static void t() {
            Fq[0] = s("".toCharArray(), 54924L, (int)1765786543L);
            Fq[1] = s("\ueae3렫卆㡂Ԥ㠅㘜◢\uf171".toCharArray(), 38943L, 1243790202);
            Fq[(int)2L] = s("陵\ue7f7練鏆ピ膝䵽ꤲ甃吩㋇肎褮웊섁⒑\udc98澛흼⽵\ud998邛텸謑꾶㝵㤴ꚑ䶰".toCharArray(), 61839L, (int)100434532L);
         }
      });
      e.add(i);
      JLabel j = new JLabel("", (int)0L);
      j.setFont(new Font("Segoe UI", 0, (int)11L));
      j.setForeground(new Color((int)180L, (int)80L, 80));
      j.setBounds(0, 196, (int)420L, (int)18L);
      e.add(j);
      JButton k = w("\ud83d\udd17  Copy Get Key Link", new Color((int)38L, (int)38L, 58), new Color(55, (int)55L, (int)82L), new Color(70, 70, (int)110L));
      k.setBounds(40, 224, (int)160L, (int)44L);
      k.addActionListener(cx -> {
         String dx = a + "";
         Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(dx), null);
         j.setForeground(new Color(80, (int)200L, (int)120L));
         j.setText("✓ Key link copied to clipboard!");
      });
      e.add(k);
      final JButton l = w("✔  Check Key", new Color(45, 55, (int)130L), new Color((int)60L, 75, 170), new Color((int)80L, 100, 210));
      l.setBounds((int)220L, 224, 160, 44);
      l.addActionListener(ix -> {
         String jx = i.getText().trim();
         if (!jx.isEmpty() && !jx.startsWith("Enter Key")) {
            l.setEnabled((boolean)((int)0L));
            k.setEnabled(false);
            j.setForeground(new Color(130, 130, (int)200L));
            j.setText("Verifying key...");
            new Thread(() -> {
               String[] ixx = x(jx, a);
               SwingUtilities.invokeLater(() -> {
                  if ("ok".equals(ixx[(int)1L])) {
                     j.setForeground(new Color((int)80L, (int)220L, 120));
                     j.setText("✓ Valid! Loading Student Addon...");
                     synchronized (c) {
                        b[(int)0L] = jx;
                        b[(int)1L] = "ok";
                        c.notifyAll();
                     }

                     javax.swing.Timer axxx = new javax.swing.Timer((int)900L, bxxxx -> d.dispose());
                     axxx.setRepeats((boolean)((int)0L));
                     axxx.start();
                  } else {
                     j.setForeground(new Color((int)220L, 70, 70));
                     j.setText(ixx[1] + "");
                     l.setEnabled(true);
                     k.setEnabled(true);
                  }
               });
            }, "student-key-verify").start();
         } else {
            j.setForeground(new Color(210, 80, (int)80L));
            j.setText("✗ Please enter your key first!");
         }
      });
      e.add(l);
      i.addKeyListener(new KeyAdapter() {
         @Override
         public void keyPressed(KeyEvent e) {
            if (a.getKeyCode() == 10) {
               l.doClick();
            }
         }
      });
      int[] var10000 = new int[2];
      var10000[(int)0L] = 0;
      var10000[1] = (int)0L;
      final int[] m = var10000;
      e.addMouseListener(new MouseAdapter() {
         @Override
         public void mousePressed(MouseEvent e) {
            m[0] = a.getX();
            m[1] = a.getY();
         }
      });
      e.addMouseMotionListener(new MouseMotionAdapter() {
         @Override
         public void mouseDragged(MouseEvent e) {
            Point bx = d.getLocation();
            d.setLocation(bx.x + a.getX() - m[(int)0L], bx.y + a.getY() - m[1]);
         }
      });
      d.setVisible(true);
      d.toFront();
      d.requestFocus();
      i.requestFocusInWindow();
   }

   private static JButton w(String text, Color bg, Color hover, Color active) {
      JButton e = new JButton(a) {
         private boolean wJ = (boolean)((int)0L);
         private boolean dl = false;

         {
            this.addMouseListener(new MouseAdapter() {
               @Override
               public void mouseEntered(MouseEvent e) {
                  wJ = true;
                  repaint();
               }

               @Override
               public void mouseExited(MouseEvent e) {
                  wJ = (boolean)((int)0L);
                  repaint();
               }

               @Override
               public void mousePressed(MouseEvent e) {
                  dl = true;
                  repaint();
               }

               @Override
               public void mouseReleased(MouseEvent e) {
                  dl = (boolean)((int)0L);
                  repaint();
               }
            });
         }

         @Override
         protected void paintComponent(Graphics g) {
            Graphics2D bx = (Graphics2D)a.create();
            bx.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color cx = this.dl ? d : (this.wJ ? c : b);
            bx.setColor(this.isEnabled() ? cx : new Color((int)30L, 30, (int)45L));
            bx.fill(new Float(0.0F, 0.0F, this.getWidth(), this.getHeight(), 10.0F, 10.0F));
            bx.setColor(new Color(100, 100, 150, (int)80L));
            bx.setStroke(new BasicStroke(1.0F));
            bx.draw(new Float(0.0F, 0.0F, this.getWidth() - (int)1L, this.getHeight() - 1, 10.0F, 10.0F));
            bx.dispose();
            super.paintComponent(a);
         }
      };
      e.setForeground(new Color((int)200L, 200, 240));
      e.setFont(new Font("Segoe UI", (int)0L, (int)12L));
      e.setFocusPainted((boolean)((int)0L));
      e.setBorderPainted(false);
      e.setContentAreaFilled(false);
      e.setCursor(Cursor.getPredefinedCursor((int)12L));
      e.setHorizontalAlignment(0);
      return e;
   }

   private static String[] x(String key, String hwid) {
      try {
         HttpClient a = HttpClient.newHttpClient();
         HttpRequest b = HttpRequest.newBuilder()
            .uri(URI.create(URLEncoder.encode(f, StandardCharsets.UTF_8) + URLEncoder.encode(g, StandardCharsets.UTF_8)))
            .GET()
            .build();
         HttpResponse<String> c = a.send(b, BodyHandlers.ofString());
         String d = c.body();
         if (d.contains("\"valid\":true")) {
            String[] var10 = new String[(int)2L];
            var10[(int)0L] = f;
            var10[(int)1L] = "ok";
            return var10;
         } else if (d.contains("key_expired")) {
            String[] var9 = new String[(int)2L];
            var9[0] = null;
            var9[(int)1L] = "Key expired";
            return var9;
         } else if (d.contains("hwid_mismatch")) {
            String[] var8 = new String[(int)2L];
            var8[(int)0L] = null;
            var8[1] = "HWID mismatch";
            return var8;
         } else if (d.contains("key_not_found")) {
            String[] var7 = new String[(int)2L];
            var7[(int)0L] = null;
            var7[1] = "Key not found";
            return var7;
         } else {
            return new String[]{null, "Server error"};
         }
      } catch (Exception e) {
         String[] var10000 = new String[2];
         var10000[(int)0L] = null;
         var10000[(int)1L] = e.getMessage() + "";
         return var10000;
      }
   }

   private static CallSite E(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[1];
      var10004[(int)0L] = "Network error: ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite F(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "http://93.115.101.149:15869/api/verify?key=";
      var10004[(int)1L] = "&hwid=";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite G(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[(int)0L] = "✗ ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite H(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)1L];
      var10004[0] = "http://93.115.101.149:15869/?hwid=";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      J();
   }

   private static String I(char[] var0, long var1, int var3) {
      int var4 = (int)213469348L ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ var5 ^ (int)-1L;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void J() {
      xM[0] = I("ገ뮽".toCharArray(), 55766L, 491419557);
      xM[(int)1L] = I("ꁴ\rⲞഓ釆韺䖁셦些\ue5f7ѻꮞx᧡崿聯㲬\ueb9d뜯燃\udf64\uf4c5ꦯꘂ䤅ǉ\udd27요Ãὕ횉㭶㕔㸌".toCharArray(), 67938L, 1910021892);
      xM[(int)2L] = I("堷抅䚥面렐擸".toCharArray(), 53650L, 136617207);
      xM[(int)3L] = I("ꭼ\uf5a1ࠎ苇鵶\uf192宁峮텛ḵ䐿㨮\ue198锓⏯䐯踬檛籧ᣧ㲄饏렏닊勅凯糃饐먜ⶭ摗敐碋鬜핐罎ꊛ繌ꯁ쬜굘ꫀ듓".toCharArray(), 9378L, (int)-770351284L);
      xM[4] = I("荑ࣄ☸帼ꕋ퇥젢獶".toCharArray(), 11557L, -282886463);
      xM[(int)5L] = I("鮮ᬰ䞒㭨曡덕㔭㫷쎽伏⇸룴Ⴜ㏗㩟".toCharArray(), 74939L, 1723949119);
      xM[6] = I("❋㘑Თꤋ㢣؉\ueac3ꐒ꺭袪າ".toCharArray(), 95519L, (int)977947666L);
      xM[7] = I("ᤩƘ".toCharArray(), 86161L, -1702036967);
      xM[(int)8L] = I("௳㚑㸔侢裢欬轛슶␞㞥鶑첺稚쨔ᯐ行\ued32\ua82e듃㠆㪲쎐\uedd9愃杘櫞脟왟虓馑ᰰ묱䂎".toCharArray(), 33079L, (int)2054622936L);
      xM[9] = I("궃븵×⧧\ud921鱛겚墢٠멎珓倆ꅺ⺊䷌\ue276㟒퉨".toCharArray(), 54388L, (int)277711600L);
      xM[(int)10L] = I("ᚏ\ufff9쐊\uf66aಖゕꀅ뱚㴅".toCharArray(), 23732L, 584780842);
      xM[(int)11L] = I("§≇徆☧굣䕦ᮌⷢ䛊\uf63e\uf551\ueeeb\ue609칟텮帶ﴷﮪ姤覷爕蠲瘧ؿ⥜Ỗ\u0088ｌ눪\u0bfc".toCharArray(), 41035L, (int)637526869L);
      xM[12] = I("\ue3de쿞矹༂鞺쁆蘯쬩૿놟䵱\uaafe蘵눣㢠ⷡ".toCharArray(), 63315L, (int)-522122353L);
      xM[13] = I("种뮨햐镽Ъ넽\u0cf6䭲ᑩ\ufdc9吡惍".toCharArray(), 79092L, (int)-54591938L);
      xM[(int)14L] = I("㶞쁅ꈆ郓\u2d2f뷁\uf23d鴭⏜鴉鴯륮".toCharArray(), 83773L, -1690861482);
      xM[15] = I("랭鯴繚\u05c8뫁砅䎟\ue476椘瀸ㄿ".toCharArray(), 90325L, -250689285);
      xM[(int)16L] = I("㠁㎔劳ᷟ锃捕禞\ue1aeᤈ霼툎".toCharArray(), 17033L, (int)1323574819L);
      xM[(int)17L] = I("ປ飌ﺛ碸됀⫂刳ᜀ氘吂\u208fꡕᙺ".toCharArray(), 62207L, (int)1701252516L);
      xM[(int)18L] = I("跴漲\uf273뱿ㅉ\u2fda\ud8ef츌堣씺\u0bfe䮈ヴ".toCharArray(), 71305L, (int)1019297890L);
      xM[19] = I("븮ꍴᜏ賿烚燚肚퇷驾Ꞥ菋밡;".toCharArray(), 67200L, 1395858241);
      xM[(int)20L] = I("僳湰\uf237\ue647Ⲕ꿊唟華\uf341棸몊ؘ撄".toCharArray(), 16400L, 161614255);
      xM[(int)21L] = I("".toCharArray(), 38794L, -380698986);
      xM[22] = I("皍뺗\uef27钿\ued70氳噢뚏緼쩝濊鍰\ue262".toCharArray(), 66242L, (int)-2053512334L);
      xM[(int)23L] = I("邥ⓚ鐘Ꝡ頸㈩舯\\".toCharArray(), 80772L, (int)376453670L);
      xM[24] = I("ꃵᦇ룫\ue28e빔䭅荕괢쏵䦙츗\udd7a뱼䆸챠朡\ue358쉛↕॑꺸䋻\ufff9ख़峲\ud897浱ྵ呒".toCharArray(), 24931L, (int)-1972536634L);
      xM[(int)25L] = I("鐀ᾗ䋶找劦ῥ㲗ﮘ䢬聯藺ே犤\ue05e풋눱ሃ樔甒聼ː뻄滞伋黖雝舝ተၓꆩ隷\uf1f1웝숔".toCharArray(), 9214L, -104714017);
      xM[(int)26L] = I("쥍\uf668κ盏㜯獚沿\ud936⬘龞﷾环샌攆ꭺ首ﲰ冕飞등妝".toCharArray(), 25259L, 775573687);
      xM[(int)27L] = I("箭嗫ﵮ땬ק㚪ᱭ赔㒨㦢鲫\u0ef6".toCharArray(), 20480L, 631645061);
      xM[(int)28L] = I("㜕䢘쓡볜證㝭闓뙞ਹ\uf818᪇漤⦶⯤".toCharArray(), 98126L, 855665234);
      xM[29] = I("욥锋❧\ue607鉡슡⚊茗ꏉ佩傚ᐔ穡췝ⳳ䜿ᒼ\ud9b8惙㘞\ueed9⎆㈓".toCharArray(), 80492L, -1064156090);
      xM[30] = I("딄寖".toCharArray(), 79269L, (int)390963356L);
      xM[(int)31L] = I("㶳액牉\ue602ⶕ៝뽻늮䛂Ꮖ㸾\ue5e8\uf1e1鞯ᑖ歊鑾\udad7\uf8ae⋐犖ㅴ会뵶겨줛ᑱ퐾ᡮ\u2fd9\uf69e".toCharArray(), 5807L, 1907881528);
   }
}
