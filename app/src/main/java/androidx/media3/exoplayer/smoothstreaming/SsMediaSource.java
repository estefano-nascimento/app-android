package androidx.media3.exoplayer.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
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
import androidx.media3.exoplayer.offline.FilteringManifestParser;
import androidx.media3.exoplayer.smoothstreaming.DefaultSsChunkSource;
import androidx.media3.exoplayer.smoothstreaming.SsChunkSource;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifest;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.DefaultCompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.MediaSourceFactory;
import androidx.media3.exoplayer.source.SinglePeriodTimeline;
import androidx.media3.exoplayer.source.chunk.ChunkSampleStream;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.LoaderErrorThrower;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class SsMediaSource extends BaseMediaSource implements Loader.Callback<ParsingLoadable<SsManifest>> {
    private Loader ArtificialStackFrames;
    private final long ColorUtils;
    private final CmcdConfiguration ColorUtilsCompanion;
    private final ArrayList<SsMediaPeriod> CoroutineDebuggingKt;
    private final CompositeSequenceableLoaderFactory FlutterError;
    private MediaItem ICustomTabsCallback;
    private Handler ICustomTabsCallbackDefault;
    private final boolean ICustomTabsCallbackStub;
    private TransferListener ICustomTabsCallbackStubProxy;
    private final SsChunkSource.Factory IsEnabledMessage;
    private final DrmSessionManager IsEnabledMessageCompanion;
    private DataSource ToggleMessage;
    private SsManifest ToggleMessageCompanion;
    private LoaderErrorThrower WakelockPlusApiCodec;
    private final LoadErrorHandlingPolicy WakelockPlusApiCompanion;
    private final MediaSourceEventListener.EventDispatcher WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final DataSource.Factory WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;
    private final Uri _BOUNDARY;
    private final ParsingLoadable.Parser<? extends SsManifest> _CREATION;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
        ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanion;
        long j3 = parsingLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        this.ToggleMessageCompanion = (SsManifest) parsingLoadable.FlutterError;
        this.WakelockPlusApiCompanioncodec2 = j - j2;
        ColorUtilsCompanion();
        if (this.ToggleMessageCompanion.ColorUtils) {
            this.ICustomTabsCallbackDefault.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.smoothstreaming.SsMediaSource$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtilsCompanion.IsEnabledMessage();
                }
            }, Math.max(0L, (this.WakelockPlusApiCompanioncodec2 + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanion;
        long j3 = parsingLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorActionFlutterError;
        ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        long jFlutterError = this.WakelockPlusApiCompanion.FlutterError(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.ColorUtilsCompanion), iOException, i));
        if (jFlutterError == C.TIME_UNSET) {
            loadErrorActionFlutterError = Loader.FlutterError;
        } else {
            loadErrorActionFlutterError = Loader.FlutterError(false, jFlutterError);
        }
        int i2 = loadErrorActionFlutterError.IsEnabledMessageCompanion;
        boolean z = !(i2 == 0 || i2 == 1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, z);
        if (z) {
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanion;
            long j3 = parsingLoadable.ColorUtils;
            loadErrorHandlingPolicy.ColorUtils();
        }
        return loadErrorActionFlutterError;
    }

    /* synthetic */ SsMediaSource(MediaItem mediaItem, DataSource.Factory factory, ParsingLoadable.Parser parser, SsChunkSource.Factory factory2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j) {
        this(mediaItem, null, factory, parser, factory2, compositeSequenceableLoaderFactory, cmcdConfiguration, drmSessionManager, loadErrorHandlingPolicy, j);
    }

    static {
        MediaLibraryInfo.FlutterError("media3.exoplayer.smoothstreaming");
    }

    public static final class Factory implements MediaSourceFactory {
        private final SsChunkSource.Factory ColorUtils;
        private CompositeSequenceableLoaderFactory FlutterError;
        private CmcdConfiguration.Factory IsEnabledMessage;
        private DrmSessionManagerProvider Messages_gKt;
        private ParsingLoadable.Parser<? extends SsManifest> ToggleMessage;
        private LoadErrorHandlingPolicy ToggleMessageCompanion;
        private long WakelockPlusApi;
        private final DataSource.Factory WakelockPlusApiCompanion;

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            this.ColorUtils.ColorUtilsCompanion((SubtitleParser.Factory) Assertions.FlutterError(factory));
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        @Deprecated
        public final /* bridge */ /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
            this.ColorUtils.IsEnabledMessageCompanion(z);
            return this;
        }

        public Factory(DataSource.Factory factory) {
            this(new DefaultSsChunkSource.Factory(factory), factory);
        }

        private Factory(SsChunkSource.Factory factory, DataSource.Factory factory2) {
            SsChunkSource.Factory factory3 = (SsChunkSource.Factory) Assertions.FlutterError(factory);
            this.ColorUtils = factory3;
            this.WakelockPlusApiCompanion = factory2;
            this.Messages_gKt = new DefaultDrmSessionManagerProvider();
            this.ToggleMessageCompanion = new DefaultLoadErrorHandlingPolicy();
            this.WakelockPlusApi = HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
            this.FlutterError = new DefaultCompositeSequenceableLoaderFactory();
            factory3.IsEnabledMessageCompanion(true);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            Assertions.FlutterError(mediaItem.IsEnabledMessage);
            ParsingLoadable.Parser ssManifestParser = this.ToggleMessage;
            if (ssManifestParser == null) {
                ssManifestParser = new SsManifestParser();
            }
            List<StreamKey> list = mediaItem.IsEnabledMessage.ToggleMessageCompanion;
            ParsingLoadable.Parser filteringManifestParser = !list.isEmpty() ? new FilteringManifestParser(ssManifestParser, list) : ssManifestParser;
            CmcdConfiguration.Factory factory = this.IsEnabledMessage;
            return new SsMediaSource(mediaItem, this.WakelockPlusApiCompanion, filteringManifestParser, this.ColorUtils, this.FlutterError, factory == null ? null : factory.FlutterError(mediaItem), this.Messages_gKt.ColorUtils(mediaItem), this.ToggleMessageCompanion, this.WakelockPlusApi);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory) {
            this.IsEnabledMessage = (CmcdConfiguration.Factory) Assertions.FlutterError(factory);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.Messages_gKt = (DrmSessionManagerProvider) Assertions.ColorUtilsCompanion(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.ToggleMessageCompanion = (LoadErrorHandlingPolicy) Assertions.ColorUtilsCompanion(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final int[] IsEnabledMessageCompanion() {
            return new int[]{1};
        }
    }

    private SsMediaSource(MediaItem mediaItem, SsManifest ssManifest, DataSource.Factory factory, ParsingLoadable.Parser<? extends SsManifest> parser, SsChunkSource.Factory factory2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j) {
        Assertions.FlutterError(true);
        this.ICustomTabsCallback = mediaItem;
        MediaItem.LocalConfiguration localConfiguration = (MediaItem.LocalConfiguration) Assertions.FlutterError(mediaItem.IsEnabledMessage);
        this.ToggleMessageCompanion = null;
        this._BOUNDARY = localConfiguration.ToggleMessage.equals(Uri.EMPTY) ? null : Util.FlutterError(localConfiguration.ToggleMessage);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = factory;
        this._CREATION = parser;
        this.IsEnabledMessage = factory2;
        this.FlutterError = compositeSequenceableLoaderFactory;
        this.ColorUtilsCompanion = cmcdConfiguration;
        this.IsEnabledMessageCompanion = drmSessionManager;
        this.WakelockPlusApiCompanion = loadErrorHandlingPolicy;
        this.ColorUtils = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MediaSourceEventListener.EventDispatcher(this.WakelockPlusApi.ColorUtils, 0, null);
        this.ICustomTabsCallbackStub = false;
        this.CoroutineDebuggingKt = new ArrayList<>();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        MediaItem mediaItem;
        synchronized (this) {
            mediaItem = this.ICustomTabsCallback;
        }
        return mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        synchronized (this) {
            this.ICustomTabsCallback = mediaItem;
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        this.ICustomTabsCallbackStubProxy = transferListener;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(Looper.myLooper(), Messages_gKt());
        this.IsEnabledMessageCompanion.ColorUtils();
        if (this.ICustomTabsCallbackStub) {
            this.WakelockPlusApiCodec = new LoaderErrorThrower.Placeholder();
            ColorUtilsCompanion();
            return;
        }
        this.ToggleMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
        Loader loader = new Loader("SsMediaSource");
        this.ArtificialStackFrames = loader;
        this.WakelockPlusApiCodec = loader;
        this.ICustomTabsCallbackDefault = Util.IsEnabledMessageCompanion();
        IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() throws IOException {
        this.WakelockPlusApiCodec.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaSourceEventListener.EventDispatcher eventDispatcher = new MediaSourceEventListener.EventDispatcher(this.WakelockPlusApi.ColorUtils, 0, mediaPeriodId);
        SsMediaPeriod ssMediaPeriod = new SsMediaPeriod(this.ToggleMessageCompanion, this.IsEnabledMessage, this.ICustomTabsCallbackStubProxy, this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, new DrmSessionEventListener.EventDispatcher(this.Messages_gKt.ColorUtilsCompanion, 0, mediaPeriodId), this.WakelockPlusApiCompanion, eventDispatcher, this.WakelockPlusApiCodec, allocator);
        this.CoroutineDebuggingKt.add(ssMediaPeriod);
        return ssMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        SsMediaPeriod ssMediaPeriod = (SsMediaPeriod) mediaPeriod;
        for (ChunkSampleStream<SsChunkSource> chunkSampleStream : ssMediaPeriod.IsEnabledMessageCompanion) {
            chunkSampleStream.IsEnabledMessage((ChunkSampleStream.ReleaseCallback) null);
        }
        ssMediaPeriod.IsEnabledMessage = null;
        this.CoroutineDebuggingKt.remove(mediaPeriod);
    }

    private void ColorUtilsCompanion() {
        SinglePeriodTimeline singlePeriodTimeline;
        for (int i = 0; i < this.CoroutineDebuggingKt.size(); i++) {
            SsMediaPeriod ssMediaPeriod = this.CoroutineDebuggingKt.get(i);
            SsManifest ssManifest = this.ToggleMessageCompanion;
            ssMediaPeriod.ColorUtilsCompanion = ssManifest;
            for (ChunkSampleStream<SsChunkSource> chunkSampleStream : ssMediaPeriod.IsEnabledMessageCompanion) {
                ((SsChunkSource) chunkSampleStream.ColorUtils).IsEnabledMessageCompanion(ssManifest);
            }
            ((MediaPeriod.Callback) Assertions.FlutterError(ssMediaPeriod.IsEnabledMessage)).ColorUtilsCompanion(ssMediaPeriod);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (SsManifest.StreamElement streamElement : this.ToggleMessageCompanion.WakelockPlusApi) {
            if (streamElement.ColorUtils > 0) {
                jMax2 = Math.min(jMax2, streamElement.IsEnabledMessageCompanion[0]);
                jMax = Math.max(jMax, streamElement.IsEnabledMessageCompanion[streamElement.ColorUtils - 1] + streamElement.IsEnabledMessageCompanion(streamElement.ColorUtils - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            singlePeriodTimeline = new SinglePeriodTimeline(this.ToggleMessageCompanion.ColorUtils ? -9223372036854775807L : 0L, 0L, 0L, 0L, true, this.ToggleMessageCompanion.ColorUtils, this.ToggleMessageCompanion.ColorUtils, this.ToggleMessageCompanion, IsEnabledMessageCompanion());
        } else if (this.ToggleMessageCompanion.ColorUtils) {
            if (this.ToggleMessageCompanion.FlutterError != C.TIME_UNSET && this.ToggleMessageCompanion.FlutterError > 0) {
                jMax2 = Math.max(jMax2, jMax - this.ToggleMessageCompanion.FlutterError);
            }
            long j = jMax2;
            long j2 = jMax - j;
            long jColorUtilsCompanion = j2 - Util.ColorUtilsCompanion(this.ColorUtils);
            if (jColorUtilsCompanion < 5000000) {
                jColorUtilsCompanion = Math.min(5000000L, j2 / 2);
            }
            singlePeriodTimeline = new SinglePeriodTimeline(C.TIME_UNSET, j2, j, jColorUtilsCompanion, true, true, true, this.ToggleMessageCompanion, IsEnabledMessageCompanion());
        } else {
            long j3 = this.ToggleMessageCompanion.ColorUtilsCompanion != C.TIME_UNSET ? this.ToggleMessageCompanion.ColorUtilsCompanion : jMax - jMax2;
            singlePeriodTimeline = new SinglePeriodTimeline(jMax2 + j3, j3, jMax2, 0L, true, false, false, this.ToggleMessageCompanion, IsEnabledMessageCompanion());
        }
        ColorUtilsCompanion(singlePeriodTimeline);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IsEnabledMessage() {
        if (this.ArtificialStackFrames.Messages_gKt != null) {
            return;
        }
        ParsingLoadable parsingLoadable = new ParsingLoadable(this.ToggleMessage, this._BOUNDARY, 4, this._CREATION);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, this.ArtificialStackFrames.IsEnabledMessage(parsingLoadable, this, this.WakelockPlusApiCompanion.ColorUtilsCompanion(parsingLoadable.ColorUtilsCompanion))), parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        this.ToggleMessageCompanion = this.ICustomTabsCallbackStub ? this.ToggleMessageCompanion : null;
        this.ToggleMessage = null;
        this.WakelockPlusApiCompanioncodec2 = 0L;
        Loader loader = this.ArtificialStackFrames;
        if (loader != null) {
            loader.ColorUtils(null);
            this.ArtificialStackFrames = null;
        }
        Handler handler = this.ICustomTabsCallbackDefault;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.ICustomTabsCallbackDefault = null;
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
    }
}
