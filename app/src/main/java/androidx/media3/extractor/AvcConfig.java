package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.NalUnitUtil;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class AvcConfig {
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final String IsEnabledMessageCompanion;
    public final int Messages_gKt;
    public final int ToggleMessage;
    public final int ToggleMessageCompanion;
    public final int WakelockPlusApi;
    public final List<byte[]> WakelockPlusApiCompanion;
    public final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final float WakelockPlusApiCompanioncodec2;

    public static AvcConfig ColorUtilsCompanion(ParsableByteArray parsableByteArray) throws ParserException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        String strColorUtils;
        int i8;
        try {
            parsableByteArray.IsEnabledMessageCompanion(4);
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i9 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i9 + 1;
            int i10 = (bArr[i9] & 3) + 1;
            if (i10 == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i11 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i11 + 1;
            int i12 = bArr2[i11] & Ascii.US;
            for (int i13 = 0; i13 < i12; i13++) {
                int i_CREATION = parsableByteArray._CREATION();
                int i14 = parsableByteArray.ColorUtils;
                parsableByteArray.IsEnabledMessageCompanion(i_CREATION);
                arrayList.add(CodecSpecificDataUtil.ColorUtils(parsableByteArray.IsEnabledMessage, i14, i_CREATION));
            }
            byte[] bArr3 = parsableByteArray.IsEnabledMessage;
            int i15 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i15 + 1;
            int i16 = bArr3[i15] & 255;
            for (int i17 = 0; i17 < i16; i17++) {
                int i_CREATION2 = parsableByteArray._CREATION();
                int i18 = parsableByteArray.ColorUtils;
                parsableByteArray.IsEnabledMessageCompanion(i_CREATION2);
                arrayList.add(CodecSpecificDataUtil.ColorUtils(parsableByteArray.IsEnabledMessage, i18, i_CREATION2));
            }
            if (i12 > 0) {
                NalUnitUtil.SpsData spsDataColorUtils = NalUnitUtil.ColorUtils((byte[]) arrayList.get(0), i10, ((byte[]) arrayList.get(0)).length);
                int i19 = spsDataColorUtils._CREATION;
                int i20 = spsDataColorUtils.WakelockPlusApi;
                int i21 = spsDataColorUtils.ColorUtilsCompanion;
                int i22 = spsDataColorUtils.IsEnabledMessageCompanion;
                int i23 = spsDataColorUtils.FlutterError;
                int i24 = spsDataColorUtils.IsEnabledMessage;
                int i25 = spsDataColorUtils.ColorUtils;
                int i26 = spsDataColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda0;
                float f2 = spsDataColorUtils.ICustomTabsCallbackDefault;
                strColorUtils = CodecSpecificDataUtil.ColorUtils(spsDataColorUtils.CoroutineDebuggingKt, spsDataColorUtils.Messages_gKt, spsDataColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1);
                i7 = i25;
                i8 = i26;
                f = f2;
                i4 = i22 + 8;
                i5 = i23;
                i6 = i24;
                i = i19;
                i2 = i20;
                i3 = i21 + 8;
            } else {
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                f = 1.0f;
                strColorUtils = null;
                i8 = 16;
            }
            return new AvcConfig(arrayList, i10, i, i2, i3, i4, i5, i6, i7, i8, f, strColorUtils);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.ColorUtils("Error parsing AVC config", e);
        }
    }

    private AvcConfig(List<byte[]> list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, String str) {
        this.WakelockPlusApiCompanion = list;
        this.Messages_gKt = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
        this.WakelockPlusApi = i3;
        this.FlutterError = i4;
        this.ColorUtilsCompanion = i5;
        this.IsEnabledMessage = i6;
        this.ColorUtils = i7;
        this.ToggleMessageCompanion = i8;
        this.ToggleMessage = i9;
        this.WakelockPlusApiCompanioncodec2 = f;
        this.IsEnabledMessageCompanion = str;
    }
}
