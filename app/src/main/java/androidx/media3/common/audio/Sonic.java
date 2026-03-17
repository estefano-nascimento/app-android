package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class Sonic {
    int ArtificialStackFrames;
    int ColorUtils;
    public int ColorUtilsCompanion;
    private final int CoroutineDebuggingKt;
    final int FlutterError;
    int ICustomTabsCallback;
    private final int ICustomTabsCallbackDefault;
    private short[] ICustomTabsService;
    private final int ICustomTabsServiceDefault;
    short[] IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    int Messages_gKt;
    short[] ToggleMessage;
    int ToggleMessageCompanion;
    int WakelockPlusApi;
    int WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    final float WakelockPlusApiCompanionExternalSyntheticLambda0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    final float WakelockPlusApiCompanioncodec2;
    final float _BOUNDARY;
    private final short[] _CREATION;

    public Sonic(int i, int i2, float f, float f2, int i3) {
        this.CoroutineDebuggingKt = i;
        this.IsEnabledMessageCompanion = i2;
        this._BOUNDARY = f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f2;
        this.WakelockPlusApiCompanioncodec2 = i / i3;
        this.ICustomTabsServiceDefault = i / 400;
        int i4 = i / 65;
        this.ICustomTabsCallbackDefault = i4;
        int i5 = i4 * 2;
        this.FlutterError = i5;
        this._CREATION = new short[i5];
        int i6 = i5 * i2;
        this.IsEnabledMessage = new short[i6];
        this.ToggleMessage = new short[i6];
        this.ICustomTabsService = new short[i6];
    }

    final short[] IsEnabledMessage(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.IsEnabledMessageCompanion;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    private void ColorUtils(short[] sArr, int i, int i2) {
        short[] sArrIsEnabledMessage = IsEnabledMessage(this.ToggleMessage, this.WakelockPlusApi, i2);
        this.ToggleMessage = sArrIsEnabledMessage;
        int i3 = this.IsEnabledMessageCompanion;
        System.arraycopy(sArr, i * i3, sArrIsEnabledMessage, this.WakelockPlusApi * i3, i3 * i2);
        this.WakelockPlusApi += i2;
    }

    private void ColorUtilsCompanion(short[] sArr, int i, int i2) {
        int i3 = this.FlutterError / i2;
        int i4 = this.IsEnabledMessageCompanion;
        int i5 = i2 * i4;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                i7 += sArr[(i6 * i5) + (i * i4) + i8];
            }
            this._CREATION[i6] = (short) (i7 / i5);
        }
    }

    private int IsEnabledMessageCompanion(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.IsEnabledMessageCompanion;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.WakelockPlusApiCompanion = i6 / i7;
        this.ColorUtils = i8 / i5;
        return i7;
    }

    final void IsEnabledMessage() {
        int iIsEnabledMessageCompanion;
        int i;
        int iMin;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.WakelockPlusApi;
        float f2 = this._BOUNDARY;
        float f3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        float f4 = f2 / f3;
        float f5 = this.WakelockPlusApiCompanioncodec2 * f3;
        double d = f4;
        float f6 = 1.0f;
        int i9 = 1;
        if (d > 1.00001d || d < 0.99999d) {
            int i10 = this.ColorUtilsCompanion;
            if (i10 >= this.FlutterError) {
                int i11 = 0;
                while (true) {
                    int i12 = this.ICustomTabsCallback;
                    if (i12 <= 0) {
                        short[] sArr = this.IsEnabledMessage;
                        int i13 = this.CoroutineDebuggingKt;
                        int i14 = i13 > 4000 ? i13 / 4000 : i9;
                        if (this.IsEnabledMessageCompanion == i9 && i14 == i9) {
                            iIsEnabledMessageCompanion = IsEnabledMessageCompanion(sArr, i11, this.ICustomTabsServiceDefault, this.ICustomTabsCallbackDefault);
                        } else {
                            ColorUtilsCompanion(sArr, i11, i14);
                            int iIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(this._CREATION, 0, this.ICustomTabsServiceDefault / i14, this.ICustomTabsCallbackDefault / i14);
                            if (i14 != i9) {
                                int i15 = iIsEnabledMessageCompanion2 * i14;
                                int i16 = i14 * 4;
                                int i17 = i15 - i16;
                                int i18 = i15 + i16;
                                int i19 = this.ICustomTabsServiceDefault;
                                if (i17 < i19) {
                                    i17 = i19;
                                }
                                int i20 = this.ICustomTabsCallbackDefault;
                                if (i18 > i20) {
                                    i18 = i20;
                                }
                                if (this.IsEnabledMessageCompanion == i9) {
                                    iIsEnabledMessageCompanion = IsEnabledMessageCompanion(sArr, i11, i17, i18);
                                } else {
                                    ColorUtilsCompanion(sArr, i11, i9);
                                    iIsEnabledMessageCompanion = IsEnabledMessageCompanion(this._CREATION, 0, i17, i18);
                                }
                            } else {
                                iIsEnabledMessageCompanion = iIsEnabledMessageCompanion2;
                            }
                        }
                        int i21 = this.WakelockPlusApiCompanion;
                        int i22 = (i21 == 0 || (i3 = this.WakelockPlusApiCodec) == 0 || this.ColorUtils > i21 * 3 || i21 * 2 <= this.WakelockPlusApiCompanionExternalSyntheticLambda1 * 3) ? iIsEnabledMessageCompanion : i3;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i21;
                        this.WakelockPlusApiCodec = iIsEnabledMessageCompanion;
                        if (d > 1.0d) {
                            short[] sArr2 = this.IsEnabledMessage;
                            if (f4 >= 2.0f) {
                                i2 = (int) (i22 / (f4 - f6));
                            } else {
                                this.ICustomTabsCallback = (int) ((i22 * (2.0f - f4)) / (f4 - f6));
                                i2 = i22;
                            }
                            short[] sArrIsEnabledMessage = IsEnabledMessage(this.ToggleMessage, this.WakelockPlusApi, i2);
                            this.ToggleMessage = sArrIsEnabledMessage;
                            int i23 = i2;
                            ColorUtils(i2, this.IsEnabledMessageCompanion, sArrIsEnabledMessage, this.WakelockPlusApi, sArr2, i11, sArr2, i11 + i22);
                            this.WakelockPlusApi += i23;
                            iMin = i22 + i23;
                        } else {
                            int i24 = i22;
                            short[] sArr3 = this.IsEnabledMessage;
                            if (f4 < 0.5f) {
                                i = (int) ((i24 * f4) / (f6 - f4));
                            } else {
                                this.ICustomTabsCallback = (int) ((i24 * ((2.0f * f4) - f6)) / (f6 - f4));
                                i = i24;
                            }
                            int i25 = i24 + i;
                            short[] sArrIsEnabledMessage2 = IsEnabledMessage(this.ToggleMessage, this.WakelockPlusApi, i25);
                            this.ToggleMessage = sArrIsEnabledMessage2;
                            int i26 = this.IsEnabledMessageCompanion;
                            System.arraycopy(sArr3, i11 * i26, sArrIsEnabledMessage2, this.WakelockPlusApi * i26, i26 * i24);
                            iMin = i;
                            ColorUtils(iMin, this.IsEnabledMessageCompanion, this.ToggleMessage, this.WakelockPlusApi + i24, sArr3, i11 + i24, sArr3, i11);
                            this.WakelockPlusApi += i25;
                        }
                    } else {
                        iMin = Math.min(this.FlutterError, i12);
                        ColorUtils(this.IsEnabledMessage, i11, iMin);
                        this.ICustomTabsCallback -= iMin;
                    }
                    i11 += iMin;
                    if (this.FlutterError + i11 > i10) {
                        break;
                    }
                    f6 = 1.0f;
                    i9 = 1;
                }
                int i27 = this.ColorUtilsCompanion - i11;
                short[] sArr4 = this.IsEnabledMessage;
                int i28 = this.IsEnabledMessageCompanion;
                System.arraycopy(sArr4, i11 * i28, sArr4, 0, i28 * i27);
                this.ColorUtilsCompanion = i27;
                f = 1.0f;
            }
            if (f5 != f || this.WakelockPlusApi == i8) {
            }
            int i29 = this.CoroutineDebuggingKt;
            int i30 = (int) (i29 / f5);
            while (true) {
                if (i30 <= 16384 && i29 <= 16384) {
                    break;
                }
                i30 /= 2;
                i29 /= 2;
            }
            int i31 = this.WakelockPlusApi - i8;
            short[] sArrIsEnabledMessage3 = IsEnabledMessage(this.ICustomTabsService, this.ArtificialStackFrames, i31);
            this.ICustomTabsService = sArrIsEnabledMessage3;
            short[] sArr5 = this.ToggleMessage;
            int i32 = this.IsEnabledMessageCompanion;
            System.arraycopy(sArr5, i8 * i32, sArrIsEnabledMessage3, this.ArtificialStackFrames * i32, i32 * i31);
            this.WakelockPlusApi = i8;
            this.ArtificialStackFrames += i31;
            int i33 = 0;
            while (true) {
                i4 = this.ArtificialStackFrames;
                i5 = i4 - 1;
                if (i33 >= i5) {
                    break;
                }
                while (true) {
                    int i34 = this.ToggleMessageCompanion;
                    i6 = this.Messages_gKt;
                    i7 = i34 + 1;
                    if (i7 * i30 <= i6 * i29) {
                        break;
                    }
                    this.ToggleMessage = IsEnabledMessage(this.ToggleMessage, this.WakelockPlusApi, 1);
                    int i35 = 0;
                    while (true) {
                        int i36 = this.IsEnabledMessageCompanion;
                        if (i35 < i36) {
                            short[] sArr6 = this.ToggleMessage;
                            int i37 = this.WakelockPlusApi;
                            short[] sArr7 = this.ICustomTabsService;
                            int i38 = (i37 * i36) + i35;
                            int i39 = (i36 * i33) + i35;
                            short s = sArr7[i39];
                            short s2 = sArr7[i39 + i36];
                            int i40 = this.Messages_gKt;
                            int i41 = this.ToggleMessageCompanion;
                            int i42 = (i41 + 1) * i30;
                            int i43 = i42 - (i40 * i29);
                            int i44 = i42 - (i41 * i30);
                            sArr6[i38] = (short) (((s * i43) + ((i44 - i43) * s2)) / i44);
                            i35++;
                        }
                    }
                    this.Messages_gKt++;
                    this.WakelockPlusApi++;
                }
                this.ToggleMessageCompanion = i7;
                if (i7 == i29) {
                    this.ToggleMessageCompanion = 0;
                    Assertions.FlutterError(i6 == i30);
                    this.Messages_gKt = 0;
                }
                i33++;
            }
            if (i5 != 0) {
                short[] sArr8 = this.ICustomTabsService;
                int i45 = this.IsEnabledMessageCompanion;
                System.arraycopy(sArr8, i5 * i45, sArr8, 0, (i4 - i5) * i45);
                this.ArtificialStackFrames -= i5;
                return;
            }
            return;
        }
        ColorUtils(this.IsEnabledMessage, 0, this.ColorUtilsCompanion);
        this.ColorUtilsCompanion = 0;
        f = 1.0f;
        if (f5 != f) {
        }
    }

    private static void ColorUtils(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }
}
