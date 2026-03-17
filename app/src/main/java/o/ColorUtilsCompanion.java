package o;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes7.dex */
public class ColorUtilsCompanion {
    public int ColorUtils;
    public Object ColorUtilsCompanion;
    public int FlutterError;
    private int IsEnabledMessage;
    public Object IsEnabledMessageCompanion;
    private final double[] Messages_gKt;
    private final long[] ToggleMessage;
    private final int[] ToggleMessageCompanion;
    private final float[] WakelockPlusApi;
    private final Object[] WakelockPlusApiCodec;
    private int WakelockPlusApiCompanion;

    public int FlutterError(int i) {
        switch (i) {
            case 1:
                Object[] objArr = this.WakelockPlusApiCodec;
                int i2 = this.IsEnabledMessage;
                this.IsEnabledMessage = i2 + 1;
                objArr[i2] = objArr[11];
                return 0;
            case 2:
                int i3 = this.IsEnabledMessage - this.FlutterError;
                this.IsEnabledMessage = i3;
                this.WakelockPlusApiCompanion = i3;
                return 0;
            case 3:
                Object[] objArr2 = this.WakelockPlusApiCodec;
                int i4 = this.WakelockPlusApiCompanion;
                this.WakelockPlusApiCompanion = i4 + 1;
                Object obj = objArr2[i4];
                objArr2[i4] = null;
                this.ColorUtilsCompanion = obj;
                return 0;
            case 4:
                int[] iArr = this.ToggleMessageCompanion;
                int i5 = this.IsEnabledMessage;
                this.IsEnabledMessage = i5 + 1;
                iArr[i5] = 2;
                return 0;
            case 5:
                int i6 = this.IsEnabledMessage;
                int i7 = i6 - 1;
                this.IsEnabledMessage = i7;
                int[] iArr2 = this.ToggleMessageCompanion;
                iArr2[i6 - 2] = iArr2[i6 - 2] % iArr2[i7];
                return 0;
            case 6:
                int i8 = this.IsEnabledMessage - 1;
                this.IsEnabledMessage = i8;
                this.WakelockPlusApiCodec[i8] = null;
                return 0;
            case 8:
                int[] iArr3 = this.ToggleMessageCompanion;
                int i9 = this.IsEnabledMessage;
                this.IsEnabledMessage = i9 + 1;
                iArr3[i9] = this.FlutterError;
            case 7:
                return 0;
            case 9:
                int[] iArr4 = this.ToggleMessageCompanion;
                int i10 = this.IsEnabledMessage;
                this.IsEnabledMessage = i10 + 1;
                iArr4[i10] = 45;
                return 0;
            case 10:
                int[] iArr5 = this.ToggleMessageCompanion;
                int i11 = this.IsEnabledMessage;
                iArr5[i11 - 1] = -iArr5[i11 - 1];
                return 0;
            case 11:
                int[] iArr6 = this.ToggleMessageCompanion;
                int i12 = this.IsEnabledMessage;
                this.IsEnabledMessage = i12 + 2;
                iArr6[i12 + 1] = iArr6[i12 - 1];
                iArr6[i12] = iArr6[i12 - 2];
                return 0;
            case 12:
                int i13 = this.IsEnabledMessage;
                int i14 = i13 - 1;
                int[] iArr7 = this.ToggleMessageCompanion;
                iArr7[i13 - 2] = iArr7[i13 - 2] & iArr7[i14];
                this.IsEnabledMessage = i13;
                iArr7[i14] = -1;
                return 0;
            case 13:
                int i15 = this.IsEnabledMessage;
                int i16 = i15 - 1;
                this.IsEnabledMessage = i16;
                int[] iArr8 = this.ToggleMessageCompanion;
                iArr8[i15 - 2] = iArr8[i15 - 2] ^ iArr8[i16];
                return 0;
            case 14:
                int[] iArr9 = this.ToggleMessageCompanion;
                int i17 = this.IsEnabledMessage;
                this.IsEnabledMessage = i17 + 1;
                int i18 = iArr9[i17 - 1];
                iArr9[i17] = i18;
                iArr9[i17 - 1] = iArr9[i17 - 2];
                iArr9[i17 - 2] = iArr9[i17 - 3];
                iArr9[i17 - 3] = i18;
                return 0;
            case 15:
                int i19 = this.IsEnabledMessage;
                int i20 = i19 - 1;
                this.IsEnabledMessage = i20;
                int[] iArr10 = this.ToggleMessageCompanion;
                iArr10[i19 - 2] = iArr10[i19 - 2] | iArr10[i20];
                return 0;
            case 16:
                int i21 = this.IsEnabledMessage;
                int i22 = i21 - 1;
                this.IsEnabledMessage = i22;
                int[] iArr11 = this.ToggleMessageCompanion;
                iArr11[i21 - 2] = iArr11[i21 - 2] & iArr11[i22];
                return 0;
            case 17:
                int[] iArr12 = this.ToggleMessageCompanion;
                int i23 = this.IsEnabledMessage;
                int i24 = iArr12[i23 - 1];
                iArr12[i23] = i24;
                iArr12[i23 - 1] = iArr12[i23 - 2];
                iArr12[i23 - 2] = iArr12[i23 - 3];
                iArr12[i23 - 3] = i24;
                this.IsEnabledMessage = i23;
                this.WakelockPlusApiCodec[i23] = null;
                iArr12[i23 - 1] = -iArr12[i23 - 1];
                return 0;
            case 18:
                int[] iArr13 = this.ToggleMessageCompanion;
                int i25 = this.IsEnabledMessage;
                iArr13[i25 + 1] = iArr13[i25 - 1];
                iArr13[i25] = iArr13[i25 - 2];
                iArr13[i25 + 2] = -1;
                int i26 = i25 + 2;
                this.IsEnabledMessage = i26;
                iArr13[i25 + 1] = iArr13[i25 + 1] ^ iArr13[i26];
                return 0;
            case 19:
                int i27 = this.IsEnabledMessage;
                int[] iArr14 = this.ToggleMessageCompanion;
                iArr14[i27 - 2] = iArr14[i27 - 1] ^ iArr14[i27 - 2];
                this.WakelockPlusApiCodec[i27 - 2] = null;
                int i28 = i27 - 3;
                this.IsEnabledMessage = i28;
                iArr14[i27 - 4] = iArr14[i27 - 4] & iArr14[i28];
                return 0;
            case 20:
                int[] iArr15 = this.ToggleMessageCompanion;
                int i29 = this.IsEnabledMessage;
                iArr15[i29] = 1;
                this.IsEnabledMessage = i29;
                iArr15[i29 - 1] = iArr15[i29 - 1] << iArr15[i29];
                return 0;
            case 21:
                int[] iArr16 = this.ToggleMessageCompanion;
                int i30 = this.IsEnabledMessage;
                iArr16[i30 + 1] = iArr16[i30 - 1];
                iArr16[i30] = iArr16[i30 - 2];
                int i31 = i30 + 1;
                iArr16[i30] = iArr16[i30] | iArr16[i31];
                this.IsEnabledMessage = i30 + 2;
                iArr16[i31] = 1;
                return 0;
            case 22:
                int i32 = this.IsEnabledMessage;
                int i33 = i32 - 1;
                this.IsEnabledMessage = i33;
                int[] iArr17 = this.ToggleMessageCompanion;
                iArr17[i32 - 2] = iArr17[i32 - 2] << iArr17[i33];
                return 0;
            case 23:
                int[] iArr18 = this.ToggleMessageCompanion;
                int i34 = this.IsEnabledMessage;
                int i35 = iArr18[i34 - 1];
                iArr18[i34] = i35;
                iArr18[i34 - 1] = iArr18[i34 - 2];
                iArr18[i34 - 2] = iArr18[i34 - 3];
                iArr18[i34 - 3] = i35;
                this.WakelockPlusApiCodec[i34] = null;
                int i36 = i34 - 1;
                this.IsEnabledMessage = i36;
                iArr18[i34 - 2] = iArr18[i34 - 2] ^ iArr18[i36];
                return 0;
            case 24:
                int i37 = this.IsEnabledMessage;
                int i38 = i37 - 1;
                this.IsEnabledMessage = i38;
                int[] iArr19 = this.ToggleMessageCompanion;
                iArr19[i37 - 2] = iArr19[i37 - 2] - iArr19[i38];
                return 0;
            case 25:
                int[] iArr20 = this.ToggleMessageCompanion;
                int i39 = this.IsEnabledMessage;
                iArr20[i39] = iArr20[i39 - 1];
                this.IsEnabledMessage = i39 + 2;
                iArr20[i39 + 1] = 128;
                return 0;
            case 26:
                int[] iArr21 = this.ToggleMessageCompanion;
                int i40 = this.WakelockPlusApiCompanion;
                this.WakelockPlusApiCompanion = i40 + 1;
                this.ColorUtils = iArr21[i40];
                return 0;
            case 27:
                int i41 = this.IsEnabledMessage - 1;
                this.IsEnabledMessage = i41;
                this.ColorUtils = this.ToggleMessageCompanion[i41] == 0 ? 0 : 1;
                return 0;
            case 28:
                int[] iArr22 = this.ToggleMessageCompanion;
                int i42 = this.IsEnabledMessage;
                this.IsEnabledMessage = i42 + 1;
                iArr22[i42] = 11;
                return 0;
            case 29:
                int[] iArr23 = this.ToggleMessageCompanion;
                int i43 = this.IsEnabledMessage;
                iArr23[i43 - 1] = -iArr23[i43 - 1];
                int i44 = i43 - 1;
                iArr23[i43 - 2] = iArr23[i43 - 2] | iArr23[i44];
                this.IsEnabledMessage = i43;
                iArr23[i44] = 1;
                return 0;
            case 30:
                int i45 = this.IsEnabledMessage;
                int i46 = i45 - 1;
                int[] iArr24 = this.ToggleMessageCompanion;
                iArr24[i45 - 2] = iArr24[i45 - 2] - iArr24[i46];
                this.IsEnabledMessage = i45;
                iArr24[i46] = iArr24[i45 - 2];
                return 0;
            case 31:
                int[] iArr25 = this.ToggleMessageCompanion;
                int i47 = this.IsEnabledMessage;
                iArr25[i47] = 128;
                this.IsEnabledMessage = i47;
                iArr25[i47 - 1] = iArr25[i47 - 1] % iArr25[i47];
                return 0;
            case 32:
                int i48 = this.IsEnabledMessage - 1;
                this.IsEnabledMessage = i48;
                this.ColorUtils = this.ToggleMessageCompanion[i48] != 0 ? 0 : 1;
                return 0;
            case 33:
                int[] iArr26 = this.ToggleMessageCompanion;
                int i49 = this.IsEnabledMessage;
                iArr26[i49] = 2;
                this.IsEnabledMessage = i49;
                iArr26[i49 - 1] = iArr26[i49 - 1] % iArr26[i49];
                return 0;
            case 34:
                Object[] objArr3 = this.WakelockPlusApiCodec;
                int i50 = this.IsEnabledMessage;
                Object obj2 = objArr3[i50 - 1];
                objArr3[i50 - 1] = null;
                this.ColorUtilsCompanion = obj2;
                return 0;
            case 35:
                Object[] objArr4 = this.WakelockPlusApiCodec;
                int i51 = this.IsEnabledMessage;
                this.IsEnabledMessage = i51 + 1;
                objArr4[i51] = null;
                return 0;
            case 36:
                int[] iArr27 = this.ToggleMessageCompanion;
                int i52 = this.IsEnabledMessage;
                Object[] objArr5 = this.WakelockPlusApiCodec;
                Object obj3 = objArr5[i52 - 1];
                objArr5[i52 - 1] = null;
                iArr27[i52 - 1] = ((int[]) obj3).length;
                return 0;
            case 37:
                int[] iArr28 = this.ToggleMessageCompanion;
                int i53 = this.IsEnabledMessage - 1;
                this.IsEnabledMessage = i53;
                this.ColorUtils = iArr28[i53];
                return 0;
            case 38:
                int[] iArr29 = this.ToggleMessageCompanion;
                int i54 = this.IsEnabledMessage;
                this.IsEnabledMessage = i54 + 1;
                iArr29[i54] = 82;
                return 0;
            case 39:
                int[] iArr30 = this.ToggleMessageCompanion;
                int i55 = this.IsEnabledMessage;
                this.IsEnabledMessage = i55 + 1;
                iArr30[i55] = 21;
                return 0;
            case 40:
                for (int i56 = this.IsEnabledMessage - 1; i56 >= 0; i56--) {
                    this.WakelockPlusApiCodec[i56] = null;
                }
                Object[] objArr6 = this.WakelockPlusApiCodec;
                this.IsEnabledMessage = 1;
                objArr6[0] = this.IsEnabledMessageCompanion;
                return 0;
            case 41:
                Object[] objArr7 = this.WakelockPlusApiCodec;
                int i57 = this.IsEnabledMessage;
                this.IsEnabledMessage = i57 + 1;
                objArr7[i57] = this.IsEnabledMessageCompanion;
                return 0;
            case 42:
                int[] iArr31 = this.ToggleMessageCompanion;
                int i58 = this.IsEnabledMessage;
                iArr31[i58] = 2;
                this.IsEnabledMessage = i58;
                iArr31[i58 - 1] = iArr31[i58 - 1] % iArr31[i58];
                int i59 = i58 - 1;
                this.IsEnabledMessage = i59;
                this.WakelockPlusApiCodec[i59] = null;
                return 0;
            case 43:
                int[] iArr32 = this.ToggleMessageCompanion;
                int i60 = this.IsEnabledMessage;
                iArr32[i60] = 35;
                iArr32[i60 + 2] = iArr32[i60];
                iArr32[i60 + 1] = iArr32[i60 - 1];
                int i61 = i60 + 2;
                this.IsEnabledMessage = i61;
                iArr32[i60 + 1] = iArr32[i60 + 1] & iArr32[i61];
                return 0;
            case 44:
                int[] iArr33 = this.ToggleMessageCompanion;
                int i62 = this.IsEnabledMessage;
                int i63 = iArr33[i62 - 1];
                iArr33[i62] = i63;
                iArr33[i62 - 1] = iArr33[i62 - 2];
                iArr33[i62 - 2] = iArr33[i62 - 3];
                iArr33[i62 - 3] = i63;
                this.IsEnabledMessage = i62;
                this.WakelockPlusApiCodec[i62] = null;
                return 0;
            case 45:
                int i64 = this.IsEnabledMessage;
                int i65 = i64 - 1;
                int[] iArr34 = this.ToggleMessageCompanion;
                iArr34[i64 - 2] = iArr34[i64 - 2] ^ iArr34[i65];
                int i66 = iArr34[i64 - 2];
                iArr34[i65] = i66;
                iArr34[i64 - 2] = iArr34[i64 - 3];
                iArr34[i64 - 3] = iArr34[i64 - 4];
                iArr34[i64 - 4] = i66;
                int i67 = i64 - 1;
                this.IsEnabledMessage = i67;
                this.WakelockPlusApiCodec[i67] = null;
                return 0;
            case 46:
                int i68 = this.IsEnabledMessage;
                int[] iArr35 = this.ToggleMessageCompanion;
                iArr35[i68 - 2] = iArr35[i68 - 1] | iArr35[i68 - 2];
                int i69 = i68 - 2;
                iArr35[i68 - 3] = iArr35[i68 - 3] + iArr35[i69];
                this.IsEnabledMessage = i68 - 1;
                iArr35[i69] = iArr35[i68 - 3];
                return 0;
            case 47:
                int[] iArr36 = this.ToggleMessageCompanion;
                int i70 = this.IsEnabledMessage;
                this.IsEnabledMessage = i70 + 1;
                iArr36[i70] = 128;
                return 0;
            case 48:
                int[] iArr37 = this.ToggleMessageCompanion;
                int i71 = this.IsEnabledMessage;
                iArr37[i71] = 94;
                this.IsEnabledMessage = i71 + 2;
                iArr37[i71 + 1] = 0;
                return 0;
            case 49:
                int i72 = this.IsEnabledMessage;
                int i73 = i72 - 1;
                this.IsEnabledMessage = i73;
                int[] iArr38 = this.ToggleMessageCompanion;
                iArr38[i72 - 2] = iArr38[i72 - 2] / iArr38[i73];
                return 0;
            case 50:
                int[] iArr39 = this.ToggleMessageCompanion;
                int i74 = this.IsEnabledMessage;
                this.IsEnabledMessage = i74 + 1;
                iArr39[i74] = 0;
                return 0;
            case 51:
                int[] iArr40 = this.ToggleMessageCompanion;
                int i75 = this.IsEnabledMessage;
                this.IsEnabledMessage = i75 + 1;
                iArr40[i75] = 1;
                return 0;
            case 52:
                Object[] objArr8 = this.WakelockPlusApiCodec;
                int i76 = this.IsEnabledMessage;
                objArr8[i76] = objArr8[11];
                this.IsEnabledMessage = i76;
                Object obj4 = objArr8[i76];
                objArr8[i76] = null;
                objArr8[20] = obj4;
                return 0;
            case 53:
                Object[] objArr9 = this.WakelockPlusApiCodec;
                int i77 = this.IsEnabledMessage;
                this.IsEnabledMessage = i77 + 1;
                objArr9[i77] = objArr9[i77 - 1];
                return 0;
            case 54:
                int i78 = this.IsEnabledMessage - 1;
                this.IsEnabledMessage = i78;
                Object[] objArr10 = this.WakelockPlusApiCodec;
                Object obj5 = objArr10[i78];
                objArr10[i78] = null;
                objArr10[12] = obj5;
                return 0;
            case 55:
                int i79 = this.IsEnabledMessage - 1;
                this.IsEnabledMessage = i79;
                Object[] objArr11 = this.WakelockPlusApiCodec;
                Object obj6 = objArr11[i79];
                objArr11[i79] = null;
                this.ColorUtils = obj6 == null ? 0 : 1;
                return 0;
            case 56:
                Object[] objArr12 = this.WakelockPlusApiCodec;
                int i80 = this.IsEnabledMessage;
                this.IsEnabledMessage = i80 + 1;
                objArr12[i80] = objArr12[12];
                return 0;
            case 57:
                int i81 = this.IsEnabledMessage;
                int i82 = i81 - 1;
                this.IsEnabledMessage = i82;
                int[] iArr41 = this.ToggleMessageCompanion;
                iArr41[i81 - 2] = iArr41[i81 - 2] % iArr41[i82];
                int i83 = i81 - 2;
                this.IsEnabledMessage = i83;
                this.WakelockPlusApiCodec[i83] = null;
                return 0;
            case 58:
                int[] iArr42 = this.ToggleMessageCompanion;
                int i84 = this.IsEnabledMessage;
                iArr42[i84] = 2;
                iArr42[i84 + 1] = 2;
                int i85 = i84 + 1;
                this.IsEnabledMessage = i85;
                iArr42[i84] = iArr42[i84] % iArr42[i85];
                return 0;
            case 59:
                int[] iArr43 = this.ToggleMessageCompanion;
                int i86 = this.IsEnabledMessage;
                this.IsEnabledMessage = i86 + 1;
                iArr43[i86] = 47;
                return 0;
            case 60:
                int[] iArr44 = this.ToggleMessageCompanion;
                int i87 = this.IsEnabledMessage;
                this.IsEnabledMessage = i87 + 1;
                iArr44[i87] = iArr44[i87 - 1];
                return 0;
            case 61:
                int[] iArr45 = this.ToggleMessageCompanion;
                int i88 = this.IsEnabledMessage;
                this.IsEnabledMessage = i88 + 1;
                iArr45[i88] = -1;
                return 0;
            case 62:
                int[] iArr46 = this.ToggleMessageCompanion;
                int i89 = this.IsEnabledMessage;
                iArr46[i89 + 1] = iArr46[i89 - 1];
                iArr46[i89] = iArr46[i89 - 2];
                int i90 = i89 + 1;
                iArr46[i89] = iArr46[i89] & iArr46[i90];
                this.IsEnabledMessage = i89 + 2;
                iArr46[i90] = -1;
                return 0;
            case 63:
                int i91 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i91 - 1] = null;
                int i92 = i91 - 2;
                this.IsEnabledMessage = i92;
                int[] iArr47 = this.ToggleMessageCompanion;
                iArr47[i91 - 3] = iArr47[i91 - 3] | iArr47[i92];
                return 0;
            case 64:
                int i93 = this.IsEnabledMessage;
                int[] iArr48 = this.ToggleMessageCompanion;
                iArr48[i93 - 2] = iArr48[i93 - 1] & iArr48[i93 - 2];
                int i94 = iArr48[i93 - 2];
                iArr48[i93 - 2] = iArr48[i93 - 3];
                iArr48[i93 - 3] = i94;
                int i95 = i93 - 2;
                this.IsEnabledMessage = i95;
                this.WakelockPlusApiCodec[i95] = null;
                return 0;
            case 65:
                int i96 = this.IsEnabledMessage;
                int[] iArr49 = this.ToggleMessageCompanion;
                iArr49[i96 - 2] = iArr49[i96 - 1] | iArr49[i96 - 2];
                int i97 = i96 - 2;
                iArr49[i96 - 3] = iArr49[i96 - 3] + iArr49[i97];
                this.IsEnabledMessage = i96 - 1;
                iArr49[i97] = 1;
                return 0;
            case 66:
                Object[] objArr13 = this.WakelockPlusApiCodec;
                int i98 = this.IsEnabledMessage;
                this.IsEnabledMessage = i98 + 1;
                objArr13[i98] = objArr13[20];
                return 0;
            case 67:
                int i99 = this.IsEnabledMessage;
                int i100 = i99 - 1;
                int[] iArr50 = this.ToggleMessageCompanion;
                int i101 = iArr50[i100];
                iArr50[19] = i101;
                iArr50[i100] = i101;
                int i102 = i99 - 1;
                this.IsEnabledMessage = i102;
                iArr50[15] = iArr50[i102];
                return 0;
            case 68:
                int i103 = this.IsEnabledMessage;
                int i104 = i103 - 1;
                this.IsEnabledMessage = i104;
                int[] iArr51 = this.ToggleMessageCompanion;
                iArr51[i103 - 2] = iArr51[i103 - 2] * iArr51[i104];
                return 0;
            case 69:
                int i105 = this.IsEnabledMessage - 1;
                this.IsEnabledMessage = i105;
                int[] iArr52 = this.ToggleMessageCompanion;
                iArr52[13] = iArr52[i105];
                return 0;
            case 70:
                int i106 = this.IsEnabledMessage;
                int[] iArr53 = this.ToggleMessageCompanion;
                iArr53[i106 - 2] = iArr53[i106 - 2] * iArr53[i106 - 1];
                int i107 = i106 - 2;
                this.IsEnabledMessage = i107;
                iArr53[14] = iArr53[i107];
                return 0;
            case 71:
                int[] iArr54 = this.ToggleMessageCompanion;
                int i108 = this.IsEnabledMessage;
                this.IsEnabledMessage = i108 + 1;
                iArr54[i108] = iArr54[13];
                return 0;
            case 72:
                int[] iArr55 = this.ToggleMessageCompanion;
                int i109 = this.IsEnabledMessage;
                this.IsEnabledMessage = i109 + 1;
                iArr55[i109] = iArr55[14];
                return 0;
            case 73:
                int i110 = this.IsEnabledMessage;
                int i111 = i110 - 1;
                this.IsEnabledMessage = i111;
                int[] iArr56 = this.ToggleMessageCompanion;
                iArr56[i110 - 2] = iArr56[i110 - 2] * iArr56[i111];
                iArr56[i110 - 2] = -iArr56[i110 - 2];
                return 0;
            case 74:
                int[] iArr57 = this.ToggleMessageCompanion;
                int i112 = this.IsEnabledMessage;
                iArr57[i112 - 1] = -iArr57[i112 - 1];
                this.IsEnabledMessage = i112 + 1;
                iArr57[i112] = -1;
                return 0;
            case 75:
                int[] iArr58 = this.ToggleMessageCompanion;
                int i113 = this.IsEnabledMessage;
                int i114 = iArr58[i113 - 1];
                iArr58[i113] = i114;
                iArr58[i113 - 1] = iArr58[i113 - 2];
                iArr58[i113 - 2] = iArr58[i113 - 3];
                iArr58[i113 - 3] = i114;
                this.IsEnabledMessage = i113;
                this.WakelockPlusApiCodec[i113] = null;
                int i115 = iArr58[i113 - 1];
                iArr58[i113 - 1] = iArr58[i113 - 2];
                iArr58[i113 - 2] = i115;
                return 0;
            case 76:
                int i116 = this.IsEnabledMessage;
                int[] iArr59 = this.ToggleMessageCompanion;
                iArr59[i116 - 2] = iArr59[i116 - 1] ^ iArr59[i116 - 2];
                iArr59[i116 - 3] = iArr59[i116 - 2] & iArr59[i116 - 3];
                int i117 = i116 - 3;
                this.IsEnabledMessage = i117;
                iArr59[i116 - 4] = iArr59[i116 - 4] | iArr59[i117];
                return 0;
            case 77:
                int[] iArr60 = this.ToggleMessageCompanion;
                int i118 = this.IsEnabledMessage;
                int i119 = iArr60[i118 - 1];
                iArr60[i118 - 1] = iArr60[i118 - 2];
                iArr60[i118 - 2] = i119;
                return 0;
            case 78:
                int i120 = this.IsEnabledMessage;
                int i121 = i120 - 1;
                int[] iArr61 = this.ToggleMessageCompanion;
                iArr61[i120 - 2] = iArr61[i120 - 2] | iArr61[i121];
                this.IsEnabledMessage = i120;
                iArr61[i121] = 1;
                return 0;
            case 79:
                int i122 = this.IsEnabledMessage;
                int i123 = i122 - 1;
                int[] iArr62 = this.ToggleMessageCompanion;
                iArr62[i122 - 2] = iArr62[i122 - 2] << iArr62[i123];
                int i124 = iArr62[i122 - 2];
                iArr62[i123] = i124;
                iArr62[i122 - 2] = iArr62[i122 - 3];
                iArr62[i122 - 3] = iArr62[i122 - 4];
                iArr62[i122 - 4] = i124;
                int i125 = i122 - 1;
                this.IsEnabledMessage = i125;
                this.WakelockPlusApiCodec[i125] = null;
                return 0;
            case 80:
                int i126 = this.IsEnabledMessage;
                int i127 = i126 - 1;
                int[] iArr63 = this.ToggleMessageCompanion;
                iArr63[i126 - 2] = iArr63[i126 - 2] - iArr63[i127];
                this.IsEnabledMessage = i126;
                iArr63[i127] = 1;
                iArr63[i126 - 1] = -iArr63[i126 - 1];
                return 0;
            case 81:
                int[] iArr64 = this.ToggleMessageCompanion;
                int i128 = this.IsEnabledMessage;
                iArr64[i128 + 1] = iArr64[i128 - 1];
                iArr64[i128] = iArr64[i128 - 2];
                int i129 = i128 + 1;
                iArr64[i128] = iArr64[i128] & iArr64[i129];
                this.IsEnabledMessage = i128 + 2;
                int i130 = iArr64[i128];
                iArr64[i129] = i130;
                iArr64[i128] = iArr64[i128 - 1];
                iArr64[i128 - 1] = iArr64[i128 - 2];
                iArr64[i128 - 2] = i130;
                return 0;
            case 82:
                int i131 = this.IsEnabledMessage;
                int i132 = i131 - 1;
                this.IsEnabledMessage = i132;
                int[] iArr65 = this.ToggleMessageCompanion;
                iArr65[i131 - 2] = iArr65[i131 - 2] + iArr65[i132];
                return 0;
            case 83:
                int[] iArr66 = this.ToggleMessageCompanion;
                int i133 = this.IsEnabledMessage;
                iArr66[i133] = iArr66[13];
                this.IsEnabledMessage = i133 + 2;
                iArr66[i133 + 1] = -1;
                return 0;
            case 84:
                int i134 = this.IsEnabledMessage;
                int i135 = i134 - 1;
                int[] iArr67 = this.ToggleMessageCompanion;
                iArr67[i134 - 2] = iArr67[i134 - 2] & iArr67[i135];
                iArr67[i135] = -1;
                this.IsEnabledMessage = i134 + 2;
                iArr67[i134 + 1] = iArr67[i134 - 1];
                iArr67[i134] = iArr67[i134 - 2];
                return 0;
            case 85:
                int i136 = this.IsEnabledMessage;
                int i137 = i136 - 1;
                int[] iArr68 = this.ToggleMessageCompanion;
                iArr68[i136 - 2] = iArr68[i136 - 2] & iArr68[i137];
                iArr68[i137] = -1;
                int i138 = i136 - 1;
                this.IsEnabledMessage = i138;
                iArr68[i136 - 2] = iArr68[i136 - 2] ^ iArr68[i138];
                return 0;
            case 86:
                int i139 = this.IsEnabledMessage;
                int i140 = i139 - 1;
                this.WakelockPlusApiCodec[i140] = null;
                int[] iArr69 = this.ToggleMessageCompanion;
                this.IsEnabledMessage = i139 + 1;
                iArr69[i139] = iArr69[i139 - 2];
                iArr69[i140] = iArr69[i139 - 3];
                return 0;
            case 87:
                int i141 = this.IsEnabledMessage;
                int i142 = i141 - 1;
                int[] iArr70 = this.ToggleMessageCompanion;
                iArr70[i141 - 2] = iArr70[i141 - 2] ^ iArr70[i142];
                this.IsEnabledMessage = i141;
                int i143 = iArr70[i141 - 2];
                iArr70[i142] = i143;
                iArr70[i141 - 2] = iArr70[i141 - 3];
                iArr70[i141 - 3] = iArr70[i141 - 4];
                iArr70[i141 - 4] = i143;
                return 0;
            case 88:
                int i144 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i144 - 1] = null;
                int[] iArr71 = this.ToggleMessageCompanion;
                iArr71[i144 - 3] = iArr71[i144 - 2] & iArr71[i144 - 3];
                int i145 = i144 - 3;
                this.IsEnabledMessage = i145;
                iArr71[i144 - 4] = iArr71[i144 - 4] | iArr71[i145];
                return 0;
            case 89:
                int i146 = this.IsEnabledMessage;
                int i147 = i146 - 1;
                int[] iArr72 = this.ToggleMessageCompanion;
                iArr72[i146 - 2] = iArr72[i146 - 2] & iArr72[i147];
                iArr72[i147] = iArr72[15];
                this.IsEnabledMessage = i146 + 2;
                iArr72[i146 + 1] = iArr72[i146 - 1];
                iArr72[i146] = iArr72[i146 - 2];
                return 0;
            case 90:
                int i148 = this.IsEnabledMessage;
                int[] iArr73 = this.ToggleMessageCompanion;
                iArr73[i148 - 2] = iArr73[i148 - 1] | iArr73[i148 - 2];
                int i149 = i148 - 2;
                iArr73[i148 - 3] = iArr73[i148 - 3] & iArr73[i149];
                this.IsEnabledMessage = i148 - 1;
                int i150 = iArr73[i148 - 3];
                iArr73[i149] = i150;
                iArr73[i148 - 3] = iArr73[i148 - 4];
                iArr73[i148 - 4] = iArr73[i148 - 5];
                iArr73[i148 - 5] = i150;
                return 0;
            case 91:
                int[] iArr74 = this.ToggleMessageCompanion;
                int i151 = this.IsEnabledMessage;
                iArr74[i151 + 1] = iArr74[i151 - 1];
                iArr74[i151] = iArr74[i151 - 2];
                int i152 = i151 + 1;
                iArr74[i151] = iArr74[i151] ^ iArr74[i152];
                this.IsEnabledMessage = i151 + 2;
                int i153 = iArr74[i151];
                iArr74[i152] = i153;
                iArr74[i151] = iArr74[i151 - 1];
                iArr74[i151 - 1] = iArr74[i151 - 2];
                iArr74[i151 - 2] = i153;
                return 0;
            case 92:
                int i154 = this.IsEnabledMessage;
                int[] iArr75 = this.ToggleMessageCompanion;
                iArr75[i154 - 2] = iArr75[i154 - 1] & iArr75[i154 - 2];
                int i155 = i154 - 2;
                iArr75[i154 - 3] = iArr75[i154 - 3] | iArr75[i155];
                this.IsEnabledMessage = i154 - 1;
                iArr75[i155] = -1;
                return 0;
            case 93:
                int i156 = this.IsEnabledMessage;
                int i157 = i156 - 1;
                int[] iArr76 = this.ToggleMessageCompanion;
                iArr76[i156 - 2] = iArr76[i156 - 2] ^ iArr76[i157];
                iArr76[i157] = iArr76[15];
                this.IsEnabledMessage = i156 + 1;
                iArr76[i156] = -1;
                return 0;
            case 94:
                int[] iArr77 = this.ToggleMessageCompanion;
                int i158 = this.IsEnabledMessage;
                iArr77[i158 + 1] = iArr77[i158 - 1];
                iArr77[i158] = iArr77[i158 - 2];
                iArr77[i158 + 3] = iArr77[i158 + 1];
                iArr77[i158 + 2] = iArr77[i158];
                this.IsEnabledMessage = i158 + 5;
                iArr77[i158 + 4] = -1;
                return 0;
            case 95:
                int i159 = this.IsEnabledMessage;
                int[] iArr78 = this.ToggleMessageCompanion;
                iArr78[i159 - 2] = iArr78[i159 - 1] ^ iArr78[i159 - 2];
                iArr78[i159 - 3] = iArr78[i159 - 2] ^ iArr78[i159 - 3];
                int i160 = i159 - 3;
                this.IsEnabledMessage = i160;
                this.WakelockPlusApiCodec[i160] = null;
                return 0;
            case 96:
                int[] iArr79 = this.ToggleMessageCompanion;
                int i161 = this.IsEnabledMessage;
                iArr79[i161] = -1;
                iArr79[i161 + 2] = iArr79[i161];
                iArr79[i161 + 1] = iArr79[i161 - 1];
                int i162 = i161 + 2;
                this.IsEnabledMessage = i162;
                iArr79[i161 + 1] = iArr79[i161 + 1] & iArr79[i162];
                return 0;
            case 97:
                int i163 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i163 - 1] = null;
                int i164 = i163 - 2;
                this.IsEnabledMessage = i164;
                int[] iArr80 = this.ToggleMessageCompanion;
                iArr80[i163 - 3] = iArr80[i163 - 3] & iArr80[i164];
                return 0;
            case 98:
                int i165 = this.IsEnabledMessage;
                int i166 = i165 - 1;
                int[] iArr81 = this.ToggleMessageCompanion;
                iArr81[i165 - 2] = iArr81[i165 - 2] | iArr81[i166];
                iArr81[i165] = iArr81[i165 - 2];
                iArr81[i166] = iArr81[i165 - 3];
                this.IsEnabledMessage = i165 + 2;
                iArr81[i165 + 1] = -1;
                return 0;
            case 99:
                int[] iArr82 = this.ToggleMessageCompanion;
                int i167 = this.IsEnabledMessage;
                iArr82[i167 + 1] = iArr82[i167 - 1];
                iArr82[i167] = iArr82[i167 - 2];
                this.IsEnabledMessage = i167 + 3;
                iArr82[i167 + 2] = -1;
                return 0;
            case 100:
                int i168 = this.IsEnabledMessage;
                int i169 = i168 - 1;
                int[] iArr83 = this.ToggleMessageCompanion;
                iArr83[i168 - 2] = iArr83[i168 - 2] & iArr83[i169];
                this.IsEnabledMessage = i168;
                int i170 = iArr83[i168 - 2];
                iArr83[i169] = i170;
                iArr83[i168 - 2] = iArr83[i168 - 3];
                iArr83[i168 - 3] = iArr83[i168 - 4];
                iArr83[i168 - 4] = i170;
                return 0;
            case 101:
                int i171 = this.IsEnabledMessage;
                int i172 = i171 - 1;
                this.WakelockPlusApiCodec[i172] = null;
                int[] iArr84 = this.ToggleMessageCompanion;
                int i173 = iArr84[i171 - 2];
                iArr84[i171 - 2] = iArr84[i171 - 3];
                iArr84[i171 - 3] = i173;
                this.IsEnabledMessage = i171;
                iArr84[i172] = -1;
                return 0;
            case 102:
                int[] iArr85 = this.ToggleMessageCompanion;
                int i174 = this.IsEnabledMessage;
                iArr85[i174] = -1;
                iArr85[i174 - 1] = iArr85[i174 - 1] ^ iArr85[i174];
                int i175 = i174 - 1;
                this.IsEnabledMessage = i175;
                iArr85[i174 - 2] = iArr85[i174 - 2] ^ iArr85[i175];
                return 0;
            case 103:
                int[] iArr86 = this.ToggleMessageCompanion;
                int i176 = this.IsEnabledMessage;
                iArr86[i176 + 1] = iArr86[i176 - 1];
                iArr86[i176] = iArr86[i176 - 2];
                int i177 = i176 + 1;
                this.IsEnabledMessage = i177;
                iArr86[i176] = iArr86[i177] ^ iArr86[i176];
                return 0;
            case 104:
                int i178 = this.IsEnabledMessage;
                int i179 = i178 - 1;
                int[] iArr87 = this.ToggleMessageCompanion;
                iArr87[i178 - 2] = iArr87[i178 - 2] | iArr87[i179];
                this.IsEnabledMessage = i178;
                iArr87[i179] = -1;
                return 0;
            case 105:
                int i180 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i180 - 1] = null;
                int i181 = i180 - 2;
                int[] iArr88 = this.ToggleMessageCompanion;
                iArr88[i180 - 3] = iArr88[i180 - 3] & iArr88[i181];
                this.IsEnabledMessage = i180 - 1;
                int i182 = iArr88[i180 - 3];
                iArr88[i181] = i182;
                iArr88[i180 - 3] = iArr88[i180 - 4];
                iArr88[i180 - 4] = iArr88[i180 - 5];
                iArr88[i180 - 5] = i182;
                return 0;
            case 106:
                int i183 = this.IsEnabledMessage;
                int i184 = i183 - 1;
                this.IsEnabledMessage = i184;
                this.WakelockPlusApiCodec[i184] = null;
                int[] iArr89 = this.ToggleMessageCompanion;
                int i185 = iArr89[i183 - 2];
                iArr89[i183 - 2] = iArr89[i183 - 3];
                iArr89[i183 - 3] = i185;
                return 0;
            case 107:
                int i186 = this.IsEnabledMessage;
                int i187 = i186 - 1;
                int[] iArr90 = this.ToggleMessageCompanion;
                iArr90[i186 - 2] = iArr90[i186 - 2] ^ iArr90[i187];
                iArr90[i186] = iArr90[i186 - 2];
                iArr90[i187] = iArr90[i186 - 3];
                this.IsEnabledMessage = i186 + 2;
                iArr90[i186 + 1] = -1;
                return 0;
            case 108:
                int i188 = this.IsEnabledMessage;
                int[] iArr91 = this.ToggleMessageCompanion;
                iArr91[i188 - 2] = iArr91[i188 - 1] ^ iArr91[i188 - 2];
                int i189 = i188 - 2;
                this.IsEnabledMessage = i189;
                iArr91[i188 - 3] = iArr91[i188 - 3] ^ iArr91[i189];
                return 0;
            case 109:
                int i190 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i190 - 1] = null;
                int i191 = i190 - 2;
                int[] iArr92 = this.ToggleMessageCompanion;
                iArr92[i190 - 3] = iArr92[i190 - 3] & iArr92[i191];
                this.IsEnabledMessage = i190;
                iArr92[i190 - 1] = iArr92[i190 - 3];
                iArr92[i191] = iArr92[i190 - 4];
                return 0;
            case 110:
                int[] iArr93 = this.ToggleMessageCompanion;
                int i192 = this.IsEnabledMessage;
                iArr93[i192 + 1] = iArr93[i192 - 1];
                iArr93[i192] = iArr93[i192 - 2];
                int i193 = i192 + 1;
                this.IsEnabledMessage = i193;
                iArr93[i192] = iArr93[i193] & iArr93[i192];
                return 0;
            case 111:
                int i194 = this.IsEnabledMessage;
                int[] iArr94 = this.ToggleMessageCompanion;
                iArr94[i194 - 2] = iArr94[i194 - 1] & iArr94[i194 - 2];
                int i195 = i194 - 2;
                this.IsEnabledMessage = i195;
                iArr94[i194 - 3] = iArr94[i194 - 3] | iArr94[i195];
                return 0;
            case 112:
                int[] iArr95 = this.ToggleMessageCompanion;
                int i196 = this.IsEnabledMessage;
                iArr95[i196 + 1] = iArr95[i196 - 1];
                iArr95[i196] = iArr95[i196 - 2];
                this.IsEnabledMessage = i196 + 4;
                iArr95[i196 + 3] = iArr95[i196 + 1];
                iArr95[i196 + 2] = iArr95[i196];
                return 0;
            case 113:
                int i197 = this.IsEnabledMessage;
                int[] iArr96 = this.ToggleMessageCompanion;
                iArr96[i197 - 2] = iArr96[i197 - 1] ^ iArr96[i197 - 2];
                int i198 = i197 - 2;
                this.IsEnabledMessage = i198;
                iArr96[i197 - 3] = iArr96[i197 - 3] & iArr96[i198];
                return 0;
            case 114:
                int[] iArr97 = this.ToggleMessageCompanion;
                int i199 = this.IsEnabledMessage;
                int i200 = iArr97[i199 - 1];
                iArr97[i199] = i200;
                iArr97[i199 - 1] = iArr97[i199 - 2];
                iArr97[i199 - 2] = iArr97[i199 - 3];
                iArr97[i199 - 3] = i200;
                this.WakelockPlusApiCodec[i199] = null;
                int i201 = i199 - 1;
                this.IsEnabledMessage = i201;
                iArr97[i199 - 2] = iArr97[i199 - 2] & iArr97[i201];
                return 0;
            case 115:
                int[] iArr98 = this.ToggleMessageCompanion;
                int i202 = this.IsEnabledMessage;
                iArr98[i202] = 1;
                iArr98[i202 - 1] = iArr98[i202 - 1] << iArr98[i202];
                int i203 = i202 - 1;
                this.IsEnabledMessage = i203;
                iArr98[i202 - 2] = iArr98[i202 - 2] + iArr98[i203];
                return 0;
            case 116:
                int[] iArr99 = this.ToggleMessageCompanion;
                int i204 = this.IsEnabledMessage;
                iArr99[i204] = -1;
                iArr99[i204 + 2] = iArr99[i204];
                iArr99[i204 + 1] = iArr99[i204 - 1];
                this.IsEnabledMessage = i204 + 4;
                iArr99[i204 + 3] = -1;
                return 0;
            case 117:
                int[] iArr100 = this.ToggleMessageCompanion;
                int i205 = this.IsEnabledMessage;
                iArr100[i205] = -1;
                this.IsEnabledMessage = i205;
                iArr100[i205 - 1] = iArr100[i205] ^ iArr100[i205 - 1];
                return 0;
            case 118:
                int i206 = this.IsEnabledMessage;
                int[] iArr101 = this.ToggleMessageCompanion;
                iArr101[i206 - 2] = iArr101[i206 - 1] | iArr101[i206 - 2];
                int i207 = i206 - 2;
                this.IsEnabledMessage = i207;
                iArr101[i206 - 3] = iArr101[i206 - 3] & iArr101[i207];
                return 0;
            case 119:
                int i208 = this.IsEnabledMessage;
                int[] iArr102 = this.ToggleMessageCompanion;
                iArr102[i208 - 2] = iArr102[i208 - 1] & iArr102[i208 - 2];
                int i209 = i208 - 2;
                iArr102[i208 - 3] = iArr102[i208 - 3] | iArr102[i209];
                this.IsEnabledMessage = i208;
                iArr102[i208 - 1] = iArr102[i208 - 3];
                iArr102[i209] = iArr102[i208 - 4];
                return 0;
            case 120:
                int i210 = this.IsEnabledMessage;
                int i211 = i210 - 1;
                int[] iArr103 = this.ToggleMessageCompanion;
                iArr103[i210 - 2] = iArr103[i210 - 2] & iArr103[i211];
                this.IsEnabledMessage = i210 + 1;
                iArr103[i210] = iArr103[i210 - 2];
                iArr103[i211] = iArr103[i210 - 3];
                return 0;
            case 121:
                int[] iArr104 = this.ToggleMessageCompanion;
                int i212 = this.IsEnabledMessage;
                iArr104[i212] = iArr104[15];
                this.IsEnabledMessage = i212 + 3;
                iArr104[i212 + 2] = iArr104[i212];
                iArr104[i212 + 1] = iArr104[i212 - 1];
                return 0;
            case 122:
                int[] iArr105 = this.ToggleMessageCompanion;
                int i213 = this.IsEnabledMessage;
                this.IsEnabledMessage = i213 + 1;
                iArr105[i213] = iArr105[15];
                return 0;
            case 123:
                int i214 = this.IsEnabledMessage;
                int i215 = i214 - 1;
                int[] iArr106 = this.ToggleMessageCompanion;
                iArr106[i214 - 2] = iArr106[i214 - 2] & iArr106[i215];
                iArr106[i214] = iArr106[i214 - 2];
                iArr106[i215] = iArr106[i214 - 3];
                this.IsEnabledMessage = i214 + 2;
                iArr106[i214 + 1] = -1;
                return 0;
            case 124:
                int[] iArr107 = this.ToggleMessageCompanion;
                int i216 = this.IsEnabledMessage;
                int i217 = iArr107[i216 - 1];
                iArr107[i216 - 1] = iArr107[i216 - 2];
                iArr107[i216 - 2] = i217;
                this.IsEnabledMessage = i216 + 1;
                iArr107[i216] = -1;
                return 0;
            case 125:
                int[] iArr108 = this.ToggleMessageCompanion;
                int i218 = this.IsEnabledMessage;
                iArr108[i218] = -1;
                iArr108[i218 - 1] = iArr108[i218 - 1] ^ iArr108[i218];
                this.IsEnabledMessage = i218 + 1;
                int i219 = iArr108[i218 - 1];
                iArr108[i218] = i219;
                iArr108[i218 - 1] = iArr108[i218 - 2];
                iArr108[i218 - 2] = iArr108[i218 - 3];
                iArr108[i218 - 3] = i219;
                return 0;
            case 126:
                int i220 = this.IsEnabledMessage;
                int[] iArr109 = this.ToggleMessageCompanion;
                iArr109[i220 - 2] = iArr109[i220 - 1] | iArr109[i220 - 2];
                int i221 = i220 - 2;
                iArr109[i220 - 3] = iArr109[i220 - 3] & iArr109[i221];
                this.IsEnabledMessage = i220;
                iArr109[i220 - 1] = iArr109[i220 - 3];
                iArr109[i221] = iArr109[i220 - 4];
                return 0;
            case 127:
                int i222 = this.IsEnabledMessage;
                int i223 = i222 - 1;
                int[] iArr110 = this.ToggleMessageCompanion;
                iArr110[i222 - 2] = iArr110[i222 - 2] | iArr110[i223];
                this.IsEnabledMessage = i222;
                iArr110[i223] = iArr110[13];
                return 0;
            case 128:
                int i224 = this.IsEnabledMessage;
                int i225 = i224 - 1;
                int[] iArr111 = this.ToggleMessageCompanion;
                iArr111[i224 - 2] = iArr111[i224 - 2] | iArr111[i225];
                iArr111[i225] = iArr111[14];
                this.IsEnabledMessage = i224 + 2;
                iArr111[i224 + 1] = iArr111[i224 - 1];
                iArr111[i224] = iArr111[i224 - 2];
                return 0;
            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                int i226 = this.IsEnabledMessage;
                int i227 = i226 - 1;
                this.WakelockPlusApiCodec[i227] = null;
                int[] iArr112 = this.ToggleMessageCompanion;
                iArr112[i226] = iArr112[i226 - 2];
                iArr112[i227] = iArr112[i226 - 3];
                this.IsEnabledMessage = i226 + 2;
                iArr112[i226 + 1] = -1;
                return 0;
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                int i228 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i228 - 1] = null;
                int[] iArr113 = this.ToggleMessageCompanion;
                iArr113[i228 - 3] = iArr113[i228 - 2] | iArr113[i228 - 3];
                int i229 = i228 - 3;
                this.IsEnabledMessage = i229;
                iArr113[i228 - 4] = iArr113[i228 - 4] & iArr113[i229];
                return 0;
            case 131:
                int[] iArr114 = this.ToggleMessageCompanion;
                int i230 = this.IsEnabledMessage;
                int i231 = iArr114[i230 - 1];
                iArr114[i230] = i231;
                iArr114[i230 - 1] = iArr114[i230 - 2];
                iArr114[i230 - 2] = iArr114[i230 - 3];
                iArr114[i230 - 3] = i231;
                this.WakelockPlusApiCodec[i230] = null;
                this.IsEnabledMessage = i230 + 2;
                iArr114[i230 + 1] = iArr114[i230 - 1];
                iArr114[i230] = iArr114[i230 - 2];
                return 0;
            case 132:
                int i232 = this.IsEnabledMessage;
                int i233 = i232 - 1;
                int[] iArr115 = this.ToggleMessageCompanion;
                iArr115[i232 - 2] = iArr115[i232 - 2] | iArr115[i233];
                this.IsEnabledMessage = i232 + 1;
                iArr115[i232] = iArr115[i232 - 2];
                iArr115[i233] = iArr115[i232 - 3];
                return 0;
            case 133:
                int[] iArr116 = this.ToggleMessageCompanion;
                int i234 = this.IsEnabledMessage;
                iArr116[i234] = -1;
                iArr116[i234 - 1] = iArr116[i234 - 1] ^ iArr116[i234];
                int i235 = i234 - 1;
                this.IsEnabledMessage = i235;
                iArr116[i234 - 2] = iArr116[i234 - 2] & iArr116[i235];
                return 0;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                int[] iArr117 = this.ToggleMessageCompanion;
                int i236 = this.IsEnabledMessage;
                int i237 = iArr117[i236 - 1];
                iArr117[i236] = i237;
                iArr117[i236 - 1] = iArr117[i236 - 2];
                iArr117[i236 - 2] = iArr117[i236 - 3];
                iArr117[i236 - 3] = i237;
                this.WakelockPlusApiCodec[i236] = null;
                int i238 = i236 - 1;
                this.IsEnabledMessage = i238;
                iArr117[i236 - 2] = iArr117[i236 - 2] | iArr117[i238];
                return 0;
            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                int i239 = this.IsEnabledMessage;
                int i240 = i239 - 1;
                int[] iArr118 = this.ToggleMessageCompanion;
                iArr118[i239 - 2] = iArr118[i239 - 2] & iArr118[i240];
                iArr118[i240] = iArr118[14];
                this.IsEnabledMessage = i239 + 2;
                iArr118[i239 + 1] = iArr118[i239 - 1];
                iArr118[i239] = iArr118[i239 - 2];
                return 0;
            case 136:
                int i241 = this.IsEnabledMessage;
                int i242 = i241 - 1;
                int[] iArr119 = this.ToggleMessageCompanion;
                iArr119[i241 - 2] = iArr119[i241 - 2] | iArr119[i242];
                iArr119[i242] = -1;
                this.IsEnabledMessage = i241 + 2;
                iArr119[i241 + 1] = iArr119[i241 - 1];
                iArr119[i241] = iArr119[i241 - 2];
                return 0;
            case 137:
                int i243 = this.IsEnabledMessage;
                int i244 = i243 - 1;
                int[] iArr120 = this.ToggleMessageCompanion;
                iArr120[i243 - 2] = iArr120[i243 - 2] & iArr120[i244];
                int i245 = iArr120[i243 - 2];
                iArr120[i244] = i245;
                iArr120[i243 - 2] = iArr120[i243 - 3];
                iArr120[i243 - 3] = iArr120[i243 - 4];
                iArr120[i243 - 4] = i245;
                int i246 = i243 - 1;
                this.IsEnabledMessage = i246;
                this.WakelockPlusApiCodec[i246] = null;
                return 0;
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                int i247 = this.IsEnabledMessage;
                int i248 = i247 - 1;
                int[] iArr121 = this.ToggleMessageCompanion;
                iArr121[i247 - 2] = iArr121[i247 - 2] & iArr121[i248];
                this.IsEnabledMessage = i247;
                iArr121[i248] = iArr121[15];
                return 0;
            case 139:
                int[] iArr122 = this.ToggleMessageCompanion;
                int i249 = this.IsEnabledMessage;
                iArr122[i249] = -1;
                this.IsEnabledMessage = i249 + 3;
                iArr122[i249 + 2] = iArr122[i249];
                iArr122[i249 + 1] = iArr122[i249 - 1];
                return 0;
            case 140:
                int i250 = this.IsEnabledMessage;
                int[] iArr123 = this.ToggleMessageCompanion;
                iArr123[i250 - 2] = iArr123[i250 - 1] ^ iArr123[i250 - 2];
                int i251 = i250 - 2;
                this.IsEnabledMessage = i251;
                this.WakelockPlusApiCodec[i251] = null;
                return 0;
            case 141:
                int[] iArr124 = this.ToggleMessageCompanion;
                int i252 = this.IsEnabledMessage;
                iArr124[i252] = iArr124[13];
                this.IsEnabledMessage = i252 + 3;
                iArr124[i252 + 2] = iArr124[i252];
                iArr124[i252 + 1] = iArr124[i252 - 1];
                return 0;
            case 142:
                int[] iArr125 = this.ToggleMessageCompanion;
                int i253 = this.IsEnabledMessage;
                iArr125[i253 - 1] = -iArr125[i253 - 1];
                int i254 = i253 - 1;
                iArr125[i253 - 2] = iArr125[i253 - 2] & iArr125[i254];
                this.IsEnabledMessage = i253;
                int i255 = iArr125[i253 - 2];
                iArr125[i254] = i255;
                iArr125[i253 - 2] = iArr125[i253 - 3];
                iArr125[i253 - 3] = iArr125[i253 - 4];
                iArr125[i253 - 4] = i255;
                return 0;
            case 143:
                int i256 = this.IsEnabledMessage;
                int[] iArr126 = this.ToggleMessageCompanion;
                iArr126[i256 - 2] = iArr126[i256 - 1] ^ iArr126[i256 - 2];
                int i257 = i256 - 2;
                this.IsEnabledMessage = i257;
                iArr126[i256 - 3] = iArr126[i256 - 3] - iArr126[i257];
                return 0;
            case 144:
                int i258 = this.IsEnabledMessage - 1;
                this.IsEnabledMessage = i258;
                int[] iArr127 = this.ToggleMessageCompanion;
                iArr127[18] = iArr127[i258];
                return 0;
            case 145:
                int i259 = this.IsEnabledMessage;
                int[] iArr128 = this.ToggleMessageCompanion;
                iArr128[i259 - 2] = iArr128[i259 - 2] * iArr128[i259 - 1];
                int i260 = i259 - 2;
                this.IsEnabledMessage = i260;
                iArr128[16] = iArr128[i260];
                return 0;
            case 146:
                int i261 = this.IsEnabledMessage;
                int[] iArr129 = this.ToggleMessageCompanion;
                iArr129[i261 - 2] = iArr129[i261 - 2] * iArr129[i261 - 1];
                int i262 = i261 - 2;
                this.IsEnabledMessage = i262;
                iArr129[17] = iArr129[i262];
                return 0;
            case 147:
                int[] iArr130 = this.ToggleMessageCompanion;
                int i263 = this.IsEnabledMessage;
                this.IsEnabledMessage = i263 + 1;
                iArr130[i263] = iArr130[16];
                return 0;
            case 148:
                int[] iArr131 = this.ToggleMessageCompanion;
                int i264 = this.IsEnabledMessage;
                iArr131[i264] = iArr131[17];
                this.IsEnabledMessage = i264;
                iArr131[i264 - 1] = iArr131[i264 - 1] * iArr131[i264];
                return 0;
            case 149:
                int[] iArr132 = this.ToggleMessageCompanion;
                int i265 = this.IsEnabledMessage;
                iArr132[i265 - 1] = -iArr132[i265 - 1];
                this.IsEnabledMessage = i265 + 2;
                iArr132[i265 + 1] = iArr132[i265 - 1];
                iArr132[i265] = iArr132[i265 - 2];
                return 0;
            case ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS /* 150 */:
                int[] iArr133 = this.ToggleMessageCompanion;
                int i266 = this.IsEnabledMessage;
                iArr133[i266] = iArr133[17];
                iArr133[i266 + 1] = -1;
                this.IsEnabledMessage = i266 + 4;
                iArr133[i266 + 3] = iArr133[i266 + 1];
                iArr133[i266 + 2] = iArr133[i266];
                return 0;
            case 151:
                int i267 = this.IsEnabledMessage;
                int i268 = i267 - 1;
                int[] iArr134 = this.ToggleMessageCompanion;
                iArr134[i267 - 2] = iArr134[i267 - 2] | iArr134[i268];
                this.IsEnabledMessage = i267;
                iArr134[i268] = iArr134[18];
                return 0;
            case 152:
                int i269 = this.IsEnabledMessage;
                int[] iArr135 = this.ToggleMessageCompanion;
                iArr135[i269 - 2] = iArr135[i269 - 1] | iArr135[i269 - 2];
                iArr135[i269 - 3] = iArr135[i269 - 2] & iArr135[i269 - 3];
                int i270 = i269 - 3;
                this.IsEnabledMessage = i270;
                iArr135[i269 - 4] = iArr135[i269 - 4] & iArr135[i270];
                return 0;
            case 153:
                int i271 = this.IsEnabledMessage;
                int i272 = i271 - 1;
                int[] iArr136 = this.ToggleMessageCompanion;
                iArr136[i271 - 2] = iArr136[i271 - 2] & iArr136[i272];
                iArr136[i271] = iArr136[i271 - 2];
                iArr136[i272] = iArr136[i271 - 3];
                this.IsEnabledMessage = i271;
                iArr136[i271 - 1] = iArr136[i271] ^ iArr136[i271 - 1];
                return 0;
            case 154:
                int i273 = this.IsEnabledMessage;
                int i274 = i273 - 1;
                this.WakelockPlusApiCodec[i274] = null;
                int[] iArr137 = this.ToggleMessageCompanion;
                iArr137[i273] = iArr137[i273 - 2];
                iArr137[i274] = iArr137[i273 - 3];
                this.IsEnabledMessage = i273;
                iArr137[i273 - 1] = iArr137[i273] ^ iArr137[i273 - 1];
                return 0;
            case 155:
                int[] iArr138 = this.ToggleMessageCompanion;
                int i275 = this.IsEnabledMessage;
                iArr138[i275] = iArr138[16];
                this.IsEnabledMessage = i275 + 2;
                iArr138[i275 + 1] = iArr138[17];
                return 0;
            case 156:
                int[] iArr139 = this.ToggleMessageCompanion;
                int i276 = this.IsEnabledMessage;
                this.IsEnabledMessage = i276 + 1;
                iArr139[i276] = iArr139[18];
                return 0;
            case 157:
                int i277 = this.IsEnabledMessage;
                int i278 = i277 - 1;
                int[] iArr140 = this.ToggleMessageCompanion;
                iArr140[i277 - 2] = iArr140[i277 - 2] | iArr140[i278];
                this.IsEnabledMessage = i277;
                int i279 = iArr140[i277 - 2];
                iArr140[i278] = i279;
                iArr140[i277 - 2] = iArr140[i277 - 3];
                iArr140[i277 - 3] = iArr140[i277 - 4];
                iArr140[i277 - 4] = i279;
                return 0;
            case 158:
                int i280 = this.IsEnabledMessage;
                int[] iArr141 = this.ToggleMessageCompanion;
                iArr141[i280 - 2] = iArr141[i280 - 1] | iArr141[i280 - 2];
                int i281 = i280 - 2;
                iArr141[i280 - 3] = iArr141[i280 - 3] * iArr141[i281];
                this.IsEnabledMessage = i280;
                iArr141[i280 - 1] = iArr141[i280 - 3];
                iArr141[i281] = iArr141[i280 - 4];
                return 0;
            case 159:
                int[] iArr142 = this.ToggleMessageCompanion;
                int i282 = this.IsEnabledMessage;
                iArr142[i282] = 1;
                iArr142[i282 - 1] = iArr142[i282 - 1] << iArr142[i282];
                this.IsEnabledMessage = i282 + 1;
                int i283 = iArr142[i282 - 1];
                iArr142[i282] = i283;
                iArr142[i282 - 1] = iArr142[i282 - 2];
                iArr142[i282 - 2] = iArr142[i282 - 3];
                iArr142[i282 - 3] = i283;
                return 0;
            case 160:
                int i284 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i284 - 1] = null;
                int[] iArr143 = this.ToggleMessageCompanion;
                iArr143[i284 - 3] = iArr143[i284 - 2] ^ iArr143[i284 - 3];
                int i285 = i284 - 3;
                this.IsEnabledMessage = i285;
                iArr143[i284 - 4] = iArr143[i284 - 4] - iArr143[i285];
                return 0;
            case 161:
                int[] iArr144 = this.ToggleMessageCompanion;
                int i286 = this.IsEnabledMessage;
                iArr144[i286] = iArr144[18];
                iArr144[i286 + 2] = iArr144[i286];
                iArr144[i286 + 1] = iArr144[i286 - 1];
                this.IsEnabledMessage = i286 + 5;
                iArr144[i286 + 4] = iArr144[i286 + 2];
                iArr144[i286 + 3] = iArr144[i286 + 1];
                return 0;
            case 162:
                int i287 = this.IsEnabledMessage;
                int[] iArr145 = this.ToggleMessageCompanion;
                iArr145[i287 - 2] = iArr145[i287 - 1] ^ iArr145[i287 - 2];
                int i288 = i287 - 2;
                iArr145[i287 - 3] = iArr145[i287 - 3] & iArr145[i288];
                this.IsEnabledMessage = i287 - 1;
                int i289 = iArr145[i287 - 3];
                iArr145[i288] = i289;
                iArr145[i287 - 3] = iArr145[i287 - 4];
                iArr145[i287 - 4] = iArr145[i287 - 5];
                iArr145[i287 - 5] = i289;
                return 0;
            case 163:
                int i290 = this.IsEnabledMessage;
                int i291 = i290 - 1;
                int[] iArr146 = this.ToggleMessageCompanion;
                iArr146[i290 - 2] = iArr146[i290 - 2] * iArr146[i291];
                iArr146[i290 - 2] = -iArr146[i290 - 2];
                this.IsEnabledMessage = i290 + 1;
                iArr146[i290] = iArr146[i290 - 2];
                iArr146[i291] = iArr146[i290 - 3];
                return 0;
            case 164:
                int i292 = this.IsEnabledMessage;
                int[] iArr147 = this.ToggleMessageCompanion;
                iArr147[i292 - 2] = iArr147[i292 - 1] & iArr147[i292 - 2];
                int i293 = i292 - 2;
                iArr147[i292 - 3] = iArr147[i292 - 3] | iArr147[i293];
                this.IsEnabledMessage = i292 - 1;
                iArr147[i293] = 1;
                return 0;
            case 165:
                int i294 = this.IsEnabledMessage;
                int i295 = i294 - 1;
                int[] iArr148 = this.ToggleMessageCompanion;
                iArr148[i294 - 2] = iArr148[i294 - 2] << iArr148[i295];
                this.IsEnabledMessage = i294;
                int i296 = iArr148[i294 - 2];
                iArr148[i295] = i296;
                iArr148[i294 - 2] = iArr148[i294 - 3];
                iArr148[i294 - 3] = iArr148[i294 - 4];
                iArr148[i294 - 4] = i296;
                return 0;
            case 166:
                int[] iArr149 = this.ToggleMessageCompanion;
                int i297 = this.IsEnabledMessage;
                iArr149[i297 - 1] = -iArr149[i297 - 1];
                iArr149[i297 + 1] = iArr149[i297 - 1];
                iArr149[i297] = iArr149[i297 - 2];
                int i298 = i297 + 1;
                this.IsEnabledMessage = i298;
                iArr149[i297] = iArr149[i298] & iArr149[i297];
                return 0;
            case 167:
                int i299 = this.IsEnabledMessage;
                int i300 = i299 - 1;
                this.IsEnabledMessage = i300;
                int[] iArr150 = this.ToggleMessageCompanion;
                iArr150[i299 - 2] = iArr150[i300] & iArr150[i299 - 2];
                iArr150[i299 - 2] = -iArr150[i299 - 2];
                return 0;
            case 168:
                int[] iArr151 = this.ToggleMessageCompanion;
                int i301 = this.IsEnabledMessage;
                iArr151[i301] = iArr151[16];
                this.IsEnabledMessage = i301 + 2;
                iArr151[i301 + 1] = -1;
                return 0;
            case 169:
                int i302 = this.IsEnabledMessage;
                int i303 = i302 - 1;
                int[] iArr152 = this.ToggleMessageCompanion;
                iArr152[i302 - 2] = iArr152[i302 - 2] & iArr152[i303];
                this.IsEnabledMessage = i302;
                iArr152[i303] = iArr152[18];
                return 0;
            case 170:
                int i304 = this.IsEnabledMessage;
                int i305 = i304 - 1;
                int[] iArr153 = this.ToggleMessageCompanion;
                iArr153[i304 - 2] = iArr153[i304 - 2] | iArr153[i305];
                iArr153[i304] = iArr153[i304 - 2];
                iArr153[i305] = iArr153[i304 - 3];
                this.IsEnabledMessage = i304 + 3;
                iArr153[i304 + 2] = iArr153[i304];
                iArr153[i304 + 1] = iArr153[i304 - 1];
                return 0;
            case 171:
                int i306 = this.IsEnabledMessage;
                int i307 = i306 - 1;
                int[] iArr154 = this.ToggleMessageCompanion;
                iArr154[i306 - 2] = iArr154[i306 - 2] | iArr154[i307];
                int i308 = iArr154[i306 - 2];
                iArr154[i307] = i308;
                iArr154[i306 - 2] = iArr154[i306 - 3];
                iArr154[i306 - 3] = iArr154[i306 - 4];
                iArr154[i306 - 4] = i308;
                int i309 = i306 - 1;
                this.IsEnabledMessage = i309;
                this.WakelockPlusApiCodec[i309] = null;
                return 0;
            case TsExtractor.TS_STREAM_TYPE_AC4 /* 172 */:
                int[] iArr155 = this.ToggleMessageCompanion;
                int i310 = this.IsEnabledMessage;
                iArr155[i310] = iArr155[16];
                this.IsEnabledMessage = i310 + 2;
                iArr155[i310 + 1] = iArr155[18];
                return 0;
            case 173:
                int i311 = this.IsEnabledMessage;
                int i312 = i311 - 1;
                int[] iArr156 = this.ToggleMessageCompanion;
                iArr156[i311 - 2] = iArr156[i311 - 2] ^ iArr156[i312];
                this.IsEnabledMessage = i311 + 1;
                iArr156[i311] = iArr156[i311 - 2];
                iArr156[i312] = iArr156[i311 - 3];
                return 0;
            case 174:
                int[] iArr157 = this.ToggleMessageCompanion;
                int i313 = this.IsEnabledMessage;
                int i314 = iArr157[i313 - 1];
                iArr157[i313 - 1] = iArr157[i313 - 2];
                iArr157[i313 - 2] = i314;
                iArr157[i313] = -1;
                this.IsEnabledMessage = i313;
                iArr157[i313 - 1] = iArr157[i313] ^ iArr157[i313 - 1];
                return 0;
            case 175:
                int i315 = this.IsEnabledMessage;
                int[] iArr158 = this.ToggleMessageCompanion;
                iArr158[i315 - 2] = iArr158[i315 - 1] & iArr158[i315 - 2];
                int i316 = i315 - 2;
                iArr158[i315 - 3] = iArr158[i315 - 3] | iArr158[i316];
                this.IsEnabledMessage = i315 - 1;
                int i317 = iArr158[i315 - 3];
                iArr158[i316] = i317;
                iArr158[i315 - 3] = iArr158[i315 - 4];
                iArr158[i315 - 4] = iArr158[i315 - 5];
                iArr158[i315 - 5] = i317;
                return 0;
            case 176:
                int[] iArr159 = this.ToggleMessageCompanion;
                int i318 = this.IsEnabledMessage;
                iArr159[i318] = iArr159[17];
                iArr159[i318 + 1] = iArr159[18];
                int i319 = i318 + 1;
                this.IsEnabledMessage = i319;
                iArr159[i318] = iArr159[i319] | iArr159[i318];
                return 0;
            case 177:
                int i320 = this.IsEnabledMessage;
                int i321 = i320 - 2;
                this.IsEnabledMessage = i321;
                int[] iArr160 = this.ToggleMessageCompanion;
                this.ColorUtils = iArr160[i321] <= iArr160[i320 - 1] ? 0 : 1;
                return 0;
            case 178:
                int[] iArr161 = this.ToggleMessageCompanion;
                int i322 = this.IsEnabledMessage;
                this.IsEnabledMessage = i322 + 1;
                iArr161[i322] = 90;
                return 0;
            case 179:
                int[] iArr162 = this.ToggleMessageCompanion;
                int i323 = this.IsEnabledMessage;
                this.IsEnabledMessage = i323 + 1;
                iArr162[i323] = 0;
                return 0;
            case 180:
                int[] iArr163 = this.ToggleMessageCompanion;
                int i324 = this.IsEnabledMessage;
                this.IsEnabledMessage = i324 + 1;
                iArr163[i324] = 59;
                iArr163[i324] = -iArr163[i324];
                return 0;
            case 181:
                int[] iArr164 = this.ToggleMessageCompanion;
                int i325 = this.IsEnabledMessage;
                iArr164[i325] = iArr164[i325 - 1];
                iArr164[i325] = -iArr164[i325];
                this.IsEnabledMessage = i325 + 2;
                iArr164[i325 + 1] = -1;
                return 0;
            case 182:
                int i326 = this.IsEnabledMessage;
                int i327 = i326 - 1;
                this.IsEnabledMessage = i327;
                this.WakelockPlusApiCodec[i327] = null;
                int[] iArr165 = this.ToggleMessageCompanion;
                iArr165[i326 - 2] = -iArr165[i326 - 2];
                return 0;
            case 183:
                int[] iArr166 = this.ToggleMessageCompanion;
                int i328 = this.IsEnabledMessage;
                iArr166[i328 + 1] = iArr166[i328 - 1];
                iArr166[i328] = iArr166[i328 - 2];
                iArr166[i328 + 1] = -iArr166[i328 + 1];
                int i329 = i328 + 1;
                this.IsEnabledMessage = i329;
                iArr166[i328] = iArr166[i329] & iArr166[i328];
                return 0;
            case 184:
                int i330 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i330 - 1] = null;
                int[] iArr167 = this.ToggleMessageCompanion;
                iArr167[i330 - 2] = -iArr167[i330 - 2];
                int i331 = i330 - 2;
                this.IsEnabledMessage = i331;
                iArr167[i330 - 3] = iArr167[i330 - 3] | iArr167[i331];
                return 0;
            case 185:
                int i332 = this.IsEnabledMessage;
                int i333 = i332 - 1;
                int[] iArr168 = this.ToggleMessageCompanion;
                iArr168[i332 - 2] = iArr168[i332 - 2] + iArr168[i333];
                this.IsEnabledMessage = i332;
                iArr168[i333] = iArr168[i332 - 2];
                return 0;
            case 186:
                int[] iArr169 = this.ToggleMessageCompanion;
                int i334 = this.IsEnabledMessage;
                iArr169[i334] = 2;
                this.IsEnabledMessage = i334 + 2;
                iArr169[i334 + 1] = 4;
                return 0;
            case 187:
                int i335 = this.IsEnabledMessage;
                int[] iArr170 = this.ToggleMessageCompanion;
                iArr170[i335 - 2] = iArr170[i335 - 2] >>> iArr170[i335 - 1];
                int i336 = i335 - 2;
                this.IsEnabledMessage = i336;
                this.WakelockPlusApiCodec[i336] = null;
                return 0;
            case 188:
                int[] iArr171 = this.ToggleMessageCompanion;
                int i337 = this.IsEnabledMessage;
                this.IsEnabledMessage = i337 + 1;
                iArr171[i337] = 125;
                return 0;
            case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
                int[] iArr172 = this.ToggleMessageCompanion;
                int i338 = this.IsEnabledMessage;
                Object[] objArr14 = this.WakelockPlusApiCodec;
                Object obj7 = objArr14[i338 - 1];
                objArr14[i338 - 1] = null;
                iArr172[i338 - 1] = ((int[]) obj7).length;
                int i339 = i338 - 1;
                this.IsEnabledMessage = i339;
                objArr14[i339] = null;
                return 0;
            case 190:
                int[] iArr173 = this.ToggleMessageCompanion;
                int i340 = this.IsEnabledMessage;
                iArr173[i340] = 49;
                this.IsEnabledMessage = i340 + 3;
                iArr173[i340 + 2] = iArr173[i340];
                iArr173[i340 + 1] = iArr173[i340 - 1];
                return 0;
            case 191:
                int[] iArr174 = this.ToggleMessageCompanion;
                int i341 = this.IsEnabledMessage;
                this.IsEnabledMessage = i341 + 2;
                iArr174[i341 + 1] = iArr174[i341 - 1];
                iArr174[i341] = iArr174[i341 - 2];
                iArr174[i341 + 1] = -iArr174[i341 + 1];
                return 0;
            case 192:
                int[] iArr175 = this.ToggleMessageCompanion;
                int i342 = this.IsEnabledMessage;
                iArr175[i342 - 1] = -iArr175[i342 - 1];
                int i343 = i342 - 1;
                this.IsEnabledMessage = i343;
                iArr175[i342 - 2] = iArr175[i342 - 2] & iArr175[i343];
                return 0;
            case 193:
                int i344 = this.IsEnabledMessage;
                int i345 = i344 - 1;
                int[] iArr176 = this.ToggleMessageCompanion;
                iArr176[i344 - 2] = iArr176[i344 - 2] + iArr176[i345];
                iArr176[i345] = iArr176[i344 - 2];
                this.IsEnabledMessage = i344 + 1;
                iArr176[i344] = 128;
                return 0;
            case 194:
                int[] iArr177 = this.ToggleMessageCompanion;
                int i346 = this.IsEnabledMessage;
                this.IsEnabledMessage = i346 + 1;
                iArr177[i346] = 96;
                return 0;
            case 195:
                int[] iArr178 = this.ToggleMessageCompanion;
                int i347 = this.IsEnabledMessage;
                this.IsEnabledMessage = i347 + 1;
                iArr178[i347] = 71;
                return 0;
            case 196:
                int[] iArr179 = this.ToggleMessageCompanion;
                int i348 = this.IsEnabledMessage;
                this.IsEnabledMessage = i348 + 1;
                iArr179[i348] = 30;
                return 0;
            case 197:
                int[] iArr180 = this.ToggleMessageCompanion;
                int i349 = this.IsEnabledMessage;
                this.IsEnabledMessage = i349 + 1;
                iArr180[i349] = 69;
                return 0;
            case 198:
                int[] iArr181 = this.ToggleMessageCompanion;
                int i350 = this.IsEnabledMessage;
                this.IsEnabledMessage = i350 + 1;
                iArr181[i350] = 67;
                return 0;
            case 199:
                int[] iArr182 = this.ToggleMessageCompanion;
                int i351 = this.IsEnabledMessage;
                this.IsEnabledMessage = i351 + 1;
                iArr182[i351] = 25;
                return 0;
            case 200:
                int[] iArr183 = this.ToggleMessageCompanion;
                int i352 = this.IsEnabledMessage;
                this.IsEnabledMessage = i352 + 1;
                iArr183[i352] = 83;
                return 0;
            case 201:
                int[] iArr184 = this.ToggleMessageCompanion;
                int i353 = this.IsEnabledMessage;
                iArr184[i353 - 1] = -iArr184[i353 - 1];
                this.IsEnabledMessage = i353 + 1;
                iArr184[i353] = iArr184[i353 - 1];
                return 0;
            case DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER /* 202 */:
                int i354 = this.IsEnabledMessage;
                int i355 = i354 - 1;
                this.IsEnabledMessage = i355;
                int[] iArr185 = this.ToggleMessageCompanion;
                iArr185[i354 - 2] = iArr185[i355] & iArr185[i354 - 2];
                int i356 = iArr185[i354 - 2];
                iArr185[i354 - 2] = iArr185[i354 - 3];
                iArr185[i354 - 3] = i356;
                return 0;
            case DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER /* 203 */:
                int i357 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i357 - 1] = null;
                int i358 = i357 - 2;
                this.IsEnabledMessage = i358;
                int[] iArr186 = this.ToggleMessageCompanion;
                iArr186[i357 - 3] = iArr186[i357 - 3] - iArr186[i358];
                return 0;
            case 204:
                int i359 = this.IsEnabledMessage;
                int[] iArr187 = this.ToggleMessageCompanion;
                iArr187[i359 - 2] = iArr187[i359 - 1] ^ iArr187[i359 - 2];
                int i360 = i359 - 2;
                iArr187[i359 - 3] = iArr187[i359 - 3] - iArr187[i360];
                this.IsEnabledMessage = i359 - 1;
                iArr187[i360] = iArr187[i359 - 3];
                return 0;
            case 205:
                int[] iArr188 = this.ToggleMessageCompanion;
                int i361 = this.IsEnabledMessage;
                iArr188[i361] = 73;
                this.IsEnabledMessage = i361;
                iArr188[i361 - 1] = iArr188[i361 - 1] + iArr188[i361];
                return 0;
            case 206:
                int[] iArr189 = this.ToggleMessageCompanion;
                int i362 = this.IsEnabledMessage;
                this.IsEnabledMessage = i362 + 1;
                iArr189[i362] = 16;
                return 0;
            case 207:
                int[] iArr190 = this.ToggleMessageCompanion;
                int i363 = this.IsEnabledMessage;
                iArr190[i363] = 111;
                iArr190[i363] = -iArr190[i363];
                this.IsEnabledMessage = i363 + 2;
                iArr190[i363 + 1] = iArr190[i363];
                return 0;
            case 208:
                int[] iArr191 = this.ToggleMessageCompanion;
                int i364 = this.IsEnabledMessage;
                int i365 = iArr191[i364 - 1];
                iArr191[i364 - 1] = iArr191[i364 - 2];
                iArr191[i364 - 2] = i365;
                int i366 = i364 - 1;
                this.IsEnabledMessage = i366;
                this.WakelockPlusApiCodec[i366] = null;
                return 0;
            case 209:
                int i367 = this.IsEnabledMessage;
                int i368 = i367 - 1;
                int[] iArr192 = this.ToggleMessageCompanion;
                iArr192[i367 - 2] = iArr192[i367 - 2] - iArr192[i368];
                iArr192[i368] = 1;
                int i369 = i367 - 1;
                this.IsEnabledMessage = i369;
                iArr192[i367 - 2] = iArr192[i367 - 2] - iArr192[i369];
                return 0;
            case 210:
                int[] iArr193 = this.ToggleMessageCompanion;
                int i370 = this.IsEnabledMessage;
                iArr193[i370] = iArr193[i370 - 1];
                iArr193[i370 + 1] = 128;
                int i371 = i370 + 1;
                this.IsEnabledMessage = i371;
                iArr193[i370] = iArr193[i370] % iArr193[i371];
                return 0;
            case Primes.SMALL_FACTOR_LIMIT /* 211 */:
                int[] iArr194 = this.ToggleMessageCompanion;
                int i372 = this.IsEnabledMessage;
                this.IsEnabledMessage = i372 + 1;
                iArr194[i372] = 1;
                return 0;
            case 212:
                int i373 = this.IsEnabledMessage;
                int i374 = i373 - 1;
                int[] iArr195 = this.ToggleMessageCompanion;
                iArr195[i373 - 2] = iArr195[i373 - 2] & iArr195[i374];
                iArr195[i374] = 1;
                int i375 = i373 - 1;
                this.IsEnabledMessage = i375;
                iArr195[i373 - 2] = iArr195[i373 - 2] << iArr195[i375];
                return 0;
            case 213:
                int[] iArr196 = this.ToggleMessageCompanion;
                int i376 = this.IsEnabledMessage;
                iArr196[i376 - 1] = -iArr196[i376 - 1];
                int i377 = i376 - 1;
                this.IsEnabledMessage = i377;
                iArr196[i376 - 2] = iArr196[i376 - 2] | iArr196[i377];
                return 0;
            case 214:
                int[] iArr197 = this.ToggleMessageCompanion;
                int i378 = this.IsEnabledMessage;
                this.IsEnabledMessage = i378 + 1;
                iArr197[i378] = 91;
                return 0;
            case ModuleDescriptor.MODULE_VERSION /* 215 */:
                int i379 = this.IsEnabledMessage;
                int i380 = i379 - 1;
                int[] iArr198 = this.ToggleMessageCompanion;
                iArr198[i379 - 2] = iArr198[i379 - 2] & iArr198[i380];
                this.IsEnabledMessage = i379;
                iArr198[i380] = 1;
                return 0;
            case 216:
                int i381 = this.IsEnabledMessage;
                int[] iArr199 = this.ToggleMessageCompanion;
                iArr199[i381 - 2] = iArr199[i381 - 2] << iArr199[i381 - 1];
                int i382 = i381 - 2;
                iArr199[i381 - 3] = iArr199[i381 - 3] + iArr199[i382];
                this.IsEnabledMessage = i381 - 1;
                iArr199[i382] = iArr199[i381 - 3];
                return 0;
            case 217:
                int[] iArr200 = this.ToggleMessageCompanion;
                int i383 = this.IsEnabledMessage;
                iArr200[i383] = 67;
                iArr200[i383] = -iArr200[i383];
                this.IsEnabledMessage = i383 + 3;
                iArr200[i383 + 2] = iArr200[i383];
                iArr200[i383 + 1] = iArr200[i383 - 1];
                return 0;
            case 218:
                int[] iArr201 = this.ToggleMessageCompanion;
                int i384 = this.IsEnabledMessage;
                iArr201[i384 - 1] = -iArr201[i384 - 1];
                iArr201[i384 + 1] = iArr201[i384 - 1];
                iArr201[i384] = iArr201[i384 - 2];
                this.IsEnabledMessage = i384 + 3;
                iArr201[i384 + 2] = -1;
                return 0;
            case 219:
                int[] iArr202 = this.ToggleMessageCompanion;
                int i385 = this.IsEnabledMessage;
                iArr202[i385] = 1;
                this.IsEnabledMessage = i385;
                iArr202[i385 - 1] = iArr202[i385 - 1] << iArr202[i385];
                iArr202[i385 - 1] = -iArr202[i385 - 1];
                return 0;
            case 220:
                int[] iArr203 = this.ToggleMessageCompanion;
                int i386 = this.IsEnabledMessage;
                iArr203[i386 + 1] = iArr203[i386 - 1];
                iArr203[i386] = iArr203[i386 - 2];
                iArr203[i386 + 1] = -iArr203[i386 + 1];
                int i387 = i386 + 1;
                this.IsEnabledMessage = i387;
                iArr203[i386] = iArr203[i387] | iArr203[i386];
                return 0;
            case 221:
                int i388 = this.IsEnabledMessage;
                int i389 = i388 - 1;
                int[] iArr204 = this.ToggleMessageCompanion;
                iArr204[i388 - 2] = iArr204[i388 - 2] - iArr204[i389];
                iArr204[i389] = iArr204[i388 - 2];
                this.IsEnabledMessage = i388 + 1;
                iArr204[i388] = 128;
                return 0;
            case 222:
                int[] iArr205 = this.ToggleMessageCompanion;
                int i390 = this.IsEnabledMessage;
                this.IsEnabledMessage = i390 + 1;
                iArr205[i390] = 32;
                return 0;
            case 223:
                Object[] objArr15 = this.WakelockPlusApiCodec;
                int i391 = this.IsEnabledMessage;
                objArr15[i391] = objArr15[i391 - 1];
                this.IsEnabledMessage = i391;
                Object obj8 = objArr15[i391];
                objArr15[i391] = null;
                objArr15[13] = obj8;
                return 0;
            case 224:
                Object[] objArr16 = this.WakelockPlusApiCodec;
                int i392 = this.IsEnabledMessage;
                objArr16[i392] = objArr16[13];
                this.IsEnabledMessage = i392 + 2;
                objArr16[i392 + 1] = objArr16[12];
                return 0;
            case 225:
                int[] iArr206 = this.ToggleMessageCompanion;
                int i393 = this.IsEnabledMessage;
                this.IsEnabledMessage = i393 + 1;
                iArr206[i393] = 97;
                return 0;
            case 226:
                int[] iArr207 = this.ToggleMessageCompanion;
                int i394 = this.IsEnabledMessage;
                iArr207[i394] = 121;
                this.IsEnabledMessage = i394 + 3;
                iArr207[i394 + 2] = iArr207[i394];
                iArr207[i394 + 1] = iArr207[i394 - 1];
                return 0;
            case 227:
                int i395 = this.IsEnabledMessage;
                int[] iArr208 = this.ToggleMessageCompanion;
                iArr208[i395 - 2] = iArr208[i395 - 1] & iArr208[i395 - 2];
                int i396 = i395 - 2;
                this.IsEnabledMessage = i396;
                iArr208[i395 - 3] = iArr208[i396] | iArr208[i395 - 3];
                iArr208[i395 - 3] = -iArr208[i395 - 3];
                return 0;
            case 228:
                int[] iArr209 = this.ToggleMessageCompanion;
                int i397 = this.IsEnabledMessage;
                iArr209[i397] = iArr209[i397 - 1];
                iArr209[i397 + 1] = -1;
                int i398 = i397 + 1;
                this.IsEnabledMessage = i398;
                iArr209[i397] = iArr209[i398] ^ iArr209[i397];
                return 0;
            case 229:
                int[] iArr210 = this.ToggleMessageCompanion;
                int i399 = this.IsEnabledMessage;
                this.IsEnabledMessage = i399 + 1;
                iArr210[i399] = 49;
                return 0;
            case 230:
                int i400 = this.IsEnabledMessage;
                int i401 = i400 - 1;
                this.WakelockPlusApiCodec[i401] = null;
                int[] iArr211 = this.ToggleMessageCompanion;
                iArr211[i400 - 2] = -iArr211[i400 - 2];
                this.IsEnabledMessage = i400 + 1;
                iArr211[i400] = iArr211[i400 - 2];
                iArr211[i401] = iArr211[i400 - 3];
                return 0;
            case 231:
                int i402 = this.IsEnabledMessage;
                this.WakelockPlusApiCodec[i402 - 1] = null;
                int i403 = i402 - 2;
                int[] iArr212 = this.ToggleMessageCompanion;
                iArr212[i402 - 3] = iArr212[i402 - 3] & iArr212[i403];
                this.IsEnabledMessage = i402 - 1;
                iArr212[i403] = 1;
                return 0;
            case 232:
                int i404 = this.IsEnabledMessage;
                int i405 = i404 - 1;
                int[] iArr213 = this.ToggleMessageCompanion;
                iArr213[i404 - 2] = iArr213[i404 - 2] << iArr213[i405];
                iArr213[i404 - 2] = -iArr213[i404 - 2];
                this.IsEnabledMessage = i404;
                iArr213[i405] = iArr213[i404 - 2];
                return 0;
            case 233:
                int i406 = this.IsEnabledMessage;
                int i407 = i406 - 1;
                this.IsEnabledMessage = i407;
                int[] iArr214 = this.ToggleMessageCompanion;
                iArr214[i406 - 2] = iArr214[i407] ^ iArr214[i406 - 2];
                int i408 = iArr214[i406 - 2];
                iArr214[i406 - 2] = iArr214[i406 - 3];
                iArr214[i406 - 3] = i408;
                return 0;
            case 234:
                int[] iArr215 = this.ToggleMessageCompanion;
                int i409 = this.IsEnabledMessage;
                iArr215[i409] = 91;
                iArr215[i409 + 1] = 0;
                int i410 = i409 + 1;
                this.IsEnabledMessage = i410;
                iArr215[i409] = iArr215[i409] / iArr215[i410];
                return 0;
            case 235:
                int[] iArr216 = this.ToggleMessageCompanion;
                int i411 = this.IsEnabledMessage;
                this.IsEnabledMessage = i411 + 1;
                iArr216[i411] = 43;
                return 0;
            case 236:
                int[] iArr217 = this.ToggleMessageCompanion;
                int i412 = this.IsEnabledMessage;
                this.IsEnabledMessage = i412 + 1;
                iArr217[i412] = 36;
                return 0;
            default:
                return i;
        }
    }

    public ColorUtilsCompanion(Object obj, Object obj2) {
        this.ToggleMessageCompanion = new int[21];
        this.ToggleMessage = new long[21];
        this.WakelockPlusApi = new float[21];
        this.Messages_gKt = new double[21];
        Object[] objArr = new Object[21];
        this.WakelockPlusApiCodec = objArr;
        objArr[11] = obj;
        objArr[12] = obj2;
        this.IsEnabledMessage = 0;
        this.WakelockPlusApiCompanion = -1;
    }

    public ColorUtilsCompanion(Object obj) {
        this.ToggleMessageCompanion = new int[21];
        this.ToggleMessage = new long[21];
        this.WakelockPlusApi = new float[21];
        this.Messages_gKt = new double[21];
        Object[] objArr = new Object[21];
        this.WakelockPlusApiCodec = objArr;
        objArr[11] = obj;
        this.IsEnabledMessage = 0;
        this.WakelockPlusApiCompanion = -1;
    }
}
