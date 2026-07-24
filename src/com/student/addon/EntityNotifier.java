package com.student.addon;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.StringConcatFactory;
import java.util.List;
import java.util.Set;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.SoundEventListSetting;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.text.Text;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

/* JADX INFO: compiled from: EntityNotifier.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:EntityNotifier.class */
public class EntityNotifier extends Module {
    private final SettingGroup U;
    private final SettingGroup ke;
    private final Setting<Set<EntityType<?>>> mE;
    private final Setting<List<String>> CK;
    private final Setting<Boolean> qa;
    private final Setting<List<String>> jL;
    private final Setting<List<SoundEvent>> vU;
    private final Setting<Boolean> yW;
    private final Setting<ShapeMode> zp;
    private final Setting<Boolean> As;
    private final Setting<SettingColor> wJ;
    private final Setting<SettingColor> vB;
    private final Setting<Integer> eR;
    private long fR;
    private static final long oU = 500;
    private final Color rF;
    private final Color qx;
    private static CallSite lv(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Mob found: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    private static CallSite lw(MethodHandles.Lookup lookup, String str, MethodType methodType, String str2) {
        Object[] objArr = new Object[1];
        objArr[0] = "Player found: ";
        return StringConcatFactory.makeConcatWithConstants(lookup, str, methodType, str2, objArr);
    }

    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v58, types: [boolean, int] */
    public EntityNotifier() {
        super(StudentAddon_o.ql, "entity-notifier", "Alert when entity appears.");
        this.U = this.settings.getDefaultGroup();
        this.ke = this.settings.createGroup("ESP");
        SettingGroup settingGroup = this.U;
        EntityTypeListSetting.Builder builder = (EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) new EntityTypeListSetting.Builder().name("entities")).description("Entity Notifier");
        EntityType[] class_1299VarArr = new EntityType[1];
        class_1299VarArr[0] = EntityType.PLAYER;
        this.mE = settingGroup.add(builder.defaultValue(class_1299VarArr).build());
        this.CK = this.AutoWalk.add(((StringListSetting.Builder) ((StringListSetting.Builder) new StringListSetting.Builder().name("whitelist")).description("White List")).build());
        this.qa = this.AutoWalk.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("disconnect-on-found")).description("Tự out game khi phát hiện entity.")).defaultValue(Boolean.valueOf(0L))).build());
        this.jL = this.AutoWalk.add(((StringListSetting.Builder) ((StringListSetting.Builder) new StringListSetting.Builder().name("disable-modules")).description("Tắt các module này khi phát hiện entity (nhập tên module).")).build());
        SettingGroup settingGroup2 = this.U;
        SoundEventListSetting.Builder builder2 = (SoundEventListSetting.Builder) ((SoundEventListSetting.Builder) new SoundEventListSetting.Builder().name("alert-sounds")).description("Sounds to play when entity is found.");
        SoundEvent[] class_3414VarArr = new SoundEvent[1];
        class_3414VarArr[0] = SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
        this.vU = settingGroup2.add(builder2.defaultValue(class_3414VarArr).build());
        this.yW = this.ke.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("esp")).description("Vẽ box quanh entity.")).defaultValue(Boolean.valueOf(1L))).build());
        this.zp = this.ke.add(((EnumSetting.Builder) ((EnumSetting.Builder) ((EnumSetting.Builder) new EnumSetting.Builder().name("shape-mode")).description("Cách render box.")).defaultValue(ShapeMode.Both)).build());
        this.As = this.ke.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("tracers")).description("Vẽ line từ màn hình tới entity.")).defaultValue(Boolean.valueOf(1))).build());
        this.wJ = this.ke.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("player-color")).description("Màu ESP cho player.")).defaultValue(new SettingColor(255, 0, 0, 255)).build());
        this.vB = this.ke.add(((ColorSetting.Builder) ((ColorSetting.Builder) new ColorSetting.Builder().name("mob-color")).description("Màu ESP cho mob.")).defaultValue(new SettingColor(255, 160, 0, 255)).build());
        this.eR = this.ke.add(((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) ((IntSetting.Builder) new IntSetting.Builder().name("fill-opacity")).description("Độ trong suốt của fill box.")).visible(() -> {
            return this.zp.get() != ShapeMode.Lines ? 1: 0;
        })).defaultValue(Integer.valueOf(40))).range(0, 255).sliderMax(255).build());
        this.fR = 0L;
        this.rF = new Color();
        this.qx = new Color();
    }

    @EventHandler
    private void lp(TickEvent.Post event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world == null || this.mc.player == null) {
            return;
        }
        long g = System.currentTimeMillis();
        if (g - this.fR < 500L) {
            return;
        }
        for (PlayerEntity class_1657Var : this.mc.world.getEntities()) {
            if (class_1657Var != this.mc.player && ((Set) this.mE.get()).contains(class_1657Var.getType())) {
                if (class_1657Var instanceof PlayerEntity) {
                    PlayerEntity b = class_1657Var;
                    String a = b.getName().getString();
                    if (!((List) this.CK.get()).contains(a)) {
                        lr((String) lw(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(a) /* invoke-custom */);
                    }
                } else {
                    lr((String) lv(MethodHandles.lookup(), "makeConcatWithConstants", MethodType.methodType(String.class, String.class), "\u0002\u0001").dynamicInvoker().invoke(class_1657Var.getType().getName().getString()) /* invoke-custom */);
                }
                for (SoundEvent c : (List) this.vU.get()) {
                    this.mc.player.playSound(c, 1.0f, 1.0f);
                }
                this.fR = g;
                for (String d : (List) this.jL.get()) {
                    Modules.get().getAll().stream().filter(m -> {
                        return (m.name.equalsIgnoreCase(d) && m.isActive()) ? 1: 0;
                    }).forEach((v0) -> {
                        v0.toggle();
                    });
                }
                if (((Boolean) this.qa.get()).booleanValue()) {
                    this.mc.execute(() -> {
                        if (this.mc.getNetworkHandler() != null) {
                            toggle();
                            this.mc.getNetworkHandler().getConnection().disconnect(Text.literal("Entity found - auto disconnect"));
                        }
                    });
                    return;
                }
                return;
            }
        }
    }

    @EventHandler
    private void lq(Render3DEvent event) {
        if (this.mc.world == null || this.mc.player == null) {
            return;
        }
        if (((Boolean) this.yW.get()).booleanValue() || ((Boolean) this.As.get()).booleanValue()) {
            for (PlayerEntity class_1657Var : this.mc.world.getEntities()) {
                if (class_1657Var != this.mc.player && ((Set) this.mE.get()).contains(class_1657Var.getType())) {
                    if (class_1657Var instanceof PlayerEntity) {
                        PlayerEntity a = class_1657Var;
                        if (((List) this.CK.get()).contains(a.getName().getString())) {
                        }
                    }
                    SettingColor f = class_1657Var instanceof PlayerEntity ? (SettingColor) this.wJ.get() : (SettingColor) this.vB.get();
                    this.rF.set(f);
                    this.qx.set(f);
                    this.qx.a = ((Integer) this.eR.get()).intValue();
                    if (((Boolean) this.As.get()).booleanValue()) {
                        double b = class_1657Var.getX();
                        double c = class_1657Var.getY() + (((double) class_1657Var.getHeight()) / 2.0d);
                        double d = class_1657Var.getZ();
                        event.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, b, c, d, this.rF);
                    }
                    if (((Boolean) this.yW.get()).booleanValue()) {
                        Box e = class_1657Var.getBoundingBox();
                        event.renderer.box(e.minX, e.minY, e.minZ, e.maxX, e.maxY, e.maxZ, this.qx, this.rF, (ShapeMode) this.zp.get(), 0);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void lr(String message) {
        this.mc.player.sendMessage(Text.literal(message), 0);
    }
}
