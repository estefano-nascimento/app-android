package androidx.media3.extractor.ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
final class TsDurationReader {
    boolean ColorUtils;
    boolean FlutterError;
    boolean IsEnabledMessage;
    final int ToggleMessageCompanion;
    final TimestampAdjuster WakelockPlusApiCompanion = new TimestampAdjuster(0);
    long IsEnabledMessageCompanion = C.TIME_UNSET;
    long Messages_gKt = C.TIME_UNSET;
    long ColorUtilsCompanion = C.TIME_UNSET;
    final ParsableByteArray WakelockPlusApi = new ParsableByteArray();

    TsDurationReader(int i) {
        this.ToggleMessageCompanion = i;
    }

    final int IsEnabledMessage(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = this.WakelockPlusApi;
        byte[] bArr = Util.ColorUtilsCompanion;
        int length = bArr.length;
        parsableByteArray.IsEnabledMessage = bArr;
        parsableByteArray.ColorUtilsCompanion = length;
        parsableByteArray.ColorUtils = 0;
        this.ColorUtils = true;
        extractorInput.IsEnabledMessageCompanion();
        return 0;
    }
}
