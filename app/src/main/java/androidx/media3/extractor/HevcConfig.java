package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.NalUnitUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class HevcConfig {
    public final int ArtificialStackFrames;
    public final String ColorUtils;
    public final int ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final List<byte[]> Messages_gKt;
    public final int ToggleMessage;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public final int WakelockPlusApiCompanion;
    public final float WakelockPlusApiCompanioncodec2;

    public static HevcConfig FlutterError(ParsableByteArray parsableByteArray) throws ParserException {
        int i;
        int i2;
        try {
            parsableByteArray.IsEnabledMessageCompanion(21);
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i3 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i3 + 1;
            byte b = bArr[i3];
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i4 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i4 + 1;
            int i5 = bArr2[i4] & 255;
            int i6 = parsableByteArray.ColorUtils;
            int i7 = 0;
            for (int i8 = 0; i8 < i5; i8++) {
                parsableByteArray.IsEnabledMessageCompanion(1);
                int i_CREATION = parsableByteArray._CREATION();
                for (int i9 = 0; i9 < i_CREATION; i9++) {
                    int i_CREATION2 = parsableByteArray._CREATION();
                    i7 += i_CREATION2 + 4;
                    parsableByteArray.IsEnabledMessageCompanion(i_CREATION2);
                }
            }
            Assertions.ColorUtilsCompanion(i6 >= 0 && i6 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i6;
            byte[] bArr3 = new byte[i7];
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            float f = 1.0f;
            String strIsEnabledMessage = null;
            int i18 = 0;
            for (int i19 = 0; i19 < i5; i19++) {
                byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                int i20 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i20 + 1;
                int i21 = bArr4[i20] & 63;
                int i_CREATION3 = parsableByteArray._CREATION();
                int i22 = 0;
                while (i22 < i_CREATION3) {
                    int i_CREATION4 = parsableByteArray._CREATION();
                    int i23 = i5;
                    System.arraycopy(NalUnitUtil.ColorUtils, 0, bArr3, i18, NalUnitUtil.ColorUtils.length);
                    int length = i18 + NalUnitUtil.ColorUtils.length;
                    System.arraycopy(parsableByteArray.IsEnabledMessage, parsableByteArray.ColorUtils, bArr3, length, i_CREATION4);
                    if (i21 == 33 && i22 == 0) {
                        NalUnitUtil.H265SpsData h265SpsDataColorUtilsCompanion = NalUnitUtil.ColorUtilsCompanion(bArr3, length, length + i_CREATION4);
                        int i24 = h265SpsDataColorUtilsCompanion.CoroutineDebuggingKt;
                        i11 = h265SpsDataColorUtilsCompanion.WakelockPlusApiCodec;
                        i12 = h265SpsDataColorUtilsCompanion.ColorUtils + 8;
                        i13 = h265SpsDataColorUtilsCompanion.IsEnabledMessage + 8;
                        int i25 = h265SpsDataColorUtilsCompanion.FlutterError;
                        int i26 = h265SpsDataColorUtilsCompanion.ColorUtilsCompanion;
                        int i27 = h265SpsDataColorUtilsCompanion.ToggleMessage;
                        float f2 = h265SpsDataColorUtilsCompanion.ArtificialStackFrames;
                        int i28 = h265SpsDataColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        i = i21;
                        i2 = i_CREATION3;
                        i10 = i24;
                        strIsEnabledMessage = CodecSpecificDataUtil.IsEnabledMessage(h265SpsDataColorUtilsCompanion.WakelockPlusApiCompanioncodec2, h265SpsDataColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0, h265SpsDataColorUtilsCompanion.WakelockPlusApi, h265SpsDataColorUtilsCompanion.WakelockPlusApiCompanion, h265SpsDataColorUtilsCompanion.ToggleMessageCompanion, h265SpsDataColorUtilsCompanion.Messages_gKt);
                        i15 = i26;
                        i14 = i25;
                        i17 = i28;
                        f = f2;
                        i16 = i27;
                    } else {
                        i = i21;
                        i2 = i_CREATION3;
                    }
                    i18 = length + i_CREATION4;
                    parsableByteArray.IsEnabledMessageCompanion(i_CREATION4);
                    i22++;
                    i5 = i23;
                    i21 = i;
                    i_CREATION3 = i2;
                }
            }
            return new HevcConfig(i7 == 0 ? Collections.emptyList() : Collections.singletonList(bArr3), (b & 3) + 1, i10, i11, i12, i13, i14, i15, i16, f, i17, strIsEnabledMessage);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.ColorUtils("Error parsing HEVC config", e);
        }
    }

    private HevcConfig(List<byte[]> list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, int i9, String str) {
        this.Messages_gKt = list;
        this.WakelockPlusApiCompanion = i;
        this.ArtificialStackFrames = i2;
        this.ToggleMessageCompanion = i3;
        this.ColorUtilsCompanion = i4;
        this.FlutterError = i5;
        this.IsEnabledMessage = i6;
        this.IsEnabledMessageCompanion = i7;
        this.ToggleMessage = i8;
        this.WakelockPlusApiCompanioncodec2 = f;
        this.WakelockPlusApi = i9;
        this.ColorUtils = str;
    }
}
