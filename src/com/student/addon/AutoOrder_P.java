package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AutoOrder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoOrder_P.class */
public final class AutoOrder_P {
    public static final AutoOrder_P tb;
    public static final AutoOrder_P t;
    private static final /* synthetic */ P[] uc;
    

    

    public static AutoOrder_P[] values() {
        return (P[]) uc.clone();
    }

    public static AutoOrder_P valueOf(String name) {
        return (AutoOrder_P) Enum.valueOf(AutoOrder_P.class, name);
    }

    private AutoOrder_P(String str, int i) {
    }

    private static /* synthetic */ P[] ek() {
        P[] pArr = new AutoOrder_P[2];
        pArr[0] = tb;
        pArr[1] = t;
        return pArr;
    }

    static {
        tb = new AutoOrder_P("SEARCH", 0);
        t = new AutoOrder_P("HIGH_VALUE", 1);
        uc = ek();
    }
}
