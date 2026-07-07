import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class TunnelESP2 extends Module {
   private final SettingGroup uC = this.settings.createGroup("General");
   private final SettingGroup lU = this.settings.createGroup("Visual");
   private final Setting<Integer> qr = this.uC
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("min-length")).description("Minimum tunnel length to highlight")).defaultValue(10))
            .min((int)3L)
            .max(64)
            .sliderRange(3, (int)64L)
            .build()
      );
   private final Setting<Boolean> iB = this.uC
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("detect-1x1"))
                  .description("Detect 1x1 tunnels"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Boolean> dN = this.uC
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("detect-3x1"))
                  .description("Detect 3x1 tunnels"))
               .defaultValue(true))
            .build()
      );
   private final Setting<Boolean> AF = this.uC
      .add(
         ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                     .name("detect-3x3"))
                  .description("Detect 3x3 tunnels"))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> tl = this.uC
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("threads")).description("Number of scan threads")).defaultValue((int)2L))
            .min(1)
            .max((int)4L)
            .sliderRange(1, (int)4L)
            .build()
      );
   private final Setting<SettingColor> FB = this.lU
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("1x1-color"))
               .description("Color for 1x1 tunnels"))
            .defaultValue(new SettingColor(255, (int)0L, 0, (int)80L))
            .build()
      );
   private final Setting<SettingColor> ud = this.lU
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("3x1-color"))
               .description("Color for 3x1 tunnels"))
            .defaultValue(new SettingColor((int)255L, (int)165L, 0, 80))
            .build()
      );
   private final Setting<SettingColor> rO = this.lU
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("3x3-color"))
               .description("Color for 3x3 tunnels"))
            .defaultValue(new SettingColor((int)0L, (int)200L, (int)255L, (int)80L))
            .build()
      );
   private final Setting<ShapeMode> DL = this.lU
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                  .name("shape-mode"))
               .defaultValue(ShapeMode.Both))
            .build()
      );
   private final Map<ChunkPos, List<TunnelESP>> vX = new ConcurrentHashMap<>();
   private ExecutorService Gr;
   private volatile boolean qZ = false;
   private static String[] ga = new String[21];

   public TunnelESP2() {
      super(StudentAddon3.tq, "tunnel-esp", "Highlights player-made tunnels (1x1, 3x1, 3x3) longer than min-length.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.qZ = true;
         this.vX.clear();
         this.Gr = Executors.newFixedThreadPool((Integer)this.tl.get());

         for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
            if (b instanceof WorldChunk a) {
               this.wI(a);
            }
         }
      }
   }

   public void onDeactivate() {
      this.qZ = (boolean)((int)0L);
      if (this.Gr != null) {
         this.Gr.shutdownNow();
         this.Gr = null;
      }

      this.vX.clear();
   }

   private void wI(WorldChunk chunk) {
      if (this.Gr != null && !this.Gr.isShutdown()) {
         this.Gr.submit(() -> this.wL(a));
      } else {
         this.wL(a);
      }
   }

   @EventHandler
   private void wJ(ChunkDataEvent event) {
      this.wI(a.chunk());
   }

   @EventHandler
   private void wK(Render3DEvent event) {
      for (List<TunnelESP> d : this.vX.values()) {
         for (TunnelESP c : d) {
            Color a = this.wS(c.wE());
            Color b = this.wT(c.wE());
            e.renderer.box(c.wD(), a, b, (ShapeMode)this.DL.get(), 0);
         }
      }
   }

   private void wL(WorldChunk chunk) {
      if (this.qZ && q != null) {
         ChunkPos r = q.method_12004();
         int s = r.getStartX();
         int t = r.getStartZ();
         int u = q.method_31607() + 1;
         int v = q.method_31607() + q.method_31605() - 1;
         List<TunnelESP> w = new ArrayList<>();
         if ((Boolean)this.iB.get()) {
            for (int d = s; d < s + 16; d++) {
               for (int c = t; c < t + (int)16L; c++) {
                  int b = -1;

                  for (int a = u; a < v; a++) {
                     if (this.wM(q, d, a, c)) {
                        if (b == -1) {
                           b = a;
                        }
                     } else if (b != (int)-1L) {
                        if (a - b >= (Integer)this.qr.get()) {
                           w.add(new TunnelESP(new Box(d, b, c, d + 1, a, c + (int)1L), TunnelESP1.vf));
                        }

                        b = (int)-1L;
                     }
                  }

                  if (b != -1 && v - b >= (Integer)this.qr.get()) {
                     w.add(new TunnelESP(new Box(d, b, c, d + (int)1L, v, c + (int)1L), TunnelESP1.vf));
                  }
               }
            }
         }

         if ((Boolean)this.dN.get()) {
            for (int h = s; h < s + (int)14L; h++) {
               for (int g = t; g < t + (int)16L; g++) {
                  int f = (int)-1L;

                  for (int e = u; e < v; e++) {
                     if (this.wN(q, h, e, g)) {
                        if (f == (int)-1L) {
                           f = e;
                        }
                     } else if (f != (int)-1L) {
                        if (e - f >= (Integer)this.qr.get()) {
                           w.add(new TunnelESP(new Box(h, f, g, h + (int)3L, e, g + 1), TunnelESP1.ch));
                        }

                        f = -1;
                     }
                  }

                  if (f != (int)-1L && v - f >= (Integer)this.qr.get()) {
                     w.add(new TunnelESP(new Box(h, f, g, h + (int)3L, v, g + 1), TunnelESP1.ch));
                  }
               }
            }

            for (int l = s; l < s + 16; l++) {
               for (int k = t; k < t + (int)14L; k++) {
                  int j = -1;

                  for (int i = u; i < v; i++) {
                     if (this.wO(q, l, i, k)) {
                        if (j == -1) {
                           j = i;
                        }
                     } else if (j != -1) {
                        if (i - j >= (Integer)this.qr.get()) {
                           w.add(new TunnelESP(new Box(l, j, k, l + (int)1L, i, k + 3), TunnelESP1.ch));
                        }

                        j = -1;
                     }
                  }

                  if (j != (int)-1L && v - j >= (Integer)this.qr.get()) {
                     w.add(new TunnelESP(new Box(l, j, k, l + 1, v, k + 3), TunnelESP1.ch));
                  }
               }
            }
         }

         if ((Boolean)this.AF.get()) {
            for (int p = s; p < s + (int)14L; p++) {
               for (int o = t; o < t + (int)14L; o++) {
                  int n = (int)-1L;

                  for (int m = u; m < v; m++) {
                     if (this.wP(q, p, m, o)) {
                        if (n == (int)-1L) {
                           n = m;
                        }
                     } else if (n != (int)-1L) {
                        if (m - n >= (Integer)this.qr.get()) {
                           w.add(new TunnelESP(new Box(p, n, o, p + 3, m, o + 3), TunnelESP1.zd));
                        }

                        n = -1;
                     }
                  }

                  if (n != -1 && v - n >= (Integer)this.qr.get()) {
                     w.add(new TunnelESP(new Box(p, n, o, p + 3, v, o + (int)3L), TunnelESP1.zd));
                  }
               }
            }
         }

         if (!w.isEmpty()) {
            this.vX.put(r, w);
         } else {
            this.vX.remove(r);
         }
      }
   }

   private boolean wM(WorldChunk chunk, int x, int y, int z) {
      return (boolean)(this.wQ(a, b, c, d)
            && this.wR(a, b - (int)1L, c, d)
            && this.wR(a, b + (int)1L, c, d)
            && this.wR(a, b, c, d - 1)
            && this.wR(a, b, c, d + 1)
         ? (int)1L
         : (int)0L);
   }

   private boolean wN(WorldChunk chunk, int x, int y, int z) {
      for (int a = (int)0L; a < (int)3L; a++) {
         if (!this.wQ(b, c + a, d, e)) {
            return (boolean)((int)0L);
         }

         if (!this.wR(b, c + a, d, e - 1)) {
            return false;
         }

         if (!this.wR(b, c + a, d, e + (int)1L)) {
            return (boolean)((int)0L);
         }
      }

      if (!this.wR(b, c - 1, d, e)) {
         return false;
      } else {
         return (boolean)(!this.wR(b, c + 3, d, e) ? false : (int)1L);
      }
   }

   private boolean wO(WorldChunk chunk, int x, int y, int z) {
      for (int a = (int)0L; a < 3; a++) {
         if (!this.wQ(b, c, d, e + a)) {
            return (boolean)((int)0L);
         }

         if (!this.wR(b, c - 1, d, e + a)) {
            return false;
         }

         if (!this.wR(b, c + 1, d, e + a)) {
            return (boolean)((int)0L);
         }
      }

      return (boolean)(!this.wR(b, c, d, e - (int)1L) ? (int)0L : this.wR(b, c, d, e + (int)3L));
   }

   private boolean wP(WorldChunk chunk, int x, int y, int z) {
      for (int b = 0; b < (int)3L; b++) {
         for (int a = (int)0L; a < (int)3L; a++) {
            if (!this.wQ(e, f + b, g, h + a)) {
               return (boolean)((int)0L);
            }
         }
      }

      for (int c = (int)0L; c < (int)3L; c++) {
         if (!this.wR(e, f + c, g, h - (int)1L)) {
            return false;
         }

         if (!this.wR(e, f + c, g, h + (int)3L)) {
            return false;
         }
      }

      for (int d = (int)0L; d < (int)3L; d++) {
         if (!this.wR(e, f - 1, g, h + d)) {
            return false;
         }

         if (!this.wR(e, f + (int)3L, g, h + d)) {
            return (boolean)((int)0L);
         }
      }

      return true;
   }

   private boolean wQ(WorldChunk chunk, int x, int y, int z) {
      if (c >= a.method_31607() && c < a.method_31607() + a.method_31605()) {
         ChunkPos e = a.method_12004();
         return (boolean)(b >= e.getStartX() && b <= e.getEndX() && d >= e.getStartZ() && d <= e.getEndZ()
            ? a.method_8320(new BlockPos(b, c, d)).method_26215()
            : (int)0L);
      } else {
         return false;
      }
   }

   private boolean wR(WorldChunk chunk, int x, int y, int z) {
      if (c >= a.method_31607() && c < a.method_31607() + a.method_31605()) {
         ChunkPos e = a.method_12004();
         if (b >= e.getStartX() && b <= e.getEndX() && d >= e.getStartZ() && d <= e.getEndZ()) {
            BlockState f = a.method_8320(new BlockPos(b, c, d));
            return (boolean)(!f.method_26215() ? (int)1L : false);
         } else {
            return (boolean)((int)1L);
         }
      } else {
         return (boolean)((int)1L);
      }
   }

   private Color wS(TunnelESP1 type) {
      return switch (a) {
         case vf -> new Color((Color)this.FB.get()).a(((SettingColor)this.FB.get()).a);
         case ch -> new Color((Color)this.ud.get()).a(((SettingColor)this.ud.get()).a);
         case zd -> new Color((Color)this.rO.get()).a(((SettingColor)this.rO.get()).a);
      };
   }

   private Color wT(TunnelESP1 type) {
      Color b = this.wS(a);
      return new Color(b.r, b.g, b.b, 255);
   }

   static {
      wW();
   }

   private static String wV(char[] var0, long var1, int var3) {
      int var4 = -268398780 ^ var3;

      for (int var5 = (int)0L; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & (int)255L;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void wW() {
      ga[(int)0L] = wV("ꏁᒈ䂖眪秌즋뗓맞赳\ue8dc".toCharArray(), 81868L, 2084977469);
      ga[1] = wV("蒠賰\ud89c\udc3aƁ\ue620ꊻ蹟\ueb2c鍸쩐ⱱ瞨\udea1ꢮ꜃\ue3dd䩷䷕駃Ԝ쀽⑊腐㓸\u2e71塷繜晵\uf393繷堸ᒝ킗".toCharArray(), 50634L, (int)1377937091L);
      ga[2] = wV("泑䌤\ue4a4鱖簒፪䙩\ud9e8荘쇓".toCharArray(), 51991L, 1809556531);
      ga[3] = wV("엪騴㋷虁ⷁ \uf686ⓐ롪\udb0d鬉鷌䅭ⷁꌾƻ晜扏穳灶მ龜".toCharArray(), 66980L, 579796516);
      ga[4] = wV("ꡧ兲哪읨鲽끇\ue8d8ư鄮倽戋穳솮\uffff핚\uebba\uf835\uda17\uf333䷛慬".toCharArray(), 98772L, (int)-865255452L);
      ga[5] = wV("셬蔴\uf58aส庆鵛拾姼ߵ\uf51c\uf38e\ue74b䐨ﶃ硠\udada윱싈".toCharArray(), 80898L, (int)-564348520L);
      ga[(int)6L] = wV("랈䤦⯛\ued3e褷֛䧆듞膂靼緪㋯ꓫ七닁挺\uefd0먢".toCharArray(), 19593L, (int)-1063234518L);
      ga[(int)7L] = wV("︒\ud7c9竷쥢\ue7cf㳸\ue83a\ue6d0튭".toCharArray(), 48016L, (int)-363398627L);
      ga[8] = wV("᭬㶤ꡬⁱ⭘\ufaf9媳⦢㾫\ue0dd".toCharArray(), 50510L, (int)-1273374648L);
      ga[9] = wV("䥜䝶辳㵂歽尹\ue67a勬垲䠎".toCharArray(), 39379L, -968145955);
      ga[(int)10L] = wV("홉譋\udce3\uf36a䗕鬪腃\ueb08嶼".toCharArray(), 55715L, 1969427355);
      ga[11] = wV("믚넂ꖾ\ue8e0Ꞇ䏍瓀㱰몮躉颙훓ሮ\ue45d悺\ua8ca䖾畕字醓譄".toCharArray(), 3616L, (int)-219584475L);
      ga[12] = wV("늄\uf660阤韮먅遤㶒".toCharArray(), 98256L, (int)-1626175497L);
      ga[(int)13L] = wV("䯉꺌芆\uf882䬿抁Ꝯ\ue35c\udec0숬픪䨿\uef08\udfd3煀\ue0aa셵\uf544".toCharArray(), 10854L, (int)2048790415L);
      ga[(int)14L] = wV(
         "蝮殺牵ᇻֲ蕔綀⯗퓌㣬\u177b睏䢠칞\ueec7翺䴦䖖㻟ẚ勺騒償愣튫ꐗ㎑ᄾҐ颎䀟\ue257鏗쏁ݏ旛꿌︎䃖䫆\uf652ਛ\u0e5c閇뇟잆⩏ᰃ檙钕\uf058ﳞﾌ腟ꮂᷟ㰟쥗㞚準黗턓\ued12꺓⎹\ue4bb貑ࠫ쪾\ueadb".toCharArray(),
         18809L,
         1879008525
      );
      ga[15] = wV("\udc0c⮝\ue07f믷龩\ue0b0\udf0b崘巩翨".toCharArray(), 16586L, (int)-920474607L);
      ga[(int)16L] = wV("➈ᗩ杈㔆W\u12b1룬".toCharArray(), 18073L, 998381538);
      ga[17] = wV("Ꙏ⟔텘愦淗嵻".toCharArray(), 91217L, -1354313052);
      ga[(int)18L] = wV("漲㫁魝뭎\uf2bc냰ꑊ쎨≝".toCharArray(), 51160L, (int)360315061L);
      ga[19] = wV("\uef02\ufb1a诚쿠궥뚅䀸ꯨ\u192d읫\udf3d淳껬缍瑊ᯚ둾掓搿淿附".toCharArray(), 16624L, (int)1410867421L);
      ga[20] = wV("륯쏈嗲맮\u18ff\ueea1扳昴\ud845뺼".toCharArray(), 23618L, -223210275);
   }
}
