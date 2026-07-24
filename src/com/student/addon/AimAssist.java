package com.student.addon;

import java.util.Objects;
import java.util.Random;
import java.util.Set;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.entity.EntityUtils;
import meteordevelopment.meteorclient.utils.entity.SortPriority;
import meteordevelopment.meteorclient.utils.entity.Target;
import meteordevelopment.meteorclient.utils.entity.TargetUtils;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.MathHelper;

/* JADX INFO: renamed from: v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AimAssist.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:v.class */
public class AimAssist extends Module {
    private final SettingGroup DP;
    private final SettingGroup k;
    private final SettingGroup fI;
    private final Setting<Set<EntityType<?>>> gv;
    private final Setting<Double> oh;
    private final Setting<Double> oT;
    private final Setting<Boolean> u;
    private final Setting<SortPriority> rA;
    private final Setting<Boolean> pp;
    private final Setting<Target> qP;
    private final Setting<Boolean> wD;
    private final Setting<Double> yO;
    private final Setting<Boolean> uk;
    private final Setting<Double> mb;
    private final Setting<Double> oN;
    private final Random rW;
    private Entity Fx;
    public float nD;
    public float pM;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v52, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v64, types: [boolean, int] */
    public AimAssist() {
        super(StudentAddon_o.xS, "aim-assist", "Automatically aims at entities.");
        this.DP = this.settings.getDefaultGroup();
        this.k = this.settings.createGroup("Aim Speed");
        this.fI = this.settings.createGroup("Grim Bypass");
        this.gv = this.DP.add(((EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) new EntityTypeListSetting.Builder().name("entities")).description("Entities to aim at.")).defaultValue(Set.of(EntityType.PLAYER))).build());
        this.oh = this.DP.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("range")).defaultValue(5.0d).min(0.0d).sliderRange(0.0d, 10.0d).build());
        this.oT = this.DP.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("fov")).defaultValue(360.0d).min(0.0d).max(360.0d).sliderRange(0.0d, 360.0d).build());
        this.u = this.DP.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("ignore-walls")).defaultValue(Boolean.valueOf(0))).build());
        this.rA = this.DP.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("priority")).defaultValue(SortPriority.LowestHealth)).build());
        this.pp = this.DP.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("lock-target")).description("Keep target until dead or out of range.")).defaultValue(Boolean.valueOf(1L))).build());
        this.qP = this.DP.add(((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("aim-target")).defaultValue(Target.Body)).build());
        this.wD = this.k.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("instant-look")).defaultValue(Boolean.valueOf(0L))).build());
        this.yO = this.k.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("speed")).defaultValue(5.0d).min(0.0d).sliderRange(0.0d, 20.0d).visible(() -> {
            return !((Boolean) this.wD.get()).booleanValue() ? 1: 0;
        })).build());
        this.uk = this.fI.add(((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("randomize-rotation")).defaultValue(Boolean.valueOf(1))).build());
        SettingGroup settingGroup = this.fI;
        DoubleSetting.Builder builderSliderRange = ((DoubleSetting.Builder) new DoubleSetting.Builder().name("random-noise")).defaultValue(0.5d).min(0.0d).max(3.0d).sliderRange(0.0d, 3.0d);
        Setting<Boolean> setting = this.uk;
        Objects.requireNonNull(setting);
        this.mb = settingGroup.add(((DoubleSetting.Builder) builderSliderRange.visible(setting::get)).build());
        this.oN = this.fI.add(((DoubleSetting.Builder) new DoubleSetting.Builder().name("max-rotation-delta")).defaultValue(2.5d).min(0.5d).max(10.0d).sliderRange(0.5d, 10.0d).build());
        this.rW = new Random();
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        this.Fx = null;
        if (this.mc.player == null) {
            return;
        }
        this.nD = this.mc.player.getYaw();
        this.pM = this.mc.player.getPitch();
    }

    public void onDeactivate() {
        this.Fx = null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    public boolean aY() {
        return this.Fx != null ? 1: 0;
    }

    @EventHandler
    private void aZ(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        if (!((Boolean) this.pp.get()).booleanValue() || this.Fx == null || !this.Fx.isAlive() || !PlayerUtils.isWithin(this.Fx, ((Double) this.oh.get()).doubleValue()) || (!((Boolean) this.u.get()).booleanValue() && !PlayerUtils.canSeeEntity(this.Fx))) {
            this.Fx = TargetUtils.get(entity -> {
                return !entity.isAlive() ? 0: !PlayerUtils.isWithin(entity, ((Double) this.oh.get()).doubleValue()) ? 0: (((Boolean) this.u.get()).booleanValue() || PlayerUtils.canSeeEntity(entity)) ? (entity == this.mc.player || !((Set) this.gv.get()).contains(entity.getType())) ? 0: (!(entity instanceof PlayerEntity) || Friends.get().shouldAttack((PlayerEntity) entity)) ? be(entity, ((Double) this.oT.get()).doubleValue()) : 0: 0;
            }, (SortPriority) this.rA.get());
        }
        if (this.Fx == null) {
            return;
        }
        float f = bb(this.Fx);
        float g = bc(this.Fx);
        if (((Boolean) this.uk.get()).booleanValue()) {
            f = (float) (((double) f) + (((double) (this.rW.nextFloat() - 0.5f)) * ((Double) this.mb.get()).doubleValue() * 2.0d));
            g = (float) (((double) g) + (((double) (this.rW.nextFloat() - 0.5f)) * ((Double) this.mb.get()).doubleValue() * 2.0d));
        }
        if (((Boolean) this.wD.get()).booleanValue()) {
            this.nD = f;
            this.pM = g;
            return;
        }
        float a = MathHelper.wrapDegrees(f - this.nD);
        float b = MathHelper.wrapDegrees(g - this.pM);
        float c = (float) Math.min(Math.abs(a), ((Double) this.oN.get()).doubleValue());
        float d = (float) Math.min(Math.abs(b), ((Double) this.oN.get()).doubleValue());
        this.nD += Math.copySign(c, a);
        this.pM += Math.copySign(d, b);
        this.pM = MathHelper.clamp(this.pM, -90.0f, 90.0f);
    }

    @EventHandler
    private void ba(PacketEvent.Send event) {
        if (this.Fx == null || this.mc.player == null || !(event.packet instanceof PlayerMoveC2SPacket)) {
            return;
        }
        this.mc.player.setYaw(this.nD);
        this.mc.player.setPitch(this.pM);
    }

    private float bb(Entity target) {
        Vec3d b = bd(target);
        double c = b.x - this.mc.player.getX();
        double d = b.z - this.mc.player.getZ();
        return ((float) Math.toDegrees(Math.atan2(d, c))) - 90.0f;
    }

    private float bc(Entity target) {
        Vec3d b = bd(target);
        double c = b.x - this.mc.player.getX();
        double d = b.y - this.mc.player.getEyeY();
        double e = b.z - this.mc.player.getZ();
        double f = Math.sqrt((c * c) + (e * e));
        return (float) (-Math.toDegrees(Math.atan2(d, f)));
    }

    private Vec3d bd(Entity target) {
        Vec3d b = target.getLerpedPos(1.0f);
        switch (AimAssist_u.Dc[((Target) this.qP.get()).ordinal()]) {
            case 1:
                return b.add(0.0d, target.getEyeHeight(target.getPose()), 0.0d);
            case 2:
                return b.add(0.0d, ((double) target.getEyeHeight(target.getPose())) / 2.0d, 0.0d);
            default:
                return b;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v34, types: [boolean, int] */
    private boolean be(Entity entity, double fov) {
        if (fov >= 360.0d) {
            return 1;
        }
        Vec3d c = entity.getEntityPos().subtract(this.mc.player.getEyePos()).normalize();
        double d = Math.toDegrees(Math.atan2(c.z, c.x)) - 90.0d;
        double e = -Math.toDegrees(Math.asin(c.y));
        double f = MathHelper.wrapDegrees(d - ((double) this.mc.player.getYaw()));
        double g = MathHelper.wrapDegrees(e - ((double) this.mc.player.getPitch()));
        return Math.sqrt((f * f) + (g * g)) <= fov / 2.0d ? 1: 0;
    }

    public String getInfoString() {
        return EntityUtils.getName(this.Fx);
    }
}
