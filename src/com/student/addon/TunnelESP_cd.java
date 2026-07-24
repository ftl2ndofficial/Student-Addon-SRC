package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TunnelESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TunnelESP_cd.class */
public final class TunnelESP_cd {
    public static final TunnelESP_cd Fi;
    public static final TunnelESP_cd bT;
    public static final TunnelESP_cd mY;
    private static final /* synthetic */ cd[] DL;
    

    

    public static TunnelESP_cd[] values() {
        return (cd[]) DL.clone();
    }

    public static TunnelESP_cd valueOf(String name) {
        return (TunnelESP_cd) Enum.valueOf(TunnelESP_cd.class, name);
    }

    private TunnelESP_cd(String str, int i) {
    }

    private static /* synthetic */ cd[] wE() {
        cd[] cdVarArr = new TunnelESP_cd[3];
        cdVarArr[0] = Fi;
        cdVarArr[1] = bT;
        cdVarArr[2] = mY;
        return cdVarArr;
    }

    static {
        Fi = new TunnelESP_cd("T1x1", 0);
        bT = new TunnelESP_cd("T3x1", 1);
        mY = new TunnelESP_cd("T3x3", 2);
        DL = wE();
    }
}
