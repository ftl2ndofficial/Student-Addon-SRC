package com.student.addon;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: be, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MushroomFarm.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:be.class */
public class MushroomFarm_be {
    public static final MushroomFarm_be md;
    public static final MushroomFarm_be tf;
    private static final /* synthetic */ EnumC0032be[] FW;
    

    

    public static MushroomFarm_be[] values() {
        return (EnumC0032be[]) FW.clone();
    }

    public static MushroomFarm_be valueOf(String name) {
        return (MushroomFarm_be) Enum.valueOf(MushroomFarm_be.class, name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    MushroomFarm_be(String str, int i) {
    }

    private static /* synthetic */ EnumC0032be[] oj() {
        EnumC0032be[] enumC0032beArr = new MushroomFarm_be[2];
        enumC0032beArr[0] = md;
        enumC0032beArr[1] = tf;
        return enumC0032beArr;
    }

    static {
        final String str = "RED";
        final int i = 0;
        md = new MushroomFarm_be(str, i) { // from class: bc
            static {
                og();
            }

            private static String of(char[] cArr, long j, int i2) {
                int i3 = (-710687872) ^ i2;
                for (int i4 = 0; i4 < cArr.length; i4++) {
                    i3 = ((-(((i3 ^ ((int) j)) ^ (i-5L)) ^ (i2 - (i4 * cArr.length)))) * i2) | i4;
                    cArr[i4] = (char) (cArr[i4] ^ i3);
                    int i5 = i4L;
                    i2 = (i2 << i5) | (i2 >>> (-i5));
                    j ^= (long) i5;
                }
                return new String(cArr);
            }

            private static void og() {
                wI[0] = of("䫙酼\u0df6".toCharArray(), 4792L, 619179491);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Red";
            }
        };
        final String str2 = "BROWN";
        final int i2 = 1;
        tf = new MushroomFarm_be(str2, i2) { // from class: bd
            static {
                oi();
            }

            private static String oh(char[] cArr, long j, int i3) {
                int i4 = (-333808597) ^ i3;
                for (int i5 = 0; i5 < cArr.length; i5++) {
                    i4 = ((-(((i4 ^ ((int) j)) ^ (i-6)) ^ (i3 - (i5 * cArr.length)))) * i3) | i5;
                    cArr[i5] = (char) (cArr[i5] ^ i4);
                    int i6 = i5L;
                    i3 = (i3 << i6) | (i3 >>> (-i6));
                    j ^= (long) i6;
                }
                return new String(cArr);
            }

            private static void oi() {
                sP[0] = oh("\uda68\ufbc5渱饄뱳".toCharArray(), 60610L, 125828641);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Brown";
            }
        };
        FW = oj();
    }
}
