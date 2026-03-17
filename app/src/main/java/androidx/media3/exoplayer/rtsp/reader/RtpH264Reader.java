package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.rtsp.RtpPacket;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* JADX INFO: loaded from: classes6.dex */
final class RtpH264Reader implements RtpPayloadReader {
    private int ColorUtils;
    private int IsEnabledMessage;
    private long Messages_gKt;
    private final RtpPayloadFormat ToggleMessageCompanion;
    private TrackOutput WakelockPlusApiCompanion;
    private final ParsableByteArray FlutterError = new ParsableByteArray(NalUnitUtil.ColorUtils);
    private final ParsableByteArray ColorUtilsCompanion = new ParsableByteArray();
    private long IsEnabledMessageCompanion = C.TIME_UNSET;
    private int ToggleMessage = -1;

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
    }

    public RtpH264Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.ToggleMessageCompanion = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 2);
        this.WakelockPlusApiCompanion = trackOutputIsEnabledMessage;
        ((TrackOutput) Util.ColorUtilsCompanion(trackOutputIsEnabledMessage)).ColorUtilsCompanion(this.ToggleMessageCompanion.ColorUtils);
    }

    private int IsEnabledMessageCompanion() {
        ParsableByteArray parsableByteArray = this.FlutterError;
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.FlutterError;
        int i = parsableByteArray2.ColorUtilsCompanion - parsableByteArray2.ColorUtils;
        ((TrackOutput) Assertions.FlutterError(this.WakelockPlusApiCompanion)).FlutterError(this.FlutterError, i);
        return i;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) throws ParserException {
        try {
            int i2 = parsableByteArray.IsEnabledMessage[0] & Ascii.US;
            Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
            if (i2 > 0 && i2 < 24) {
                int i3 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
                this.IsEnabledMessage += IsEnabledMessageCompanion();
                this.WakelockPlusApiCompanion.FlutterError(parsableByteArray, i3);
                this.IsEnabledMessage += i3;
                this.ColorUtils = (parsableByteArray.IsEnabledMessage[0] & Ascii.US) != 5 ? 0 : 1;
            } else if (i2 == 24) {
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i4 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i4 + 1;
                byte b = bArr[i4];
                while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 4) {
                    int i_CREATION = parsableByteArray._CREATION();
                    this.IsEnabledMessage += IsEnabledMessageCompanion();
                    this.WakelockPlusApiCompanion.FlutterError(parsableByteArray, i_CREATION);
                    this.IsEnabledMessage += i_CREATION;
                }
                this.ColorUtils = 0;
            } else {
                if (i2 != 28) {
                    throw ParserException.FlutterError(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i2)), null);
                }
                byte b2 = parsableByteArray.IsEnabledMessage[0];
                byte b3 = parsableByteArray.IsEnabledMessage[1];
                int i5 = (b2 & 224) | (b3 & Ascii.US);
                boolean z2 = (b3 & 128) > 0;
                boolean z3 = (b3 & SignedBytes.MAX_POWER_OF_TWO) > 0;
                if (z2) {
                    this.IsEnabledMessage += IsEnabledMessageCompanion();
                    parsableByteArray.IsEnabledMessage[1] = (byte) i5;
                    ParsableByteArray parsableByteArray2 = this.ColorUtilsCompanion;
                    byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                    int length = bArr2.length;
                    parsableByteArray2.IsEnabledMessage = bArr2;
                    parsableByteArray2.ColorUtilsCompanion = length;
                    parsableByteArray2.ColorUtils = 0;
                    ParsableByteArray parsableByteArray3 = this.ColorUtilsCompanion;
                    Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion > 0);
                    parsableByteArray3.ColorUtils = 1;
                } else {
                    int iIsEnabledMessage = RtpPacket.IsEnabledMessage(this.ToggleMessage);
                    if (i != iIsEnabledMessage) {
                        Log.ColorUtils("RtpH264Reader", Util.IsEnabledMessage("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iIsEnabledMessage), Integer.valueOf(i)));
                    } else {
                        ParsableByteArray parsableByteArray4 = this.ColorUtilsCompanion;
                        byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                        int length2 = bArr3.length;
                        parsableByteArray4.IsEnabledMessage = bArr3;
                        parsableByteArray4.ColorUtilsCompanion = length2;
                        parsableByteArray4.ColorUtils = 0;
                        ParsableByteArray parsableByteArray5 = this.ColorUtilsCompanion;
                        Assertions.ColorUtilsCompanion(2 <= parsableByteArray5.ColorUtilsCompanion);
                        parsableByteArray5.ColorUtils = 2;
                    }
                }
                ParsableByteArray parsableByteArray6 = this.ColorUtilsCompanion;
                int i6 = parsableByteArray6.ColorUtilsCompanion - parsableByteArray6.ColorUtils;
                this.WakelockPlusApiCompanion.FlutterError(this.ColorUtilsCompanion, i6);
                this.IsEnabledMessage += i6;
                if (z3) {
                    this.ColorUtils = (i5 & 31) != 5 ? 0 : 1;
                }
            }
            if (z) {
                if (this.IsEnabledMessageCompanion == C.TIME_UNSET) {
                    this.IsEnabledMessageCompanion = j;
                }
                this.WakelockPlusApiCompanion.ColorUtilsCompanion(RtpReaderUtils.ColorUtilsCompanion(this.Messages_gKt, j, this.IsEnabledMessageCompanion, 90000), this.ColorUtils, this.IsEnabledMessage, 0, null);
                this.IsEnabledMessage = 0;
            }
            this.ToggleMessage = i;
        } catch (IndexOutOfBoundsException e) {
            throw ParserException.FlutterError(null, e);
        }
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.IsEnabledMessageCompanion = j;
        this.IsEnabledMessage = 0;
        this.Messages_gKt = j2;
    }
}
