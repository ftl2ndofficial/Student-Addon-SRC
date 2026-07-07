import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.ItemListSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class SpawnerDropper1 extends Module {
   private final SettingGroup aJ = this.settings.getDefaultGroup();
   private final Setting<List<Item>> jE;
   private final Setting<Boolean> kw;
   private final Setting<List<String>> yx;
   private final Setting<Integer> sN;
   private final Setting<Integer> qx;
   private SpawnerDropper wZ;
   private int no;
   private int x;
   private int fP;
   private BlockPos wP;
   private final List<BlockPos> BQ;
   private int yd;
   private int wy;
   private int Di;
   private static final int sf = 10;
   private static final int lw = 500;
   private static final int vi = 100;
   private float kl;
   private float it;
   private float dz;
   private float jF;
   private int Ev;
   private static final int qS = 3;
   private static String[] rC = new String[19];

   public SpawnerDropper1() {
      super(StudentAddon3.Df, "Spawner-Dropper", "Auto drop spawner loot");
      SettingGroup var10001 = this.aJ;
      Builder var10002 = (Builder)((Builder)new Builder().name("items-to-drop")).description("Items to drop from spawner/chest GUI");
      Item[] var10003 = new Item[2];
      var10003[(int)0L] = Items.BONE;
      var10003[1] = Items.ARROW;
      this.jE = var10001.add(var10002.defaultValue(var10003).build());
      this.kw = this.aJ
         .add(
            ((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)((meteordevelopment.meteorclient.settings.BoolSetting.Builder)new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
                        .name("all-gui"))
                     .description("Work on all GUIs, ignore title check."))
                  .defaultValue(Boolean.valueOf((boolean)((int)0L))))
               .build()
         );
      var10001 = this.aJ;
      meteordevelopment.meteorclient.settings.StringListSetting.Builder var2 = (meteordevelopment.meteorclient.settings.StringListSetting.Builder)((meteordevelopment.meteorclient.settings.StringListSetting.Builder)new meteordevelopment.meteorclient.settings.StringListSetting.Builder()
            .name("gui-titles"))
         .description("GUI titles to match (case-insensitive).");
      String[] var3 = new String[1];
      var3[(int)0L] = "spawner";
      this.yx = var10001.add(var2.defaultValue(var3).build());
      this.sN = this.aJ
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("action-delay-ticks"))
                     .description("Delay between each action."))
                  .defaultValue(1))
               .min(1)
               .max((int)200L)
               .build()
         );
      this.qx = this.aJ
         .add(
            ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("drop-delay-ticks"))
                     .description("Ticks between cycles."))
                  .defaultValue((int)6000L))
               .min(1)
               .max((int)72000L)
               .build()
         );
      this.wZ = SpawnerDropper.DA;
      this.no = 0;
      this.x = (int)0L;
      this.fP = (int)1L;
      this.wP = null;
      this.BQ = new ArrayList<>();
      this.yd = 0;
      this.wy = (int)0L;
      this.Di = (int)0L;
      this.kl = 0.0F;
      this.it = 0.0F;
      this.dz = 0.0F;
      this.jF = 0.0F;
      this.Ev = 0;
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else {
         this.wZ = SpawnerDropper.DA;
         this.no = 0;
         this.x = 0;
         this.fP = (Integer)this.sN.get();
         this.BQ.clear();
         this.yd = 0;
         this.wP = null;
         this.wy = 0;
         this.Di = (int)0L;
      }
   }

   public void onDeactivate() {
      if (this.mc.currentScreen != null) {
         this.mc.player.method_7346();
      }
   }

   private long rI() {
      if (this.mc.getNetworkHandler() == null) {
         return 0L;
      }

      PlayerListEntry a = this.mc.getNetworkHandler().getPlayerListEntry(this.mc.player.method_5667());
      return a != null ? a.getLatency() : 0L;
   }

   private float rJ(BlockPos pos) {
      double b = Vec3d.ofCenter(a).x - this.mc.player.method_23317();
      double c = Vec3d.ofCenter(a).z - this.mc.player.method_23321();
      return (float)Math.toDegrees(Math.atan2(c, b)) - 90.0F;
   }

   private float rK(BlockPos pos) {
      double b = Vec3d.ofCenter(a).x - this.mc.player.method_23317();
      double c = Vec3d.ofCenter(a).y - this.mc.player.method_23320();
      double d = Vec3d.ofCenter(a).z - this.mc.player.method_23321();
      double e = Math.sqrt(b * b + d * d);
      return (float)(-Math.toDegrees(Math.atan2(c, e)));
   }

   private void rL(float yaw, float pitch) {
      this.mc.player.networkHandler.method_52787(new LookAndOnGround(a, b, this.mc.player.method_24828(), false));
   }

   private void rM(BlockPos pos) {
      Vec3d d = this.mc.player.method_73189();
      Vec3d e = Vec3d.ofCenter(c);
      double f = d.x - e.x;
      double g = d.y - e.y;
      double h = d.z - e.z;
      double i = Math.abs(f);
      double j = Math.abs(g);
      double k = Math.abs(h);
      Direction a;
      if (j >= i && j >= k) {
         a = g > 0.0 ? Direction.UP : Direction.DOWN;
      } else if (i >= k) {
         a = f > 0.0 ? Direction.EAST : Direction.WEST;
      } else {
         a = h > 0.0 ? Direction.SOUTH : Direction.NORTH;
      }

      BlockHitResult m = new BlockHitResult(e, a, c, (boolean)((int)0L));
      this.mc.interactionManager.interactBlock(this.mc.player, Hand.MAIN_HAND, m);
   }

   private void rN() {
      this.wy = (int)0L;
      this.Ev = 0;
      this.no = 0;
      this.x = (int)0L;
      this.BQ.clear();
      this.yd = 0;
      this.wP = null;
      this.Di = 0;
      this.wZ = SpawnerDropper.DA;
   }

   private void rO() {
      this.yd++;
      if (this.yd < this.BQ.size()) {
         this.wP = this.BQ.get(this.yd);
         this.wZ = SpawnerDropper.o;
         this.Di = (int)0L;
      } else {
         this.wZ = SpawnerDropper.da;
         this.x = (int)0L;
      }
   }

   @EventHandler
   private void rP(Post event) {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.player != null && this.mc.world != null) {
         this.no += (int)1L;
         if (this.wZ == SpawnerDropper.da) {
            this.x += (int)1L;
            if (this.x >= (Integer)this.qx.get()) {
               this.rN();
            }
         } else {
            long b = this.rI();
            this.fP = b > 500L ? (Integer)this.sN.get() + (int)(b / 100L) : (Integer)this.sN.get();
            if (this.no >= this.fP) {
               this.rQ();
               this.no = (int)0L;
            }
         }
      }
   }

   private void rQ() {
      switch (this.wZ) {
         case DA:
            this.BQ.clear();
            BlockPos f = this.mc.player.method_24515();
            int g = (int)5L;

            for (int e = -g; e <= g; e++) {
               for (int d = -g; d <= g; d++) {
                  for (int c = -g; c <= g; c++) {
                     BlockPos a = f.add(e, d, c);
                     Block b = this.mc.world.method_8320(a).method_26204();
                     if (b instanceof SpawnerBlock) {
                        this.BQ.add(a);
                     }
                  }
               }
            }

            if (this.BQ.isEmpty()) {
               this.wZ = SpawnerDropper.da;
               this.x = 0;
               return;
            }

            this.yd = (int)0L;
            this.wP = this.BQ.get((int)0L);
            this.wZ = SpawnerDropper.o;
            this.Di = (int)0L;
            break;
         case o:
            if (this.wP == null) {
               this.wZ = SpawnerDropper.DA;
               return;
            }

            double h = this.mc.player.method_73189().distanceTo(Vec3d.ofCenter(this.wP));
            if (h <= 4.0) {
               this.kl = this.mc.player.method_36454();
               this.it = this.mc.player.method_36455();
               this.Di = (int)0L;
               this.wZ = SpawnerDropper.Av;
            } else {
               this.Di++;
               if (this.Di >= (int)10L) {
                  this.Di = (int)0L;
                  this.rO();
               }
            }
            break;
         case Av:
            if (this.wP == null) {
               this.wZ = SpawnerDropper.DA;
               return;
            }

            this.dz = this.kl;
            this.jF = this.it;
            this.Ev = 0;
            this.wZ = SpawnerDropper.tc;
            break;
         case tc:
            if (this.wP == null) {
               this.wZ = SpawnerDropper.DA;
               return;
            }

            float j = this.rJ(this.wP);
            float k = this.rK(this.wP);
            this.Ev++;
            if (this.Ev >= 3) {
               this.rL(j, k);
               this.wy = (int)0L;
               this.wZ = SpawnerDropper.AM;
            } else {
               float i = this.Ev / 3.0F;
               this.dz = this.dz + (j - this.dz) * i;
               this.jF = this.jF + (k - this.jF) * i;
               this.rL(this.dz, this.jF);
            }
            break;
         case AM:
            if (this.mc.currentScreen instanceof GenericContainerScreen) {
               this.wy = 0;
               this.dz = this.rJ(this.wP);
               this.jF = this.rK(this.wP);
               this.Ev = (int)0L;
               this.wZ = SpawnerDropper.qa;
               return;
            }

            if (this.wy == 0 && this.wP != null) {
               this.rM(this.wP);
            }

            this.wy++;
            if (this.wy >= 100) {
               this.rN();
            }
            break;
         case qa:
            this.Ev += (int)1L;
            if (this.Ev >= 3) {
               this.rL(this.kl, this.it);
               this.wZ = SpawnerDropper.p;
            } else {
               float l = this.Ev / 3.0F;
               this.dz = this.dz + (this.kl - this.dz) * l;
               this.jF = this.jF + (this.it - this.jF) * l;
               this.rL(this.dz, this.jF);
            }
            break;
         case p:
            if (!(this.mc.currentScreen instanceof GenericContainerScreen m)) {
               this.wZ = SpawnerDropper.AM;
               return;
            }

            ScreenHandler var12 = m.method_17577();
            String r = m.method_25440().getString().toLowerCase();
            if (!(Boolean)this.kw.get()) {
               boolean n = ((List)this.yx.get()).stream().anyMatch(bx -> r.contains(bx.toLowerCase()));
               if (!n) {
                  this.wZ = SpawnerDropper.eH;
                  return;
               }
            }

            List<Item> s = (List<Item>)this.jE.get();

            for (Slot o : var12.slots) {
               if (o.inventory != this.mc.player.method_31548() && !o.getStack().isEmpty() && s.contains(o.getStack().getItem())) {
                  this.mc.interactionManager.clickSlot(var12.syncId, o.id, (int)1L, SlotActionType.THROW, this.mc.player);
               }
            }

            this.wZ = SpawnerDropper.eH;
            break;
         case eH:
            if (this.mc.currentScreen != null) {
               this.mc.player.method_7346();
            }

            this.rO();
      }
   }

   public String getInfoString() {
      if (!this.isActive()) {
         return null;
      } else if (this.wZ == SpawnerDropper.da) {
         int a = (Integer)this.qx.get() - this.x;
         return a + "";
      } else {
         long b = this.rI();
         return this.wZ.name().replace("_", " ") + b + this.fP;
      }
   }

   private static CallSite rS(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[2];
      var10004[(int)0L] = "WAITING | ";
      var10004[(int)1L] = "t";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite rT(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[3];
      var10004[(int)0L] = " | ";
      var10004[1] = "ms | delay:";
      var10004[(int)2L] = "t";
      return var0 + var1 + var2 + var3 + var10004;
   }

   static {
      rV();
   }

   private static String rU(char[] var0, long var1, int var3) {
      int var4 = 513820442 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   private static void rV() {
      rC[0] = rU("ꀤ".toCharArray(), 4621L, (int)-446671250L);
      rC[1] = rU("璔\ue7f8ឮ䙗闯ูߛ㥃䕾爐緰".toCharArray(), 13656L, -709853677);
      rC[(int)2L] = rU("퓐턵轲".toCharArray(), 49953L, 491650820);
      rC[(int)3L] = rU("衶쏰藺킆펕ꄵ츔᳚鯬ꄮ샯\uddfe⪓ꧏ꠫㯞鄞긿絖맺\uef17ǉ毗⽐엶妗".toCharArray(), 66322L, 1781024546);
      rC[(int)4L] = rU("撕憽긮싦\u0fef\ude68ﾪ❘檑䋽鵙\ue110⹎".toCharArray(), 80449L, (int)-1254265767L);
      rC[(int)5L] = rU("ᛞ㺊执쯛ሣ㴌蒊獳痺᷎\ueeda搏⍀\ue02d䏳햞즣簒쨞䬳ⴼ⪜ꅷᙤᶺ蟔뮓솱䡯萘츰బ쪖겑犗ꖝ迒匌䙀".toCharArray(), 53536L, 1605498171);
      rC[6] = rU("㋚\ude74\uf882﵎ઢᵁ鏳撳熭\uf5a5鏿\ue282綑ԩꙷ丌괻浪".toCharArray(), 82838L, -1653647769);
      rC[7] = rU("㊛ḇ昞漪晏鞿툲骰루坛䭍䴴罼윿哨亍ᡳ\ue9de\uea52姬菄侾က࿙⪿宭嶕퉸蕔Ꝛ刍幫ﺊ\uf2bc\ue226Ⱒ".toCharArray(), 6275L, (int)-491922419L);
      rC[(int)8L] = rU("䝣石\u0017蔜漪䶐┝".toCharArray(), 52341L, (int)851317783L);
      rC[9] = rU("頙䔺\ue4bb\ue5ac雖뻹䴔恰嘈䉝\ue53c䎛\udf0f\u009a티Ⰺ譆昛娿䫔ٳ屃".toCharArray(), 43101L, -886207277);
      rC[(int)10L] = rU("᱀㪼ⴙ㸐蟆斝븼퓂⺙\ua8de⥿貾끓뺏咽⥖⪞᳗\ue7bf鵈咛".toCharArray(), 41570L, 1200036788);
      rC[(int)11L] = rU("ꖡ熓뎦\uf3e0\udfb8씚䦍瀺ꁪﱝㄅ\ufa6f\ueffc獨궼".toCharArray(), 41475L, -606929635);
      rC[12] = rU("閷\uf68e\uf215⮤刞甪왨쵿鶹巃뚦\udfab뷩杘瀦즼ꓴ⧿ᛳ䝜\uf552\ud87a舭ᕲ帘納\uf0f7멏ְ첸婿豼\ueb48لぁ\uef8cቐ".toCharArray(), 36147L, -1224721616);
      rC[(int)13L] = rU("㣏嫰\ue6a2엲咢퉦\u1ad3튫\ue49dบ".toCharArray(), 79283L, -2018092284);
      rC[(int)14L] = rU("㐬ぃ顽砳⢺ﮓ꽫絣\uf49e䇰鞧࿏齥僮ብဌ".toCharArray(), 72048L, 482746072);
      rC[(int)15L] = rU("瑁봍㢮녆䉛ꇺ㞿".toCharArray(), 79942L, 815768224);
      rC[(int)16L] = rU("늇".toCharArray(), 20986L, -1534467449);
      rC[(int)17L] = rU("왐".toCharArray(), 79114L, (int)-51276257L);
      rC[18] = rU("㳫屄\ue672\udf8b\uf6b5\uf693ʁ퉇ꮶ氿".toCharArray(), 41793L, (int)-1575913047L);
   }
}
