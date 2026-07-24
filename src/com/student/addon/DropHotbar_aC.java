package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DropHotbar.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:DropHotbar_aC.class */
public final class DropHotbar_aC {
    public static final DropHotbar_aC qh;
    public static final DropHotbar_aC cT;
    private static final /* synthetic */ aC[] a;
    

    

    public static DropHotbar_aC[] values() {
        return (aC[]) a.clone();
    }

    public static DropHotbar_aC valueOf(String name) {
        return (DropHotbar_aC) Enum.valueOf(DropHotbar_aC.class, name);
    }

    private DropHotbar_aC(String str, int i) {
    }

    private static /* synthetic */ aC[] kE() {
        aC[] aCVarArr = new DropHotbar_aC[2];
        aCVarArr[0] = qh;
        aCVarArr[1] = cT;
        return aCVarArr;
    }

    static {
        qh = new DropHotbar_aC("HOTBAR", 0);
        cT = new DropHotbar_aC("INVENTORY", 1);
        a = kE();
    }
}
