package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: as, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CropFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:as.class */
public final class CropFarm_as {
    public static final CropFarm_as sX;
    public static final CropFarm_as tk;
    public static final CropFarm_as fe;
    public static final CropFarm_as lN;
    public static final CropFarm_as rf;
    private static final /* synthetic */ EnumC0019as[] ug;
    

    

    public static CropFarm_as[] values() {
        return (EnumC0019as[]) ug.clone();
    }

    public static CropFarm_as valueOf(String name) {
        return (CropFarm_as) Enum.valueOf(CropFarm_as.class, name);
    }

    private CropFarm_as(String str, int i) {
    }

    private static /* synthetic */ EnumC0019as[] ji() {
        EnumC0019as[] enumC0019asArr = new CropFarm_as[5];
        enumC0019asArr[0] = sX;
        enumC0019asArr[1] = tk;
        enumC0019asArr[2] = fe;
        enumC0019asArr[3] = lN;
        enumC0019asArr[4] = rf;
        return enumC0019asArr;
    }

    static {
        sX = new CropFarm_as("Wheat", 0);
        tk = new CropFarm_as("Carrot", 1);
        fe = new CropFarm_as("Potato", 2);
        lN = new CropFarm_as("Beetroot", 3);
        rf = new CropFarm_as("All", 4);
        ug = ji();
    }
}
