package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GrassBoneMealFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:GrassBoneMealFarm_aO.class */
public final class GrassBoneMealFarm_aO {
    public static final GrassBoneMealFarm_aO E;
    public static final GrassBoneMealFarm_aO yv;
    private static final /* synthetic */ aO[] bl;
    

    

    public static GrassBoneMealFarm_aO[] values() {
        return (aO[]) bl.clone();
    }

    public static GrassBoneMealFarm_aO valueOf(String name) {
        return (GrassBoneMealFarm_aO) Enum.valueOf(GrassBoneMealFarm_aO.class, name);
    }

    private GrassBoneMealFarm_aO(String str, int i) {
    }

    private static /* synthetic */ aO[] mu() {
        aO[] aOVarArr = new GrassBoneMealFarm_aO[2];
        aOVarArr[0] = E;
        aOVarArr[1] = yv;
        return aOVarArr;
    }

    static {
        E = new GrassBoneMealFarm_aO("BONEMEAL", 0);
        yv = new GrassBoneMealFarm_aO("HARVEST", 1);
        bl = mu();
    }
}
