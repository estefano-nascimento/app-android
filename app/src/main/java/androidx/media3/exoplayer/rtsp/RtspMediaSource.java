package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.rtsp.RtpDataChannel;
import androidx.media3.exoplayer.rtsp.RtspMediaPeriod;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceFactory;
import androidx.media3.exoplayer.source.SinglePeriodTimeline;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class RtspMediaSource extends BaseMediaSource {
    private final String ArtificialStackFrames;
    private final SocketFactory ColorUtils;
    private final boolean ColorUtilsCompanion;
    private MediaItem FlutterError;
    private final RtpDataChannel.Factory IsEnabledMessageCompanion;
    private boolean ToggleMessage;
    private final Uri WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private long IsEnabledMessage = C.TIME_UNSET;
    private boolean ToggleMessageCompanion = true;

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() {
    }

    static /* synthetic */ boolean ColorUtilsCompanion(RtspMediaSource rtspMediaSource) {
        rtspMediaSource.ToggleMessageCompanion = false;
        return false;
    }

    static {
        MediaLibraryInfo.FlutterError("media3.exoplayer.rtsp");
    }

    public static class RtspPlaybackException extends IOException {
        public RtspPlaybackException(String str) {
            super(str);
        }

        public RtspPlaybackException(Throwable th) {
            super(th);
        }

        public RtspPlaybackException(String str, Throwable th) {
            super(str, th);
        }
    }

    public static final class RtspUdpUnsupportedTransportException extends RtspPlaybackException {
        public RtspUdpUnsupportedTransportException(String str) {
            super(str);
        }
    }

    RtspMediaSource(MediaItem mediaItem, RtpDataChannel.Factory factory, String str, SocketFactory socketFactory, boolean z) {
        this.FlutterError = mediaItem;
        this.IsEnabledMessageCompanion = factory;
        this.ArtificialStackFrames = str;
        this.WakelockPlusApiCodec = ((MediaItem.LocalConfiguration) Assertions.FlutterError(mediaItem.IsEnabledMessage)).ToggleMessage;
        this.ColorUtils = socketFactory;
        this.ColorUtilsCompanion = z;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        MediaItem mediaItem;
        synchronized (this) {
            mediaItem = this.FlutterError;
        }
        return mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        synchronized (this) {
            this.FlutterError = mediaItem;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return new RtspMediaPeriod(allocator, this.IsEnabledMessageCompanion, this.WakelockPlusApiCodec, new RtspMediaPeriod.Listener() { // from class: androidx.media3.exoplayer.rtsp.RtspMediaSource.1
            @Override // androidx.media3.exoplayer.rtsp.RtspMediaPeriod.Listener
            public final void ColorUtils() {
                RtspMediaSource.this.ToggleMessage = false;
                RtspMediaSource.this.IsEnabledMessage();
            }

            @Override // androidx.media3.exoplayer.rtsp.RtspMediaPeriod.Listener
            public final void IsEnabledMessageCompanion(RtspSessionTiming rtspSessionTiming) {
                RtspMediaSource.this.IsEnabledMessage = Util.ColorUtilsCompanion(rtspSessionTiming.IsEnabledMessage - rtspSessionTiming.ColorUtilsCompanion);
                RtspMediaSource.this.ToggleMessage = !(rtspSessionTiming.IsEnabledMessage == C.TIME_UNSET);
                RtspMediaSource.this.WakelockPlusApiCompanion = rtspSessionTiming.IsEnabledMessage == C.TIME_UNSET;
                RtspMediaSource.ColorUtilsCompanion(RtspMediaSource.this);
                RtspMediaSource.this.IsEnabledMessage();
            }
        }, this.ArtificialStackFrames, this.ColorUtils, this.ColorUtilsCompanion);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        RtspMediaPeriod rtspMediaPeriod = (RtspMediaPeriod) mediaPeriod;
        for (int i = 0; i < rtspMediaPeriod.IsEnabledMessage.size(); i++) {
            RtspMediaPeriod.RtspLoaderWrapper rtspLoaderWrapper = rtspMediaPeriod.IsEnabledMessage.get(i);
            if (!rtspLoaderWrapper.ColorUtilsCompanion) {
                rtspLoaderWrapper.IsEnabledMessageCompanion.ColorUtils(null);
                rtspLoaderWrapper.IsEnabledMessage.CoroutineDebuggingKt();
                rtspLoaderWrapper.ColorUtilsCompanion = true;
            }
        }
        Util.FlutterError(rtspMediaPeriod.ColorUtilsCompanion);
        rtspMediaPeriod.ColorUtils = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IsEnabledMessage() {
        Timeline singlePeriodTimeline = new SinglePeriodTimeline(this.IsEnabledMessage, this.ToggleMessage, this.WakelockPlusApiCompanion, IsEnabledMessageCompanion());
        if (this.ToggleMessageCompanion) {
            singlePeriodTimeline = new ForwardingTimeline(singlePeriodTimeline) { // from class: androidx.media3.exoplayer.rtsp.RtspMediaSource.2
                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
                    super.IsEnabledMessageCompanion(i, window, j);
                    window.Messages_gKt = true;
                    return window;
                }

                @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
                public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
                    super.IsEnabledMessage(i, period, z);
                    period.ColorUtilsCompanion = true;
                    return period;
                }
            };
        }
        ColorUtilsCompanion(singlePeriodTimeline);
    }

    public static final class Factory implements MediaSourceFactory {
        private boolean FlutterError;
        private boolean IsEnabledMessage;
        private long ToggleMessage = 8000;
        private String WakelockPlusApi = "AndroidXMedia3/1.4.1";
        private SocketFactory ColorUtils = SocketFactory.getDefault();

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            RtpDataChannel.Factory udpDataSourceRtpDataChannelFactory;
            Assertions.FlutterError(mediaItem.IsEnabledMessage);
            if (this.IsEnabledMessage) {
                udpDataSourceRtpDataChannelFactory = new TransferRtpDataChannelFactory(this.ToggleMessage);
            } else {
                udpDataSourceRtpDataChannelFactory = new UdpDataSourceRtpDataChannelFactory(this.ToggleMessage);
            }
            return new RtspMediaSource(mediaItem, udpDataSourceRtpDataChannelFactory, this.WakelockPlusApi, this.ColorUtils, this.FlutterError);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            return MediaSource.Factory.CC.FlutterError(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory) {
            return MediaSource.Factory.CC.IsEnabledMessageCompanion(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final int[] IsEnabledMessageCompanion() {
            return new int[]{3};
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
            return MediaSource.Factory.CC.IsEnabledMessage(this);
        }
    }
}
