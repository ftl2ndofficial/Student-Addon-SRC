package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BedrockPocketESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:BedrockPocketESP_W.class */
public final class BedrockPocketESP_W {
    public static final BedrockPocketESP_W oH;
    public static final BedrockPocketESP_W pg;
    private static final /* synthetic */ W[] oD;
    

    

    public static BedrockPocketESP_W[] values() {
        return (W[]) oD.clone();
    }

    public static BedrockPocketESP_W valueOf(String name) {
        return (BedrockPocketESP_W) Enum.valueOf(BedrockPocketESP_W.class, name);
    }

    private BedrockPocketESP_W(String str, int i) {
    }

    private static /* synthetic */ W[] eZ() {
        W[] wArr = new BedrockPocketESP_W[2];
        wArr[0] = oH;
        wArr[1] = pg;
        return wArr;
    }

    static {
        oH = new BedrockPocketESP_W("Whitelist", 0);
        pg = new BedrockPocketESP_W("Blacklist", 1);
        oD = eZ();
    }
}
