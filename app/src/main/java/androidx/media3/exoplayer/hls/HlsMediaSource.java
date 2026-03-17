package androidx.media3.exoplayer.hls;

import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.hls.HlsSampleStreamWrapper;
import androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistParserFactory;
import androidx.media3.exoplayer.hls.playlist.DefaultHlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.FilteringHlsPlaylistParserFactory;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParserFactory;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.DefaultCompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.MediaSourceFactory;
import androidx.media3.exoplayer.source.SinglePeriodTimeline;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class HlsMediaSource extends BaseMediaSource implements HlsPlaylistTracker.PrimaryPlaylistListener {
    private final int ArtificialStackFrames;
    private final DrmSessionManager ColorUtils;
    private final CmcdConfiguration ColorUtilsCompanion;
    private final CompositeSequenceableLoaderFactory FlutterError;
    private final long ICustomTabsCallback;
    private final boolean IsEnabledMessage;
    private final HlsDataSourceFactory IsEnabledMessageCompanion;
    private MediaItem.LiveConfiguration ToggleMessage;
    private final HlsExtractorFactory ToggleMessageCompanion;
    private final HlsPlaylistTracker WakelockPlusApiCodec;
    private final long WakelockPlusApiCompanion;
    private final LoadErrorHandlingPolicy WakelockPlusApiCompanionExternalSyntheticLambda0;
    private MediaItem WakelockPlusApiCompanionExternalSyntheticLambda1;
    private TransferListener WakelockPlusApiCompanioncodec2;
    private final boolean _CREATION;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MetadataType {
    }

    /* synthetic */ HlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2, long j2, byte b) {
        this(mediaItem, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, cmcdConfiguration, drmSessionManager, loadErrorHandlingPolicy, hlsPlaylistTracker, j, z, i, z2, j2);
    }

    static {
        MediaLibraryInfo.FlutterError("media3.exoplayer.hls");
    }

    public static final class Factory implements MediaSourceFactory {
        private boolean ArtificialStackFrames;
        private CompositeSequenceableLoaderFactory ColorUtils;
        private CmcdConfiguration.Factory FlutterError;
        private boolean IsEnabledMessage;
        private DrmSessionManagerProvider Messages_gKt;
        private final HlsDataSourceFactory ToggleMessage;
        private long ToggleMessageCompanion;
        private LoadErrorHandlingPolicy WakelockPlusApi;
        private HlsPlaylistTracker.Factory WakelockPlusApiCodec;
        private HlsExtractorFactory WakelockPlusApiCompanion;
        private HlsPlaylistParserFactory WakelockPlusApiCompanionExternalSyntheticLambda0;
        private int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private long WakelockPlusApiCompanioncodec2;

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            this.WakelockPlusApiCompanion.ColorUtilsCompanion((SubtitleParser.Factory) Assertions.FlutterError(factory));
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        @Deprecated
        public final /* bridge */ /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(z);
            return this;
        }

        public Factory(DataSource.Factory factory) {
            this(new DefaultHlsDataSourceFactory(factory));
        }

        private Factory(HlsDataSourceFactory hlsDataSourceFactory) {
            this.ToggleMessage = (HlsDataSourceFactory) Assertions.FlutterError(hlsDataSourceFactory);
            this.Messages_gKt = new DefaultDrmSessionManagerProvider();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new DefaultHlsPlaylistParserFactory();
            this.WakelockPlusApiCodec = DefaultHlsPlaylistTracker.FlutterError;
            this.WakelockPlusApiCompanion = HlsExtractorFactory.FlutterError;
            this.WakelockPlusApi = new DefaultLoadErrorHandlingPolicy();
            this.ColorUtils = new DefaultCompositeSequenceableLoaderFactory();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
            this.ToggleMessageCompanion = C.TIME_UNSET;
            this.IsEnabledMessage = true;
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(true);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final HlsMediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            Assertions.FlutterError(mediaItem.IsEnabledMessage);
            HlsPlaylistParserFactory hlsPlaylistParserFactory = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            List<StreamKey> list = mediaItem.IsEnabledMessage.ToggleMessageCompanion;
            HlsPlaylistParserFactory filteringHlsPlaylistParserFactory = !list.isEmpty() ? new FilteringHlsPlaylistParserFactory(hlsPlaylistParserFactory, list) : hlsPlaylistParserFactory;
            CmcdConfiguration.Factory factory = this.FlutterError;
            CmcdConfiguration cmcdConfigurationFlutterError = factory == null ? null : factory.FlutterError(mediaItem);
            HlsDataSourceFactory hlsDataSourceFactory = this.ToggleMessage;
            HlsExtractorFactory hlsExtractorFactory = this.WakelockPlusApiCompanion;
            CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory = this.ColorUtils;
            DrmSessionManager drmSessionManagerColorUtils = this.Messages_gKt.ColorUtils(mediaItem);
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApi;
            return new HlsMediaSource(mediaItem, hlsDataSourceFactory, hlsExtractorFactory, compositeSequenceableLoaderFactory, cmcdConfigurationFlutterError, drmSessionManagerColorUtils, loadErrorHandlingPolicy, this.WakelockPlusApiCodec.FlutterError(this.ToggleMessage, loadErrorHandlingPolicy, filteringHlsPlaylistParserFactory), this.ToggleMessageCompanion, this.IsEnabledMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ArtificialStackFrames, this.WakelockPlusApiCompanioncodec2, (byte) 0);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory) {
            this.FlutterError = (CmcdConfiguration.Factory) Assertions.FlutterError(factory);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.Messages_gKt = (DrmSessionManagerProvider) Assertions.ColorUtilsCompanion(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.WakelockPlusApi = (LoadErrorHandlingPolicy) Assertions.ColorUtilsCompanion(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final int[] IsEnabledMessageCompanion() {
            return new int[]{2};
        }
    }

    private HlsMediaSource(MediaItem mediaItem, HlsDataSourceFactory hlsDataSourceFactory, HlsExtractorFactory hlsExtractorFactory, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, HlsPlaylistTracker hlsPlaylistTracker, long j, boolean z, int i, boolean z2, long j2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mediaItem;
        this.ToggleMessage = mediaItem.ColorUtils;
        this.IsEnabledMessageCompanion = hlsDataSourceFactory;
        this.ToggleMessageCompanion = hlsExtractorFactory;
        this.FlutterError = compositeSequenceableLoaderFactory;
        this.ColorUtilsCompanion = cmcdConfiguration;
        this.ColorUtils = drmSessionManager;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = loadErrorHandlingPolicy;
        this.WakelockPlusApiCodec = hlsPlaylistTracker;
        this.WakelockPlusApiCompanion = j;
        this.IsEnabledMessage = z;
        this.ArtificialStackFrames = i;
        this._CREATION = z2;
        this.ICustomTabsCallback = j2;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        MediaItem mediaItem;
        synchronized (this) {
            mediaItem = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        return mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mediaItem;
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        this.WakelockPlusApiCompanioncodec2 = transferListener;
        this.ColorUtils.IsEnabledMessageCompanion((Looper) Assertions.FlutterError(Looper.myLooper()), Messages_gKt());
        this.ColorUtils.ColorUtils();
        this.WakelockPlusApiCodec.IsEnabledMessage(((MediaItem.LocalConfiguration) Assertions.FlutterError(IsEnabledMessageCompanion().IsEnabledMessage)).ToggleMessage, new MediaSourceEventListener.EventDispatcher(this.WakelockPlusApi.ColorUtils, 0, null), this);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() throws IOException {
        this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher eventDispatcher = new MediaSourceEventListener.EventDispatcher(this.WakelockPlusApi.ColorUtils, 0, mediaPeriodId);
        return new HlsMediaPeriod(this.ToggleMessageCompanion, this.WakelockPlusApiCodec, this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.ColorUtilsCompanion, this.ColorUtils, new DrmSessionEventListener.EventDispatcher(this.Messages_gKt.ColorUtilsCompanion, 0, mediaPeriodId), this.WakelockPlusApiCompanionExternalSyntheticLambda0, eventDispatcher, allocator, this.FlutterError, this.IsEnabledMessage, this.ArtificialStackFrames, this._CREATION, Messages_gKt(), this.ICustomTabsCallback);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        HlsMediaPeriod hlsMediaPeriod = (HlsMediaPeriod) mediaPeriod;
        hlsMediaPeriod.IsEnabledMessageCompanion.ColorUtilsCompanion(hlsMediaPeriod);
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : hlsMediaPeriod.IsEnabledMessage) {
            if (hlsSampleStreamWrapper.CoroutineDebuggingKt) {
                for (HlsSampleStreamWrapper.HlsSampleQueue hlsSampleQueue : hlsSampleStreamWrapper.ICustomTabsServiceDefault) {
                    hlsSampleQueue.ArtificialStackFrames();
                }
            }
            hlsSampleStreamWrapper.FlutterError.ColorUtilsCompanion();
            hlsSampleStreamWrapper.ToggleMessageCompanion.ColorUtils(hlsSampleStreamWrapper);
            hlsSampleStreamWrapper.ToggleMessage.removeCallbacksAndMessages(null);
            hlsSampleStreamWrapper.ICustomTabsCallback_Parcel = true;
            hlsSampleStreamWrapper.Messages_gKt.clear();
        }
        hlsMediaPeriod.ColorUtils = null;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        this.WakelockPlusApiCodec.IsEnabledMessage();
        this.ColorUtils.ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PrimaryPlaylistListener
    public final void IsEnabledMessageCompanion(HlsMediaPlaylist hlsMediaPlaylist) {
        long j;
        SinglePeriodTimeline singlePeriodTimeline;
        long j2;
        long j3;
        long j4;
        long jColorUtilsCompanion;
        long jColorUtilsCompanion2;
        long jColorUtils = hlsMediaPlaylist.ToggleMessageCompanion ? Util.ColorUtils(hlsMediaPlaylist._CREATION) : C.TIME_UNSET;
        long j5 = (hlsMediaPlaylist.WakelockPlusApiCompanion == 2 || hlsMediaPlaylist.WakelockPlusApiCompanion == 1) ? jColorUtils : C.TIME_UNSET;
        HlsManifest hlsManifest = new HlsManifest((HlsMultivariantPlaylist) Assertions.FlutterError(this.WakelockPlusApiCodec.ColorUtils()), hlsMediaPlaylist);
        if (this.WakelockPlusApiCodec.FlutterError()) {
            long jColorUtilsCompanion3 = hlsMediaPlaylist._CREATION - this.WakelockPlusApiCodec.ColorUtilsCompanion();
            long j6 = hlsMediaPlaylist.FlutterError ? jColorUtilsCompanion3 + hlsMediaPlaylist.ColorUtilsCompanion : C.TIME_UNSET;
            long jColorUtilsCompanion4 = hlsMediaPlaylist.ToggleMessageCompanion ? Util.ColorUtilsCompanion(Util.FlutterError(this.WakelockPlusApiCompanion)) - (hlsMediaPlaylist._CREATION + hlsMediaPlaylist.ColorUtilsCompanion) : 0L;
            if (this.ToggleMessage.Messages_gKt != C.TIME_UNSET) {
                jColorUtilsCompanion = Util.ColorUtilsCompanion(this.ToggleMessage.Messages_gKt);
                j3 = j5;
            } else {
                HlsMediaPlaylist.ServerControl serverControl = hlsMediaPlaylist.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (hlsMediaPlaylist.WakelockPlusApiCodec != C.TIME_UNSET) {
                    j3 = j5;
                    j4 = hlsMediaPlaylist.ColorUtilsCompanion - hlsMediaPlaylist.WakelockPlusApiCodec;
                } else {
                    j3 = j5;
                    if (serverControl.ColorUtilsCompanion != C.TIME_UNSET && hlsMediaPlaylist.ToggleMessage != C.TIME_UNSET) {
                        j4 = serverControl.ColorUtilsCompanion;
                    } else if (serverControl.IsEnabledMessageCompanion != C.TIME_UNSET) {
                        j4 = serverControl.IsEnabledMessageCompanion;
                    } else {
                        j4 = 3 * hlsMediaPlaylist.CoroutineDebuggingKt;
                    }
                }
                jColorUtilsCompanion = j4 + jColorUtilsCompanion4;
            }
            long jIsEnabledMessage = Util.IsEnabledMessage(jColorUtilsCompanion, jColorUtilsCompanion4, hlsMediaPlaylist.ColorUtilsCompanion + jColorUtilsCompanion4);
            MediaItem.LiveConfiguration liveConfiguration = IsEnabledMessageCompanion().ColorUtils;
            boolean z = liveConfiguration.FlutterError == -3.4028235E38f && liveConfiguration.ColorUtils == -3.4028235E38f && hlsMediaPlaylist.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion == C.TIME_UNSET && hlsMediaPlaylist.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion == C.TIME_UNSET;
            MediaItem.LiveConfiguration.Builder builder = new MediaItem.LiveConfiguration.Builder();
            builder.IsEnabledMessage = Util.ColorUtils(jIsEnabledMessage);
            builder.IsEnabledMessageCompanion = z ? 1.0f : this.ToggleMessage.FlutterError;
            builder.ColorUtilsCompanion = z ? 1.0f : this.ToggleMessage.ColorUtils;
            this.ToggleMessage = new MediaItem.LiveConfiguration(builder, (byte) 0);
            if (hlsMediaPlaylist.WakelockPlusApiCodec != C.TIME_UNSET) {
                jColorUtilsCompanion2 = hlsMediaPlaylist.WakelockPlusApiCodec;
            } else {
                jColorUtilsCompanion2 = (hlsMediaPlaylist.ColorUtilsCompanion + jColorUtilsCompanion4) - Util.ColorUtilsCompanion(this.ToggleMessage.Messages_gKt);
            }
            if (!hlsMediaPlaylist.WakelockPlusApi) {
                HlsMediaPlaylist.Part partColorUtilsCompanion = ColorUtilsCompanion(hlsMediaPlaylist._BOUNDARY, jColorUtilsCompanion2);
                if (partColorUtilsCompanion != null) {
                    jColorUtilsCompanion2 = partColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
                } else if (hlsMediaPlaylist.ArtificialStackFrames.isEmpty()) {
                    jColorUtilsCompanion2 = 0;
                } else {
                    List<HlsMediaPlaylist.Segment> list = hlsMediaPlaylist.ArtificialStackFrames;
                    HlsMediaPlaylist.Segment segment = list.get(Util.IsEnabledMessageCompanion((List<? extends Comparable<? super Long>>) list, Long.valueOf(jColorUtilsCompanion2), true, true));
                    HlsMediaPlaylist.Part partColorUtilsCompanion2 = ColorUtilsCompanion(segment.IsEnabledMessageCompanion, jColorUtilsCompanion2);
                    if (partColorUtilsCompanion2 != null) {
                        jColorUtilsCompanion2 = partColorUtilsCompanion2.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    } else {
                        jColorUtilsCompanion2 = segment.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    }
                }
            }
            singlePeriodTimeline = new SinglePeriodTimeline(j3, jColorUtils, j6, hlsMediaPlaylist.ColorUtilsCompanion, jColorUtilsCompanion3, jColorUtilsCompanion2, true, !hlsMediaPlaylist.FlutterError, hlsMediaPlaylist.WakelockPlusApiCompanion == 2 && hlsMediaPlaylist.ColorUtils, hlsManifest, IsEnabledMessageCompanion(), this.ToggleMessage);
        } else {
            long j7 = j5;
            if (hlsMediaPlaylist.WakelockPlusApiCodec == C.TIME_UNSET || hlsMediaPlaylist.ArtificialStackFrames.isEmpty()) {
                j = 0;
            } else {
                if (hlsMediaPlaylist.WakelockPlusApi || hlsMediaPlaylist.WakelockPlusApiCodec == hlsMediaPlaylist.ColorUtilsCompanion) {
                    j2 = hlsMediaPlaylist.WakelockPlusApiCodec;
                } else {
                    List<HlsMediaPlaylist.Segment> list2 = hlsMediaPlaylist.ArtificialStackFrames;
                    j2 = list2.get(Util.IsEnabledMessageCompanion((List<? extends Comparable<? super Long>>) list2, Long.valueOf(hlsMediaPlaylist.WakelockPlusApiCodec), true, true)).WakelockPlusApiCompanionExternalSyntheticLambda1;
                }
                j = j2;
            }
            singlePeriodTimeline = new SinglePeriodTimeline(j7, jColorUtils, hlsMediaPlaylist.ColorUtilsCompanion, hlsMediaPlaylist.ColorUtilsCompanion, 0L, j, true, false, true, hlsManifest, IsEnabledMessageCompanion(), null);
        }
        ColorUtilsCompanion(singlePeriodTimeline);
    }

    private static HlsMediaPlaylist.Part ColorUtilsCompanion(List<HlsMediaPlaylist.Part> list, long j) {
        HlsMediaPlaylist.Part part = null;
        for (int i = 0; i < list.size(); i++) {
            HlsMediaPlaylist.Part part2 = list.get(i);
            if (part2.WakelockPlusApiCompanionExternalSyntheticLambda1 > j || !part2.ColorUtilsCompanion) {
                if (part2.WakelockPlusApiCompanionExternalSyntheticLambda1 > j) {
                    break;
                }
            } else {
                part = part2;
            }
        }
        return part;
    }
}
