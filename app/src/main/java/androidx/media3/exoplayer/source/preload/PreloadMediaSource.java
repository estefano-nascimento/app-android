package androidx.media3.exoplayer.source.preload;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.WrappingMediaSource;
import androidx.media3.exoplayer.source.preload.PreloadMediaPeriod;
import androidx.media3.exoplayer.source.preload.PreloadMediaPeriod.AnonymousClass1;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class PreloadMediaSource extends WrappingMediaSource {
    private long ArtificialStackFrames;
    private final BandwidthMeter ColorUtils;
    final Handler ColorUtilsCompanion;
    private final Allocator FlutterError;
    private final TrackSelector ICustomTabsCallback;
    private Timeline ICustomTabsCallbackDefault;
    private boolean IsEnabledMessageCompanion;
    private boolean ToggleMessage;
    private boolean ToggleMessageCompanion;
    private final PreloadControl WakelockPlusApiCodec;
    private Pair<PreloadMediaPeriod, MediaSource.MediaPeriodId> WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final RendererCapabilities[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Pair<PreloadMediaPeriod, MediaPeriodKey> WakelockPlusApiCompanioncodec2;

    public interface PreloadControl {
        boolean ColorUtils(PreloadMediaSource preloadMediaSource);

        boolean ColorUtils(PreloadMediaSource preloadMediaSource, long j);

        void ColorUtilsCompanion(PreloadMediaSource preloadMediaSource);

        boolean FlutterError(PreloadMediaSource preloadMediaSource);

        void IsEnabledMessage(PreloadMediaSource preloadMediaSource);
    }

    /* synthetic */ PreloadMediaSource(MediaSource mediaSource, PreloadControl preloadControl, TrackSelector trackSelector, BandwidthMeter bandwidthMeter, RendererCapabilities[] rendererCapabilitiesArr, Allocator allocator, Looper looper, byte b) {
        this(mediaSource, preloadControl, trackSelector, bandwidthMeter, rendererCapabilitiesArr, allocator, looper);
    }

    public static final class Factory implements MediaSource.Factory {
        private final Allocator ColorUtils;
        private final MediaSource.Factory FlutterError;
        private final PreloadControl IsEnabledMessage;
        private final BandwidthMeter IsEnabledMessageCompanion;
        private final Looper Messages_gKt;
        private final RendererCapabilities[] ToggleMessageCompanion;
        private final TrackSelector WakelockPlusApi;

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.FlutterError.ColorUtils(loadErrorHandlingPolicy);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.FlutterError.ColorUtilsCompanion(drmSessionManagerProvider);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory) {
            this.FlutterError.IsEnabledMessageCompanion(factory);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final int[] IsEnabledMessageCompanion() {
            return this.FlutterError.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            return new PreloadMediaSource(this.FlutterError.IsEnabledMessageCompanion(mediaItem), this.IsEnabledMessage, this.WakelockPlusApi, this.IsEnabledMessageCompanion, this.ToggleMessageCompanion, this.ColorUtils, this.Messages_gKt, (byte) 0);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            return MediaSource.Factory.CC.FlutterError(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
            return MediaSource.Factory.CC.IsEnabledMessage(this);
        }
    }

    private PreloadMediaSource(MediaSource mediaSource, PreloadControl preloadControl, TrackSelector trackSelector, BandwidthMeter bandwidthMeter, RendererCapabilities[] rendererCapabilitiesArr, Allocator allocator, Looper looper) {
        super(mediaSource);
        this.WakelockPlusApiCodec = preloadControl;
        this.ICustomTabsCallback = trackSelector;
        this.ColorUtils = bandwidthMeter;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = rendererCapabilitiesArr;
        this.FlutterError = allocator;
        this.ColorUtilsCompanion = Util.FlutterError(looper, (Handler.Callback) null);
        this.ArtificialStackFrames = C.TIME_UNSET;
    }

    final /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        if (this.WakelockPlusApiCompanioncodec2 != null) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(((PreloadMediaPeriod) this.WakelockPlusApiCompanioncodec2.first).IsEnabledMessage);
            this.WakelockPlusApiCompanioncodec2 = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    public final void IsEnabledMessageCompanion(Timeline timeline) {
        this.ICustomTabsCallbackDefault = timeline;
        ColorUtilsCompanion(timeline);
        this.ColorUtilsCompanion.post(new PreloadMediaSource$$ExternalSyntheticLambda1(this, timeline));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public PreloadMediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaPeriodKey mediaPeriodKey = new MediaPeriodKey(mediaPeriodId, j);
        Pair<PreloadMediaPeriod, MediaPeriodKey> pair = this.WakelockPlusApiCompanioncodec2;
        if (pair != null && mediaPeriodKey.equals(pair.second)) {
            PreloadMediaPeriod preloadMediaPeriod = (PreloadMediaPeriod) ((Pair) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2)).first;
            if (ArtificialStackFrames()) {
                this.WakelockPlusApiCompanioncodec2 = null;
                this.WakelockPlusApiCompanion = new Pair<>(preloadMediaPeriod, mediaPeriodId);
            }
            return preloadMediaPeriod;
        }
        if (this.WakelockPlusApiCompanioncodec2 != null) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(((PreloadMediaPeriod) ((Pair) Assertions.FlutterError(this.WakelockPlusApiCompanioncodec2)).first).IsEnabledMessage);
            this.WakelockPlusApiCompanioncodec2 = null;
        }
        PreloadMediaPeriod preloadMediaPeriod2 = new PreloadMediaPeriod(this.IsEnabledMessage.ColorUtilsCompanion(mediaPeriodId, allocator, j));
        if (!ArtificialStackFrames()) {
            this.WakelockPlusApiCompanioncodec2 = new Pair<>(preloadMediaPeriod2, mediaPeriodKey);
        }
        return preloadMediaPeriod2;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    public final MediaSource.MediaPeriodId IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId) {
        Pair<PreloadMediaPeriod, MediaSource.MediaPeriodId> pair = this.WakelockPlusApiCompanion;
        return (pair == null || !ColorUtils(mediaPeriodId, (MediaSource.MediaPeriodId) ((Pair) Assertions.FlutterError(pair)).second)) ? mediaPeriodId : (MediaSource.MediaPeriodId) ((Pair) Assertions.FlutterError(this.WakelockPlusApiCompanion)).second;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        PreloadMediaPeriod preloadMediaPeriod = (PreloadMediaPeriod) mediaPeriod;
        Pair<PreloadMediaPeriod, MediaPeriodKey> pair = this.WakelockPlusApiCompanioncodec2;
        if (pair == null || preloadMediaPeriod != ((Pair) Assertions.FlutterError(pair)).first) {
            Pair<PreloadMediaPeriod, MediaSource.MediaPeriodId> pair2 = this.WakelockPlusApiCompanion;
            if (pair2 != null && preloadMediaPeriod == ((Pair) Assertions.FlutterError(pair2)).first) {
                this.WakelockPlusApiCompanion = null;
            }
        } else {
            this.WakelockPlusApiCompanioncodec2 = null;
        }
        this.IsEnabledMessage.IsEnabledMessageCompanion(preloadMediaPeriod.IsEnabledMessage);
    }

    final /* synthetic */ void WakelockPlusApiCompanioncodec2() {
        this.ToggleMessage = false;
        this.ArtificialStackFrames = C.TIME_UNSET;
        this.IsEnabledMessageCompanion = false;
        if (this.WakelockPlusApiCompanioncodec2 != null) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(((PreloadMediaPeriod) this.WakelockPlusApiCompanioncodec2.first).IsEnabledMessage);
            this.WakelockPlusApiCompanioncodec2 = null;
        }
        ColorUtils();
        this.ColorUtilsCompanion.removeCallbacksAndMessages(null);
    }

    class PreloadMediaPeriodCallback implements MediaPeriod.Callback {
        boolean IsEnabledMessage;
        final long IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
            final MediaPeriod mediaPeriod = (MediaPeriod) sequenceableLoader;
            PreloadMediaSource.this.ColorUtilsCompanion.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.PreloadMediaSource$PreloadMediaPeriodCallback$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PreloadMediaSource.PreloadMediaPeriodCallback preloadMediaPeriodCallback = this.ColorUtils;
                    MediaPeriod mediaPeriod2 = mediaPeriod;
                    if (PreloadMediaSource.this.ArtificialStackFrames()) {
                        return;
                    }
                    PreloadMediaPeriod preloadMediaPeriod = (PreloadMediaPeriod) mediaPeriod2;
                    if (preloadMediaPeriodCallback.IsEnabledMessage && mediaPeriod2.ColorUtils() == Long.MIN_VALUE) {
                        PreloadMediaSource.this.WakelockPlusApiCodec.ColorUtilsCompanion(PreloadMediaSource.this);
                        return;
                    }
                    if (!preloadMediaPeriodCallback.IsEnabledMessage || PreloadMediaSource.this.WakelockPlusApiCodec.ColorUtils(PreloadMediaSource.this, preloadMediaPeriod.IsEnabledMessage.ColorUtils())) {
                        LoadingInfo.Builder builder = new LoadingInfo.Builder();
                        builder.ColorUtils = preloadMediaPeriodCallback.IsEnabledMessageCompanion;
                        preloadMediaPeriod.IsEnabledMessage.FlutterError(new LoadingInfo(builder, (byte) 0));
                    }
                }
            });
        }

        public PreloadMediaPeriodCallback(long j) {
            this.IsEnabledMessageCompanion = j;
        }

        @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
        public final void ColorUtilsCompanion(final MediaPeriod mediaPeriod) {
            this.IsEnabledMessage = true;
            PreloadMediaSource.this.ColorUtilsCompanion.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.PreloadMediaSource$PreloadMediaPeriodCallback$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    TrackSelectorResult trackSelectorResultColorUtilsCompanion;
                    PreloadMediaSource.PreloadMediaPeriodCallback preloadMediaPeriodCallback = this.ColorUtils;
                    MediaPeriod mediaPeriod2 = mediaPeriod;
                    if (PreloadMediaSource.this.ArtificialStackFrames()) {
                        return;
                    }
                    PreloadMediaPeriod preloadMediaPeriod = (PreloadMediaPeriod) mediaPeriod2;
                    try {
                        trackSelectorResultColorUtilsCompanion = PreloadMediaSource.this.ICustomTabsCallback.ColorUtilsCompanion(PreloadMediaSource.this.WakelockPlusApiCompanionExternalSyntheticLambda1, preloadMediaPeriod.IsEnabledMessage.FlutterError(), ((PreloadMediaSource.MediaPeriodKey) ((Pair) Assertions.FlutterError(PreloadMediaSource.this.WakelockPlusApiCompanioncodec2)).second).FlutterError, (Timeline) Assertions.FlutterError(PreloadMediaSource.this.ICustomTabsCallbackDefault));
                    } catch (ExoPlaybackException e) {
                        Log.ColorUtilsCompanion("PreloadMediaSource", "Failed to select tracks", e);
                        trackSelectorResultColorUtilsCompanion = null;
                    }
                    if (trackSelectorResultColorUtilsCompanion != null) {
                        ExoTrackSelection[] exoTrackSelectionArr = trackSelectorResultColorUtilsCompanion.IsEnabledMessage;
                        long j = preloadMediaPeriodCallback.IsEnabledMessageCompanion;
                        SampleStream[] sampleStreamArr = new SampleStream[exoTrackSelectionArr.length];
                        boolean[] zArr = new boolean[exoTrackSelectionArr.length];
                        boolean[] zArr2 = new boolean[exoTrackSelectionArr.length];
                        preloadMediaPeriod.ColorUtilsCompanion = new PreloadMediaPeriod.PreloadTrackSelectionHolder(exoTrackSelectionArr, zArr2, sampleStreamArr, zArr, preloadMediaPeriod.ColorUtils(exoTrackSelectionArr, zArr2, sampleStreamArr, zArr, j));
                        if (PreloadMediaSource.this.WakelockPlusApiCodec.FlutterError(PreloadMediaSource.this)) {
                            LoadingInfo.Builder builder = new LoadingInfo.Builder();
                            builder.ColorUtils = preloadMediaPeriodCallback.IsEnabledMessageCompanion;
                            preloadMediaPeriod.IsEnabledMessage.FlutterError(new LoadingInfo(builder, (byte) 0));
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ColorUtils(MediaSource.MediaPeriodId mediaPeriodId, MediaSource.MediaPeriodId mediaPeriodId2) {
        return mediaPeriodId.IsEnabledMessage.equals(mediaPeriodId2.IsEnabledMessage) && mediaPeriodId.IsEnabledMessageCompanion == mediaPeriodId2.IsEnabledMessageCompanion && mediaPeriodId.FlutterError == mediaPeriodId2.FlutterError && mediaPeriodId.ColorUtils == mediaPeriodId2.ColorUtils;
    }

    static class MediaPeriodKey {
        private final Long ColorUtils;
        public final MediaSource.MediaPeriodId FlutterError;

        public MediaPeriodKey(MediaSource.MediaPeriodId mediaPeriodId, long j) {
            this.FlutterError = mediaPeriodId;
            this.ColorUtils = Long.valueOf(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaPeriodKey)) {
                return false;
            }
            MediaPeriodKey mediaPeriodKey = (MediaPeriodKey) obj;
            return PreloadMediaSource.ColorUtils(this.FlutterError, mediaPeriodKey.FlutterError) && this.ColorUtils.equals(mediaPeriodKey.ColorUtils);
        }

        public int hashCode() {
            int iHashCode = this.FlutterError.IsEnabledMessage.hashCode();
            int i = this.FlutterError.IsEnabledMessageCompanion;
            int i2 = this.FlutterError.FlutterError;
            return ((((((((iHashCode + 527) * 31) + i) * 31) + i2) * 31) + this.FlutterError.ColorUtils) * 31) + this.ColorUtils.intValue();
        }
    }

    final /* synthetic */ void IsEnabledMessage(Timeline timeline) {
        if (ArtificialStackFrames() || this.IsEnabledMessageCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion = true;
        if (this.WakelockPlusApiCodec.ColorUtils(this)) {
            Pair pair = (Pair) Assertions.FlutterError(timeline.IsEnabledMessageCompanion(new Timeline.Window(), new Timeline.Period(), 0, this.ArtificialStackFrames, 0L));
            PreloadMediaPeriod preloadMediaPeriodColorUtilsCompanion = ColorUtilsCompanion(new MediaSource.MediaPeriodId(pair.first), this.FlutterError, ((Long) pair.second).longValue());
            PreloadMediaPeriodCallback preloadMediaPeriodCallback = new PreloadMediaPeriodCallback(((Long) pair.second).longValue());
            long jLongValue = ((Long) pair.second).longValue();
            preloadMediaPeriodColorUtilsCompanion.ColorUtils = preloadMediaPeriodCallback;
            if (preloadMediaPeriodColorUtilsCompanion.FlutterError) {
                preloadMediaPeriodCallback.ColorUtilsCompanion((MediaPeriod) preloadMediaPeriodColorUtilsCompanion);
            }
            if (preloadMediaPeriodColorUtilsCompanion.IsEnabledMessageCompanion) {
                return;
            }
            preloadMediaPeriodColorUtilsCompanion.IsEnabledMessageCompanion = true;
            preloadMediaPeriodColorUtilsCompanion.IsEnabledMessage.IsEnabledMessage(preloadMediaPeriodColorUtilsCompanion.new AnonymousClass1(), jLongValue);
        }
    }

    final /* synthetic */ void IsEnabledMessage(long j) {
        this.ToggleMessage = true;
        this.ArtificialStackFrames = j;
        this.IsEnabledMessageCompanion = false;
        if (ArtificialStackFrames()) {
            this.WakelockPlusApiCodec.IsEnabledMessage(this);
            this.ToggleMessageCompanion = true;
        } else {
            FlutterError(PlayerId.IsEnabledMessage);
            ColorUtilsCompanion(this.ColorUtils.ColorUtilsCompanion());
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    public final void IsEnabledMessage() {
        if (ArtificialStackFrames() && !this.ToggleMessageCompanion) {
            this.WakelockPlusApiCodec.IsEnabledMessage(this);
            this.ToggleMessageCompanion = true;
        }
        Timeline timeline = this.ICustomTabsCallbackDefault;
        if (timeline != null) {
            this.ICustomTabsCallbackDefault = timeline;
            ColorUtilsCompanion(timeline);
            this.ColorUtilsCompanion.post(new PreloadMediaSource$$ExternalSyntheticLambda1(this, timeline));
        } else {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                return;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            ColorUtilsCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        if (ArtificialStackFrames()) {
            return;
        }
        this.ToggleMessageCompanion = false;
        if (this.ToggleMessage) {
            return;
        }
        this.ICustomTabsCallbackDefault = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        super.ColorUtils();
    }
}
