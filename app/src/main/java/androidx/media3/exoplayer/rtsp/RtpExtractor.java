package androidx.media3.exoplayer.rtsp;

import android.os.SystemClock;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.exoplayer.rtsp.reader.DefaultRtpPayloadReaderFactory;
import androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class RtpExtractor implements Extractor {
    final Object ColorUtils;
    volatile long ColorUtilsCompanion;
    volatile int FlutterError;
    boolean IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private long Messages_gKt;
    private long ToggleMessage;
    private final RtpPacketReorderingQueue ToggleMessageCompanion;
    private ExtractorOutput WakelockPlusApi;
    private final ParsableByteArray WakelockPlusApiCodec;
    private final RtpPayloadReader WakelockPlusApiCompanion;
    private final ParsableByteArray WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final int WakelockPlusApiCompanioncodec2;

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    public RtpExtractor(RtpPayloadFormat rtpPayloadFormat, int i) {
        this.WakelockPlusApiCompanioncodec2 = i;
        new DefaultRtpPayloadReaderFactory();
        this.WakelockPlusApiCompanion = (RtpPayloadReader) Assertions.FlutterError(DefaultRtpPayloadReaderFactory.IsEnabledMessage(rtpPayloadFormat));
        this.WakelockPlusApiCodec = new ParsableByteArray(65507);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ParsableByteArray();
        this.ColorUtils = new Object();
        this.ToggleMessageCompanion = new RtpPacketReorderingQueue();
        this.ColorUtilsCompanion = C.TIME_UNSET;
        this.FlutterError = -1;
        this.ToggleMessage = C.TIME_UNSET;
        this.Messages_gKt = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) {
        throw new UnsupportedOperationException("RTP packets are transmitted in a packet stream do not support sniffing.");
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(extractorOutput, this.WakelockPlusApiCompanioncodec2);
        extractorOutput.ColorUtilsCompanion();
        extractorOutput.IsEnabledMessageCompanion(new SeekMap.Unseekable(C.TIME_UNSET));
        this.WakelockPlusApi = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.FlutterError(this.WakelockPlusApi);
        int iColorUtilsCompanion = extractorInput.ColorUtilsCompanion(this.WakelockPlusApiCodec.IsEnabledMessage, 0, 65507);
        if (iColorUtilsCompanion == -1) {
            return -1;
        }
        if (iColorUtilsCompanion == 0) {
            return 0;
        }
        ParsableByteArray parsableByteArray = this.WakelockPlusApiCodec;
        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
        parsableByteArray.ColorUtils = 0;
        ParsableByteArray parsableByteArray2 = this.WakelockPlusApiCodec;
        Assertions.ColorUtilsCompanion(iColorUtilsCompanion >= 0 && iColorUtilsCompanion <= parsableByteArray2.IsEnabledMessage.length);
        parsableByteArray2.ColorUtilsCompanion = iColorUtilsCompanion;
        RtpPacket rtpPacketColorUtils = RtpPacket.ColorUtils(this.WakelockPlusApiCodec);
        if (rtpPacketColorUtils == null) {
            return 0;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - 30;
        this.ToggleMessageCompanion.FlutterError(rtpPacketColorUtils, jElapsedRealtime);
        RtpPacket rtpPacketIsEnabledMessageCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion(j);
        if (rtpPacketIsEnabledMessageCompanion == null) {
            return 0;
        }
        if (!this.IsEnabledMessage) {
            if (this.ColorUtilsCompanion == C.TIME_UNSET) {
                this.ColorUtilsCompanion = rtpPacketIsEnabledMessageCompanion.ToggleMessageCompanion;
            }
            if (this.FlutterError == -1) {
                this.FlutterError = rtpPacketIsEnabledMessageCompanion.WakelockPlusApiCompanion;
            }
            this.WakelockPlusApiCompanion.FlutterError(this.ColorUtilsCompanion);
            this.IsEnabledMessage = true;
        }
        synchronized (this.ColorUtils) {
            if (!this.IsEnabledMessageCompanion) {
                do {
                    ParsableByteArray parsableByteArray3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    byte[] bArr = rtpPacketIsEnabledMessageCompanion.WakelockPlusApi;
                    int length = bArr.length;
                    parsableByteArray3.IsEnabledMessage = bArr;
                    parsableByteArray3.ColorUtilsCompanion = length;
                    parsableByteArray3.ColorUtils = 0;
                    this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, rtpPacketIsEnabledMessageCompanion.ToggleMessageCompanion, rtpPacketIsEnabledMessageCompanion.WakelockPlusApiCompanion, rtpPacketIsEnabledMessageCompanion.ColorUtilsCompanion);
                    rtpPacketIsEnabledMessageCompanion = this.ToggleMessageCompanion.IsEnabledMessageCompanion(j);
                } while (rtpPacketIsEnabledMessageCompanion != null);
            } else if (this.ToggleMessage != C.TIME_UNSET && this.Messages_gKt != C.TIME_UNSET) {
                this.ToggleMessageCompanion.ColorUtils();
                this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this.ToggleMessage, this.Messages_gKt);
                this.IsEnabledMessageCompanion = false;
                this.ToggleMessage = C.TIME_UNSET;
                this.Messages_gKt = C.TIME_UNSET;
            }
        }
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        synchronized (this.ColorUtils) {
            if (!this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion = true;
            }
            this.ToggleMessage = j;
            this.Messages_gKt = j2;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List IsEnabledMessage() {
        return Extractor.CC.FlutterError();
    }
}
