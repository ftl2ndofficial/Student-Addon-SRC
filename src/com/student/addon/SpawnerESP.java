package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.renderer.Renderer2D;
import meteordevelopment.meteorclient.renderer.text.TextRenderer;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import meteordevelopment.meteorclient.utils.render.NametagUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.world.ClientWorld;
import org.joml.Vector3d;

/* JADX INFO: compiled from: SpawnerESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerESP.class */
public class SpawnerESP extends Module {
    private final SettingGroup kl;
    private final Setting<SpawnerESP_bA> iN;
    private final Setting<SettingColor> in;
    private final Setting<SettingColor> Bu;
    private final Setting<SettingColor> vl;
    private final Setting<Double> jP;
    private final Vector3d nr;
    private final Color iL;
    private final Color lO;
    private static CallSite sl(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[2];
        objArr[0] = "[";
        objArr[1] = "]";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    public SpawnerESP() {
        super(StudentAddon_o.fQ, "SpawnerESP", "Displays mob type labels above nearby spawners.");
        this.kl = this.settings.getDefaultGroup();
        this.iN = this.kl.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("filter-mode")).description("Which spawners to display.")).defaultValue(SpawnerESP_bA.tO)).build());
        this.in = this.kl.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("natural-pill-color")).description("Pill color for natural spawners.")).defaultValue(new SettingColor(20, 80, 20, 200)).build());
        this.Bu = this.kl.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("smp-pill-color")).description("Pill color for SMP spawners.")).defaultValue(new SettingColor(80, 20, 20, 200)).build());
        this.vl = this.kl.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("text-color")).description("Text color of the mob label.")).defaultValue(new SettingColor(255, 255, 255, 255)).build());
        this.jP = this.kl.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("label-scale")).description("Scale of the world label.")).defaultValue(0.75d).min(0.5d).sliderMax(2.5d).build());
        this.nr = new Vector3d();
        this.iL = new Color(0, 0, 0, 0);
        this.lO = new Color(255, 255, 255, 255);
    }

    public void onDeactivate() {
        SpawnerESP_bC.se(List.of());
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v12, types: [int, short] */
    /* JADX WARN: Type inference failed for: r2v20, types: [int, short] */
    private boolean sg(NbtCompound class_2487Var) {
        return (class_2487Var.getShort("MinSpawnDelay", 0== true ? (short) 1 : (short) 0) == (32767) && class_2487Var.getShort("MaxSpawnDelay", 0) == (32767) && class_2487Var.getShort("MaxNearbyEntities", 0) == 0) ? 1: 0;
    }

    @EventHandler
    private void sh(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (!Utils.canUpdate() || this.mc.world == null || this.mc.player == null) {
            return;
        }
        BlockPos e = this.mc.player.getBlockPos();
        ClientWorld class_638Var = this.mc.world;
        List<SpawnerESP_bB> g = new ArrayList<>();
        SpawnerESP_bA h = (SpawnerESP_bA) this.iN.get();
        int i = (e.getX() - 512) >> 4L;
        int j = (e.getX() + 512L) >> 4;
        int k = (e.getZ() - 512L) >> 4;
        int l = (e.getZ() + 512) >> 4L;
        for (int c = i; c <= j; c++) {
            for (int b = k; b <= l; b++) {
                if (class_638Var.isChunkLoaded(c, b)) {
                    WorldChunk a = class_638Var.getChunk(c, b);
                    a.getBlockEntities().values().forEach(be -> {
                        if (be instanceof MobSpawnerBlockEntity) {
                            MobSpawnerBlockEntity f = (MobSpawnerBlockEntity) be;
                            NbtCompound g2 = f.toInitialChunkDataNbt(class_638Var.getRegistryManager());
                            boolean h2 = sg(g2);
                            if (h == SpawnerESP_bA.e && h2) {
                                return;
                            }
                            if (h != SpawnerESP_bA.Dz || h2) {
                                BlockPos i2 = f.getPos();
                                double j2 = PlayerUtils.squaredDistanceTo(((double) i2.getX()) + 0.5d, ((double) i2.getY()) + 0.5d, ((double) i2.getZ()) + 0.5d);
                                Entity k2 = f.getLogic().getRenderedEntity(class_638Var, i2);
                                EntityType<?> l2 = k2 != null ? k2.getType() : null;
                                String m = k2 != null ? k2.getType().getName().getString() : "Unknown";
                                String n = (h2 ? "[SMP] " : "[Natural] ") + m;
                                g.add(new SpawnerESP_bB(i2, n, Math.sqrt(j2), l2, h2));
                            }
                        }
                    });
                }
            }
        }
        g.sort((a2, b2) -> {
            return Double.compare(a2.sa(), b2.sa());
        });
        SpawnerESP_bC.se(g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    @EventHandler
    private void si(Render2DEvent event) {
        if (!Utils.canUpdate() || this.mc.world == null) {
            return;
        }
        TextRenderer q = TextRenderer.get();
        double r = ((Double) this.jP.get()).doubleValue() - 0.2d;
        DrawContext s = event.drawContext;
        SettingColor t = (SettingColor) this.vl.get();
        this.lO.set(t.r, t.g, t.b, t.a);
        for (SpawnerESP_bB o : SpawnerESP_bC.sd()) {
            BlockPos a = o.rY();
            double b = ((double) a.getX()) + 0.5d;
            double c = ((double) a.getY()) - 0.58d;
            double d = ((double) a.getZ()) + 0.5d;
            this.nr.set(b, c, d);
            if (NametagUtils.to2D(this.nr, r)) {
                NametagUtils.begin(this.nr, s);
                SettingColor e = (SettingColor) (o.sc() ? this.Bu.get() : this.in.get());
                this.iL.set(e.r, e.g, e.b, e.a);
                String f = (String) sl(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001\u0002").dynamicInvoker().invoke(o.rZ()) /* invoke-custom */;
                q.begin(1.75d);
                double g = q.getWidth(f, 1);
                double h = q.getHeight(1);
                double k = g + (8.0d * 2.0d);
                double l = h + (5.0d * 2.0d);
                double m = (-k) / 2.0d;
                double n = (-l) / 2.0d;
                Renderer2D.COLOR.begin();
                SpawnerESP_bD.sf(Renderer2D.COLOR, m, n, k, l, this.iL);
                Renderer2D.COLOR.render();
                q.render(f, (-g) / 2.0d, (-h) / 2.0d, this.lO, 1);
                q.end();
                NametagUtils.end(s);
            }
        }
    }

    public String getInfoString() {
        return String.valueOf(SpawnerESP_bC.sd().size());
    }
}
