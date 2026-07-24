package com.student.addon;

import java.util.HashMap;
import java.util.Map;
import meteordevelopment.meteorclient.utils.render.color.Color;

/* JADX INFO: Access modifiers changed from: private */
/* JADX INFO: renamed from: bk, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RegionMap.java */
/* JADX INFO: loaded from: Student-1.21.11.jar:bk.class */
public class RegionMap_bk {
    private static final int uU = 9;
    private static final double BP = 50000.0d;
    private static final double zK = 225000.0d;
    private final Map<Integer, RegionMap_bl> nM = new HashMap();
    private final String[] Fs;
    private final Color[] kQ;
    

    

    

    /* JADX WARN: Multi-variable type inference failed */
    public RegionMap_bk() {
        String[] strArr = new String[6];
        strArr[0] = "EU Central";
        strArr[1] = "EU West";
        strArr[2] = "NA East";
        strArr[3] = "NA West";
        strArr[4] = "Asia";
        strArr[5] = "Oceania";
        this.Fs = strArr;
        Color[] colorArr = new Color[6];
        colorArr[0] = new Color(159, 206, 99, 255);
        colorArr[1] = new Color(0, 166, 99, 255);
        colorArr[2] = new Color(79, 173, 234, 255);
        colorArr[3] = new Color(47, 110, 186, 255);
        colorArr[4] = new Color(245, 194, 66, 255);
        colorArr[5] = new Color(252, 136, 3, 255);
        this.kQ = colorArr;
        int[] iArr = new int[81];
        int[] iArr2 = new int[2];
        iArr2[0] = 82;
        iArr2[1] = 5;
        iArr[0] = iArr2;
        int[] iArr3 = new int[2];
        iArr3[0] = 100;
        iArr3[1] = 3;
        iArr[1] = iArr3;
        int[] iArr4 = new int[2];
        iArr4[0] = 101;
        iArr4[1] = 3;
        iArr[2] = iArr4;
        int[] iArr5 = new int[2];
        iArr5[0] = 102;
        iArr5[1] = 3;
        iArr[3] = iArr5;
        int[] iArr6 = new int[2];
        iArr6[0] = 103;
        iArr6[1] = 2;
        iArr[4] = iArr6;
        int[] iArr7 = new int[2];
        iArr7[0] = 104;
        iArr7[1] = 2;
        iArr[5] = iArr7;
        int[] iArr8 = new int[2];
        iArr8[0] = 105;
        iArr8[1] = 2;
        iArr[6] = iArr8;
        int[] iArr9 = new int[2];
        iArr9[0] = 106;
        iArr9[1] = 2;
        iArr[7] = iArr9;
        int[] iArr10 = new int[2];
        iArr10[0] = 91;
        iArr10[1] = 2;
        iArr[8] = iArr10;
        int[] iArr11 = new int[2];
        iArr11[0] = 83;
        iArr11[1] = 5;
        iArr[9] = iArr11;
        int[] iArr12 = new int[2];
        iArr12[0] = 44;
        iArr12[1] = 3;
        iArr[10] = iArr12;
        int[] iArr13 = new int[2];
        iArr13[0] = 75;
        iArr13[1] = 3;
        iArr[11] = iArr13;
        int[] iArr14 = new int[2];
        iArr14[0] = 42;
        iArr14[1] = 3;
        iArr[12] = iArr14;
        int[] iArr15 = new int[2];
        iArr15[0] = 41;
        iArr15[1] = 2;
        iArr[13] = iArr15;
        int[] iArr16 = new int[2];
        iArr16[0] = 40;
        iArr16[1] = 2;
        iArr[14] = iArr16;
        int[] iArr17 = new int[2];
        iArr17[0] = 39;
        iArr17[1] = 2;
        iArr[15] = iArr17;
        int[] iArr18 = new int[2];
        iArr18[0] = 38;
        iArr18[1] = 2;
        iArr[16] = iArr18;
        int[] iArr19 = new int[2];
        iArr19[0] = 92;
        iArr19[1] = 2;
        iArr[17] = iArr19;
        int[] iArr20 = new int[2];
        iArr20[0] = 84;
        iArr20[1] = 5;
        iArr[18] = iArr20;
        int[] iArr21 = new int[2];
        iArr21[0] = 45;
        iArr21[1] = 3;
        iArr[19] = iArr21;
        int[] iArr22 = new int[2];
        iArr22[0] = 14;
        iArr22[1] = 3;
        iArr[20] = iArr22;
        int[] iArr23 = new int[2];
        iArr23[0] = 13;
        iArr23[1] = 3;
        iArr[21] = iArr23;
        int[] iArr24 = new int[2];
        iArr24[0] = 12;
        iArr24[1] = 2;
        iArr[22] = iArr24;
        int[] iArr25 = new int[2];
        iArr25[0] = 11;
        iArr25[1] = 2;
        iArr[23] = iArr25;
        int[] iArr26 = new int[2];
        iArr26[0] = 10;
        iArr26[1] = 2;
        iArr[24] = iArr26;
        int[] iArr27 = new int[2];
        iArr27[0] = 37;
        iArr27[1] = 2;
        iArr[25] = iArr27;
        int[] iArr28 = new int[2];
        iArr28[0] = 93;
        iArr28[1] = 2;
        iArr[26] = iArr28;
        int[] iArr29 = new int[2];
        iArr29[0] = 85;
        iArr29[1] = 5;
        iArr[27] = iArr29;
        int[] iArr30 = new int[2];
        iArr30[0] = 46;
        iArr30[1] = 5;
        iArr[28] = iArr30;
        int[] iArr31 = new int[2];
        iArr31[0] = 74;
        iArr31[1] = 5;
        iArr[29] = iArr31;
        int[] iArr32 = new int[2];
        iArr32[0] = 3;
        iArr32[1] = 3;
        iArr[30] = iArr32;
        int[] iArr33 = new int[2];
        iArr33[0] = 2;
        iArr33[1] = 2;
        iArr[31] = iArr33;
        int[] iArr34 = new int[2];
        iArr34[0] = 1;
        iArr34[1] = 2;
        iArr[32] = iArr34;
        int[] iArr35 = new int[2];
        iArr35[0] = 25;
        iArr35[1] = 2;
        iArr[33] = iArr35;
        int[] iArr36 = new int[2];
        iArr36[0] = 36;
        iArr36[1] = 2;
        iArr[34] = iArr36;
        int[] iArr37 = new int[2];
        iArr37[0] = 94;
        iArr37[1] = 2;
        iArr[35] = iArr37;
        int[] iArr38 = new int[2];
        iArr38[0] = 86;
        iArr38[1] = 4;
        iArr[36] = iArr38;
        int[] iArr39 = new int[2];
        iArr39[0] = 47;
        iArr39[1] = 4;
        iArr[37] = iArr39;
        int[] iArr40 = new int[2];
        iArr40[0] = 72;
        iArr40[1] = 4;
        iArr[38] = iArr40;
        int[] iArr41 = new int[2];
        iArr41[0] = 71;
        iArr41[1] = 4;
        iArr[39] = iArr41;
        int[] iArr42 = new int[2];
        iArr42[0] = 5;
        iArr42[1] = 2;
        iArr[40] = iArr42;
        int[] iArr43 = new int[2];
        iArr43[0] = 4;
        iArr43[1] = 2;
        iArr[41] = iArr43;
        int[] iArr44 = new int[2];
        iArr44[0] = 24;
        iArr44[1] = 2;
        iArr[42] = iArr44;
        int[] iArr45 = new int[2];
        iArr45[0] = 35;
        iArr45[1] = 2;
        iArr[43] = iArr45;
        int[] iArr46 = new int[2];
        iArr46[0] = 95;
        iArr46[1] = 2;
        iArr[44] = iArr46;
        int[] iArr47 = new int[2];
        iArr47[0] = 87;
        iArr47[1] = 4;
        iArr[45] = iArr47;
        int[] iArr48 = new int[2];
        iArr48[0] = 51;
        iArr48[1] = 1;
        iArr[46] = iArr48;
        int[] iArr49 = new int[2];
        iArr49[0] = 17;
        iArr49[1] = 1;
        iArr[47] = iArr49;
        int[] iArr50 = new int[2];
        iArr50[0] = 9;
        iArr50[1] = 0;
        iArr[48] = iArr50;
        int[] iArr51 = new int[2];
        iArr51[0] = 8;
        iArr51[1] = 0;
        iArr[49] = iArr51;
        int[] iArr52 = new int[2];
        iArr52[0] = 7;
        iArr52[1] = 0;
        iArr[50] = iArr52;
        int[] iArr53 = new int[2];
        iArr53[0] = 23;
        iArr53[1] = 0;
        iArr[51] = iArr53;
        int[] iArr54 = new int[2];
        iArr54[0] = 34;
        iArr54[1] = 0;
        iArr[52] = iArr54;
        int[] iArr55 = new int[2];
        iArr55[0] = 96;
        iArr55[1] = 2;
        iArr[53] = iArr55;
        int[] iArr56 = new int[2];
        iArr56[0] = 88;
        iArr56[1] = 4;
        iArr[54] = iArr56;
        int[] iArr57 = new int[2];
        iArr57[0] = 54;
        iArr57[1] = 1;
        iArr[55] = iArr57;
        int[] iArr58 = new int[2];
        iArr58[0] = 18;
        iArr58[1] = 1;
        iArr[56] = iArr58;
        int[] iArr59 = new int[2];
        iArr59[0] = 61;
        iArr59[1] = 0;
        iArr[57] = iArr59;
        int[] iArr60 = new int[2];
        iArr60[0] = 62;
        iArr60[1] = 0;
        iArr[58] = iArr60;
        int[] iArr61 = new int[2];
        iArr61[0] = 21;
        iArr61[1] = 0;
        iArr[59] = iArr61;
        int[] iArr62 = new int[2];
        iArr62[0] = 22;
        iArr62[1] = 0;
        iArr[60] = iArr62;
        int[] iArr63 = new int[2];
        iArr63[0] = 33;
        iArr63[1] = 0;
        iArr[61] = iArr63;
        int[] iArr64 = new int[2];
        iArr64[0] = 97;
        iArr64[1] = 0;
        iArr[62] = iArr64;
        int[] iArr65 = new int[2];
        iArr65[0] = 89;
        iArr65[1] = 0;
        iArr[63] = iArr65;
        int[] iArr66 = new int[2];
        iArr66[0] = 26;
        iArr66[1] = 1;
        iArr[64] = iArr66;
        int[] iArr67 = new int[2];
        iArr67[0] = 27;
        iArr67[1] = 0;
        iArr[65] = iArr67;
        int[] iArr68 = new int[2];
        iArr68[0] = 28;
        iArr68[1] = 0;
        iArr[66] = iArr68;
        int[] iArr69 = new int[2];
        iArr69[0] = 29;
        iArr69[1] = 0;
        iArr[67] = iArr69;
        int[] iArr70 = new int[2];
        iArr70[0] = 30;
        iArr70[1] = 0;
        iArr[68] = iArr70;
        int[] iArr71 = new int[2];
        iArr71[0] = 59;
        iArr71[1] = 0;
        iArr[69] = iArr71;
        int[] iArr72 = new int[2];
        iArr72[0] = 32;
        iArr72[1] = 0;
        iArr[70] = iArr72;
        int[] iArr73 = new int[2];
        iArr73[0] = 98;
        iArr73[1] = 0;
        iArr[71] = iArr73;
        int[] iArr74 = new int[2];
        iArr74[0] = 90;
        iArr74[1] = 0;
        iArr[72] = iArr74;
        int[] iArr75 = new int[2];
        iArr75[0] = 107;
        iArr75[1] = 1;
        iArr[73] = iArr75;
        int[] iArr76 = new int[2];
        iArr76[0] = 108;
        iArr76[1] = 1;
        iArr[74] = iArr76;
        int[] iArr77 = new int[2];
        iArr77[0] = 109;
        iArr77[1] = 1;
        iArr[75] = iArr77;
        int[] iArr78 = new int[2];
        iArr78[0] = 110;
        iArr78[1] = 1;
        iArr[76] = iArr78;
        int[] iArr79 = new int[2];
        iArr79[0] = 111;
        iArr79[1] = 1;
        iArr[77] = iArr79;
        int[] iArr80 = new int[2];
        iArr80[0] = 112;
        iArr80[1] = 1;
        iArr[78] = iArr80;
        int[] iArr81 = new int[2];
        iArr81[0] = 113;
        iArr81[1] = 1;
        iArr[79] = iArr81;
        int[] iArr82 = new int[2];
        iArr82[0] = 99;
        iArr82[1] = 0;
        iArr[80] = iArr82;
        for (int a = 0; a < iArr.length; a++) {
            this.nM.put(Integer.valueOf(a), new RegionMap_bl(iArr[a][0], iArr[a][1]));
        }
    }

    public RegionMap_bl qf(int idx) {
        return this.nM.get(Integer.valueOf(idx));
    }

    public int qg() {
        return 9;
    }

    public Color qh(int type) {
        return this.kQ[type];
    }

    public String[] qi() {
        return this.Fs;
    }

    public Color[] qj() {
        return this.kQ;
    }

    public int qk(double x, double z) {
        int[] c = qm(x, z);
        return (c[0] < 0 || c[0] >= (9) || c[1] < 0 || c[1] >= 9L) ? -1: this.nM.get(Integer.valueOf((c[1] * 9) + c[0])).bR;
    }

    public String ql(double x, double z) {
        int[] c = qm(x, z);
        return (c[0] < 0 || c[0] >= (9) || c[1] < 0 || c[1] >= 9) ? "Unknown" : this.Fs[this.nM.get(Integer.valueOf((c[1] * 9L) + c[0])).mg];
    }

    public int[] qm(double x, double z) {
        int[] iArr = new int[2];
        iArr[0] = (int) ((x + zK) / BP);
        iArr[1] = (int) ((z + zK) / BP);
        return iArr;
    }

    public double[] qn(double x, double z) {
        double[] dArr = new double[2];
        dArr[0] = ((x + zK) % BP) / BP;
        dArr[1] = ((z + zK) % BP) / BP;
        return dArr;
    }
}
