package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bu, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShopBuyer.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bu.class */
public final class ShopBuyer_bu {
    public static final ShopBuyer_bu b;
    public static final ShopBuyer_bu um;
    public static final ShopBuyer_bu dR;
    public static final ShopBuyer_bu ge;
    public static final ShopBuyer_bu ct;
    public static final ShopBuyer_bu lq;
    public static final ShopBuyer_bu Du;
    public static final ShopBuyer_bu yh;
    public static final ShopBuyer_bu yX;
    private static final /* synthetic */ EnumC0048bu[] cF;
    

    

    public static ShopBuyer_bu[] values() {
        return (EnumC0048bu[]) cF.clone();
    }

    public static ShopBuyer_bu valueOf(String name) {
        return (ShopBuyer_bu) Enum.valueOf(ShopBuyer_bu.class, name);
    }

    private ShopBuyer_bu(String str, int i) {
    }

    private static /* synthetic */ EnumC0048bu[] rd() {
        EnumC0048bu[] enumC0048buArr = new ShopBuyer_bu[9];
        enumC0048buArr[0] = b;
        enumC0048buArr[1] = um;
        enumC0048buArr[2] = dR;
        enumC0048buArr[3] = ge;
        enumC0048buArr[4] = ct;
        enumC0048buArr[5] = lq;
        enumC0048buArr[6] = Du;
        enumC0048buArr[7] = yh;
        enumC0048buArr[8] = yX;
        return enumC0048buArr;
    }

    static {
        b = new ShopBuyer_bu("OBSIDIAN", 0);
        um = new ShopBuyer_bu("END_CRYSTAL", 1);
        dR = new ShopBuyer_bu("RESPAWN_ANCHOR", 2);
        ge = new ShopBuyer_bu("GLOWSTONE", 3);
        ct = new ShopBuyer_bu("TOTEM_OF_UNDYING", 4);
        lq = new ShopBuyer_bu("ENDER_PEARL", 5);
        Du = new ShopBuyer_bu("GOLDEN_APPLE", 6);
        yh = new ShopBuyer_bu("EXPERIENCE_BOTTLE", 7);
        yX = new ShopBuyer_bu("TIPPED_ARROW", 8);
        cF = rd();
    }
}
