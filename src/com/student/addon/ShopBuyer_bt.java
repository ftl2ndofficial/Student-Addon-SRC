package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bt, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShopBuyer.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bt.class */
public final class ShopBuyer_bt {
    public static final ShopBuyer_bt nG;
    public static final ShopBuyer_bt jF;
    public static final ShopBuyer_bt kd;
    public static final ShopBuyer_bt fo;
    public static final ShopBuyer_bt uK;
    public static final ShopBuyer_bt iQ;
    public static final ShopBuyer_bt uh;
    public static final ShopBuyer_bt aY;
    public static final ShopBuyer_bt ck;
    private static final /* synthetic */ EnumC0047bt[] AH;
    

    

    public static ShopBuyer_bt[] values() {
        return (EnumC0047bt[]) AH.clone();
    }

    public static ShopBuyer_bt valueOf(String name) {
        return (ShopBuyer_bt) Enum.valueOf(ShopBuyer_bt.class, name);
    }

    private ShopBuyer_bt(String str, int i) {
    }

    private static /* synthetic */ EnumC0047bt[] ra() {
        EnumC0047bt[] enumC0047btArr = new ShopBuyer_bt[9];
        enumC0047btArr[0] = nG;
        enumC0047btArr[1] = jF;
        enumC0047btArr[2] = kd;
        enumC0047btArr[3] = fo;
        enumC0047btArr[4] = uK;
        enumC0047btArr[5] = iQ;
        enumC0047btArr[6] = uh;
        enumC0047btArr[7] = aY;
        enumC0047btArr[8] = ck;
        return enumC0047btArr;
    }

    static {
        nG = new ShopBuyer_bt("POTATO", 0);
        jF = new ShopBuyer_bt("SWEET_BERRIES", 1);
        kd = new ShopBuyer_bt("MELON_SLICE", 2);
        fo = new ShopBuyer_bt("CARROT", 3);
        uK = new ShopBuyer_bt("APPLE", 4);
        iQ = new ShopBuyer_bt("COOKED_CHICKEN", 5);
        uh = new ShopBuyer_bt("COOKED_BEEF", 6);
        aY = new ShopBuyer_bt("GOLDEN_CARROT", 7);
        ck = new ShopBuyer_bt("GOLDEN_APPLE", 8);
        AH = ra();
    }
}
