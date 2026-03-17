package androidx.media3.container;

import androidx.media3.common.ColorInfo;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class NalUnitUtil {
    public static final byte[] ColorUtils = {0, 0, 0, 1};
    public static final float[] IsEnabledMessageCompanion = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object IsEnabledMessage = new Object();
    private static int[] FlutterError = new int[10];

    public static final class SpsData {
        public final int ArtificialStackFrames;
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int CoroutineDebuggingKt;
        public final int FlutterError;
        public final boolean ICustomTabsCallback;
        public final float ICustomTabsCallbackDefault;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final boolean ToggleMessage;
        public final boolean ToggleMessageCompanion;
        public final int WakelockPlusApi;
        public final int WakelockPlusApiCodec;
        public final int WakelockPlusApiCompanion;
        public final int WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1;
        public final int WakelockPlusApiCompanioncodec2;
        public final int _BOUNDARY;
        public final int _CREATION;

        public SpsData(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, int i8, int i9, boolean z, boolean z2, int i10, int i11, int i12, boolean z3, int i13, int i14, int i15, int i16) {
            this.CoroutineDebuggingKt = i;
            this.Messages_gKt = i2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
            this._BOUNDARY = i4;
            this.ArtificialStackFrames = i5;
            this._CREATION = i6;
            this.WakelockPlusApi = i7;
            this.ICustomTabsCallbackDefault = f;
            this.ColorUtilsCompanion = i8;
            this.IsEnabledMessageCompanion = i9;
            this.ICustomTabsCallback = z;
            this.ToggleMessage = z2;
            this.WakelockPlusApiCompanion = i10;
            this.WakelockPlusApiCodec = i11;
            this.WakelockPlusApiCompanioncodec2 = i12;
            this.ToggleMessageCompanion = z3;
            this.FlutterError = i13;
            this.IsEnabledMessage = i14;
            this.ColorUtils = i15;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i16;
        }
    }

    public static final class H265SpsData {
        public final float ArtificialStackFrames;
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int CoroutineDebuggingKt;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final int ToggleMessage;
        public final int[] ToggleMessageCompanion;
        public final int WakelockPlusApi;
        public final int WakelockPlusApiCodec;
        public final int WakelockPlusApiCompanion;
        public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final int WakelockPlusApiCompanionExternalSyntheticLambda1;
        public final int WakelockPlusApiCompanioncodec2;
        public final int _CREATION;

        public H265SpsData(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int[] iArr, int i7, int i8, int i9, int i10, float f, int i11, int i12, int i13, int i14) {
            this.WakelockPlusApiCompanioncodec2 = i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
            this.WakelockPlusApi = i2;
            this.WakelockPlusApiCompanion = i3;
            this.IsEnabledMessageCompanion = i4;
            this.ColorUtils = i5;
            this.IsEnabledMessage = i6;
            this.ToggleMessageCompanion = iArr;
            this.Messages_gKt = i7;
            this._CREATION = i8;
            this.CoroutineDebuggingKt = i9;
            this.WakelockPlusApiCodec = i10;
            this.ArtificialStackFrames = f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i11;
            this.FlutterError = i12;
            this.ColorUtilsCompanion = i13;
            this.ToggleMessage = i14;
        }
    }

    public static final class PpsData {
        public final int ColorUtils;
        public final int FlutterError;
        public final boolean IsEnabledMessageCompanion;

        public PpsData(int i, int i2, boolean z) {
            this.FlutterError = i;
            this.ColorUtils = i2;
            this.IsEnabledMessageCompanion = z;
        }
    }

    public static int ColorUtils(byte[] bArr, int i) {
        int i2;
        synchronized (IsEnabledMessage) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                        break;
                    }
                    i3++;
                }
                if (i3 < i) {
                    int[] iArr = FlutterError;
                    if (iArr.length <= i4) {
                        FlutterError = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    FlutterError[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (i5 < i4) {
                int i8 = FlutterError[i5] - i6;
                System.arraycopy(bArr, i6, bArr, i7, i8);
                int i9 = i7 + i8;
                bArr[i9] = 0;
                bArr[i9 + 1] = 0;
                i6 += i8 + 3;
                i5++;
                i7 = i9 + 2;
            }
            System.arraycopy(bArr, i6, bArr, i7, i2 - i7);
        }
        return i2;
    }

    public static void IsEnabledMessageCompanion(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < iPosition) {
                int i4 = byteBuffer.get(i) & 255;
                if (i2 == 3) {
                    if (i4 == 1 && (byteBuffer.get(i3) & Ascii.US) == 7) {
                        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                        byteBufferDuplicate.position(i - 3);
                        byteBufferDuplicate.limit(iPosition);
                        byteBuffer.position(0);
                        byteBuffer.put(byteBufferDuplicate);
                        return;
                    }
                } else if (i4 == 0) {
                    i2++;
                }
                if (i4 != 0) {
                    i2 = 0;
                }
                i = i3;
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }

    public static boolean IsEnabledMessageCompanion(String str, byte b) {
        if ("video/avc".equals(str) && (b & Ascii.US) == 6) {
            return true;
        }
        return MimeTypes.VIDEO_H265.equals(str) && ((b & 126) >> 1) == 39;
    }

    public static int ColorUtilsCompanion(byte[] bArr, int i) {
        return bArr[i + 3] & Ascii.US;
    }

    public static int IsEnabledMessage(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    public static int FlutterError(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        Assertions.FlutterError(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (!zArr[0]) {
            if (i3 <= 1 || !zArr[1] || bArr[i] != 1) {
                if (i3 <= 2 || !zArr[2] || bArr[i] != 0 || bArr[i + 1] != 1) {
                    int i4 = i2 - 1;
                    int i5 = i + 2;
                    while (i5 < i4) {
                        byte b = bArr[i5];
                        if ((b & 254) == 0) {
                            int i6 = i5 - 2;
                            if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                                zArr[0] = false;
                                zArr[1] = false;
                                zArr[2] = false;
                                return i6;
                            }
                            i5 -= 2;
                        }
                        i5 += 3;
                    }
                    zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
                    zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
                    zArr[2] = bArr[i4] == 0;
                    return i2;
                }
                zArr[0] = false;
                zArr[1] = false;
                zArr[2] = false;
                return i - 1;
            }
            zArr[0] = false;
            zArr[1] = false;
            zArr[2] = false;
            return i - 2;
        }
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
        return i - 3;
    }

    public static void ColorUtilsCompanion(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    private NalUnitUtil() {
    }

    public static H265SpsData ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int iIsEnabledMessageCompanion;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i + 2, i2);
        int i11 = 4;
        parsableNalUnitBitArray.ColorUtilsCompanion(4);
        int iColorUtils = parsableNalUnitBitArray.ColorUtils(3);
        parsableNalUnitBitArray.IsEnabledMessage();
        int iColorUtils2 = parsableNalUnitBitArray.ColorUtils(2);
        boolean zFlutterError = parsableNalUnitBitArray.FlutterError();
        int iColorUtils3 = parsableNalUnitBitArray.ColorUtils(5);
        int i12 = 0;
        for (int i13 = 0; i13 < 32; i13++) {
            if (parsableNalUnitBitArray.FlutterError()) {
                i12 |= 1 << i13;
            }
        }
        int[] iArr2 = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr2[i14] = parsableNalUnitBitArray.ColorUtils(8);
        }
        int iColorUtils4 = parsableNalUnitBitArray.ColorUtils(8);
        int i15 = 0;
        for (int i16 = 0; i16 < iColorUtils; i16++) {
            if (parsableNalUnitBitArray.FlutterError()) {
                i15 += 89;
            }
            if (parsableNalUnitBitArray.FlutterError()) {
                i15 += 8;
            }
        }
        parsableNalUnitBitArray.ColorUtilsCompanion(i15);
        if (iColorUtils > 0) {
            parsableNalUnitBitArray.ColorUtilsCompanion((8 - iColorUtils) * 2);
        }
        int iColorUtilsCompanion = parsableNalUnitBitArray.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = parsableNalUnitBitArray.ColorUtilsCompanion();
        if (iColorUtilsCompanion2 == 3) {
            parsableNalUnitBitArray.IsEnabledMessage();
        }
        int iColorUtilsCompanion3 = parsableNalUnitBitArray.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = parsableNalUnitBitArray.ColorUtilsCompanion();
        if (parsableNalUnitBitArray.FlutterError()) {
            int iColorUtilsCompanion5 = parsableNalUnitBitArray.ColorUtilsCompanion();
            int iColorUtilsCompanion6 = parsableNalUnitBitArray.ColorUtilsCompanion();
            int iColorUtilsCompanion7 = parsableNalUnitBitArray.ColorUtilsCompanion();
            int iColorUtilsCompanion8 = parsableNalUnitBitArray.ColorUtilsCompanion();
            iColorUtilsCompanion3 -= ((iColorUtilsCompanion2 == 1 || iColorUtilsCompanion2 == 2) ? 2 : 1) * (iColorUtilsCompanion5 + iColorUtilsCompanion6);
            iColorUtilsCompanion4 -= (iColorUtilsCompanion2 == 1 ? 2 : 1) * (iColorUtilsCompanion7 + iColorUtilsCompanion8);
        }
        int i17 = iColorUtilsCompanion4;
        int i18 = iColorUtilsCompanion3;
        int i19 = i17;
        int iColorUtilsCompanion9 = parsableNalUnitBitArray.ColorUtilsCompanion();
        int iColorUtilsCompanion10 = parsableNalUnitBitArray.ColorUtilsCompanion();
        int iColorUtilsCompanion11 = parsableNalUnitBitArray.ColorUtilsCompanion();
        int iIsEnabledMessage = -1;
        int iMax = -1;
        for (int i20 = parsableNalUnitBitArray.FlutterError() ? 0 : iColorUtils; i20 <= iColorUtils; i20++) {
            parsableNalUnitBitArray.ColorUtilsCompanion();
            iMax = Math.max(parsableNalUnitBitArray.ColorUtilsCompanion(), iMax);
            parsableNalUnitBitArray.ColorUtilsCompanion();
        }
        parsableNalUnitBitArray.ColorUtilsCompanion();
        parsableNalUnitBitArray.ColorUtilsCompanion();
        parsableNalUnitBitArray.ColorUtilsCompanion();
        parsableNalUnitBitArray.ColorUtilsCompanion();
        parsableNalUnitBitArray.ColorUtilsCompanion();
        parsableNalUnitBitArray.ColorUtilsCompanion();
        if (parsableNalUnitBitArray.FlutterError() && parsableNalUnitBitArray.FlutterError()) {
            int i21 = 0;
            while (i21 < i11) {
                int i22 = 0;
                while (i22 < 6) {
                    if (parsableNalUnitBitArray.FlutterError()) {
                        int iMin = Math.min(64, 1 << ((i21 << 1) + i11));
                        if (i21 > 1) {
                            int iColorUtilsCompanion12 = parsableNalUnitBitArray.ColorUtilsCompanion();
                            int i23 = iColorUtilsCompanion12 % 2;
                            int i24 = (iColorUtilsCompanion12 + 1) / 2;
                        }
                        for (int i25 = 0; i25 < iMin; i25++) {
                            int iColorUtilsCompanion13 = parsableNalUnitBitArray.ColorUtilsCompanion();
                            int i26 = iColorUtilsCompanion13 % 2;
                            int i27 = (iColorUtilsCompanion13 + 1) / 2;
                        }
                    } else {
                        parsableNalUnitBitArray.ColorUtilsCompanion();
                    }
                    i22 += i21 == 3 ? 3 : 1;
                    i11 = 4;
                }
                i21++;
                i11 = 4;
            }
        }
        parsableNalUnitBitArray.ColorUtilsCompanion(2);
        if (parsableNalUnitBitArray.FlutterError()) {
            parsableNalUnitBitArray.ColorUtilsCompanion(8);
            parsableNalUnitBitArray.ColorUtilsCompanion();
            parsableNalUnitBitArray.ColorUtilsCompanion();
            parsableNalUnitBitArray.IsEnabledMessage();
        }
        int iColorUtilsCompanion14 = parsableNalUnitBitArray.ColorUtilsCompanion();
        int[] iArr3 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i28 = 0;
        int i29 = -1;
        int i30 = -1;
        while (i28 < iColorUtilsCompanion14) {
            if (i28 != 0 && parsableNalUnitBitArray.FlutterError()) {
                i7 = iColorUtilsCompanion14;
                int i31 = i29 + i30;
                int iColorUtilsCompanion15 = (1 - ((parsableNalUnitBitArray.FlutterError() ? 1 : 0) * 2)) * (parsableNalUnitBitArray.ColorUtilsCompanion() + 1);
                int i32 = i31 + 1;
                i8 = iMax;
                boolean[] zArr = new boolean[i32];
                iArr = iArr2;
                for (int i33 = 0; i33 <= i31; i33++) {
                    if (!parsableNalUnitBitArray.FlutterError()) {
                        zArr[i33] = parsableNalUnitBitArray.FlutterError();
                    } else {
                        zArr[i33] = true;
                    }
                }
                int[] iArr4 = new int[i32];
                int[] iArr5 = new int[i32];
                int i34 = 0;
                for (int i35 = i30 - 1; i35 >= 0; i35--) {
                    int i36 = iArrCopyOf[i35] + iColorUtilsCompanion15;
                    if (i36 < 0 && zArr[i29 + i35]) {
                        iArr4[i34] = i36;
                        i34++;
                    }
                }
                if (iColorUtilsCompanion15 < 0 && zArr[i31]) {
                    iArr4[i34] = iColorUtilsCompanion15;
                    i34++;
                }
                i10 = iColorUtilsCompanion2;
                int i37 = i34;
                i9 = i12;
                for (int i38 = 0; i38 < i29; i38++) {
                    int i39 = iArr3[i38] + iColorUtilsCompanion15;
                    if (i39 < 0 && zArr[i38]) {
                        iArr4[i37] = i39;
                        i37++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i37);
                int i40 = 0;
                for (int i41 = i29 - 1; i41 >= 0; i41--) {
                    int i42 = iArr3[i41] + iColorUtilsCompanion15;
                    if (i42 > 0 && zArr[i41]) {
                        iArr5[i40] = i42;
                        i40++;
                    }
                }
                if (iColorUtilsCompanion15 > 0 && zArr[i31]) {
                    iArr5[i40] = iColorUtilsCompanion15;
                    i40++;
                }
                int i43 = i40;
                for (int i44 = 0; i44 < i30; i44++) {
                    int i45 = iArrCopyOf[i44] + iColorUtilsCompanion15;
                    if (i45 > 0 && zArr[i29 + i44]) {
                        iArr5[i43] = i45;
                        i43++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i43);
                i30 = i43;
                iArr3 = iArrCopyOf2;
                i29 = i37;
            } else {
                i7 = iColorUtilsCompanion14;
                i8 = iMax;
                i9 = i12;
                i10 = iColorUtilsCompanion2;
                iArr = iArr2;
                int iColorUtilsCompanion16 = parsableNalUnitBitArray.ColorUtilsCompanion();
                int iColorUtilsCompanion17 = parsableNalUnitBitArray.ColorUtilsCompanion();
                int[] iArr6 = new int[iColorUtilsCompanion16];
                int i46 = 0;
                while (i46 < iColorUtilsCompanion16) {
                    iArr6[i46] = (i46 > 0 ? iArr6[i46 - 1] : 0) - (parsableNalUnitBitArray.ColorUtilsCompanion() + 1);
                    parsableNalUnitBitArray.IsEnabledMessage();
                    i46++;
                }
                int[] iArr7 = new int[iColorUtilsCompanion17];
                int i47 = 0;
                while (i47 < iColorUtilsCompanion17) {
                    iArr7[i47] = (i47 > 0 ? iArr7[i47 - 1] : 0) + parsableNalUnitBitArray.ColorUtilsCompanion() + 1;
                    parsableNalUnitBitArray.IsEnabledMessage();
                    i47++;
                }
                i30 = iColorUtilsCompanion17;
                iArrCopyOf = iArr7;
                iArr3 = iArr6;
                i29 = iColorUtilsCompanion16;
            }
            i28++;
            iColorUtilsCompanion14 = i7;
            iMax = i8;
            iArr2 = iArr;
            iColorUtilsCompanion2 = i10;
            i12 = i9;
        }
        int i48 = iMax;
        int i49 = i12;
        int i50 = iColorUtilsCompanion2;
        int[] iArr8 = iArr2;
        if (parsableNalUnitBitArray.FlutterError()) {
            int iColorUtilsCompanion18 = parsableNalUnitBitArray.ColorUtilsCompanion();
            for (int i51 = 0; i51 < iColorUtilsCompanion18; i51++) {
                parsableNalUnitBitArray.ColorUtilsCompanion(iColorUtilsCompanion11 + 5);
            }
        }
        parsableNalUnitBitArray.ColorUtilsCompanion(2);
        float f = 1.0f;
        if (parsableNalUnitBitArray.FlutterError()) {
            if (parsableNalUnitBitArray.FlutterError()) {
                int iColorUtils5 = parsableNalUnitBitArray.ColorUtils(8);
                if (iColorUtils5 == 255) {
                    int iColorUtils6 = parsableNalUnitBitArray.ColorUtils(16);
                    int iColorUtils7 = parsableNalUnitBitArray.ColorUtils(16);
                    if (iColorUtils6 != 0 && iColorUtils7 != 0) {
                        f = iColorUtils6 / iColorUtils7;
                    }
                } else {
                    float[] fArr = IsEnabledMessageCompanion;
                    if (iColorUtils5 < fArr.length) {
                        f = fArr[iColorUtils5];
                    } else {
                        StringBuilder sb = new StringBuilder("Unexpected aspect_ratio_idc value: ");
                        sb.append(iColorUtils5);
                        Log.ColorUtils("NalUnitUtil", sb.toString());
                    }
                }
            }
            if (parsableNalUnitBitArray.FlutterError()) {
                parsableNalUnitBitArray.IsEnabledMessage();
            }
            if (parsableNalUnitBitArray.FlutterError()) {
                parsableNalUnitBitArray.ColorUtilsCompanion(3);
                int i52 = parsableNalUnitBitArray.FlutterError() ? 1 : 2;
                if (parsableNalUnitBitArray.FlutterError()) {
                    int iColorUtils8 = parsableNalUnitBitArray.ColorUtils(8);
                    int iColorUtils9 = parsableNalUnitBitArray.ColorUtils(8);
                    parsableNalUnitBitArray.ColorUtilsCompanion(8);
                    i6 = i52;
                    iIsEnabledMessageCompanion = ColorInfo.IsEnabledMessageCompanion(iColorUtils8);
                    iIsEnabledMessage = ColorInfo.IsEnabledMessage(iColorUtils9);
                } else {
                    i6 = i52;
                    iIsEnabledMessageCompanion = -1;
                }
            } else {
                iIsEnabledMessageCompanion = -1;
                i6 = -1;
            }
            if (parsableNalUnitBitArray.FlutterError()) {
                parsableNalUnitBitArray.ColorUtilsCompanion();
                parsableNalUnitBitArray.ColorUtilsCompanion();
            }
            parsableNalUnitBitArray.IsEnabledMessage();
            if (parsableNalUnitBitArray.FlutterError()) {
                i19 *= 2;
            }
            i4 = i6;
            i5 = iIsEnabledMessage;
            iIsEnabledMessage = iIsEnabledMessageCompanion;
            i3 = i19;
        } else {
            i3 = i19;
            i4 = -1;
            i5 = -1;
        }
        return new H265SpsData(iColorUtils2, zFlutterError, iColorUtils3, i49, i50, iColorUtilsCompanion9, iColorUtilsCompanion10, iArr8, iColorUtils4, iColorUtilsCompanion, i18, i3, f, i48, iIsEnabledMessage, i4, i5);
    }

    public static PpsData IsEnabledMessageCompanion(byte[] bArr, int i) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, 4, i);
        int iColorUtilsCompanion = parsableNalUnitBitArray.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = parsableNalUnitBitArray.ColorUtilsCompanion();
        parsableNalUnitBitArray.IsEnabledMessage();
        return new PpsData(iColorUtilsCompanion, iColorUtilsCompanion2, parsableNalUnitBitArray.FlutterError());
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.container.NalUnitUtil.SpsData ColorUtils(byte[] r30, int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.container.NalUnitUtil.ColorUtils(byte[], int, int):androidx.media3.container.NalUnitUtil$SpsData");
    }

    private static void ColorUtilsCompanion(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int iColorUtilsCompanion = parsableNalUnitBitArray.ColorUtilsCompanion();
        parsableNalUnitBitArray.ColorUtilsCompanion(8);
        for (int i = 0; i < iColorUtilsCompanion + 1; i++) {
            parsableNalUnitBitArray.ColorUtilsCompanion();
            parsableNalUnitBitArray.ColorUtilsCompanion();
            parsableNalUnitBitArray.IsEnabledMessage();
        }
        parsableNalUnitBitArray.ColorUtilsCompanion(20);
    }
}
