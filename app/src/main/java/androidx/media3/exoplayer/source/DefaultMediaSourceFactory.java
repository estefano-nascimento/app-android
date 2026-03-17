package androidx.media3.exoplayer.source;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.ExternallyLoadedMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.source.SingleSampleMediaSource;
import androidx.media3.exoplayer.source.ads.AdsLoader;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.DefaultExtractorsFactory;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.DefaultSubtitleParserFactory;
import androidx.media3.extractor.text.SubtitleExtractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultMediaSourceFactory implements MediaSourceFactory {
    private float ArtificialStackFrames;
    public final DelegateFactoryLoader ColorUtils;
    private MediaSource.Factory CoroutineDebuggingKt;
    SubtitleParser.Factory FlutterError;
    public DataSource.Factory IsEnabledMessage;
    private AdsLoader.Provider Messages_gKt;
    private ExternalLoader ToggleMessage;
    private long ToggleMessageCompanion;
    private float WakelockPlusApi;
    private long WakelockPlusApiCodec;
    private AdViewProvider WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private LoadErrorHandlingPolicy WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;

    @Deprecated
    public interface AdsLoaderProvider extends AdsLoader.Provider {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
        DelegateFactoryLoader delegateFactoryLoader = this.ColorUtils;
        DrmSessionManagerProvider drmSessionManagerProvider2 = (DrmSessionManagerProvider) Assertions.ColorUtilsCompanion(drmSessionManagerProvider, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        delegateFactoryLoader.ColorUtils = drmSessionManagerProvider2;
        Iterator<MediaSource.Factory> it = delegateFactoryLoader.ToggleMessageCompanion.values().iterator();
        while (it.hasNext()) {
            it.next().ColorUtilsCompanion(drmSessionManagerProvider2);
        }
        return this;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory) {
        DelegateFactoryLoader delegateFactoryLoader = this.ColorUtils;
        CmcdConfiguration.Factory factory2 = (CmcdConfiguration.Factory) Assertions.FlutterError(factory);
        delegateFactoryLoader.IsEnabledMessage = factory2;
        Iterator<MediaSource.Factory> it = delegateFactoryLoader.ToggleMessageCompanion.values().iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(factory2);
        }
        return this;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    @Deprecated
    public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
        this.WakelockPlusApiCompanioncodec2 = z;
        DelegateFactoryLoader delegateFactoryLoader = this.ColorUtils;
        delegateFactoryLoader.WakelockPlusApiCompanion = z;
        delegateFactoryLoader.FlutterError.FlutterError(z);
        Iterator<MediaSource.Factory> it = delegateFactoryLoader.ToggleMessageCompanion.values().iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(z);
        }
        return this;
    }

    public DefaultMediaSourceFactory(Context context) {
        this(new DefaultDataSource.Factory(context));
    }

    public DefaultMediaSourceFactory(Context context, ExtractorsFactory extractorsFactory) {
        this(new DefaultDataSource.Factory(context), extractorsFactory);
    }

    private DefaultMediaSourceFactory(DataSource.Factory factory) {
        this(factory, new DefaultExtractorsFactory());
    }

    private DefaultMediaSourceFactory(DataSource.Factory factory, ExtractorsFactory extractorsFactory) {
        this.IsEnabledMessage = factory;
        DefaultSubtitleParserFactory defaultSubtitleParserFactory = new DefaultSubtitleParserFactory();
        this.FlutterError = defaultSubtitleParserFactory;
        DelegateFactoryLoader delegateFactoryLoader = new DelegateFactoryLoader(extractorsFactory, defaultSubtitleParserFactory);
        this.ColorUtils = delegateFactoryLoader;
        if (factory != delegateFactoryLoader.ColorUtilsCompanion) {
            delegateFactoryLoader.ColorUtilsCompanion = factory;
            delegateFactoryLoader.Messages_gKt.clear();
            delegateFactoryLoader.ToggleMessageCompanion.clear();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = C.TIME_UNSET;
        this.WakelockPlusApiCodec = C.TIME_UNSET;
        this.ToggleMessageCompanion = C.TIME_UNSET;
        this.ArtificialStackFrames = -3.4028235E38f;
        this.WakelockPlusApi = -3.4028235E38f;
        this.WakelockPlusApiCompanioncodec2 = true;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    public final MediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
        Object objOf;
        MediaItem mediaItemColorUtils = mediaItem;
        Assertions.FlutterError(mediaItemColorUtils.IsEnabledMessage);
        String scheme = mediaItemColorUtils.IsEnabledMessage.ToggleMessage.getScheme();
        if (scheme != null && scheme.equals(C.SSAI_SCHEME)) {
            return ((MediaSource.Factory) Assertions.FlutterError(this.CoroutineDebuggingKt)).IsEnabledMessageCompanion(mediaItemColorUtils);
        }
        if (Objects.equals(mediaItemColorUtils.IsEnabledMessage.FlutterError, "application/x-image-uri")) {
            ExternallyLoadedMediaSource.Factory factory = new ExternallyLoadedMediaSource.Factory(Util.ColorUtilsCompanion(mediaItemColorUtils.IsEnabledMessage.IsEnabledMessage), (ExternalLoader) Assertions.FlutterError(this.ToggleMessage));
            return new ExternallyLoadedMediaSource(mediaItem, factory.IsEnabledMessageCompanion, factory.FlutterError, (byte) 0);
        }
        int iIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion(mediaItemColorUtils.IsEnabledMessage.ToggleMessage, mediaItemColorUtils.IsEnabledMessage.FlutterError);
        if (mediaItemColorUtils.IsEnabledMessage.IsEnabledMessage != C.TIME_UNSET) {
            ExtractorsFactory extractorsFactory = this.ColorUtils.FlutterError;
            if (extractorsFactory instanceof DefaultExtractorsFactory) {
                ((DefaultExtractorsFactory) extractorsFactory).ColorUtilsCompanion(1);
            }
        }
        try {
            DelegateFactoryLoader delegateFactoryLoader = this.ColorUtils;
            MediaSource.Factory factory2 = delegateFactoryLoader.ToggleMessageCompanion.get(Integer.valueOf(iIsEnabledMessageCompanion));
            if (factory2 == null) {
                factory2 = delegateFactoryLoader.IsEnabledMessageCompanion(iIsEnabledMessageCompanion).get();
                CmcdConfiguration.Factory factory3 = delegateFactoryLoader.IsEnabledMessage;
                if (factory3 != null) {
                    factory2.IsEnabledMessageCompanion(factory3);
                }
                DrmSessionManagerProvider drmSessionManagerProvider = delegateFactoryLoader.ColorUtils;
                if (drmSessionManagerProvider != null) {
                    factory2.ColorUtilsCompanion(drmSessionManagerProvider);
                }
                LoadErrorHandlingPolicy loadErrorHandlingPolicy = delegateFactoryLoader.IsEnabledMessageCompanion;
                if (loadErrorHandlingPolicy != null) {
                    factory2.ColorUtils(loadErrorHandlingPolicy);
                }
                factory2.ColorUtilsCompanion(delegateFactoryLoader.ToggleMessage);
                factory2.IsEnabledMessageCompanion(delegateFactoryLoader.WakelockPlusApiCompanion);
                delegateFactoryLoader.ToggleMessageCompanion.put(Integer.valueOf(iIsEnabledMessageCompanion), factory2);
            }
            MediaItem.LiveConfiguration.Builder builder = new MediaItem.LiveConfiguration.Builder(mediaItemColorUtils.ColorUtils, (byte) 0);
            if (mediaItemColorUtils.ColorUtils.Messages_gKt == C.TIME_UNSET) {
                builder.IsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            if (mediaItemColorUtils.ColorUtils.FlutterError == -3.4028235E38f) {
                builder.IsEnabledMessageCompanion = this.ArtificialStackFrames;
            }
            if (mediaItemColorUtils.ColorUtils.ColorUtils == -3.4028235E38f) {
                builder.ColorUtilsCompanion = this.WakelockPlusApi;
            }
            if (mediaItemColorUtils.ColorUtils.ColorUtilsCompanion == C.TIME_UNSET) {
                builder.ColorUtils = this.WakelockPlusApiCodec;
            }
            if (mediaItemColorUtils.ColorUtils.IsEnabledMessage == C.TIME_UNSET) {
                builder.FlutterError = this.ToggleMessageCompanion;
            }
            MediaItem.LiveConfiguration liveConfiguration = new MediaItem.LiveConfiguration(builder, (byte) 0);
            if (!liveConfiguration.equals(mediaItemColorUtils.ColorUtils)) {
                MediaItem.Builder builder2 = new MediaItem.Builder(mediaItemColorUtils, (byte) 0);
                builder2.IsEnabledMessageCompanion = new MediaItem.LiveConfiguration.Builder(liveConfiguration, (byte) 0);
                mediaItemColorUtils = builder2.ColorUtils();
            }
            MediaSource mediaSourceIsEnabledMessageCompanion = factory2.IsEnabledMessageCompanion(mediaItemColorUtils);
            ImmutableList<MediaItem.SubtitleConfiguration> immutableList = ((MediaItem.LocalConfiguration) Util.ColorUtilsCompanion(mediaItemColorUtils.IsEnabledMessage)).Messages_gKt;
            if (!immutableList.isEmpty()) {
                MediaSource[] mediaSourceArr = new MediaSource[immutableList.size() + 1];
                mediaSourceArr[0] = mediaSourceIsEnabledMessageCompanion;
                for (int i = 0; i < immutableList.size(); i++) {
                    if (this.WakelockPlusApiCompanioncodec2) {
                        Format.Builder builder3 = new Format.Builder();
                        builder3.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(immutableList.get(i).WakelockPlusApiCompanionExternalSyntheticLambda1);
                        builder3._BOUNDARY = immutableList.get(i).WakelockPlusApiCompanion;
                        builder3.IEngagementSignalsCallbackStub = immutableList.get(i).WakelockPlusApiCodec;
                        builder3.ICustomTabsService_Parcel = immutableList.get(i).WakelockPlusApiCompanionExternalSyntheticLambda0;
                        builder3.CoroutineDebuggingKt = immutableList.get(i).ToggleMessage;
                        builder3.WakelockPlusApiCompanioncodec2 = immutableList.get(i).ToggleMessageCompanion;
                        final Format format = new Format(builder3, (byte) 0);
                        ProgressiveMediaSource.Factory factory4 = new ProgressiveMediaSource.Factory(this.IsEnabledMessage, new ExtractorsFactory() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$$ExternalSyntheticLambda0
                            @Override // androidx.media3.extractor.ExtractorsFactory
                            public final Extractor[] ColorUtils() {
                                DefaultMediaSourceFactory defaultMediaSourceFactory = this.FlutterError;
                                Format format2 = format;
                                Extractor[] extractorArr = new Extractor[1];
                                extractorArr[0] = defaultMediaSourceFactory.FlutterError.ColorUtils(format2) ? new SubtitleExtractor(defaultMediaSourceFactory.FlutterError.IsEnabledMessage(format2), format2) : new DefaultMediaSourceFactory.UnknownSubtitlesExtractor(format2);
                                return extractorArr;
                            }

                            @Override // androidx.media3.extractor.ExtractorsFactory
                            public final /* synthetic */ ExtractorsFactory ColorUtils(SubtitleParser.Factory factory5) {
                                return ExtractorsFactory.CC.ColorUtilsCompanion(this);
                            }

                            @Override // androidx.media3.extractor.ExtractorsFactory
                            public final /* synthetic */ ExtractorsFactory FlutterError(boolean z) {
                                return ExtractorsFactory.CC.ColorUtils(this);
                            }

                            @Override // androidx.media3.extractor.ExtractorsFactory
                            public final /* synthetic */ Extractor[] FlutterError(Uri uri, Map map) {
                                return ExtractorsFactory.CC.IsEnabledMessageCompanion(this);
                            }
                        });
                        LoadErrorHandlingPolicy loadErrorHandlingPolicy2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        if (loadErrorHandlingPolicy2 != null) {
                            factory4.IsEnabledMessage = (LoadErrorHandlingPolicy) Assertions.ColorUtilsCompanion(loadErrorHandlingPolicy2, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
                        }
                        mediaSourceArr[i + 1] = factory4.IsEnabledMessageCompanion(MediaItem.FlutterError(immutableList.get(i).ArtificialStackFrames.toString()));
                    } else {
                        SingleSampleMediaSource.Factory factory5 = new SingleSampleMediaSource.Factory(this.IsEnabledMessage);
                        LoadErrorHandlingPolicy defaultLoadErrorHandlingPolicy = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        if (defaultLoadErrorHandlingPolicy != null) {
                            if (defaultLoadErrorHandlingPolicy == null) {
                                defaultLoadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
                            }
                            factory5.ColorUtils = defaultLoadErrorHandlingPolicy;
                        }
                        mediaSourceArr[i + 1] = new SingleSampleMediaSource(factory5.FlutterError, immutableList.get(i), factory5.IsEnabledMessage, C.TIME_UNSET, factory5.ColorUtils, factory5.IsEnabledMessageCompanion, factory5.ColorUtilsCompanion, (byte) 0);
                    }
                }
                mediaSourceIsEnabledMessageCompanion = new MergingMediaSource(mediaSourceArr);
            }
            MediaSource mediaSource = mediaSourceIsEnabledMessageCompanion;
            MediaSource clippingMediaSource = (mediaItemColorUtils.IsEnabledMessageCompanion.ToggleMessageCompanion == 0 && mediaItemColorUtils.IsEnabledMessageCompanion.ColorUtils == Long.MIN_VALUE && !mediaItemColorUtils.IsEnabledMessageCompanion.WakelockPlusApi) ? mediaSource : new ClippingMediaSource(mediaSource, mediaItemColorUtils.IsEnabledMessageCompanion.ToggleMessageCompanion, mediaItemColorUtils.IsEnabledMessageCompanion.ColorUtils, !mediaItemColorUtils.IsEnabledMessageCompanion.Messages_gKt, mediaItemColorUtils.IsEnabledMessageCompanion.WakelockPlusApiCompanion, mediaItemColorUtils.IsEnabledMessageCompanion.WakelockPlusApi);
            Assertions.FlutterError(mediaItemColorUtils.IsEnabledMessage);
            MediaItem.AdsConfiguration adsConfiguration = mediaItemColorUtils.IsEnabledMessage.ColorUtils;
            if (adsConfiguration == null) {
                return clippingMediaSource;
            }
            AdsLoader.Provider provider = this.Messages_gKt;
            AdViewProvider adViewProvider = this.WakelockPlusApiCompanion;
            if (provider == null || adViewProvider == null) {
                Log.ColorUtils("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return clippingMediaSource;
            }
            AdsLoader adsLoaderIsEnabledMessage = provider.IsEnabledMessage();
            if (adsLoaderIsEnabledMessage == null) {
                Log.ColorUtils("DMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
                return clippingMediaSource;
            }
            DataSpec dataSpec = new DataSpec(adsConfiguration.ColorUtils);
            if (adsConfiguration.ColorUtilsCompanion != null) {
                objOf = adsConfiguration.ColorUtilsCompanion;
            } else {
                objOf = ImmutableList.of((Uri) mediaItemColorUtils.WakelockPlusApi, mediaItemColorUtils.IsEnabledMessage.ToggleMessage, adsConfiguration.ColorUtils);
            }
            return new AdsMediaSource(clippingMediaSource, dataSpec, objOf, this, adsLoaderIsEnabledMessage, adViewProvider);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    public static final class DelegateFactoryLoader {
        DrmSessionManagerProvider ColorUtils;
        public DataSource.Factory ColorUtilsCompanion;
        final ExtractorsFactory FlutterError;
        CmcdConfiguration.Factory IsEnabledMessage;
        LoadErrorHandlingPolicy IsEnabledMessageCompanion;
        SubtitleParser.Factory ToggleMessage;
        public final Map<Integer, Supplier<MediaSource.Factory>> Messages_gKt = new HashMap();
        public final Map<Integer, MediaSource.Factory> ToggleMessageCompanion = new HashMap();
        boolean WakelockPlusApiCompanion = true;

        public DelegateFactoryLoader(ExtractorsFactory extractorsFactory, SubtitleParser.Factory factory) {
            this.FlutterError = extractorsFactory;
            this.ToggleMessage = factory;
        }

        final Supplier<MediaSource.Factory> IsEnabledMessage(int i) {
            try {
                return IsEnabledMessageCompanion(i);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }

        final Supplier<MediaSource.Factory> IsEnabledMessageCompanion(int i) throws ClassNotFoundException {
            Supplier<MediaSource.Factory> supplier;
            Supplier<MediaSource.Factory> supplier2;
            Supplier<MediaSource.Factory> supplier3 = this.Messages_gKt.get(Integer.valueOf(i));
            if (supplier3 != null) {
                return supplier3;
            }
            final DataSource.Factory factory = (DataSource.Factory) Assertions.FlutterError(this.ColorUtilsCompanion);
            if (i == 0) {
                final Class<? extends U> clsAsSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda0
                    @Override // com.google.common.base.Supplier
                    public final Object get() {
                        return DefaultMediaSourceFactory.FlutterError(clsAsSubclass, factory);
                    }
                };
            } else if (i == 1) {
                final Class<? extends U> clsAsSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda1
                    @Override // com.google.common.base.Supplier
                    public final Object get() {
                        return DefaultMediaSourceFactory.FlutterError(clsAsSubclass2, factory);
                    }
                };
            } else if (i == 2) {
                final Class<? extends U> clsAsSubclass3 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda2
                    @Override // com.google.common.base.Supplier
                    public final Object get() {
                        return DefaultMediaSourceFactory.FlutterError(clsAsSubclass3, factory);
                    }
                };
            } else {
                if (i == 3) {
                    final Class<? extends U> clsAsSubclass4 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(MediaSource.Factory.class);
                    supplier2 = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda3
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return DefaultMediaSourceFactory.FlutterError(clsAsSubclass4);
                        }
                    };
                } else if (i == 4) {
                    supplier2 = new Supplier() { // from class: androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda4
                        @Override // com.google.common.base.Supplier
                        public final Object get() {
                            return new ProgressiveMediaSource.Factory(factory, this.FlutterError.FlutterError);
                        }
                    };
                } else {
                    StringBuilder sb = new StringBuilder("Unrecognized contentType: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
                this.Messages_gKt.put(Integer.valueOf(i), supplier2);
                return supplier2;
            }
            supplier2 = supplier;
            this.Messages_gKt.put(Integer.valueOf(i), supplier2);
            return supplier2;
        }
    }

    static final class UnknownSubtitlesExtractor implements Extractor {
        private final Format ColorUtils;

        @Override // androidx.media3.extractor.Extractor
        public final void ColorUtils(long j, long j2) {
        }

        @Override // androidx.media3.extractor.Extractor
        public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) {
            return true;
        }

        @Override // androidx.media3.extractor.Extractor
        public final void E_() {
        }

        public UnknownSubtitlesExtractor(Format format) {
            this.ColorUtils = format;
        }

        @Override // androidx.media3.extractor.Extractor
        public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
            TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(0, 3);
            extractorOutput.IsEnabledMessageCompanion(new SeekMap.Unseekable(C.TIME_UNSET));
            extractorOutput.ColorUtilsCompanion();
            Format.Builder builder = new Format.Builder(this.ColorUtils, (byte) 0);
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.TEXT_UNKNOWN);
            builder.ColorUtilsCompanion = this.ColorUtils.MediaBrowserCompatApi21Impl;
            trackOutputIsEnabledMessage.ColorUtilsCompanion(new Format(builder, (byte) 0));
        }

        @Override // androidx.media3.extractor.Extractor
        public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
            return extractorInput.FlutterError(Integer.MAX_VALUE) == -1 ? -1 : 0;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaSource.Factory FlutterError(Class<? extends MediaSource.Factory> cls, DataSource.Factory factory) {
        try {
            return cls.getConstructor(DataSource.Factory.class).newInstance(factory);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaSource.Factory FlutterError(Class<? extends MediaSource.Factory> cls) {
        try {
            return cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    public final int[] IsEnabledMessageCompanion() {
        DelegateFactoryLoader delegateFactoryLoader = this.ColorUtils;
        delegateFactoryLoader.IsEnabledMessage(0);
        delegateFactoryLoader.IsEnabledMessage(1);
        delegateFactoryLoader.IsEnabledMessage(2);
        delegateFactoryLoader.IsEnabledMessage(3);
        delegateFactoryLoader.IsEnabledMessage(4);
        return Ints.toArray(delegateFactoryLoader.Messages_gKt.keySet());
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    public final /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (LoadErrorHandlingPolicy) Assertions.ColorUtilsCompanion(loadErrorHandlingPolicy, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        DelegateFactoryLoader delegateFactoryLoader = this.ColorUtils;
        delegateFactoryLoader.IsEnabledMessageCompanion = loadErrorHandlingPolicy;
        Iterator<MediaSource.Factory> it = delegateFactoryLoader.ToggleMessageCompanion.values().iterator();
        while (it.hasNext()) {
            it.next().ColorUtils(loadErrorHandlingPolicy);
        }
        return this;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource.Factory
    public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
        this.FlutterError = (SubtitleParser.Factory) Assertions.FlutterError(factory);
        DelegateFactoryLoader delegateFactoryLoader = this.ColorUtils;
        delegateFactoryLoader.ToggleMessage = factory;
        delegateFactoryLoader.FlutterError.ColorUtils(factory);
        Iterator<MediaSource.Factory> it = delegateFactoryLoader.ToggleMessageCompanion.values().iterator();
        while (it.hasNext()) {
            it.next().ColorUtilsCompanion(factory);
        }
        return this;
    }
}
