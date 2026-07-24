package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bh, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RTPFinderBase.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bh.class */
public final class RTPFinderBase_bh {
    public static final RTPFinderBase_bh pq;
    public static final RTPFinderBase_bh go;
    public static final RTPFinderBase_bh rQ;
    public static final RTPFinderBase_bh so;
    public static final RTPFinderBase_bh fE;
    private static final /* synthetic */ EnumC0035bh[] xz;
    

    

    public static RTPFinderBase_bh[] values() {
        return (EnumC0035bh[]) xz.clone();
    }

    public static RTPFinderBase_bh valueOf(String name) {
        return (RTPFinderBase_bh) Enum.valueOf(RTPFinderBase_bh.class, name);
    }

    private RTPFinderBase_bh(String str, int i) {
    }

    private static /* synthetic */ EnumC0035bh[] pJ() {
        EnumC0035bh[] enumC0035bhArr = new RTPFinderBase_bh[5];
        enumC0035bhArr[0] = pq;
        enumC0035bhArr[1] = go;
        enumC0035bhArr[2] = rQ;
        enumC0035bhArr[3] = so;
        enumC0035bhArr[4] = fE;
        return enumC0035bhArr;
    }

    static {
        pq = new RTPFinderBase_bh("WAIT_COOLDOWN", 0);
        go = new RTPFinderBase_bh("WAIT_GUI", 1);
        rQ = new RTPFinderBase_bh("STEAL", 2);
        so = new RTPFinderBase_bh("WAIT_AFTER", 3);
        fE = new RTPFinderBase_bh("GOTO", 4);
        xz = pJ();
    }
}
