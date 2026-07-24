package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AhSniper.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:s.class */
public final class AhSniper_s {
    public static final AhSniper_s CC;
    public static final AhSniper_s eh;
    public static final AhSniper_s nu;
    public static final AhSniper_s EQ;
    public static final AhSniper_s mZ;
    private static final /* synthetic */ EnumC0070s[] eG;
    

    

    public static AhSniper_s[] values() {
        return (EnumC0070s[]) eG.clone();
    }

    public static AhSniper_s valueOf(String name) {
        return (AhSniper_s) Enum.valueOf(AhSniper_s.class, name);
    }

    private AhSniper_s(String str, int i) {
    }

    private static /* synthetic */ EnumC0070s[] aK() {
        EnumC0070s[] enumC0070sArr = new AhSniper_s[5];
        enumC0070sArr[0] = CC;
        enumC0070sArr[1] = eh;
        enumC0070sArr[2] = nu;
        enumC0070sArr[3] = EQ;
        enumC0070sArr[4] = mZ;
        return enumC0070sArr;
    }

    static {
        CC = new AhSniper_s("IDLE", 0);
        eh = new AhSniper_s("WAIT_AH_OPEN", 1);
        nu = new AhSniper_s("SCANNING", 2);
        EQ = new AhSniper_s("WAIT_CONFIRM", 3);
        mZ = new AhSniper_s("CONFIRMING", 4);
        eG = aK();
    }
}
