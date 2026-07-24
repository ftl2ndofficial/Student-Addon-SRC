package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bi, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RTPFinderBase.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bi.class */
public final class RTPFinderBase_bi {
    public static final RTPFinderBase_bi aT;
    public static final RTPFinderBase_bi uL;
    public static final RTPFinderBase_bi yH;
    private static final /* synthetic */ EnumC0036bi[] CI;
    

    

    public static RTPFinderBase_bi[] values() {
        return (EnumC0036bi[]) CI.clone();
    }

    public static RTPFinderBase_bi valueOf(String name) {
        return (RTPFinderBase_bi) Enum.valueOf(RTPFinderBase_bi.class, name);
    }

    private RTPFinderBase_bi(String str, int i) {
    }

    private static /* synthetic */ EnumC0036bi[] pM() {
        EnumC0036bi[] enumC0036biArr = new RTPFinderBase_bi[3];
        enumC0036biArr[0] = aT;
        enumC0036biArr[1] = uL;
        enumC0036biArr[2] = yH;
        return enumC0036biArr;
    }

    static {
        aT = new RTPFinderBase_bi("Overworld", 0);
        uL = new RTPFinderBase_bi("Nether", 1);
        yH = new RTPFinderBase_bi("End", 2);
        CI = pM();
    }
}
