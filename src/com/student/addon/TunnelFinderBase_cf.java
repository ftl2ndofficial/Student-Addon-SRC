package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TunnelFinderBase.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TunnelFinderBase_cf.class */
public final class TunnelFinderBase_cf {
    public static final TunnelFinderBase_cf BZ;
    public static final TunnelFinderBase_cf ye;
    public static final TunnelFinderBase_cf lH;
    public static final TunnelFinderBase_cf qe;
    private static final /* synthetic */ cf[] zb;
    

    

    public static TunnelFinderBase_cf[] values() {
        return (cf[]) zb.clone();
    }

    public static TunnelFinderBase_cf valueOf(String name) {
        return (TunnelFinderBase_cf) Enum.valueOf(TunnelFinderBase_cf.class, name);
    }

    private TunnelFinderBase_cf(String str, int i) {
    }

    private static /* synthetic */ cf[] wW() {
        cf[] cfVarArr = new TunnelFinderBase_cf[4];
        cfVarArr[0] = BZ;
        cfVarArr[1] = ye;
        cfVarArr[2] = lH;
        cfVarArr[3] = qe;
        return cfVarArr;
    }

    static {
        BZ = new TunnelFinderBase_cf("GOTO", 0);
        ye = new TunnelFinderBase_cf("WAIT_Y", 1);
        lH = new TunnelFinderBase_cf("TUNNEL", 2);
        qe = new TunnelFinderBase_cf("SCANNING", 3);
        zb = wW();
    }
}
