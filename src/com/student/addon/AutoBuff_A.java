package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AutoBuff.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoBuff_A.class */
public final class AutoBuff_A {
    public static final AutoBuff_A gP;
    public static final AutoBuff_A uw;
    public static final AutoBuff_A uI;
    public static final AutoBuff_A fq;
    public static final AutoBuff_A FD;
    private static final /* synthetic */ A[] di;
    

    

    public static AutoBuff_A[] values() {
        return (A[]) di.clone();
    }

    public static AutoBuff_A valueOf(String name) {
        return (AutoBuff_A) Enum.valueOf(AutoBuff_A.class, name);
    }

    private AutoBuff_A(String str, int i) {
    }

    private static /* synthetic */ A[] bU() {
        A[] aArr = new AutoBuff_A[5];
        aArr[0] = gP;
        aArr[1] = uw;
        aArr[2] = uI;
        aArr[3] = fq;
        aArr[4] = FD;
        return aArr;
    }

    static {
        gP = new AutoBuff_A("STRENGTH", 0);
        uw = new AutoBuff_A("SPEED", 1);
        uI = new AutoBuff_A("FIRERES", 2);
        fq = new AutoBuff_A("HEAL", 3);
        FD = new AutoBuff_A("REGEN", 4);
        di = bU();
    }
}
