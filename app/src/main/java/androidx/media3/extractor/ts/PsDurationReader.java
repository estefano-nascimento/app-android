package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
final class PsDurationReader {
    boolean FlutterError;
    boolean IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    final TimestampAdjuster Messages_gKt = new TimestampAdjuster(0);
    long ColorUtils = C.TIME_UNSET;
    long WakelockPlusApi = C.TIME_UNSET;
    long ColorUtilsCompanion = C.TIME_UNSET;
    final ParsableByteArray WakelockPlusApiCompanion = new ParsableByteArray();

    PsDurationReader() {
    }

    final int FlutterError(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = this.WakelockPlusApiCompanion;
        byte[] bArr = Util.ColorUtilsCompanion;
        int length = bArr.length;
        parsableByteArray.IsEnabledMessage = bArr;
        parsableByteArray.ColorUtilsCompanion = length;
        parsableByteArray.ColorUtils = 0;
        this.FlutterError = true;
        extractorInput.IsEnabledMessageCompanion();
        return 0;
    }

    static int FlutterError(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long FlutterError(ParsableByteArray parsableByteArray) {
        int i = parsableByteArray.ColorUtils;
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        parsableByteArray.IsEnabledMessageCompanion(bArr, 0, 9);
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = i;
        byte b = bArr[0];
        if ((b & 196) == 68) {
            byte b2 = bArr[2];
            if ((b2 & 4) == 4) {
                byte b3 = bArr[4];
                if ((b3 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = b;
                    long j2 = b2;
                    return ((j2 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
                }
            }
        }
        return C.TIME_UNSET;
    }
}
