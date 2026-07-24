package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: an, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CocoaFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:an.class */
public final class CocoaFarm_an {
    public static final CocoaFarm_an kE;
    public static final CocoaFarm_an al;
    public static final CocoaFarm_an CW;
    public static final CocoaFarm_an gF;
    public static final CocoaFarm_an fC;
    public static final CocoaFarm_an x;
    public static final CocoaFarm_an jm;
    public static final CocoaFarm_an it;
    public static final CocoaFarm_an Ag;
    public static final CocoaFarm_an pO;
    public static final CocoaFarm_an dl;
    public static final CocoaFarm_an ep;
    public static final CocoaFarm_an xf;
    public static final CocoaFarm_an xU;
    public static final CocoaFarm_an wC;
    private static final /* synthetic */ EnumC0014an[] FK;
    

    

    public static CocoaFarm_an[] values() {
        return (EnumC0014an[]) FK.clone();
    }

    public static CocoaFarm_an valueOf(String name) {
        return (CocoaFarm_an) Enum.valueOf(CocoaFarm_an.class, name);
    }

    private CocoaFarm_an(String str, int i) {
    }

    private static /* synthetic */ EnumC0014an[] hY() {
        EnumC0014an[] enumC0014anArr = new CocoaFarm_an[15];
        enumC0014anArr[0] = kE;
        enumC0014anArr[1] = al;
        enumC0014anArr[2] = CW;
        enumC0014anArr[3] = gF;
        enumC0014anArr[4] = fC;
        enumC0014anArr[5] = x;
        enumC0014anArr[6] = jm;
        enumC0014anArr[7] = it;
        enumC0014anArr[8] = Ag;
        enumC0014anArr[9] = pO;
        enumC0014anArr[10] = dl;
        enumC0014anArr[11] = ep;
        enumC0014anArr[12] = xf;
        enumC0014anArr[13] = xU;
        enumC0014anArr[14] = wC;
        return enumC0014anArr;
    }

    static {
        kE = new CocoaFarm_an("ANALYZING", 0);
        al = new CocoaFarm_an("FINDING_SLOTS", 1);
        CW = new CocoaFarm_an("PLANTING", 2);
        gF = new CocoaFarm_an("APPLYING_BONEMEAL_ALL", 3);
        fC = new CocoaFarm_an("WAITING_FOR_GROWTH", 4);
        x = new CocoaFarm_an("HARVESTING", 5);
        jm = new CocoaFarm_an("ORDER_SEND", 6);
        it = new CocoaFarm_an("ORDER_WAIT_GUI_1", 7);
        Ag = new CocoaFarm_an("ORDER_CLICK_SLOT51", 8);
        pO = new CocoaFarm_an("ORDER_WAIT_GUI_2", 9);
        dl = new CocoaFarm_an("ORDER_FIND_ITEM", 10);
        ep = new CocoaFarm_an("ORDER_WAIT_GUI_3", 11);
        xf = new CocoaFarm_an("ORDER_LOOK_DOWN_BEFORE_SLOT15", 12);
        xU = new CocoaFarm_an("ORDER_CLICK_SLOT15", 13);
        wC = new CocoaFarm_an("ORDER_CLOSING_LOOP", 14);
        FK = hY();
    }
}
