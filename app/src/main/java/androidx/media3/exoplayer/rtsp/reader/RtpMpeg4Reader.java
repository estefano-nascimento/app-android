package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
final class RtpMpeg4Reader implements RtpPayloadReader {
    private int ColorUtils;
    private final RtpPayloadFormat ColorUtilsCompanion;
    private int FlutterError;
    private long Messages_gKt;
    private TrackOutput WakelockPlusApi;
    private long IsEnabledMessageCompanion = C.TIME_UNSET;
    private int IsEnabledMessage = -1;

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
    }

    public RtpMpeg4Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.ColorUtilsCompanion = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 2);
        this.WakelockPlusApi = trackOutputIsEnabledMessage;
        ((TrackOutput) Util.ColorUtilsCompanion(trackOutputIsEnabledMessage)).ColorUtilsCompanion(this.ColorUtilsCompanion.ColorUtils);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray r21, long r22, int r24, boolean r25) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r24
            androidx.media3.extractor.TrackOutput r3 = r0.WakelockPlusApi
            androidx.media3.common.util.Assertions.IsEnabledMessageCompanion(r3)
            int r3 = r0.IsEnabledMessage
            r4 = 1
            r5 = 0
            r6 = -1
            if (r3 == r6) goto L32
            int r3 = androidx.media3.exoplayer.rtsp.RtpPacket.IsEnabledMessage(r3)
            if (r2 == r3) goto L32
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r24)
            r8 = 2
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r8[r5] = r3
            r8[r4] = r7
            java.lang.String r3 = "Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet."
            java.lang.String r3 = androidx.media3.common.util.Util.IsEnabledMessage(r3, r8)
            java.lang.String r7 = "RtpMpeg4Reader"
            androidx.media3.common.util.Log.ColorUtils(r7, r3)
        L32:
            int r3 = r1.ColorUtilsCompanion
            int r7 = r1.ColorUtils
            int r3 = r3 - r7
            androidx.media3.extractor.TrackOutput r7 = r0.WakelockPlusApi
            r7.FlutterError(r1, r3)
            int r7 = r0.ColorUtils
            if (r7 != 0) goto L6d
            byte[] r7 = r1.IsEnabledMessage
            r8 = 4
            byte[] r9 = new byte[r8]
            r9 = {x00a6: FILL_ARRAY_DATA , data: [0, 0, 1, -74} // fill-array
            int r7 = com.google.common.primitives.Bytes.indexOf(r7, r9)
            if (r7 == r6) goto L6a
            int r7 = r7 + r8
            if (r7 < 0) goto L57
            int r6 = r1.ColorUtilsCompanion
            if (r7 > r6) goto L57
            r6 = r4
            goto L58
        L57:
            r6 = r5
        L58:
            androidx.media3.common.util.Assertions.ColorUtilsCompanion(r6)
            r1.ColorUtils = r7
            byte[] r6 = r1.IsEnabledMessage
            int r1 = r1.ColorUtils
            r1 = r6[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 >> 6
            if (r1 != 0) goto L6a
            goto L6b
        L6a:
            r4 = r5
        L6b:
            r0.FlutterError = r4
        L6d:
            int r1 = r0.ColorUtils
            int r1 = r1 + r3
            r0.ColorUtils = r1
            if (r25 == 0) goto La3
            long r3 = r0.IsEnabledMessageCompanion
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            r3 = r22
            if (r1 != 0) goto L83
            r0.IsEnabledMessageCompanion = r3
        L83:
            long r6 = r0.Messages_gKt
            long r10 = r0.IsEnabledMessageCompanion
            r12 = 90000(0x15f90, float:1.26117E-40)
            r8 = r22
            long r14 = androidx.media3.exoplayer.rtsp.reader.RtpReaderUtils.ColorUtilsCompanion(r6, r8, r10, r12)
            androidx.media3.extractor.TrackOutput r13 = r0.WakelockPlusApi
            int r1 = r0.FlutterError
            int r3 = r0.ColorUtils
            r18 = 0
            r19 = 0
            r16 = r1
            r17 = r3
            r13.ColorUtilsCompanion(r14, r16, r17, r18, r19)
            r0.ColorUtils = r5
        La3:
            r0.IsEnabledMessage = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.rtsp.reader.RtpMpeg4Reader.ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray, long, int, boolean):void");
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.IsEnabledMessageCompanion = j;
        this.Messages_gKt = j2;
        this.ColorUtils = 0;
    }
}
