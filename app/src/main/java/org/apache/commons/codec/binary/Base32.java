package org.apache.commons.codec.binary;

import com.google.common.base.Ascii;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: loaded from: classes5.dex */
public class Base32 extends BaseNCodec {
    private final int Messages_gKt;
    private final byte[] WakelockPlusApi;
    private final int WakelockPlusApiCodec;
    private final byte[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final byte[] WakelockPlusApiCompanioncodec2;
    private static final byte[] IsEnabledMessageCompanion = {Ascii.CR, 10};
    private static final byte[] ColorUtils = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM};
    private static final byte[] ToggleMessage = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 50, 51, 52, 53, 54, 55};
    private static final byte[] WakelockPlusApiCompanion = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32};
    private static final byte[] ToggleMessageCompanion = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86};

    public Base32() {
        this((byte) 0);
    }

    private Base32(byte b) {
        this(false);
    }

    private Base32(boolean z) {
        super(5, 8, 0, 0, kotlin.io.encoding.Base64.padSymbol);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = ToggleMessage;
        byte[] bArr = ColorUtils;
        this.WakelockPlusApi = bArr;
        this.WakelockPlusApiCodec = 8;
        this.WakelockPlusApiCompanioncodec2 = null;
        this.Messages_gKt = 8 - 1;
        if (61 < bArr.length && bArr[61] != -1) {
            throw new IllegalArgumentException("pad must not be in alphabet or whitespace");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0096  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // org.apache.commons.codec.binary.BaseNCodec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void ColorUtilsCompanion(byte[] r17, int r18, int r19, org.apache.commons.codec.binary.BaseNCodec.Context r20) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.binary.Base32.ColorUtilsCompanion(byte[], int, int, org.apache.commons.codec.binary.BaseNCodec$Context):void");
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        if (context.ColorUtils) {
            return;
        }
        if (i2 >= 0) {
            int i3 = 0;
            while (i3 < i2) {
                byte[] bArrColorUtilsCompanion = ColorUtilsCompanion(this.WakelockPlusApiCodec, context);
                context.WakelockPlusApiCompanion = (context.WakelockPlusApiCompanion + 1) % 5;
                int i4 = bArr[i];
                if (i4 < 0) {
                    i4 += 256;
                }
                context.ColorUtilsCompanion = (context.ColorUtilsCompanion << 8) + ((long) i4);
                if (context.WakelockPlusApiCompanion == 0) {
                    int i5 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i5 + 1;
                    bArrColorUtilsCompanion[i5] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 35)) & 31];
                    int i6 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i6 + 1;
                    bArrColorUtilsCompanion[i6] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 30)) & 31];
                    int i7 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i7 + 1;
                    bArrColorUtilsCompanion[i7] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 25)) & 31];
                    int i8 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i8 + 1;
                    bArrColorUtilsCompanion[i8] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 20)) & 31];
                    int i9 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i9 + 1;
                    bArrColorUtilsCompanion[i9] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 15)) & 31];
                    int i10 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i10 + 1;
                    bArrColorUtilsCompanion[i10] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 10)) & 31];
                    int i11 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i11 + 1;
                    bArrColorUtilsCompanion[i11] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 5)) & 31];
                    int i12 = context.WakelockPlusApi;
                    context.WakelockPlusApi = i12 + 1;
                    bArrColorUtilsCompanion[i12] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) context.ColorUtilsCompanion) & 31];
                    context.IsEnabledMessageCompanion += 8;
                    if (this.IsEnabledMessage > 0 && this.IsEnabledMessage <= context.IsEnabledMessageCompanion) {
                        System.arraycopy(this.WakelockPlusApiCompanioncodec2, 0, bArrColorUtilsCompanion, context.WakelockPlusApi, this.WakelockPlusApiCompanioncodec2.length);
                        context.WakelockPlusApi += this.WakelockPlusApiCompanioncodec2.length;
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
        byte[] bArrColorUtilsCompanion2 = ColorUtilsCompanion(this.WakelockPlusApiCodec, context);
        int i13 = context.WakelockPlusApi;
        int i14 = context.WakelockPlusApiCompanion;
        if (i14 != 0) {
            if (i14 == 1) {
                int i15 = context.WakelockPlusApi;
                context.WakelockPlusApi = i15 + 1;
                bArrColorUtilsCompanion2[i15] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 3)) & 31];
                int i16 = context.WakelockPlusApi;
                context.WakelockPlusApi = i16 + 1;
                bArrColorUtilsCompanion2[i16] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion << 2)) & 31];
                int i17 = context.WakelockPlusApi;
                context.WakelockPlusApi = i17 + 1;
                bArrColorUtilsCompanion2[i17] = this.ColorUtilsCompanion;
                int i18 = context.WakelockPlusApi;
                context.WakelockPlusApi = i18 + 1;
                bArrColorUtilsCompanion2[i18] = this.ColorUtilsCompanion;
                int i19 = context.WakelockPlusApi;
                context.WakelockPlusApi = i19 + 1;
                bArrColorUtilsCompanion2[i19] = this.ColorUtilsCompanion;
                int i20 = context.WakelockPlusApi;
                context.WakelockPlusApi = i20 + 1;
                bArrColorUtilsCompanion2[i20] = this.ColorUtilsCompanion;
                int i21 = context.WakelockPlusApi;
                context.WakelockPlusApi = i21 + 1;
                bArrColorUtilsCompanion2[i21] = this.ColorUtilsCompanion;
                int i22 = context.WakelockPlusApi;
                context.WakelockPlusApi = i22 + 1;
                bArrColorUtilsCompanion2[i22] = this.ColorUtilsCompanion;
            } else if (i14 == 2) {
                int i23 = context.WakelockPlusApi;
                context.WakelockPlusApi = i23 + 1;
                bArrColorUtilsCompanion2[i23] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 11)) & 31];
                int i24 = context.WakelockPlusApi;
                context.WakelockPlusApi = i24 + 1;
                bArrColorUtilsCompanion2[i24] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 6)) & 31];
                int i25 = context.WakelockPlusApi;
                context.WakelockPlusApi = i25 + 1;
                bArrColorUtilsCompanion2[i25] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 1)) & 31];
                int i26 = context.WakelockPlusApi;
                context.WakelockPlusApi = i26 + 1;
                bArrColorUtilsCompanion2[i26] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion << 4)) & 31];
                int i27 = context.WakelockPlusApi;
                context.WakelockPlusApi = i27 + 1;
                bArrColorUtilsCompanion2[i27] = this.ColorUtilsCompanion;
                int i28 = context.WakelockPlusApi;
                context.WakelockPlusApi = i28 + 1;
                bArrColorUtilsCompanion2[i28] = this.ColorUtilsCompanion;
                int i29 = context.WakelockPlusApi;
                context.WakelockPlusApi = i29 + 1;
                bArrColorUtilsCompanion2[i29] = this.ColorUtilsCompanion;
                int i30 = context.WakelockPlusApi;
                context.WakelockPlusApi = i30 + 1;
                bArrColorUtilsCompanion2[i30] = this.ColorUtilsCompanion;
            } else if (i14 == 3) {
                int i31 = context.WakelockPlusApi;
                context.WakelockPlusApi = i31 + 1;
                bArrColorUtilsCompanion2[i31] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 19)) & 31];
                int i32 = context.WakelockPlusApi;
                context.WakelockPlusApi = i32 + 1;
                bArrColorUtilsCompanion2[i32] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 14)) & 31];
                int i33 = context.WakelockPlusApi;
                context.WakelockPlusApi = i33 + 1;
                bArrColorUtilsCompanion2[i33] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 9)) & 31];
                int i34 = context.WakelockPlusApi;
                context.WakelockPlusApi = i34 + 1;
                bArrColorUtilsCompanion2[i34] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 4)) & 31];
                int i35 = context.WakelockPlusApi;
                context.WakelockPlusApi = i35 + 1;
                bArrColorUtilsCompanion2[i35] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion << 1)) & 31];
                int i36 = context.WakelockPlusApi;
                context.WakelockPlusApi = i36 + 1;
                bArrColorUtilsCompanion2[i36] = this.ColorUtilsCompanion;
                int i37 = context.WakelockPlusApi;
                context.WakelockPlusApi = i37 + 1;
                bArrColorUtilsCompanion2[i37] = this.ColorUtilsCompanion;
                int i38 = context.WakelockPlusApi;
                context.WakelockPlusApi = i38 + 1;
                bArrColorUtilsCompanion2[i38] = this.ColorUtilsCompanion;
            } else if (i14 == 4) {
                int i39 = context.WakelockPlusApi;
                context.WakelockPlusApi = i39 + 1;
                bArrColorUtilsCompanion2[i39] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 27)) & 31];
                int i40 = context.WakelockPlusApi;
                context.WakelockPlusApi = i40 + 1;
                bArrColorUtilsCompanion2[i40] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 22)) & 31];
                int i41 = context.WakelockPlusApi;
                context.WakelockPlusApi = i41 + 1;
                bArrColorUtilsCompanion2[i41] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 17)) & 31];
                int i42 = context.WakelockPlusApi;
                context.WakelockPlusApi = i42 + 1;
                bArrColorUtilsCompanion2[i42] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 12)) & 31];
                int i43 = context.WakelockPlusApi;
                context.WakelockPlusApi = i43 + 1;
                bArrColorUtilsCompanion2[i43] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 7)) & 31];
                int i44 = context.WakelockPlusApi;
                context.WakelockPlusApi = i44 + 1;
                bArrColorUtilsCompanion2[i44] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion >> 2)) & 31];
                int i45 = context.WakelockPlusApi;
                context.WakelockPlusApi = i45 + 1;
                bArrColorUtilsCompanion2[i45] = this.WakelockPlusApiCompanionExternalSyntheticLambda1[((int) (context.ColorUtilsCompanion << 3)) & 31];
                int i46 = context.WakelockPlusApi;
                context.WakelockPlusApi = i46 + 1;
                bArrColorUtilsCompanion2[i46] = this.ColorUtilsCompanion;
            } else {
                StringBuilder sb = new StringBuilder("Impossible modulus ");
                sb.append(context.WakelockPlusApiCompanion);
                throw new IllegalStateException(sb.toString());
            }
        }
        context.IsEnabledMessageCompanion += context.WakelockPlusApi - i13;
        if (this.IsEnabledMessage <= 0 || context.IsEnabledMessageCompanion <= 0) {
            return;
        }
        System.arraycopy(this.WakelockPlusApiCompanioncodec2, 0, bArrColorUtilsCompanion2, context.WakelockPlusApi, this.WakelockPlusApiCompanioncodec2.length);
        context.WakelockPlusApi += this.WakelockPlusApiCompanioncodec2.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public final boolean ColorUtilsCompanion(byte b) {
        if (b >= 0) {
            byte[] bArr = this.WakelockPlusApi;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
        }
        return false;
    }
}
