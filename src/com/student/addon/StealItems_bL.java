package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StealItems.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:StealItems_bL.class */
public final class StealItems_bL {
    public static final StealItems_bL vV;
    public static final StealItems_bL ua;
    private static final /* synthetic */ bL[] sN;
    

    

    public static StealItems_bL[] values() {
        return (bL[]) sN.clone();
    }

    public static StealItems_bL valueOf(String name) {
        return (StealItems_bL) Enum.valueOf(StealItems_bL.class, name);
    }

    private StealItems_bL(String str, int i) {
    }

    private static /* synthetic */ bL[] ty() {
        bL[] bLVarArr = new StealItems_bL[2];
        bLVarArr[0] = vV;
        bLVarArr[1] = ua;
        return bLVarArr;
    }

    static {
        vV = new StealItems_bL("Take", 0);
        ua = new StealItems_bL("Drop", 1);
        sN = ty();
    }
}
