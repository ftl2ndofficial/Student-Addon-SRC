package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: GrownFarmEsp.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:GrownFarmEsp_aQ.class */
public final class GrownFarmEsp_aQ {
    public static final GrownFarmEsp_aQ jf;
    public static final GrownFarmEsp_aQ ru;
    public static final GrownFarmEsp_aQ jg;
    public static final GrownFarmEsp_aQ lQ;
    private static final /* synthetic */ aQ[] oV;
    

    

    public static GrownFarmEsp_aQ[] values() {
        return (aQ[]) oV.clone();
    }

    public static GrownFarmEsp_aQ valueOf(String name) {
        return (GrownFarmEsp_aQ) Enum.valueOf(GrownFarmEsp_aQ.class, name);
    }

    private GrownFarmEsp_aQ(String str, int i) {
    }

    private static /* synthetic */ aQ[] mJ() {
        aQ[] aQVarArr = new GrownFarmEsp_aQ[4];
        aQVarArr[0] = jf;
        aQVarArr[1] = ru;
        aQVarArr[2] = jg;
        aQVarArr[3] = lQ;
        return aQVarArr;
    }

    static {
        jf = new GrownFarmEsp_aQ("WHEAT", 0);
        ru = new GrownFarmEsp_aQ("CARROT", 1);
        jg = new GrownFarmEsp_aQ("POTATO", 2);
        lQ = new GrownFarmEsp_aQ("BEETROOT", 3);
        oV = mJ();
    }
}
