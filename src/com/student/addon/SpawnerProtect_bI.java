package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SpawnerProtect.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerProtect_bI.class */
public final class SpawnerProtect_bI {
    public static final SpawnerProtect_bI yT;
    public static final SpawnerProtect_bI Ar;
    public static final SpawnerProtect_bI oZ;
    public static final SpawnerProtect_bI W;
    public static final SpawnerProtect_bI nm;
    private static final /* synthetic */ bI[] AI;
    

    

    public static SpawnerProtect_bI[] values() {
        return (bI[]) AI.clone();
    }

    public static SpawnerProtect_bI valueOf(String name) {
        return (SpawnerProtect_bI) Enum.valueOf(SpawnerProtect_bI.class, name);
    }

    private SpawnerProtect_bI(String str, int i) {
    }

    private static /* synthetic */ bI[] sY() {
        bI[] bIVarArr = new SpawnerProtect_bI[5];
        bIVarArr[0] = yT;
        bIVarArr[1] = Ar;
        bIVarArr[2] = oZ;
        bIVarArr[3] = W;
        bIVarArr[4] = nm;
        return bIVarArr;
    }

    static {
        yT = new SpawnerProtect_bI("IDLE", 0);
        Ar = new SpawnerProtect_bI("SCAN", 1);
        oZ = new SpawnerProtect_bI("MINING", 2);
        W = new SpawnerProtect_bI("LOOT", 3);
        nm = new SpawnerProtect_bI("STORE", 4);
        AI = sY();
    }
}
