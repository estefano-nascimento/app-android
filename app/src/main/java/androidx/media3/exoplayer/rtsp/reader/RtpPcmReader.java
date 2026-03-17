package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtpPacket;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class RtpPcmReader implements RtpPayloadReader {
    private final RtpPayloadFormat FlutterError;
    private TrackOutput IsEnabledMessage;
    private long ColorUtils = C.TIME_UNSET;
    private long ColorUtilsCompanion = 0;
    private int IsEnabledMessageCompanion = -1;

    public RtpPcmReader(RtpPayloadFormat rtpPayloadFormat) {
        this.FlutterError = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 1);
        this.IsEnabledMessage = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.FlutterError.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        int iIsEnabledMessage;
        Assertions.FlutterError(this.IsEnabledMessage);
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 != -1 && i != (iIsEnabledMessage = RtpPacket.IsEnabledMessage(i2))) {
            Util.IsEnabledMessage("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iIsEnabledMessage), Integer.valueOf(i));
        }
        long jColorUtilsCompanion = RtpReaderUtils.ColorUtilsCompanion(this.ColorUtilsCompanion, j, this.ColorUtils, this.FlutterError.FlutterError);
        int i3 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        this.IsEnabledMessage.FlutterError(parsableByteArray, i3);
        this.IsEnabledMessage.ColorUtilsCompanion(jColorUtilsCompanion, 1, i3, 0, null);
        this.IsEnabledMessageCompanion = i;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.ColorUtils = j;
        this.ColorUtilsCompanion = j2;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        this.ColorUtils = j;
    }
}
