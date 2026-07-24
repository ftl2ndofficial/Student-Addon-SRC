package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BerryFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:BerryFarm_Z.class */
public final class BerryFarm_Z {
    public static final BerryFarm_Z bv;
    public static final BerryFarm_Z oB;
    public static final BerryFarm_Z Fo;
    private static final /* synthetic */ Z[] kK;
    

    

    public static BerryFarm_Z[] values() {
        return (Z[]) kK.clone();
    }

    public static BerryFarm_Z valueOf(String name) {
        return (BerryFarm_Z) Enum.valueOf(BerryFarm_Z.class, name);
    }

    private BerryFarm_Z(String str, int i) {
    }

    private static /* synthetic */ Z[] gf() {
        Z[] zArr = new BerryFarm_Z[3];
        zArr[0] = bv;
        zArr[1] = oB;
        zArr[2] = Fo;
        return zArr;
    }

    static {
        bv = new BerryFarm_Z("SweetBerry", 0);
        oB = new BerryFarm_Z("GlowBerry", 1);
        Fo = new BerryFarm_Z("Both", 2);
        kK = gf();
    }
}
