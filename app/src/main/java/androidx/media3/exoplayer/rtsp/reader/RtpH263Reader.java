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
final class RtpH263Reader implements RtpPayloadReader {
    private TrackOutput ArtificialStackFrames;
    private int ColorUtils;
    private long FlutterError;
    private int IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private final RtpPayloadFormat Messages_gKt;
    private boolean ToggleMessage;
    private boolean WakelockPlusApi;
    private long WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ColorUtilsCompanion = C.TIME_UNSET;
    private int ToggleMessageCompanion = -1;

    public RtpH263Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.Messages_gKt = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 2);
        this.ArtificialStackFrames = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.Messages_gKt.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        Assertions.FlutterError(this.ColorUtilsCompanion == C.TIME_UNSET);
        this.ColorUtilsCompanion = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        int i2;
        Assertions.IsEnabledMessageCompanion(this.ArtificialStackFrames);
        int i3 = parsableByteArray.ColorUtils;
        int i_CREATION = parsableByteArray._CREATION();
        boolean z2 = (i_CREATION & 1024) > 0;
        if ((i_CREATION & 512) != 0 || (i_CREATION & 504) != 0 || (i_CREATION & 7) != 0) {
            Log.ColorUtils("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
            return;
        }
        if (!z2) {
            if (this.IsEnabledMessageCompanion) {
                int iIsEnabledMessage = RtpPacket.IsEnabledMessage(this.ToggleMessageCompanion);
                if (i < iIsEnabledMessage) {
                    Log.ColorUtils("RtpH263Reader", Util.IsEnabledMessage("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iIsEnabledMessage), Integer.valueOf(i)));
                    return;
                }
            } else {
                Log.ColorUtils("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                return;
            }
        } else {
            if (this.IsEnabledMessageCompanion && this.IsEnabledMessage > 0) {
                ColorUtils();
            }
            this.IsEnabledMessageCompanion = true;
            if ((parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils] & 252) < 128) {
                Log.ColorUtils("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                return;
            }
            parsableByteArray.IsEnabledMessage[i3] = 0;
            parsableByteArray.IsEnabledMessage[i3 + 1] = 0;
            Assertions.ColorUtilsCompanion(i3 >= 0 && i3 <= parsableByteArray.ColorUtilsCompanion);
            parsableByteArray.ColorUtils = i3;
        }
        if (this.IsEnabledMessage == 0) {
            boolean z3 = this.WakelockPlusApi;
            int i4 = parsableByteArray.ColorUtils;
            if (((parsableByteArray.ICustomTabsCallbackDefault() >> 10) & 63) == 32) {
                int i5 = parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils] & 255;
                int i6 = (i5 >> 1) & 1;
                if (!z3 && i6 == 0) {
                    int i7 = (i5 >> 2) & 7;
                    if (i7 == 1) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 128;
                        i2 = 96;
                    } else {
                        int i8 = i7 - 2;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 176 << i8;
                        i2 = 144 << i8;
                    }
                    this.ColorUtils = i2;
                }
                Assertions.ColorUtilsCompanion(i4 >= 0 && i4 <= parsableByteArray.ColorUtilsCompanion);
                parsableByteArray.ColorUtils = i4;
                this.ToggleMessage = i6 == 0;
            } else {
                Assertions.ColorUtilsCompanion(i4 >= 0 && i4 <= parsableByteArray.ColorUtilsCompanion);
                parsableByteArray.ColorUtils = i4;
                this.ToggleMessage = false;
            }
            if (!this.WakelockPlusApi && this.ToggleMessage) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != this.Messages_gKt.ColorUtils.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal || this.ColorUtils != this.Messages_gKt.ColorUtils.INotificationSideChannel) {
                    TrackOutput trackOutput = this.ArtificialStackFrames;
                    Format.Builder builder = new Format.Builder(this.Messages_gKt.ColorUtils, (byte) 0);
                    builder.IPostMessageServiceStub = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.ColorUtils;
                    trackOutput.ColorUtilsCompanion(new Format(builder, (byte) 0));
                }
                this.WakelockPlusApi = true;
            }
        }
        int i9 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        this.ArtificialStackFrames.FlutterError(parsableByteArray, i9);
        this.IsEnabledMessage += i9;
        this.FlutterError = RtpReaderUtils.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j, this.ColorUtilsCompanion, 90000);
        if (z) {
            ColorUtils();
        }
        this.ToggleMessageCompanion = i;
    }

    private void ColorUtils() {
        TrackOutput trackOutput = (TrackOutput) Assertions.FlutterError(this.ArtificialStackFrames);
        long j = this.FlutterError;
        boolean z = this.ToggleMessage;
        trackOutput.ColorUtilsCompanion(j, z ? 1 : 0, this.IsEnabledMessage, 0, null);
        this.IsEnabledMessage = 0;
        this.FlutterError = C.TIME_UNSET;
        this.ToggleMessage = false;
        this.IsEnabledMessageCompanion = false;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessage = 0;
        this.WakelockPlusApiCompanion = j2;
    }
}
