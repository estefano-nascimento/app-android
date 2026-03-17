package androidx.media3.exoplayer.rtsp;

import android.os.Handler;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.exoplayer.rtsp.RtpDataChannel;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class RtpDataLoadable implements Loader.Loadable {
    RtpExtractor ColorUtils;
    volatile long ColorUtilsCompanion;
    volatile boolean FlutterError;
    final EventListener IsEnabledMessage;
    private RtpDataChannel Messages_gKt;
    private final ExtractorOutput ToggleMessage;
    private DefaultExtractorInput ToggleMessageCompanion;
    public final RtspMediaTrack WakelockPlusApi;
    public final int WakelockPlusApiCompanion;
    private final RtpDataChannel.Factory WakelockPlusApiCompanioncodec2;
    private final Handler ArtificialStackFrames = Util.IsEnabledMessageCompanion();
    volatile long IsEnabledMessageCompanion = C.TIME_UNSET;

    public interface EventListener {
        void FlutterError(String str, RtpDataChannel rtpDataChannel);
    }

    public RtpDataLoadable(int i, RtspMediaTrack rtspMediaTrack, EventListener eventListener, ExtractorOutput extractorOutput, RtpDataChannel.Factory factory) {
        this.WakelockPlusApiCompanion = i;
        this.WakelockPlusApi = rtspMediaTrack;
        this.IsEnabledMessage = eventListener;
        this.ToggleMessage = extractorOutput;
        this.WakelockPlusApiCompanioncodec2 = factory;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void IsEnabledMessage() throws IOException {
        if (this.FlutterError) {
            this.FlutterError = false;
        }
        try {
            if (this.Messages_gKt == null) {
                RtpDataChannel rtpDataChannelIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
                this.Messages_gKt = rtpDataChannelIsEnabledMessageCompanion;
                final String strMessages_gKt = rtpDataChannelIsEnabledMessageCompanion.Messages_gKt();
                final RtpDataChannel rtpDataChannel = this.Messages_gKt;
                this.ArtificialStackFrames.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.RtpDataLoadable$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        RtpDataLoadable rtpDataLoadable = this.IsEnabledMessageCompanion;
                        rtpDataLoadable.IsEnabledMessage.FlutterError(strMessages_gKt, rtpDataChannel);
                    }
                });
                this.ToggleMessageCompanion = new DefaultExtractorInput((DataReader) Assertions.FlutterError(this.Messages_gKt), 0L, -1L);
                RtpExtractor rtpExtractor = new RtpExtractor(this.WakelockPlusApi.IsEnabledMessage, this.WakelockPlusApiCompanion);
                this.ColorUtils = rtpExtractor;
                rtpExtractor.IsEnabledMessageCompanion(this.ToggleMessage);
            }
            while (!this.FlutterError) {
                if (this.IsEnabledMessageCompanion != C.TIME_UNSET) {
                    ((RtpExtractor) Assertions.FlutterError(this.ColorUtils)).ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
                    this.IsEnabledMessageCompanion = C.TIME_UNSET;
                }
                if (((RtpExtractor) Assertions.FlutterError(this.ColorUtils)).IsEnabledMessage((ExtractorInput) Assertions.FlutterError(this.ToggleMessageCompanion), new PositionHolder()) == -1) {
                    break;
                }
            }
            this.FlutterError = false;
        } finally {
            if (((RtpDataChannel) Assertions.FlutterError(this.Messages_gKt)).WakelockPlusApiCompanion()) {
                DataSourceUtil.ColorUtilsCompanion(this.Messages_gKt);
                this.Messages_gKt = null;
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void FlutterError() {
        this.FlutterError = true;
    }
}
