package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtpPacket;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
final class RtpVp9Reader implements RtpPayloadReader {
    private boolean ColorUtils;
    private boolean ToggleMessage;
    private boolean WakelockPlusApi;
    private final RtpPayloadFormat WakelockPlusApiCompanion;
    private TrackOutput WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long IsEnabledMessageCompanion = C.TIME_UNSET;
    private int IsEnabledMessage = -1;
    private long FlutterError = C.TIME_UNSET;
    private long ToggleMessageCompanion = 0;
    private int Messages_gKt = -1;
    private int ArtificialStackFrames = -1;
    private int ColorUtilsCompanion = -1;

    public RtpVp9Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.WakelockPlusApiCompanion = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.WakelockPlusApiCompanion.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        Assertions.FlutterError(this.IsEnabledMessageCompanion == C.TIME_UNSET);
        this.IsEnabledMessageCompanion = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        int i2;
        Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i3 + 1;
        byte b = bArr[i3];
        if ((b & 8) == 8) {
            if (this.ColorUtils && this.IsEnabledMessage > 0) {
                ColorUtils();
            }
            this.ColorUtils = true;
        } else if (this.ColorUtils) {
            int iIsEnabledMessage = RtpPacket.IsEnabledMessage(this.Messages_gKt);
            if (i < iIsEnabledMessage) {
                Log.ColorUtils("RtpVp9Reader", Util.IsEnabledMessage("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iIsEnabledMessage), Integer.valueOf(i)));
                return;
            }
        } else {
            Log.ColorUtils("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
            return;
        }
        if ((b & 128) != 0) {
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i4 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i4 + 1;
            if ((bArr2[i4] & 128) != 0 && parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils <= 0) {
                return;
            }
        }
        int i5 = b & 16;
        Assertions.FlutterError(i5 == 0, "VP9 flexible mode is not supported.");
        if ((b & 32) != 0) {
            parsableByteArray.IsEnabledMessageCompanion(1);
            if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils <= 0) {
                return;
            }
            if (i5 == 0) {
                parsableByteArray.IsEnabledMessageCompanion(1);
            }
        }
        if ((b & 2) != 0) {
            byte[] bArr3 = parsableByteArray.IsEnabledMessage;
            int i6 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i6 + 1;
            byte b2 = bArr3[i6];
            int i7 = b2 & 255;
            if ((b2 & 16) != 0) {
                int i8 = ((i7 >> 5) & 7) + 1;
                if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < i8 * 4) {
                    return;
                }
                for (int i9 = 0; i9 < i8; i9++) {
                    this.ArtificialStackFrames = parsableByteArray._CREATION();
                    this.ColorUtilsCompanion = parsableByteArray._CREATION();
                }
            }
            if ((b2 & 8) != 0) {
                byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                int i10 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i10 + 1;
                int i11 = bArr4[i10] & 255;
                if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < i11) {
                    return;
                }
                for (int i12 = 0; i12 < i11; i12++) {
                    int i_CREATION = (parsableByteArray._CREATION() & 12) >> 2;
                    if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < i_CREATION) {
                        return;
                    }
                    parsableByteArray.IsEnabledMessageCompanion(i_CREATION);
                }
            }
        }
        if (this.IsEnabledMessage == -1 && this.ColorUtils) {
            this.ToggleMessage = (parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils] & 4) == 0;
        }
        if (!this.WakelockPlusApi && (i2 = this.ArtificialStackFrames) != -1 && this.ColorUtilsCompanion != -1) {
            if (i2 != this.WakelockPlusApiCompanion.ColorUtils.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal || this.ColorUtilsCompanion != this.WakelockPlusApiCompanion.ColorUtils.INotificationSideChannel) {
                TrackOutput trackOutput = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Format.Builder builder = new Format.Builder(this.WakelockPlusApiCompanion.ColorUtils, (byte) 0);
                builder.IPostMessageServiceStub = this.ArtificialStackFrames;
                builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.ColorUtilsCompanion;
                trackOutput.ColorUtilsCompanion(new Format(builder, (byte) 0));
            }
            this.WakelockPlusApi = true;
        }
        int i13 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(parsableByteArray, i13);
        int i14 = this.IsEnabledMessage;
        if (i14 == -1) {
            this.IsEnabledMessage = i13;
        } else {
            this.IsEnabledMessage = i14 + i13;
        }
        this.FlutterError = RtpReaderUtils.ColorUtilsCompanion(this.ToggleMessageCompanion, j, this.IsEnabledMessageCompanion, 90000);
        if (z) {
            ColorUtils();
        }
        this.Messages_gKt = i;
    }

    private void ColorUtils() {
        TrackOutput trackOutput = (TrackOutput) Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        long j = this.FlutterError;
        boolean z = this.ToggleMessage;
        trackOutput.ColorUtilsCompanion(j, z ? 1 : 0, this.IsEnabledMessage, 0, null);
        this.IsEnabledMessage = -1;
        this.FlutterError = C.TIME_UNSET;
        this.ColorUtils = false;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.IsEnabledMessageCompanion = j;
        this.IsEnabledMessage = -1;
        this.ToggleMessageCompanion = j2;
    }
}
