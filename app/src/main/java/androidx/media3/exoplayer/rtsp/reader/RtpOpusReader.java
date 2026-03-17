package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtpPacket;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.TrackOutput;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class RtpOpusReader implements RtpPayloadReader {
    private final RtpPayloadFormat ColorUtils;
    private boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private TrackOutput Messages_gKt;
    private long WakelockPlusApiCompanion;
    private long FlutterError = -1;
    private int ColorUtilsCompanion = -1;

    public RtpOpusReader(RtpPayloadFormat rtpPayloadFormat) {
        this.ColorUtils = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 1);
        this.Messages_gKt = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.ColorUtils.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        Assertions.IsEnabledMessageCompanion(this.Messages_gKt);
        if (!this.IsEnabledMessageCompanion) {
            int i2 = parsableByteArray.ColorUtils;
            Assertions.FlutterError(parsableByteArray.ColorUtilsCompanion > 18, "ID Header has insufficient data");
            Assertions.FlutterError(parsableByteArray.FlutterError(8).equals("OpusHead"), "ID Header missing");
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i3 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i3 + 1;
            Assertions.FlutterError((bArr[i3] & 255) == 1, "version number must always be 1");
            Assertions.ColorUtilsCompanion(i2 >= 0 && i2 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i2;
            List<byte[]> listColorUtilsCompanion = OpusUtil.ColorUtilsCompanion(parsableByteArray.IsEnabledMessage);
            Format.Builder builder = new Format.Builder(this.ColorUtils.ColorUtils, (byte) 0);
            builder._CREATION = listColorUtilsCompanion;
            this.Messages_gKt.ColorUtilsCompanion(new Format(builder, (byte) 0));
            this.IsEnabledMessageCompanion = true;
        } else if (!this.IsEnabledMessage) {
            Assertions.FlutterError(parsableByteArray.ColorUtilsCompanion >= 8, "Comment Header has insufficient data");
            Assertions.FlutterError(parsableByteArray.FlutterError(8).equals("OpusTags"), "Comment Header should follow ID Header");
            this.IsEnabledMessage = true;
        } else {
            int iIsEnabledMessage = RtpPacket.IsEnabledMessage(this.ColorUtilsCompanion);
            if (i != iIsEnabledMessage) {
                Log.ColorUtils("RtpOpusReader", Util.IsEnabledMessage("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iIsEnabledMessage), Integer.valueOf(i)));
            }
            int i4 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
            this.Messages_gKt.FlutterError(parsableByteArray, i4);
            this.Messages_gKt.ColorUtilsCompanion(RtpReaderUtils.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j, this.FlutterError, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE), 1, i4, 0, null);
        }
        this.ColorUtilsCompanion = i;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.FlutterError = j;
        this.WakelockPlusApiCompanion = j2;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        this.FlutterError = j;
    }
}
