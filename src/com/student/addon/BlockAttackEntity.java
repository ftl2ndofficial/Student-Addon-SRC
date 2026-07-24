package com.student.addon;

import java.util.Set;
import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.EntityType;

/* JADX INFO: renamed from: ac, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BlockAttackEntity.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ac.class */
public class BlockAttackEntity extends Module {
    private final SettingGroup oa;
    private final Setting<Boolean> Bh;
    private final Setting<Set<EntityType<?>>> pa;
    

    

    

    /* JADX WARN: Type inference failed for: r3v13, types: [boolean, int] */
    public BlockAttackEntity() {
        super(StudentAddon_o.ql, "block-attack-entity", "Block attacking selected entities.");
        this.oa = this.settings.getDefaultGroup();
        this.Bh = this.oa.add(((BoolSetting.Builder) ((BoolSetting.Builder) ((BoolSetting.Builder) new BoolSetting.Builder().name("enabled")).description("Enable block attack")).defaultValue(Boolean.valueOf(1L))).build());
        this.pa = this.oa.add(((EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) new EntityTypeListSetting.Builder().name("blocked-entities")).description("Entities that cannot be attacked")).defaultValue(new EntityType[0]).build());
    }

    @EventHandler
    private void gE(AttackEntityEvent event) {
        if (((Boolean) this.Bh.get()).booleanValue() && ((Set) this.pa.get()).contains(event.entity.getType())) {
            event.cancel();
        }
    }
}
