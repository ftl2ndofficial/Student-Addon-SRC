package com.student.addon;

import java.util.Set;
import meteordevelopment.meteorclient.settings.EntityTypeListSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.entity.EntityType;

/* JADX INFO: compiled from: EntityHider.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:EntityHider.class */
public class EntityHider extends Module {
    private static EntityHider iy;
    private final SettingGroup Cz;
    private final Setting<Set<EntityType<?>>> oF;
    

    

    

    public EntityHider() {
        super(StudentAddon_o.ql, "entity-hider", "Hides selected entities client-side.");
        this.Cz = this.settings.getDefaultGroup();
        this.oF = this.Cz.add(((EntityTypeListSetting.Builder) ((EntityTypeListSetting.Builder) new EntityTypeListSetting.Builder().name("hidden-entities")).description("Entities to hide")).defaultValue(new EntityType[0]).build());
    }

    public void onActivate() {
        if (StudentAddon_o.Z()) {
            iy = this;
        } else {
            toggle();
        }
    }

    public void onDeactivate() {
        iy = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean lm(EntityType<?> entityType) {
        return (iy == null || !iy.isActive()) ? 0: ((Set) iy.oF.get()).contains(entityType);
    }
}
