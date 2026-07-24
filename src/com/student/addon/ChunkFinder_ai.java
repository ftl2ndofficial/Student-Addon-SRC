package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ai, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChunkFinder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ai.class */
public final class ChunkFinder_ai {
    public static final ChunkFinder_ai yo;
    public static final ChunkFinder_ai wa;
    public static final ChunkFinder_ai mD;
    public static final ChunkFinder_ai ww;
    public static final ChunkFinder_ai nK;
    private static final /* synthetic */ EnumC0009ai[] re;
    

    

    public static ChunkFinder_ai[] values() {
        return (EnumC0009ai[]) re.clone();
    }

    public static ChunkFinder_ai valueOf(String name) {
        return (ChunkFinder_ai) Enum.valueOf(ChunkFinder_ai.class, name);
    }

    private ChunkFinder_ai(String str, int i) {
    }

    private static /* synthetic */ EnumC0009ai[] gQ() {
        EnumC0009ai[] enumC0009aiArr = new ChunkFinder_ai[5];
        enumC0009aiArr[0] = yo;
        enumC0009aiArr[1] = wa;
        enumC0009aiArr[2] = mD;
        enumC0009aiArr[3] = ww;
        enumC0009aiArr[4] = nK;
        return enumC0009aiArr;
    }

    static {
        yo = new ChunkFinder_ai("DEEPSLATE", 0);
        wa = new ChunkFinder_ai("COBBLED_DEEPSLATE", 1);
        mD = new ChunkFinder_ai("ROTATED_DEEPSLATE", 2);
        ww = new ChunkFinder_ai("END_STONE", 3);
        nK = new ChunkFinder_ai("COLUMN", 4);
        re = gQ();
    }
}
