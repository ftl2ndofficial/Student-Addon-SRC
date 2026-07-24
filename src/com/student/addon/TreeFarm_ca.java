package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TreeFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TreeFarm_ca.class */
public final class TreeFarm_ca {
    public static final TreeFarm_ca cc;
    public static final TreeFarm_ca bI;
    public static final TreeFarm_ca tA;
    public static final TreeFarm_ca ik;
    public static final TreeFarm_ca oL;
    public static final TreeFarm_ca xF;
    public static final TreeFarm_ca hk;
    public static final TreeFarm_ca rX;
    public static final TreeFarm_ca r;
    private static final /* synthetic */ ca[] hZ;
    

    

    public static TreeFarm_ca[] values() {
        return (ca[]) hZ.clone();
    }

    public static TreeFarm_ca valueOf(String name) {
        return (TreeFarm_ca) Enum.valueOf(TreeFarm_ca.class, name);
    }

    private TreeFarm_ca(String str, int i) {
    }

    private static /* synthetic */ ca[] uX() {
        ca[] caVarArr = new TreeFarm_ca[9];
        caVarArr[0] = cc;
        caVarArr[1] = bI;
        caVarArr[2] = tA;
        caVarArr[3] = ik;
        caVarArr[4] = oL;
        caVarArr[5] = xF;
        caVarArr[6] = hk;
        caVarArr[7] = rX;
        caVarArr[8] = r;
        return caVarArr;
    }

    static {
        cc = new TreeFarm_ca("OAK", 0);
        bI = new TreeFarm_ca("BIRCH", 1);
        tA = new TreeFarm_ca("SPRUCE", 2);
        ik = new TreeFarm_ca("JUNGLE", 3);
        oL = new TreeFarm_ca("ACACIA", 4);
        xF = new TreeFarm_ca("DARK_OAK", 5);
        hk = new TreeFarm_ca("MANGROVE", 6);
        rX = new TreeFarm_ca("CHERRY", 7);
        r = new TreeFarm_ca("PALE_OAK", 8);
        hZ = uX();
    }
}
