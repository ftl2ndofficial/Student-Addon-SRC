package com.student.addon;

import meteordevelopment.meteorclient.events.meteor.KeyEvent;
import meteordevelopment.meteorclient.events.world.ChunkOcclusionEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.KeybindSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector3d;

/* JADX INFO: compiled from: StudentFreeCam.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:StudentFreeCam.class */
public class StudentFreeCam extends Module {
    private final SettingGroup xa;
    private final Setting<Double> wH;
    private final Setting<Keybind> Bz;
    public final Vector3d EO;
    public final Vector3d hE;
    public float eY;
    public float hT;
    public float yD;
    public float hh;
    private boolean lx;
    private boolean rk;
    private boolean FE;
    private boolean kw;
    private boolean wc;
    private boolean lp;
    private boolean sI;
    

    

    

    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    public StudentFreeCam() {
        super(StudentAddon_o.fQ, "Student-Free-Cam", qN[0]);
        this.xa = this.settings.getDefaultGroup();
        this.wH = this.xa.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("speed")).description("Toc do di chuyen camera")).defaultValue(1.0d).min(0.1d).sliderMax(5.0d).build());
        this.Bz = this.xa.add(((KeybindSetting.Builder) ((KeybindSetting.Builder) new KeybindSetting.Builder().name("control-player-key")).description("Hold to control player instead of camera")).build());
        this.EO = new Vector3d();
        this.hE = new Vector3d();
        this.sI = 0;
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [boolean, int] */
    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null) {
            return;
        }
        Vec3d a = this.mc.gameRenderer.getCamera().getCameraPos();
        this.EO.set(a.x, a.y, a.z);
        this.hE.set(this.EO);
        this.eY = this.mc.player.getYaw();
        this.hT = this.mc.player.getPitch();
        this.yD = this.eY;
        this.hh = this.hT;
        ua();
        this.sI = 0;
        if (this.mc.interactionManager != null) {
            this.mc.interactionManager.cancelBlockBreaking();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDeactivate() {
        ua();
        this.sI = 0;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    private void ua() {
        ?? r6 = 0;
        this.lp = r6;
        this.wc = r6;
        this.kw = r6;
        this.FE = r6;
        this.rk = r6;
        this.lx = r6;
    }

    public boolean ub() {
        return this.sI;
    }

    public void uc(double dx, double dy) {
        double c = (((Double) this.mc.options.getMouseSensitivity().getValue()).doubleValue() * 0.6d) + 0.2d;
        double d = c * c * c * 8.0d;
        this.eY += (float) (dx * d * 0.15d);
        this.hT += (float) (dy * d * 0.15d);
        this.hT = MathHelper.clamp(this.hT, -90.0f, 90.0f);
    }

    @EventHandler
    private void ud(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.hE.set(this.EO);
        this.yD = this.eY;
        this.hh = this.hT;
        if (this.sI) {
            return;
        }
        Vec3d b = Vec3d.fromPolar(0.0f, this.eY);
        Vec3d c = Vec3d.fromPolar(0.0f, this.eY + 90.0f);
        double d = ((Double) this.wH.get()).doubleValue() * (this.mc.options.sprintKey.isPressed() ? 2.0d : 1.0d) * 0.2d;
        double e = 0.0d;
        double f = 0.0d;
        double g = 0.0d;
        if (this.lx) {
            e = 0.0d + (b.x * d);
            g = 0.0d + (b.z * d);
        }
        if (this.rk) {
            e -= b.x * d;
            g -= b.z * d;
        }
        if (this.kw) {
            e += c.x * d;
            g += c.z * d;
        }
        if (this.FE) {
            e -= c.x * d;
            g -= c.z * d;
        }
        if (this.wc) {
            f = 0.0d + d;
        }
        if (this.lp) {
            f -= d;
        }
        this.EO.add(e, f, g);
    }

    @EventHandler
    private void ue(ChunkOcclusionEvent event) {
        event.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @EventHandler
    private void uf(KeyEvent event) {
        if (this.mc.currentScreen != null) {
            return;
        }
        boolean b = ((Keybind) this.Bz.get()).isPressed();
        if (b != this.sI) {
            this.sI = b;
            if (!this.sI) {
                ua();
            }
        }
        if (this.sI) {
            return;
        }
        boolean z = !event.action.toString().contains("Release") ? 1: 0;
        if (!this.mc.options.forwardKey.matchesKey(event.input)) {
            if (!this.mc.options.backKey.matchesKey(event.input)) {
                if (!this.mc.options.leftKey.matchesKey(event.input)) {
                    if (!this.mc.options.rightKey.matchesKey(event.input)) {
                        if (!this.mc.options.jumpKey.matchesKey(event.input)) {
                            if (this.mc.options.sneakKey.matchesKey(event.input)) {
                                this.lp = z;
                                event.cancel();
                                return;
                            }
                            return;
                        }
                        this.wc = z;
                        event.cancel();
                        return;
                    }
                    this.kw = z;
                    event.cancel();
                    return;
                }
                this.FE = z;
                event.cancel();
                return;
            }
            this.rk = z;
            event.cancel();
            return;
        }
        this.lx = z;
        event.cancel();
    }

    public double ug(float t) {
        return MathHelper.lerp(t, this.hE.x, this.EO.x);
    }

    public double uh(float t) {
        return MathHelper.lerp(t, this.hE.y, this.EO.y);
    }

    public double ui(float t) {
        return MathHelper.lerp(t, this.hE.z, this.EO.z);
    }

    public float uj(float t) {
        return MathHelper.lerpAngleDegrees(t, this.yD, this.eY);
    }

    public float uk(float t) {
        return MathHelper.lerp(t, this.hh, this.hT);
    }
}
