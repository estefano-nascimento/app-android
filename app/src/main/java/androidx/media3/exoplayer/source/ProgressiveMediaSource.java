package androidx.media3.exoplayer.source;

import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ProgressiveMediaExtractor;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class ProgressiveMediaSource extends BaseMediaSource implements ProgressiveMediaPeriod.Listener {
    private TransferListener ArtificialStackFrames;
    private final LoadErrorHandlingPolicy ColorUtils;
    private final int ColorUtilsCompanion;
    private final DrmSessionManager FlutterError;
    private MediaItem IsEnabledMessage;
    private final DataSource.Factory IsEnabledMessageCompanion;
    private long ToggleMessage;
    private final ProgressiveMediaExtractor.Factory ToggleMessageCompanion;
    private boolean WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() {
    }

    /* synthetic */ ProgressiveMediaSource(MediaItem mediaItem, DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i, byte b) {
        this(mediaItem, factory, factory2, drmSessionManager, loadErrorHandlingPolicy, i);
    }

    public static final class Factory implements MediaSourceFactory {
        private final DataSource.Factory ColorUtils;
        private int FlutterError;
        LoadErrorHandlingPolicy IsEnabledMessage;
        private DrmSessionManagerProvider Messages_gKt;
        private ProgressiveMediaExtractor.Factory ToggleMessage;

        public Factory(DataSource.Factory factory, final ExtractorsFactory extractorsFactory) {
            this(factory, new ProgressiveMediaExtractor.Factory() { // from class: androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory$$ExternalSyntheticLambda0
                @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
                public final ProgressiveMediaExtractor IsEnabledMessageCompanion(PlayerId playerId) {
                    return ProgressiveMediaSource.Factory.ColorUtils(extractorsFactory);
                }
            });
        }

        static /* synthetic */ ProgressiveMediaExtractor ColorUtils(ExtractorsFactory extractorsFactory) {
            return new BundledExtractorsAdapter(extractorsFactory);
        }

        private Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2) {
            this(factory, factory2, new DefaultDrmSessionManagerProvider(), new DefaultLoadErrorHandlingPolicy());
        }

        private Factory(DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManagerProvider drmSessionManagerProvider, LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.ColorUtils = factory;
            this.ToggleMessage = factory2;
            this.Messages_gKt = drmSessionManagerProvider;
            this.IsEnabledMessage = loadErrorHandlingPolicy;
            this.FlutterError = 1048576;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final ProgressiveMediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            Assertions.FlutterError(mediaItem.IsEnabledMessage);
            return new ProgressiveMediaSource(mediaItem, this.ColorUtils, this.ToggleMessage, this.Messages_gKt.ColorUtils(mediaItem), this.IsEnabledMessage, this.FlutterError, (byte) 0);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.Messages_gKt = (DrmSessionManagerProvider) Assertions.ColorUtilsCompanion(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.IsEnabledMessage = (LoadErrorHandlingPolicy) Assertions.ColorUtilsCompanion(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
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
            return new int[]{4};
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
            return MediaSource.Factory.CC.IsEnabledMessage(this);
        }
    }

    private ProgressiveMediaSource(MediaItem mediaItem, DataSource.Factory factory, ProgressiveMediaExtractor.Factory factory2, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, int i) {
        this.IsEnabledMessage = mediaItem;
        this.IsEnabledMessageCompanion = factory;
        this.ToggleMessageCompanion = factory2;
        this.FlutterError = drmSessionManager;
        this.ColorUtils = loadErrorHandlingPolicy;
        this.ColorUtilsCompanion = i;
        this.WakelockPlusApiCodec = true;
        this.ToggleMessage = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        MediaItem mediaItem;
        synchronized (this) {
            mediaItem = this.IsEnabledMessage;
        }
        return mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        synchronized (this) {
            this.IsEnabledMessage = mediaItem;
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ColorUtilsCompanion(TransferListener transferListener) {
        this.ArtificialStackFrames = transferListener;
        this.FlutterError.IsEnabledMessageCompanion((Looper) Assertions.FlutterError(Looper.myLooper()), Messages_gKt());
        this.FlutterError.ColorUtils();
        IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        DataSource dataSourceIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        TransferListener transferListener = this.ArtificialStackFrames;
        if (transferListener != null) {
            dataSourceIsEnabledMessage.ColorUtils(transferListener);
        }
        MediaItem.LocalConfiguration localConfiguration = (MediaItem.LocalConfiguration) Assertions.FlutterError(IsEnabledMessageCompanion().IsEnabledMessage);
        return new ProgressiveMediaPeriod(localConfiguration.ToggleMessage, dataSourceIsEnabledMessage, this.ToggleMessageCompanion.IsEnabledMessageCompanion(Messages_gKt()), this.FlutterError, new DrmSessionEventListener.EventDispatcher(this.Messages_gKt.ColorUtilsCompanion, 0, mediaPeriodId), this.ColorUtils, new MediaSourceEventListener.EventDispatcher(this.WakelockPlusApi.ColorUtils, 0, mediaPeriodId), this, allocator, localConfiguration.IsEnabledMessageCompanion, this.ColorUtilsCompanion, Util.ColorUtilsCompanion(localConfiguration.IsEnabledMessage));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        ProgressiveMediaPeriod progressiveMediaPeriod = (ProgressiveMediaPeriod) mediaPeriod;
        if (progressiveMediaPeriod.ArtificialStackFrames) {
            for (SampleQueue sampleQueue : progressiveMediaPeriod.WakelockPlusApiCodec) {
                sampleQueue.ArtificialStackFrames();
            }
        }
        progressiveMediaPeriod.ToggleMessage.ColorUtils(progressiveMediaPeriod);
        progressiveMediaPeriod.ColorUtilsCompanion.removeCallbacksAndMessages(null);
        progressiveMediaPeriod.IsEnabledMessageCompanion = null;
        progressiveMediaPeriod.WakelockPlusApiCompanioncodec2 = true;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ColorUtils() {
        this.FlutterError.ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaPeriod.Listener
    public final void ColorUtilsCompanion(long j, boolean z, boolean z2) {
        if (j == C.TIME_UNSET) {
            j = this.ToggleMessage;
        }
        if (!this.WakelockPlusApiCodec && this.ToggleMessage == j && this.WakelockPlusApiCompanionExternalSyntheticLambda1 == z && this.WakelockPlusApiCompanion == z2) {
            return;
        }
        this.ToggleMessage = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z;
        this.WakelockPlusApiCompanion = z2;
        this.WakelockPlusApiCodec = false;
        IsEnabledMessage();
    }

    private void IsEnabledMessage() {
        Timeline singlePeriodTimeline = new SinglePeriodTimeline(this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCompanion, IsEnabledMessageCompanion());
        if (this.WakelockPlusApiCodec) {
            singlePeriodTimeline = new ForwardingTimeline(singlePeriodTimeline) { // from class: androidx.media3.exoplayer.source.ProgressiveMediaSource.1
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
}
