package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final class ExternallyLoadedMediaSource extends BaseMediaSource {
    private final long ColorUtils;
    private MediaItem IsEnabledMessage;
    private final ExternalLoader IsEnabledMessageCompanion;

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ColorUtils() {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() {
    }

    /* synthetic */ ExternallyLoadedMediaSource(MediaItem mediaItem, long j, ExternalLoader externalLoader, byte b) {
        this(mediaItem, j, externalLoader);
    }

    public static final class Factory implements MediaSource.Factory {
        final ExternalLoader FlutterError;
        final long IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            return this;
        }

        public Factory(long j, ExternalLoader externalLoader) {
            this.IsEnabledMessageCompanion = j;
            this.FlutterError = externalLoader;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            return new ExternallyLoadedMediaSource(mediaItem, this.IsEnabledMessageCompanion, this.FlutterError, (byte) 0);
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

    private ExternallyLoadedMediaSource(MediaItem mediaItem, long j, ExternalLoader externalLoader) {
        this.IsEnabledMessage = mediaItem;
        this.ColorUtils = j;
        this.IsEnabledMessageCompanion = externalLoader;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ColorUtilsCompanion(TransferListener transferListener) {
        ColorUtilsCompanion(new SinglePeriodTimeline(this.ColorUtils, true, false, IsEnabledMessageCompanion()));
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

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaItem mediaItemIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        Assertions.FlutterError(mediaItemIsEnabledMessageCompanion.IsEnabledMessage);
        Assertions.ColorUtilsCompanion(mediaItemIsEnabledMessageCompanion.IsEnabledMessage.FlutterError, "Externally loaded mediaItems require a MIME type.");
        return new ExternallyLoadedMediaPeriod(mediaItemIsEnabledMessageCompanion.IsEnabledMessage.ToggleMessage, mediaItemIsEnabledMessageCompanion.IsEnabledMessage.FlutterError, this.IsEnabledMessageCompanion);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        ListenableFuture<?> listenableFuture = ((ExternallyLoadedMediaPeriod) mediaPeriod).IsEnabledMessageCompanion;
        if (listenableFuture != null) {
            listenableFuture.cancel(false);
        }
    }
}
