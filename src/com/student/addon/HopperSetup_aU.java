package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: HopperSetup.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:HopperSetup_aU.class */
public final class HopperSetup_aU {
    public static final HopperSetup_aU iS;
    public static final HopperSetup_aU Eb;
    private static final /* synthetic */ aU[] Gi;
    

    

    public static HopperSetup_aU[] values() {
        return (aU[]) Gi.clone();
    }

    public static HopperSetup_aU valueOf(String name) {
        return (HopperSetup_aU) Enum.valueOf(HopperSetup_aU.class, name);
    }

    private HopperSetup_aU(String str, int i) {
    }

    private static /* synthetic */ aU[] nl() {
        aU[] aUVarArr = new HopperSetup_aU[2];
        aUVarArr[0] = iS;
        aUVarArr[1] = Eb;
        return aUVarArr;
    }

    static {
        iS = new HopperSetup_aU("Auto", 0);
        Eb = new HopperSetup_aU("Keybind", 1);
        Gi = nl();
    }
}
