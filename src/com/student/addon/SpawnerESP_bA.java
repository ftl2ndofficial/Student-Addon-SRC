package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SpawnerESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerESP_bA.class */
public final class SpawnerESP_bA {
    public static final SpawnerESP_bA e;
    public static final SpawnerESP_bA Dz;
    public static final SpawnerESP_bA tO;
    private static final /* synthetic */ bA[] rJ;
    

    

    public static SpawnerESP_bA[] values() {
        return (bA[]) rJ.clone();
    }

    public static SpawnerESP_bA valueOf(String name) {
        return (SpawnerESP_bA) Enum.valueOf(SpawnerESP_bA.class, name);
    }

    private SpawnerESP_bA(String str, int i) {
    }

    private static /* synthetic */ bA[] rV() {
        bA[] bAVarArr = new SpawnerESP_bA[3];
        bAVarArr[0] = e;
        bAVarArr[1] = Dz;
        bAVarArr[2] = tO;
        return bAVarArr;
    }

    static {
        e = new SpawnerESP_bA("NATURAL", 0);
        Dz = new SpawnerESP_bA("SMP", 1);
        tO = new SpawnerESP_bA("BOTH", 2);
        rJ = rV();
    }
}
