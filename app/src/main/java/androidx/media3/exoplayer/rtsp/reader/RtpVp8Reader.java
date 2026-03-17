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
import com.google.common.primitives.SignedBytes;

/* JADX INFO: loaded from: classes6.dex */
final class RtpVp8Reader implements RtpPayloadReader {
    private boolean ColorUtilsCompanion;
    private boolean IsEnabledMessage;
    private boolean Messages_gKt;
    private TrackOutput ToggleMessage;
    private final RtpPayloadFormat WakelockPlusApiCompanion;
    private long ColorUtils = C.TIME_UNSET;
    private int WakelockPlusApi = -1;
    private int IsEnabledMessageCompanion = -1;
    private long FlutterError = C.TIME_UNSET;
    private long ToggleMessageCompanion = 0;

    public RtpVp8Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.WakelockPlusApiCompanion = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 2);
        this.ToggleMessage = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.WakelockPlusApiCompanion.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        Assertions.FlutterError(this.ColorUtils == C.TIME_UNSET);
        this.ColorUtils = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        Assertions.IsEnabledMessageCompanion(this.ToggleMessage);
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i2 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i2 + 1;
        byte b = bArr[i2];
        if ((b & 16) == 16 && (b & 7) == 0) {
            if (this.IsEnabledMessage && this.IsEnabledMessageCompanion > 0) {
                IsEnabledMessageCompanion();
            }
            this.IsEnabledMessage = true;
        } else if (this.IsEnabledMessage) {
            int iIsEnabledMessage = RtpPacket.IsEnabledMessage(this.WakelockPlusApi);
            if (i < iIsEnabledMessage) {
                Log.ColorUtils("RtpVP8Reader", Util.IsEnabledMessage("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iIsEnabledMessage), Integer.valueOf(i)));
                return;
            }
        } else {
            Log.ColorUtils("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
            return;
        }
        if ((b & 128) != 0) {
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i3 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i3 + 1;
            byte b2 = bArr2[i3];
            if ((b2 & 128) != 0) {
                byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                int i4 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i4 + 1;
                if ((bArr3[i4] & 128) != 0) {
                    parsableByteArray.IsEnabledMessageCompanion(1);
                }
            }
            if ((b2 & SignedBytes.MAX_POWER_OF_TWO) != 0) {
                parsableByteArray.IsEnabledMessageCompanion(1);
            }
            if ((b2 & 32) != 0 || (b2 & 16) != 0) {
                parsableByteArray.IsEnabledMessageCompanion(1);
            }
        }
        if (this.IsEnabledMessageCompanion == -1 && this.IsEnabledMessage) {
            this.ColorUtilsCompanion = (parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils] & 1) == 0;
        }
        if (!this.Messages_gKt) {
            int i5 = parsableByteArray.ColorUtils;
            int i6 = i5 + 6;
            Assertions.ColorUtilsCompanion(i6 >= 0 && i6 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i6;
            int iToggleMessageCompanion = parsableByteArray.ToggleMessageCompanion() & 16383;
            int iToggleMessageCompanion2 = parsableByteArray.ToggleMessageCompanion() & 16383;
            Assertions.ColorUtilsCompanion(i5 >= 0 && i5 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i5;
            if (iToggleMessageCompanion != this.WakelockPlusApiCompanion.ColorUtils.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal || iToggleMessageCompanion2 != this.WakelockPlusApiCompanion.ColorUtils.INotificationSideChannel) {
                TrackOutput trackOutput = this.ToggleMessage;
                Format.Builder builder = new Format.Builder(this.WakelockPlusApiCompanion.ColorUtils, (byte) 0);
                builder.IPostMessageServiceStub = iToggleMessageCompanion;
                builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = iToggleMessageCompanion2;
                trackOutput.ColorUtilsCompanion(new Format(builder, (byte) 0));
            }
            this.Messages_gKt = true;
        }
        int i7 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        this.ToggleMessage.FlutterError(parsableByteArray, i7);
        int i8 = this.IsEnabledMessageCompanion;
        if (i8 == -1) {
            this.IsEnabledMessageCompanion = i7;
        } else {
            this.IsEnabledMessageCompanion = i8 + i7;
        }
        this.FlutterError = RtpReaderUtils.ColorUtilsCompanion(this.ToggleMessageCompanion, j, this.ColorUtils, 90000);
        if (z) {
            IsEnabledMessageCompanion();
        }
        this.WakelockPlusApi = i;
    }

    private void IsEnabledMessageCompanion() {
        TrackOutput trackOutput = (TrackOutput) Assertions.FlutterError(this.ToggleMessage);
        long j = this.FlutterError;
        boolean z = this.ColorUtilsCompanion;
        trackOutput.ColorUtilsCompanion(j, z ? 1 : 0, this.IsEnabledMessageCompanion, 0, null);
        this.IsEnabledMessageCompanion = -1;
        this.FlutterError = C.TIME_UNSET;
        this.IsEnabledMessage = false;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.ColorUtils = j;
        this.IsEnabledMessageCompanion = -1;
        this.ToggleMessageCompanion = j2;
    }
}
