package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SpawnerOrder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerOrder_bF.class */
public final class SpawnerOrder_bF {
    public static final SpawnerOrder_bF ls;
    public static final SpawnerOrder_bF bA;
    private static final /* synthetic */ bF[] yz;
    

    

    public static SpawnerOrder_bF[] values() {
        return (bF[]) yz.clone();
    }

    public static SpawnerOrder_bF valueOf(String name) {
        return (SpawnerOrder_bF) Enum.valueOf(SpawnerOrder_bF.class, name);
    }

    private SpawnerOrder_bF(String str, int i) {
    }

    private static /* synthetic */ bF[] so() {
        bF[] bFVarArr = new SpawnerOrder_bF[2];
        bFVarArr[0] = ls;
        bFVarArr[1] = bA;
        return bFVarArr;
    }

    static {
        ls = new SpawnerOrder_bF("Order", 0);
        bA = new SpawnerOrder_bF("Sell", 1);
        yz = so();
    }
}
