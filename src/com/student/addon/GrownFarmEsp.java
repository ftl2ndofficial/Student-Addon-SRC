package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.block.BeetrootsBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.sound.SoundEvents;
import net.minecraft.block.SweetBerryBushBlock;

/* JADX INFO: compiled from: GrownFarmEsp.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:GrownFarmEsp.class */
public class GrownFarmEsp extends Module {
    private final SettingGroup Ft;
    private final Setting<Boolean> fH;
    private final Setting<SettingColor> xk;
    private final Setting<Integer> cm;
    private final Setting<Boolean> ko;
    private final Setting<Boolean> yf;
    private final Setting<SettingColor> aw;
    private final Setting<ShapeMode> pH;
    private final Setting<Boolean> zh;
    private final Setting<SettingColor> uF;
    private final Setting<Boolean> lv;
    private final SettingGroup FP;
    private final Setting<Boolean> Ex;
    private final SettingGroup vJ;
    private final Setting<Boolean> AR;
    private final Setting<SettingColor> ou;
    private final Setting<Boolean> Ac;
    private final Setting<SettingColor> xq;
    private final Setting<Boolean> vY;
    private final Setting<SettingColor> j;
    private final Setting<Boolean> uB;
    private final Setting<SettingColor> AL;
    private final Setting<Integer> bV;
    private final SettingGroup Fm;
    private final Setting<Integer> az;
    private final Setting<Integer> Bs;
    private final SettingGroup vN;
    private final Setting<Boolean> tP;
    private final Setting<Integer> dS;
    private final Setting<Boolean> gT;
    private final Set<BlockPos> mm;
    private final Map<BlockPos, GrownFarmEsp_aQ> hf;
    private final Set<ChunkPos> AZ;
    private ExecutorService vp;
    private static CallSite nc(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[4];
        objArr[0] = "§c[§6Farm ESP§c] §6Chunk ";
        objArr[1] = ",";
        objArr[2] = ": §a";
        objArr[3] = " found";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite nd(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[4];
        objArr[0] = "Chunk ";
        objArr[1] = ",";
        objArr[2] = ": ";
        objArr[3] = " found";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v267, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v300, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v54, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v64, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v86, types: [boolean, int] */
    public GrownFarmEsp() {
        super(StudentAddon_o.fQ, "GrownFarm-Esp", "ESP fully grown farm.");
        this.Ft = this.settings.createGroup("General");
        this.fH = this.Ft.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chunk-overlay")).description("Highlight chunks with mature crops")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup = this.Ft;
        ColorSetting.Builder builderDefaultValue = ((ColorSetting.Builder) new ColorSetting.Builder().name("chunk-overlay-color")).defaultValue(new SettingColor(255, 215, 0, 40));
        Setting<Boolean> setting = this.fH;
        Objects.requireNonNull(setting);
        this.xk = settingGroup.add(((ColorSetting.Builder) builderDefaultValue.visible(setting::get)).build());
        SettingGroup settingGroup2 = this.Ft;
        IntSetting.Builder builderSliderRange = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("chunk-render-y")).defaultValue(Integer.valueOf(64))).min(-64).max(320).sliderRange(-64, 320);
        Setting<Boolean> setting2 = this.fH;
        Objects.requireNonNull(setting2);
        this.cm = settingGroup2.add(((IntSetting.Builder) builderSliderRange.visible(setting2::get)).build());
        this.ko = this.Ft.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-berry")).description("Scan sweet berry bushes")).defaultValue(Boolean.valueOf(1L))).build());
        this.yf = this.Ft.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("play-sound")).description("Play sound when mature crops found")).defaultValue(Boolean.valueOf(1L))).build());
        this.aw = this.Ft.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("berry-color")).description("Sweet berry bush box color")).defaultValue(new SettingColor(220, 20, 60, 100)).build());
        this.pH = this.Ft.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).description("Sweet berry bush box render mode")).defaultValue(ShapeMode.Both)).build());
        this.zh = this.Ft.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("tracers")).description("Draw tracers to sweet berry bushes")).defaultValue(Boolean.valueOf(0L))).build());
        SettingGroup settingGroup3 = this.Ft;
        ColorSetting.Builder builderDefaultValue2 = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("tracer-color")).description("Sweet berry bush tracer color")).defaultValue(new SettingColor(220, 20, 60, 200));
        Setting<Boolean> setting3 = this.zh;
        Objects.requireNonNull(setting3);
        this.uF = settingGroup3.add(((ColorSetting.Builder) builderDefaultValue2.visible(setting3::get)).build());
        this.lv = this.Ft.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chat-feedback")).description("Announce sweet berry bushes in chat")).defaultValue(Boolean.valueOf(1))).build());
        this.FP = this.settings.createGroup("Berry Ages");
        this.Ex = this.FP.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("age-3-only")).description("Only show fully grown berry bushes (age 3)")).defaultValue(Boolean.valueOf(1))).build());
        this.vJ = this.settings.createGroup("Farmland Crops");
        this.AR = this.vJ.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("wheat")).description("Show fully grown wheat (age 7)")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup4 = this.vJ;
        ColorSetting.Builder builderDefaultValue3 = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("wheat-color")).description("Wheat ESP color")).defaultValue(new SettingColor(255, 215, 0, 100));
        Setting<Boolean> setting4 = this.AR;
        Objects.requireNonNull(setting4);
        this.ou = settingGroup4.add(((ColorSetting.Builder) builderDefaultValue3.visible(setting4::get)).build());
        this.Ac = this.vJ.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("carrot")).description("Show fully grown carrots (age 7)")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup5 = this.vJ;
        ColorSetting.Builder builderDefaultValue4 = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("carrot-color")).description("Carrot ESP color")).defaultValue(new SettingColor(255, 140, 0, 100));
        Setting<Boolean> setting5 = this.Ac;
        Objects.requireNonNull(setting5);
        this.xq = settingGroup5.add(((ColorSetting.Builder) builderDefaultValue4.visible(setting5::get)).build());
        this.vY = this.vJ.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("potato")).description("Show fully grown potatoes (age 7)")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup6 = this.vJ;
        ColorSetting.Builder builderDefaultValue5 = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("potato-color")).description("Potato ESP color")).defaultValue(new SettingColor(210, 180, 140, 100));
        Setting<Boolean> setting6 = this.vY;
        Objects.requireNonNull(setting6);
        this.j = settingGroup6.add(((ColorSetting.Builder) builderDefaultValue5.visible(setting6::get)).build());
        this.uB = this.vJ.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("beetroot")).description("Show fully grown beetroot (age 3)")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup7 = this.vJ;
        ColorSetting.Builder builderDefaultValue6 = ((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("beetroot-color")).description("Beetroot ESP color")).defaultValue(new SettingColor(139, 0, 0, 100));
        Setting<Boolean> setting7 = this.uB;
        Objects.requireNonNull(setting7);
        this.AL = settingGroup7.add(((ColorSetting.Builder) builderDefaultValue6.visible(setting7::get)).build());
        this.bV = this.vJ.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("min-crops-per-chunk")).description("Minimum number of mature crops in a chunk to show ESP")).defaultValue(Integer.valueOf(5))).min(1).max(256).sliderRange(1, 64).build());
        this.Fm = this.settings.createGroup("Range");
        this.az = this.Fm.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("min-y")).description("Minimum Y level to scan")).defaultValue(Integer.valueOf(50))).min(-64).max(128).sliderRange(-64, 128).build());
        this.Bs = this.Fm.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("max-y")).description("Maximum Y level to scan")).defaultValue(Integer.valueOf(128))).min(-64).max(320).sliderRange(-64, 320).build());
        this.vN = this.settings.createGroup("Threading");
        this.tP = this.vN.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-threading")).description("Use multi-threading for chunk scanning")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup8 = this.vN;
        IntSetting.Builder builderSliderRange2 = ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("thread-pool-size")).description("Number of threads to use for scanning")).defaultValue(Integer.valueOf(2))).min(1).max(8).sliderRange(1, 8);
        Setting<Boolean> setting8 = this.tP;
        Objects.requireNonNull(setting8);
        this.dS = settingGroup8.add(((IntSetting.Builder) builderSliderRange2.visible(setting8::get)).build());
        SettingGroup settingGroup9 = this.vN;
        BoolSetting.Builder builder = (BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("limit-chat-spam")).description("Reduce chat spam when using threading")).defaultValue(Boolean.valueOf(1L));
        Setting<Boolean> setting9 = this.tP;
        Objects.requireNonNull(setting9);
        this.gT = settingGroup9.add(((BoolSetting.Builder) builder.visible(setting9::get)).build());
        this.mm = ConcurrentHashMap.newKeySet();
        this.hf = new ConcurrentHashMap();
        this.AZ = ConcurrentHashMap.newKeySet();
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null) {
            return;
        }
        if (((Boolean) this.tP.get()).booleanValue()) {
            this.vp = Executors.newFixedThreadPool(((Integer) this.dS.get()).intValue());
        }
        this.mm.clear();
        this.hf.clear();
        for (Chunk b : Utils.chunks()) {
            if (b instanceof WorldChunk) {
                WorldChunk a = (WorldChunk) b;
                if (((Boolean) this.tP.get()).booleanValue()) {
                    this.vp.submit(() -> {
                        mO(a);
                    });
                } else {
                    mO(a);
                }
            }
        }
    }

    public void onDeactivate() {
        this.AZ.clear();
        if (this.vp != null && !this.vp.isShutdown()) {
            this.vp.shutdown();
            this.vp = null;
        }
        this.mm.clear();
        this.hf.clear();
    }

    @EventHandler
    private void mM(ChunkDataEvent event) {
        if (((Boolean) this.tP.get()).booleanValue() && this.vp != null && !this.vp.isShutdown()) {
            this.vp.submit(() -> {
                mO(event.chunk());
            });
        } else {
            mO(event.chunk());
        }
    }

    @EventHandler
    private void mN(BlockUpdateEvent event) {
        BlockPos b = event.pos;
        BlockState c = event.newState;
        Runnable d = () -> {
            if (mP(c, b.getY())) {
                this.mm.add(b);
            } else {
                this.mm.remove(b);
            }
            GrownFarmEsp_aQ c2 = mQ(c, b.getY());
            if (c2 != null) {
                this.hf.put(b, c2);
            } else {
                this.hf.remove(b);
            }
        };
        if (((Boolean) this.tP.get()).booleanValue() && this.vp != null && !this.vp.isShutdown()) {
            this.vp.submit(d);
        } else {
            d.run();
        }
    }

    private void mO(WorldChunk chunk) {
        ChunkPos j = chunk.getPos();
        int k = j.getStartX();
        int l = j.getStartZ();
        int m = Math.max(chunk.getBottomY(), ((Integer) this.az.get()).intValue());
        int n = Math.min(chunk.getBottomY() + chunk.getHeight(), ((Integer) this.Bs.get()).intValue());
        Set<BlockPos> o = new HashSet<>();
        Map<BlockPos, GrownFarmEsp_aQ> p = new HashMap<>();
        for (int f = k; f < k + 16; f++) {
            for (int e = l; e < l + 16; e++) {
                for (int d = m; d < n; d++) {
                    BlockPos a = new BlockPos(f, d, e);
                    BlockState b = chunk.getBlockState(a);
                    if (mP(b, d)) {
                        o.add(a);
                    }
                    GrownFarmEsp_aQ c = mQ(b, d);
                    if (c != null) {
                        p.put(a, c);
                    }
                }
            }
        }
        this.mm.removeIf(pos -> {
            return (!new ChunkPos(pos).equals(j) || o.contains(pos)) ? 0: 1;
        });
        this.hf.keySet().removeIf(pos2 -> {
            return (!new ChunkPos(pos2).equals(j) || p.containsKey(pos2)) ? 0: 1;
        });
        int q = 0;
        for (BlockPos g : o) {
            if (this.mm.add(g)) {
                q++;
            }
        }
        int r = q;
        int s = 0;
        if (p.size() >= ((Integer) this.TrapBuild.get()).intValue()) {
            for (Map.Entry<BlockPos, GrownFarmEsp_aQ> h : p.entrySet()) {
                if (this.hf.put(h.getKey(), h.getValue()) == null) {
                    s++;
                }
            }
        } else {
            this.hf.keySet().removeIf(pos3 -> {
                return new ChunkPos(pos3).equals(j);
            });
        }
        int t = s;
        if (t > 0 || r > 0) {
            this.AZ.add(j);
            this.mc.execute(() -> {
                if (((Boolean) this.lv.get()).booleanValue()) {
                    info((String) nc(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(j.x, j.z, t + r) /* invoke-custom */, new Object[0]);
                }
                if (((Boolean) this.yf.get()).booleanValue()) {
                    this.mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.BLOCK_CROP_BREAK, 1.0f));
                }
                this.mc.getToastManager().add(new GrownFarmEsp_aR(Text.literal("Farm ESP"), Text.literal((String) nd(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE), "\u0002\u0001\u0002\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(j.x, j.z, t + r) /* invoke-custom */)));
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    private boolean mP(BlockState state, int y) {
        return !((Boolean) this.ko.get()).booleanValue() ? 0: (y < ((Integer) this.az.get()).intValue() || y > ((Integer) this.Bs.get()).intValue()) ? 0: !state.isOf(Blocks.SWEET_BERRY_BUSH) ? 0: ((Integer) state.get(SweetBerryBushBlock.AGE)).intValue() == 3? 1: 0;
    }

    private GrownFarmEsp_aQ mQ(BlockState state, int y) {
        if (y < ((Integer) this.az.get()).intValue() || y > ((Integer) this.Bs.get()).intValue()) {
            return null;
        }
        if (((Boolean) this.AR.get()).booleanValue() && state.isOf(Blocks.WHEAT) && ((Integer) state.get(CropBlock.AGE)).intValue() == 7) {
            return GrownFarmEsp_aQ.jf;
        }
        if (((Boolean) this.Ac.get()).booleanValue() && state.isOf(Blocks.CARROTS) && ((Integer) state.get(CropBlock.AGE)).intValue() == 7) {
            return GrownFarmEsp_aQ.ru;
        }
        if (((Boolean) this.vY.get()).booleanValue() && state.isOf(Blocks.POTATOES) && ((Integer) state.get(CropBlock.AGE)).intValue() == 7L) {
            return GrownFarmEsp_aQ.jg;
        }
        if (((Boolean) this.uB.get()).booleanValue() && state.isOf(Blocks.BEETROOTS) && ((Integer) state.get(BeetrootsBlock.AGE)).intValue() == 3) {
            return GrownFarmEsp_aQ.lQ;
        }
        return null;
    }

    private int mR(BlockState state) {
        return state.isOf(Blocks.SWEET_BERRY_BUSH) ? ((Integer) state.get(SweetBerryBushBlock.AGE)).intValue() : -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.lang.MatchException */
    @EventHandler
    private void mS(Render3DEvent event) throws MatchException {
        Color color;
        if (this.mc.player == null) {
            return;
        }
        Vec3d n = this.mc.player.getLerpedPos(event.tickDelta);
        int o = ((Integer) this.mc.options.getViewDistance().getValue()).intValue() * 16;
        for (BlockPos e : this.mm) {
            if (mU(n, e, o)) {
                BlockState a = this.mc.world.getBlockState(e);
                int b = mR(a);
                Color c = new Color((Color) this.aw.get());
                Color d = new Color((Color) this.aw.get());
                switch (b) {
                    case 0:
                        c = new Color(c.r / 4, c.g / 4L, c.b / 4L, c.a);
                        d = new Color(d.r / 4L, d.g / 4L, d.b / 4L, d.a);
                        break;
                    case 1:
                        c = new Color(c.r / 2, c.g / 2L, c.b / 2L, c.a);
                        d = new Color(d.r / 2L, d.g / 2, d.b / 2, d.a);
                        break;
                    case 3:
                        c = new Color(Math.min(255, (int) (((double) c.r) * 1.2d)), Math.min(255, (int) (((double) c.g) * 1.2d)), Math.min(255, (int) (((double) c.b) * 1.2d)), c.a);
                        d = new Color(Math.min(255, (int) (((double) d.r) * 1.2d)), Math.min(255, (int) (((double) d.g) * 1.2d)), Math.min(255, (int) (((double) d.b) * 1.2d)), d.a);
                        break;
                }
                event.renderer.box(e, c, d, (ShapeMode) this.pH.get(), 0);
                mT(event, n, e, new Color((Color) this.uF.get()));
            }
        }
        for (Map.Entry<BlockPos, GrownFarmEsp_aQ> i : this.hf.entrySet()) {
            BlockPos f = i.getKey();
            if (mU(n, f, o)) {
                switch (i.getValue().ordinal()) {
                    case 0:
                        color = new Color((Color) this.ou.get());
                        break;
                    case 1:
                        color = new Color((Color) this.xq.get());
                        break;
                    case 2:
                        color = new Color((Color) this.j.get());
                        break;
                    case 3:
                        color = new Color((Color) this.AL.get());
                        break;
                    default:
                        throw new MatchException((String) null, (Throwable) null);
                }
                Color g = color;
                Color h = new Color(g.r, g.g, g.b, 255);
                event.renderer.box(f, g, h, (ShapeMode) this.pH.get(), 0);
                mT(event, n, f, g);
            }
        }
        if (((Boolean) this.fH.get()).booleanValue()) {
            Color l = new Color((Color) this.xk.get());
            for (ChunkPos k : this.AZ) {
                double j = ((Integer) this.cm.get()).intValue();
                event.renderer.box(new Box(k.getStartX(), j, k.getStartZ(), k.getEndX() + 1L, j + 0.3d, k.getEndZ() + 1L), l, l, ShapeMode.Both, 0);
            }
        }
    }

    private void mT(Render3DEvent event, Vec3d playerPos, BlockPos pos, Color color) {
        Vec3d h;
        if (((Boolean) this.zh.get()).booleanValue()) {
            Vec3d g = Vec3d.ofCenter(pos);
            if (this.mc.options.getPerspective().isFirstPerson()) {
                Vec3d a = this.mc.player.getRotationVector();
                h = new Vec3d(playerPos.x + (a.field_0.5d), playerPos.y + ((double) this.mc.player.getEyeHeight(this.mc.player.getPose())) + (a.field_0.5d), playerPos.z + (a.field_0.5d));
            } else {
                h = new Vec3d(playerPos.x, playerPos.y + ((double) this.mc.player.getEyeHeight(this.mc.player.getPose())), playerPos.z);
            }
            event.renderer.line(h.x, h.y, h.z, g.x, g.y, g.z, color);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean mU(Vec3d playerPos, BlockPos blockPos, int renderDistance) {
        double d = (playerPos.x - ((double) blockPos.getX())) - 0.5d;
        double e = (playerPos.z - ((double) blockPos.getZ())) - 0.5d;
        return Math.sqrt((d * d) + (e * e)) <= ((double) renderDistance) ? 1: 0;
    }
}
