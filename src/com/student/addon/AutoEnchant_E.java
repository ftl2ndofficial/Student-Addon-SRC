package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AutoEnchant.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoEnchant_E.class */
public final class AutoEnchant_E {
    public static final AutoEnchant_E vQ;
    public static final AutoEnchant_E ew;
    public static final AutoEnchant_E Dk;
    public static final AutoEnchant_E wX;
    public static final AutoEnchant_E mI;
    public static final AutoEnchant_E BS;
    private static final /* synthetic */ E[] oq;
    

    

    public static AutoEnchant_E[] values() {
        return (E[]) oq.clone();
    }

    public static AutoEnchant_E valueOf(String name) {
        return (AutoEnchant_E) Enum.valueOf(AutoEnchant_E.class, name);
    }

    private AutoEnchant_E(String str, int i) {
    }

    private static /* synthetic */ E[] cs() {
        E[] eArr = new AutoEnchant_E[6];
        eArr[0] = vQ;
        eArr[1] = ew;
        eArr[2] = Dk;
        eArr[3] = wX;
        eArr[4] = mI;
        eArr[5] = BS;
        return eArr;
    }

    static {
        vQ = new AutoEnchant_E("IDLE", 0);
        ew = new AutoEnchant_E("FILL_LAPIS", 1);
        Dk = new AutoEnchant_E("FILL_ITEM", 2);
        wX = new AutoEnchant_E("ENCHANT", 3);
        mI = new AutoEnchant_E("TAKE_OUT", 4);
        BS = new AutoEnchant_E("WAIT", 5);
        oq = cs();
    }
}
