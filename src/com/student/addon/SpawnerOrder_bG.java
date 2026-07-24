package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SpawnerOrder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerOrder_bG.class */
public final class SpawnerOrder_bG {
    public static final SpawnerOrder_bG gS;
    public static final SpawnerOrder_bG gK;
    public static final SpawnerOrder_bG p;
    public static final SpawnerOrder_bG jk;
    public static final SpawnerOrder_bG I;
    public static final SpawnerOrder_bG hq;
    public static final SpawnerOrder_bG Bv;
    public static final SpawnerOrder_bG qu;
    public static final SpawnerOrder_bG yN;
    public static final SpawnerOrder_bG dK;
    public static final SpawnerOrder_bG Bf;
    public static final SpawnerOrder_bG pY;
    public static final SpawnerOrder_bG wG;
    public static final SpawnerOrder_bG ce;
    public static final SpawnerOrder_bG tQ;
    public static final SpawnerOrder_bG bC;
    public static final SpawnerOrder_bG rH;
    public static final SpawnerOrder_bG ws;
    public static final SpawnerOrder_bG AN;
    public static final SpawnerOrder_bG kD;
    public static final SpawnerOrder_bG Aq;
    public static final SpawnerOrder_bG xd;
    public static final SpawnerOrder_bG mG;
    public static final SpawnerOrder_bG zs;
    public static final SpawnerOrder_bG AE;
    public static final SpawnerOrder_bG Y;
    public static final SpawnerOrder_bG yI;
    public static final SpawnerOrder_bG cs;
    public static final SpawnerOrder_bG Al;
    private static final /* synthetic */ bG[] vT;
    

    

    public static SpawnerOrder_bG[] values() {
        return (bG[]) vT.clone();
    }

    public static SpawnerOrder_bG valueOf(String name) {
        return (SpawnerOrder_bG) Enum.valueOf(SpawnerOrder_bG.class, name);
    }

    private SpawnerOrder_bG(String str, int i) {
    }

    private static /* synthetic */ bG[] sr() {
        bG[] bGVarArr = new SpawnerOrder_bG[29];
        bGVarArr[0] = gS;
        bGVarArr[1] = gK;
        bGVarArr[2] = p;
        bGVarArr[3] = jk;
        bGVarArr[4] = I;
        bGVarArr[5] = hq;
        bGVarArr[6] = Bv;
        bGVarArr[7] = qu;
        bGVarArr[8] = yN;
        bGVarArr[9] = dK;
        bGVarArr[10] = Bf;
        bGVarArr[11] = pY;
        bGVarArr[12] = wG;
        bGVarArr[13] = ce;
        bGVarArr[14] = tQ;
        bGVarArr[15] = bC;
        bGVarArr[16] = rH;
        bGVarArr[17] = ws;
        bGVarArr[18] = AN;
        bGVarArr[19] = kD;
        bGVarArr[20] = Aq;
        bGVarArr[21] = xd;
        bGVarArr[22] = mG;
        bGVarArr[23] = zs;
        bGVarArr[24] = AE;
        bGVarArr[25] = Y;
        bGVarArr[26] = yI;
        bGVarArr[27] = cs;
        bGVarArr[28] = Al;
        return bGVarArr;
    }

    static {
        gS = new SpawnerOrder_bG("SCANNING", 0);
        gK = new SpawnerOrder_bG("MOVING", 1);
        p = new SpawnerOrder_bG("SILENT_ROTATE", 2);
        jk = new SpawnerOrder_bG("SILENT_ROTATE_SMOOTH", 3);
        I = new SpawnerOrder_bG("OPENING", 4);
        hq = new SpawnerOrder_bG("WAIT_CHEST_GUI", 5);
        Bv = new SpawnerOrder_bG("CLICK_BUNDLE", 6);
        qu = new SpawnerOrder_bG("CLICK_DISPENSER", 7);
        yN = new SpawnerOrder_bG("WAIT_DISPENSER_DROP", 8);
        dK = new SpawnerOrder_bG("CLICK_SLOT53", 9);
        Bf = new SpawnerOrder_bG("CLICK_SLOT45", 10);
        pY = new SpawnerOrder_bG("CLOSING_SPAWNER", 11);
        wG = new SpawnerOrder_bG("WAIT_PICKUP", 12);
        ce = new SpawnerOrder_bG("SELL_SEND", 13);
        tQ = new SpawnerOrder_bG("SELL_WAIT_GUI", 14);
        bC = new SpawnerOrder_bG("SELL_FILL", 15);
        rH = new SpawnerOrder_bG("SELL_CLOSE", 16);
        ws = new SpawnerOrder_bG("ORDER_SEND", 17);
        AN = new SpawnerOrder_bG("ORDER_WAIT_GUI", 18);
        kD = new SpawnerOrder_bG("ORDER_CAULDRON", 19);
        Aq = new SpawnerOrder_bG("ORDER_WAIT_REOPEN", 20);
        xd = new SpawnerOrder_bG("ORDER_FIND_SLOT", 21);
        mG = new SpawnerOrder_bG("ORDER_CLICK_SLOT2", 22);
        zs = new SpawnerOrder_bG("ORDER_FILL", 23);
        AE = new SpawnerOrder_bG("ORDER_WAIT_CONFIRM", 24);
        Y = new SpawnerOrder_bG("ORDER_CONFIRM", 25);
        yI = new SpawnerOrder_bG("ORDER_WAIT_CLOSE", 26);
        cs = new SpawnerOrder_bG("ORDER_CLOSE", 27);
        Al = new SpawnerOrder_bG("WAITING_CYCLE", 28);
        vT = sr();
    }
}
