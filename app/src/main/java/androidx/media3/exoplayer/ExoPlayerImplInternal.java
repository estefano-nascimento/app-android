package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DefaultMediaClock;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.MediaPeriodHolder;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.PlayerMessage;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.Callback, TrackSelector.InvalidationListener, MediaSourceList.MediaSourceListInfoRefreshListener, DefaultMediaClock.PlaybackParametersListener, PlayerMessage.Sender {
    private static final long ColorUtils = Util.ColorUtils(RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
    private boolean ArtificialStackFrames;
    final HandlerWrapper ColorUtilsCompanion;
    private final LoadControl CoroutineDebuggingKt;
    boolean FlutterError;
    private final DefaultMediaClock ICustomTabsCallbackDefault;
    private SeekPosition ICustomTabsCallbackStub;
    private int ICustomTabsCallbackStubProxy;
    private boolean ICustomTabsCallback_Parcel;
    private final MediaSourceList ICustomTabsService;
    private boolean ICustomTabsServiceDefault;
    private ExoPlaybackException ICustomTabsServiceStub;
    private PlaybackInfo ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private final Timeline.Period IEngagementSignalsCallback;
    private final ArrayList<PendingMessageInfo> IEngagementSignalsCallbackDefault;
    private PlaybackInfoUpdate IEngagementSignalsCallbackStub;
    private ExoPlayer.PreloadConfiguration IEngagementSignalsCallback_Parcel;
    private final TrackSelector INotificationSideChannel;
    private SeekParameters INotificationSideChannelDefault;
    private final PlayerId IPostMessageService;
    private final PlaybackInfoUpdateListener IPostMessageServiceDefault;
    private final MediaPeriodQueue IPostMessageServiceStub;
    private long IPostMessageServiceStubProxy;
    private final RendererCapabilities[] IPostMessageService_Parcel;
    private final long ITrustedWebActivityCallback;
    private long ITrustedWebActivityCallbackDefault;
    private int ITrustedWebActivityCallbackStub;
    private final Renderer[] ITrustedWebActivityCallbackStubProxy;
    private final boolean ITrustedWebActivityCallback_Parcel;
    private boolean ITrustedWebActivityService;
    private final Set<Renderer> ITrustedWebActivityServiceDefault;
    private final Timeline.Window ITrustedWebActivityServiceStub;
    private boolean ITrustedWebActivityServiceStubProxy;
    private boolean ITrustedWebActivityService_Parcel;
    long IsEnabledMessage;
    final Looper IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private final BandwidthMeter ToggleMessage;
    private final long ToggleMessageCompanion;
    private final Clock WakelockPlusApi;
    private final HandlerThread WakelockPlusApiCodec;
    private final boolean WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final TrackSelectorResult WakelockPlusApiCompanioncodec2;
    private final LivePlaybackSpeedControl _BOUNDARY;
    private long IEngagementSignalsCallbackStubProxy = C.TIME_UNSET;
    private long _CREATION = C.TIME_UNSET;
    private Timeline ICustomTabsCallback = Timeline.ColorUtilsCompanion;

    static class MoveMediaItemsMessage {
        public final ShuffleOrder ColorUtilsCompanion;
        public final int FlutterError;
        public final int IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
    }

    public interface PlaybackInfoUpdateListener {
        void ColorUtilsCompanion(PlaybackInfoUpdate playbackInfoUpdate);
    }

    static /* synthetic */ boolean ColorUtils(ExoPlayerImplInternal exoPlayerImplInternal) {
        exoPlayerImplInternal.ITrustedWebActivityService = true;
        return true;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
        this.ColorUtilsCompanion.IsEnabledMessage(9, (MediaPeriod) sequenceableLoader).ColorUtils();
    }

    public static final class PlaybackInfoUpdate {
        public int ColorUtils;
        private boolean ColorUtilsCompanion;
        public PlaybackInfo FlutterError;
        public boolean IsEnabledMessage;
        public int IsEnabledMessageCompanion;

        public PlaybackInfoUpdate(PlaybackInfo playbackInfo) {
            this.FlutterError = playbackInfo;
        }

        public final void IsEnabledMessageCompanion(int i) {
            if (this.IsEnabledMessage && this.ColorUtils != 5) {
                Assertions.ColorUtilsCompanion(i == 5);
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessage = true;
            this.ColorUtils = i;
        }

        public final void ColorUtils(PlaybackInfo playbackInfo) {
            this.ColorUtilsCompanion |= this.FlutterError != playbackInfo;
            this.FlutterError = playbackInfo;
        }

        public final void ColorUtils(int i) {
            this.ColorUtilsCompanion |= i > 0;
            this.IsEnabledMessageCompanion += i;
        }
    }

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector trackSelector, TrackSelectorResult trackSelectorResult, LoadControl loadControl, BandwidthMeter bandwidthMeter, int i, boolean z, AnalyticsCollector analyticsCollector, SeekParameters seekParameters, LivePlaybackSpeedControl livePlaybackSpeedControl, long j, boolean z2, boolean z3, Looper looper, Clock clock, PlaybackInfoUpdateListener playbackInfoUpdateListener, PlayerId playerId, Looper looper2, ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.IPostMessageServiceDefault = playbackInfoUpdateListener;
        this.ITrustedWebActivityCallbackStubProxy = rendererArr;
        this.INotificationSideChannel = trackSelector;
        this.WakelockPlusApiCompanioncodec2 = trackSelectorResult;
        this.CoroutineDebuggingKt = loadControl;
        this.ToggleMessage = bandwidthMeter;
        this.ITrustedWebActivityCallbackStub = i;
        this.ITrustedWebActivityServiceStubProxy = z;
        this.INotificationSideChannelDefault = seekParameters;
        this._BOUNDARY = livePlaybackSpeedControl;
        this.ITrustedWebActivityCallback = j;
        this.IsEnabledMessage = j;
        this.ICustomTabsCallback_Parcel = z2;
        this.WakelockPlusApiCompanion = z3;
        this.WakelockPlusApi = clock;
        this.IPostMessageService = playerId;
        this.IEngagementSignalsCallback_Parcel = preloadConfiguration;
        this.ToggleMessageCompanion = loadControl.FlutterError();
        this.ITrustedWebActivityCallback_Parcel = loadControl.IsEnabledMessageCompanion();
        PlaybackInfo playbackInfoIsEnabledMessage = PlaybackInfo.IsEnabledMessage(trackSelectorResult);
        this.ICustomTabsServiceStubProxy = playbackInfoIsEnabledMessage;
        this.IEngagementSignalsCallbackStub = new PlaybackInfoUpdate(playbackInfoIsEnabledMessage);
        this.IPostMessageService_Parcel = new RendererCapabilities[rendererArr.length];
        RendererCapabilities.Listener listenerIsEnabledMessageCompanion = trackSelector.IsEnabledMessageCompanion();
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            rendererArr[i2].IsEnabledMessage(i2, playerId, clock);
            this.IPostMessageService_Parcel[i2] = rendererArr[i2].IsEnabledMessage();
            if (listenerIsEnabledMessageCompanion != null) {
                this.IPostMessageService_Parcel[i2].FlutterError(listenerIsEnabledMessageCompanion);
            }
        }
        this.ICustomTabsCallbackDefault = new DefaultMediaClock(this, clock);
        this.IEngagementSignalsCallbackDefault = new ArrayList<>();
        this.ITrustedWebActivityServiceDefault = Sets.newIdentityHashSet();
        this.ITrustedWebActivityServiceStub = new Timeline.Window();
        this.IEngagementSignalsCallback = new Timeline.Period();
        trackSelector.IsEnabledMessageCompanion = this;
        trackSelector.FlutterError = bandwidthMeter;
        this.Messages_gKt = true;
        HandlerWrapper handlerWrapperFlutterError = clock.FlutterError(looper, null);
        this.IPostMessageServiceStub = new MediaPeriodQueue(analyticsCollector, handlerWrapperFlutterError, new MediaPeriodHolder.Factory() { // from class: androidx.media3.exoplayer.ExoPlayerImplInternal$$ExternalSyntheticLambda3
            @Override // androidx.media3.exoplayer.MediaPeriodHolder.Factory
            public final MediaPeriodHolder ColorUtilsCompanion(MediaPeriodInfo mediaPeriodInfo, long j2) {
                return ExoPlayerImplInternal.ColorUtils(this.IsEnabledMessage, mediaPeriodInfo, j2);
            }
        }, preloadConfiguration);
        this.ICustomTabsService = new MediaSourceList(this, analyticsCollector, handlerWrapperFlutterError, playerId);
        if (looper2 != null) {
            this.WakelockPlusApiCodec = null;
            this.IsEnabledMessageCompanion = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.WakelockPlusApiCodec = handlerThread;
            handlerThread.start();
            this.IsEnabledMessageCompanion = handlerThread.getLooper();
        }
        this.ColorUtilsCompanion = clock.FlutterError(this.IsEnabledMessageCompanion, this);
    }

    @Override // androidx.media3.exoplayer.PlayerMessage.Sender
    public final void FlutterError(PlayerMessage playerMessage) {
        synchronized (this) {
            if (!this.FlutterError && this.IsEnabledMessageCompanion.getThread().isAlive()) {
                this.ColorUtilsCompanion.IsEnabledMessage(14, playerMessage).ColorUtils();
                return;
            }
            Log.ColorUtils("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            synchronized (playerMessage) {
                playerMessage.FlutterError = playerMessage.FlutterError;
                playerMessage.IsEnabledMessage = true;
                playerMessage.notifyAll();
            }
        }
    }

    public final boolean IsEnabledMessageCompanion() {
        boolean z;
        synchronized (this) {
            if (!this.FlutterError && this.IsEnabledMessageCompanion.getThread().isAlive()) {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(7);
                Supplier supplier = new Supplier() { // from class: androidx.media3.exoplayer.ExoPlayerImplInternal$$ExternalSyntheticLambda0
                    @Override // com.google.common.base.Supplier
                    public final Object get() {
                        return Boolean.valueOf(this.FlutterError.FlutterError);
                    }
                };
                long j = this.ITrustedWebActivityCallback;
                synchronized (this) {
                    long jFlutterError = this.WakelockPlusApi.FlutterError();
                    boolean z2 = false;
                    long jFlutterError2 = j;
                    while (!((Boolean) supplier.get()).booleanValue() && jFlutterError2 > 0) {
                        try {
                            wait(jFlutterError2);
                        } catch (InterruptedException unused) {
                            z2 = true;
                        }
                        jFlutterError2 = (jFlutterError + j) - this.WakelockPlusApi.FlutterError();
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    z = this.FlutterError;
                }
                return z;
            }
            return true;
        }
    }

    @Override // androidx.media3.exoplayer.MediaSourceList.MediaSourceListInfoRefreshListener
    public final void ColorUtilsCompanion() {
        this.ColorUtilsCompanion.ColorUtils(2);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(22);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
        this.ColorUtilsCompanion.IsEnabledMessage(8, mediaPeriod).ColorUtils();
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.InvalidationListener
    public final void IsEnabledMessage() {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(10);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector.InvalidationListener
    public final void ColorUtils() {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(26);
    }

    @Override // androidx.media3.exoplayer.DefaultMediaClock.PlaybackParametersListener
    public final void ColorUtils(PlaybackParameters playbackParameters) {
        this.ColorUtilsCompanion.IsEnabledMessage(16, playbackParameters).ColorUtils();
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x04a4 A[Catch: all -> 0x055b, TryCatch #11 {all -> 0x055b, blocks: (B:191:0x049a, B:193:0x04a4, B:195:0x04a9, B:197:0x04b0, B:198:0x04b4, B:200:0x04bb, B:202:0x04c5, B:204:0x04cb, B:208:0x04d5, B:210:0x04df, B:212:0x04f1, B:214:0x04f8, B:216:0x04ff, B:223:0x0519, B:227:0x0523), top: B:317:0x049a }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04a7  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMessage(android.os.Message r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1760
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.handleMessage(android.os.Message):boolean");
    }

    private void IsEnabledMessage(IOException iOException, int i) {
        ExoPlaybackException exoPlaybackExceptionIsEnabledMessageCompanion = ExoPlaybackException.IsEnabledMessageCompanion(iOException, i);
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        if (mediaPeriodHolder != null) {
            exoPlaybackExceptionIsEnabledMessageCompanion = exoPlaybackExceptionIsEnabledMessageCompanion.IsEnabledMessageCompanion(mediaPeriodHolder.FlutterError.ColorUtils);
        }
        Log.ColorUtilsCompanion("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionIsEnabledMessageCompanion);
        ColorUtilsCompanion(false, false);
        this.ICustomTabsServiceStubProxy = this.ICustomTabsServiceStubProxy.ColorUtils(exoPlaybackExceptionIsEnabledMessageCompanion);
    }

    private void ColorUtilsCompanion(int i) {
        if (this.ICustomTabsServiceStubProxy.WakelockPlusApi != i) {
            if (i != 2) {
                this.IEngagementSignalsCallbackStubProxy = C.TIME_UNSET;
            }
            this.ICustomTabsServiceStubProxy = this.ICustomTabsServiceStubProxy.ColorUtilsCompanion(i);
        }
    }

    private void Messages_gKt() {
        this.IEngagementSignalsCallbackStub.ColorUtils(this.ICustomTabsServiceStubProxy);
        if (this.IEngagementSignalsCallbackStub.ColorUtilsCompanion) {
            this.IPostMessageServiceDefault.ColorUtilsCompanion(this.IEngagementSignalsCallbackStub);
            this.IEngagementSignalsCallbackStub = new PlaybackInfoUpdate(this.ICustomTabsServiceStubProxy);
        }
    }

    private void ColorUtils(boolean z, int i, boolean z2, int i2) throws ExoPlaybackException {
        this.IEngagementSignalsCallbackStub.ColorUtils(z2 ? 1 : 0);
        this.ICustomTabsServiceStubProxy = this.ICustomTabsServiceStubProxy.IsEnabledMessageCompanion(z, i2, i);
        ColorUtils(false, false);
        IsEnabledMessage(z);
        if (!this.ICustomTabsServiceStubProxy.Messages_gKt || this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanioncodec2 != 0) {
            _BOUNDARY();
            CoroutineDebuggingKt();
        } else if (this.ICustomTabsServiceStubProxy.WakelockPlusApi == 3) {
            this.ICustomTabsCallbackDefault.ColorUtils();
            ICustomTabsCallback();
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(2);
        } else if (this.ICustomTabsServiceStubProxy.WakelockPlusApi == 2) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(2);
        }
    }

    private void FlutterError(boolean z) {
        if (z == this.ICustomTabsServiceDefault) {
            return;
        }
        this.ICustomTabsServiceDefault = z;
        if (z || !this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            return;
        }
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(2);
    }

    private void _BOUNDARY() throws ExoPlaybackException {
        this.ICustomTabsCallbackDefault.IsEnabledMessage();
        for (Renderer renderer : this.ITrustedWebActivityCallbackStubProxy) {
            if (renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() != 0 && renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() == 2) {
                renderer.ICustomTabsServiceStub();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x034d A[EDGE_INSN: B:449:0x034d->B:184:0x034d BREAK  A[LOOP:6: B:162:0x02ea->B:183:0x034a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError() throws androidx.media3.exoplayer.ExoPlaybackException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1894
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.FlutterError():void");
    }

    private long IsEnabledMessage(Timeline timeline, Object obj, long j) {
        timeline.IsEnabledMessageCompanion(timeline.ColorUtils(obj, this.IEngagementSignalsCallback).Messages_gKt, this.ITrustedWebActivityServiceStub, 0L);
        return (this.ITrustedWebActivityServiceStub.ICustomTabsCallbackDefault == C.TIME_UNSET || this.ITrustedWebActivityServiceStub.ToggleMessage == null || !this.ITrustedWebActivityServiceStub.WakelockPlusApi) ? C.TIME_UNSET : Util.ColorUtilsCompanion(Util.FlutterError(this.ITrustedWebActivityServiceStub.ColorUtilsCompanion) - this.ITrustedWebActivityServiceStub.ICustomTabsCallbackDefault) - (j + this.IEngagementSignalsCallback.IsEnabledMessage);
    }

    private void ColorUtilsCompanion(long j) {
        long jMin = (this.ICustomTabsServiceStubProxy.WakelockPlusApi != 3 || (!this.WakelockPlusApiCompanion && this.ICustomTabsServiceStubProxy.Messages_gKt && this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanioncodec2 == 0)) ? ColorUtils : 1000L;
        if (this.WakelockPlusApiCompanion && this.ICustomTabsServiceStubProxy.Messages_gKt && this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanioncodec2 == 0) {
            for (Renderer renderer : this.ITrustedWebActivityCallbackStubProxy) {
                if (renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() != 0) {
                    jMin = Math.min(jMin, Util.ColorUtils(renderer.ColorUtils(this.IPostMessageServiceStubProxy, this.ITrustedWebActivityCallbackDefault)));
                }
            }
        }
        this.ColorUtilsCompanion.IsEnabledMessage(j + jMin);
    }

    private long ColorUtils(MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z, boolean z2) throws ExoPlaybackException {
        _BOUNDARY();
        ColorUtils(false, true);
        if (z2 || this.ICustomTabsServiceStubProxy.WakelockPlusApi == 3) {
            ColorUtilsCompanion(2);
        }
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodHolder;
        while (mediaPeriodHolder2 != null && !mediaPeriodId.equals(mediaPeriodHolder2.FlutterError.ColorUtils)) {
            mediaPeriodHolder2 = mediaPeriodHolder2.ColorUtils;
        }
        if (z || mediaPeriodHolder != mediaPeriodHolder2 || (mediaPeriodHolder2 != null && mediaPeriodHolder2.ToggleMessageCompanion + j < 0)) {
            for (Renderer renderer : this.ITrustedWebActivityCallbackStubProxy) {
                FlutterError(renderer);
            }
            if (mediaPeriodHolder2 != null) {
                while (this.IPostMessageServiceStub.ToggleMessageCompanion != mediaPeriodHolder2) {
                    this.IPostMessageServiceStub.ColorUtilsCompanion();
                }
                this.IPostMessageServiceStub.IsEnabledMessageCompanion(mediaPeriodHolder2);
                mediaPeriodHolder2.ToggleMessageCompanion = com.appsamurai.storyly.exoplayer2.core.MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US;
                WakelockPlusApi();
            }
        }
        if (mediaPeriodHolder2 != null) {
            this.IPostMessageServiceStub.IsEnabledMessageCompanion(mediaPeriodHolder2);
            if (!mediaPeriodHolder2.WakelockPlusApi) {
                mediaPeriodHolder2.FlutterError = mediaPeriodHolder2.FlutterError.IsEnabledMessageCompanion(j);
            } else if (mediaPeriodHolder2.IsEnabledMessageCompanion) {
                long jIsEnabledMessage = mediaPeriodHolder2.IsEnabledMessage.IsEnabledMessage(j);
                mediaPeriodHolder2.IsEnabledMessage.ColorUtilsCompanion(jIsEnabledMessage - this.ToggleMessageCompanion, this.ITrustedWebActivityCallback_Parcel);
                j = jIsEnabledMessage;
            }
            IsEnabledMessage(j);
            ToggleMessage();
        } else {
            this.IPostMessageServiceStub.IsEnabledMessageCompanion();
            IsEnabledMessage(j);
        }
        ColorUtilsCompanion(false);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(2);
        return j;
    }

    private void ColorUtilsCompanion(boolean z, AtomicBoolean atomicBoolean) {
        if (this.ArtificialStackFrames != z) {
            this.ArtificialStackFrames = z;
            if (!z) {
                for (Renderer renderer : this.ITrustedWebActivityCallbackStubProxy) {
                    if (renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() == 0 && this.ITrustedWebActivityServiceDefault.remove(renderer)) {
                        renderer.IEngagementSignalsCallback();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private void ColorUtilsCompanion(boolean z, boolean z2) {
        ColorUtils(z || !this.ArtificialStackFrames, false, true, false);
        this.IEngagementSignalsCallbackStub.ColorUtils(z2 ? 1 : 0);
        this.CoroutineDebuggingKt.FlutterError(this.IPostMessageService);
        ColorUtilsCompanion(1);
    }

    private void ArtificialStackFrames() {
        try {
            ColorUtils(true, false, true, false);
            for (int i = 0; i < this.ITrustedWebActivityCallbackStubProxy.length; i++) {
                this.IPostMessageService_Parcel[i].ColorUtils();
                this.ITrustedWebActivityCallbackStubProxy[i].ICustomTabsService_Parcel();
            }
            this.CoroutineDebuggingKt.IsEnabledMessage(this.IPostMessageService);
            ColorUtilsCompanion(1);
            HandlerThread handlerThread = this.WakelockPlusApiCodec;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.FlutterError = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.WakelockPlusApiCodec;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.FlutterError = true;
                notifyAll();
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2 A[PHI: r3
      0x00f2: PHI (r3v3 androidx.media3.common.Timeline) = 
      (r3v2 androidx.media3.common.Timeline)
      (r3v2 androidx.media3.common.Timeline)
      (r3v15 androidx.media3.common.Timeline)
      (r3v15 androidx.media3.common.Timeline)
     binds: [B:34:0x00b6, B:36:0x00ba, B:38:0x00cc, B:40:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtils(boolean r37, boolean r38, boolean r39, boolean r40) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.ColorUtils(boolean, boolean, boolean, boolean):void");
    }

    static void IsEnabledMessageCompanion(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.ColorUtilsCompanion()) {
            return;
        }
        try {
            playerMessage.ToggleMessage.FlutterError(playerMessage.ArtificialStackFrames, playerMessage.WakelockPlusApiCompanion);
            synchronized (playerMessage) {
                playerMessage.FlutterError |= true;
                playerMessage.IsEnabledMessage = true;
                playerMessage.notifyAll();
            }
        } catch (Throwable th) {
            synchronized (playerMessage) {
                playerMessage.FlutterError |= true;
                playerMessage.IsEnabledMessage = true;
                playerMessage.notifyAll();
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x007c, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(long r8, long r10) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.ColorUtilsCompanion(long, long):void");
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda1() throws ExoPlaybackException {
        PlaybackParameters playbackParametersX_;
        DefaultMediaClock defaultMediaClock = this.ICustomTabsCallbackDefault;
        MediaClock mediaClock = defaultMediaClock.ColorUtilsCompanion;
        if (mediaClock == null) {
            playbackParametersX_ = defaultMediaClock.FlutterError.IsEnabledMessage;
        } else {
            playbackParametersX_ = mediaClock.x_();
        }
        float f = playbackParametersX_.FlutterError;
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        MediaPeriodHolder mediaPeriodHolder2 = this.IPostMessageServiceStub.WakelockPlusApiCompanion;
        TrackSelectorResult trackSelectorResult = null;
        boolean z = true;
        for (MediaPeriodHolder mediaPeriodHolder3 = mediaPeriodHolder; mediaPeriodHolder3 != null && mediaPeriodHolder3.WakelockPlusApi; mediaPeriodHolder3 = mediaPeriodHolder3.ColorUtils) {
            TrackSelectorResult trackSelectorResultFlutterError = mediaPeriodHolder3.FlutterError(f, this.ICustomTabsServiceStubProxy._CREATION);
            if (mediaPeriodHolder3 == this.IPostMessageServiceStub.ToggleMessageCompanion) {
                trackSelectorResult = trackSelectorResultFlutterError;
            }
            TrackSelectorResult trackSelectorResult2 = mediaPeriodHolder3.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (trackSelectorResult2 != null && trackSelectorResult2.IsEnabledMessage.length == trackSelectorResultFlutterError.IsEnabledMessage.length) {
                for (int i = 0; i < trackSelectorResultFlutterError.IsEnabledMessage.length; i++) {
                    if (trackSelectorResultFlutterError.ColorUtils(trackSelectorResult2, i)) {
                    }
                }
                if (mediaPeriodHolder3 == mediaPeriodHolder2) {
                    z = false;
                }
            }
            if (!z) {
                this.IPostMessageServiceStub.IsEnabledMessageCompanion(mediaPeriodHolder3);
                if (mediaPeriodHolder3.WakelockPlusApi) {
                    mediaPeriodHolder3.ColorUtils(trackSelectorResultFlutterError, Math.max(mediaPeriodHolder3.FlutterError.WakelockPlusApiCompanion, this.IPostMessageServiceStubProxy - mediaPeriodHolder3.ToggleMessageCompanion), false, new boolean[mediaPeriodHolder3.WakelockPlusApiCompanion.length]);
                }
            } else {
                MediaPeriodHolder mediaPeriodHolder4 = this.IPostMessageServiceStub.ToggleMessageCompanion;
                boolean zIsEnabledMessageCompanion = this.IPostMessageServiceStub.IsEnabledMessageCompanion(mediaPeriodHolder4);
                boolean[] zArr = new boolean[this.ITrustedWebActivityCallbackStubProxy.length];
                long jColorUtils = mediaPeriodHolder4.ColorUtils((TrackSelectorResult) Assertions.FlutterError(trackSelectorResult), this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1, zIsEnabledMessageCompanion, zArr);
                boolean z2 = (this.ICustomTabsServiceStubProxy.WakelockPlusApi == 4 || jColorUtils == this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1) ? false : true;
                this.ICustomTabsServiceStubProxy = IsEnabledMessage(this.ICustomTabsServiceStubProxy.IsEnabledMessage, jColorUtils, this.ICustomTabsServiceStubProxy.ArtificialStackFrames, this.ICustomTabsServiceStubProxy.ColorUtils, z2, 5);
                if (z2) {
                    IsEnabledMessage(jColorUtils);
                }
                boolean[] zArr2 = new boolean[this.ITrustedWebActivityCallbackStubProxy.length];
                int i2 = 0;
                while (true) {
                    Renderer[] rendererArr = this.ITrustedWebActivityCallbackStubProxy;
                    if (i2 >= rendererArr.length) {
                        break;
                    }
                    Renderer renderer = rendererArr[i2];
                    zArr2[i2] = renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() != 0;
                    SampleStream sampleStream = mediaPeriodHolder4.Messages_gKt[i2];
                    if (zArr2[i2]) {
                        if (sampleStream != renderer.WakelockPlusApiCodec()) {
                            FlutterError(renderer);
                        } else if (zArr[i2]) {
                            renderer.IsEnabledMessageCompanion(this.IPostMessageServiceStubProxy);
                        }
                    }
                    i2++;
                }
                IsEnabledMessage(zArr2, this.IPostMessageServiceStubProxy);
            }
            ColorUtilsCompanion(true);
            if (this.ICustomTabsServiceStubProxy.WakelockPlusApi != 4) {
                ToggleMessage();
                CoroutineDebuggingKt();
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(2);
                return;
            }
            return;
        }
    }

    private void IsEnabledMessageCompanion(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline2, MediaSource.MediaPeriodId mediaPeriodId2, long j, boolean z) throws ExoPlaybackException {
        PlaybackParameters playbackParametersX_;
        if (!ColorUtilsCompanion(timeline, mediaPeriodId)) {
            PlaybackParameters playbackParameters = mediaPeriodId.IsEnabledMessageCompanion != -1 ? PlaybackParameters.ColorUtils : this.ICustomTabsServiceStubProxy.ToggleMessage;
            DefaultMediaClock defaultMediaClock = this.ICustomTabsCallbackDefault;
            MediaClock mediaClock = defaultMediaClock.ColorUtilsCompanion;
            if (mediaClock == null) {
                playbackParametersX_ = defaultMediaClock.FlutterError.IsEnabledMessage;
            } else {
                playbackParametersX_ = mediaClock.x_();
            }
            if (playbackParametersX_.equals(playbackParameters)) {
                return;
            }
            this.ColorUtilsCompanion.ColorUtils(16);
            this.ICustomTabsCallbackDefault.FlutterError(playbackParameters);
            IsEnabledMessage(this.ICustomTabsServiceStubProxy.ToggleMessage, playbackParameters.FlutterError, false, false);
            return;
        }
        timeline.IsEnabledMessageCompanion(timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.IEngagementSignalsCallback).Messages_gKt, this.ITrustedWebActivityServiceStub, 0L);
        this._BOUNDARY.IsEnabledMessageCompanion((MediaItem.LiveConfiguration) Util.ColorUtilsCompanion(this.ITrustedWebActivityServiceStub.ToggleMessage));
        if (j != C.TIME_UNSET) {
            this._BOUNDARY.ColorUtilsCompanion(IsEnabledMessage(timeline, mediaPeriodId.IsEnabledMessage, j));
            return;
        }
        if (!Util.IsEnabledMessageCompanion(timeline2.IsEnabledMessage() == 0 ? null : timeline2.IsEnabledMessageCompanion(timeline2.ColorUtils(mediaPeriodId2.IsEnabledMessage, this.IEngagementSignalsCallback).Messages_gKt, this.ITrustedWebActivityServiceStub, 0L).CoroutineDebuggingKt, this.ITrustedWebActivityServiceStub.CoroutineDebuggingKt) || z) {
            this._BOUNDARY.ColorUtilsCompanion(C.TIME_UNSET);
        }
    }

    private void IsEnabledMessage(PlaybackParameters playbackParameters, float f, boolean z, boolean z2) throws ExoPlaybackException {
        int i;
        if (z) {
            if (z2) {
                this.IEngagementSignalsCallbackStub.ColorUtils(1);
            }
            this.ICustomTabsServiceStubProxy = this.ICustomTabsServiceStubProxy.IsEnabledMessage(playbackParameters);
        }
        float f2 = playbackParameters.FlutterError;
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        while (true) {
            i = 0;
            if (mediaPeriodHolder == null) {
                break;
            }
            ExoTrackSelection[] exoTrackSelectionArr = mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage;
            int length = exoTrackSelectionArr.length;
            while (i < length) {
                ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i];
                if (exoTrackSelection != null) {
                    exoTrackSelection.ColorUtilsCompanion(f2);
                }
                i++;
            }
            mediaPeriodHolder = mediaPeriodHolder.ColorUtils;
        }
        Renderer[] rendererArr = this.ITrustedWebActivityCallbackStubProxy;
        int length2 = rendererArr.length;
        while (i < length2) {
            Renderer renderer = rendererArr[i];
            if (renderer != null) {
                renderer.IsEnabledMessage(f, playbackParameters.FlutterError);
            }
            i++;
        }
    }

    private void ToggleMessage() {
        PlaybackParameters playbackParametersX_;
        boolean z_CREATION = _CREATION();
        this.ITrustedWebActivityService_Parcel = z_CREATION;
        if (z_CREATION) {
            MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.FlutterError;
            long j = this.IPostMessageServiceStubProxy;
            DefaultMediaClock defaultMediaClock = this.ICustomTabsCallbackDefault;
            MediaClock mediaClock = defaultMediaClock.ColorUtilsCompanion;
            if (mediaClock == null) {
                playbackParametersX_ = defaultMediaClock.FlutterError.IsEnabledMessage;
            } else {
                playbackParametersX_ = mediaClock.x_();
            }
            mediaPeriodHolder.ColorUtils(j, playbackParametersX_.FlutterError, this._CREATION);
        }
        ICustomTabsCallbackDefault();
    }

    private boolean _CREATION() {
        long j;
        long j2;
        PlaybackParameters playbackParametersX_;
        if (!WakelockPlusApiCompanion()) {
            return false;
        }
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.FlutterError;
        long jFlutterError = FlutterError(!mediaPeriodHolder.WakelockPlusApi ? 0L : mediaPeriodHolder.IsEnabledMessage.IsEnabledMessage());
        if (mediaPeriodHolder == this.IPostMessageServiceStub.ToggleMessageCompanion) {
            j = this.IPostMessageServiceStubProxy;
            j2 = mediaPeriodHolder.ToggleMessageCompanion;
        } else {
            j = this.IPostMessageServiceStubProxy - mediaPeriodHolder.ToggleMessageCompanion;
            j2 = mediaPeriodHolder.FlutterError.WakelockPlusApiCompanion;
        }
        long j3 = j - j2;
        long jIsEnabledMessage = ColorUtilsCompanion(this.ICustomTabsServiceStubProxy._CREATION, mediaPeriodHolder.FlutterError.ColorUtils) ? this._BOUNDARY.IsEnabledMessage() : C.TIME_UNSET;
        PlayerId playerId = this.IPostMessageService;
        Timeline timeline = this.ICustomTabsServiceStubProxy._CREATION;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolder.FlutterError.ColorUtils;
        DefaultMediaClock defaultMediaClock = this.ICustomTabsCallbackDefault;
        MediaClock mediaClock = defaultMediaClock.ColorUtilsCompanion;
        if (mediaClock == null) {
            playbackParametersX_ = defaultMediaClock.FlutterError.IsEnabledMessage;
        } else {
            playbackParametersX_ = mediaClock.x_();
        }
        LoadControl.Parameters parameters = new LoadControl.Parameters(playerId, timeline, mediaPeriodId, j3, jFlutterError, playbackParametersX_.FlutterError, this.ICustomTabsServiceStubProxy.Messages_gKt, this.WakelockPlusApiCompanionExternalSyntheticLambda1, jIsEnabledMessage);
        boolean zIsEnabledMessageCompanion = this.CoroutineDebuggingKt.IsEnabledMessageCompanion(parameters);
        MediaPeriodHolder mediaPeriodHolder2 = this.IPostMessageServiceStub.ToggleMessageCompanion;
        if (zIsEnabledMessageCompanion || !mediaPeriodHolder2.WakelockPlusApi || jFlutterError >= 500000) {
            return zIsEnabledMessageCompanion;
        }
        if (this.ToggleMessageCompanion <= 0 && !this.ITrustedWebActivityCallback_Parcel) {
            return zIsEnabledMessageCompanion;
        }
        mediaPeriodHolder2.IsEnabledMessage.ColorUtilsCompanion(this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1, false);
        return this.CoroutineDebuggingKt.IsEnabledMessageCompanion(parameters);
    }

    private PlaybackInfo IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, boolean z, int i) {
        TrackGroupArray trackGroupArray;
        TrackSelectorResult trackSelectorResult;
        List<Metadata> list;
        TrackGroupArray trackGroupArray2;
        TrackSelectorResult trackSelectorResult2;
        this.Messages_gKt = (!this.Messages_gKt && j == this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1 && mediaPeriodId.equals(this.ICustomTabsServiceStubProxy.IsEnabledMessage)) ? false : true;
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        TrackGroupArray trackGroupArray3 = this.ICustomTabsServiceStubProxy.CoroutineDebuggingKt;
        TrackSelectorResult trackSelectorResult3 = this.ICustomTabsServiceStubProxy._BOUNDARY;
        List<Metadata> listOf = this.ICustomTabsServiceStubProxy.ICustomTabsCallbackDefault;
        if (!this.ICustomTabsService.IsEnabledMessageCompanion) {
            if (!mediaPeriodId.equals(this.ICustomTabsServiceStubProxy.IsEnabledMessage)) {
                trackGroupArray3 = TrackGroupArray.IsEnabledMessageCompanion;
                trackSelectorResult3 = this.WakelockPlusApiCompanioncodec2;
                listOf = ImmutableList.of();
            }
            trackGroupArray = trackGroupArray3;
            trackSelectorResult = trackSelectorResult3;
            list = listOf;
        } else {
            MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
            if (mediaPeriodHolder == null) {
                trackGroupArray2 = TrackGroupArray.IsEnabledMessageCompanion;
            } else {
                trackGroupArray2 = mediaPeriodHolder.ToggleMessage;
            }
            if (mediaPeriodHolder == null) {
                trackSelectorResult2 = this.WakelockPlusApiCompanioncodec2;
            } else {
                trackSelectorResult2 = mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            ImmutableList<Metadata> immutableListIsEnabledMessageCompanion = IsEnabledMessageCompanion(trackSelectorResult2.IsEnabledMessage);
            if (mediaPeriodHolder != null && mediaPeriodHolder.FlutterError.Messages_gKt != j2) {
                mediaPeriodHolder.FlutterError = mediaPeriodHolder.FlutterError.IsEnabledMessage(j2);
            }
            WakelockPlusApiCompanioncodec2();
            trackGroupArray = trackGroupArray2;
            trackSelectorResult = trackSelectorResult2;
            list = immutableListIsEnabledMessageCompanion;
        }
        if (z) {
            this.IEngagementSignalsCallbackStub.IsEnabledMessageCompanion(i);
        }
        PlaybackInfo playbackInfo = this.ICustomTabsServiceStubProxy;
        return playbackInfo.FlutterError(mediaPeriodId, j, j2, j3, FlutterError(playbackInfo.FlutterError), trackGroupArray, trackSelectorResult, list);
    }

    private static ImmutableList<Metadata> IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        boolean z = false;
        for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
            if (exoTrackSelection != null) {
                Format formatFlutterError = exoTrackSelection.FlutterError(0);
                if (formatFlutterError.INotificationSideChannelStubProxy == null) {
                    builder.add(new Metadata(new Metadata.Entry[0]));
                } else {
                    builder.add(formatFlutterError.INotificationSideChannelStubProxy);
                    z = true;
                }
            }
        }
        return z ? builder.build() : ImmutableList.of();
    }

    private void WakelockPlusApi() throws ExoPlaybackException {
        boolean[] zArr = new boolean[this.ITrustedWebActivityCallbackStubProxy.length];
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.WakelockPlusApiCompanion;
        IsEnabledMessage(zArr, mediaPeriodHolder.FlutterError.WakelockPlusApiCompanion + mediaPeriodHolder.ToggleMessageCompanion);
    }

    private void FlutterError(int i, boolean z, long j) throws ExoPlaybackException {
        MediaClock mediaClock;
        Renderer renderer = this.ITrustedWebActivityCallbackStubProxy[i];
        if (renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() != 0) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.WakelockPlusApiCompanion;
        boolean z2 = mediaPeriodHolder == this.IPostMessageServiceStub.ToggleMessageCompanion;
        TrackSelectorResult trackSelectorResult = mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        RendererConfiguration rendererConfiguration = trackSelectorResult.ColorUtilsCompanion[i];
        Format[] formatArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(trackSelectorResult.IsEnabledMessage[i]);
        boolean z3 = this.ICustomTabsServiceStubProxy.Messages_gKt && this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanioncodec2 == 0 && this.ICustomTabsServiceStubProxy.WakelockPlusApi == 3;
        boolean z4 = !z && z3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0++;
        this.ITrustedWebActivityServiceDefault.add(renderer);
        renderer.ColorUtilsCompanion(rendererConfiguration, formatArrIsEnabledMessageCompanion, mediaPeriodHolder.Messages_gKt[i], z4, z2, j, mediaPeriodHolder.ToggleMessageCompanion, mediaPeriodHolder.FlutterError.ColorUtils);
        renderer.FlutterError(11, new Renderer.WakeupListener() { // from class: androidx.media3.exoplayer.ExoPlayerImplInternal.1
            @Override // androidx.media3.exoplayer.Renderer.WakeupListener
            public final void ColorUtils() {
                ExoPlayerImplInternal.ColorUtils(ExoPlayerImplInternal.this);
            }

            @Override // androidx.media3.exoplayer.Renderer.WakeupListener
            public final void IsEnabledMessageCompanion() {
                if (ExoPlayerImplInternal.this.WakelockPlusApiCompanion || ExoPlayerImplInternal.this.ICustomTabsServiceDefault) {
                    ExoPlayerImplInternal.this.ColorUtilsCompanion.IsEnabledMessageCompanion(2);
                }
            }
        });
        DefaultMediaClock defaultMediaClock = this.ICustomTabsCallbackDefault;
        MediaClock mediaClockWakelockPlusApi = renderer.WakelockPlusApi();
        if (mediaClockWakelockPlusApi != null && mediaClockWakelockPlusApi != (mediaClock = defaultMediaClock.ColorUtilsCompanion)) {
            if (mediaClock != null) {
                throw ExoPlaybackException.ColorUtilsCompanion(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
            }
            defaultMediaClock.ColorUtilsCompanion = mediaClockWakelockPlusApi;
            defaultMediaClock.IsEnabledMessageCompanion = renderer;
            mediaClockWakelockPlusApi.FlutterError(defaultMediaClock.FlutterError.IsEnabledMessage);
        }
        if (z3 && z2) {
            renderer.ICustomTabsServiceStubProxy();
        }
    }

    private void IsEnabledMessageCompanion(TrackSelectorResult trackSelectorResult) {
        LoadControl loadControl = this.CoroutineDebuggingKt;
        PlayerId playerId = this.IPostMessageService;
        Timeline timeline = this.ICustomTabsServiceStubProxy._CREATION;
        loadControl.FlutterError(playerId, this.ITrustedWebActivityCallbackStubProxy, trackSelectorResult.IsEnabledMessage);
    }

    private static boolean FlutterError(PlaybackInfo playbackInfo, Timeline.Period period) {
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.IsEnabledMessage;
        Timeline timeline = playbackInfo._CREATION;
        return timeline.IsEnabledMessage() == 0 || timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, period).ColorUtilsCompanion;
    }

    private void ColorUtils(boolean z, boolean z2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z;
        this._CREATION = (!z || z2) ? C.TIME_UNSET : this.WakelockPlusApi.FlutterError();
    }

    private static boolean ColorUtils(PendingMessageInfo pendingMessageInfo, Timeline timeline, Timeline timeline2, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        if (pendingMessageInfo.IsEnabledMessage == null) {
            Pair<Object, Long> pairColorUtilsCompanion = ColorUtilsCompanion(timeline, new SeekPosition(pendingMessageInfo.IsEnabledMessageCompanion.WakelockPlusApi, pendingMessageInfo.IsEnabledMessageCompanion.ToggleMessageCompanion, pendingMessageInfo.IsEnabledMessageCompanion.Messages_gKt == Long.MIN_VALUE ? C.TIME_UNSET : Util.ColorUtilsCompanion(pendingMessageInfo.IsEnabledMessageCompanion.Messages_gKt)), false, i, z, window, period);
            if (pairColorUtilsCompanion == null) {
                return false;
            }
            int iColorUtils = timeline.ColorUtils(pairColorUtilsCompanion.first);
            long jLongValue = ((Long) pairColorUtilsCompanion.second).longValue();
            Object obj = pairColorUtilsCompanion.first;
            pendingMessageInfo.FlutterError = iColorUtils;
            pendingMessageInfo.ColorUtils = jLongValue;
            pendingMessageInfo.IsEnabledMessage = obj;
            if (pendingMessageInfo.IsEnabledMessageCompanion.Messages_gKt == Long.MIN_VALUE) {
                FlutterError(timeline, pendingMessageInfo, window, period);
            }
            return true;
        }
        int iColorUtils2 = timeline.ColorUtils(pendingMessageInfo.IsEnabledMessage);
        if (iColorUtils2 == -1) {
            return false;
        }
        if (pendingMessageInfo.IsEnabledMessageCompanion.Messages_gKt == Long.MIN_VALUE) {
            FlutterError(timeline, pendingMessageInfo, window, period);
            return true;
        }
        pendingMessageInfo.FlutterError = iColorUtils2;
        timeline2.ColorUtils(pendingMessageInfo.IsEnabledMessage, period);
        if (period.ColorUtilsCompanion && timeline2.IsEnabledMessageCompanion(period.Messages_gKt, window, 0L).FlutterError == timeline2.ColorUtils(pendingMessageInfo.IsEnabledMessage)) {
            Pair pair = (Pair) Assertions.FlutterError(timeline.IsEnabledMessageCompanion(window, period, timeline.ColorUtils(pendingMessageInfo.IsEnabledMessage, period).Messages_gKt, pendingMessageInfo.ColorUtils + period.IsEnabledMessage, 0L));
            int iColorUtils3 = timeline.ColorUtils(pair.first);
            long jLongValue2 = ((Long) pair.second).longValue();
            Object obj2 = pair.first;
            pendingMessageInfo.FlutterError = iColorUtils3;
            pendingMessageInfo.ColorUtils = jLongValue2;
            pendingMessageInfo.IsEnabledMessage = obj2;
        }
        return true;
    }

    private static void FlutterError(Timeline timeline, PendingMessageInfo pendingMessageInfo, Timeline.Window window, Timeline.Period period) {
        int i = timeline.IsEnabledMessageCompanion(timeline.ColorUtils(pendingMessageInfo.IsEnabledMessage, period).Messages_gKt, window, 0L).ToggleMessageCompanion;
        Object obj = timeline.IsEnabledMessage(i, period, true).WakelockPlusApi;
        long j = period.FlutterError != C.TIME_UNSET ? period.FlutterError - 1 : Long.MAX_VALUE;
        pendingMessageInfo.FlutterError = i;
        pendingMessageInfo.ColorUtils = j;
        pendingMessageInfo.IsEnabledMessage = obj;
    }

    private static Pair<Object, Long> ColorUtilsCompanion(Timeline timeline, SeekPosition seekPosition, boolean z, int i, boolean z2, Timeline.Window window, Timeline.Period period) {
        Pair<Object, Long> pair;
        int iColorUtilsCompanion;
        Timeline timeline2 = seekPosition.FlutterError;
        if (timeline.IsEnabledMessage() == 0) {
            return null;
        }
        Timeline timeline3 = timeline2.IsEnabledMessage() == 0 ? timeline : timeline2;
        try {
            pair = (Pair) Assertions.FlutterError(timeline3.IsEnabledMessageCompanion(window, period, seekPosition.IsEnabledMessage, seekPosition.IsEnabledMessageCompanion, 0L));
        } catch (IndexOutOfBoundsException unused) {
        }
        if (timeline.equals(timeline3)) {
            return pair;
        }
        if (timeline.ColorUtils(pair.first) != -1) {
            return (timeline3.ColorUtils(pair.first, period).ColorUtilsCompanion && timeline3.IsEnabledMessageCompanion(period.Messages_gKt, window, 0L).FlutterError == timeline3.ColorUtils(pair.first)) ? (Pair) Assertions.FlutterError(timeline.IsEnabledMessageCompanion(window, period, timeline.ColorUtils(pair.first, period).Messages_gKt, seekPosition.IsEnabledMessageCompanion, 0L)) : pair;
        }
        if (z && (iColorUtilsCompanion = ColorUtilsCompanion(window, period, i, z2, pair.first, timeline3, timeline)) != -1) {
            return (Pair) Assertions.FlutterError(timeline.IsEnabledMessageCompanion(window, period, iColorUtilsCompanion, C.TIME_UNSET, 0L));
        }
        return null;
    }

    private static int ColorUtilsCompanion(Timeline.Window window, Timeline.Period period, int i, boolean z, Object obj, Timeline timeline, Timeline timeline2) {
        Object obj2 = timeline.IsEnabledMessageCompanion(timeline.ColorUtils(obj, period).Messages_gKt, window, 0L).CoroutineDebuggingKt;
        for (int i2 = 0; i2 < timeline2.IsEnabledMessage(); i2++) {
            if (timeline2.IsEnabledMessageCompanion(i2, window, 0L).CoroutineDebuggingKt.equals(obj2)) {
                return i2;
            }
        }
        int iColorUtils = timeline.ColorUtils(obj);
        int iFlutterError = timeline.FlutterError();
        int iColorUtils2 = iColorUtils;
        int iColorUtils3 = -1;
        for (int i3 = 0; i3 < iFlutterError && iColorUtils3 == -1; i3++) {
            iColorUtils2 = timeline.ColorUtils(iColorUtils2, period, window, i, z);
            if (iColorUtils2 == -1) {
                break;
            }
            iColorUtils3 = timeline2.ColorUtils(timeline.ColorUtils(iColorUtils2));
        }
        if (iColorUtils3 == -1) {
            return -1;
        }
        return timeline2.IsEnabledMessage(iColorUtils3, period, false).Messages_gKt;
    }

    private static Format[] IsEnabledMessageCompanion(ExoTrackSelection exoTrackSelection) {
        int iMessages_gKt = exoTrackSelection != null ? exoTrackSelection.Messages_gKt() : 0;
        Format[] formatArr = new Format[iMessages_gKt];
        for (int i = 0; i < iMessages_gKt; i++) {
            formatArr[i] = exoTrackSelection.FlutterError(i);
        }
        return formatArr;
    }

    static final class SeekPosition {
        public final Timeline FlutterError;
        public final int IsEnabledMessage;
        public final long IsEnabledMessageCompanion;

        public SeekPosition(Timeline timeline, int i, long j) {
            this.FlutterError = timeline;
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = j;
        }
    }

    static final class PositionUpdateForPlaylistChange {
        public final boolean ColorUtils;
        public final boolean ColorUtilsCompanion;
        public final long FlutterError;
        public final MediaSource.MediaPeriodId IsEnabledMessage;
        public final long IsEnabledMessageCompanion;
        public final boolean ToggleMessage;

        public PositionUpdateForPlaylistChange(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.IsEnabledMessage = mediaPeriodId;
            this.FlutterError = j;
            this.IsEnabledMessageCompanion = j2;
            this.ColorUtilsCompanion = z;
            this.ColorUtils = z2;
            this.ToggleMessage = z3;
        }
    }

    static final class PendingMessageInfo implements Comparable<PendingMessageInfo> {
        public long ColorUtils;
        public int FlutterError;
        public Object IsEnabledMessage;
        public final PlayerMessage IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(PendingMessageInfo pendingMessageInfo) {
            PendingMessageInfo pendingMessageInfo2 = pendingMessageInfo;
            Object obj = this.IsEnabledMessage;
            if ((obj == null) != (pendingMessageInfo2.IsEnabledMessage == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.FlutterError - pendingMessageInfo2.FlutterError;
            return i != 0 ? i : Util.ColorUtils(this.ColorUtils, pendingMessageInfo2.ColorUtils);
        }

        public PendingMessageInfo(PlayerMessage playerMessage) {
            this.IsEnabledMessageCompanion = playerMessage;
        }
    }

    static final class MediaSourceListUpdateMessage {
        private final int ColorUtils;
        private final List<MediaSourceList.MediaSourceHolder> ColorUtilsCompanion;
        private final ShuffleOrder IsEnabledMessage;
        private final long IsEnabledMessageCompanion;

        /* synthetic */ MediaSourceListUpdateMessage(List list, ShuffleOrder shuffleOrder, int i, long j, byte b) {
            this(list, shuffleOrder, i, j);
        }

        private MediaSourceListUpdateMessage(List<MediaSourceList.MediaSourceHolder> list, ShuffleOrder shuffleOrder, int i, long j) {
            this.ColorUtilsCompanion = list;
            this.IsEnabledMessage = shuffleOrder;
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = j;
        }
    }

    public static /* synthetic */ MediaPeriodHolder ColorUtils(ExoPlayerImplInternal exoPlayerImplInternal, MediaPeriodInfo mediaPeriodInfo, long j) {
        return new MediaPeriodHolder(exoPlayerImplInternal.IPostMessageService_Parcel, j, exoPlayerImplInternal.INotificationSideChannel, exoPlayerImplInternal.CoroutineDebuggingKt.ColorUtils(), exoPlayerImplInternal.ICustomTabsService, mediaPeriodInfo, exoPlayerImplInternal.WakelockPlusApiCompanioncodec2);
    }

    private void FlutterError(Renderer renderer) throws ExoPlaybackException {
        if (renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() != 0) {
            DefaultMediaClock defaultMediaClock = this.ICustomTabsCallbackDefault;
            if (renderer == defaultMediaClock.IsEnabledMessageCompanion) {
                defaultMediaClock.ColorUtilsCompanion = null;
                defaultMediaClock.IsEnabledMessageCompanion = null;
                defaultMediaClock.IsEnabledMessage = true;
            }
            if (renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() == 2) {
                renderer.ICustomTabsServiceStub();
            }
            renderer.FlutterError();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0--;
        }
    }

    private void IsEnabledMessage(boolean[] zArr, long j) throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.WakelockPlusApiCompanion;
        TrackSelectorResult trackSelectorResult = mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        for (int i = 0; i < this.ITrustedWebActivityCallbackStubProxy.length; i++) {
            if (trackSelectorResult.ColorUtilsCompanion[i] == null && this.ITrustedWebActivityServiceDefault.remove(this.ITrustedWebActivityCallbackStubProxy[i])) {
                this.ITrustedWebActivityCallbackStubProxy[i].IEngagementSignalsCallback();
            }
        }
        for (int i2 = 0; i2 < this.ITrustedWebActivityCallbackStubProxy.length; i2++) {
            if (trackSelectorResult.ColorUtilsCompanion[i2] != null) {
                FlutterError(i2, zArr[i2], j);
            }
        }
        mediaPeriodHolder.ColorUtilsCompanion = true;
    }

    private long FlutterError(long j) {
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.FlutterError;
        if (mediaPeriodHolder == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.IPostMessageServiceStubProxy - mediaPeriodHolder.ToggleMessageCompanion));
    }

    private void ColorUtilsCompanion(boolean z) {
        long jColorUtils;
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.FlutterError;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolder == null ? this.ICustomTabsServiceStubProxy.IsEnabledMessage : mediaPeriodHolder.FlutterError.ColorUtils;
        boolean z2 = !this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.equals(mediaPeriodId);
        if (z2) {
            this.ICustomTabsServiceStubProxy = this.ICustomTabsServiceStubProxy.IsEnabledMessageCompanion(mediaPeriodId);
        }
        PlaybackInfo playbackInfo = this.ICustomTabsServiceStubProxy;
        if (mediaPeriodHolder == null) {
            jColorUtils = playbackInfo.WakelockPlusApiCompanionExternalSyntheticLambda1;
        } else {
            jColorUtils = mediaPeriodHolder.ColorUtils();
        }
        playbackInfo.FlutterError = jColorUtils;
        PlaybackInfo playbackInfo2 = this.ICustomTabsServiceStubProxy;
        playbackInfo2.ICustomTabsCallback = FlutterError(playbackInfo2.FlutterError);
        if ((z2 || z) && mediaPeriodHolder != null && mediaPeriodHolder.WakelockPlusApi) {
            MediaSource.MediaPeriodId mediaPeriodId2 = mediaPeriodHolder.FlutterError.ColorUtils;
            TrackGroupArray trackGroupArray = mediaPeriodHolder.ToggleMessage;
            IsEnabledMessageCompanion(mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
    }

    private boolean WakelockPlusApiCompanion() {
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.FlutterError;
        if (mediaPeriodHolder == null || mediaPeriodHolder.IsEnabledMessageCompanion()) {
            return false;
        }
        return (!mediaPeriodHolder.WakelockPlusApi ? 0L : mediaPeriodHolder.IsEnabledMessage.IsEnabledMessage()) != Long.MIN_VALUE;
    }

    private boolean ToggleMessageCompanion() {
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        long j = mediaPeriodHolder.FlutterError.ColorUtilsCompanion;
        return mediaPeriodHolder.WakelockPlusApi && (j == C.TIME_UNSET || this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1 < j || !this.ICustomTabsServiceStubProxy.Messages_gKt || this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanioncodec2 != 0);
    }

    private void WakelockPlusApiCompanioncodec2() {
        boolean z;
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        if (mediaPeriodHolder != null) {
            TrackSelectorResult trackSelectorResult = mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0;
            boolean z2 = false;
            int i = 0;
            boolean z3 = false;
            while (true) {
                if (i >= this.ITrustedWebActivityCallbackStubProxy.length) {
                    z = true;
                    break;
                }
                if (trackSelectorResult.ColorUtilsCompanion[i] != null) {
                    if (this.ITrustedWebActivityCallbackStubProxy[i].WakelockPlusApiCompanioncodec2() != 1) {
                        z = false;
                        break;
                    } else if (trackSelectorResult.ColorUtilsCompanion[i].FlutterError != 0) {
                        z3 = true;
                    }
                }
                i++;
            }
            if (z3 && z) {
                z2 = true;
            }
            FlutterError(z2);
        }
    }

    private void WakelockPlusApiCodec() {
        for (MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.ColorUtils) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.WakelockPlusApiCodec();
                }
            }
        }
    }

    private void IsEnabledMessage(boolean z) {
        for (MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.ColorUtils) {
            for (ExoTrackSelection exoTrackSelection : mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.FlutterError(z);
                }
            }
        }
    }

    private void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        this.ICustomTabsService_Parcel = mediaPeriodHolder != null && mediaPeriodHolder.FlutterError.WakelockPlusApi && this.ICustomTabsCallback_Parcel;
    }

    private void IsEnabledMessage(long j) throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        long j2 = j + (mediaPeriodHolder == null ? com.appsamurai.storyly.exoplayer2.core.MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : mediaPeriodHolder.ToggleMessageCompanion);
        this.IPostMessageServiceStubProxy = j2;
        this.ICustomTabsCallbackDefault.FlutterError(j2);
        for (Renderer renderer : this.ITrustedWebActivityCallbackStubProxy) {
            if (renderer.WakelockPlusApiCompanionExternalSyntheticLambda1() != 0) {
                renderer.IsEnabledMessageCompanion(this.IPostMessageServiceStubProxy);
            }
        }
        WakelockPlusApiCodec();
    }

    private void ColorUtils(boolean z) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.IPostMessageServiceStub.ToggleMessageCompanion.FlutterError.ColorUtils;
        long jColorUtils = ColorUtils(mediaPeriodId, this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1, true, false);
        if (jColorUtils != this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            this.ICustomTabsServiceStubProxy = IsEnabledMessage(mediaPeriodId, jColorUtils, this.ICustomTabsServiceStubProxy.ArtificialStackFrames, this.ICustomTabsServiceStubProxy.ColorUtils, z, 5);
        }
    }

    private long FlutterError(MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z) throws ExoPlaybackException {
        return ColorUtils(mediaPeriodId, j, this.IPostMessageServiceStub.ToggleMessageCompanion != this.IPostMessageServiceStub.WakelockPlusApiCompanion, z);
    }

    private void ColorUtils(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.Messages_gKt == C.TIME_UNSET) {
            IsEnabledMessage(playerMessage);
            return;
        }
        if (this.ICustomTabsServiceStubProxy._CREATION.IsEnabledMessage() == 0) {
            this.IEngagementSignalsCallbackDefault.add(new PendingMessageInfo(playerMessage));
            return;
        }
        PendingMessageInfo pendingMessageInfo = new PendingMessageInfo(playerMessage);
        if (ColorUtils(pendingMessageInfo, this.ICustomTabsServiceStubProxy._CREATION, this.ICustomTabsServiceStubProxy._CREATION, this.ITrustedWebActivityCallbackStub, this.ITrustedWebActivityServiceStubProxy, this.ITrustedWebActivityServiceStub, this.IEngagementSignalsCallback)) {
            this.IEngagementSignalsCallbackDefault.add(pendingMessageInfo);
            Collections.sort(this.IEngagementSignalsCallbackDefault);
        } else {
            synchronized (playerMessage) {
                playerMessage.FlutterError = playerMessage.FlutterError;
                playerMessage.IsEnabledMessage = true;
                playerMessage.notifyAll();
            }
        }
    }

    private void IsEnabledMessage(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.ColorUtils == this.IsEnabledMessageCompanion) {
            IsEnabledMessageCompanion(playerMessage);
            if (this.ICustomTabsServiceStubProxy.WakelockPlusApi == 3 || this.ICustomTabsServiceStubProxy.WakelockPlusApi == 2) {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(2);
                return;
            }
            return;
        }
        this.ColorUtilsCompanion.IsEnabledMessage(15, playerMessage).ColorUtils();
    }

    private void ColorUtilsCompanion(final PlayerMessage playerMessage) {
        Looper looper = playerMessage.ColorUtils;
        if (!looper.getThread().isAlive()) {
            Log.ColorUtils("TAG", "Trying to send message on a dead thread.");
            synchronized (playerMessage) {
                playerMessage.FlutterError = playerMessage.FlutterError;
                playerMessage.IsEnabledMessage = true;
                playerMessage.notifyAll();
            }
            return;
        }
        this.WakelockPlusApi.FlutterError(looper, null).ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.ExoPlayerImplInternal$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ExoPlayerImplInternal.IsEnabledMessageCompanion(playerMessage);
                } catch (ExoPlaybackException e) {
                    Log.ColorUtilsCompanion("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            }
        });
    }

    private boolean ColorUtilsCompanion(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (!(mediaPeriodId.IsEnabledMessageCompanion != -1) && timeline.IsEnabledMessage() != 0) {
            timeline.IsEnabledMessageCompanion(timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.IEngagementSignalsCallback).Messages_gKt, this.ITrustedWebActivityServiceStub, 0L);
            if (this.ITrustedWebActivityServiceStub.ToggleMessage != null && this.ITrustedWebActivityServiceStub.WakelockPlusApi && this.ITrustedWebActivityServiceStub.ICustomTabsCallbackDefault != C.TIME_UNSET) {
                return true;
            }
        }
        return false;
    }

    private void ICustomTabsCallback() throws ExoPlaybackException {
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        if (mediaPeriodHolder == null) {
            return;
        }
        TrackSelectorResult trackSelectorResult = mediaPeriodHolder.WakelockPlusApiCompanionExternalSyntheticLambda0;
        for (int i = 0; i < this.ITrustedWebActivityCallbackStubProxy.length; i++) {
            if (trackSelectorResult.ColorUtilsCompanion[i] != null && this.ITrustedWebActivityCallbackStubProxy[i].WakelockPlusApiCompanionExternalSyntheticLambda1() == 1) {
                this.ITrustedWebActivityCallbackStubProxy[i].ICustomTabsServiceStubProxy();
            }
        }
    }

    private void ICustomTabsCallbackDefault() {
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.FlutterError;
        boolean z = this.ITrustedWebActivityService_Parcel || (mediaPeriodHolder != null && mediaPeriodHolder.IsEnabledMessage.A_());
        if (z != this.ICustomTabsServiceStubProxy.IsEnabledMessageCompanion) {
            this.ICustomTabsServiceStubProxy = this.ICustomTabsServiceStubProxy.IsEnabledMessageCompanion(z);
        }
    }

    private void CoroutineDebuggingKt() throws ExoPlaybackException {
        PlaybackParameters playbackParametersX_;
        PlaybackParameters playbackParametersX_2;
        MediaPeriodHolder mediaPeriodHolder = this.IPostMessageServiceStub.ToggleMessageCompanion;
        if (mediaPeriodHolder == null) {
            return;
        }
        long jToggleMessageCompanion = mediaPeriodHolder.WakelockPlusApi ? mediaPeriodHolder.IsEnabledMessage.ToggleMessageCompanion() : -9223372036854775807L;
        if (jToggleMessageCompanion != C.TIME_UNSET) {
            if (!mediaPeriodHolder.FlutterError()) {
                this.IPostMessageServiceStub.IsEnabledMessageCompanion(mediaPeriodHolder);
                ColorUtilsCompanion(false);
                ToggleMessage();
            }
            IsEnabledMessage(jToggleMessageCompanion);
            if (jToggleMessageCompanion != this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                this.ICustomTabsServiceStubProxy = IsEnabledMessage(this.ICustomTabsServiceStubProxy.IsEnabledMessage, jToggleMessageCompanion, this.ICustomTabsServiceStubProxy.ArtificialStackFrames, jToggleMessageCompanion, true, 5);
            }
        } else {
            long jFlutterError = this.ICustomTabsCallbackDefault.FlutterError(mediaPeriodHolder != this.IPostMessageServiceStub.WakelockPlusApiCompanion);
            this.IPostMessageServiceStubProxy = jFlutterError;
            long j = jFlutterError - mediaPeriodHolder.ToggleMessageCompanion;
            ColorUtilsCompanion(this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1, j);
            if (this.ICustomTabsCallbackDefault.z_()) {
                this.ICustomTabsServiceStubProxy = IsEnabledMessage(this.ICustomTabsServiceStubProxy.IsEnabledMessage, j, this.ICustomTabsServiceStubProxy.ArtificialStackFrames, j, !this.IEngagementSignalsCallbackStub.IsEnabledMessage, 6);
            } else {
                PlaybackInfo playbackInfo = this.ICustomTabsServiceStubProxy;
                playbackInfo.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
                playbackInfo.WakelockPlusApiCodec = SystemClock.elapsedRealtime();
            }
        }
        this.ICustomTabsServiceStubProxy.FlutterError = this.IPostMessageServiceStub.FlutterError.ColorUtils();
        PlaybackInfo playbackInfo2 = this.ICustomTabsServiceStubProxy;
        playbackInfo2.ICustomTabsCallback = FlutterError(playbackInfo2.FlutterError);
        if (this.ICustomTabsServiceStubProxy.Messages_gKt && this.ICustomTabsServiceStubProxy.WakelockPlusApi == 3 && ColorUtilsCompanion(this.ICustomTabsServiceStubProxy._CREATION, this.ICustomTabsServiceStubProxy.IsEnabledMessage) && this.ICustomTabsServiceStubProxy.ToggleMessage.FlutterError == 1.0f) {
            float fColorUtilsCompanion = this._BOUNDARY.ColorUtilsCompanion(IsEnabledMessage(this.ICustomTabsServiceStubProxy._CREATION, this.ICustomTabsServiceStubProxy.IsEnabledMessage.IsEnabledMessage, this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1), FlutterError(this.ICustomTabsServiceStubProxy.FlutterError));
            DefaultMediaClock defaultMediaClock = this.ICustomTabsCallbackDefault;
            MediaClock mediaClock = defaultMediaClock.ColorUtilsCompanion;
            if (mediaClock == null) {
                playbackParametersX_ = defaultMediaClock.FlutterError.IsEnabledMessage;
            } else {
                playbackParametersX_ = mediaClock.x_();
            }
            if (playbackParametersX_.FlutterError != fColorUtilsCompanion) {
                PlaybackParameters playbackParameters = new PlaybackParameters(fColorUtilsCompanion, this.ICustomTabsServiceStubProxy.ToggleMessage.ColorUtilsCompanion);
                this.ColorUtilsCompanion.ColorUtils(16);
                this.ICustomTabsCallbackDefault.FlutterError(playbackParameters);
                PlaybackParameters playbackParameters2 = this.ICustomTabsServiceStubProxy.ToggleMessage;
                DefaultMediaClock defaultMediaClock2 = this.ICustomTabsCallbackDefault;
                MediaClock mediaClock2 = defaultMediaClock2.ColorUtilsCompanion;
                if (mediaClock2 == null) {
                    playbackParametersX_2 = defaultMediaClock2.FlutterError.IsEnabledMessage;
                } else {
                    playbackParametersX_2 = mediaClock2.x_();
                }
                IsEnabledMessage(playbackParameters2, playbackParametersX_2.FlutterError, false, false);
            }
        }
    }

    private Pair<MediaSource.MediaPeriodId, Long> FlutterError(Timeline timeline) {
        long j = 0;
        if (timeline.IsEnabledMessage() == 0) {
            return Pair.create(PlaybackInfo.ColorUtils(), 0L);
        }
        Pair pair = (Pair) Assertions.FlutterError(timeline.IsEnabledMessageCompanion(this.ITrustedWebActivityServiceStub, this.IEngagementSignalsCallback, timeline.ColorUtils(this.ITrustedWebActivityServiceStubProxy), C.TIME_UNSET, 0L));
        MediaSource.MediaPeriodId mediaPeriodIdIsEnabledMessageCompanion = this.IPostMessageServiceStub.IsEnabledMessageCompanion(timeline, pair.first, 0L);
        long jLongValue = ((Long) pair.second).longValue();
        if (mediaPeriodIdIsEnabledMessageCompanion.IsEnabledMessageCompanion != -1) {
            timeline.ColorUtils(mediaPeriodIdIsEnabledMessageCompanion.IsEnabledMessage, this.IEngagementSignalsCallback);
            if (mediaPeriodIdIsEnabledMessageCompanion.FlutterError == this.IEngagementSignalsCallback.FlutterError(mediaPeriodIdIsEnabledMessageCompanion.IsEnabledMessageCompanion)) {
                j = this.IEngagementSignalsCallback.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(mediaPeriodIdIsEnabledMessageCompanion, Long.valueOf(j));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ??, still in use, count: 1, list:
          (r0v1 ?? I:??[OBJECT, ARRAY]) from 0x0227: MOVE (r1v34 ?? I:??[OBJECT, ARRAY]) = (r0v1 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private void IsEnabledMessage(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ??, still in use, count: 1, list:
          (r0v1 ?? I:??[OBJECT, ARRAY]) from 0x0227: MOVE (r1v34 ?? I:??[OBJECT, ARRAY]) = (r0v1 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r37v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:88)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
        */

    private void IsEnabledMessage(Timeline timeline, Timeline timeline2) {
        if (timeline.IsEnabledMessage() == 0 && timeline2.IsEnabledMessage() == 0) {
            return;
        }
        for (int size = this.IEngagementSignalsCallbackDefault.size() - 1; size >= 0; size--) {
            if (!ColorUtils(this.IEngagementSignalsCallbackDefault.get(size), timeline, timeline2, this.ITrustedWebActivityCallbackStub, this.ITrustedWebActivityServiceStubProxy, this.ITrustedWebActivityServiceStub, this.IEngagementSignalsCallback)) {
                PlayerMessage playerMessage = this.IEngagementSignalsCallbackDefault.get(size).IsEnabledMessageCompanion;
                synchronized (playerMessage) {
                    playerMessage.FlutterError = playerMessage.FlutterError;
                    playerMessage.IsEnabledMessage = true;
                    playerMessage.notifyAll();
                }
                this.IEngagementSignalsCallbackDefault.remove(size);
            }
        }
        Collections.sort(this.IEngagementSignalsCallbackDefault);
    }
}
