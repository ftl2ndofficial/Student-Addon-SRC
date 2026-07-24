package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchorMacro.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:w.class */
public final class AnchorMacro_w {
    public static final AnchorMacro_w ph;
    public static final AnchorMacro_w tD;
    public static final AnchorMacro_w Dw;
    public static final AnchorMacro_w ob;
    public static final AnchorMacro_w ml;
    public static final AnchorMacro_w gW;
    public static final AnchorMacro_w mK;
    public static final AnchorMacro_w ej;
    private static final /* synthetic */ EnumC0074w[] dk;
    

    

    public static AnchorMacro_w[] values() {
        return (EnumC0074w[]) dk.clone();
    }

    public static AnchorMacro_w valueOf(String name) {
        return (AnchorMacro_w) Enum.valueOf(AnchorMacro_w.class, name);
    }

    private AnchorMacro_w(String str, int i) {
    }

    private static /* synthetic */ EnumC0074w[] bj() {
        EnumC0074w[] enumC0074wArr = new AnchorMacro_w[8];
        enumC0074wArr[0] = ph;
        enumC0074wArr[1] = tD;
        enumC0074wArr[2] = Dw;
        enumC0074wArr[3] = ob;
        enumC0074wArr[4] = ml;
        enumC0074wArr[5] = gW;
        enumC0074wArr[6] = mK;
        enumC0074wArr[7] = ej;
        return enumC0074wArr;
    }

    static {
        ph = new AnchorMacro_w("IDLE", 0);
        tD = new AnchorMacro_w("FILL_TOTEM", 1);
        Dw = new AnchorMacro_w("PLACE_SHIELD", 2);
        ob = new AnchorMacro_w("SWITCH_GLOW", 3);
        ml = new AnchorMacro_w("PLACE_GLOW", 4);
        gW = new AnchorMacro_w("SWITCH_TOTEM", 5);
        mK = new AnchorMacro_w("EXPLODE", 6);
        ej = new AnchorMacro_w("PLACE_ANCHOR", 7);
        dk = bj();
    }
}
