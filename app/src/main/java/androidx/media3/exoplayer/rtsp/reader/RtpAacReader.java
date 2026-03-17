package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes6.dex */
final class RtpAacReader implements RtpPayloadReader {
    private final int ColorUtils;
    private final int ColorUtilsCompanion;
    private final int FlutterError;
    private long IsEnabledMessage;
    private final ParsableBitArray IsEnabledMessageCompanion = new ParsableBitArray();
    private final int Messages_gKt;
    private TrackOutput ToggleMessageCompanion;
    private long WakelockPlusApi;
    private final RtpPayloadFormat WakelockPlusApiCompanion;

    public RtpAacReader(RtpPayloadFormat rtpPayloadFormat) {
        this.WakelockPlusApiCompanion = rtpPayloadFormat;
        this.Messages_gKt = rtpPayloadFormat.FlutterError;
        String str = (String) Assertions.FlutterError(rtpPayloadFormat.IsEnabledMessageCompanion.get("mode"));
        if (Ascii.equalsIgnoreCase(str, "AAC-hbr")) {
            this.FlutterError = 13;
            this.ColorUtils = 3;
        } else {
            if (!Ascii.equalsIgnoreCase(str, "AAC-lbr")) {
                throw new UnsupportedOperationException("AAC mode not supported");
            }
            this.FlutterError = 6;
            this.ColorUtils = 2;
        }
        this.ColorUtilsCompanion = this.ColorUtils + this.FlutterError;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 1);
        this.ToggleMessageCompanion = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.WakelockPlusApiCompanion.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        Assertions.FlutterError(this.ToggleMessageCompanion);
        short sWakelockPlusApiCompanionExternalSyntheticLambda1 = parsableByteArray.WakelockPlusApiCompanionExternalSyntheticLambda1();
        int i2 = sWakelockPlusApiCompanionExternalSyntheticLambda1 / this.ColorUtilsCompanion;
        long jColorUtilsCompanion = RtpReaderUtils.ColorUtilsCompanion(this.WakelockPlusApi, j, this.IsEnabledMessage, this.Messages_gKt);
        this.IsEnabledMessageCompanion.FlutterError(parsableByteArray);
        if (i2 == 1) {
            int iIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError);
            this.IsEnabledMessageCompanion.ColorUtils(this.ColorUtils);
            this.ToggleMessageCompanion.FlutterError(parsableByteArray, parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils);
            if (z) {
                this.ToggleMessageCompanion.ColorUtilsCompanion(jColorUtilsCompanion, 1, iIsEnabledMessage, 0, null);
                return;
            }
            return;
        }
        parsableByteArray.IsEnabledMessageCompanion((sWakelockPlusApiCompanionExternalSyntheticLambda1 + 7) / 8);
        for (int i3 = 0; i3 < i2; i3++) {
            int iIsEnabledMessage2 = this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError);
            this.IsEnabledMessageCompanion.ColorUtils(this.ColorUtils);
            this.ToggleMessageCompanion.FlutterError(parsableByteArray, iIsEnabledMessage2);
            this.ToggleMessageCompanion.ColorUtilsCompanion(jColorUtilsCompanion, 1, iIsEnabledMessage2, 0, null);
            jColorUtilsCompanion += Util.ColorUtils(i2, 1000000L, this.Messages_gKt);
        }
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.IsEnabledMessage = j;
        this.WakelockPlusApi = j2;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        this.IsEnabledMessage = j;
    }
}
