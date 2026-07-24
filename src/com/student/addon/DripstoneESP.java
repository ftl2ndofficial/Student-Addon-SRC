package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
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
import meteordevelopment.meteorclient.utils.render.MeteorToast;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Items;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.Properties;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

/* JADX INFO: compiled from: DripstoneESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:DripstoneESP.class */
public class DripstoneESP extends Module {
    private final SettingGroup ma;
    private final SettingGroup je;
    private final SettingGroup bp;
    private final SettingGroup EP;
    private final Setting<SettingColor> ia;
    private final Setting<ShapeMode> Dv;
    private final Setting<Boolean> Ef;
    private final Setting<SettingColor> hx;
    private final Setting<Integer> rT;
    private final Setting<SettingColor> Bb;
    private final Setting<ShapeMode> Ah;
    private final Setting<Boolean> iA;
    private final Setting<SettingColor> ez;
    private final Setting<Integer> Df;
    private final Setting<Boolean> va;
    private final Setting<DripstoneESP_ay> hn;
    private final Setting<Integer> rC;
    private final Setting<Boolean> Cd;
    private final Setting<Integer> vk;
    private final Set<BlockPos> tJ;
    private final Set<BlockPos> Gq;
    private ExecutorService gZ;
    private static CallSite kB(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = " (";
        objArr[1] = ")";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v133, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v71, types: [boolean, int] */
    public DripstoneESP() {
        super(StudentAddon_o.fQ, "DripstoneESP", "ESP for long dripstones with tracers and threading.");
        this.ma = this.settings.createGroup("Stalactite ESP");
        this.je = this.settings.createGroup("Stalagmite ESP");
        this.bp = this.settings.createGroup("Threading");
        this.EP = this.settings.createGroup("Notifications");
        this.ia = this.ma.add(((ColorSetting.Builder) new ColorSetting.Builder().name("esp-color")).defaultValue(new SettingColor(128, 128, 128, 100)).build());
        this.Dv = this.ma.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).defaultValue(ShapeMode.Both)).build());
        this.Ef = this.ma.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("tracers")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup = this.ma;
        ColorSetting.Builder builderDefaultValue = ((ColorSetting.Builder) new ColorSetting.Builder().name("tracer-color")).defaultValue(new SettingColor(128, 128, 128, 200));
        Setting<Boolean> setting = this.Ef;
        Objects.requireNonNull(setting);
        this.hx = settingGroup.add(((ColorSetting.Builder) builderDefaultValue.visible(setting::get)).build());
        this.rT = this.ma.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("min-length")).defaultValue(Integer.valueOf(4))).min(4).max(16).build());
        this.Bb = this.je.add(((ColorSetting.Builder) new ColorSetting.Builder().name("esp-color")).defaultValue(new SettingColor(160, 160, 160, 100)).build());
        this.Ah = this.je.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).defaultValue(ShapeMode.Both)).build());
        this.iA = this.je.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("tracers")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup2 = this.je;
        ColorSetting.Builder builderDefaultValue2 = ((ColorSetting.Builder) new ColorSetting.Builder().name("tracer-color")).defaultValue(new SettingColor(160, 160, 160, 200));
        Setting<Boolean> setting2 = this.iA;
        Objects.requireNonNull(setting2);
        this.ez = settingGroup2.add(((ColorSetting.Builder) builderDefaultValue2.visible(setting2::get)).build());
        this.Df = this.je.add(((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("min-length")).defaultValue(Integer.valueOf(8))).min(4).max(16).build());
        this.va = this.EP.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("notifications")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup3 = this.EP;
        EnumSetting.Builder builder = (EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("notification-mode")).defaultValue(DripstoneESP_ay.fp);
        Setting<Boolean> setting3 = this.va;
        Objects.requireNonNull(setting3);
        this.hn = settingGroup3.add(((EnumSetting.Builder) builder.visible(setting3::get)).build());
        SettingGroup settingGroup4 = this.EP;
        IntSetting.Builder builderMax = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("notification-length")).defaultValue(Integer.valueOf(8))).min(4).max(20);
        Setting<Boolean> setting4 = this.va;
        Objects.requireNonNull(setting4);
        this.rC = settingGroup4.add(((IntSetting.Builder) builderMax.visible(setting4::get)).build());
        this.Cd = this.bp.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enable-threading")).defaultValue(Boolean.valueOf(1L))).build());
        SettingGroup settingGroup5 = this.bp;
        IntSetting.Builder builderMax2 = ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("thread-pool-size")).defaultValue(Integer.valueOf(2))).min(1).max(8);
        Setting<Boolean> setting5 = this.Cd;
        Objects.requireNonNull(setting5);
        this.vk = settingGroup5.add(((IntSetting.Builder) builderMax2.visible(setting5::get)).build());
        this.tJ = ConcurrentHashMap.newKeySet();
        this.Gq = ConcurrentHashMap.newKeySet();
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (((Boolean) this.Cd.get()).booleanValue()) {
            this.gZ = Executors.newFixedThreadPool(((Integer) this.vk.get()).intValue());
        }
        this.tJ.clear();
        this.Gq.clear();
        for (Chunk b : Utils.chunks()) {
            if (b instanceof WorldChunk) {
                WorldChunk a = (WorldChunk) b;
                if (((Boolean) this.Cd.get()).booleanValue()) {
                    this.gZ.submit(() -> {
                        ks(a);
                    });
                } else {
                    ks(a);
                }
            }
        }
    }

    public void onDeactivate() {
        if (this.gZ != null) {
            this.gZ.shutdown();
            this.gZ = null;
        }
        this.tJ.clear();
        this.Gq.clear();
    }

    @EventHandler
    private void kp(ChunkDataEvent event) {
        if (!((Boolean) this.Cd.get()).booleanValue() || this.gZ == null) {
            ks(event.chunk());
        } else {
            this.gZ.submit(() -> {
                ks(event.chunk());
            });
        }
    }

    @EventHandler
    private void kq(BlockUpdateEvent event) {
        Runnable b = () -> {
            DripstoneESP_aA b2;
            DripstoneESP_az a;
            if (event.newState.isOf(Blocks.POINTED_DRIPSTONE)) {
                for (int g = -2; g <= 2L; g++) {
                    for (int f = -2; f <= 2L; f++) {
                        for (int e = -16; e <= 16L; e++) {
                            BlockPos c = event.pos.add(g, e, f);
                            BlockState d = this.mc.world.getBlockState(c);
                            if (kt(d) && (a = kv(c)) != null && a.mk >= ((Integer) this.rT.get()).intValue() && this.tJ.add(a.CX)) {
                                kx("Stalactite", c, a.mk);
                            }
                            if (ku(d) && (b2 = kw(c)) != null && b2.gX >= ((Integer) this.Df.get()).intValue() && this.Gq.add(b2.xV)) {
                                kx("Stalagmite", c, b2.gX);
                            }
                        }
                    }
                }
            }
        };
        if (!((Boolean) this.Cd.get()).booleanValue() || this.gZ == null) {
            b.run();
        } else {
            this.gZ.submit(b);
        }
    }

    @EventHandler
    private void kr(Render3DEvent event) {
        for (BlockPos c : this.tJ) {
            double a = this.mc.player.getEyePos().squaredDistanceTo(((double) c.getX()) + 0.5d, ((double) c.getY()) + 0.5d, ((double) c.getZ()) + 0.5d);
            if (a <= 10000.0d) {
                Color b = new Color((Color) this.ia.get());
                event.renderer.box(c, b, b, (ShapeMode) this.Dv.get(), 0);
                if (((Boolean) this.Ef.get()).booleanValue()) {
                    event.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, ((double) c.getX()) + 0.5d, ((double) c.getY()) + 0.5d, ((double) c.getZ()) + 0.5d, (Color) this.hx.get());
                }
            }
        }
        for (BlockPos f : this.Gq) {
            double d = this.mc.player.getEyePos().squaredDistanceTo(((double) f.getX()) + 0.5d, ((double) f.getY()) + 0.5d, ((double) f.getZ()) + 0.5d);
            if (d <= 10000.0d) {
                Color e = new Color((Color) this.Bb.get());
                event.renderer.box(f, e, e, (ShapeMode) this.Ah.get(), 0);
                if (((Boolean) this.iA.get()).booleanValue()) {
                    event.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, ((double) f.getX()) + 0.5d, ((double) f.getY()) + 0.5d, ((double) f.getZ()) + 0.5d, (Color) this.ez.get());
                }
            }
        }
    }

    private void ks(WorldChunk chunk) {
        DripstoneESP_aA b;
        int i = chunk.getPos().getStartX();
        int j = chunk.getPos().getStartZ();
        int k = chunk.getBottomY();
        int l = k + chunk.getHeight();
        for (int g = i; g < i + 16; g++) {
            for (int f = j; f < j + 16; f++) {
                for (int e = k; e < l; e++) {
                    BlockPos c = new BlockPos(g, e, f);
                    BlockState d = chunk.getBlockState(c);
                    if (kt(d)) {
                        DripstoneESP_az a = kv(c);
                        if (a != null && a.mk >= ((Integer) this.rT.get()).intValue()) {
                            this.tJ.add(a.CX);
                        }
                    } else if (ku(d) && (b = kw(c)) != null && b.gX >= ((Integer) this.Df.get()).intValue()) {
                        this.Gq.add(b.xV);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean, int] */
    private boolean kt(BlockState state) {
        return (state.isOf(Blocks.POINTED_DRIPSTONE) && state.contains(Properties.VERTICAL_DIRECTION) && state.get(Properties.VERTICAL_DIRECTION) == Direction.DOWN) ? 1: 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    private boolean ku(BlockState state) {
        return (state.isOf(Blocks.POINTED_DRIPSTONE) && state.contains(Properties.VERTICAL_DIRECTION) && state.get(Properties.VERTICAL_DIRECTION) == Direction.UP) ? 1: 0;
    }

    private DripstoneESP_az kv(BlockPos tipPos) {
        if (this.mc.world == null) {
            return null;
        }
        int b = 0;
        BlockPos d = tipPos;
        for (BlockPos c = tipPos; c.getY() >= this.mc.world.getBottomY() && kt(this.mc.world.getBlockState(c)); c = c.down()) {
            b++;
            d = c;
        }
        if (b > 0) {
            return new DripstoneESP_az(b, d);
        }
        return null;
    }

    private DripstoneESP_aA kw(BlockPos tipPos) {
        if (this.mc.world == null) {
            return null;
        }
        int b = 0;
        BlockPos d = tipPos;
        for (BlockPos c = tipPos; c.getY() < (320) && ku(this.mc.world.getBlockState(c)); c = c.up()) {
            b++;
            d = c;
        }
        if (b > 0) {
            return new DripstoneESP_aA(b, d);
        }
        return null;
    }

    private void kx(String type, BlockPos pos, int length) {
        if (!((Boolean) this.va.get()).booleanValue() || length < ((Integer) this.rC.get()).intValue()) {
            return;
        }
        String str = "%s found at [%d, %d, %d] (len: %d)";
        Object[] objArr = new Object[5];
        objArr[0] = type;
        objArr[1] = Integer.valueOf(pos.getX());
        objArr[2] = Integer.valueOf(pos.getY());
        objArr[3] = Integer.valueOf(pos.getZ());
        objArr[4] = Integer.valueOf(length);
        String d = String.format(str, objArr);
        String e = (String) kB(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class, Integer.TYPE), "\u0001\u0002\u0001\u0002").dynamicInvoker().invoke(type, length) /* invoke-custom */;
        if (this.hn.get() == DripstoneESP_ay.AX || this.hn.get() == DripstoneESP_ay.fp) {
            String str2 = "(highlight)%s";
            Object[] objArr2 = new Object[1];
            objArr2[0] = d;
            info(str2, objArr2);
        }
        if (this.hn.get() == DripstoneESP_ay.mr || this.hn.get() == DripstoneESP_ay.fp) {
            this.mc.getToastManager().add(new MeteorToast.Builder("DripstoneESP").text(e).icon(Items.POINTED_DRIPSTONE).build());
        }
    }
}
