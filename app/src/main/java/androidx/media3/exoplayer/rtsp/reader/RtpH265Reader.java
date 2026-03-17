package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.primitives.SignedBytes;

/* JADX INFO: loaded from: classes6.dex */
final class RtpH265Reader implements RtpPayloadReader {
    private int ColorUtils;
    private int ColorUtilsCompanion;
    private long ToggleMessage;
    private final RtpPayloadFormat WakelockPlusApi;
    private TrackOutput WakelockPlusApiCompanion;
    private final ParsableByteArray IsEnabledMessageCompanion = new ParsableByteArray();
    private final ParsableByteArray IsEnabledMessage = new ParsableByteArray(NalUnitUtil.ColorUtils);
    private long FlutterError = C.TIME_UNSET;
    private int Messages_gKt = -1;

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
    }

    public RtpH265Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.WakelockPlusApi = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 2);
        this.WakelockPlusApiCompanion = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.WakelockPlusApi.ColorUtils);
    }

    private int IsEnabledMessage() {
        ParsableByteArray parsableByteArray = this.IsEnabledMessage;
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.IsEnabledMessage;
        int i = parsableByteArray2.ColorUtilsCompanion - parsableByteArray2.ColorUtils;
        ((TrackOutput) Assertions.FlutterError(this.WakelockPlusApiCompanion)).FlutterError(this.IsEnabledMessage, i);
        return i;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) throws ParserException {
        if (parsableByteArray.IsEnabledMessage.length == 0) {
            throw ParserException.FlutterError("Empty RTP data packet.", null);
        }
        int i2 = 1;
        int i3 = (parsableByteArray.IsEnabledMessage[0] >> 1) & 63;
        Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
        if (i3 >= 0 && i3 < 48) {
            int i4 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
            this.ColorUtilsCompanion += IsEnabledMessage();
            this.WakelockPlusApiCompanion.FlutterError(parsableByteArray, i4);
            this.ColorUtilsCompanion += i4;
            int i5 = (parsableByteArray.IsEnabledMessage[0] >> 1) & 63;
            if (i5 != 19 && i5 != 20) {
                i2 = 0;
            }
            this.ColorUtils = i2;
        } else {
            if (i3 == 48) {
                throw new UnsupportedOperationException("need to implement processAggregationPacket");
            }
            if (i3 != 49) {
                throw ParserException.FlutterError(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i3)), null);
            }
            if (parsableByteArray.IsEnabledMessage.length < 3) {
                throw ParserException.FlutterError("Malformed FU header.", null);
            }
            byte b = parsableByteArray.IsEnabledMessage[1];
            byte b2 = parsableByteArray.IsEnabledMessage[2];
            int i6 = b2 & 63;
            boolean z2 = (b2 & 128) > 0;
            boolean z3 = (b2 & SignedBytes.MAX_POWER_OF_TWO) > 0;
            if (z2) {
                this.ColorUtilsCompanion += IsEnabledMessage();
                parsableByteArray.IsEnabledMessage[1] = (byte) ((i6 << 1) & 127);
                parsableByteArray.IsEnabledMessage[2] = (byte) (b & 7);
                ParsableByteArray parsableByteArray2 = this.IsEnabledMessageCompanion;
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int length = bArr.length;
                parsableByteArray2.IsEnabledMessage = bArr;
                parsableByteArray2.ColorUtilsCompanion = length;
                parsableByteArray2.ColorUtils = 0;
                ParsableByteArray parsableByteArray3 = this.IsEnabledMessageCompanion;
                Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion > 0);
                parsableByteArray3.ColorUtils = 1;
            } else {
                int i7 = (this.Messages_gKt + 1) % 65535;
                if (i != i7) {
                    Log.ColorUtils("RtpH265Reader", Util.IsEnabledMessage("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(i7), Integer.valueOf(i)));
                } else {
                    ParsableByteArray parsableByteArray4 = this.IsEnabledMessageCompanion;
                    byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                    int length2 = bArr2.length;
                    parsableByteArray4.IsEnabledMessage = bArr2;
                    parsableByteArray4.ColorUtilsCompanion = length2;
                    parsableByteArray4.ColorUtils = 0;
                    ParsableByteArray parsableByteArray5 = this.IsEnabledMessageCompanion;
                    Assertions.ColorUtilsCompanion(3 <= parsableByteArray5.ColorUtilsCompanion);
                    parsableByteArray5.ColorUtils = 3;
                }
            }
            ParsableByteArray parsableByteArray6 = this.IsEnabledMessageCompanion;
            int i8 = parsableByteArray6.ColorUtilsCompanion - parsableByteArray6.ColorUtils;
            this.WakelockPlusApiCompanion.FlutterError(this.IsEnabledMessageCompanion, i8);
            this.ColorUtilsCompanion += i8;
            if (z3) {
                if (i6 != 19 && i6 != 20) {
                    i2 = 0;
                }
                this.ColorUtils = i2;
            }
        }
        if (z) {
            if (this.FlutterError == C.TIME_UNSET) {
                this.FlutterError = j;
            }
            this.WakelockPlusApiCompanion.ColorUtilsCompanion(RtpReaderUtils.ColorUtilsCompanion(this.ToggleMessage, j, this.FlutterError, 90000), this.ColorUtils, this.ColorUtilsCompanion, 0, null);
            this.ColorUtilsCompanion = 0;
        }
        this.Messages_gKt = i;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.FlutterError = j;
        this.ColorUtilsCompanion = 0;
        this.ToggleMessage = j2;
    }
}
