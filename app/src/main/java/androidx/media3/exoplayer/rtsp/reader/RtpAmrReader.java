package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtpPacket;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;

/* JADX INFO: loaded from: classes6.dex */
final class RtpAmrReader implements RtpPayloadReader {
    private static final int[] ColorUtils = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] IsEnabledMessage = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private final boolean ColorUtilsCompanion;
    private final RtpPayloadFormat IsEnabledMessageCompanion;
    private TrackOutput Messages_gKt;
    private final int ToggleMessage;
    private long FlutterError = C.TIME_UNSET;
    private int WakelockPlusApi = -1;
    private long ToggleMessageCompanion = 0;

    public RtpAmrReader(RtpPayloadFormat rtpPayloadFormat) {
        this.IsEnabledMessageCompanion = rtpPayloadFormat;
        this.ColorUtilsCompanion = MimeTypes.AUDIO_AMR_WB.equals(Assertions.FlutterError(rtpPayloadFormat.ColorUtils.MediaBrowserCompatApi21Impl));
        this.ToggleMessage = rtpPayloadFormat.FlutterError;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 1);
        this.Messages_gKt = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.IsEnabledMessageCompanion.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        int i2;
        int iIsEnabledMessage;
        Assertions.IsEnabledMessageCompanion(this.Messages_gKt);
        int i3 = this.WakelockPlusApi;
        if (i3 != -1 && i != (iIsEnabledMessage = RtpPacket.IsEnabledMessage(i3))) {
            Log.ColorUtils("RtpAmrReader", Util.IsEnabledMessage("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iIsEnabledMessage), Integer.valueOf(i)));
        }
        parsableByteArray.IsEnabledMessageCompanion(1);
        int i4 = parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils] & 255;
        boolean z2 = this.ColorUtilsCompanion;
        int i5 = (i4 >> 3) & 15;
        boolean z3 = (i5 >= 0 && i5 <= 8) || i5 == 15;
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(z2 ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i5);
        Assertions.FlutterError(z3, sb.toString());
        if (z2) {
            i2 = IsEnabledMessage[i5];
        } else {
            i2 = ColorUtils[i5];
        }
        int i6 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        Assertions.FlutterError(i6 == i2, "compound payload not supported currently");
        this.Messages_gKt.FlutterError(parsableByteArray, i6);
        this.Messages_gKt.ColorUtilsCompanion(RtpReaderUtils.ColorUtilsCompanion(this.ToggleMessageCompanion, j, this.FlutterError, this.ToggleMessage), 1, i6, 0, null);
        this.WakelockPlusApi = i;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.FlutterError = j;
        this.ToggleMessageCompanion = j2;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        this.FlutterError = j;
    }
}
