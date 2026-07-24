package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bs, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShopBuyer.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bs.class */
public final class ShopBuyer_bs {
    public static final ShopBuyer_bs aj;
    public static final ShopBuyer_bs nw;
    public static final ShopBuyer_bs vO;
    public static final ShopBuyer_bs DH;
    public static final ShopBuyer_bs aO;
    public static final ShopBuyer_bs fw;
    public static final ShopBuyer_bs zE;
    public static final ShopBuyer_bs za;
    public static final ShopBuyer_bs Am;
    private static final /* synthetic */ EnumC0046bs[] mo;
    

    

    public static ShopBuyer_bs[] values() {
        return (EnumC0046bs[]) mo.clone();
    }

    public static ShopBuyer_bs valueOf(String name) {
        return (ShopBuyer_bs) Enum.valueOf(ShopBuyer_bs.class, name);
    }

    private ShopBuyer_bs(String str, int i) {
    }

    private static /* synthetic */ EnumC0046bs[] qX() {
        EnumC0046bs[] enumC0046bsArr = new ShopBuyer_bs[9];
        enumC0046bsArr[0] = aj;
        enumC0046bsArr[1] = nw;
        enumC0046bsArr[2] = vO;
        enumC0046bsArr[3] = DH;
        enumC0046bsArr[4] = aO;
        enumC0046bsArr[5] = fw;
        enumC0046bsArr[6] = zE;
        enumC0046bsArr[7] = za;
        enumC0046bsArr[8] = Am;
        return enumC0046bsArr;
    }

    static {
        aj = new ShopBuyer_bs("ENDER_CHEST", 0);
        nw = new ShopBuyer_bs("ENDER_PEARL", 1);
        vO = new ShopBuyer_bs("END_STONE", 2);
        DH = new ShopBuyer_bs("DRAGON_BREATH", 3);
        aO = new ShopBuyer_bs("END_ROD", 4);
        fw = new ShopBuyer_bs("CHORUS_FRUIT", 5);
        zE = new ShopBuyer_bs("POPPED_CHORUS_FRUIT", 6);
        za = new ShopBuyer_bs("SHULKER_SHELL", 7);
        Am = new ShopBuyer_bs("SHULKER_BOX", 8);
        mo = qX();
    }
}
