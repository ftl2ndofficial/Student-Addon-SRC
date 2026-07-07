import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public class BedrockPocketESP2 extends Module {
   private final SettingGroup wl = this.settings.getDefaultGroup();
   private final SettingGroup Dq = this.settings.createGroup("Block Filter");
   private final SettingGroup dh = this.settings.createGroup("Render");
   private final SettingGroup hw = this.settings.createGroup("Performance");
   private final Color Gg = new Color();
   private final Setting<Boolean> Er = this.wl
      .add(((Builder)((Builder)((Builder)new Builder().name("play-sound")).description("Play sound when pocket found.")).defaultValue(true)).build());
   private final Setting<Integer> xG = this.wl
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("min-pocket-size"))
                     .description("Minimum number of blocks to consider an area a pocket."))
                  .defaultValue((int)1L))
               .min(1)
               .sliderMax((int)50L)
               .onChanged(this::fq))
            .build()
      );
   private final Setting<Boolean> bb = this.wl
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("auto-disconnect")).description("Automatically disconnect when a pocket is found."))
               .defaultValue(false))
            .build()
      );
   private final Setting<Boolean> Dl = this.wl
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("chat-notify")).description("Send chat notification when pocket found."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<BedrockPocketESP1> mK = this.Dq
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                     .name("filter-mode"))
                  .description("Whitelist: chỉ detect pocket chứa các block trong list. Blacklist: bỏ qua pocket chứa block trong list."))
               .defaultValue(BedrockPocketESP1.hs))
            .build()
      );
   private final Setting<List<Block>> uK = this.Dq
      .add(
         ((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
                        .name("block-list"))
                     .description("Block list for whitelist/blacklist filter."))
                  .defaultValue(
                     List.of(
                        Blocks.AIR,
                        Blocks.CAVE_AIR,
                        Blocks.VOID_AIR,
                        Blocks.SPAWNER,
                        Blocks.CHEST,
                        Blocks.WATER,
                        Blocks.LAVA,
                        Blocks.STONE,
                        Blocks.COBBLESTONE,
                        Blocks.OBSIDIAN
                     )
                  ))
               .onChanged(a -> this.fq((Integer)this.xG.get())))
            .build()
      );
   private final Setting<Boolean> in = this.dh
      .add(((Builder)((Builder)((Builder)new Builder().name("show-esp")).description("Highlight pocket blocks.")).defaultValue(true)).build());
   private final Setting<SettingColor> xL = this.dh
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("overworld-color"))
               .description("Color for overworld pockets."))
            .defaultValue(new SettingColor(255, 50, 50, (int)150L))
            .build()
      );
   private final Setting<SettingColor> tm = this.dh
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("nether-color"))
               .description("Color for nether pockets."))
            .defaultValue(new SettingColor(255, (int)150L, 0, 150))
            .build()
      );
   private final Setting<List<Block>> DF = this.dh
      .add(
         ((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)((meteordevelopment.meteorclient.settings.BlockListSetting.Builder)new meteordevelopment.meteorclient.settings.BlockListSetting.Builder()
                     .name("patch-blocks"))
                  .description("Blocks considered as patched holes."))
               .defaultValue(List.of(Blocks.OBSIDIAN)))
            .build()
      );
   private final Setting<SettingColor> Ei = this.dh
      .add(
         ((meteordevelopment.meteorclient.settings.ColorSetting.Builder)((meteordevelopment.meteorclient.settings.ColorSetting.Builder)new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
                  .name("patched-color"))
               .description("Color for patched pockets."))
            .defaultValue(new SettingColor(0, 255, 100, 150))
            .build()
      );
   private final Setting<ShapeMode> mU = this.dh
      .add(
         ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("shape-mode"))
                     .description("Shape mode of the pocket ESP."))
                  .defaultValue(ShapeMode.Both))
               .visible(this.in::get))
            .build()
      );
   private final Setting<Boolean> bJ = this.hw
      .add(
         ((Builder)((Builder)((Builder)new Builder().name("threading")).description("Use multi-threading for scanning."))
               .defaultValue(Boolean.valueOf((boolean)((int)1L))))
            .build()
      );
   private final Setting<Integer> dy = this.hw
      .add(
         ((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)((meteordevelopment.meteorclient.settings.IntSetting.Builder)new meteordevelopment.meteorclient.settings.IntSetting.Builder()
                        .name("thread-count"))
                     .description("Number of threads."))
                  .defaultValue(2))
               .min(1)
               .max(4)
               .sliderRange((int)1L, (int)4L)
               .visible(this.bJ::get))
            .build()
      );
   private static final int aQ = -64;
   private static final int t = -60;
   private static final int ug = 0;
   private static final int yr = 4;
   private static final int iK = 123;
   private static final int BI = 127;
   private static final List<Integer> fR;
   private static final List<Integer> CN;
   private static final List<Integer> DW;
   private String zT;
   private final Set<BlockPos> pu = ConcurrentHashMap.newKeySet();
   private final Set<BlockPos> wW = ConcurrentHashMap.newKeySet();
   private ExecutorService mG;
   private volatile boolean Gf = (boolean)((int)0L);
   private static String[] tY = new String[(int)48L];

   public BedrockPocketESP2() {
      super(StudentAddon3.tq, "bedrock-pocket-esp", "Finds bedrock pockets used for hidden spawner bases.");
   }

   public void onActivate() {
      if (!StudentAddon3.Z()) {
         this.toggle();
      } else if (this.mc.world != null) {
         this.zT = this.mc.world.method_27983().getValue().toString();
         this.pu.clear();
         this.Gf = false;
         if ((Boolean)this.bJ.get()) {
            this.mG = Executors.newFixedThreadPool((Integer)this.dy.get());
         }

         for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
            if (b instanceof WorldChunk a) {
               this.fh(a);
            }
         }
      }
   }

   public void onDeactivate() {
      if (this.mG != null) {
         this.mG.shutdownNow();
         this.mG = null;
      }

      this.pu.clear();
   }

   @EventHandler
   private void fd(ChunkDataEvent event) {
      if (b.chunk() instanceof WorldChunk a) {
         this.fh(a);
      }
   }

   @EventHandler
   private void fe(BlockUpdateEvent event) {
      if (this.fu(b.pos.method_10264())) {
         ChunkPos c = new ChunkPos(b.pos);
         Chunk d = this.mc.world.method_8497(c.x, c.z);
         if (d instanceof WorldChunk a) {
            this.fh(a);
         }
      }
   }

   @EventHandler
   private void ff(Receive event) {
      if (c.packet instanceof UnloadChunkS2CPacket b) {
         ChunkPos a = b.pos();
         this.pu.removeIf(bx -> new ChunkPos(bx).equals(a));
      }
   }

   @EventHandler
   private void fg(Render3DEvent event) {
      if (this.mc.player != null && this.mc.world != null) {
         String e = this.mc.world.method_27983().getValue().toString();
         this.Gg.set(e.contains("nether") ? (Color)this.tm.get() : (Color)this.xL.get());
         if ((Boolean)this.in.get()) {
            for (BlockPos a : this.pu) {
               d.renderer.box(a, this.Gg, this.Gg, (ShapeMode)this.mU.get(), 0);
            }

            Color c = new Color((Color)this.Ei.get());

            for (BlockPos b : this.wW) {
               d.renderer.box(b, c, c, (ShapeMode)this.mU.get(), 0);
            }
         }
      }
   }

   private void fh(WorldChunk chunk) {
      if ((Boolean)this.bJ.get() && this.mG != null && !this.mG.isShutdown()) {
         this.mG.submit(() -> this.fi(a));
      } else {
         this.fi(a);
      }
   }

   private void fi(WorldChunk chunk) {
      if (this.mc.world != null && a != null) {
         ChunkPos b = a.method_12004();
         this.pu.removeIf(bx -> new ChunkPos(bx).equals(b));
         this.wW.removeIf(bx -> new ChunkPos(bx).equals(b));
         List<Integer> c = this.fr();
         if (!c.isEmpty()) {
            this.fj(a, c);
         }
      }
   }

   private void fj(WorldChunk chunk, List<Integer> yLevels) {
      ChunkPos i = g.method_12004();
      int j = i.getStartX();
      int k = i.getStartZ();
      Set<BlockPos> l = new HashSet<>();

      for (int f : h) {
         for (int e = (int)0L; e < (int)16L; e++) {
            for (int d = (int)0L; d < 16; d++) {
               BlockPos a = new BlockPos(j + e, f, k + d);
               if (!l.contains(a)) {
                  BlockState b = this.fs(a);
                  if (!ft(b) && this.fn(b)) {
                     List<BlockPos> c = this.fk(a, h, l);
                     if (c.size() >= (Integer)this.xG.get() && this.fl(c) && this.fo(c)) {
                        if (this.fm(c)) {
                           this.wW.addAll(c);
                        } else {
                           this.pu.addAll(c);
                        }

                        this.fp(c.get((int)0L));
                     }
                  }
               }
            }
         }
      }
   }

   private List<BlockPos> fk(BlockPos start, List<Integer> yLevels, Set<BlockPos> processed) {
      List<BlockPos> h = new ArrayList<>();
      Queue<BlockPos> i = new LinkedList<>();
      i.offer(e);

      while (!i.isEmpty() && h.size() < 200) {
         BlockPos c = i.poll();
         if (!g.contains(c) && f.contains(c.method_10264())) {
            BlockState d = this.fs(c);
            if (!ft(d) && this.fn(d)) {
               g.add(c);
               h.add(c);
               Direction[] var8 = Direction.values();
               int var9 = var8.length;

               for (int var10 = (int)0L; var10 < var9; var10++) {
                  Direction b = var8[var10];
                  BlockPos a = c.offset(b);
                  if (!g.contains(a)) {
                     i.offer(a);
                  }
               }
            }
         }
      }

      return h;
   }

   private boolean fl(List<BlockPos> group) {
      Set<BlockPos> f = new HashSet<>(e);
      List<Block> g = (List<Block>)this.DF.get();

      for (BlockPos d : e) {
         Direction[] var6 = Direction.values();
         int var7 = var6.length;

         for (int var8 = (int)0L; var8 < var7; var8++) {
            Direction c = var6[var8];
            BlockPos a = d.offset(c);
            if (!f.contains(a)) {
               BlockState b = this.fs(a);
               if (!ft(b) && !g.contains(b.method_26204())) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private boolean fm(List<BlockPos> group) {
      List<Block> g = (List<Block>)this.DF.get();

      for (BlockPos a : f) {
         if (g.contains(this.fs(a).method_26204())) {
            return true;
         }
      }

      Set<BlockPos> h = new HashSet<>(f);

      for (BlockPos e : f) {
         for (Direction d : Direction.values()) {
            BlockPos b = e.offset(d);
            if (!h.contains(b)) {
               BlockState c = this.fs(b);
               if (!ft(c) && g.contains(c.method_26204())) {
                  return true;
               }
            }
         }
      }

      return (boolean)((int)0L);
   }

   private boolean fn(BlockState state) {
      boolean b = ((List)this.uK.get()).contains(a.method_26204());
      return (boolean)(this.mK.get() == BedrockPocketESP1.hs ? b : (b == 0 ? (int)1L : (int)0L));
   }

   private boolean fo(List<BlockPos> group) {
      List<Block> b = (List<Block>)this.uK.get();
      return this.mK.get() == BedrockPocketESP1.hs
         ? a.stream().allMatch(bx -> b.contains(this.fs(bx).method_26204()))
         : a.stream().noneMatch(bx -> b.contains(this.fs(bx).method_26204()));
   }

   private void fp(BlockPos pos) {
      this.mc.execute(() -> {
         if ((Boolean)this.Dl.get()) {
            String ax = this.mc.world != null ? this.mc.world.method_27983().getValue().toString() : "unknown";
            ChunkPos b = new ChunkPos(a);
            this.info(a.method_23854() + fv(ax) + b.x + b.z, new Object[(int)0L]);
         }

         this.mc.getToastManager().add(new BedrockPocketESP(Text.literal("BedrockPocketESP"), Text.literal(a.method_23854() + "")));
         if ((Boolean)this.Er.get()) {
            this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.BLOCK_SPAWNER_PLACE, 1.5F));
         }

         if ((Boolean)this.bb.get() && !this.Gf) {
            this.Gf = true;
            if (this.mc.player != null) {
               this.mc.player.networkHandler.getConnection().disconnect(Text.literal(a.method_23854() + ""));
            }
         }
      });
   }

   private void fq(Integer value) {
      if (this.isActive() && this.mc.world != null) {
         this.pu.clear();
         this.wW.clear();

         for (Chunk b : meteordevelopment.meteorclient.utils.Utils.chunks()) {
            if (b instanceof WorldChunk a) {
               this.fh(a);
            }
         }
      }
   }

   private List<Integer> fr() {
      String var1 = this.zT;
      int var2 = -1;
      switch (var1.hashCode()) {
         case -1526768685:
            if (var1.equals("minecraft:the_nether")) {
               var2 = (int)1L;
            }
            break;
         case 1104210353:
            if (var1.equals("minecraft:overworld")) {
               var2 = 0;
            }
      }
      return switch (var2) {
         case 0 -> fR;
         case 1 -> {
            List<Integer> a = new ArrayList<>();
            a.addAll(CN);
            a.addAll(DW);
            yield a;
         }
         default -> Collections.emptyList();
      };
   }

   private BlockState fs(BlockPos pos) {
      return this.mc.world == null ? Blocks.BEDROCK.getDefaultState() : this.mc.world.method_8320(a);
   }

   private static boolean ft(BlockState state) {
      return (boolean)(a.method_26204() == Blocks.BEDROCK ? (int)1L : (int)0L);
   }

   private boolean fu(int y) {
      return (boolean)((a < (int)-64L || a > (int)-60L) && (a < 0 || a > (int)4L) && (a < 123 || a > 127) ? (int)0L : (int)1L);
   }

   private static String fv(String dim) {
      String var1 = a;
      int var2 = (int)-1L;
      switch (var1.hashCode()) {
         case -1526768685:
            if (var1.equals("minecraft:the_nether")) {
               var2 = 1;
            }
            break;
         case 1104210353:
            if (var1.equals("minecraft:overworld")) {
               var2 = (int)0L;
            }
      }
      return switch (var2) {
         case 0 -> "Overworld";
         case 1 -> "Nether";
         default -> a;
      };
   }

   public String getInfoString() {
      return "" + this.pu.size() + this.wW.size();
   }

   static {
      fJ();
      List<Integer> d = new ArrayList<>();

      for (int a = (int)-64L; a <= (int)-60L; a++) {
         d.add(a);
      }

      fR = Collections.unmodifiableList(d);
      List<Integer> e = new ArrayList<>();

      for (int b = 0; b <= 4; b++) {
         e.add(b);
      }

      CN = Collections.unmodifiableList(e);
      List<Integer> f = new ArrayList<>();

      for (int c = (int)123L; c <= 127; c++) {
         f.add(c);
      }

      DW = Collections.unmodifiableList(f);
   }

   private static CallSite fE(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[]{"+", null};
      var10004[(int)1L] = "p";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static CallSite fF(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"Pocket at "};
   }

   private static CallSite fG(Lookup var0, String var1, MethodType var2, String var3) {
      return var0 + var1 + var2 + var3 + new Object[]{"BedrockPocketESP: Pocket found at "};
   }

   private static CallSite fH(Lookup var0, String var1, MethodType var2, String var3) {
      Object[] var10004 = new Object[(int)4L];
      var10004[(int)0L] = "§5[§dBedrockPocketESP§5] §cPocket found at §f";
      var10004[1] = " §7(";
      var10004[2] = ") §eChunk: ";
      var10004[3] = ", ";
      return var0 + var1 + var2 + var3 + var10004;
   }

   private static String fI(char[] var0, long var1, int var3) {
      int var4 = 1570448269 ^ var3;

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

   private static void fJ() {
      tY[(int)0L] = fI("\ue943뛄㲨펖\udedfᆗꨗ腩辿脳鱅舙䗊ᜯ輩\ud900\udee6\ufdd5쮲".toCharArray(), 60900L, -646542821);
      tY[(int)1L] = fI("巍ǈ癬焮銵禽₎ꀙ넮\uf5f5㨿㊗ꇩ鈲쿱뉪₄齷\u1ad6\ue9c9".toCharArray(), 39053L, 988708256);
      tY[(int)2L] = fI("뀧".toCharArray(), 35022L, 793671315);
      tY[3] = fI("䍔".toCharArray(), 45217L, (int)-1466395084L);
      tY[(int)4L] = fI("鲱貓".toCharArray(), 11857L, (int)304463297L);
      tY[(int)5L] = fI("䣞돆닽Ǽᗪ艇㘂깃㹺\uef02䓈ﱠ果뀂⡭퍤磗⫭둾\uf0e0᳄䜺\ue0ea㲊墾料Ⓒද㘑\uf71e䵴௺⨊ꆑ\uab1cꛌ肑\uf553羒喏羋䯋\uaaca瞘뒊".toCharArray(), 21225L, (int)514749317L);
      tY[6] = fI("棸\uf5ae垱렓".toCharArray(), 44712L, -282513052);
      tY[7] = fI("Ʃ荁ᵥ濪Ɪ嬝ⴋ蛑\ue1b3\udc25쵪".toCharArray(), 35302L, 1422448416);
      tY[8] = fI("除膾媮㙑ႋ㴮\u0ae4ষꎕ祸樁㿮鏸\ud938﹌俿䮤䦕샂间齷鬜憻毫伺싙钕\ue90e搒跙\ue2ff⌾ㆊ쉅".toCharArray(), 6533L, 341026422);
      tY[(int)9L] = fI("虋ꓕ\ue869\uf0f0풠\ue0b0\ud96dᯇ".toCharArray(), 71950L, (int)-1923146546L);
      tY[(int)10L] = fI("鎋⛔簢㪬ﱟ촽빠ꈈ㒪ᄽⰄ㈎築䩗\ud93b킭猘ꖅ撹彐矶鋐ં\uf204䲶".toCharArray(), 94518L, 1157892782);
      tY[(int)11L] = fI("\udddf䖊㯄య\uf4e5䰎森ﹾᬜ肻첄\uf644뛘춤館㠶\uea12\ueab6䃢琺\uf2fb\uda59謾\uf768壐\uee1c쐰Ϳ芍࠲丝杖懔苓論\ufdc9놛⍚【⨋鏆".toCharArray(), 4494L, (int)-1090412061L);
      tY[12] = fI("괲쭬즖켐䚎\uf060河㩒䞝\ue816ඣ肔\uf5ce".toCharArray(), 29963L, 353244974);
      tY[13] = fI("䒼ዀ犏\uf40c⤩\ued41隟漄畹ꛤ\uf2b5팅氻铼퉋".toCharArray(), 98867L, (int)-1641199517L);
      tY[(int)14L] = fI(
         "൷劢چ테ੳ\ue916㙛㍦㼹귈쪆䇷\ueff5ꧽ㜊ၦ謭뫼䫰\ue0d1鿰\uef92\ueeb5\ue82b\uf65a㦮䰳遺\udfb2ꄝഞ跿\udd9c\uf510䂍㩜ꂙ\udf8b狗彆嬋莏㽙\udac0芋燁퀊㒑".toCharArray(), 80043L, 159867610
      );
      tY[(int)15L] = fI("\uf857쾳崴ᗖ叭ᵑ챾㈩䂉".toCharArray(), 98409L, (int)1706195815L);
      tY[16] = fI(
         "浧颟ꕯ鯇鉉왙⥇岌꼙煣㥪㗨烥掄둾ޫטּ闥፷蔜ৡ㕵콮ꀐﰻ栶\ueb9b㦋첽뒾㭖Ṷꗁ뤓죝拖ൗ\uda8d뎌팓\uf157갞䐅ᛋ㞉浟频\uf551བྷ굓뽞猞͇髉༐쐗떿៕\ue99fṘ싖褑惗\uec4c쮉ቿ軞\uf809䎃\u2e75蚿箪ਬベ鈺뺤䎮\ue526鸻ꌻ셽ᆲ꼺咖萴ꃵ㬼ओ砷\u173e溕\ude5f睊撯㼑纱嬇兓\ue712ꜞઇ妙靀"
            .toCharArray(),
         43490L,
         -255669771
      );
      tY[(int)17L] = fI("ꗁፗ槇ﻁ꤃︪約䷛ꘘ畠綸륐㶀薲땝".toCharArray(), 64835L, (int)293149426L);
      tY[(int)18L] = fI("믎∧栎鵋뮻圭碳㾐ᗈ⾼䍫ｐ\u1718蠽㪻ۗ씱霓䌢捰⊝֖ଚⷫ뱾\ue6fc⫉請䰐".toCharArray(), 31307L, -2019778693);
      tY[19] = fI("ỵ難櫶䍠䜾⒭骩䈐斺볯선뚽용㝽ຩ줠ㄪ➙鵚\ue8bb쁎︒\udc5c䨴࢟垯\udda9깱".toCharArray(), 92665L, 658125086);
      tY[(int)20L] = fI("燦ⓝ䃘琐\uf4f7緖\uee66ཤ맇\u09d3蛈눶鋸먘劼鬊縚췟ꌻ睄㹔童붷ꄃ杻鐵蜟嵻滜㿕뉑蟳褏똈⁔".toCharArray(), 8751L, (int)-517404148L);
      tY[21] = fI("㉚Ṝ쳍\udeb3蘳濝".toCharArray(), 76621L, (int)-1130763256L);
      tY[(int)22L] = fI("ꔲ怛\uef22侾㔹ܜ\ue6e0Ὶ纤麩".toCharArray(), 19235L, -599041186);
      tY[23] = fI("\ue9e7泺艛疟ꃉ◰큪駃劂蠄葾ꑗ⻞塨퍏䕫챚ﰿ\uf3bd㰳銺飰圄\uea17ᷫ噺\ufadf淕⋲㿴侮\ueed8摝".toCharArray(), 61708L, 536956313);
      tY[24] = fI("堄ꏵ븆澂\u0086\ue136ᡑ㱪탂\ue15fṊ軜靄䋊˰㎯䈢\ue252폑৴䡱\ue5c3⥞䢹⺕嚈\ue251⢟圐".toCharArray(), 44347L, -113977780);
      tY[(int)25L] = fI("얃塤菎ᗱ \uee4c圜咒舊㛄菌\udec0飙茉痳\uf52a餇氅".toCharArray(), 15923L, (int)616449119L);
      tY[(int)26L] = fI("\uea18ꏸ‴ꎲ槼㻰\udaad쥼䮟⣉\uf236➸⌅㧅컚".toCharArray(), 49621L, 1382935933);
      tY[27] = fI("墦榼璐磉鲃䯟\ue89b瑮\uf8a6ⅾ苾".toCharArray(), 76787L, (int)1838808074L);
      tY[28] = fI("냒單旤䆫\u09c6ѧ作磺综ㄛ핑띈孖걽ꊾ변ﵓ뇰惗뚃࿎⡷赋ꯤ睼쵟䗺볝矓\uf0af\u0b7e쌗냁僑\uf6da摒⺂寝ቕ綟ᙉᣜ㎄㓊ˎ꘏ୌ뗞乊衔ᓁ꩙".toCharArray(), 23662L, 1168281741);
      tY[(int)29L] = fI("ﾴ䮛桌里\udd95אָ흱ࢆ\u1fd4㴝엚\uf779".toCharArray(), 56677L, -1884634490);
      tY[30] = fI("㘰锰툏᳷麙聟珪쯒ꍑ憝忾".toCharArray(), 74419L, -494240214);
      tY[31] = fI("뀒똿郘ຂ羽⸹癛ᄄꄤ嬌覴沛".toCharArray(), 20812L, -619882989);
      tY[32] = fI("ࠑ⊊⊡᩷徐篬莱ꌇ莞᪭\uf35f蜔췟鮤ﺊ瞋ླྀ㙕楛冘ꘝ瀖戴䤱".toCharArray(), 86579L, 858643431);
      tY[(int)33L] = fI("졑喼ᢨ\udd1e镑\ue418뇫䟏罖괈ඇ巽ሉ\uf5ff⮞뮰\ue337圕\uec90밷䄲膾好室▹ꪍ黱喿衟긲ᚐ쑬虉艅紟妕㒜哌\uf658ેጉ篟ꀟ㭚⁍\ued8e癎謏Ꝗ䦔鸝柒㣀ꇓ".toCharArray(), 77198L, (int)-1694443129L);
      tY[34] = fI("欓쯬\ue886稵㉁戕䙶ឈ\uf46e쏻⪯ᐃ祌⥊졯\ue09b匣ΐ".toCharArray(), 15351L, (int)-1666367481L);
      tY[(int)35L] = fI("\uf8f1閃寳ꄧ넚뉓ʉ猓䜂ய綣".toCharArray(), 56508L, (int)225579057L);
      tY[36] = fI("謢\ueb5a鏆\ue0a4Ⴟ쵘\udd04愃읓䘎韵ꝼ".toCharArray(), 49692L, (int)-686948895L);
      tY[(int)37L] = fI("ᄮ巩㸑뼄邗嘕ꃂᐎ梈\ue21d连梭䀓ꠍ覾갈⤳\uf51a≪隶ㆳ𥳐㘥篋㷔⛻䀲袾芟\ud834ᅲ\ue796\uf248君ꩂ亅〆䈃䳂ㄚ㑙䊗".toCharArray(), 69508L, -1992966722);
      tY[38] = fI("⽲䙝ￜ\ue75c\u0dd5⢲\uf7fb욮ᦟ္".toCharArray(), 60207L, -976046672);
      tY[39] = fI("퉓ሙ꽫ᮟ䇩p䩃仈딽䄮".toCharArray(), 22726L, (int)-1828015016L);
      tY[40] = fI("\ue343\ue96e摮錔埮ﮥ皠瞰矪벋磛빪츪唌﵆楪ꗖ鐑Ẋ쨘\udd37ᗾ讓賣\ue9cb\uf117".toCharArray(), 31391L, (int)1614606592L);
      tY[41] = fI("⁐↲嫋簗ᾉ⩯겫\ueb64䑥릳魠퍍".toCharArray(), 19915L, -1553201454);
      tY[42] = fI("断뚚匳⯯곡規".toCharArray(), 61447L, -1863574103);
      tY[43] = fI("햼做嵶\udba5廈薎\uea95뼿쇃쾚爡믪摋滈욝慿".toCharArray(), 4528L, -972910047);
      tY[(int)44L] = fI("풵쀣ב魡䬢⧺虀".toCharArray(), 43874L, -1393193996);
      tY[(int)45L] = fI("痪駕榷㷥贋퇒ዜ痋㋪".toCharArray(), 86195L, (int)1888760347L);
      tY[46] = fI("⼲\uf340怖≏햡騯".toCharArray(), 60521L, (int)890511820L);
      tY[47] = fI("䖰秾谱扰股殉죾\udf96⫌\uf14d".toCharArray(), 89958L, (int)990022888L);
   }
}
