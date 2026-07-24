package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: by, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpawnerDropper.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:by.class */
public final class SpawnerDropper_by {
    public static final SpawnerDropper_by iq;
    public static final SpawnerDropper_by F;
    public static final SpawnerDropper_by dr;
    public static final SpawnerDropper_by Fj;
    public static final SpawnerDropper_by dD;
    public static final SpawnerDropper_by ei;
    public static final SpawnerDropper_by xK;
    public static final SpawnerDropper_by Cf;
    public static final SpawnerDropper_by kN;
    private static final /* synthetic */ EnumC0052by[] vo;
    

    

    public static SpawnerDropper_by[] values() {
        return (EnumC0052by[]) vo.clone();
    }

    public static SpawnerDropper_by valueOf(String name) {
        return (SpawnerDropper_by) Enum.valueOf(SpawnerDropper_by.class, name);
    }

    private SpawnerDropper_by(String str, int i) {
    }

    private static /* synthetic */ EnumC0052by[] rE() {
        EnumC0052by[] enumC0052byArr = new SpawnerDropper_by[9];
        enumC0052byArr[0] = iq;
        enumC0052byArr[1] = F;
        enumC0052byArr[2] = dr;
        enumC0052byArr[3] = Fj;
        enumC0052byArr[4] = dD;
        enumC0052byArr[5] = ei;
        enumC0052byArr[6] = xK;
        enumC0052byArr[7] = Cf;
        enumC0052byArr[8] = kN;
        return enumC0052byArr;
    }

    static {
        iq = new SpawnerDropper_by("SCANNING", 0);
        F = new SpawnerDropper_by("MOVING", 1);
        dr = new SpawnerDropper_by("SILENT_ROTATE", 2);
        Fj = new SpawnerDropper_by("SILENT_ROTATE_SMOOTH", 3);
        dD = new SpawnerDropper_by("OPENING", 4);
        ei = new SpawnerDropper_by("RESTORE_ROTATION", 5);
        xK = new SpawnerDropper_by("DROPPING", 6);
        Cf = new SpawnerDropper_by("CLOSING_GUI", 7);
        kN = new SpawnerDropper_by("WAITING_CYCLE", 8);
        vo = rE();
    }
}
