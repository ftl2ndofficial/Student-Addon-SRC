package com.student.addon;

import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.entity.EntityAddedEvent;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;

/* JADX INFO: renamed from: y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AntiTrap.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:y.class */
public class AntiTrap extends Module {
    private final SettingGroup mf;
    private final Setting<Boolean> g;
    private final Setting<Boolean> sc;
    private final Setting<Boolean> fW;
    private final Setting<Boolean> rs;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v42, types: [boolean, int] */
    public AntiTrap() {
        super(StudentAddon_o.fQ, "Antitrap", nX[2]);
        this.mf = this.settings.getDefaultGroup();
        this.g = this.mf.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("remove-existing")).description("Remove existing trap entities when enabled.")).defaultValue(Boolean.valueOf(1L))).build());
        this.sc = this.mf.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("prevent-spawn")).description("Prevent new trap entities from spawning.")).defaultValue(Boolean.valueOf(1))).build());
        this.fW = this.mf.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("armor-stands")).description("Target armor stands.")).defaultValue(Boolean.valueOf(1))).build());
        this.rs = this.mf.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("chest-minecarts")).description("Target chest minecarts.")).defaultValue(Boolean.valueOf(1L))).build());
    }

    public void onActivate() {
        if (!StudentAddon_o.Z()) {
            toggle();
        } else if (((Boolean) this.g.get()).booleanValue()) {
            bM();
        }
    }

    @EventHandler
    private void bK(EntityAddedEvent event) {
        if (((Boolean) this.sc.get()).booleanValue()) {
            Entity b = event.entity;
            if (bN(b)) {
                b.discard();
            }
        }
    }

    @EventHandler
    private void bL(TickEvent.Pre event) {
        if (!StudentAddon_o.Z()) {
            toggle();
            return;
        }
        if (this.mc.world != null && this.mc.player.age % 20L== 0) {
            List<Entity> c = new ArrayList<>();
            for (Entity a : this.mc.world.getEntities()) {
                if (bN(a)) {
                    c.add(a);
                }
            }
            for (Entity b : c) {
                b.discard();
            }
        }
    }

    private void bM() {
        if (this.mc.world == null) {
            return;
        }
        List<Entity> c = new ArrayList<>();
        for (Entity a : this.mc.world.getEntities()) {
            if (bN(a)) {
                c.add(a);
            }
        }
        for (Entity b : c) {
            b.discard();
        }
        if (!c.isEmpty()) {
            String str = "Removed %d trap entities";
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(c.size());
            info(str, objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean, int] */
    private boolean bN(Entity entity) {
        if (entity == null) {
            return 0;
        }
        EntityType<?> b = entity.getType();
        if (((Boolean) this.fW.get()).booleanValue() && b == EntityType.ARMOR_STAND) {
            return 1;
        }
        if (((Boolean) this.rs.get()).booleanValue() && b == EntityType.CHEST_MINECART) {
            return 1;
        }
        return 0;
    }
}
