package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AhSniper.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:r.class */
public final class AhSniper_r {
    public static final AhSniper_r dN;
    public static final AhSniper_r ex;
    private static final /* synthetic */ EnumC0069r[] hR;
    

    

    public static AhSniper_r[] values() {
        return (EnumC0069r[]) hR.clone();
    }

    public static AhSniper_r valueOf(String name) {
        return (AhSniper_r) Enum.valueOf(AhSniper_r.class, name);
    }

    private AhSniper_r(String str, int i) {
    }

    private static /* synthetic */ EnumC0069r[] aH() {
        EnumC0069r[] enumC0069rArr = new AhSniper_r[2];
        enumC0069rArr[0] = dN;
        enumC0069rArr[1] = ex;
        return enumC0069rArr;
    }

    static {
        dN = new AhSniper_r("WHITELIST", 0);
        ex = new AhSniper_r("BLACKLIST", 1);
        hR = aH();
    }
}
