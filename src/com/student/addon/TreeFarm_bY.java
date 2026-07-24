package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TreeFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:TreeFarm_bY.class */
public class TreeFarm_bY {
    public static final TreeFarm_bY ly;
    public static final TreeFarm_bY ht;
    private static final /* synthetic */ bY[] oE;
    

    

    public static TreeFarm_bY[] values() {
        return (bY[]) oE.clone();
    }

    public static TreeFarm_bY valueOf(String name) {
        return (TreeFarm_bY) Enum.valueOf(TreeFarm_bY.class, name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    TreeFarm_bY(String str, int i) {
    }

    private static /* synthetic */ bY[] uR() {
        bY[] bYVarArr = new TreeFarm_bY[2];
        bYVarArr[0] = ly;
        bYVarArr[1] = ht;
        return bYVarArr;
    }

    static {
        final String str = "ONE_BY_ONE";
        final int i = 0;
        ly = new TreeFarm_bY(str, i) { // from class: bW
            static {
                uO();
            }

            private static String uN(char[] cArr, long j, int i2) {
                int i3 = (699010952) ^ i2;
                for (int i4 = 0; i4 < cArr.length; i4++) {
                    i3 = ((-(((i3 ^ ((int) j)) ^ (i-5L)) ^ (i2 - (i4 * cArr.length)))) * i2) | i4;
                    cArr[i4] = (char) (cArr[i4] ^ i3);
                    int i5 = i4L;
                    i2 = (i2 << i5) | (i2 >>> (-i5));
                    j ^= (long) i5;
                }
                return new String(cArr);
            }

            private static void uO() {
                rN[0] = uN("砉໕\ued63".toCharArray(), 16099L, 259551114);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "1x1";
            }
        };
        final String str2 = "TWO_BY_TWO";
        final int i2 = 1;
        ht = new TreeFarm_bY(str2, i2) { // from class: bX
            static {
                uQ();
            }

            private static String uP(char[] cArr, long j, int i3) {
                int i4 = (-1642499583) ^ i3;
                for (int i5 = 0; i5 < cArr.length; i5++) {
                    i4 = ((-(((i4 ^ ((int) j)) ^ (i-6L)) ^ (i3 - (i5 * cArr.length)))) * i3) | i5;
                    cArr[i5] = (char) (cArr[i5] ^ i4);
                    int i6 = i5L;
                    i3 = (i3 << i6) | (i3 >>> (-i6));
                    j ^= (long) i6;
                }
                return new String(cArr);
            }

            private static void uQ() {
                At[0] = uP("龊ٿ䀜".toCharArray(), 16082L, 650135542);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "2x2";
            }
        };
        oE = uR();
    }
}
