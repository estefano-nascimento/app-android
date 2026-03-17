package androidx.media3.exoplayer.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.ParserException;
import androidx.media3.common.StreamKey;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.dash.DashChunkSource;
import androidx.media3.exoplayer.dash.DefaultDashChunkSource;
import androidx.media3.exoplayer.dash.PlayerEmsgHandler;
import androidx.media3.exoplayer.dash.manifest.AdaptationSet;
import androidx.media3.exoplayer.dash.manifest.DashManifest;
import androidx.media3.exoplayer.dash.manifest.DashManifestParser;
import androidx.media3.exoplayer.dash.manifest.Period;
import androidx.media3.exoplayer.dash.manifest.Representation;
import androidx.media3.exoplayer.dash.manifest.UtcTimingElement;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManagerProvider;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.offline.FilteringManifestParser;
import androidx.media3.exoplayer.source.BaseMediaSource;
import androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.DefaultCompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.MediaSourceFactory;
import androidx.media3.exoplayer.source.chunk.ChunkSampleStream;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.LoaderErrorThrower;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import androidx.media3.exoplayer.util.SntpClient;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import com.google.common.base.Charsets;
import com.google.common.math.LongMath;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class DashMediaSource extends BaseMediaSource {
    private final DrmSessionManager ArtificialStackFrames;
    long ColorUtils;
    final Runnable ColorUtilsCompanion;
    private Loader CoroutineDebuggingKt;
    Handler FlutterError;
    private MediaItem.LiveConfiguration ICustomTabsCallback;
    private Uri ICustomTabsCallbackDefault;
    private final LoaderErrorThrower ICustomTabsCallbackStub;
    private long ICustomTabsCallbackStubProxy;
    private final DataSource.Factory ICustomTabsCallback_Parcel;
    private IOException ICustomTabsService;
    private final ManifestCallback ICustomTabsServiceDefault;
    private final ParsingLoadable.Parser<? extends DashManifest> ICustomTabsServiceStub;
    private long ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private final Object IEngagementSignalsCallback;
    private Uri IEngagementSignalsCallbackDefault;
    private final PlayerEmsgHandler.PlayerEmsgCallback IEngagementSignalsCallbackStub;
    private final long IEngagementSignalsCallbackStubProxy;
    private MediaItem IEngagementSignalsCallback_Parcel;
    private final SparseArray<DashMediaPeriod> IPostMessageService;
    private TransferListener IPostMessageServiceDefault;
    private int IPostMessageServiceStubProxy;
    private final boolean IPostMessageService_Parcel;
    private final Runnable ITrustedWebActivityCallback;
    final LoadErrorHandlingPolicy IsEnabledMessage;
    final MediaSourceEventListener.EventDispatcher IsEnabledMessageCompanion;
    private final DashChunkSource.Factory ToggleMessage;
    private final BaseUrlExclusionList ToggleMessageCompanion;
    private final CompositeSequenceableLoaderFactory WakelockPlusApiCodec;
    private final CmcdConfiguration WakelockPlusApiCompanion;
    private DataSource WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final long WakelockPlusApiCompanioncodec2;
    private int _BOUNDARY;
    private DashManifest _CREATION;

    /* synthetic */ DashMediaSource(MediaItem mediaItem, DataSource.Factory factory, ParsingLoadable.Parser parser, DashChunkSource.Factory factory2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j, long j2) {
        this(mediaItem, null, factory, parser, factory2, compositeSequenceableLoaderFactory, cmcdConfiguration, drmSessionManager, loadErrorHandlingPolicy, j, j2);
    }

    static /* synthetic */ void IsEnabledMessage(DashMediaSource dashMediaSource, long j) {
        dashMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
        dashMediaSource.IsEnabledMessage(true);
    }

    static {
        MediaLibraryInfo.FlutterError("media3.exoplayer.dash");
    }

    public static final class Factory implements MediaSourceFactory {
        private CmcdConfiguration.Factory ColorUtils;
        private final DashChunkSource.Factory FlutterError;
        private CompositeSequenceableLoaderFactory IsEnabledMessage;
        private final DataSource.Factory Messages_gKt;
        private long ToggleMessage;
        private LoadErrorHandlingPolicy ToggleMessageCompanion;
        private ParsingLoadable.Parser<? extends DashManifest> WakelockPlusApi;
        private DrmSessionManagerProvider WakelockPlusApiCompanion;
        private long WakelockPlusApiCompanionExternalSyntheticLambda1;

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            this.FlutterError.FlutterError((SubtitleParser.Factory) Assertions.FlutterError(factory));
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        @Deprecated
        public final /* bridge */ /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
            this.FlutterError.IsEnabledMessageCompanion(z);
            return this;
        }

        public Factory(DataSource.Factory factory) {
            this(new DefaultDashChunkSource.Factory(factory), factory);
        }

        private Factory(DashChunkSource.Factory factory, DataSource.Factory factory2) {
            DashChunkSource.Factory factory3 = (DashChunkSource.Factory) Assertions.FlutterError(factory);
            this.FlutterError = factory3;
            this.Messages_gKt = factory2;
            this.WakelockPlusApiCompanion = new DefaultDrmSessionManagerProvider();
            this.ToggleMessageCompanion = new DefaultLoadErrorHandlingPolicy();
            this.ToggleMessage = HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 5000000L;
            this.IsEnabledMessage = new DefaultCompositeSequenceableLoaderFactory();
            factory3.IsEnabledMessageCompanion(true);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final DashMediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            Assertions.FlutterError(mediaItem.IsEnabledMessage);
            ParsingLoadable.Parser dashManifestParser = this.WakelockPlusApi;
            if (dashManifestParser == null) {
                dashManifestParser = new DashManifestParser();
            }
            List<StreamKey> list = mediaItem.IsEnabledMessage.ToggleMessageCompanion;
            ParsingLoadable.Parser filteringManifestParser = !list.isEmpty() ? new FilteringManifestParser(dashManifestParser, list) : dashManifestParser;
            CmcdConfiguration.Factory factory = this.ColorUtils;
            return new DashMediaSource(mediaItem, this.Messages_gKt, filteringManifestParser, this.FlutterError, this.IsEnabledMessage, factory == null ? null : factory.FlutterError(mediaItem), this.WakelockPlusApiCompanion.ColorUtils(mediaItem), this.ToggleMessageCompanion, this.ToggleMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory) {
            this.ColorUtils = (CmcdConfiguration.Factory) Assertions.FlutterError(factory);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            this.WakelockPlusApiCompanion = (DrmSessionManagerProvider) Assertions.ColorUtilsCompanion(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            this.ToggleMessageCompanion = (LoadErrorHandlingPolicy) Assertions.ColorUtilsCompanion(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final int[] IsEnabledMessageCompanion() {
            return new int[]{0};
        }
    }

    private DashMediaSource(MediaItem mediaItem, DashManifest dashManifest, DataSource.Factory factory, ParsingLoadable.Parser<? extends DashManifest> parser, DashChunkSource.Factory factory2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, LoadErrorHandlingPolicy loadErrorHandlingPolicy, long j, long j2) {
        this.IEngagementSignalsCallback_Parcel = mediaItem;
        this.ICustomTabsCallback = mediaItem.ColorUtils;
        this.IEngagementSignalsCallbackDefault = ((MediaItem.LocalConfiguration) Assertions.FlutterError(mediaItem.IsEnabledMessage)).ToggleMessage;
        this.ICustomTabsCallbackDefault = mediaItem.IsEnabledMessage.ToggleMessage;
        this._CREATION = null;
        this.ICustomTabsCallback_Parcel = factory;
        this.ICustomTabsServiceStub = parser;
        this.ToggleMessage = factory2;
        this.WakelockPlusApiCompanion = cmcdConfiguration;
        this.ArtificialStackFrames = drmSessionManager;
        this.IsEnabledMessage = loadErrorHandlingPolicy;
        this.WakelockPlusApiCompanioncodec2 = j;
        this.IEngagementSignalsCallbackStubProxy = j2;
        this.WakelockPlusApiCodec = compositeSequenceableLoaderFactory;
        this.ToggleMessageCompanion = new BaseUrlExclusionList();
        byte b = 0;
        this.IPostMessageService_Parcel = false;
        this.IsEnabledMessageCompanion = new MediaSourceEventListener.EventDispatcher(this.WakelockPlusApi.ColorUtils, 0, null);
        this.IEngagementSignalsCallback = new Object();
        this.IPostMessageService = new SparseArray<>();
        this.IEngagementSignalsCallbackStub = new DefaultPlayerEmsgCallback(this, b);
        this.ColorUtils = C.TIME_UNSET;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = C.TIME_UNSET;
        this.ICustomTabsServiceDefault = new ManifestCallback(this, b);
        this.ICustomTabsCallbackStub = new ManifestLoadErrorThrower();
        this.ITrustedWebActivityCallback = new Runnable() { // from class: androidx.media3.exoplayer.dash.DashMediaSource$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.FlutterError.ColorUtilsCompanion();
            }
        };
        this.ColorUtilsCompanion = new Runnable() { // from class: androidx.media3.exoplayer.dash.DashMediaSource$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.IsEnabledMessage.IsEnabledMessage();
            }
        };
    }

    final /* synthetic */ void IsEnabledMessage() {
        IsEnabledMessage(false);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        MediaItem mediaItem;
        synchronized (this) {
            mediaItem = this.IEngagementSignalsCallback_Parcel;
        }
        return mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        synchronized (this) {
            this.IEngagementSignalsCallback_Parcel = mediaItem;
        }
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        this.IPostMessageServiceDefault = transferListener;
        this.ArtificialStackFrames.IsEnabledMessageCompanion(Looper.myLooper(), Messages_gKt());
        this.ArtificialStackFrames.ColorUtils();
        if (this.IPostMessageService_Parcel) {
            IsEnabledMessage(false);
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this.ICustomTabsCallback_Parcel.IsEnabledMessage();
        this.CoroutineDebuggingKt = new Loader("DashMediaSource");
        this.FlutterError = Util.IsEnabledMessageCompanion();
        ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() throws IOException {
        this.ICustomTabsCallbackStub.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        int iIntValue = ((Integer) mediaPeriodId.IsEnabledMessage).intValue() - this._BOUNDARY;
        MediaSourceEventListener.EventDispatcher eventDispatcher = new MediaSourceEventListener.EventDispatcher(this.WakelockPlusApi.ColorUtils, 0, mediaPeriodId);
        DrmSessionEventListener.EventDispatcher eventDispatcher2 = new DrmSessionEventListener.EventDispatcher(this.Messages_gKt.ColorUtilsCompanion, 0, mediaPeriodId);
        DashMediaPeriod dashMediaPeriod = new DashMediaPeriod(iIntValue + this._BOUNDARY, this._CREATION, this.ToggleMessageCompanion, iIntValue, this.ToggleMessage, this.IPostMessageServiceDefault, this.WakelockPlusApiCompanion, this.ArtificialStackFrames, eventDispatcher2, this.IsEnabledMessage, eventDispatcher, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ICustomTabsCallbackStub, allocator, this.WakelockPlusApiCodec, this.IEngagementSignalsCallbackStub, Messages_gKt());
        this.IPostMessageService.put(dashMediaPeriod.FlutterError, dashMediaPeriod);
        return dashMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        DashMediaPeriod dashMediaPeriod = (DashMediaPeriod) mediaPeriod;
        PlayerEmsgHandler playerEmsgHandler = dashMediaPeriod.ColorUtils;
        playerEmsgHandler.WakelockPlusApiCompanion = true;
        playerEmsgHandler.ColorUtilsCompanion.removeCallbacksAndMessages(null);
        for (ChunkSampleStream<DashChunkSource> chunkSampleStream : dashMediaPeriod.IsEnabledMessage) {
            chunkSampleStream.IsEnabledMessage(dashMediaPeriod);
        }
        dashMediaPeriod.ColorUtilsCompanion = null;
        this.IPostMessageService.remove(dashMediaPeriod.FlutterError);
    }

    final void ColorUtils(ParsingLoadable<DashManifest> parsingLoadable, long j, long j2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.IsEnabledMessage;
        long j3 = parsingLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        DashManifest dashManifest = parsingLoadable.FlutterError;
        DashManifest dashManifest2 = this._CREATION;
        byte b = 0;
        int size = dashManifest2 == null ? 0 : dashManifest2.WakelockPlusApiCompanion.size();
        long j4 = dashManifest.WakelockPlusApiCompanion.get(0).ColorUtils;
        int i = 0;
        while (i < size && this._CREATION.WakelockPlusApiCompanion.get(i).ColorUtils < j4) {
            i++;
        }
        if (dashManifest.IsEnabledMessageCompanion) {
            if (size - i > dashManifest.WakelockPlusApiCompanion.size()) {
                Log.ColorUtils("DashMediaSource", "Loaded out of sync manifest");
            } else if (this.ColorUtils == C.TIME_UNSET || dashManifest.ToggleMessageCompanion * 1000 > this.ColorUtils) {
                this.IPostMessageServiceStubProxy = 0;
            } else {
                StringBuilder sb = new StringBuilder("Loaded stale dynamic manifest: ");
                sb.append(dashManifest.ToggleMessageCompanion);
                sb.append(", ");
                sb.append(this.ColorUtils);
                Log.ColorUtils("DashMediaSource", sb.toString());
            }
            int i2 = this.IPostMessageServiceStubProxy;
            this.IPostMessageServiceStubProxy = i2 + 1;
            if (i2 >= this.IsEnabledMessage.ColorUtilsCompanion(parsingLoadable.ColorUtilsCompanion)) {
                this.ICustomTabsService = new DashManifestStaleException();
                return;
            } else {
                this.FlutterError.postDelayed(this.ITrustedWebActivityCallback, Math.min((this.IPostMessageServiceStubProxy - 1) * 1000, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS));
                return;
            }
        }
        this._CREATION = dashManifest;
        this.ICustomTabsService_Parcel = dashManifest.IsEnabledMessageCompanion & this.ICustomTabsService_Parcel;
        this.ICustomTabsServiceStubProxy = j - j2;
        this.ICustomTabsCallbackStubProxy = j;
        this._BOUNDARY += i;
        synchronized (this.IEngagementSignalsCallback) {
            if (parsingLoadable.IsEnabledMessageCompanion.WakelockPlusApi == this.IEngagementSignalsCallbackDefault) {
                this.IEngagementSignalsCallbackDefault = this._CREATION.FlutterError != null ? this._CREATION.FlutterError : parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion;
            }
        }
        if (this._CREATION.IsEnabledMessageCompanion && this.WakelockPlusApiCompanionExternalSyntheticLambda1 == C.TIME_UNSET) {
            if (this._CREATION.WakelockPlusApiCodec != null) {
                UtcTimingElement utcTimingElement = this._CREATION.WakelockPlusApiCodec;
                String str = utcTimingElement.ColorUtils;
                if (!Util.IsEnabledMessageCompanion(str, "urn:mpeg:dash:utc:direct:2014") && !Util.IsEnabledMessageCompanion(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (Util.IsEnabledMessageCompanion(str, "urn:mpeg:dash:utc:http-iso:2014") || Util.IsEnabledMessageCompanion(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        ColorUtilsCompanion(utcTimingElement, new Iso8601Parser());
                        return;
                    }
                    if (Util.IsEnabledMessageCompanion(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Util.IsEnabledMessageCompanion(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                        ColorUtilsCompanion(utcTimingElement, new XsDateTimeParser(b));
                        return;
                    }
                    if (Util.IsEnabledMessageCompanion(str, "urn:mpeg:dash:utc:ntp:2014") || Util.IsEnabledMessageCompanion(str, "urn:mpeg:dash:utc:ntp:2012")) {
                        SntpClient.IsEnabledMessage(this.CoroutineDebuggingKt, new SntpClient.InitializationCallback() { // from class: androidx.media3.exoplayer.dash.DashMediaSource.1
                            @Override // androidx.media3.exoplayer.util.SntpClient.InitializationCallback
                            public final void ColorUtils() {
                                DashMediaSource.IsEnabledMessage(DashMediaSource.this, SntpClient.ToggleMessage());
                            }

                            @Override // androidx.media3.exoplayer.util.SntpClient.InitializationCallback
                            public final void FlutterError(IOException iOException) {
                                DashMediaSource.IsEnabledMessage(DashMediaSource.this, iOException);
                            }
                        });
                        return;
                    }
                    Log.ColorUtilsCompanion("DashMediaSource", "Failed to resolve time offset.", new IOException("Unsupported UTC timing scheme"));
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                    IsEnabledMessage(true);
                    return;
                }
                try {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.WakelockPlusApiCompanion(utcTimingElement.IsEnabledMessage) - this.ICustomTabsCallbackStubProxy;
                    IsEnabledMessage(true);
                    return;
                } catch (ParserException e) {
                    Log.ColorUtilsCompanion("DashMediaSource", "Failed to resolve time offset.", e);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                    IsEnabledMessage(true);
                    return;
                }
            }
            SntpClient.IsEnabledMessage(this.CoroutineDebuggingKt, new SntpClient.InitializationCallback() { // from class: androidx.media3.exoplayer.dash.DashMediaSource.1
                @Override // androidx.media3.exoplayer.util.SntpClient.InitializationCallback
                public final void ColorUtils() {
                    DashMediaSource.IsEnabledMessage(DashMediaSource.this, SntpClient.ToggleMessage());
                }

                @Override // androidx.media3.exoplayer.util.SntpClient.InitializationCallback
                public final void FlutterError(IOException iOException) {
                    DashMediaSource.IsEnabledMessage(DashMediaSource.this, iOException);
                }
            });
            return;
        }
        IsEnabledMessage(true);
    }

    final void IsEnabledMessageCompanion(ParsingLoadable<Long> parsingLoadable, long j, long j2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.IsEnabledMessage;
        long j3 = parsingLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = parsingLoadable.FlutterError.longValue() - j;
        IsEnabledMessage(true);
    }

    final Loader.LoadErrorAction IsEnabledMessage(ParsingLoadable<Long> parsingLoadable, long j, long j2, IOException iOException) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion), parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, true);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.IsEnabledMessage;
        long j3 = parsingLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        Log.ColorUtilsCompanion("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        IsEnabledMessage(true);
        return Loader.ColorUtilsCompanion;
    }

    final void FlutterError(ParsingLoadable<?> parsingLoadable, long j, long j2) {
        LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.IsEnabledMessage;
        long j3 = parsingLoadable.ColorUtils;
        loadErrorHandlingPolicy.ColorUtils();
        this.IsEnabledMessageCompanion.ColorUtils(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    private void ColorUtilsCompanion(UtcTimingElement utcTimingElement, ParsingLoadable.Parser<Long> parser) {
        ColorUtilsCompanion(new ParsingLoadable(this.WakelockPlusApiCompanionExternalSyntheticLambda0, Uri.parse(utcTimingElement.IsEnabledMessage), 5, parser), new UtcTimestampCallback(this, (byte) 0), 1);
    }

    private void IsEnabledMessage(boolean z) {
        long j;
        long j2;
        for (int i = 0; i < this.IPostMessageService.size(); i++) {
            int iKeyAt = this.IPostMessageService.keyAt(i);
            if (iKeyAt >= this._BOUNDARY) {
                this.IPostMessageService.valueAt(i).ColorUtils(this._CREATION, iKeyAt - this._BOUNDARY);
            }
        }
        Period period = this._CREATION.WakelockPlusApiCompanion.get(0);
        int size = this._CREATION.WakelockPlusApiCompanion.size() - 1;
        Period period2 = this._CREATION.WakelockPlusApiCompanion.get(size);
        long jColorUtilsCompanion = Util.ColorUtilsCompanion(this._CREATION.ColorUtilsCompanion(size));
        long jColorUtilsCompanion2 = Util.ColorUtilsCompanion(Util.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1));
        long jColorUtils = ColorUtils(period, Util.ColorUtilsCompanion(this._CREATION.ColorUtilsCompanion(0)), jColorUtilsCompanion2);
        long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(period2, jColorUtilsCompanion, jColorUtilsCompanion2);
        boolean z2 = this._CREATION.IsEnabledMessageCompanion && !ColorUtilsCompanion(period2);
        if (z2 && this._CREATION.WakelockPlusApiCompanionExternalSyntheticLambda1 != C.TIME_UNSET) {
            jColorUtils = Math.max(jColorUtils, jIsEnabledMessageCompanion - Util.ColorUtilsCompanion(this._CREATION.WakelockPlusApiCompanionExternalSyntheticLambda1));
        }
        long j3 = jIsEnabledMessageCompanion - jColorUtils;
        if (this._CREATION.IsEnabledMessageCompanion) {
            Assertions.FlutterError(this._CREATION.ColorUtils != C.TIME_UNSET);
            long jColorUtilsCompanion3 = (jColorUtilsCompanion2 - Util.ColorUtilsCompanion(this._CREATION.ColorUtils)) - jColorUtils;
            IsEnabledMessage(jColorUtilsCompanion3, j3);
            long j4 = this._CREATION.ColorUtils;
            long jColorUtils2 = Util.ColorUtils(jColorUtils);
            long jColorUtilsCompanion4 = jColorUtilsCompanion3 - Util.ColorUtilsCompanion(this.ICustomTabsCallback.Messages_gKt);
            j = j4 + jColorUtils2;
            long jMin = Math.min(this.IEngagementSignalsCallbackStubProxy, j3 / 2);
            j2 = jColorUtilsCompanion4 < jMin ? jMin : jColorUtilsCompanion4;
        } else {
            j = C.TIME_UNSET;
            j2 = 0;
        }
        ColorUtilsCompanion(new DashTimeline(this._CREATION.ColorUtils, j, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this._BOUNDARY, jColorUtils - Util.ColorUtilsCompanion(period.ColorUtils), j3, j2, this._CREATION, IsEnabledMessageCompanion(), this._CREATION.IsEnabledMessageCompanion ? this.ICustomTabsCallback : null));
        if (this.IPostMessageService_Parcel) {
            return;
        }
        this.FlutterError.removeCallbacks(this.ColorUtilsCompanion);
        if (z2) {
            this.FlutterError.postDelayed(this.ColorUtilsCompanion, IsEnabledMessageCompanion(this._CREATION, Util.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1)));
        }
        if (this.ICustomTabsService_Parcel) {
            ColorUtilsCompanion();
            return;
        }
        if (z && this._CREATION.IsEnabledMessageCompanion && this._CREATION.ToggleMessage != C.TIME_UNSET) {
            long j5 = this._CREATION.ToggleMessage;
            if (j5 == 0) {
                j5 = 5000;
            }
            this.FlutterError.postDelayed(this.ITrustedWebActivityCallback, Math.max(0L, (this.ICustomTabsServiceStubProxy + j5) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessage(long r19, long r21) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.DashMediaSource.IsEnabledMessage(long, long):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ColorUtilsCompanion() {
        Uri uri;
        this.FlutterError.removeCallbacks(this.ITrustedWebActivityCallback);
        if (this.CoroutineDebuggingKt.Messages_gKt != null) {
            return;
        }
        if (this.CoroutineDebuggingKt.IsEnabledMessage != null) {
            this.ICustomTabsService_Parcel = true;
            return;
        }
        synchronized (this.IEngagementSignalsCallback) {
            uri = this.IEngagementSignalsCallbackDefault;
        }
        this.ICustomTabsService_Parcel = false;
        ColorUtilsCompanion(new ParsingLoadable(this.WakelockPlusApiCompanionExternalSyntheticLambda0, uri, 4, this.ICustomTabsServiceStub), this.ICustomTabsServiceDefault, this.IsEnabledMessage.ColorUtilsCompanion(4));
    }

    private <T> void ColorUtilsCompanion(ParsingLoadable<T> parsingLoadable, Loader.Callback<ParsingLoadable<T>> callback, int i) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, this.CoroutineDebuggingKt.IsEnabledMessage(parsingLoadable, callback, i)), parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    private static long IsEnabledMessageCompanion(DashManifest dashManifest, long j) {
        DashSegmentIndex dashSegmentIndexColorUtils;
        int size = dashManifest.WakelockPlusApiCompanion.size() - 1;
        Period period = dashManifest.WakelockPlusApiCompanion.get(size);
        long jColorUtilsCompanion = Util.ColorUtilsCompanion(period.ColorUtils);
        long jColorUtilsCompanion2 = Util.ColorUtilsCompanion(dashManifest.ColorUtilsCompanion(size));
        long jColorUtilsCompanion3 = Util.ColorUtilsCompanion(j);
        long jColorUtilsCompanion4 = Util.ColorUtilsCompanion(dashManifest.ColorUtils);
        long jColorUtilsCompanion5 = Util.ColorUtilsCompanion(5000L);
        for (int i = 0; i < period.IsEnabledMessage.size(); i++) {
            List<Representation> list = period.IsEnabledMessage.get(i).ColorUtilsCompanion;
            if (!list.isEmpty() && (dashSegmentIndexColorUtils = list.get(0).ColorUtils()) != null) {
                long jColorUtils = ((jColorUtilsCompanion4 + jColorUtilsCompanion) + dashSegmentIndexColorUtils.ColorUtils(jColorUtilsCompanion2, jColorUtilsCompanion3)) - jColorUtilsCompanion3;
                if (jColorUtils < jColorUtilsCompanion5 - 100000 || (jColorUtils > jColorUtilsCompanion5 && jColorUtils < jColorUtilsCompanion5 + 100000)) {
                    jColorUtilsCompanion5 = jColorUtils;
                }
            }
        }
        return LongMath.divide(jColorUtilsCompanion5, 1000L, RoundingMode.CEILING);
    }

    private static long ColorUtils(Period period, long j, long j2) {
        long jColorUtilsCompanion = Util.ColorUtilsCompanion(period.ColorUtils);
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(period);
        long jMax = jColorUtilsCompanion;
        for (int i = 0; i < period.IsEnabledMessage.size(); i++) {
            AdaptationSet adaptationSet = period.IsEnabledMessage.get(i);
            List<Representation> list = adaptationSet.ColorUtilsCompanion;
            boolean z = (adaptationSet.ToggleMessage == 1 || adaptationSet.ToggleMessage == 2) ? false : true;
            if ((!zIsEnabledMessageCompanion || !z) && !list.isEmpty()) {
                DashSegmentIndex dashSegmentIndexColorUtils = list.get(0).ColorUtils();
                if (dashSegmentIndexColorUtils == null || dashSegmentIndexColorUtils.FlutterError(j, j2) == 0) {
                    return jColorUtilsCompanion;
                }
                jMax = Math.max(jMax, dashSegmentIndexColorUtils.IsEnabledMessage(dashSegmentIndexColorUtils.IsEnabledMessage(j, j2)) + jColorUtilsCompanion);
            }
        }
        return jMax;
    }

    private static long IsEnabledMessageCompanion(Period period, long j, long j2) {
        long jColorUtilsCompanion = Util.ColorUtilsCompanion(period.ColorUtils);
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(period);
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < period.IsEnabledMessage.size(); i++) {
            AdaptationSet adaptationSet = period.IsEnabledMessage.get(i);
            List<Representation> list = adaptationSet.ColorUtilsCompanion;
            boolean z = (adaptationSet.ToggleMessage == 1 || adaptationSet.ToggleMessage == 2) ? false : true;
            if ((!zIsEnabledMessageCompanion || !z) && !list.isEmpty()) {
                DashSegmentIndex dashSegmentIndexColorUtils = list.get(0).ColorUtils();
                if (dashSegmentIndexColorUtils == null) {
                    return jColorUtilsCompanion + j;
                }
                long jFlutterError = dashSegmentIndexColorUtils.FlutterError(j, j2);
                if (jFlutterError == 0) {
                    return jColorUtilsCompanion;
                }
                long jIsEnabledMessage = (dashSegmentIndexColorUtils.IsEnabledMessage(j, j2) + jFlutterError) - 1;
                jMin = Math.min(jMin, dashSegmentIndexColorUtils.IsEnabledMessageCompanion(jIsEnabledMessage, j) + dashSegmentIndexColorUtils.IsEnabledMessage(jIsEnabledMessage) + jColorUtilsCompanion);
            }
        }
        return jMin;
    }

    private static boolean ColorUtilsCompanion(Period period) {
        for (int i = 0; i < period.IsEnabledMessage.size(); i++) {
            DashSegmentIndex dashSegmentIndexColorUtils = period.IsEnabledMessage.get(i).ColorUtilsCompanion.get(0).ColorUtils();
            if (dashSegmentIndexColorUtils == null || dashSegmentIndexColorUtils.FlutterError()) {
                return true;
            }
        }
        return false;
    }

    private static boolean IsEnabledMessageCompanion(Period period) {
        for (int i = 0; i < period.IsEnabledMessage.size(); i++) {
            int i2 = period.IsEnabledMessage.get(i).ToggleMessage;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    static final class DashTimeline extends Timeline {
        private final int ColorUtils;
        private final long FlutterError;
        private final MediaItem.LiveConfiguration IsEnabledMessage;
        private final DashManifest IsEnabledMessageCompanion;
        private final long Messages_gKt;
        private final MediaItem ToggleMessage;
        private final long ToggleMessageCompanion;
        private final long WakelockPlusApi;
        private final long WakelockPlusApiCodec;
        private final long WakelockPlusApiCompanion;

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage() {
            return 1;
        }

        public DashTimeline(long j, long j2, long j3, int i, long j4, long j5, long j6, DashManifest dashManifest, MediaItem mediaItem, MediaItem.LiveConfiguration liveConfiguration) {
            Assertions.FlutterError(dashManifest.IsEnabledMessageCompanion == (liveConfiguration != null));
            this.ToggleMessageCompanion = j;
            this.WakelockPlusApiCodec = j2;
            this.FlutterError = j3;
            this.ColorUtils = i;
            this.WakelockPlusApiCompanion = j4;
            this.Messages_gKt = j5;
            this.WakelockPlusApi = j6;
            this.IsEnabledMessageCompanion = dashManifest;
            this.ToggleMessage = mediaItem;
            this.IsEnabledMessage = liveConfiguration;
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError() {
            return this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.size();
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
            Assertions.ColorUtilsCompanion(i, this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.size());
            return period.IsEnabledMessageCompanion(z ? this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.get(i).ColorUtilsCompanion : null, z ? Integer.valueOf(this.ColorUtils + i) : null, 0, Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion.ColorUtilsCompanion(i)), Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.get(i).ColorUtils - this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.get(0).ColorUtils) - this.WakelockPlusApiCompanion, AdPlaybackState.IsEnabledMessage, false);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002a A[PHI: r2
          0x002a: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:6:0x001a, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // androidx.media3.common.Timeline
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.media3.common.Timeline.Window IsEnabledMessageCompanion(int r38, androidx.media3.common.Timeline.Window r39, long r40) {
            /*
                Method dump skipped, instruction units count: 232
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.DashMediaSource.DashTimeline.IsEnabledMessageCompanion(int, androidx.media3.common.Timeline$Window, long):androidx.media3.common.Timeline$Window");
        }

        @Override // androidx.media3.common.Timeline
        public final int ColorUtils(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.ColorUtils) >= 0 && iIntValue < this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.size()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        public final Object ColorUtils(int i) {
            Assertions.ColorUtilsCompanion(i, this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.size());
            return Integer.valueOf(this.ColorUtils + i);
        }

        private static boolean IsEnabledMessageCompanion(DashManifest dashManifest) {
            return dashManifest.IsEnabledMessageCompanion && dashManifest.ToggleMessage != C.TIME_UNSET && dashManifest.ColorUtilsCompanion == C.TIME_UNSET;
        }
    }

    final class DefaultPlayerEmsgCallback implements PlayerEmsgHandler.PlayerEmsgCallback {
        private DefaultPlayerEmsgCallback() {
        }

        /* synthetic */ DefaultPlayerEmsgCallback(DashMediaSource dashMediaSource, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.dash.PlayerEmsgHandler.PlayerEmsgCallback
        public final void ColorUtilsCompanion() {
            DashMediaSource dashMediaSource = DashMediaSource.this;
            dashMediaSource.FlutterError.removeCallbacks(dashMediaSource.ColorUtilsCompanion);
            dashMediaSource.ColorUtilsCompanion();
        }

        @Override // androidx.media3.exoplayer.dash.PlayerEmsgHandler.PlayerEmsgCallback
        public final void ColorUtilsCompanion(long j) {
            DashMediaSource dashMediaSource = DashMediaSource.this;
            long j2 = dashMediaSource.ColorUtils;
            if (j2 == C.TIME_UNSET || j2 < j) {
                dashMediaSource.ColorUtils = j;
            }
        }
    }

    final class ManifestCallback implements Loader.Callback<ParsingLoadable<DashManifest>> {
        private ManifestCallback() {
        }

        /* synthetic */ ManifestCallback(DashMediaSource dashMediaSource, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* bridge */ /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
            DashMediaSource.this.ColorUtils((ParsingLoadable<DashManifest>) loadable, j, j2);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
            DashMediaSource.this.FlutterError((ParsingLoadable) loadable, j, j2);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
            Loader.LoadErrorAction loadErrorActionFlutterError;
            ParsingLoadable parsingLoadable = (ParsingLoadable) loadable;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            LoadEventInfo loadEventInfo = new LoadEventInfo(parsingLoadable.ColorUtils, parsingLoadable.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessageCompanion, parsingLoadable.IsEnabledMessage.IsEnabledMessage, j, j2, parsingLoadable.IsEnabledMessage.ColorUtilsCompanion);
            long jFlutterError = dashMediaSource.IsEnabledMessage.FlutterError(new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(parsingLoadable.ColorUtilsCompanion), iOException, i));
            if (jFlutterError == C.TIME_UNSET) {
                loadErrorActionFlutterError = Loader.FlutterError;
            } else {
                loadErrorActionFlutterError = Loader.FlutterError(false, jFlutterError);
            }
            int i2 = loadErrorActionFlutterError.IsEnabledMessageCompanion;
            boolean z = !(i2 == 0 || i2 == 1);
            dashMediaSource.IsEnabledMessageCompanion.IsEnabledMessage(loadEventInfo, parsingLoadable.ColorUtilsCompanion, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, iOException, z);
            if (z) {
                LoadErrorHandlingPolicy loadErrorHandlingPolicy = dashMediaSource.IsEnabledMessage;
                long j3 = parsingLoadable.ColorUtils;
                loadErrorHandlingPolicy.ColorUtils();
            }
            return loadErrorActionFlutterError;
        }
    }

    final class UtcTimestampCallback implements Loader.Callback<ParsingLoadable<Long>> {
        private UtcTimestampCallback() {
        }

        /* synthetic */ UtcTimestampCallback(DashMediaSource dashMediaSource, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
            DashMediaSource.this.IsEnabledMessageCompanion((ParsingLoadable<Long>) loadable, j, j2);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
            DashMediaSource.this.FlutterError((ParsingLoadable) loadable, j, j2);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
            return DashMediaSource.this.IsEnabledMessage((ParsingLoadable) loadable, j, j2, iOException);
        }
    }

    static final class XsDateTimeParser implements ParsingLoadable.Parser<Long> {
        private XsDateTimeParser() {
        }

        /* synthetic */ XsDateTimeParser(byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
        public final /* synthetic */ Long IsEnabledMessageCompanion(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(Util.WakelockPlusApiCompanion(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static final class Iso8601Parser implements ParsingLoadable.Parser<Long> {
        private static final Pattern ColorUtils = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        Iso8601Parser() {
        }

        @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
        public final /* synthetic */ Long IsEnabledMessageCompanion(Uri uri, InputStream inputStream) throws IOException {
            return FlutterError(inputStream);
        }

        private static Long FlutterError(InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8)).readLine();
            try {
                Matcher matcher = ColorUtils.matcher(line);
                if (!matcher.matches()) {
                    StringBuilder sb = new StringBuilder("Couldn't parse timestamp: ");
                    sb.append(line);
                    throw ParserException.FlutterError(sb.toString(), null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j2 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j * (((j2 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000);
                }
                return Long.valueOf(time);
            } catch (ParseException e) {
                throw ParserException.FlutterError(null, e);
            }
        }
    }

    final class ManifestLoadErrorThrower implements LoaderErrorThrower {
        ManifestLoadErrorThrower() {
        }

        @Override // androidx.media3.exoplayer.upstream.LoaderErrorThrower
        public final void FlutterError() throws IOException {
            DashMediaSource.this.CoroutineDebuggingKt.FlutterError(Integer.MIN_VALUE);
            if (DashMediaSource.this.ICustomTabsService != null) {
                throw DashMediaSource.this.ICustomTabsService;
            }
        }
    }

    static /* synthetic */ void IsEnabledMessage(DashMediaSource dashMediaSource, IOException iOException) {
        Log.ColorUtilsCompanion("DashMediaSource", "Failed to resolve time offset.", iOException);
        dashMediaSource.WakelockPlusApiCompanionExternalSyntheticLambda1 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        dashMediaSource.IsEnabledMessage(true);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        this.ICustomTabsService_Parcel = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        Loader loader = this.CoroutineDebuggingKt;
        if (loader != null) {
            loader.ColorUtils(null);
            this.CoroutineDebuggingKt = null;
        }
        this.ICustomTabsServiceStubProxy = 0L;
        this.ICustomTabsCallbackStubProxy = 0L;
        this.IEngagementSignalsCallbackDefault = this.ICustomTabsCallbackDefault;
        this.ICustomTabsService = null;
        Handler handler = this.FlutterError;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.FlutterError = null;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = C.TIME_UNSET;
        this.IPostMessageServiceStubProxy = 0;
        this.ColorUtils = C.TIME_UNSET;
        this.IPostMessageService.clear();
        BaseUrlExclusionList baseUrlExclusionList = this.ToggleMessageCompanion;
        baseUrlExclusionList.ColorUtils.clear();
        baseUrlExclusionList.IsEnabledMessage.clear();
        baseUrlExclusionList.IsEnabledMessageCompanion.clear();
        this.ArtificialStackFrames.ColorUtilsCompanion();
    }
}
