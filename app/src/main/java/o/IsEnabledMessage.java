package o;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;

/* JADX INFO: loaded from: classes2.dex */
public class IsEnabledMessage {
    private int ColorUtils;
    public Object ColorUtilsCompanion;
    public int FlutterError;
    public Object IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    private final double[] Messages_gKt;
    private final int[] ToggleMessage;
    private final long[] ToggleMessageCompanion;
    private final float[] WakelockPlusApi;
    private int WakelockPlusApiCompanion;
    private final Object[] WakelockPlusApiCompanioncodec2;

    public int IsEnabledMessageCompanion(int i) {
        switch (i) {
            case 1:
                Object[] objArr = this.WakelockPlusApiCompanioncodec2;
                int i2 = this.ColorUtils;
                this.ColorUtils = i2 + 1;
                objArr[i2] = objArr[13];
                return 0;
            case 2:
                int i3 = this.ColorUtils - this.FlutterError;
                this.ColorUtils = i3;
                this.WakelockPlusApiCompanion = i3;
                return 0;
            case 3:
                Object[] objArr2 = this.WakelockPlusApiCompanioncodec2;
                int i4 = this.WakelockPlusApiCompanion;
                this.WakelockPlusApiCompanion = i4 + 1;
                Object obj = objArr2[i4];
                objArr2[i4] = null;
                this.IsEnabledMessage = obj;
                return 0;
            case 4:
                int[] iArr = this.ToggleMessage;
                int i5 = this.WakelockPlusApiCompanion;
                this.WakelockPlusApiCompanion = i5 + 1;
                this.IsEnabledMessageCompanion = iArr[i5];
                return 0;
            case 5:
                int[] iArr2 = this.ToggleMessage;
                int i6 = this.ColorUtils;
                iArr2[i6] = iArr2[14];
                this.ColorUtils = i6 + 2;
                iArr2[i6 + 1] = iArr2[15];
                return 0;
            case 6:
                int[] iArr3 = this.ToggleMessage;
                int i7 = this.ColorUtils;
                iArr3[i7] = 2;
                this.ColorUtils = i7 + 2;
                iArr3[i7 + 1] = 2;
                return 0;
            case 7:
                int i8 = this.ColorUtils;
                int i9 = i8 - 1;
                this.ColorUtils = i9;
                int[] iArr4 = this.ToggleMessage;
                iArr4[i8 - 2] = iArr4[i8 - 2] % iArr4[i9];
                int i10 = i8 - 2;
                this.ColorUtils = i10;
                this.WakelockPlusApiCompanioncodec2[i10] = null;
                return 0;
            case 9:
                int[] iArr5 = this.ToggleMessage;
                int i11 = this.ColorUtils;
                this.ColorUtils = i11 + 1;
                iArr5[i11] = this.FlutterError;
            case 8:
                return 0;
            case 10:
                int[] iArr6 = this.ToggleMessage;
                int i12 = this.ColorUtils;
                iArr6[i12] = 37;
                this.ColorUtils = i12 + 3;
                iArr6[i12 + 2] = iArr6[i12];
                iArr6[i12 + 1] = iArr6[i12 - 1];
                return 0;
            case 11:
                int i13 = this.ColorUtils;
                int i14 = i13 - 1;
                int[] iArr7 = this.ToggleMessage;
                iArr7[i13 - 2] = iArr7[i13 - 2] | iArr7[i14];
                this.ColorUtils = i13;
                iArr7[i14] = 1;
                return 0;
            case 12:
                int i15 = this.ColorUtils;
                int i16 = i15 - 1;
                this.ColorUtils = i16;
                int[] iArr8 = this.ToggleMessage;
                iArr8[i15 - 2] = iArr8[i15 - 2] << iArr8[i16];
                return 0;
            case 13:
                int[] iArr9 = this.ToggleMessage;
                int i17 = this.ColorUtils;
                int i18 = iArr9[i17 - 1];
                iArr9[i17] = i18;
                iArr9[i17 - 1] = iArr9[i17 - 2];
                iArr9[i17 - 2] = iArr9[i17 - 3];
                iArr9[i17 - 3] = i18;
                this.WakelockPlusApiCompanioncodec2[i17] = null;
                this.ColorUtils = i17 + 2;
                iArr9[i17 + 1] = iArr9[i17 - 1];
                iArr9[i17] = iArr9[i17 - 2];
                return 0;
            case 14:
                int[] iArr10 = this.ToggleMessage;
                int i19 = this.ColorUtils;
                iArr10[i19] = -1;
                iArr10[i19 - 1] = iArr10[i19 - 1] ^ iArr10[i19];
                int i20 = i19 - 1;
                this.ColorUtils = i20;
                iArr10[i19 - 2] = iArr10[i19 - 2] & iArr10[i20];
                return 0;
            case 15:
                int[] iArr11 = this.ToggleMessage;
                int i21 = this.ColorUtils;
                int i22 = iArr11[i21 - 1];
                iArr11[i21] = i22;
                iArr11[i21 - 1] = iArr11[i21 - 2];
                iArr11[i21 - 2] = iArr11[i21 - 3];
                iArr11[i21 - 3] = i22;
                this.ColorUtils = i21;
                this.WakelockPlusApiCompanioncodec2[i21] = null;
                return 0;
            case 16:
                int[] iArr12 = this.ToggleMessage;
                int i23 = this.ColorUtils;
                int i24 = iArr12[i23 - 1];
                iArr12[i23 - 1] = iArr12[i23 - 2];
                iArr12[i23 - 2] = i24;
                iArr12[i23] = -1;
                this.ColorUtils = i23;
                iArr12[i23 - 1] = iArr12[i23] ^ iArr12[i23 - 1];
                return 0;
            case 17:
                int i25 = this.ColorUtils;
                int i26 = i25 - 1;
                this.ColorUtils = i26;
                int[] iArr13 = this.ToggleMessage;
                iArr13[i25 - 2] = iArr13[i25 - 2] & iArr13[i26];
                return 0;
            case 18:
                int i27 = this.ColorUtils;
                int i28 = i27 - 1;
                this.ColorUtils = i28;
                int[] iArr14 = this.ToggleMessage;
                iArr14[i27 - 2] = iArr14[i27 - 2] | iArr14[i28];
                return 0;
            case 19:
                int[] iArr15 = this.ToggleMessage;
                int i29 = this.ColorUtils;
                iArr15[i29 - 1] = -iArr15[i29 - 1];
                this.ColorUtils = i29 + 1;
                iArr15[i29] = iArr15[i29 - 1];
                return 0;
            case 20:
                int[] iArr16 = this.ToggleMessage;
                int i30 = this.ColorUtils;
                this.ColorUtils = i30 + 1;
                iArr16[i30] = -1;
                return 0;
            case 21:
                int i31 = this.ColorUtils;
                int[] iArr17 = this.ToggleMessage;
                iArr17[i31 - 2] = iArr17[i31 - 1] ^ iArr17[i31 - 2];
                int i32 = iArr17[i31 - 2];
                iArr17[i31 - 2] = iArr17[i31 - 3];
                iArr17[i31 - 3] = i32;
                int i33 = i31 - 2;
                this.ColorUtils = i33;
                this.WakelockPlusApiCompanioncodec2[i33] = null;
                return 0;
            case 22:
                int i34 = this.ColorUtils;
                int i35 = i34 - 1;
                this.ColorUtils = i35;
                int[] iArr18 = this.ToggleMessage;
                iArr18[i34 - 2] = iArr18[i34 - 2] - iArr18[i35];
                return 0;
            case 23:
                int[] iArr19 = this.ToggleMessage;
                int i36 = this.ColorUtils;
                iArr19[i36] = 1;
                this.ColorUtils = i36;
                iArr19[i36 - 1] = iArr19[i36 - 1] - iArr19[i36];
                return 0;
            case 24:
                int[] iArr20 = this.ToggleMessage;
                int i37 = this.ColorUtils;
                this.ColorUtils = i37 + 1;
                iArr20[i37] = iArr20[i37 - 1];
                return 0;
            case 25:
                int[] iArr21 = this.ToggleMessage;
                int i38 = this.ColorUtils;
                this.ColorUtils = i38 + 1;
                iArr21[i38] = 128;
                return 0;
            case 26:
                int i39 = this.ColorUtils;
                int i40 = i39 - 1;
                this.ColorUtils = i40;
                int[] iArr22 = this.ToggleMessage;
                iArr22[i39 - 2] = iArr22[i39 - 2] % iArr22[i40];
                return 0;
            case 27:
                int[] iArr23 = this.ToggleMessage;
                int i41 = this.ColorUtils;
                iArr23[i41] = 2;
                this.ColorUtils = i41;
                iArr23[i41 - 1] = iArr23[i41 - 1] % iArr23[i41];
                return 0;
            case 28:
                int i42 = this.ColorUtils - 1;
                this.ColorUtils = i42;
                this.IsEnabledMessageCompanion = this.ToggleMessage[i42] != 0 ? 0 : 1;
                return 0;
            case 29:
                Object[] objArr3 = this.WakelockPlusApiCompanioncodec2;
                int i43 = this.ColorUtils;
                Object obj2 = objArr3[i43 - 1];
                objArr3[i43 - 1] = null;
                this.IsEnabledMessage = obj2;
                return 0;
            case 30:
                int[] iArr24 = this.ToggleMessage;
                int i44 = this.ColorUtils;
                this.ColorUtils = i44 + 1;
                iArr24[i44] = 20;
                return 0;
            case 31:
                int[] iArr25 = this.ToggleMessage;
                int i45 = this.ColorUtils;
                iArr25[i45] = 0;
                this.ColorUtils = i45;
                iArr25[i45 - 1] = iArr25[i45 - 1] / iArr25[i45];
                return 0;
            case 32:
                int i46 = this.ColorUtils - 1;
                this.ColorUtils = i46;
                this.WakelockPlusApiCompanioncodec2[i46] = null;
                return 0;
            case 33:
                int[] iArr26 = this.ToggleMessage;
                int i47 = this.ColorUtils;
                iArr26[i47] = 19;
                this.ColorUtils = i47 + 3;
                iArr26[i47 + 2] = iArr26[i47];
                iArr26[i47 + 1] = iArr26[i47 - 1];
                return 0;
            case 34:
                int[] iArr27 = this.ToggleMessage;
                int i48 = this.ColorUtils;
                iArr27[i48 + 1] = iArr27[i48 - 1];
                iArr27[i48] = iArr27[i48 - 2];
                this.ColorUtils = i48 + 3;
                iArr27[i48 + 2] = -1;
                return 0;
            case 35:
                int i49 = this.ColorUtils;
                int[] iArr28 = this.ToggleMessage;
                iArr28[i49 - 2] = iArr28[i49 - 1] ^ iArr28[i49 - 2];
                iArr28[i49 - 3] = iArr28[i49 - 2] ^ iArr28[i49 - 3];
                int i50 = i49 - 3;
                this.ColorUtils = i50;
                this.WakelockPlusApiCompanioncodec2[i50] = null;
                return 0;
            case 36:
                int i51 = this.ColorUtils;
                int i52 = i51 - 1;
                int[] iArr29 = this.ToggleMessage;
                iArr29[i51 - 2] = iArr29[i51 - 2] & iArr29[i52];
                int i53 = iArr29[i51 - 2];
                iArr29[i52] = i53;
                iArr29[i51 - 2] = iArr29[i51 - 3];
                iArr29[i51 - 3] = iArr29[i51 - 4];
                iArr29[i51 - 4] = i53;
                int i54 = i51 - 1;
                this.ColorUtils = i54;
                this.WakelockPlusApiCompanioncodec2[i54] = null;
                return 0;
            case 37:
                int i55 = this.ColorUtils;
                int i56 = i55 - 1;
                int[] iArr30 = this.ToggleMessage;
                iArr30[i55 - 2] = iArr30[i55 - 2] | iArr30[i56];
                iArr30[i56] = iArr30[i55 - 2];
                this.ColorUtils = i55 + 1;
                iArr30[i55] = -1;
                return 0;
            case 38:
                int[] iArr31 = this.ToggleMessage;
                int i57 = this.ColorUtils;
                this.ColorUtils = i57 + 1;
                iArr31[i57] = 1;
                return 0;
            case 39:
                int i58 = this.ColorUtils;
                int i59 = i58 - 1;
                int[] iArr32 = this.ToggleMessage;
                iArr32[i58 - 2] = iArr32[i58 - 2] - iArr32[i59];
                iArr32[i59] = iArr32[i58 - 2];
                this.ColorUtils = i58 + 1;
                iArr32[i58] = 128;
                return 0;
            case 40:
                int i60 = this.ColorUtils - 1;
                this.ColorUtils = i60;
                this.IsEnabledMessageCompanion = this.ToggleMessage[i60] == 0 ? 0 : 1;
                return 0;
            case 41:
                Object[] objArr4 = this.WakelockPlusApiCompanioncodec2;
                int i61 = this.ColorUtils;
                objArr4[i61] = objArr4[13];
                int[] iArr33 = this.ToggleMessage;
                this.ColorUtils = i61 + 2;
                iArr33[i61 + 1] = iArr33[14];
                return 0;
            case 42:
                int[] iArr34 = this.ToggleMessage;
                int i62 = this.ColorUtils;
                this.ColorUtils = i62 + 1;
                iArr34[i62] = iArr34[15];
                return 0;
            case 43:
                Object[] objArr5 = this.WakelockPlusApiCompanioncodec2;
                int i63 = this.ColorUtils;
                this.ColorUtils = i63 + 1;
                objArr5[i63] = null;
                return 0;
            case 44:
                int[] iArr35 = this.ToggleMessage;
                int i64 = this.ColorUtils - 1;
                this.ColorUtils = i64;
                this.IsEnabledMessageCompanion = iArr35[i64];
                return 0;
            case 45:
                int[] iArr36 = this.ToggleMessage;
                int i65 = this.ColorUtils;
                this.ColorUtils = i65 + 1;
                iArr36[i65] = 83;
                return 0;
            case 46:
                int[] iArr37 = this.ToggleMessage;
                int i66 = this.ColorUtils;
                this.ColorUtils = i66 + 1;
                iArr37[i66] = 12;
                return 0;
            case 47:
                int[] iArr38 = this.ToggleMessage;
                int i67 = this.ColorUtils;
                this.ColorUtils = i67 + 1;
                iArr38[i67] = 0;
                return 0;
            case 48:
                for (int i68 = this.ColorUtils - 1; i68 >= 0; i68--) {
                    this.WakelockPlusApiCompanioncodec2[i68] = null;
                }
                Object[] objArr6 = this.WakelockPlusApiCompanioncodec2;
                this.ColorUtils = 1;
                objArr6[0] = this.ColorUtilsCompanion;
                return 0;
            case 49:
                int[] iArr39 = this.ToggleMessage;
                int i69 = this.ColorUtils;
                this.ColorUtils = i69 + 1;
                iArr39[i69] = 2;
                return 0;
            case 50:
                int[] iArr40 = this.ToggleMessage;
                int i70 = this.ColorUtils;
                iArr40[i70] = 2;
                this.ColorUtils = i70;
                iArr40[i70 - 1] = iArr40[i70 - 1] % iArr40[i70];
                int i71 = i70 - 1;
                this.ColorUtils = i71;
                this.WakelockPlusApiCompanioncodec2[i71] = null;
                return 0;
            case 51:
                Object[] objArr7 = this.WakelockPlusApiCompanioncodec2;
                int i72 = this.ColorUtils;
                this.ColorUtils = i72 + 1;
                objArr7[i72] = this.ColorUtilsCompanion;
                return 0;
            case 52:
                Object[] objArr8 = this.WakelockPlusApiCompanioncodec2;
                int i73 = this.ColorUtils;
                objArr8[i73] = objArr8[13];
                int[] iArr41 = this.ToggleMessage;
                iArr41[i73 + 1] = iArr41[14];
                this.ColorUtils = i73 + 3;
                iArr41[i73 + 2] = iArr41[15];
                return 0;
            case 53:
                int[] iArr42 = this.ToggleMessage;
                int i74 = this.ColorUtils;
                iArr42[i74] = 55;
                iArr42[i74] = -iArr42[i74];
                this.ColorUtils = i74 + 3;
                iArr42[i74 + 2] = iArr42[i74];
                iArr42[i74 + 1] = iArr42[i74 - 1];
                return 0;
            case 54:
                int[] iArr43 = this.ToggleMessage;
                int i75 = this.ColorUtils;
                iArr43[i75 - 1] = -iArr43[i75 - 1];
                return 0;
            case 55:
                int[] iArr44 = this.ToggleMessage;
                int i76 = this.ColorUtils;
                iArr44[i76 + 1] = iArr44[i76 - 1];
                iArr44[i76] = iArr44[i76 - 2];
                int i77 = i76 + 1;
                iArr44[i76] = iArr44[i76] & iArr44[i77];
                this.ColorUtils = i76 + 2;
                iArr44[i77] = -1;
                return 0;
            case 56:
                int i78 = this.ColorUtils;
                int i79 = i78 - 1;
                this.ColorUtils = i79;
                int[] iArr45 = this.ToggleMessage;
                iArr45[i78 - 2] = iArr45[i78 - 2] ^ iArr45[i79];
                return 0;
            case 57:
                int[] iArr46 = this.ToggleMessage;
                int i80 = this.ColorUtils;
                this.ColorUtils = i80 + 1;
                int i81 = iArr46[i80 - 1];
                iArr46[i80] = i81;
                iArr46[i80 - 1] = iArr46[i80 - 2];
                iArr46[i80 - 2] = iArr46[i80 - 3];
                iArr46[i80 - 3] = i81;
                return 0;
            case 58:
                int i82 = this.ColorUtils;
                this.WakelockPlusApiCompanioncodec2[i82 - 1] = null;
                int i83 = i82 - 2;
                this.ColorUtils = i83;
                int[] iArr47 = this.ToggleMessage;
                iArr47[i82 - 3] = iArr47[i82 - 3] | iArr47[i83];
                return 0;
            case 59:
                int[] iArr48 = this.ToggleMessage;
                int i84 = this.ColorUtils;
                iArr48[i84 - 1] = -iArr48[i84 - 1];
                this.ColorUtils = i84 + 2;
                iArr48[i84 + 1] = iArr48[i84 - 1];
                iArr48[i84] = iArr48[i84 - 2];
                return 0;
            case 60:
                int i85 = this.ColorUtils;
                int[] iArr49 = this.ToggleMessage;
                iArr49[i85 - 2] = iArr49[i85 - 1] ^ iArr49[i85 - 2];
                int i86 = i85 - 2;
                this.ColorUtils = i86;
                iArr49[i85 - 3] = iArr49[i85 - 3] ^ iArr49[i86];
                return 0;
            case 61:
                int i87 = this.ColorUtils;
                this.WakelockPlusApiCompanioncodec2[i87 - 1] = null;
                int i88 = i87 - 2;
                this.ColorUtils = i88;
                int[] iArr50 = this.ToggleMessage;
                iArr50[i87 - 3] = iArr50[i87 - 3] & iArr50[i88];
                return 0;
            case 62:
                int i89 = this.ColorUtils;
                int[] iArr51 = this.ToggleMessage;
                iArr51[i89 - 2] = iArr51[i89 - 2] << iArr51[i89 - 1];
                int i90 = i89 - 2;
                iArr51[i89 - 3] = iArr51[i89 - 3] + iArr51[i90];
                this.ColorUtils = i89 - 1;
                iArr51[i90] = iArr51[i89 - 3];
                return 0;
            case 63:
                int[] iArr52 = this.ToggleMessage;
                int i91 = this.ColorUtils;
                iArr52[i91] = 128;
                this.ColorUtils = i91;
                iArr52[i91 - 1] = iArr52[i91 - 1] % iArr52[i91];
                return 0;
            case 64:
                int[] iArr53 = this.ToggleMessage;
                int i92 = this.ColorUtils;
                this.ColorUtils = i92 + 1;
                iArr53[i92] = 8;
                return 0;
            case 65:
                int[] iArr54 = this.ToggleMessage;
                int i93 = this.ColorUtils;
                this.ColorUtils = i93 + 1;
                iArr54[i93] = 0;
                return 0;
            case 66:
                int i94 = this.ColorUtils;
                int i95 = i94 - 1;
                this.ColorUtils = i95;
                int[] iArr55 = this.ToggleMessage;
                iArr55[i94 - 2] = iArr55[i94 - 2] / iArr55[i95];
                return 0;
            case 67:
                int[] iArr56 = this.ToggleMessage;
                int i96 = this.ColorUtils;
                this.ColorUtils = i96 + 1;
                iArr56[i96] = 119;
                return 0;
            case 68:
                int i97 = this.ColorUtils;
                int i98 = i97 - 1;
                this.ColorUtils = i98;
                int[] iArr57 = this.ToggleMessage;
                iArr57[i97 - 2] = iArr57[i97 - 2] + iArr57[i98];
                return 0;
            case 69:
                int[] iArr58 = this.ToggleMessage;
                int i99 = this.ColorUtils;
                iArr58[i99] = 91;
                iArr58[i99 + 1] = 0;
                int i100 = i99 + 1;
                this.ColorUtils = i100;
                iArr58[i99] = iArr58[i99] / iArr58[i100];
                return 0;
            case 70:
                int i101 = this.ColorUtils;
                int i102 = i101 - 2;
                this.ColorUtils = i102;
                int[] iArr59 = this.ToggleMessage;
                this.IsEnabledMessageCompanion = iArr59[i102] == iArr59[i101 - 1] ? 0 : 1;
                return 0;
            case 71:
                int[] iArr60 = this.ToggleMessage;
                int i103 = this.ColorUtils;
                this.ColorUtils = i103 + 1;
                iArr60[i103] = iArr60[16];
                return 0;
            case 72:
                int i104 = this.ColorUtils - 1;
                this.ColorUtils = i104;
                int[] iArr61 = this.ToggleMessage;
                iArr61[17] = iArr61[i104];
                return 0;
            case 73:
                int[] iArr62 = this.ToggleMessage;
                int i105 = this.ColorUtils;
                iArr62[i105] = 0;
                this.ColorUtils = i105;
                iArr62[17] = iArr62[i105];
                return 0;
            case 74:
                Object[] objArr9 = this.WakelockPlusApiCompanioncodec2;
                int i106 = this.ColorUtils;
                objArr9[i106] = objArr9[14];
                int[] iArr63 = this.ToggleMessage;
                iArr63[i106 + 1] = 0;
                this.ColorUtils = i106 + 3;
                iArr63[i106 + 2] = 0;
                return 0;
            case 75:
                int[] iArr64 = this.ToggleMessage;
                int i107 = this.ColorUtils;
                iArr64[i107] = 0;
                iArr64[i107 + 1] = iArr64[17];
                this.ColorUtils = i107 + 3;
                iArr64[i107 + 2] = 0;
                return 0;
            case 76:
                int[] iArr65 = this.ToggleMessage;
                int i108 = this.ColorUtils;
                iArr65[i108] = 0;
                this.ColorUtils = i108 + 2;
                iArr65[i108 + 1] = 239;
                return 0;
            case 77:
                int[] iArr66 = this.ToggleMessage;
                int i109 = this.ColorUtils;
                this.ColorUtils = i109 + 1;
                iArr66[i109] = 75;
                return 0;
            case 78:
                int[] iArr67 = this.ToggleMessage;
                int i110 = this.ColorUtils;
                iArr67[i110 + 1] = iArr67[i110 - 1];
                iArr67[i110] = iArr67[i110 - 2];
                iArr67[i110 + 3] = iArr67[i110 + 1];
                iArr67[i110 + 2] = iArr67[i110];
                int i111 = i110 + 3;
                this.ColorUtils = i111;
                iArr67[i110 + 2] = iArr67[i110 + 2] ^ iArr67[i111];
                return 0;
            case 79:
                int[] iArr68 = this.ToggleMessage;
                int i112 = this.ColorUtils;
                int i113 = iArr68[i112 - 1];
                iArr68[i112] = i113;
                iArr68[i112 - 1] = iArr68[i112 - 2];
                iArr68[i112 - 2] = iArr68[i112 - 3];
                iArr68[i112 - 3] = i113;
                this.WakelockPlusApiCompanioncodec2[i112] = null;
                int i114 = i112 - 1;
                this.ColorUtils = i114;
                iArr68[i112 - 2] = iArr68[i112 - 2] & iArr68[i114];
                return 0;
            case 80:
                int[] iArr69 = this.ToggleMessage;
                int i115 = this.ColorUtils;
                iArr69[i115] = 1;
                this.ColorUtils = i115;
                iArr69[i115 - 1] = iArr69[i115 - 1] << iArr69[i115];
                return 0;
            case 81:
                int i116 = this.ColorUtils;
                int i117 = i116 - 1;
                int[] iArr70 = this.ToggleMessage;
                iArr70[i116 - 2] = iArr70[i116 - 2] & iArr70[i117];
                iArr70[i117] = -1;
                int i118 = i116 - 1;
                this.ColorUtils = i118;
                iArr70[i116 - 2] = iArr70[i116 - 2] ^ iArr70[i118];
                return 0;
            case 82:
                int i119 = this.ColorUtils;
                int[] iArr71 = this.ToggleMessage;
                iArr71[i119 - 2] = iArr71[i119 - 1] | iArr71[i119 - 2];
                int i120 = i119 - 2;
                this.ColorUtils = i120;
                iArr71[i119 - 3] = iArr71[i119 - 3] & iArr71[i120];
                return 0;
            case 83:
                int[] iArr72 = this.ToggleMessage;
                int i121 = this.ColorUtils;
                iArr72[i121 - 1] = -iArr72[i121 - 1];
                iArr72[i121 + 1] = iArr72[i121 - 1];
                iArr72[i121] = iArr72[i121 - 2];
                int i122 = i121 + 1;
                this.ColorUtils = i122;
                iArr72[i121] = iArr72[i122] & iArr72[i121];
                return 0;
            case 84:
                int i123 = this.ColorUtils;
                int[] iArr73 = this.ToggleMessage;
                iArr73[i123 - 2] = iArr73[i123 - 1] | iArr73[i123 - 2];
                int i124 = i123 - 2;
                this.ColorUtils = i124;
                iArr73[i123 - 3] = iArr73[i123 - 3] + iArr73[i124];
                return 0;
            case 85:
                int[] iArr74 = this.ToggleMessage;
                int i125 = this.ColorUtils;
                iArr74[i125] = iArr74[i125 - 1];
                iArr74[i125 + 1] = 128;
                int i126 = i125 + 1;
                this.ColorUtils = i126;
                iArr74[i125] = iArr74[i125] % iArr74[i126];
                return 0;
            case 86:
                int[] iArr75 = this.ToggleMessage;
                int i127 = this.ColorUtils;
                iArr75[i127] = 59;
                iArr75[i127] = -iArr75[i127];
                this.ColorUtils = i127 + 3;
                iArr75[i127 + 2] = iArr75[i127];
                iArr75[i127 + 1] = iArr75[i127 - 1];
                return 0;
            case 87:
                int[] iArr76 = this.ToggleMessage;
                int i128 = this.ColorUtils;
                iArr76[i128 - 1] = -iArr76[i128 - 1];
                int i129 = i128 - 1;
                this.ColorUtils = i129;
                iArr76[i128 - 2] = iArr76[i128 - 2] & iArr76[i129];
                return 0;
            case 88:
                int[] iArr77 = this.ToggleMessage;
                int i130 = this.ColorUtils;
                iArr77[i130] = iArr77[i130 - 1];
                this.ColorUtils = i130 + 2;
                iArr77[i130 + 1] = 128;
                return 0;
            case 89:
                int[] iArr78 = this.ToggleMessage;
                int i131 = this.ColorUtils;
                iArr78[i131] = 3;
                this.ColorUtils = i131 + 2;
                iArr78[i131 + 1] = 2;
                iArr78[i131 + 1] = -iArr78[i131 + 1];
                return 0;
            case 90:
                int[] iArr79 = this.ToggleMessage;
                int i132 = this.ColorUtils;
                iArr79[i132 + 1] = iArr79[i132 - 1];
                iArr79[i132] = iArr79[i132 - 2];
                iArr79[i132 + 1] = -iArr79[i132 + 1];
                this.ColorUtils = i132 + 4;
                iArr79[i132 + 3] = iArr79[i132 + 1];
                iArr79[i132 + 2] = iArr79[i132];
                return 0;
            case 91:
                int i133 = this.ColorUtils;
                int i134 = i133 - 1;
                this.ColorUtils = i134;
                this.WakelockPlusApiCompanioncodec2[i134] = null;
                int[] iArr80 = this.ToggleMessage;
                int i135 = iArr80[i133 - 2];
                iArr80[i133 - 2] = iArr80[i133 - 3];
                iArr80[i133 - 3] = i135;
                return 0;
            case 92:
                int i136 = this.ColorUtils;
                int[] iArr81 = this.ToggleMessage;
                iArr81[i136 - 2] = iArr81[i136 - 1] ^ iArr81[i136 - 2];
                iArr81[i136 - 3] = iArr81[i136 - 2] & iArr81[i136 - 3];
                int i137 = i136 - 3;
                this.ColorUtils = i137;
                iArr81[i136 - 4] = iArr81[i136 - 4] | iArr81[i137];
                return 0;
            case 93:
                int[] iArr82 = this.ToggleMessage;
                int i138 = this.ColorUtils;
                iArr82[i138 - 1] = -iArr82[i138 - 1];
                iArr82[i138 + 1] = iArr82[i138 - 1];
                iArr82[i138] = iArr82[i138 - 2];
                this.ColorUtils = i138 + 3;
                iArr82[i138 + 2] = -1;
                return 0;
            case 94:
                int[] iArr83 = this.ToggleMessage;
                int i139 = this.ColorUtils;
                iArr83[i139] = 1;
                this.ColorUtils = i139;
                iArr83[i139 - 1] = iArr83[i139 - 1] << iArr83[i139];
                iArr83[i139 - 1] = -iArr83[i139 - 1];
                return 0;
            case 95:
                int[] iArr84 = this.ToggleMessage;
                int i140 = this.ColorUtils;
                this.ColorUtils = i140 + 2;
                iArr84[i140 + 1] = iArr84[i140 - 1];
                iArr84[i140] = iArr84[i140 - 2];
                iArr84[i140 + 1] = -iArr84[i140 + 1];
                return 0;
            case 96:
                int i141 = this.ColorUtils;
                int i142 = i141 - 1;
                int[] iArr85 = this.ToggleMessage;
                iArr85[i141 - 2] = iArr85[i141 - 2] << iArr85[i142];
                this.ColorUtils = i141;
                int i143 = iArr85[i141 - 2];
                iArr85[i142] = i143;
                iArr85[i141 - 2] = iArr85[i141 - 3];
                iArr85[i141 - 3] = iArr85[i141 - 4];
                iArr85[i141 - 4] = i143;
                return 0;
            case 97:
                int[] iArr86 = this.ToggleMessage;
                int i144 = this.ColorUtils;
                iArr86[i144 - 1] = -iArr86[i144 - 1];
                iArr86[i144 - 2] = iArr86[i144 - 1] ^ iArr86[i144 - 2];
                int i145 = i144 - 2;
                this.ColorUtils = i145;
                iArr86[i144 - 3] = iArr86[i144 - 3] - iArr86[i145];
                return 0;
            case 98:
                int[] iArr87 = this.ToggleMessage;
                int i146 = this.ColorUtils;
                iArr87[i146] = 57;
                iArr87[i146] = -iArr87[i146];
                this.ColorUtils = i146 + 3;
                iArr87[i146 + 2] = iArr87[i146];
                iArr87[i146 + 1] = iArr87[i146 - 1];
                return 0;
            case 99:
                int[] iArr88 = this.ToggleMessage;
                int i147 = this.ColorUtils;
                iArr88[i147 - 1] = -iArr88[i147 - 1];
                int i148 = i147 - 1;
                iArr88[i147 - 2] = iArr88[i147 - 2] | iArr88[i148];
                this.ColorUtils = i147;
                iArr88[i148] = 1;
                return 0;
            case 100:
                int i149 = this.ColorUtils;
                this.WakelockPlusApiCompanioncodec2[i149 - 1] = null;
                int[] iArr89 = this.ToggleMessage;
                iArr89[i149 - 2] = -iArr89[i149 - 2];
                int i150 = i149 - 2;
                this.ColorUtils = i150;
                iArr89[i149 - 3] = iArr89[i149 - 3] ^ iArr89[i150];
                return 0;
            case 101:
                int[] iArr90 = this.ToggleMessage;
                int i151 = this.ColorUtils;
                this.ColorUtils = i151 + 1;
                iArr90[i151] = 27;
                return 0;
            case 102:
                int i152 = this.ColorUtils;
                int i153 = i152 - 1;
                int[] iArr91 = this.ToggleMessage;
                iArr91[i152 - 2] = iArr91[i152 - 2] ^ iArr91[i153];
                int i154 = iArr91[i152 - 2];
                iArr91[i153] = i154;
                iArr91[i152 - 2] = iArr91[i152 - 3];
                iArr91[i152 - 3] = iArr91[i152 - 4];
                iArr91[i152 - 4] = i154;
                int i155 = i152 - 1;
                this.ColorUtils = i155;
                this.WakelockPlusApiCompanioncodec2[i155] = null;
                return 0;
            case 103:
                int[] iArr92 = this.ToggleMessage;
                int i156 = this.ColorUtils;
                iArr92[i156] = 1;
                this.ColorUtils = i156;
                iArr92[17] = iArr92[i156];
                return 0;
            case 104:
                int[] iArr93 = this.ToggleMessage;
                int i157 = this.ColorUtils;
                this.ColorUtils = i157 + 1;
                iArr93[i157] = 123;
                iArr93[i157] = -iArr93[i157];
                return 0;
            case 105:
                int[] iArr94 = this.ToggleMessage;
                int i158 = this.ColorUtils;
                this.ColorUtils = i158 + 2;
                iArr94[i158 + 1] = iArr94[i158 - 1];
                iArr94[i158] = iArr94[i158 - 2];
                return 0;
            case 106:
                int i159 = this.ColorUtils;
                int[] iArr95 = this.ToggleMessage;
                iArr95[i159 - 2] = iArr95[i159 - 1] ^ iArr95[i159 - 2];
                int i160 = i159 - 2;
                iArr95[i159 - 3] = iArr95[i159 - 3] & iArr95[i160];
                this.ColorUtils = i159 - 1;
                int i161 = iArr95[i159 - 3];
                iArr95[i160] = i161;
                iArr95[i159 - 3] = iArr95[i159 - 4];
                iArr95[i159 - 4] = iArr95[i159 - 5];
                iArr95[i159 - 5] = i161;
                return 0;
            case 107:
                int i162 = this.ColorUtils;
                int[] iArr96 = this.ToggleMessage;
                iArr96[i162 - 2] = iArr96[i162 - 1] ^ iArr96[i162 - 2];
                int i163 = i162 - 2;
                this.ColorUtils = i163;
                iArr96[i162 - 3] = iArr96[i162 - 3] & iArr96[i163];
                return 0;
            case 108:
                int i164 = this.ColorUtils;
                int i165 = i164 - 1;
                int[] iArr97 = this.ToggleMessage;
                iArr97[i164 - 2] = iArr97[i164 - 2] | iArr97[i165];
                int i166 = iArr97[i164 - 2];
                iArr97[i165] = i166;
                iArr97[i164 - 2] = iArr97[i164 - 3];
                iArr97[i164 - 3] = iArr97[i164 - 4];
                iArr97[i164 - 4] = i166;
                int i167 = i164 - 1;
                this.ColorUtils = i167;
                this.WakelockPlusApiCompanioncodec2[i167] = null;
                return 0;
            case 109:
                int i168 = this.ColorUtils;
                int[] iArr98 = this.ToggleMessage;
                iArr98[i168 - 2] = iArr98[i168 - 1] ^ iArr98[i168 - 2];
                this.WakelockPlusApiCompanioncodec2[i168 - 2] = null;
                int i169 = i168 - 3;
                this.ColorUtils = i169;
                iArr98[i168 - 4] = iArr98[i168 - 4] & iArr98[i169];
                return 0;
            case 110:
                int[] iArr99 = this.ToggleMessage;
                int i170 = this.ColorUtils;
                iArr99[i170 - 1] = -iArr99[i170 - 1];
                this.ColorUtils = i170 + 2;
                iArr99[i170 + 1] = iArr99[i170 - 1];
                iArr99[i170] = iArr99[i170 - 2];
                iArr99[i170 + 1] = -iArr99[i170 + 1];
                return 0;
            case 111:
                Object[] objArr10 = this.WakelockPlusApiCompanioncodec2;
                int i171 = this.ColorUtils;
                this.ColorUtils = i171 + 1;
                objArr10[i171] = null;
                int[] iArr100 = this.ToggleMessage;
                Object obj3 = objArr10[i171];
                objArr10[i171] = null;
                iArr100[i171] = ((int[]) obj3).length;
                return 0;
            case 112:
                int[] iArr101 = this.ToggleMessage;
                int i172 = this.ColorUtils;
                iArr101[i172] = 121;
                this.ColorUtils = i172 + 3;
                iArr101[i172 + 2] = iArr101[i172];
                iArr101[i172 + 1] = iArr101[i172 - 1];
                return 0;
            case 113:
                int i173 = this.ColorUtils;
                int[] iArr102 = this.ToggleMessage;
                iArr102[i173 - 2] = iArr102[i173 - 1] & iArr102[i173 - 2];
                int i174 = i173 - 2;
                iArr102[i173 - 3] = iArr102[i173 - 3] | iArr102[i174];
                this.ColorUtils = i173 - 1;
                iArr102[i174] = 1;
                return 0;
            case 114:
                int i175 = this.ColorUtils;
                int i176 = i175 - 1;
                int[] iArr103 = this.ToggleMessage;
                iArr103[i175 - 2] = iArr103[i175 - 2] & iArr103[i176];
                this.ColorUtils = i175;
                int i177 = iArr103[i175 - 2];
                iArr103[i176] = i177;
                iArr103[i175 - 2] = iArr103[i175 - 3];
                iArr103[i175 - 3] = iArr103[i175 - 4];
                iArr103[i175 - 4] = i177;
                return 0;
            case 115:
                int[] iArr104 = this.ToggleMessage;
                int i178 = this.ColorUtils;
                Object[] objArr11 = this.WakelockPlusApiCompanioncodec2;
                Object obj4 = objArr11[i178 - 1];
                objArr11[i178 - 1] = null;
                iArr104[i178 - 1] = ((int[]) obj4).length;
                return 0;
            case 116:
                int[] iArr105 = this.ToggleMessage;
                int i179 = this.ColorUtils;
                this.ColorUtils = i179 + 1;
                iArr105[i179] = 99;
                return 0;
            case 117:
                int[] iArr106 = this.ToggleMessage;
                int i180 = this.ColorUtils;
                this.ColorUtils = i180 + 1;
                iArr106[i180] = 82;
                return 0;
            case 118:
                int[] iArr107 = this.ToggleMessage;
                int i181 = this.ColorUtils;
                this.ColorUtils = i181 + 1;
                iArr107[i181] = 69;
                return 0;
            case 119:
                int[] iArr108 = this.ToggleMessage;
                int i182 = this.ColorUtils;
                this.ColorUtils = i182 + 1;
                iArr108[i182] = 86;
                return 0;
            case 120:
                int[] iArr109 = this.ToggleMessage;
                int i183 = this.ColorUtils;
                this.ColorUtils = i183 + 1;
                iArr109[i183] = 40;
                return 0;
            case 121:
                int[] iArr110 = this.ToggleMessage;
                int i184 = this.ColorUtils;
                this.ColorUtils = i184 + 1;
                iArr110[i184] = 97;
                return 0;
            case 122:
                int[] iArr111 = this.ToggleMessage;
                int i185 = this.ColorUtils;
                this.ColorUtils = i185 + 1;
                iArr111[i185] = 50;
                return 0;
            case 123:
                int[] iArr112 = this.ToggleMessage;
                int i186 = this.ColorUtils;
                this.ColorUtils = i186 + 1;
                iArr112[i186] = 43;
                return 0;
            case 124:
                Object[] objArr12 = this.WakelockPlusApiCompanioncodec2;
                int i187 = this.ColorUtils;
                this.ColorUtils = i187 + 1;
                objArr12[i187] = objArr12[14];
                return 0;
            case 125:
                Object[] objArr13 = this.WakelockPlusApiCompanioncodec2;
                int i188 = this.ColorUtils;
                this.ColorUtils = i188 + 1;
                objArr13[i188] = objArr13[15];
                return 0;
            case 126:
                int i189 = this.ColorUtils;
                int i190 = i189 - 1;
                int[] iArr113 = this.ToggleMessage;
                iArr113[i189 - 2] = iArr113[i189 - 2] + iArr113[i190];
                iArr113[i190] = iArr113[i189 - 2];
                this.ColorUtils = i189 + 1;
                iArr113[i189] = 128;
                return 0;
            case 127:
                int[] iArr114 = this.ToggleMessage;
                int i191 = this.ColorUtils;
                this.ColorUtils = i191 + 1;
                iArr114[i191] = 17;
                return 0;
            case 128:
                int i192 = this.ColorUtils;
                int[] iArr115 = this.ToggleMessage;
                iArr115[i192 - 2] = iArr115[i192 - 1] ^ iArr115[i192 - 2];
                int i193 = i192 - 2;
                this.ColorUtils = i193;
                this.WakelockPlusApiCompanioncodec2[i193] = null;
                return 0;
            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                int i194 = this.ColorUtils;
                this.WakelockPlusApiCompanioncodec2[i194 - 1] = null;
                int i195 = i194 - 2;
                int[] iArr116 = this.ToggleMessage;
                iArr116[i194 - 3] = iArr116[i194 - 3] | iArr116[i195];
                this.ColorUtils = i194;
                iArr116[i194 - 1] = iArr116[i194 - 3];
                iArr116[i195] = iArr116[i194 - 4];
                return 0;
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                int i196 = this.ColorUtils;
                int i197 = i196 - 1;
                int[] iArr117 = this.ToggleMessage;
                iArr117[i196 - 2] = iArr117[i196 - 2] & iArr117[i197];
                iArr117[i197] = 1;
                int i198 = i196 - 1;
                this.ColorUtils = i198;
                iArr117[i196 - 2] = iArr117[i196 - 2] << iArr117[i198];
                return 0;
            case 131:
                int[] iArr118 = this.ToggleMessage;
                int i199 = this.ColorUtils;
                this.ColorUtils = i199 + 1;
                iArr118[i199] = 35;
                return 0;
            default:
                return i;
        }
    }

    public IsEnabledMessage(Object obj, Object obj2, Object obj3) {
        this.ToggleMessage = new int[18];
        this.ToggleMessageCompanion = new long[18];
        this.WakelockPlusApi = new float[18];
        this.Messages_gKt = new double[18];
        Object[] objArr = new Object[18];
        this.WakelockPlusApiCompanioncodec2 = objArr;
        objArr[13] = obj;
        objArr[14] = obj2;
        objArr[15] = obj3;
        this.ColorUtils = 0;
        this.WakelockPlusApiCompanion = -1;
    }

    public IsEnabledMessage(Object obj, Object obj2, int i, int i2) {
        int[] iArr = new int[18];
        this.ToggleMessage = iArr;
        this.ToggleMessageCompanion = new long[18];
        this.WakelockPlusApi = new float[18];
        this.Messages_gKt = new double[18];
        Object[] objArr = new Object[18];
        this.WakelockPlusApiCompanioncodec2 = objArr;
        objArr[13] = obj;
        objArr[14] = obj2;
        iArr[15] = i;
        iArr[16] = i2;
        this.ColorUtils = 0;
        this.WakelockPlusApiCompanion = -1;
    }

    public IsEnabledMessage(Object obj, int i, int i2) {
        int[] iArr = new int[18];
        this.ToggleMessage = iArr;
        this.ToggleMessageCompanion = new long[18];
        this.WakelockPlusApi = new float[18];
        this.Messages_gKt = new double[18];
        Object[] objArr = new Object[18];
        this.WakelockPlusApiCompanioncodec2 = objArr;
        objArr[13] = obj;
        iArr[14] = i;
        iArr[15] = i2;
        this.ColorUtils = 0;
        this.WakelockPlusApiCompanion = -1;
    }
}
