package com.student.addon;

import java.util.List;

/* JADX INFO: compiled from: SpawnerESP.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:SpawnerESP_bC.class */
public final class SpawnerESP_bC {
    private static volatile List<SpawnerESP_bB> no = List.of();

    private SpawnerESP_bC() {
    }

    public static List<SpawnerESP_bB> sd() {
        return no;
    }

    public static void se(List<SpawnerESP_bB> next) {
        no = next.isEmpty() ? List.of() : List.copyOf(next);
    }
}
