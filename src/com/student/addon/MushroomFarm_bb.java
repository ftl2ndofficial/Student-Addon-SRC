package com.student.addon;

/* JADX INFO: Access modifiers changed from: private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MushroomFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bb.class */
public final class MushroomFarm_bb {
    public static final MushroomFarm_bb jI;
    public static final MushroomFarm_bb gf;
    public static final MushroomFarm_bb bG;
    public static final MushroomFarm_bb DZ;
    public static final MushroomFarm_bb rE;
    public static final MushroomFarm_bb vZ;
    public static final MushroomFarm_bb hX;
    public static final MushroomFarm_bb BO;
    public static final MushroomFarm_bb mv;
    public static final MushroomFarm_bb vh;
    public static final MushroomFarm_bb nl;
    public static final MushroomFarm_bb od;
    public static final MushroomFarm_bb ti;
    public static final MushroomFarm_bb DR;
    public static final MushroomFarm_bb kU;
    private static final /* synthetic */ EnumC0029bb[] EE;
    

    

    public static MushroomFarm_bb[] values() {
        return (EnumC0029bb[]) EE.clone();
    }

    public static MushroomFarm_bb valueOf(String name) {
        return (MushroomFarm_bb) Enum.valueOf(MushroomFarm_bb.class, name);
    }

    private MushroomFarm_bb(String str, int i) {
    }

    private static /* synthetic */ EnumC0029bb[] oc() {
        EnumC0029bb[] enumC0029bbArr = new MushroomFarm_bb[15];
        enumC0029bbArr[0] = jI;
        enumC0029bbArr[1] = gf;
        enumC0029bbArr[2] = bG;
        enumC0029bbArr[3] = DZ;
        enumC0029bbArr[4] = rE;
        enumC0029bbArr[5] = vZ;
        enumC0029bbArr[6] = hX;
        enumC0029bbArr[7] = BO;
        enumC0029bbArr[8] = mv;
        enumC0029bbArr[9] = vh;
        enumC0029bbArr[10] = nl;
        enumC0029bbArr[11] = od;
        enumC0029bbArr[12] = ti;
        enumC0029bbArr[13] = DR;
        enumC0029bbArr[14] = kU;
        return enumC0029bbArr;
    }

    static {
        jI = new MushroomFarm_bb("ANALYZING", 0);
        gf = new MushroomFarm_bb("FINDING_POSITIONS", 1);
        bG = new MushroomFarm_bb("PLACING_MUSHROOM", 2);
        DZ = new MushroomFarm_bb("APPLYING_BONEMEAL", 3);
        rE = new MushroomFarm_bb("WAITING_FOR_GROWTH", 4);
        vZ = new MushroomFarm_bb("HARVESTING", 5);
        hX = new MushroomFarm_bb("ORDER_SEND", 6);
        BO = new MushroomFarm_bb("ORDER_WAIT_GUI_1", 7);
        mv = new MushroomFarm_bb("ORDER_CLICK_SLOT51", 8);
        vh = new MushroomFarm_bb("ORDER_WAIT_GUI_2", 9);
        nl = new MushroomFarm_bb("ORDER_FIND_ITEM", 10);
        od = new MushroomFarm_bb("ORDER_WAIT_GUI_3", 11);
        ti = new MushroomFarm_bb("ORDER_LOOK_DOWN_BEFORE_SLOT15", 12);
        DR = new MushroomFarm_bb("ORDER_CLICK_SLOT15", 13);
        kU = new MushroomFarm_bb("ORDER_CLOSING_LOOP", 14);
        EE = oc();
    }
}
