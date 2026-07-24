package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ay, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DripstoneESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ay.class */
public final class DripstoneESP_ay {
    public static final DripstoneESP_ay AX;
    public static final DripstoneESP_ay mr;
    public static final DripstoneESP_ay fp;
    private static final /* synthetic */ EnumC0025ay[] km;
    

    

    public static DripstoneESP_ay[] values() {
        return (EnumC0025ay[]) km.clone();
    }

    public static DripstoneESP_ay valueOf(String name) {
        return (DripstoneESP_ay) Enum.valueOf(DripstoneESP_ay.class, name);
    }

    private DripstoneESP_ay(String str, int i) {
    }

    private static /* synthetic */ EnumC0025ay[] km() {
        EnumC0025ay[] enumC0025ayArr = new DripstoneESP_ay[3];
        enumC0025ayArr[0] = AX;
        enumC0025ayArr[1] = mr;
        enumC0025ayArr[2] = fp;
        return enumC0025ayArr;
    }

    static {
        AX = new DripstoneESP_ay("Chat", 0);
        mr = new DripstoneESP_ay("Toast", 1);
        fp = new DripstoneESP_ay("Both", 2);
        km = km();
    }
}
