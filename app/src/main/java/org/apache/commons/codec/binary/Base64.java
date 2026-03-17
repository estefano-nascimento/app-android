package org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: loaded from: classes11.dex */
public class Base64 extends BaseNCodec {
    private final byte[] ArtificialStackFrames;
    private final int Messages_gKt;
    private final int ToggleMessageCompanion;
    private final byte[] WakelockPlusApi;
    private final byte[] WakelockPlusApiCompanioncodec2;
    static final byte[] IsEnabledMessageCompanion = {Ascii.CR, 10};
    private static final byte[] WakelockPlusApiCompanion = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] ToggleMessage = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] ColorUtils = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, kotlin.io.encoding.Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, 63, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    public Base64() {
        this((byte) 0);
    }

    private Base64(byte b) {
        this(0, IsEnabledMessageCompanion);
    }

    private Base64(int i, byte[] bArr) {
        this(0, bArr, false);
    }

    private Base64(int i, byte[] bArr, boolean z) {
        super(i, bArr == null ? 0 : bArr.length);
        this.WakelockPlusApi = ColorUtils;
        if (bArr == null) {
            this.ToggleMessageCompanion = 4;
            this.ArtificialStackFrames = null;
        } else {
            if (IsEnabledMessage(bArr)) {
                String strFlutterError = StringUtils.FlutterError(bArr);
                StringBuilder sb = new StringBuilder("lineSeparator must not contain base64 characters: [");
                sb.append(strFlutterError);
                sb.append("]");
                throw new IllegalArgumentException(sb.toString());
            }
            if (i > 0) {
                this.ToggleMessageCompanion = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.ArtificialStackFrames = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.ToggleMessageCompanion = 4;
                this.ArtificialStackFrames = null;
            }
        }
        this.Messages_gKt = this.ToggleMessageCompanion - 1;
        this.WakelockPlusApiCompanioncodec2 = z ? ToggleMessage : WakelockPlusApiCompanion;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        if (context.ColorUtils) {
            return;
        }
        if (i2 >= 0) {
            int i3 = 0;
            while (i3 < i2) {
                byte[] bArrColorUtilsCompanion = ColorUtilsCompanion(this.ToggleMessageCompanion, context);
                context.WakelockPlusApiCompanion = (context.WakelockPlusApiCompanion + 1) % 3;
                int i4 = bArr[i];
                if (i4 < 0) {
                    i4 += 256;
                }
                context.FlutterError = (context.FlutterError << 8) + i4;
                if (context.WakelockPlusApiCompanion == 0) {
                    int i5 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i5 + 1;
                    bArrColorUtilsCompanion[i5] = this.WakelockPlusApiCompanioncodec2[(context.FlutterError >> 18) & 63];
                    int i6 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i6 + 1;
                    bArrColorUtilsCompanion[i6] = this.WakelockPlusApiCompanioncodec2[(context.FlutterError >> 12) & 63];
                    int i7 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i7 + 1;
                    bArrColorUtilsCompanion[i7] = this.WakelockPlusApiCompanioncodec2[(context.FlutterError >> 6) & 63];
                    int i8 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i8 + 1;
                    bArrColorUtilsCompanion[i8] = this.WakelockPlusApiCompanioncodec2[context.FlutterError & 63];
                    context.IsEnabledMessageCompanion += 4;
                    if (this.IsEnabledMessage > 0 && this.IsEnabledMessage <= context.IsEnabledMessageCompanion) {
                        System.arraycopy(this.ArtificialStackFrames, 0, bArrColorUtilsCompanion, context.WakelockPlusApi, this.ArtificialStackFrames.length);
                        context.WakelockPlusApi += this.ArtificialStackFrames.length;
                        context.IsEnabledMessageCompanion = 0;
                    }
                }
                i3++;
                i++;
            }
            return;
        }
        context.ColorUtils = true;
        if (context.WakelockPlusApiCompanion == 0 && this.IsEnabledMessage == 0) {
            return;
        }
        byte[] bArrColorUtilsCompanion2 = ColorUtilsCompanion(this.ToggleMessageCompanion, context);
        int i9 = context.WakelockPlusApi;
        int i10 = context.WakelockPlusApiCompanion;
        if (i10 != 0) {
            if (i10 == 1) {
                int i11 = context.WakelockPlusApi;
                context.WakelockPlusApi = i11 + 1;
                bArrColorUtilsCompanion2[i11] = this.WakelockPlusApiCompanioncodec2[(context.FlutterError >> 2) & 63];
                int i12 = context.WakelockPlusApi;
                context.WakelockPlusApi = i12 + 1;
                bArrColorUtilsCompanion2[i12] = this.WakelockPlusApiCompanioncodec2[(context.FlutterError << 4) & 63];
                if (this.WakelockPlusApiCompanioncodec2 == WakelockPlusApiCompanion) {
                    int i13 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i13 + 1;
                    bArrColorUtilsCompanion2[i13] = this.ColorUtilsCompanion;
                    int i14 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i14 + 1;
                    bArrColorUtilsCompanion2[i14] = this.ColorUtilsCompanion;
                }
            } else if (i10 == 2) {
                int i15 = context.WakelockPlusApi;
                context.WakelockPlusApi = i15 + 1;
                bArrColorUtilsCompanion2[i15] = this.WakelockPlusApiCompanioncodec2[(context.FlutterError >> 10) & 63];
                int i16 = context.WakelockPlusApi;
                context.WakelockPlusApi = i16 + 1;
                bArrColorUtilsCompanion2[i16] = this.WakelockPlusApiCompanioncodec2[(context.FlutterError >> 4) & 63];
                int i17 = context.WakelockPlusApi;
                context.WakelockPlusApi = i17 + 1;
                bArrColorUtilsCompanion2[i17] = this.WakelockPlusApiCompanioncodec2[(context.FlutterError << 2) & 63];
                if (this.WakelockPlusApiCompanioncodec2 == WakelockPlusApiCompanion) {
                    int i18 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i18 + 1;
                    bArrColorUtilsCompanion2[i18] = this.ColorUtilsCompanion;
                }
            } else {
                StringBuilder sb = new StringBuilder("Impossible modulus ");
                sb.append(context.WakelockPlusApiCompanion);
                throw new IllegalStateException(sb.toString());
            }
        }
        context.IsEnabledMessageCompanion += context.WakelockPlusApi - i9;
        if (this.IsEnabledMessage <= 0 || context.IsEnabledMessageCompanion <= 0) {
            return;
        }
        System.arraycopy(this.ArtificialStackFrames, 0, bArrColorUtilsCompanion2, context.WakelockPlusApi, this.ArtificialStackFrames.length);
        context.WakelockPlusApi += this.ArtificialStackFrames.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    final void ColorUtilsCompanion(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        byte b;
        if (context.ColorUtils) {
            return;
        }
        if (i2 < 0) {
            context.ColorUtils = true;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            byte[] bArrColorUtilsCompanion = ColorUtilsCompanion(this.Messages_gKt, context);
            byte b2 = bArr[i];
            if (b2 == this.ColorUtilsCompanion) {
                context.ColorUtils = true;
                break;
            }
            if (b2 >= 0) {
                byte[] bArr2 = ColorUtils;
                if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                    context.WakelockPlusApiCompanion = (context.WakelockPlusApiCompanion + 1) % 4;
                    context.FlutterError = (context.FlutterError << 6) + b;
                    if (context.WakelockPlusApiCompanion == 0) {
                        int i4 = context.WakelockPlusApi;
                        context.WakelockPlusApi = i4 + 1;
                        bArrColorUtilsCompanion[i4] = (byte) ((context.FlutterError >> 16) & 255);
                        int i5 = context.WakelockPlusApi;
                        context.WakelockPlusApi = i5 + 1;
                        bArrColorUtilsCompanion[i5] = (byte) ((context.FlutterError >> 8) & 255);
                        int i6 = context.WakelockPlusApi;
                        context.WakelockPlusApi = i6 + 1;
                        bArrColorUtilsCompanion[i6] = (byte) (context.FlutterError & 255);
                    }
                }
            }
            i3++;
            i++;
        }
        if (!context.ColorUtils || context.WakelockPlusApiCompanion == 0) {
            return;
        }
        byte[] bArrColorUtilsCompanion2 = ColorUtilsCompanion(this.Messages_gKt, context);
        int i7 = context.WakelockPlusApiCompanion;
        if (i7 != 1) {
            if (i7 == 2) {
                context.FlutterError >>= 4;
                int i8 = context.WakelockPlusApi;
                context.WakelockPlusApi = i8 + 1;
                bArrColorUtilsCompanion2[i8] = (byte) (context.FlutterError & 255);
                return;
            }
            if (i7 == 3) {
                context.FlutterError >>= 2;
                int i9 = context.WakelockPlusApi;
                context.WakelockPlusApi = i9 + 1;
                bArrColorUtilsCompanion2[i9] = (byte) ((context.FlutterError >> 8) & 255);
                int i10 = context.WakelockPlusApi;
                context.WakelockPlusApi = i10 + 1;
                bArrColorUtilsCompanion2[i10] = (byte) (context.FlutterError & 255);
                return;
            }
            StringBuilder sb = new StringBuilder("Impossible modulus ");
            sb.append(context.WakelockPlusApiCompanion);
            throw new IllegalStateException(sb.toString());
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    protected final boolean ColorUtilsCompanion(byte b) {
        if (b >= 0) {
            byte[] bArr = this.WakelockPlusApi;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
        }
        return false;
    }

    public static byte[] IsEnabledMessageCompanion(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Base64 base64 = new Base64(0, IsEnabledMessageCompanion, false);
        long jColorUtilsCompanion = base64.ColorUtilsCompanion(bArr);
        if (jColorUtilsCompanion > 2147483647L) {
            StringBuilder sb = new StringBuilder("Input array too big, the output array would be bigger (");
            sb.append(jColorUtilsCompanion);
            sb.append(") than the specified maximum size of ");
            sb.append(Integer.MAX_VALUE);
            throw new IllegalArgumentException(sb.toString());
        }
        return base64.ColorUtils(bArr);
    }
}
