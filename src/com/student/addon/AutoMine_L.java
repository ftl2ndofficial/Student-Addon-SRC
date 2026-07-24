package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AutoMine.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoMine_L.class */
public final class AutoMine_L {
    public static final AutoMine_L hi;
    public static final AutoMine_L CU;
    private static final /* synthetic */ L[] lX;
    

    

    public static AutoMine_L[] values() {
        return (L[]) lX.clone();
    }

    public static AutoMine_L valueOf(String name) {
        return (AutoMine_L) Enum.valueOf(AutoMine_L.class, name);
    }

    private AutoMine_L(String str, int i) {
    }

    private static /* synthetic */ L[] dg() {
        L[] lArr = new AutoMine_L[2];
        lArr[0] = hi;
        lArr[1] = CU;
        return lArr;
    }

    static {
        hi = new AutoMine_L("Normal", 0);
        CU = new AutoMine_L("Pos", 1);
        lX = dg();
    }
}
