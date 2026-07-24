package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: aa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BerryFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:aa.class */
public final class BerryFarm_aa {
    public static final BerryFarm_aa cE;
    public static final BerryFarm_aa qs;
    public static final BerryFarm_aa sp;
    public static final BerryFarm_aa is;
    public static final BerryFarm_aa yJ;
    public static final BerryFarm_aa EH;
    public static final BerryFarm_aa FZ;
    public static final BerryFarm_aa ts;
    public static final BerryFarm_aa cW;
    public static final BerryFarm_aa Gs;
    private static final /* synthetic */ EnumC0001aa[] B;
    

    

    public static BerryFarm_aa[] values() {
        return (EnumC0001aa[]) AutoBuff_B.clone();
    }

    public static BerryFarm_aa valueOf(String name) {
        return (BerryFarm_aa) Enum.valueOf(BerryFarm_aa.class, name);
    }

    private BerryFarm_aa(String str, int i) {
    }

    private static /* synthetic */ EnumC0001aa[] gi() {
        EnumC0001aa[] enumC0001aaArr = new BerryFarm_aa[10];
        enumC0001aaArr[0] = cE;
        enumC0001aaArr[1] = qs;
        enumC0001aaArr[2] = sp;
        enumC0001aaArr[3] = is;
        enumC0001aaArr[4] = yJ;
        enumC0001aaArr[5] = EH;
        enumC0001aaArr[6] = FZ;
        enumC0001aaArr[7] = ts;
        enumC0001aaArr[8] = cW;
        enumC0001aaArr[9] = Gs;
        return enumC0001aaArr;
    }

    static {
        cE = new BerryFarm_aa("FARMING", 0);
        qs = new BerryFarm_aa("ORDER_SEND", 1);
        sp = new BerryFarm_aa("ORDER_WAIT_GUI_1", 2);
        is = new BerryFarm_aa("ORDER_CLICK_SLOT51", 3);
        yJ = new BerryFarm_aa("ORDER_WAIT_GUI_2", 4);
        EH = new BerryFarm_aa("ORDER_FIND_ITEM", 5);
        FZ = new BerryFarm_aa("ORDER_WAIT_GUI_3", 6);
        ts = new BerryFarm_aa("ORDER_LOOK_DOWN_BEFORE_SLOT15", 7);
        cW = new BerryFarm_aa("ORDER_CLICK_SLOT15", 8);
        Gs = new BerryFarm_aa("ORDER_CLOSING_LOOP", 9);
        B = gi();
    }
}
