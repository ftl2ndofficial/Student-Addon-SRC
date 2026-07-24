package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: br, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ShopBuyer.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:br.class */
public final class ShopBuyer_br {
    public static final ShopBuyer_br bu;
    public static final ShopBuyer_br gG;
    public static final ShopBuyer_br fb;
    public static final ShopBuyer_br nJ;
    private static final /* synthetic */ EnumC0045br[] uf;
    

    

    public static ShopBuyer_br[] values() {
        return (EnumC0045br[]) uf.clone();
    }

    public static ShopBuyer_br valueOf(String name) {
        return (ShopBuyer_br) Enum.valueOf(ShopBuyer_br.class, name);
    }

    private ShopBuyer_br(String str, int i) {
    }

    private static /* synthetic */ EnumC0045br[] qU() {
        EnumC0045br[] enumC0045brArr = new ShopBuyer_br[4];
        enumC0045brArr[0] = bu;
        enumC0045brArr[1] = gG;
        enumC0045brArr[2] = fb;
        enumC0045brArr[3] = nJ;
        return enumC0045brArr;
    }

    static {
        bu = new ShopBuyer_br("END", 0);
        gG = new ShopBuyer_br("NETHER", 1);
        fb = new ShopBuyer_br("GEAR", 2);
        nJ = new ShopBuyer_br("END_FOOD", 3);
        uf = qU();
    }
}
