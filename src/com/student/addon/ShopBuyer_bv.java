package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bv, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShopBuyer.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bv.class */
public final class ShopBuyer_bv {
    public static final ShopBuyer_bv AV;
    public static final ShopBuyer_bv pU;
    public static final ShopBuyer_bv AT;
    public static final ShopBuyer_bv uv;
    public static final ShopBuyer_bv ER;
    public static final ShopBuyer_bv wY;
    public static final ShopBuyer_bv zJ;
    public static final ShopBuyer_bv aZ;
    public static final ShopBuyer_bv qc;
    private static final /* synthetic */ EnumC0049bv[] D;
    

    

    public static ShopBuyer_bv[] values() {
        return (EnumC0049bv[]) AutoCraft.clone();
    }

    public static ShopBuyer_bv valueOf(String name) {
        return (ShopBuyer_bv) Enum.valueOf(ShopBuyer_bv.class, name);
    }

    private ShopBuyer_bv(String str, int i) {
    }

    private static /* synthetic */ EnumC0049bv[] rg() {
        EnumC0049bv[] enumC0049bvArr = new ShopBuyer_bv[9];
        enumC0049bvArr[0] = AV;
        enumC0049bvArr[1] = pU;
        enumC0049bvArr[2] = AT;
        enumC0049bvArr[3] = uv;
        enumC0049bvArr[4] = ER;
        enumC0049bvArr[5] = wY;
        enumC0049bvArr[6] = zJ;
        enumC0049bvArr[7] = aZ;
        enumC0049bvArr[8] = qc;
        return enumC0049bvArr;
    }

    static {
        AV = new ShopBuyer_bv("BLAZE_ROD", 0);
        pU = new ShopBuyer_bv("NETHER_WART", 1);
        AT = new ShopBuyer_bv("GLOWSTONE_DUST", 2);
        uv = new ShopBuyer_bv("MAGMA_CREAM", 3);
        ER = new ShopBuyer_bv("GHAST_TEAR", 4);
        wY = new ShopBuyer_bv("QUARTZ", 5);
        zJ = new ShopBuyer_bv("SOUL_SAND", 6);
        aZ = new ShopBuyer_bv("MAGMA_BLOCK", 7);
        qc = new ShopBuyer_bv("CRYING_OBSIDIAN", 8);
        D = rg();
    }
}
