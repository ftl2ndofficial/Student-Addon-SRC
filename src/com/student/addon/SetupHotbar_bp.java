package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bp, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SetupHotbar.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bp.class */
public final class SetupHotbar_bp {
    public static final SetupHotbar_bp oe;
    public static final SetupHotbar_bp kp;
    public static final SetupHotbar_bp xE;
    public static final SetupHotbar_bp lU;
    public static final SetupHotbar_bp dm;
    private static final /* synthetic */ EnumC0043bp[] cX;
    

    

    public static SetupHotbar_bp[] values() {
        return (EnumC0043bp[]) cX.clone();
    }

    public static SetupHotbar_bp valueOf(String name) {
        return (SetupHotbar_bp) Enum.valueOf(SetupHotbar_bp.class, name);
    }

    private SetupHotbar_bp(String str, int i) {
    }

    private static /* synthetic */ EnumC0043bp[] qK() {
        EnumC0043bp[] enumC0043bpArr = new SetupHotbar_bp[5];
        enumC0043bpArr[0] = oe;
        enumC0043bpArr[1] = kp;
        enumC0043bpArr[2] = xE;
        enumC0043bpArr[3] = lU;
        enumC0043bpArr[4] = dm;
        return enumC0043bpArr;
    }

    static {
        oe = new SetupHotbar_bp("Profile_1", 0);
        kp = new SetupHotbar_bp("Profile_2", 1);
        xE = new SetupHotbar_bp("Profile_3", 2);
        lU = new SetupHotbar_bp("Profile_4", 3);
        dm = new SetupHotbar_bp("Profile_5", 4);
        cX = qK();
    }
}
