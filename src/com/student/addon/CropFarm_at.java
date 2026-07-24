package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: at, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CropFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:at.class */
public final class CropFarm_at {
    public static final CropFarm_at oI;
    public static final CropFarm_at uE;
    public static final CropFarm_at fY;
    public static final CropFarm_at se;
    private static final /* synthetic */ EnumC0020at[] en;
    

    

    public static CropFarm_at[] values() {
        return (EnumC0020at[]) en.clone();
    }

    public static CropFarm_at valueOf(String name) {
        return (CropFarm_at) Enum.valueOf(CropFarm_at.class, name);
    }

    private CropFarm_at(String str, int i) {
    }

    private static /* synthetic */ EnumC0020at[] jl() {
        EnumC0020at[] enumC0020atArr = new CropFarm_at[4];
        enumC0020atArr[0] = oI;
        enumC0020atArr[1] = uE;
        enumC0020atArr[2] = fY;
        enumC0020atArr[3] = se;
        return enumC0020atArr;
    }

    static {
        oI = new CropFarm_at("TILL", 0);
        uE = new CropFarm_at("PLANT", 1);
        fY = new CropFarm_at("BONEMEAL", 2);
        se = new CropFarm_at("HARVEST", 3);
        en = jl();
    }
}
