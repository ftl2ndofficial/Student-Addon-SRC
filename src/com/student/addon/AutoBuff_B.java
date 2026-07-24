package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AutoBuff.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:AutoBuff_B.class */
public final class AutoBuff_B {
    public static final AutoBuff_B yp;
    public static final AutoBuff_B CE;
    private static final /* synthetic */ B[] cr;
    

    

    public static AutoBuff_B[] values() {
        return (B[]) cr.clone();
    }

    public static AutoBuff_B valueOf(String name) {
        return (AutoBuff_B) Enum.valueOf(AutoBuff_B.class, name);
    }

    private AutoBuff_B(String str, int i) {
    }

    private static /* synthetic */ B[] bX() {
        B[] bArr = new AutoBuff_B[2];
        bArr[0] = yp;
        bArr[1] = CE;
        return bArr;
    }

    static {
        yp = new AutoBuff_B("LackOfRegen", 0);
        CE = new AutoBuff_B("Health", 1);
        cr = bX();
    }
}
