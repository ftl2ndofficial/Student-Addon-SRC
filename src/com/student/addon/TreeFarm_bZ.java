package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TreeFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TreeFarm_bZ.class */
public final class TreeFarm_bZ {
    public static final TreeFarm_bZ Ei;
    public static final TreeFarm_bZ cN;
    public static final TreeFarm_bZ mi;
    public static final TreeFarm_bZ iV;
    public static final TreeFarm_bZ nH;
    public static final TreeFarm_bZ gz;
    public static final TreeFarm_bZ zN;
    public static final TreeFarm_bZ DX;
    public static final TreeFarm_bZ qp;
    public static final TreeFarm_bZ bo;
    public static final TreeFarm_bZ pd;
    public static final TreeFarm_bZ Gk;
    public static final TreeFarm_bZ mS;
    public static final TreeFarm_bZ fO;
    public static final TreeFarm_bZ tF;
    private static final /* synthetic */ bZ[] fZ;
    

    

    public static TreeFarm_bZ[] values() {
        return (bZ[]) fZ.clone();
    }

    public static TreeFarm_bZ valueOf(String name) {
        return (TreeFarm_bZ) Enum.valueOf(TreeFarm_bZ.class, name);
    }

    private TreeFarm_bZ(String str, int i) {
    }

    private static /* synthetic */ bZ[] uU() {
        bZ[] bZVarArr = new TreeFarm_bZ[15];
        bZVarArr[0] = Ei;
        bZVarArr[1] = cN;
        bZVarArr[2] = mi;
        bZVarArr[3] = iV;
        bZVarArr[4] = nH;
        bZVarArr[5] = gz;
        bZVarArr[6] = zN;
        bZVarArr[7] = DX;
        bZVarArr[8] = qp;
        bZVarArr[9] = bo;
        bZVarArr[10] = pd;
        bZVarArr[11] = Gk;
        bZVarArr[12] = mS;
        bZVarArr[13] = fO;
        bZVarArr[14] = tF;
        return bZVarArr;
    }

    static {
        Ei = new TreeFarm_bZ("ANALYZING_CURRENT_STATE", 0);
        cN = new TreeFarm_bZ("FINDING_POSITIONS", 1);
        mi = new TreeFarm_bZ("PLACING_SAPLINGS", 2);
        iV = new TreeFarm_bZ("APPLYING_BONEMEAL", 3);
        nH = new TreeFarm_bZ("WAITING_FOR_GROWTH", 4);
        gz = new TreeFarm_bZ("HARVESTING", 5);
        zN = new TreeFarm_bZ("ORDER_SEND", 6);
        DX = new TreeFarm_bZ("ORDER_WAIT_GUI_1", 7);
        qp = new TreeFarm_bZ("ORDER_CLICK_SLOT51", 8);
        bo = new TreeFarm_bZ("ORDER_WAIT_GUI_2", 9);
        pd = new TreeFarm_bZ("ORDER_FIND_ITEM", 10);
        Gk = new TreeFarm_bZ("ORDER_WAIT_GUI_3", 11);
        mS = new TreeFarm_bZ("ORDER_LOOK_DOWN_BEFORE_SLOT15", 12);
        fO = new TreeFarm_bZ("ORDER_CLICK_SLOT15", 13);
        tF = new TreeFarm_bZ("ORDER_CLOSING_LOOP", 14);
        fZ = uU();
    }
}
