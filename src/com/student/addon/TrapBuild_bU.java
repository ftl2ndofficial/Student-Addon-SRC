package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TrapBuild.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TrapBuild_bU.class */
public final class TrapBuild_bU {
    public static final TrapBuild_bU cQ;
    public static final TrapBuild_bU uV;
    public static final TrapBuild_bU xM;
    private static final /* synthetic */ bU[] xP;
    

    

    public static TrapBuild_bU[] values() {
        return (bU[]) xP.clone();
    }

    public static TrapBuild_bU valueOf(String name) {
        return (TrapBuild_bU) Enum.valueOf(TrapBuild_bU.class, name);
    }

    private TrapBuild_bU(String str, int i) {
    }

    private static /* synthetic */ bU[] uE() {
        bU[] bUVarArr = new TrapBuild_bU[3];
        bUVarArr[0] = cQ;
        bUVarArr[1] = uV;
        bUVarArr[2] = xM;
        return bUVarArr;
    }

    static {
        cQ = new TrapBuild_bU("Around", 0);
        uV = new TrapBuild_bU("Under", 1);
        xM = new TrapBuild_bU("In", 2);
        xP = uE();
    }
}
