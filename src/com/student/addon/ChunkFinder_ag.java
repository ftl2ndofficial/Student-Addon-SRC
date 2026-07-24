package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ag, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChunkFinder.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:ag.class */
public final class ChunkFinder_ag {
    public static final ChunkFinder_ag gU;
    public static final ChunkFinder_ag Cg;
    public static final ChunkFinder_ag Ak;
    private static final /* synthetic */ EnumC0007ag[] cl;
    

    

    public static ChunkFinder_ag[] values() {
        return (EnumC0007ag[]) Timer.clone();
    }

    public static ChunkFinder_ag valueOf(String name) {
        return (ChunkFinder_ag) Enum.valueOf(ChunkFinder_ag.class, name);
    }

    private ChunkFinder_ag(String str, int i) {
    }

    private static /* synthetic */ EnumC0007ag[] gN() {
        EnumC0007ag[] enumC0007agArr = new ChunkFinder_ag[3];
        enumC0007agArr[0] = gU;
        enumC0007agArr[1] = Cg;
        enumC0007agArr[2] = Ak;
        return enumC0007agArr;
    }

    static {
        gU = new ChunkFinder_ag("Chat", 0);
        Cg = new ChunkFinder_ag("Toast", 1);
        Ak = new ChunkFinder_ag("Both", 2);
        cl = gN();
    }
}
