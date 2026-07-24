package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StudentAura.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:StudentAura_bO.class */
public final class StudentAura_bO {
    public static final StudentAura_bO lu;
    public static final StudentAura_bO AY;
    public static final StudentAura_bO yu;
    private static final /* synthetic */ bO[] zS;
    

    

    public static StudentAura_bO[] values() {
        return (bO[]) zS.clone();
    }

    public static StudentAura_bO valueOf(String name) {
        return (StudentAura_bO) Enum.valueOf(StudentAura_bO.class, name);
    }

    private StudentAura_bO(String str, int i) {
    }

    private static /* synthetic */ bO[] tK() {
        bO[] bOVarArr = new StudentAura_bO[3];
        bOVarArr[0] = lu;
        bOVarArr[1] = AY;
        bOVarArr[2] = yu;
        return bOVarArr;
    }

    static {
        lu = new StudentAura_bO("Always", 0);
        AY = new StudentAura_bO("OnHit", 1);
        yu = new StudentAura_bO("None", 2);
        zS = tK();
    }
}
