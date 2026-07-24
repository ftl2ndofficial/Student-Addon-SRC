package com.student.addon;

import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

/* JADX INFO: compiled from: AutoSex.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoSex.class */
public class AutoSex extends Module {
    private final SettingGroup Fg;
    private final Setting<Set<EntityType<?>>> sC;
    private final Setting<List<String>> ie;
    private final Setting<Double> vX;
    private final Setting<Boolean> ry;
    private final Setting<Boolean> da;
    private final Setting<Integer> jM;
    private int dn;
    private boolean gr;
    private float kY;
    private float kM;
    private float lF;
    private float Ci;
    private boolean ny;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v35, types: [boolean, int] */
    public AutoSex() {
        super(StudentAddon_o.ql, "auto-sex", "Suspicious.");
        this.Fg = this.settings.getDefaultGroup();
        SettingGroup settingGroup = this.Fg;
        EntityTypeListSetting.Builder builder = (EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) new EntityTypeListSetting.Builder().name("entities")).description("Entity cần follow và troll.");
        EntityType[] class_1299VarArr = new EntityType[1];
        class_1299VarArr[0] = EntityType.PLAYER;
        this.sC = settingGroup.add(builder.defaultValue(class_1299VarArr).build());
        this.ie = this.Fg.add(((StringListSetting.Builder) ((StringListSetting.Builder) new StringListSetting.Builder().name("whitelist")).description("Tên player không bị troll.")).build());
        this.vX = this.Fg.add(((DoubleSetting.Builder) ((DoubleSetting.Builder) new DoubleSetting.Builder().name("stop-distance")).description("Khoảng cách dừng lại khi đến gần entity.")).defaultValue(2.0d).min(0.5d).sliderMax(10.0d).build());
        this.ry = this.Fg.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("silent-rotation")).description("Xoay hướng server-side, client nhìn hướng cũ.")).defaultValue(Boolean.valueOf(1))).build());
        this.da = this.Fg.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("sneak-spam")).description("Spam sneak khi đến gần entity.")).defaultValue(Boolean.valueOf(1))).build());
        this.jM = this.Fg.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("sneak-interval")).description("Tick giữa mỗi lần sneak/unsneak.")).defaultValue(Integer.valueOf(3))).range(1, 20).sliderRange(1, 20).build());
        this.dn = 0;
        this.gr = 0;
        this.kY = 0.0f;
        this.kM = 0.0f;
        this.lF = 0.0f;
        this.Ci = 0.0f;
        this.ny = 0;
    }

    private void eE(boolean value) {
        this.mc.options.sneakKey.setPressed(value);
        this.gr = value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    public void onDeactivate() {
        this.mc.options.forwardKey.setPressed(0);
        eE(0);
        this.dn = 0;
        if (this.ny && this.mc.player != null) {
            this.mc.player.setYaw(this.lF);
            this.mc.player.setPitch(this.Ci);
            this.mc.player.headYaw = this.lF;
        }
        this.ny = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v73, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v98, types: [boolean, int] */
    @EventHandler
    private void eF(TickEvent.Pre pre) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.player == null || this.mc.world == null) {
            return;
        }
        Entity class_1297VarEH = eH();
        if (class_1297VarEH == null) {
            this.mc.options.forwardKey.setPressed(0);
            eE(0);
            this.dn = 0;
            if (this.ny) {
                this.mc.player.setYaw(this.lF);
                this.mc.player.setPitch(this.Ci);
                this.mc.player.headYaw = this.lF;
                this.ny = 0;
                return;
            }
            return;
        }
        double dMethod_5739 = this.mc.player.distanceTo(class_1297VarEH);
        Vec3d class_243VarMethod_33571 = this.mc.player.getEyePos();
        Vec3d class_243VarMethod_1031 = class_1297VarEH.getEntityPos().add(0.0d, ((double) class_1297VarEH.getHeight()) / 2.0d, 0.0d);
        double d = class_243VarMethod_1031.x - class_243VarMethod_33571.x;
        double d2 = class_243VarMethod_1031.y - class_243VarMethod_33571.y;
        double d3 = class_243VarMethod_1031.z - class_243VarMethod_33571.z;
        double dSqrt = Math.sqrt((d * d) + (d3 * d3));
        float degrees = (float) Math.toDegrees(Math.atan2(-d, d3));
        float f = (float) (-Math.toDegrees(Math.atan2(d2, dSqrt)));
        if (dMethod_5739 > ((Double) this.vX.get()).doubleValue()) {
            if (((Boolean) this.ry.get()).booleanValue()) {
                if (!this.ny) {
                    this.lF = this.mc.player.getYaw();
                    this.Ci = this.mc.player.getPitch();
                }
                this.kY = degrees;
                this.kM = f;
                this.ny = 1;
                this.mc.player.setYaw(degrees);
                this.mc.player.headYaw = degrees;
                this.mc.options.forwardKey.setPressed(1);
            } else {
                this.ny = 0;
                this.mc.player.setYaw(degrees);
                this.mc.player.headYaw = degrees;
                this.mc.options.forwardKey.setPressed(1);
            }
        } else {
            this.mc.options.forwardKey.setPressed(0);
            if (this.ny) {
                this.mc.player.setYaw(this.lF);
                this.mc.player.setPitch(this.Ci);
                this.mc.player.headYaw = this.lF;
                this.ny = 0;
            }
        }
        if (((Boolean) this.da.get()).booleanValue() && dMethod_5739 <= ((Double) this.vX.get()).doubleValue() + 3.0d) {
            this.dn += 1;
            if (this.dn >= ((Integer) this.jM.get()).intValue()) {
                eE(!this.gr ? 1: 0);
                this.dn = 0;
                return;
            }
            return;
        }
        eE(0);
        this.dn = 0;
    }

    @EventHandler
    private void eG(PacketEvent.Send event) {
        if (((Boolean) this.ry.get()).booleanValue() && this.ny && this.mc.player != null) {
            PlayerMoveC2SPacket class_2828Var = event.packet;
            if (class_2828Var instanceof PlayerMoveC2SPacket) {
                PlayerMoveC2SPacket a = class_2828Var;
                if (a.changesLook()) {
                    event.packet = new PlayerMoveC2SPacket.class_2830(a.getX(this.mc.player.getX()), a.getY(this.mc.player.getY()), a.getZ(this.mc.player.getZ()), this.kY, this.kM, a.isOnGround(), a.horizontalCollision());
                    this.mc.player.setYaw(this.lF);
                    this.mc.player.setPitch(this.Ci);
                    this.mc.player.headYaw = this.lF;
                }
            }
        }
    }

    private Entity eH() {
        if (this.mc.world == null || this.mc.player == null) {
            return null;
        }
        PlayerEntity class_1657Var = null;
        double e = Double.MAX_VALUE;
        for (PlayerEntity class_1657Var2 : this.mc.world.getEntities()) {
            if (class_1657Var2 != this.mc.player && ((Set) this.sC.get()).contains(class_1657Var2.getType())) {
                if (class_1657Var2 instanceof PlayerEntity) {
                    PlayerEntity a = class_1657Var2;
                    if (((List) this.ie.get()).contains(a.getName().getString())) {
                    }
                }
                double b = this.mc.player.distanceTo(class_1657Var2);
                if (b < e) {
                    e = b;
                    class_1657Var = class_1657Var2;
                }
            }
        }
        return class_1657Var;
    }
}
