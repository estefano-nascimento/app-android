package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DefaultLivePlaybackSpeedControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.extractor.DefaultExtractorsFactory;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Function;
import com.google.common.base.Supplier;

/* JADX INFO: loaded from: classes6.dex */
public interface ExoPlayer extends Player {

    @Deprecated
    public interface AudioComponent {
    }

    public interface AudioOffloadListener {

        /* JADX INFO: renamed from: androidx.media3.exoplayer.ExoPlayer$AudioOffloadListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void ColorUtils() {
            }
        }

        void ColorUtils();

        void IsEnabledMessageCompanion();
    }

    @Deprecated
    public interface DeviceComponent {
    }

    @Deprecated
    public interface TextComponent {
    }

    @Deprecated
    public interface VideoComponent {
    }

    void ColorUtils(boolean z);

    DecoderCounters IEngagementSignalsCallbackStub();

    Format IPostMessageServiceStub();

    DecoderCounters IPostMessageServiceStubProxy();

    void IPostMessageService_Parcel();

    Format ITrustedWebActivityCallback();

    int ITrustedWebActivityCallbackDefault();

    void IsEnabledMessage(MediaSource mediaSource);

    public static class PreloadConfiguration {
        public static final PreloadConfiguration ColorUtilsCompanion = new PreloadConfiguration();
        public final long ColorUtils = C.TIME_UNSET;

        private PreloadConfiguration() {
        }
    }

    public static final class Builder {
        public LivePlaybackSpeedControl ArtificialStackFrames;
        Clock ColorUtils;
        AudioAttributes ColorUtilsCompanion;
        Looper CoroutineDebuggingKt;
        Supplier<BandwidthMeter> FlutterError;
        boolean ICustomTabsCallback;
        long ICustomTabsCallbackDefault;
        int ICustomTabsCallbackStub;
        Supplier<RenderersFactory> ICustomTabsCallbackStubProxy;
        long ICustomTabsCallback_Parcel;
        PriorityTaskManager ICustomTabsService;
        long ICustomTabsServiceDefault;
        boolean ICustomTabsServiceStub;
        SeekParameters ICustomTabsServiceStubProxy;
        Supplier<TrackSelector> ICustomTabsService_Parcel;
        boolean IEngagementSignalsCallback;
        long IEngagementSignalsCallbackDefault;
        boolean IEngagementSignalsCallbackStub;
        int IEngagementSignalsCallbackStubProxy;
        int IEngagementSignalsCallback_Parcel;
        int IPostMessageService;
        boolean IPostMessageServiceDefault;
        public boolean IsEnabledMessage;
        Function<Clock, AnalyticsCollector> IsEnabledMessageCompanion;
        final Context Messages_gKt;
        long ToggleMessage;
        boolean ToggleMessageCompanion;
        long WakelockPlusApi;
        boolean WakelockPlusApiCodec;
        boolean WakelockPlusApiCompanion;
        public Supplier<LoadControl> WakelockPlusApiCompanionExternalSyntheticLambda0;
        Looper WakelockPlusApiCompanionExternalSyntheticLambda1;
        boolean WakelockPlusApiCompanioncodec2;
        String _BOUNDARY;
        public Supplier<MediaSource.Factory> _CREATION;

        static /* synthetic */ LoadControl ColorUtils(LoadControl loadControl) {
            return loadControl;
        }

        static /* synthetic */ RenderersFactory ColorUtils(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        static /* synthetic */ AnalyticsCollector ColorUtils(AnalyticsCollector analyticsCollector) {
            return analyticsCollector;
        }

        static /* synthetic */ RenderersFactory ColorUtilsCompanion(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        static /* synthetic */ MediaSource.Factory ColorUtilsCompanion(MediaSource.Factory factory) {
            return factory;
        }

        static /* synthetic */ BandwidthMeter ColorUtilsCompanion(BandwidthMeter bandwidthMeter) {
            return bandwidthMeter;
        }

        static /* synthetic */ LoadControl FlutterError(LoadControl loadControl) {
            return loadControl;
        }

        static /* synthetic */ RenderersFactory FlutterError(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        static /* synthetic */ MediaSource.Factory FlutterError(MediaSource.Factory factory) {
            return factory;
        }

        static /* synthetic */ BandwidthMeter FlutterError(BandwidthMeter bandwidthMeter) {
            return bandwidthMeter;
        }

        static /* synthetic */ MediaSource.Factory IsEnabledMessage(MediaSource.Factory factory) {
            return factory;
        }

        static /* synthetic */ TrackSelector IsEnabledMessage(TrackSelector trackSelector) {
            return trackSelector;
        }

        static /* synthetic */ RenderersFactory IsEnabledMessageCompanion(RenderersFactory renderersFactory) {
            return renderersFactory;
        }

        static /* synthetic */ AnalyticsCollector IsEnabledMessageCompanion(AnalyticsCollector analyticsCollector) {
            return analyticsCollector;
        }

        static /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(MediaSource.Factory factory) {
            return factory;
        }

        static /* synthetic */ TrackSelector IsEnabledMessageCompanion(TrackSelector trackSelector) {
            return trackSelector;
        }

        public Builder(final Context context) {
            this(context, new Supplier() { // from class: androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda11
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return ExoPlayer.Builder.ColorUtils(context);
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda16
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return ExoPlayer.Builder.IsEnabledMessageCompanion(context);
                }
            });
        }

        static /* synthetic */ RenderersFactory ColorUtils(Context context) {
            return new DefaultRenderersFactory(context);
        }

        static /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(Context context) {
            return new DefaultMediaSourceFactory(context, new DefaultExtractorsFactory());
        }

        static /* synthetic */ MediaSource.Factory ColorUtilsCompanion(Context context) {
            return new DefaultMediaSourceFactory(context, new DefaultExtractorsFactory());
        }

        static /* synthetic */ RenderersFactory ToggleMessageCompanion(Context context) {
            return new DefaultRenderersFactory(context);
        }

        private Builder(final Context context, Supplier<RenderersFactory> supplier, Supplier<MediaSource.Factory> supplier2) {
            this(context, supplier, supplier2, new Supplier() { // from class: androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda9
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return ExoPlayer.Builder.IsEnabledMessage(context);
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda10
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return new DefaultLoadControl();
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda12
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return DefaultBandwidthMeter.ColorUtilsCompanion(context);
                }
            }, new Function() { // from class: androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda13
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return new DefaultAnalyticsCollector((Clock) obj);
                }
            });
        }

        static /* synthetic */ TrackSelector IsEnabledMessage(Context context) {
            return new DefaultTrackSelector(context);
        }

        private Builder(Context context, Supplier<RenderersFactory> supplier, Supplier<MediaSource.Factory> supplier2, Supplier<TrackSelector> supplier3, Supplier<LoadControl> supplier4, Supplier<BandwidthMeter> supplier5, Function<Clock, AnalyticsCollector> function) {
            this.Messages_gKt = (Context) Assertions.FlutterError(context);
            this.ICustomTabsCallbackStubProxy = supplier;
            this._CREATION = supplier2;
            this.ICustomTabsService_Parcel = supplier3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = supplier4;
            this.FlutterError = supplier5;
            this.IsEnabledMessageCompanion = function;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Util.ColorUtils();
            this.ColorUtilsCompanion = AudioAttributes.IsEnabledMessageCompanion;
            this.IEngagementSignalsCallback_Parcel = 0;
            this.IPostMessageService = 1;
            this.IEngagementSignalsCallbackStubProxy = 0;
            this.IEngagementSignalsCallbackStub = true;
            this.ICustomTabsServiceStubProxy = SeekParameters.FlutterError;
            this.ICustomTabsServiceDefault = 5000L;
            this.IEngagementSignalsCallbackDefault = C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
            this.ICustomTabsCallbackDefault = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            this.ArtificialStackFrames = new DefaultLivePlaybackSpeedControl.Builder().FlutterError();
            this.ColorUtils = Clock.ColorUtilsCompanion;
            this.ICustomTabsCallback_Parcel = 500L;
            this.ToggleMessage = com.appsamurai.storyly.exoplayer2.core.ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
            this.IPostMessageServiceDefault = true;
            this._BOUNDARY = "";
            this.ICustomTabsCallbackStub = -1000;
        }
    }
}
