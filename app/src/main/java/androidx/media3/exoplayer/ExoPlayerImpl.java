package androidx.media3.exoplayer;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.SimpleBasePlayer$$ExternalSyntheticLambda23;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.AudioBecomingNoisyManager;
import androidx.media3.exoplayer.AudioFocusManager;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.PlayerMessage;
import androidx.media3.exoplayer.StreamVolumeManager;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.spherical.CameraMotionListener;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class ExoPlayerImpl extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {
    private DecoderCounters ArtificialStackFrames;
    private boolean AudioAttributesCompatParcelizer;
    private ShuffleOrder AudioAttributesImplApi21Parcelizer;
    private MediaMetadata AudioAttributesImplApi26Parcelizer;
    private final boolean AudioAttributesImplBaseParcelizer;
    final TrackSelectorResult ColorUtils;
    final ListenerSet<Player.Listener> ColorUtilsCompanion;
    private final BandwidthMeter CoroutineDebuggingKt;
    Player.Commands FlutterError;
    private Format ICustomTabsCallback;
    private AudioManager ICustomTabsCallbackDefault;
    private final long ICustomTabsCallbackStub;
    private CueGroup ICustomTabsCallbackStubProxy;
    private final Clock ICustomTabsCallback_Parcel;
    private final ConditionVariable ICustomTabsService;
    private final ComponentListener ICustomTabsServiceDefault;
    private boolean ICustomTabsServiceStub;
    private final ExoPlayerImplInternal ICustomTabsServiceStubProxy;
    private DeviceInfo ICustomTabsService_Parcel;
    private final FrameMetadataListener IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private AudioTrack IEngagementSignalsCallbackStub;
    private final long IEngagementSignalsCallbackStubProxy;
    private long IEngagementSignalsCallback_Parcel;
    private final ExoPlayerImplInternal.PlaybackInfoUpdateListener INotificationSideChannel;
    private int INotificationSideChannelDefault;
    private SeekParameters INotificationSideChannelStub;
    private final long INotificationSideChannelStubProxy;
    private final Renderer[] INotificationSideChannel_Parcel;
    private int IPostMessageService;
    private int IPostMessageServiceDefault;
    private final MediaSource.Factory IPostMessageServiceStub;
    private boolean IPostMessageServiceStubProxy;
    private final List<MediaSourceHolderSnapshot> IPostMessageService_Parcel;
    private MediaMetadata ITrustedWebActivityCallback;
    private Surface ITrustedWebActivityCallbackDefault;
    private int ITrustedWebActivityCallbackStub;
    private PlaybackInfo ITrustedWebActivityCallbackStubProxy;
    private final Timeline.Period ITrustedWebActivityCallback_Parcel;
    private int ITrustedWebActivityService;
    private boolean ITrustedWebActivityServiceDefault;
    private PriorityTaskManager ITrustedWebActivityServiceStub;
    private ExoPlayer.PreloadConfiguration ITrustedWebActivityServiceStubProxy;
    private boolean ITrustedWebActivityService_Parcel;
    private SphericalGLSurfaceView IconCompatParcelizer;
    final AnalyticsCollector IsEnabledMessage;
    private boolean MediaBrowserCompat;
    private SurfaceHolder MediaBrowserCompatApi21Impl;
    private final StreamVolumeManager MediaBrowserCompatCallbackHandler;
    private Size MediaBrowserCompatConnectionCallback;
    private int MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
    private final boolean MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
    private final TrackSelector MediaBrowserCompatCustomActionCallback;
    private boolean MediaBrowserCompatCustomActionResultReceiver;
    private TextureView MediaBrowserCompatItemCallback;
    private Object MediaBrowserCompatItemCallbackItemCallbackApi23;
    private DecoderCounters MediaBrowserCompatItemReceiver;
    private Format MediaBrowserCompatMediaBrowserImpl;
    private int MediaBrowserCompatMediaBrowserImplApi21;
    private VideoSize MediaBrowserCompatMediaBrowserImplApi211;
    private final WakeLockManager MediaBrowserCompatMediaBrowserImplApi212;
    private final WifiLockManager MediaBrowserCompatMediaBrowserImplApi215;
    private float MediaBrowserCompatMediaBrowserImplApi216;
    final Player.Commands Messages_gKt;
    private final long RemoteActionCompatParcelizer;
    final HandlerWrapper ToggleMessage;
    private final Context ToggleMessageCompanion;
    MediaMetadata WakelockPlusApi;
    private final AudioBecomingNoisyManager WakelockPlusApiCodec;
    final Player WakelockPlusApiCompanion;
    private final Looper WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final AudioFocusManager WakelockPlusApiCompanionExternalSyntheticLambda1;
    private AudioAttributes WakelockPlusApiCompanioncodec2;
    private final CopyOnWriteArraySet<ExoPlayer.AudioOffloadListener> _BOUNDARY;
    private int _CREATION;
    private int read;
    private boolean write;

    static /* synthetic */ int ColorUtilsCompanion(int i) {
        return i == -1 ? 2 : 1;
    }

    static /* synthetic */ void ToggleMessage(ExoPlayerImpl exoPlayerImpl) {
        exoPlayerImpl.IsEnabledMessageCompanion(1, 2, Float.valueOf(exoPlayerImpl.MediaBrowserCompatMediaBrowserImplApi216 * exoPlayerImpl.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError));
    }

    static {
        MediaLibraryInfo.FlutterError("media3.exoplayer");
    }

    public ExoPlayerImpl(ExoPlayer.Builder builder) {
        PlayerId playerIdColorUtilsCompanion;
        ConditionVariable conditionVariable = new ConditionVariable();
        this.ICustomTabsService = conditionVariable;
        try {
            StringBuilder sb = new StringBuilder("Init ");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" [AndroidXMedia3/1.4.1] [");
            sb.append(Util.ColorUtils);
            sb.append("]");
            Log.IsEnabledMessageCompanion("ExoPlayerImpl", sb.toString());
            Context applicationContext = builder.Messages_gKt.getApplicationContext();
            this.ToggleMessageCompanion = applicationContext;
            AnalyticsCollector analyticsCollectorApply = builder.IsEnabledMessageCompanion.apply(builder.ColorUtils);
            this.IsEnabledMessage = analyticsCollectorApply;
            this.INotificationSideChannelDefault = builder.ICustomTabsCallbackStub;
            this.ITrustedWebActivityServiceStub = builder.ICustomTabsService;
            this.WakelockPlusApiCompanioncodec2 = builder.ColorUtilsCompanion;
            this.MediaBrowserCompatMediaBrowserImplApi21 = builder.IPostMessageService;
            this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = builder.IEngagementSignalsCallbackStubProxy;
            this.AudioAttributesCompatParcelizer = builder.ICustomTabsServiceStub;
            this.ICustomTabsCallbackStub = builder.ToggleMessage;
            byte b = 0;
            ComponentListener componentListener = new ComponentListener(this, b);
            this.ICustomTabsServiceDefault = componentListener;
            FrameMetadataListener frameMetadataListener = new FrameMetadataListener(b);
            this.IEngagementSignalsCallback = frameMetadataListener;
            Handler handler = new Handler(builder.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Renderer[] rendererArrColorUtils = builder.ICustomTabsCallbackStubProxy.get().ColorUtils(handler, componentListener, componentListener, componentListener, componentListener);
            this.INotificationSideChannel_Parcel = rendererArrColorUtils;
            Assertions.FlutterError(rendererArrColorUtils.length > 0);
            TrackSelector trackSelector = builder.ICustomTabsService_Parcel.get();
            this.MediaBrowserCompatCustomActionCallback = trackSelector;
            this.IPostMessageServiceStub = builder._CREATION.get();
            BandwidthMeter bandwidthMeter = builder.FlutterError.get();
            this.CoroutineDebuggingKt = bandwidthMeter;
            this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = builder.IEngagementSignalsCallbackStub;
            this.INotificationSideChannelStub = builder.ICustomTabsServiceStubProxy;
            this.INotificationSideChannelStubProxy = builder.ICustomTabsServiceDefault;
            this.RemoteActionCompatParcelizer = builder.IEngagementSignalsCallbackDefault;
            this.IEngagementSignalsCallbackStubProxy = builder.ICustomTabsCallbackDefault;
            this.IPostMessageServiceStubProxy = builder.ICustomTabsCallback;
            Looper looper = builder.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = looper;
            Clock clock = builder.ColorUtils;
            this.ICustomTabsCallback_Parcel = clock;
            this.WakelockPlusApiCompanion = this;
            boolean z = builder.IEngagementSignalsCallback;
            this.AudioAttributesImplBaseParcelizer = z;
            this.ColorUtilsCompanion = new ListenerSet<>(looper, clock, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda24
                @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
                public final void FlutterError(Object obj, FlagSet flagSet) {
                    ((Player.Listener) obj).onEvents(this.ColorUtilsCompanion.WakelockPlusApiCompanion, new Player.Events(flagSet));
                }
            });
            this._BOUNDARY = new CopyOnWriteArraySet<>();
            this.IPostMessageService_Parcel = new ArrayList();
            this.AudioAttributesImplApi21Parcelizer = new ShuffleOrder.DefaultShuffleOrder();
            this.ITrustedWebActivityServiceStubProxy = ExoPlayer.PreloadConfiguration.ColorUtilsCompanion;
            TrackSelectorResult trackSelectorResult = new TrackSelectorResult(new RendererConfiguration[rendererArrColorUtils.length], new ExoTrackSelection[rendererArrColorUtils.length], Tracks.FlutterError, null);
            this.ColorUtils = trackSelectorResult;
            this.ITrustedWebActivityCallback_Parcel = new Timeline.Period();
            Player.Commands.Builder builder2 = new Player.Commands.Builder();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            FlagSet.Builder builder3 = builder2.ColorUtilsCompanion;
            int i = 0;
            for (int i2 = 20; i < i2; i2 = 20) {
                int i3 = iArr[i];
                Assertions.FlutterError(!builder3.ColorUtils);
                builder3.ColorUtilsCompanion.append(i3, true);
                i++;
                frameMetadataListener = frameMetadataListener;
                iArr = iArr;
            }
            Object obj = frameMetadataListener;
            Player.Commands commandsColorUtils = builder2.IsEnabledMessageCompanion(29, trackSelector.ColorUtils()).IsEnabledMessageCompanion(23, builder.ToggleMessageCompanion).IsEnabledMessageCompanion(25, builder.ToggleMessageCompanion).IsEnabledMessageCompanion(33, builder.ToggleMessageCompanion).IsEnabledMessageCompanion(26, builder.ToggleMessageCompanion).IsEnabledMessageCompanion(34, builder.ToggleMessageCompanion).ColorUtils();
            this.Messages_gKt = commandsColorUtils;
            Player.Commands.Builder builderIsEnabledMessage = new Player.Commands.Builder().IsEnabledMessage(commandsColorUtils);
            FlagSet.Builder builder4 = builderIsEnabledMessage.ColorUtilsCompanion;
            Assertions.FlutterError(!builder4.ColorUtils);
            builder4.ColorUtilsCompanion.append(4, true);
            FlagSet.Builder builder5 = builderIsEnabledMessage.ColorUtilsCompanion;
            Assertions.FlutterError(!builder5.ColorUtils);
            builder5.ColorUtilsCompanion.append(10, true);
            this.FlutterError = builderIsEnabledMessage.ColorUtils();
            this.ToggleMessage = clock.FlutterError(looper, null);
            ExoPlayerImplInternal.PlaybackInfoUpdateListener playbackInfoUpdateListener = new ExoPlayerImplInternal.PlaybackInfoUpdateListener() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda25
                @Override // androidx.media3.exoplayer.ExoPlayerImplInternal.PlaybackInfoUpdateListener
                public final void ColorUtilsCompanion(final ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
                    final ExoPlayerImpl exoPlayerImpl = this.FlutterError;
                    exoPlayerImpl.ToggleMessage.ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda15
                        @Override // java.lang.Runnable
                        public final void run() {
                            exoPlayerImpl.ColorUtils(playbackInfoUpdate);
                        }
                    });
                }
            };
            this.INotificationSideChannel = playbackInfoUpdateListener;
            this.ITrustedWebActivityCallbackStubProxy = PlaybackInfo.IsEnabledMessage(trackSelectorResult);
            analyticsCollectorApply.FlutterError(this, looper);
            if (Util.ToggleMessage < 31) {
                playerIdColorUtilsCompanion = new PlayerId(builder._BOUNDARY);
            } else {
                playerIdColorUtilsCompanion = Api31.ColorUtilsCompanion(applicationContext, this, builder.IPostMessageServiceDefault, builder._BOUNDARY);
            }
            byte b2 = 0;
            ExoPlayerImplInternal exoPlayerImplInternal = new ExoPlayerImplInternal(rendererArrColorUtils, trackSelector, trackSelectorResult, builder.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), bandwidthMeter, this.read, this.write, analyticsCollectorApply, this.INotificationSideChannelStub, builder.ArtificialStackFrames, builder.ICustomTabsCallback_Parcel, this.IPostMessageServiceStubProxy, builder.WakelockPlusApiCompanion, looper, clock, playbackInfoUpdateListener, playerIdColorUtilsCompanion, builder.CoroutineDebuggingKt, this.ITrustedWebActivityServiceStubProxy);
            this.ICustomTabsServiceStubProxy = exoPlayerImplInternal;
            this.MediaBrowserCompatMediaBrowserImplApi216 = 1.0f;
            this.read = 0;
            this.ITrustedWebActivityCallback = MediaMetadata.FlutterError;
            this.WakelockPlusApi = MediaMetadata.FlutterError;
            this.AudioAttributesImplApi26Parcelizer = MediaMetadata.FlutterError;
            this.IPostMessageService = -1;
            if (Util.ToggleMessage < 21) {
                AudioTrack audioTrack = this.IEngagementSignalsCallbackStub;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.IEngagementSignalsCallbackStub.release();
                    this.IEngagementSignalsCallbackStub = null;
                }
                if (this.IEngagementSignalsCallbackStub == null) {
                    this.IEngagementSignalsCallbackStub = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this._CREATION = this.IEngagementSignalsCallbackStub.getAudioSessionId();
            } else {
                this._CREATION = Util.IsEnabledMessageCompanion(applicationContext);
            }
            this.ICustomTabsCallbackStubProxy = CueGroup.IsEnabledMessage;
            this.MediaBrowserCompatCustomActionResultReceiver = true;
            this.ColorUtilsCompanion.IsEnabledMessage((Player.Listener) Assertions.FlutterError(analyticsCollectorApply));
            bandwidthMeter.ColorUtils(new Handler(looper), analyticsCollectorApply);
            this._BOUNDARY.add(componentListener);
            if (builder.WakelockPlusApi > 0) {
                exoPlayerImplInternal.IsEnabledMessage = builder.WakelockPlusApi;
            }
            AudioBecomingNoisyManager audioBecomingNoisyManager = new AudioBecomingNoisyManager(builder.Messages_gKt, handler, componentListener);
            this.WakelockPlusApiCodec = audioBecomingNoisyManager;
            audioBecomingNoisyManager.ColorUtils(builder.WakelockPlusApiCompanioncodec2);
            AudioFocusManager audioFocusManager = new AudioFocusManager(builder.Messages_gKt, handler, componentListener);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = audioFocusManager;
            audioFocusManager.FlutterError(builder.WakelockPlusApiCodec ? this.WakelockPlusApiCompanioncodec2 : null);
            if (z && Util.ToggleMessage >= 23) {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                this.ICustomTabsCallbackDefault = audioManager;
                Api23.ColorUtils(audioManager, new NoSuitableOutputPlaybackSuppressionAudioDeviceCallback(this, b2), new Handler(looper));
            }
            if (builder.ToggleMessageCompanion) {
                StreamVolumeManager streamVolumeManager = new StreamVolumeManager(builder.Messages_gKt, handler, componentListener);
                this.MediaBrowserCompatCallbackHandler = streamVolumeManager;
                int iToggleMessageCompanion = Util.ToggleMessageCompanion(this.WakelockPlusApiCompanioncodec2.ToggleMessage);
                if (streamVolumeManager.ColorUtils != iToggleMessageCompanion) {
                    streamVolumeManager.ColorUtils = iToggleMessageCompanion;
                    streamVolumeManager.ColorUtils();
                    streamVolumeManager.IsEnabledMessage.ColorUtilsCompanion();
                }
            } else {
                this.MediaBrowserCompatCallbackHandler = null;
            }
            WakeLockManager wakeLockManager = new WakeLockManager(builder.Messages_gKt);
            this.MediaBrowserCompatMediaBrowserImplApi212 = wakeLockManager;
            boolean z2 = builder.IEngagementSignalsCallback_Parcel != 0;
            if (z2 && wakeLockManager.ColorUtils == null) {
                PowerManager powerManager = (PowerManager) wakeLockManager.FlutterError.getSystemService("power");
                if (powerManager == null) {
                    Log.ColorUtils("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    wakeLockManager.ColorUtils = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                    wakeLockManager.IsEnabledMessageCompanion = z2;
                    wakeLockManager.ColorUtilsCompanion();
                }
            } else {
                wakeLockManager.IsEnabledMessageCompanion = z2;
                wakeLockManager.ColorUtilsCompanion();
            }
            WifiLockManager wifiLockManager = new WifiLockManager(builder.Messages_gKt);
            this.MediaBrowserCompatMediaBrowserImplApi215 = wifiLockManager;
            boolean z3 = builder.IEngagementSignalsCallback_Parcel == 2;
            if (z3 && wifiLockManager.IsEnabledMessage == null) {
                WifiManager wifiManager = (WifiManager) wifiLockManager.ColorUtils.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    Log.ColorUtils("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    wifiLockManager.IsEnabledMessage = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                    wifiLockManager.IsEnabledMessageCompanion = z3;
                    wifiLockManager.ColorUtils();
                }
            } else {
                wifiLockManager.IsEnabledMessageCompanion = z3;
                wifiLockManager.ColorUtils();
            }
            this.ICustomTabsService_Parcel = FlutterError(this.MediaBrowserCompatCallbackHandler);
            this.MediaBrowserCompatMediaBrowserImplApi211 = VideoSize.FlutterError;
            this.MediaBrowserCompatConnectionCallback = Size.IsEnabledMessageCompanion;
            trackSelector.ColorUtils(this.WakelockPlusApiCompanioncodec2);
            IsEnabledMessageCompanion(1, 10, Integer.valueOf(this._CREATION));
            IsEnabledMessageCompanion(2, 10, Integer.valueOf(this._CREATION));
            IsEnabledMessageCompanion(1, 3, this.WakelockPlusApiCompanioncodec2);
            IsEnabledMessageCompanion(2, 4, Integer.valueOf(this.MediaBrowserCompatMediaBrowserImplApi21));
            IsEnabledMessageCompanion(2, 5, Integer.valueOf(this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21));
            IsEnabledMessageCompanion(1, 9, Boolean.valueOf(this.AudioAttributesCompatParcelizer));
            IsEnabledMessageCompanion(2, 7, obj);
            IsEnabledMessageCompanion(6, 8, obj);
            IsEnabledMessageCompanion(-1, 16, Integer.valueOf(this.INotificationSideChannelDefault));
            conditionVariable.IsEnabledMessageCompanion();
        } catch (Throwable th) {
            this.ICustomTabsService.IsEnabledMessageCompanion();
            throw th;
        }
    }

    final /* synthetic */ void ColorUtils(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        boolean z;
        this.ITrustedWebActivityService -= playbackInfoUpdate.IsEnabledMessageCompanion;
        boolean z2 = true;
        if (playbackInfoUpdate.IsEnabledMessage) {
            this.ITrustedWebActivityCallbackStub = playbackInfoUpdate.ColorUtils;
            this.ITrustedWebActivityServiceDefault = true;
        }
        if (this.ITrustedWebActivityService == 0) {
            Timeline timeline = playbackInfoUpdate.FlutterError._CREATION;
            if (this.ITrustedWebActivityCallbackStubProxy._CREATION.IsEnabledMessage() != 0 && timeline.IsEnabledMessage() == 0) {
                this.IPostMessageService = -1;
                this.IEngagementSignalsCallback_Parcel = 0L;
                this.IPostMessageServiceDefault = 0;
            }
            if (timeline.IsEnabledMessage() != 0) {
                List listAsList = Arrays.asList(((PlaylistTimeline) timeline).ColorUtils);
                Assertions.FlutterError(listAsList.size() == this.IPostMessageService_Parcel.size());
                for (int i = 0; i < listAsList.size(); i++) {
                    this.IPostMessageService_Parcel.get(i).ColorUtils = (Timeline) listAsList.get(i);
                }
            }
            boolean z3 = this.ITrustedWebActivityServiceDefault;
            long j = C.TIME_UNSET;
            if (z3) {
                if (playbackInfoUpdate.FlutterError.IsEnabledMessage.equals(this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage) && playbackInfoUpdate.FlutterError.ColorUtils == this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    z2 = false;
                }
                if (z2) {
                    if (timeline.IsEnabledMessage() == 0 || playbackInfoUpdate.FlutterError.IsEnabledMessage.IsEnabledMessageCompanion != -1) {
                        j = playbackInfoUpdate.FlutterError.ColorUtils;
                    } else {
                        MediaSource.MediaPeriodId mediaPeriodId = playbackInfoUpdate.FlutterError.IsEnabledMessage;
                        long j2 = playbackInfoUpdate.FlutterError.ColorUtils;
                        timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel);
                        j = j2 + this.ITrustedWebActivityCallback_Parcel.IsEnabledMessage;
                    }
                }
                z = z2;
            } else {
                z = false;
            }
            this.ITrustedWebActivityServiceDefault = false;
            FlutterError(playbackInfoUpdate.FlutterError, 1, z, this.ITrustedWebActivityCallbackStub, j, -1, false);
        }
    }

    private boolean ITrustedWebActivityService_Parcel() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsCallback_Parcel() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi;
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsServiceDefault() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ITrustedWebActivityService, reason: merged with bridge method [inline-methods] */
    public final ExoPlaybackException ICustomTabsCallbackStubProxy() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanion;
    }

    @Override // androidx.media3.common.Player
    public final void IPostMessageService() {
        ITrustedWebActivityServiceStub();
        boolean zICustomTabsService = ICustomTabsService();
        int iColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(zICustomTabsService, 2);
        ColorUtils(zICustomTabsService, iColorUtils, iColorUtils == -1 ? 2 : 1);
        if (this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi != 1) {
            return;
        }
        PlaybackInfo playbackInfoColorUtils = this.ITrustedWebActivityCallbackStubProxy.ColorUtils((ExoPlaybackException) null);
        PlaybackInfo playbackInfoColorUtilsCompanion = playbackInfoColorUtils.ColorUtilsCompanion(playbackInfoColorUtils._CREATION.IsEnabledMessage() == 0 ? 4 : 2);
        this.ITrustedWebActivityService++;
        this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.ColorUtilsCompanion(29).ColorUtils();
        FlutterError(playbackInfoColorUtilsCompanion, 1, false, 5, C.TIME_UNSET, -1, false);
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtils(List<MediaItem> list, boolean z) {
        ITrustedWebActivityServiceStub();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.IPostMessageServiceStub.IsEnabledMessageCompanion(list.get(i)));
        }
        ITrustedWebActivityServiceStub();
        ColorUtilsCompanion(arrayList, z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void IsEnabledMessage(MediaSource mediaSource) {
        ITrustedWebActivityServiceStub();
        List<MediaSource> listSingletonList = Collections.singletonList(mediaSource);
        ITrustedWebActivityServiceStub();
        ITrustedWebActivityServiceStub();
        ColorUtilsCompanion(listSingletonList, true);
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessageCompanion(boolean z) {
        ITrustedWebActivityServiceStub();
        int iColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(z, ICustomTabsCallback_Parcel());
        ColorUtils(z, iColorUtils, iColorUtils == -1 ? 2 : 1);
    }

    @Override // androidx.media3.common.Player
    public final boolean ICustomTabsService() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy.Messages_gKt;
    }

    @Override // androidx.media3.common.Player
    public final void FlutterError(final int i) {
        ITrustedWebActivityServiceStub();
        if (this.read != i) {
            this.read = i;
            this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.IsEnabledMessage(11, i, 0).ColorUtils();
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(8, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda26
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onRepeatModeChanged(i);
                }
            });
            ITrustedWebActivityServiceDefault();
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.common.Player
    public final int ICustomTabsService_Parcel() {
        ITrustedWebActivityServiceStub();
        return this.read;
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(final boolean z) {
        ITrustedWebActivityServiceStub();
        if (this.write != z) {
            this.write = z;
            this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.IsEnabledMessage(12, z ? 1 : 0, 0).ColorUtils();
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(9, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda17
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onShuffleModeEnabledChanged(z);
                }
            });
            ITrustedWebActivityServiceDefault();
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.common.Player
    public final boolean ICustomTabsServiceStub() {
        ITrustedWebActivityServiceStub();
        return this.write;
    }

    @Override // androidx.media3.common.BasePlayer
    public final void FlutterError(int i, long j, int i2, boolean z) {
        ITrustedWebActivityServiceStub();
        if (i == -1) {
            return;
        }
        Assertions.ColorUtilsCompanion(i >= 0);
        Timeline timeline = this.ITrustedWebActivityCallbackStubProxy._CREATION;
        if (timeline.IsEnabledMessage() != 0 && i >= timeline.IsEnabledMessage()) {
            return;
        }
        this.IsEnabledMessage.FlutterError();
        this.ITrustedWebActivityService++;
        if (IEngagementSignalsCallbackStubProxy()) {
            Log.ColorUtils("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.ITrustedWebActivityCallbackStubProxy);
            playbackInfoUpdate.ColorUtils(1);
            this.INotificationSideChannel.ColorUtilsCompanion(playbackInfoUpdate);
            return;
        }
        PlaybackInfo playbackInfoColorUtilsCompanion = this.ITrustedWebActivityCallbackStubProxy;
        if (playbackInfoColorUtilsCompanion.WakelockPlusApi == 3 || (this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi == 4 && timeline.IsEnabledMessage() != 0)) {
            playbackInfoColorUtilsCompanion = this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion(2);
        }
        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        PlaybackInfo playbackInfoIsEnabledMessageCompanion = IsEnabledMessageCompanion(playbackInfoColorUtilsCompanion, timeline, ColorUtils(timeline, i, j));
        this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.IsEnabledMessage(3, new ExoPlayerImplInternal.SeekPosition(timeline, i, Util.ColorUtilsCompanion(j))).ColorUtils();
        FlutterError(playbackInfoIsEnabledMessageCompanion, 0, true, 1, ColorUtils(playbackInfoIsEnabledMessageCompanion), iWakelockPlusApiCompanionExternalSyntheticLambda1, z);
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtils(PlaybackParameters playbackParameters) {
        ITrustedWebActivityServiceStub();
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.ColorUtils;
        }
        if (this.ITrustedWebActivityCallbackStubProxy.ToggleMessage.equals(playbackParameters)) {
            return;
        }
        PlaybackInfo playbackInfoIsEnabledMessage = this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage(playbackParameters);
        this.ITrustedWebActivityService++;
        this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.IsEnabledMessage(4, playbackParameters).ColorUtils();
        FlutterError(playbackInfoIsEnabledMessage, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    @Override // androidx.media3.common.Player
    public final PlaybackParameters ICustomTabsCallbackStub() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy.ToggleMessage;
    }

    @Override // androidx.media3.common.Player
    public final void IEngagementSignalsCallback_Parcel() {
        ITrustedWebActivityServiceStub();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(ICustomTabsService(), 1);
        ColorUtils((ExoPlaybackException) null);
        this.ICustomTabsCallbackStubProxy = new CueGroup(ImmutableList.of(), this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void IPostMessageService_Parcel() {
        StreamVolumeManager.VolumeChangeReceiver volumeChangeReceiver;
        AudioTrack audioTrack;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.4.1] [");
        sb.append(Util.ColorUtils);
        sb.append("] [");
        sb.append(MediaLibraryInfo.IsEnabledMessage());
        sb.append("]");
        Log.IsEnabledMessageCompanion("ExoPlayerImpl", sb.toString());
        ITrustedWebActivityServiceStub();
        if (Util.ToggleMessage < 21 && (audioTrack = this.IEngagementSignalsCallbackStub) != null) {
            audioTrack.release();
            this.IEngagementSignalsCallbackStub = null;
        }
        this.WakelockPlusApiCodec.ColorUtils(false);
        StreamVolumeManager streamVolumeManager = this.MediaBrowserCompatCallbackHandler;
        if (streamVolumeManager != null && (volumeChangeReceiver = streamVolumeManager.ColorUtilsCompanion) != null) {
            try {
                streamVolumeManager.IsEnabledMessageCompanion.unregisterReceiver(volumeChangeReceiver);
            } catch (RuntimeException e) {
                Log.IsEnabledMessage("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            streamVolumeManager.ColorUtilsCompanion = null;
        }
        WakeLockManager wakeLockManager = this.MediaBrowserCompatMediaBrowserImplApi212;
        wakeLockManager.ColorUtilsCompanion = false;
        wakeLockManager.ColorUtilsCompanion();
        WifiLockManager wifiLockManager = this.MediaBrowserCompatMediaBrowserImplApi215;
        wifiLockManager.FlutterError = false;
        wifiLockManager.ColorUtils();
        AudioFocusManager audioFocusManager = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        audioFocusManager.IsEnabledMessageCompanion = null;
        audioFocusManager.FlutterError();
        audioFocusManager.IsEnabledMessage(0);
        if (!this.ICustomTabsServiceStubProxy.IsEnabledMessageCompanion()) {
            ListenerSet<Player.Listener> listenerSet = this.ColorUtilsCompanion;
            listenerSet.IsEnabledMessageCompanion(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda16
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onPlayerError(ExoPlaybackException.ColorUtilsCompanion(new ExoTimeoutException(1), 1003));
                }
            });
            listenerSet.IsEnabledMessageCompanion();
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        this.ToggleMessage.IsEnabledMessage();
        this.CoroutineDebuggingKt.FlutterError(this.IsEnabledMessage);
        if (this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            this.ITrustedWebActivityCallbackStubProxy = this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage();
        }
        PlaybackInfo playbackInfoColorUtilsCompanion = this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion(1);
        this.ITrustedWebActivityCallbackStubProxy = playbackInfoColorUtilsCompanion;
        PlaybackInfo playbackInfoIsEnabledMessageCompanion = playbackInfoColorUtilsCompanion.IsEnabledMessageCompanion(playbackInfoColorUtilsCompanion.IsEnabledMessage);
        this.ITrustedWebActivityCallbackStubProxy = playbackInfoIsEnabledMessageCompanion;
        playbackInfoIsEnabledMessageCompanion.FlutterError = playbackInfoIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.ITrustedWebActivityCallbackStubProxy.ICustomTabsCallback = 0L;
        this.IsEnabledMessage.ColorUtils();
        this.MediaBrowserCompatCustomActionCallback.FlutterError();
        ITrustedWebActivityCallback_Parcel();
        Surface surface = this.ITrustedWebActivityCallbackDefault;
        if (surface != null) {
            surface.release();
            this.ITrustedWebActivityCallbackDefault = null;
        }
        if (this.IEngagementSignalsCallbackDefault) {
            ((PriorityTaskManager) Assertions.FlutterError(this.ITrustedWebActivityServiceStub)).IsEnabledMessageCompanion(this.INotificationSideChannelDefault);
            this.IEngagementSignalsCallbackDefault = false;
        }
        this.ICustomTabsCallbackStubProxy = CueGroup.IsEnabledMessage;
        this.ITrustedWebActivityService_Parcel = true;
    }

    @Override // androidx.media3.common.Player
    public final int _CREATION() {
        ITrustedWebActivityServiceStub();
        if (this.ITrustedWebActivityCallbackStubProxy._CREATION.IsEnabledMessage() == 0) {
            return this.IPostMessageServiceDefault;
        }
        return this.ITrustedWebActivityCallbackStubProxy._CREATION.ColorUtils(this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.IsEnabledMessage);
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        ITrustedWebActivityServiceStub();
        int iColorUtilsCompanion = ColorUtilsCompanion(this.ITrustedWebActivityCallbackStubProxy);
        if (iColorUtilsCompanion == -1) {
            return 0;
        }
        return iColorUtilsCompanion;
    }

    @Override // androidx.media3.common.Player
    public final long _BOUNDARY() {
        ITrustedWebActivityServiceStub();
        if (IEngagementSignalsCallbackStubProxy()) {
            MediaSource.MediaPeriodId mediaPeriodId = this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage;
            this.ITrustedWebActivityCallbackStubProxy._CREATION.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel);
            return Util.ColorUtils(this.ITrustedWebActivityCallback_Parcel.IsEnabledMessageCompanion(mediaPeriodId.IsEnabledMessageCompanion, mediaPeriodId.FlutterError));
        }
        return ColorUtils();
    }

    @Override // androidx.media3.common.Player
    public final long CoroutineDebuggingKt() {
        ITrustedWebActivityServiceStub();
        return Util.ColorUtils(ColorUtils(this.ITrustedWebActivityCallbackStubProxy));
    }

    @Override // androidx.media3.common.Player
    public final long w_() {
        ITrustedWebActivityServiceStub();
        if (IEngagementSignalsCallbackStubProxy()) {
            if (this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion.equals(this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage)) {
                return Util.ColorUtils(this.ITrustedWebActivityCallbackStubProxy.FlutterError);
            }
            return _BOUNDARY();
        }
        ITrustedWebActivityServiceStub();
        if (this.ITrustedWebActivityCallbackStubProxy._CREATION.IsEnabledMessage() == 0) {
            return this.IEngagementSignalsCallback_Parcel;
        }
        if (this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion.ColorUtilsCompanion != this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.ColorUtilsCompanion) {
            return Util.ColorUtils(this.ITrustedWebActivityCallbackStubProxy._CREATION.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda1(), this.IsEnabledMessageCompanion, 0L).ColorUtils);
        }
        long j = this.ITrustedWebActivityCallbackStubProxy.FlutterError;
        if (this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion.IsEnabledMessageCompanion != -1) {
            Timeline.Period periodColorUtils = this.ITrustedWebActivityCallbackStubProxy._CREATION.ColorUtils(this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel);
            long jColorUtils = periodColorUtils.ColorUtils(this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion.IsEnabledMessageCompanion);
            j = jColorUtils == Long.MIN_VALUE ? periodColorUtils.FlutterError : jColorUtils;
        }
        this.ITrustedWebActivityCallbackStubProxy._CREATION.ColorUtils(this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel);
        return Util.ColorUtils(j + this.ITrustedWebActivityCallback_Parcel.IsEnabledMessage);
    }

    @Override // androidx.media3.common.Player
    public final long IEngagementSignalsCallbackDefault() {
        ITrustedWebActivityServiceStub();
        return Util.ColorUtils(this.ITrustedWebActivityCallbackStubProxy.ICustomTabsCallback);
    }

    @Override // androidx.media3.common.Player
    public final boolean IEngagementSignalsCallbackStubProxy() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.IsEnabledMessageCompanion != -1;
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCodec() {
        ITrustedWebActivityServiceStub();
        if (IEngagementSignalsCallbackStubProxy()) {
            return this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.IsEnabledMessageCompanion;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final int WakelockPlusApiCompanioncodec2() {
        ITrustedWebActivityServiceStub();
        if (IEngagementSignalsCallbackStubProxy()) {
            return this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.FlutterError;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final long ArtificialStackFrames() {
        ITrustedWebActivityServiceStub();
        return IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy);
    }

    @Override // androidx.media3.common.Player
    public final Tracks ICustomTabsCallback() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy._BOUNDARY.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.common.Player
    public final TrackSelectionParameters ICustomTabsServiceStubProxy() {
        ITrustedWebActivityServiceStub();
        return this.MediaBrowserCompatCustomActionCallback.ColorUtilsCompanion();
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(final TrackSelectionParameters trackSelectionParameters) {
        ITrustedWebActivityServiceStub();
        if (!this.MediaBrowserCompatCustomActionCallback.ColorUtils() || trackSelectionParameters.equals(this.MediaBrowserCompatCustomActionCallback.ColorUtilsCompanion())) {
            return;
        }
        this.MediaBrowserCompatCustomActionCallback.IsEnabledMessage(trackSelectionParameters);
        ListenerSet<Player.Listener> listenerSet = this.ColorUtilsCompanion;
        listenerSet.IsEnabledMessageCompanion(19, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda11
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((Player.Listener) obj).onTrackSelectionParametersChanged(trackSelectionParameters);
            }
        });
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player
    public final Timeline ICustomTabsCallbackDefault() {
        ITrustedWebActivityServiceStub();
        return this.ITrustedWebActivityCallbackStubProxy._CREATION;
    }

    @Override // androidx.media3.common.Player
    public final VideoSize IEngagementSignalsCallback() {
        ITrustedWebActivityServiceStub();
        return this.MediaBrowserCompatMediaBrowserImplApi211;
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessage(Surface surface) {
        ITrustedWebActivityServiceStub();
        ITrustedWebActivityCallback_Parcel();
        ColorUtils(surface);
        int i = surface == null ? 0 : -1;
        IsEnabledMessage(i, i);
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(final AudioAttributes audioAttributes, boolean z) {
        int iToggleMessageCompanion;
        ITrustedWebActivityServiceStub();
        if (this.ITrustedWebActivityService_Parcel) {
            return;
        }
        if (!Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, audioAttributes)) {
            this.WakelockPlusApiCompanioncodec2 = audioAttributes;
            IsEnabledMessageCompanion(1, 3, audioAttributes);
            StreamVolumeManager streamVolumeManager = this.MediaBrowserCompatCallbackHandler;
            if (streamVolumeManager != null && streamVolumeManager.ColorUtils != (iToggleMessageCompanion = Util.ToggleMessageCompanion(audioAttributes.ToggleMessage))) {
                streamVolumeManager.ColorUtils = iToggleMessageCompanion;
                streamVolumeManager.ColorUtils();
                streamVolumeManager.IsEnabledMessage.ColorUtilsCompanion();
            }
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(20, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda22
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onAudioAttributesChanged(audioAttributes);
                }
            });
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(z ? audioAttributes : null);
        this.MediaBrowserCompatCustomActionCallback.ColorUtils(audioAttributes);
        boolean zICustomTabsService = ICustomTabsService();
        int iColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(zICustomTabsService, ICustomTabsCallback_Parcel());
        ColorUtils(zICustomTabsService, iColorUtils, iColorUtils == -1 ? 2 : 1);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final int ITrustedWebActivityCallbackDefault() {
        ITrustedWebActivityServiceStub();
        return this._CREATION;
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessage(float f) {
        ITrustedWebActivityServiceStub();
        final float fColorUtilsCompanion = Util.ColorUtilsCompanion(f, 0.0f, 1.0f);
        if (this.MediaBrowserCompatMediaBrowserImplApi216 == fColorUtilsCompanion) {
            return;
        }
        this.MediaBrowserCompatMediaBrowserImplApi216 = fColorUtilsCompanion;
        IsEnabledMessageCompanion(1, 2, Float.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError * fColorUtilsCompanion));
        ListenerSet<Player.Listener> listenerSet = this.ColorUtilsCompanion;
        listenerSet.IsEnabledMessageCompanion(22, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda19
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((Player.Listener) obj).onVolumeChanged(fColorUtilsCompanion);
            }
        });
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player
    public final float IPostMessageServiceDefault() {
        ITrustedWebActivityServiceStub();
        return this.MediaBrowserCompatMediaBrowserImplApi216;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void ColorUtils(final boolean z) {
        ITrustedWebActivityServiceStub();
        if (this.AudioAttributesCompatParcelizer == z) {
            return;
        }
        this.AudioAttributesCompatParcelizer = z;
        IsEnabledMessageCompanion(1, 9, Boolean.valueOf(z));
        ListenerSet<Player.Listener> listenerSet = this.ColorUtilsCompanion;
        listenerSet.IsEnabledMessageCompanion(23, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda20
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(z);
            }
        });
        listenerSet.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Format ITrustedWebActivityCallback() {
        ITrustedWebActivityServiceStub();
        return this.MediaBrowserCompatMediaBrowserImpl;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final Format IPostMessageServiceStub() {
        ITrustedWebActivityServiceStub();
        return this.ICustomTabsCallback;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final DecoderCounters IPostMessageServiceStubProxy() {
        ITrustedWebActivityServiceStub();
        return this.MediaBrowserCompatItemReceiver;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final DecoderCounters IEngagementSignalsCallbackStub() {
        ITrustedWebActivityServiceStub();
        return this.ArtificialStackFrames;
    }

    @Override // androidx.media3.common.Player
    public final void ColorUtilsCompanion(Player.Listener listener) {
        this.ColorUtilsCompanion.IsEnabledMessage((Player.Listener) Assertions.FlutterError(listener));
    }

    private void ColorUtils(ExoPlaybackException exoPlaybackException) {
        PlaybackInfo playbackInfo = this.ITrustedWebActivityCallbackStubProxy;
        PlaybackInfo playbackInfoIsEnabledMessageCompanion = playbackInfo.IsEnabledMessageCompanion(playbackInfo.IsEnabledMessage);
        playbackInfoIsEnabledMessageCompanion.FlutterError = playbackInfoIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
        playbackInfoIsEnabledMessageCompanion.ICustomTabsCallback = 0L;
        PlaybackInfo playbackInfoColorUtilsCompanion = playbackInfoIsEnabledMessageCompanion.ColorUtilsCompanion(1);
        if (exoPlaybackException != null) {
            playbackInfoColorUtilsCompanion = playbackInfoColorUtilsCompanion.ColorUtils(exoPlaybackException);
        }
        this.ITrustedWebActivityService++;
        this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.ColorUtilsCompanion(6).ColorUtils();
        FlutterError(playbackInfoColorUtilsCompanion, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    private int ColorUtilsCompanion(PlaybackInfo playbackInfo) {
        if (playbackInfo._CREATION.IsEnabledMessage() == 0) {
            return this.IPostMessageService;
        }
        return playbackInfo._CREATION.ColorUtils(playbackInfo.IsEnabledMessage.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel).Messages_gKt;
    }

    private long IsEnabledMessageCompanion(PlaybackInfo playbackInfo) {
        if (playbackInfo.IsEnabledMessage.IsEnabledMessageCompanion != -1) {
            playbackInfo._CREATION.ColorUtils(playbackInfo.IsEnabledMessage.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel);
            if (playbackInfo.ArtificialStackFrames != C.TIME_UNSET) {
                return Util.ColorUtils(this.ITrustedWebActivityCallback_Parcel.IsEnabledMessage) + Util.ColorUtils(playbackInfo.ArtificialStackFrames);
            }
            return Util.ColorUtils(playbackInfo._CREATION.IsEnabledMessageCompanion(ColorUtilsCompanion(playbackInfo), this.IsEnabledMessageCompanion, 0L).IsEnabledMessageCompanion);
        }
        return Util.ColorUtils(ColorUtils(playbackInfo));
    }

    private long ColorUtils(PlaybackInfo playbackInfo) {
        long jIsEnabledMessageCompanion;
        if (playbackInfo._CREATION.IsEnabledMessage() == 0) {
            return Util.ColorUtilsCompanion(this.IEngagementSignalsCallback_Parcel);
        }
        if (playbackInfo.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            jIsEnabledMessageCompanion = playbackInfo.IsEnabledMessageCompanion();
        } else {
            jIsEnabledMessageCompanion = playbackInfo.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        if (playbackInfo.IsEnabledMessage.IsEnabledMessageCompanion != -1) {
            return jIsEnabledMessageCompanion;
        }
        playbackInfo._CREATION.ColorUtils(playbackInfo.IsEnabledMessage.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel);
        return jIsEnabledMessageCompanion + this.ITrustedWebActivityCallback_Parcel.IsEnabledMessage;
    }

    private void FlutterError(final PlaybackInfo playbackInfo, final int i, boolean z, final int i2, long j, int i3, boolean z2) {
        PlaybackInfo playbackInfo2 = this.ITrustedWebActivityCallbackStubProxy;
        this.ITrustedWebActivityCallbackStubProxy = playbackInfo;
        boolean z3 = !playbackInfo2._CREATION.equals(playbackInfo._CREATION);
        Pair<Boolean, Integer> pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(playbackInfo, playbackInfo2, z, i2, z3, z2);
        boolean zBooleanValue = ((Boolean) pairIsEnabledMessageCompanion.first).booleanValue();
        final int iIntValue = ((Integer) pairIsEnabledMessageCompanion.second).intValue();
        if (zBooleanValue) {
            mediaItem = playbackInfo._CREATION.IsEnabledMessage() != 0 ? playbackInfo._CREATION.IsEnabledMessageCompanion(playbackInfo._CREATION.ColorUtils(playbackInfo.IsEnabledMessage.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel).Messages_gKt, this.IsEnabledMessageCompanion, 0L).ArtificialStackFrames : null;
            this.AudioAttributesImplApi26Parcelizer = MediaMetadata.FlutterError;
        }
        if (zBooleanValue || !playbackInfo2.ICustomTabsCallbackDefault.equals(playbackInfo.ICustomTabsCallbackDefault)) {
            this.AudioAttributesImplApi26Parcelizer = new MediaMetadata(new MediaMetadata.Builder(this.AudioAttributesImplApi26Parcelizer, (byte) 0).ColorUtilsCompanion(playbackInfo.ICustomTabsCallbackDefault), (byte) 0);
        }
        MediaMetadata mediaMetadataITrustedWebActivityCallbackStubProxy = ITrustedWebActivityCallbackStubProxy();
        boolean zEquals = mediaMetadataITrustedWebActivityCallbackStubProxy.equals(this.ITrustedWebActivityCallback);
        this.ITrustedWebActivityCallback = mediaMetadataITrustedWebActivityCallbackStubProxy;
        boolean z4 = playbackInfo2.Messages_gKt != playbackInfo.Messages_gKt;
        boolean z5 = playbackInfo2.WakelockPlusApi != playbackInfo.WakelockPlusApi;
        if (z5 || z4) {
            INotificationSideChannel();
        }
        boolean z6 = playbackInfo2.IsEnabledMessageCompanion != playbackInfo.IsEnabledMessageCompanion;
        if (z6) {
            IsEnabledMessage(playbackInfo.IsEnabledMessageCompanion);
        }
        if (z3) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(0, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda27
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    listener.onTimelineChanged(playbackInfo._CREATION, i);
                }
            });
        }
        if (z) {
            final Player.PositionInfo positionInfoColorUtilsCompanion = ColorUtilsCompanion(i2, playbackInfo2, i3);
            final Player.PositionInfo positionInfoFlutterError = FlutterError(j);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(11, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ExoPlayerImpl.ColorUtils(i2, positionInfoColorUtilsCompanion, positionInfoFlutterError, (Player.Listener) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda6
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onMediaItemTransition(mediaItem, iIntValue);
                }
            });
        }
        if (playbackInfo2.WakelockPlusApiCompanion != playbackInfo.WakelockPlusApiCompanion) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda7
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onPlayerErrorChanged(playbackInfo.WakelockPlusApiCompanion);
                }
            });
            if (playbackInfo.WakelockPlusApiCompanion != null) {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda8
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void FlutterError(Object obj) {
                        ((Player.Listener) obj).onPlayerError(playbackInfo.WakelockPlusApiCompanion);
                    }
                });
            }
        }
        if (playbackInfo2._BOUNDARY != playbackInfo._BOUNDARY) {
            this.MediaBrowserCompatCustomActionCallback.IsEnabledMessage(playbackInfo._BOUNDARY.ColorUtils);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(2, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda9
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onTracksChanged(playbackInfo._BOUNDARY.IsEnabledMessageCompanion);
                }
            });
        }
        if (!zEquals) {
            final MediaMetadata mediaMetadata = this.ITrustedWebActivityCallback;
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(14, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda10
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onMediaMetadataChanged(mediaMetadata);
                }
            });
        }
        if (z6) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(3, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda12
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ExoPlayerImpl.FlutterError(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (z5 || z4) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(-1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda13
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    PlaybackInfo playbackInfo3 = playbackInfo;
                    ((Player.Listener) obj).onPlayerStateChanged(playbackInfo3.Messages_gKt, playbackInfo3.WakelockPlusApi);
                }
            });
        }
        if (z5) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(4, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda14
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onPlaybackStateChanged(playbackInfo.WakelockPlusApi);
                }
            });
        }
        if (z4 || playbackInfo2.ToggleMessageCompanion != playbackInfo.ToggleMessageCompanion) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(5, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda1
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    PlaybackInfo playbackInfo3 = playbackInfo;
                    ((Player.Listener) obj).onPlayWhenReadyChanged(playbackInfo3.Messages_gKt, playbackInfo3.ToggleMessageCompanion);
                }
            });
        }
        if (playbackInfo2.WakelockPlusApiCompanioncodec2 != playbackInfo.WakelockPlusApiCompanioncodec2) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(6, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda2
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onPlaybackSuppressionReasonChanged(playbackInfo.WakelockPlusApiCompanioncodec2);
                }
            });
        }
        if ((playbackInfo2.WakelockPlusApi == 3 && playbackInfo2.Messages_gKt && playbackInfo2.WakelockPlusApiCompanioncodec2 == 0) != (playbackInfo.WakelockPlusApi == 3 && playbackInfo.Messages_gKt && playbackInfo.WakelockPlusApiCompanioncodec2 == 0)) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(7, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda3
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    PlaybackInfo playbackInfo3 = playbackInfo;
                    ((Player.Listener) obj).onIsPlayingChanged(playbackInfo3.WakelockPlusApi == 3 && playbackInfo3.Messages_gKt && playbackInfo3.WakelockPlusApiCompanioncodec2 == 0);
                }
            });
        }
        if (!playbackInfo2.ToggleMessage.equals(playbackInfo.ToggleMessage)) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(12, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda4
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onPlaybackParametersChanged(playbackInfo.ToggleMessage);
                }
            });
        }
        ITrustedWebActivityServiceDefault();
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        if (playbackInfo2.WakelockPlusApiCompanionExternalSyntheticLambda0 != playbackInfo.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            for (ExoPlayer.AudioOffloadListener audioOffloadListener : this._BOUNDARY) {
                boolean z7 = playbackInfo.WakelockPlusApiCompanionExternalSyntheticLambda0;
                audioOffloadListener.ColorUtils();
            }
        }
    }

    static /* synthetic */ void ColorUtils(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i);
    }

    static /* synthetic */ void FlutterError(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onLoadingChanged(playbackInfo.IsEnabledMessageCompanion);
        listener.onIsLoadingChanged(playbackInfo.IsEnabledMessageCompanion);
    }

    private Player.PositionInfo ColorUtilsCompanion(int i, PlaybackInfo playbackInfo, int i2) {
        Object obj;
        int i3;
        int iColorUtils;
        Object obj2;
        MediaItem mediaItem;
        long jIsEnabledMessage;
        long jIsEnabledMessage2;
        Timeline.Period period = new Timeline.Period();
        if (playbackInfo._CREATION.IsEnabledMessage() == 0) {
            i3 = i2;
            obj2 = null;
            mediaItem = null;
            obj = null;
            iColorUtils = -1;
        } else {
            Object obj3 = playbackInfo.IsEnabledMessage.IsEnabledMessage;
            playbackInfo._CREATION.ColorUtils(obj3, period);
            int i4 = period.Messages_gKt;
            obj = obj3;
            i3 = i4;
            iColorUtils = playbackInfo._CREATION.ColorUtils(obj3);
            obj2 = playbackInfo._CREATION.IsEnabledMessageCompanion(i4, this.IsEnabledMessageCompanion, 0L).CoroutineDebuggingKt;
            mediaItem = this.IsEnabledMessageCompanion.ArtificialStackFrames;
        }
        if (i == 0) {
            if (playbackInfo.IsEnabledMessage.IsEnabledMessageCompanion != -1) {
                jIsEnabledMessage = period.IsEnabledMessageCompanion(playbackInfo.IsEnabledMessage.IsEnabledMessageCompanion, playbackInfo.IsEnabledMessage.FlutterError);
                jIsEnabledMessage2 = IsEnabledMessage(playbackInfo);
            } else {
                if (playbackInfo.IsEnabledMessage.ColorUtils != -1) {
                    jIsEnabledMessage = IsEnabledMessage(this.ITrustedWebActivityCallbackStubProxy);
                } else {
                    jIsEnabledMessage = period.IsEnabledMessage + period.FlutterError;
                }
                jIsEnabledMessage2 = jIsEnabledMessage;
            }
        } else if (playbackInfo.IsEnabledMessage.IsEnabledMessageCompanion != -1) {
            jIsEnabledMessage = playbackInfo.WakelockPlusApiCompanionExternalSyntheticLambda1;
            jIsEnabledMessage2 = IsEnabledMessage(playbackInfo);
        } else {
            jIsEnabledMessage = period.IsEnabledMessage + playbackInfo.WakelockPlusApiCompanionExternalSyntheticLambda1;
            jIsEnabledMessage2 = jIsEnabledMessage;
        }
        return new Player.PositionInfo(obj2, i3, mediaItem, obj, iColorUtils, Util.ColorUtils(jIsEnabledMessage), Util.ColorUtils(jIsEnabledMessage2), playbackInfo.IsEnabledMessage.IsEnabledMessageCompanion, playbackInfo.IsEnabledMessage.FlutterError);
    }

    private Player.PositionInfo FlutterError(long j) {
        Object obj;
        int i;
        MediaItem mediaItem;
        Object obj2;
        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (this.ITrustedWebActivityCallbackStubProxy._CREATION.IsEnabledMessage() == 0) {
            mediaItem = null;
            obj = null;
            obj2 = null;
            i = -1;
        } else {
            Object obj3 = this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.IsEnabledMessage;
            this.ITrustedWebActivityCallbackStubProxy._CREATION.ColorUtils(obj3, this.ITrustedWebActivityCallback_Parcel);
            int iColorUtils = this.ITrustedWebActivityCallbackStubProxy._CREATION.ColorUtils(obj3);
            obj = this.ITrustedWebActivityCallbackStubProxy._CREATION.IsEnabledMessageCompanion(iWakelockPlusApiCompanionExternalSyntheticLambda1, this.IsEnabledMessageCompanion, 0L).CoroutineDebuggingKt;
            i = iColorUtils;
            mediaItem = this.IsEnabledMessageCompanion.ArtificialStackFrames;
            obj2 = obj3;
        }
        long jColorUtils = Util.ColorUtils(j);
        return new Player.PositionInfo(obj, iWakelockPlusApiCompanionExternalSyntheticLambda1, mediaItem, obj2, i, jColorUtils, this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.IsEnabledMessageCompanion != -1 ? Util.ColorUtils(IsEnabledMessage(this.ITrustedWebActivityCallbackStubProxy)) : jColorUtils, this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.IsEnabledMessageCompanion, this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.FlutterError);
    }

    private static long IsEnabledMessage(PlaybackInfo playbackInfo) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        playbackInfo._CREATION.ColorUtils(playbackInfo.IsEnabledMessage.IsEnabledMessage, period);
        if (playbackInfo.ArtificialStackFrames != C.TIME_UNSET) {
            return period.IsEnabledMessage + playbackInfo.ArtificialStackFrames;
        }
        return playbackInfo._CREATION.IsEnabledMessageCompanion(period.Messages_gKt, window, 0L).IsEnabledMessageCompanion;
    }

    private Pair<Boolean, Integer> IsEnabledMessageCompanion(PlaybackInfo playbackInfo, PlaybackInfo playbackInfo2, boolean z, int i, boolean z2, boolean z3) {
        Timeline timeline = playbackInfo2._CREATION;
        Timeline timeline2 = playbackInfo._CREATION;
        int i2 = 1;
        boolean z4 = timeline2.IsEnabledMessage() == 0;
        Boolean bool = Boolean.FALSE;
        if (z4 && timeline.IsEnabledMessage() == 0) {
            return new Pair<>(bool, -1);
        }
        if ((timeline2.IsEnabledMessage() == 0) != (timeline.IsEnabledMessage() == 0)) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (timeline.IsEnabledMessageCompanion(timeline.ColorUtils(playbackInfo2.IsEnabledMessage.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel).Messages_gKt, this.IsEnabledMessageCompanion, 0L).CoroutineDebuggingKt.equals(timeline2.IsEnabledMessageCompanion(timeline2.ColorUtils(playbackInfo.IsEnabledMessage.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel).Messages_gKt, this.IsEnabledMessageCompanion, 0L).CoroutineDebuggingKt)) {
            if (z && i == 0 && playbackInfo2.IsEnabledMessage.ColorUtilsCompanion < playbackInfo.IsEnabledMessage.ColorUtilsCompanion) {
                return new Pair<>(Boolean.TRUE, 0);
            }
            if (z && i == 1 && z3) {
                return new Pair<>(Boolean.TRUE, 2);
            }
            return new Pair<>(bool, -1);
        }
        if (!z || i != 0) {
            if (z && i == 1) {
                i2 = 2;
            } else {
                if (!z2) {
                    throw new IllegalStateException();
                }
                i2 = 3;
            }
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i2));
    }

    private void ITrustedWebActivityServiceDefault() {
        Player.Commands commands = this.FlutterError;
        Player.Commands commandsIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, this.Messages_gKt);
        this.FlutterError = commandsIsEnabledMessageCompanion;
        if (commandsIsEnabledMessageCompanion.equals(commands)) {
            return;
        }
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(13, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda21
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((Player.Listener) obj).onAvailableCommandsChanged(this.FlutterError.FlutterError);
            }
        });
    }

    private void ColorUtilsCompanion(List<MediaSource> list, boolean z) {
        int iColorUtils;
        int iColorUtilsCompanion = ColorUtilsCompanion(this.ITrustedWebActivityCallbackStubProxy);
        long jCoroutineDebuggingKt = CoroutineDebuggingKt();
        this.ITrustedWebActivityService++;
        if (!this.IPostMessageService_Parcel.isEmpty()) {
            int size = this.IPostMessageService_Parcel.size();
            for (int i = size - 1; i >= 0; i--) {
                this.IPostMessageService_Parcel.remove(i);
            }
            this.AudioAttributesImplApi21Parcelizer = this.AudioAttributesImplApi21Parcelizer.ColorUtilsCompanion(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            MediaSourceList.MediaSourceHolder mediaSourceHolder = new MediaSourceList.MediaSourceHolder(list.get(i2), this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
            arrayList.add(mediaSourceHolder);
            this.IPostMessageService_Parcel.add(i2, new MediaSourceHolderSnapshot(mediaSourceHolder.IsEnabledMessage, mediaSourceHolder.FlutterError));
        }
        this.AudioAttributesImplApi21Parcelizer = this.AudioAttributesImplApi21Parcelizer.IsEnabledMessage(0, arrayList.size());
        PlaylistTimeline playlistTimeline = new PlaylistTimeline(this.IPostMessageService_Parcel, this.AudioAttributesImplApi21Parcelizer);
        if (playlistTimeline.IsEnabledMessage() != 0 && -1 >= playlistTimeline.IsEnabledMessage()) {
            throw new IllegalSeekPositionException(playlistTimeline, -1, C.TIME_UNSET);
        }
        if (z) {
            iColorUtils = playlistTimeline.ColorUtils(this.write);
            jCoroutineDebuggingKt = -9223372036854775807L;
        } else {
            iColorUtils = iColorUtilsCompanion;
        }
        PlaybackInfo playbackInfoIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy, playlistTimeline, ColorUtils(playlistTimeline, iColorUtils, jCoroutineDebuggingKt));
        int i3 = playbackInfoIsEnabledMessageCompanion.WakelockPlusApi;
        if (iColorUtils != -1 && playbackInfoIsEnabledMessageCompanion.WakelockPlusApi != 1) {
            i3 = (playlistTimeline.IsEnabledMessage() != 0 && iColorUtils < playlistTimeline.IsEnabledMessage()) ? 2 : 4;
        }
        PlaybackInfo playbackInfoColorUtilsCompanion = playbackInfoIsEnabledMessageCompanion.ColorUtilsCompanion(i3);
        this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.IsEnabledMessage(17, new ExoPlayerImplInternal.MediaSourceListUpdateMessage(arrayList, this.AudioAttributesImplApi21Parcelizer, iColorUtils, Util.ColorUtilsCompanion(jCoroutineDebuggingKt), (byte) 0)).ColorUtils();
        FlutterError(playbackInfoColorUtilsCompanion, 0, (this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage.IsEnabledMessage.equals(playbackInfoColorUtilsCompanion.IsEnabledMessage.IsEnabledMessage) || this.ITrustedWebActivityCallbackStubProxy._CREATION.IsEnabledMessage() == 0) ? false : true, 4, ColorUtils(playbackInfoColorUtilsCompanion), -1, false);
    }

    private PlayerMessage FlutterError(PlayerMessage.Target target) {
        int iColorUtilsCompanion = ColorUtilsCompanion(this.ITrustedWebActivityCallbackStubProxy);
        ExoPlayerImplInternal exoPlayerImplInternal = this.ICustomTabsServiceStubProxy;
        Timeline timeline = this.ITrustedWebActivityCallbackStubProxy._CREATION;
        if (iColorUtilsCompanion == -1) {
            iColorUtilsCompanion = 0;
        }
        return new PlayerMessage(exoPlayerImplInternal, target, timeline, iColorUtilsCompanion, this.ICustomTabsCallback_Parcel, this.ICustomTabsServiceStubProxy.IsEnabledMessageCompanion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaMetadata ITrustedWebActivityCallbackStubProxy() {
        Timeline timelineICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        if (timelineICustomTabsCallbackDefault.IsEnabledMessage() == 0) {
            return this.AudioAttributesImplApi26Parcelizer;
        }
        return new MediaMetadata(new MediaMetadata.Builder(this.AudioAttributesImplApi26Parcelizer, (byte) 0).IsEnabledMessageCompanion(timelineICustomTabsCallbackDefault.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda1(), this.IsEnabledMessageCompanion, 0L).ArtificialStackFrames.Messages_gKt), (byte) 0);
    }

    private void ITrustedWebActivityCallback_Parcel() {
        if (this.IconCompatParcelizer != null) {
            PlayerMessage playerMessageFlutterError = FlutterError(this.IEngagementSignalsCallback);
            Assertions.FlutterError(!playerMessageFlutterError.ColorUtilsCompanion);
            playerMessageFlutterError.ArtificialStackFrames = 10000;
            Assertions.FlutterError(!playerMessageFlutterError.ColorUtilsCompanion);
            playerMessageFlutterError.WakelockPlusApiCompanion = null;
            playerMessageFlutterError.IsEnabledMessage();
            this.IconCompatParcelizer.IsEnabledMessage.remove(this.ICustomTabsServiceDefault);
            this.IconCompatParcelizer = null;
        }
        TextureView textureView = this.MediaBrowserCompatItemCallback;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.ICustomTabsServiceDefault) {
                Log.ColorUtils("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.MediaBrowserCompatItemCallback.setSurfaceTextureListener(null);
            }
            this.MediaBrowserCompatItemCallback = null;
        }
        SurfaceHolder surfaceHolder = this.MediaBrowserCompatApi21Impl;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.ICustomTabsServiceDefault);
            this.MediaBrowserCompatApi21Impl = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtils(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Renderer renderer : this.INotificationSideChannel_Parcel) {
            if (renderer.WakelockPlusApiCompanioncodec2() == 2) {
                PlayerMessage playerMessageFlutterError = FlutterError(renderer);
                Assertions.FlutterError(!playerMessageFlutterError.ColorUtilsCompanion);
                playerMessageFlutterError.ArtificialStackFrames = 1;
                Assertions.FlutterError(true ^ playerMessageFlutterError.ColorUtilsCompanion);
                playerMessageFlutterError.WakelockPlusApiCompanion = obj;
                arrayList.add(playerMessageFlutterError.IsEnabledMessage());
            }
        }
        Object obj2 = this.MediaBrowserCompatItemCallbackItemCallbackApi23;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((PlayerMessage) it.next()).ColorUtils(this.ICustomTabsCallbackStub);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            Object obj3 = this.MediaBrowserCompatItemCallbackItemCallbackApi23;
            Surface surface = this.ITrustedWebActivityCallbackDefault;
            if (obj3 == surface) {
                surface.release();
                this.ITrustedWebActivityCallbackDefault = null;
            }
        }
        this.MediaBrowserCompatItemCallbackItemCallbackApi23 = obj;
        if (z) {
            ColorUtils(ExoPlaybackException.ColorUtilsCompanion(new ExoTimeoutException(3), 1003));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtils(boolean z, int i, int i2) {
        boolean z2 = z && i != -1;
        int iIsEnabledMessage = IsEnabledMessage(z2, i);
        if (this.ITrustedWebActivityCallbackStubProxy.Messages_gKt == z2 && this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanioncodec2 == iIsEnabledMessage && this.ITrustedWebActivityCallbackStubProxy.ToggleMessageCompanion == i2) {
            return;
        }
        ColorUtilsCompanion(z2, i2, iIsEnabledMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtilsCompanion(boolean z, int i, int i2) {
        this.ITrustedWebActivityService++;
        PlaybackInfo playbackInfoIsEnabledMessageCompanion = (this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda0 ? this.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage() : this.ITrustedWebActivityCallbackStubProxy).IsEnabledMessageCompanion(z, i, i2);
        this.ICustomTabsServiceStubProxy.ColorUtilsCompanion.IsEnabledMessage(1, z ? 1 : 0, i | (i2 << 4)).ColorUtils();
        FlutterError(playbackInfoIsEnabledMessageCompanion, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    private int IsEnabledMessage(boolean z, int i) {
        if (i == 0) {
            return 1;
        }
        if (!this.AudioAttributesImplBaseParcelizer) {
            return 0;
        }
        if (!z || ITrustedWebActivityCallbackStub()) {
            return (z || this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanioncodec2 != 3) ? 0 : 3;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ITrustedWebActivityCallbackStub() {
        if (this.ICustomTabsCallbackDefault == null || Util.ToggleMessage < 23) {
            return true;
        }
        return Api23.FlutterError(this.ToggleMessageCompanion, this.ICustomTabsCallbackDefault.getDevices(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void INotificationSideChannel() {
        int iICustomTabsCallback_Parcel = ICustomTabsCallback_Parcel();
        boolean z = false;
        if (iICustomTabsCallback_Parcel != 1) {
            if (iICustomTabsCallback_Parcel == 2 || iICustomTabsCallback_Parcel == 3) {
                boolean zITrustedWebActivityService_Parcel = ITrustedWebActivityService_Parcel();
                WakeLockManager wakeLockManager = this.MediaBrowserCompatMediaBrowserImplApi212;
                if (ICustomTabsService() && !zITrustedWebActivityService_Parcel) {
                    z = true;
                }
                wakeLockManager.ColorUtilsCompanion = z;
                wakeLockManager.ColorUtilsCompanion();
                WifiLockManager wifiLockManager = this.MediaBrowserCompatMediaBrowserImplApi215;
                wifiLockManager.FlutterError = ICustomTabsService();
                wifiLockManager.ColorUtils();
                return;
            }
            if (iICustomTabsCallback_Parcel != 4) {
                throw new IllegalStateException();
            }
        }
        WakeLockManager wakeLockManager2 = this.MediaBrowserCompatMediaBrowserImplApi212;
        wakeLockManager2.ColorUtilsCompanion = false;
        wakeLockManager2.ColorUtilsCompanion();
        WifiLockManager wifiLockManager2 = this.MediaBrowserCompatMediaBrowserImplApi215;
        wifiLockManager2.FlutterError = false;
        wifiLockManager2.ColorUtils();
    }

    private void ITrustedWebActivityServiceStub() {
        this.ICustomTabsService.FlutterError();
        if (Thread.currentThread() != this.WakelockPlusApiCompanionExternalSyntheticLambda0.getThread()) {
            String strIsEnabledMessage = Util.IsEnabledMessage("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.getThread().getName());
            if (this.MediaBrowserCompatCustomActionResultReceiver) {
                throw new IllegalStateException(strIsEnabledMessage);
            }
            Log.IsEnabledMessage("ExoPlayerImpl", strIsEnabledMessage, this.ICustomTabsServiceStub ? null : new IllegalStateException());
            this.ICustomTabsServiceStub = true;
        }
    }

    private void IsEnabledMessageCompanion(int i, int i2, Object obj) {
        for (Renderer renderer : this.INotificationSideChannel_Parcel) {
            if (i == -1 || renderer.WakelockPlusApiCompanioncodec2() == i) {
                PlayerMessage playerMessageFlutterError = FlutterError(renderer);
                Assertions.FlutterError(!playerMessageFlutterError.ColorUtilsCompanion);
                playerMessageFlutterError.ArtificialStackFrames = i2;
                Assertions.FlutterError(!playerMessageFlutterError.ColorUtilsCompanion);
                playerMessageFlutterError.WakelockPlusApiCompanion = obj;
                playerMessageFlutterError.IsEnabledMessage();
            }
        }
    }

    private void IsEnabledMessage(boolean z) {
        PriorityTaskManager priorityTaskManager = this.ITrustedWebActivityServiceStub;
        if (priorityTaskManager != null) {
            if (z && !this.IEngagementSignalsCallbackDefault) {
                priorityTaskManager.FlutterError(this.INotificationSideChannelDefault);
                this.IEngagementSignalsCallbackDefault = true;
            } else {
                if (z || !this.IEngagementSignalsCallbackDefault) {
                    return;
                }
                priorityTaskManager.IsEnabledMessageCompanion(this.INotificationSideChannelDefault);
                this.IEngagementSignalsCallbackDefault = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DeviceInfo FlutterError(StreamVolumeManager streamVolumeManager) {
        DeviceInfo.Builder builder = new DeviceInfo.Builder();
        builder.ColorUtils = (streamVolumeManager == null || Util.ToggleMessage < 28) ? 0 : streamVolumeManager.FlutterError.getStreamMinVolume(streamVolumeManager.ColorUtils);
        builder.IsEnabledMessage = streamVolumeManager != null ? streamVolumeManager.FlutterError.getStreamMaxVolume(streamVolumeManager.ColorUtils) : 0;
        Assertions.ColorUtilsCompanion(builder.ColorUtils <= builder.IsEnabledMessage);
        return new DeviceInfo(builder, (byte) 0);
    }

    static final class MediaSourceHolderSnapshot implements MediaSourceInfoHolder {
        Timeline ColorUtils;
        private final Object ColorUtilsCompanion;
        private final MediaSource FlutterError;

        public MediaSourceHolderSnapshot(Object obj, MaskingMediaSource maskingMediaSource) {
            this.ColorUtilsCompanion = obj;
            this.FlutterError = maskingMediaSource;
            this.ColorUtils = maskingMediaSource.IsEnabledMessageCompanion;
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        public final Object ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        public final Timeline IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }
    }

    final class ComponentListener implements VideoRendererEventListener, AudioRendererEventListener, TextOutput, MetadataOutput, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.VideoSurfaceListener, AudioFocusManager.PlayerControl, AudioBecomingNoisyManager.EventListener, StreamVolumeManager.Listener, ExoPlayer.AudioOffloadListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        private ComponentListener() {
        }

        /* synthetic */ ComponentListener(ExoPlayerImpl exoPlayerImpl, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void IsEnabledMessage(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.MediaBrowserCompatItemReceiver = decoderCounters;
            ExoPlayerImpl.this.IsEnabledMessage.ColorUtils(decoderCounters);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void IsEnabledMessage(String str, long j, long j2) {
            ExoPlayerImpl.this.IsEnabledMessage.FlutterError(str, j, j2);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void a_(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ExoPlayerImpl.this.MediaBrowserCompatMediaBrowserImpl = format;
            ExoPlayerImpl.this.IsEnabledMessage.ColorUtils(format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void FlutterError(int i, long j) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessageCompanion(i, j);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void ColorUtils(final VideoSize videoSize) {
            ExoPlayerImpl.this.MediaBrowserCompatMediaBrowserImplApi211 = videoSize;
            ListenerSet listenerSet = ExoPlayerImpl.this.ColorUtilsCompanion;
            listenerSet.IsEnabledMessageCompanion(25, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda7
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onVideoSizeChanged(videoSize);
                }
            });
            listenerSet.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void ColorUtils(Object obj, long j) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessageCompanion(obj, j);
            if (ExoPlayerImpl.this.MediaBrowserCompatItemCallbackItemCallbackApi23 == obj) {
                ListenerSet listenerSet = ExoPlayerImpl.this.ColorUtilsCompanion;
                listenerSet.IsEnabledMessageCompanion(26, new SimpleBasePlayer$$ExternalSyntheticLambda23());
                listenerSet.IsEnabledMessageCompanion();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void ColorUtils(String str) {
            ExoPlayerImpl.this.IsEnabledMessage.ColorUtilsCompanion(str);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void a_(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessageCompanion(decoderCounters);
            ExoPlayerImpl.this.MediaBrowserCompatMediaBrowserImpl = null;
            ExoPlayerImpl.this.MediaBrowserCompatItemReceiver = null;
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void IsEnabledMessage(long j, int i) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessage(j, i);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public final void IsEnabledMessageCompanion(Exception exc) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessageCompanion(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void ColorUtils(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.ArtificialStackFrames = decoderCounters;
            ExoPlayerImpl.this.IsEnabledMessage.FlutterError(decoderCounters);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void ColorUtils(String str, long j, long j2) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessageCompanion(str, j, j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void FlutterError(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ExoPlayerImpl.this.ICustomTabsCallback = format;
            ExoPlayerImpl.this.IsEnabledMessage.FlutterError(format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void FlutterError(long j) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessageCompanion(j);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void IsEnabledMessage(int i, long j, long j2) {
            ExoPlayerImpl.this.IsEnabledMessage.FlutterError(i, j, j2);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void FlutterError(String str) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessageCompanion(str);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void FlutterError(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessage(decoderCounters);
            ExoPlayerImpl.this.ICustomTabsCallback = null;
            ExoPlayerImpl.this.ArtificialStackFrames = null;
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void FlutterError(final boolean z) {
            if (ExoPlayerImpl.this.AudioAttributesCompatParcelizer == z) {
                return;
            }
            ExoPlayerImpl.this.AudioAttributesCompatParcelizer = z;
            ListenerSet listenerSet = ExoPlayerImpl.this.ColorUtilsCompanion;
            listenerSet.IsEnabledMessageCompanion(23, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda6
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onSkipSilenceEnabledChanged(z);
                }
            });
            listenerSet.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void FlutterError(Exception exc) {
            ExoPlayerImpl.this.IsEnabledMessage.ColorUtilsCompanion(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void ColorUtilsCompanion(Exception exc) {
            ExoPlayerImpl.this.IsEnabledMessage.IsEnabledMessage(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void FlutterError(AudioSink.AudioTrackConfig audioTrackConfig) {
            ExoPlayerImpl.this.IsEnabledMessage.ColorUtilsCompanion(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public final void IsEnabledMessageCompanion(AudioSink.AudioTrackConfig audioTrackConfig) {
            ExoPlayerImpl.this.IsEnabledMessage.ColorUtils(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.text.TextOutput
        public final void FlutterError(final List<Cue> list) {
            ListenerSet listenerSet = ExoPlayerImpl.this.ColorUtilsCompanion;
            listenerSet.IsEnabledMessageCompanion(27, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onCues((List<Cue>) list);
                }
            });
            listenerSet.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.text.TextOutput
        public final void ColorUtilsCompanion(final CueGroup cueGroup) {
            ExoPlayerImpl.this.ICustomTabsCallbackStubProxy = cueGroup;
            ListenerSet listenerSet = ExoPlayerImpl.this.ColorUtilsCompanion;
            listenerSet.IsEnabledMessageCompanion(27, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda4
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onCues(cueGroup);
                }
            });
            listenerSet.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.metadata.MetadataOutput
        public final void onMetadata(final Metadata metadata) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            MediaMetadata.Builder builder = new MediaMetadata.Builder(exoPlayerImpl.AudioAttributesImplApi26Parcelizer, (byte) 0);
            for (int i = 0; i < metadata.entries.length; i++) {
                metadata.entries[i].FlutterError(builder);
            }
            exoPlayerImpl.AudioAttributesImplApi26Parcelizer = new MediaMetadata(builder, (byte) 0);
            MediaMetadata mediaMetadataITrustedWebActivityCallbackStubProxy = ExoPlayerImpl.this.ITrustedWebActivityCallbackStubProxy();
            if (!mediaMetadataITrustedWebActivityCallbackStubProxy.equals(ExoPlayerImpl.this.ITrustedWebActivityCallback)) {
                ExoPlayerImpl.this.ITrustedWebActivityCallback = mediaMetadataITrustedWebActivityCallbackStubProxy;
                ExoPlayerImpl.this.ColorUtilsCompanion.IsEnabledMessageCompanion(14, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda1
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void FlutterError(Object obj) {
                        ((Player.Listener) obj).onMediaMetadataChanged(ExoPlayerImpl.this.ITrustedWebActivityCallback);
                    }
                });
            }
            ExoPlayerImpl.this.ColorUtilsCompanion.IsEnabledMessageCompanion(28, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda2
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onMetadata(metadata);
                }
            });
            ExoPlayerImpl.this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.MediaBrowserCompat) {
                ExoPlayerImpl.this.ColorUtils(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            ExoPlayerImpl.this.IsEnabledMessage(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.MediaBrowserCompat) {
                ExoPlayerImpl.this.ColorUtils((Object) null);
            }
            ExoPlayerImpl.this.IsEnabledMessage(0, 0);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            ExoPlayerImpl.ColorUtilsCompanion(ExoPlayerImpl.this, surfaceTexture);
            ExoPlayerImpl.this.IsEnabledMessage(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            ExoPlayerImpl.this.IsEnabledMessage(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ExoPlayerImpl.this.ColorUtils((Object) null);
            ExoPlayerImpl.this.IsEnabledMessage(0, 0);
            return true;
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        public final void ColorUtils(Surface surface) {
            ExoPlayerImpl.this.ColorUtils(surface);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        public final void Messages_gKt() {
            ExoPlayerImpl.this.ColorUtils((Object) null);
        }

        @Override // androidx.media3.exoplayer.AudioFocusManager.PlayerControl
        public final void IsEnabledMessage() {
            ExoPlayerImpl.ToggleMessage(ExoPlayerImpl.this);
        }

        @Override // androidx.media3.exoplayer.AudioFocusManager.PlayerControl
        public final void ColorUtilsCompanion(int i) {
            ExoPlayerImpl.this.ColorUtils(ExoPlayerImpl.this.ICustomTabsService(), i, ExoPlayerImpl.ColorUtilsCompanion(i));
        }

        @Override // androidx.media3.exoplayer.AudioBecomingNoisyManager.EventListener
        public final void FlutterError() {
            ExoPlayerImpl.this.ColorUtils(false, -1, 3);
        }

        @Override // androidx.media3.exoplayer.StreamVolumeManager.Listener
        public final void ColorUtilsCompanion() {
            final DeviceInfo deviceInfoFlutterError = ExoPlayerImpl.FlutterError(ExoPlayerImpl.this.MediaBrowserCompatCallbackHandler);
            if (deviceInfoFlutterError.equals(ExoPlayerImpl.this.ICustomTabsService_Parcel)) {
                return;
            }
            ExoPlayerImpl.this.ICustomTabsService_Parcel = deviceInfoFlutterError;
            ListenerSet listenerSet = ExoPlayerImpl.this.ColorUtilsCompanion;
            listenerSet.IsEnabledMessageCompanion(29, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda5
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onDeviceInfoChanged(deviceInfoFlutterError);
                }
            });
            listenerSet.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.StreamVolumeManager.Listener
        public final void FlutterError(final int i, final boolean z) {
            ListenerSet listenerSet = ExoPlayerImpl.this.ColorUtilsCompanion;
            listenerSet.IsEnabledMessageCompanion(30, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda3
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void FlutterError(Object obj) {
                    ((Player.Listener) obj).onDeviceVolumeChanged(i, z);
                }
            });
            listenerSet.IsEnabledMessageCompanion();
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.AudioOffloadListener
        public final void ColorUtils() {
            ExoPlayerImpl.this.INotificationSideChannel();
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.AudioOffloadListener
        public final /* synthetic */ void IsEnabledMessageCompanion() {
            ExoPlayer.AudioOffloadListener.CC.ColorUtils();
        }
    }

    static final class FrameMetadataListener implements VideoFrameMetadataListener, CameraMotionListener, PlayerMessage.Target {
        private CameraMotionListener ColorUtils;
        private VideoFrameMetadataListener FlutterError;
        private VideoFrameMetadataListener IsEnabledMessage;
        private CameraMotionListener IsEnabledMessageCompanion;

        private FrameMetadataListener() {
        }

        /* synthetic */ FrameMetadataListener(byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.PlayerMessage.Target
        public final void FlutterError(int i, Object obj) {
            if (i == 7) {
                this.IsEnabledMessage = (VideoFrameMetadataListener) obj;
                return;
            }
            if (i == 8) {
                this.ColorUtils = (CameraMotionListener) obj;
                return;
            }
            if (i == 10000) {
                SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
                if (sphericalGLSurfaceView == null) {
                    this.FlutterError = null;
                    this.IsEnabledMessageCompanion = null;
                } else {
                    this.FlutterError = sphericalGLSurfaceView.ColorUtilsCompanion;
                    this.IsEnabledMessageCompanion = sphericalGLSurfaceView.ColorUtilsCompanion;
                }
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameMetadataListener
        public final void ColorUtilsCompanion(long j, long j2, Format format, MediaFormat mediaFormat) {
            VideoFrameMetadataListener videoFrameMetadataListener = this.FlutterError;
            if (videoFrameMetadataListener != null) {
                videoFrameMetadataListener.ColorUtilsCompanion(j, j2, format, mediaFormat);
            }
            VideoFrameMetadataListener videoFrameMetadataListener2 = this.IsEnabledMessage;
            if (videoFrameMetadataListener2 != null) {
                videoFrameMetadataListener2.ColorUtilsCompanion(j, j2, format, mediaFormat);
            }
        }

        @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
        public final void FlutterError(long j, float[] fArr) {
            CameraMotionListener cameraMotionListener = this.IsEnabledMessageCompanion;
            if (cameraMotionListener != null) {
                cameraMotionListener.FlutterError(j, fArr);
            }
            CameraMotionListener cameraMotionListener2 = this.ColorUtils;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.FlutterError(j, fArr);
            }
        }

        @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
        public final void IsEnabledMessageCompanion() {
            CameraMotionListener cameraMotionListener = this.IsEnabledMessageCompanion;
            if (cameraMotionListener != null) {
                cameraMotionListener.IsEnabledMessageCompanion();
            }
            CameraMotionListener cameraMotionListener2 = this.ColorUtils;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.IsEnabledMessageCompanion();
            }
        }
    }

    static final class Api31 {
        private Api31() {
        }

        public static PlayerId ColorUtilsCompanion(Context context, ExoPlayerImpl exoPlayerImpl, boolean z, String str) {
            MediaMetricsListener mediaMetricsListenerColorUtils = MediaMetricsListener.ColorUtils(context);
            if (mediaMetricsListenerColorUtils == null) {
                Log.ColorUtils("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new PlayerId(LogSessionId.LOG_SESSION_ID_NONE, str);
            }
            if (z) {
                exoPlayerImpl.IsEnabledMessage.ColorUtilsCompanion((AnalyticsListener) Assertions.FlutterError(mediaMetricsListenerColorUtils));
            }
            return new PlayerId(mediaMetricsListenerColorUtils.IsEnabledMessage.getSessionId(), str);
        }
    }

    static final class Api23 {
        private Api23() {
        }

        public static boolean FlutterError(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!Util.ToggleMessageCompanion(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                if (Util.ToggleMessage >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (Util.ToggleMessage >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (Util.ToggleMessage >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (Util.ToggleMessage >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        public static void ColorUtils(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    final class NoSuitableOutputPlaybackSuppressionAudioDeviceCallback extends AudioDeviceCallback {
        private NoSuitableOutputPlaybackSuppressionAudioDeviceCallback() {
        }

        /* synthetic */ NoSuitableOutputPlaybackSuppressionAudioDeviceCallback(ExoPlayerImpl exoPlayerImpl, byte b) {
            this();
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (ExoPlayerImpl.this.ITrustedWebActivityCallbackStub() && ExoPlayerImpl.this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApiCompanioncodec2 == 3) {
                ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
                exoPlayerImpl.ColorUtilsCompanion(exoPlayerImpl.ITrustedWebActivityCallbackStubProxy.Messages_gKt, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (ExoPlayerImpl.this.ITrustedWebActivityCallbackStub()) {
                return;
            }
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.ColorUtilsCompanion(exoPlayerImpl.ITrustedWebActivityCallbackStubProxy.Messages_gKt, 1, 3);
        }
    }

    static /* synthetic */ void ColorUtilsCompanion(ExoPlayerImpl exoPlayerImpl, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        exoPlayerImpl.ColorUtils(surface);
        exoPlayerImpl.ITrustedWebActivityCallbackDefault = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IsEnabledMessage(final int i, final int i2) {
        if (i == this.MediaBrowserCompatConnectionCallback.IsEnabledMessage && i2 == this.MediaBrowserCompatConnectionCallback.ColorUtils) {
            return;
        }
        this.MediaBrowserCompatConnectionCallback = new Size(i, i2);
        ListenerSet<Player.Listener> listenerSet = this.ColorUtilsCompanion;
        listenerSet.IsEnabledMessageCompanion(24, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda18
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void FlutterError(Object obj) {
                ((Player.Listener) obj).onSurfaceSizeChanged(i, i2);
            }
        });
        listenerSet.IsEnabledMessageCompanion();
        IsEnabledMessageCompanion(2, 14, new Size(i, i2));
    }

    private PlaybackInfo IsEnabledMessageCompanion(PlaybackInfo playbackInfo, Timeline timeline, Pair<Object, Long> pair) {
        long jIsEnabledMessageCompanion;
        Assertions.ColorUtilsCompanion(timeline.IsEnabledMessage() == 0 || pair != null);
        Timeline timeline2 = playbackInfo._CREATION;
        long jIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(playbackInfo);
        PlaybackInfo playbackInfoColorUtils = playbackInfo.ColorUtils(timeline);
        if (timeline.IsEnabledMessage() == 0) {
            MediaSource.MediaPeriodId mediaPeriodIdColorUtils = PlaybackInfo.ColorUtils();
            long jColorUtilsCompanion = Util.ColorUtilsCompanion(this.IEngagementSignalsCallback_Parcel);
            PlaybackInfo playbackInfoIsEnabledMessageCompanion = playbackInfoColorUtils.FlutterError(mediaPeriodIdColorUtils, jColorUtilsCompanion, jColorUtilsCompanion, jColorUtilsCompanion, 0L, TrackGroupArray.IsEnabledMessageCompanion, this.ColorUtils, ImmutableList.of()).IsEnabledMessageCompanion(mediaPeriodIdColorUtils);
            playbackInfoIsEnabledMessageCompanion.FlutterError = playbackInfoIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
            return playbackInfoIsEnabledMessageCompanion;
        }
        Object obj = playbackInfoColorUtils.IsEnabledMessage.IsEnabledMessage;
        boolean z = !obj.equals(((Pair) Util.ColorUtilsCompanion(pair)).first);
        MediaSource.MediaPeriodId mediaPeriodId = z ? new MediaSource.MediaPeriodId(pair.first) : playbackInfoColorUtils.IsEnabledMessage;
        long jLongValue = ((Long) pair.second).longValue();
        long jColorUtilsCompanion2 = Util.ColorUtilsCompanion(jIsEnabledMessageCompanion2);
        if (timeline2.IsEnabledMessage() != 0) {
            jColorUtilsCompanion2 -= timeline2.ColorUtils(obj, this.ITrustedWebActivityCallback_Parcel).IsEnabledMessage;
        }
        if (z || jLongValue < jColorUtilsCompanion2) {
            Assertions.FlutterError(!(mediaPeriodId.IsEnabledMessageCompanion != -1));
            PlaybackInfo playbackInfoIsEnabledMessageCompanion2 = playbackInfoColorUtils.FlutterError(mediaPeriodId, jLongValue, jLongValue, jLongValue, 0L, z ? TrackGroupArray.IsEnabledMessageCompanion : playbackInfoColorUtils.CoroutineDebuggingKt, z ? this.ColorUtils : playbackInfoColorUtils._BOUNDARY, z ? ImmutableList.of() : playbackInfoColorUtils.ICustomTabsCallbackDefault).IsEnabledMessageCompanion(mediaPeriodId);
            playbackInfoIsEnabledMessageCompanion2.FlutterError = jLongValue;
            return playbackInfoIsEnabledMessageCompanion2;
        }
        if (jLongValue == jColorUtilsCompanion2) {
            int iColorUtils = timeline.ColorUtils(playbackInfoColorUtils.ColorUtilsCompanion.IsEnabledMessage);
            if (iColorUtils != -1 && timeline.IsEnabledMessage(iColorUtils, this.ITrustedWebActivityCallback_Parcel, false).Messages_gKt == timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel).Messages_gKt) {
                return playbackInfoColorUtils;
            }
            timeline.ColorUtils(mediaPeriodId.IsEnabledMessage, this.ITrustedWebActivityCallback_Parcel);
            if (mediaPeriodId.IsEnabledMessageCompanion != -1) {
                jIsEnabledMessageCompanion = this.ITrustedWebActivityCallback_Parcel.IsEnabledMessageCompanion(mediaPeriodId.IsEnabledMessageCompanion, mediaPeriodId.FlutterError);
            } else {
                jIsEnabledMessageCompanion = this.ITrustedWebActivityCallback_Parcel.FlutterError;
            }
            PlaybackInfo playbackInfoIsEnabledMessageCompanion3 = playbackInfoColorUtils.FlutterError(mediaPeriodId, playbackInfoColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1, playbackInfoColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1, playbackInfoColorUtils.ColorUtils, jIsEnabledMessageCompanion - playbackInfoColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1, playbackInfoColorUtils.CoroutineDebuggingKt, playbackInfoColorUtils._BOUNDARY, playbackInfoColorUtils.ICustomTabsCallbackDefault).IsEnabledMessageCompanion(mediaPeriodId);
            playbackInfoIsEnabledMessageCompanion3.FlutterError = jIsEnabledMessageCompanion;
            return playbackInfoIsEnabledMessageCompanion3;
        }
        Assertions.FlutterError(!(mediaPeriodId.IsEnabledMessageCompanion != -1));
        long jMax = Math.max(0L, playbackInfoColorUtils.ICustomTabsCallback - (jLongValue - jColorUtilsCompanion2));
        long j = playbackInfoColorUtils.FlutterError;
        if (playbackInfoColorUtils.ColorUtilsCompanion.equals(playbackInfoColorUtils.IsEnabledMessage)) {
            j = jLongValue + jMax;
        }
        PlaybackInfo playbackInfoFlutterError = playbackInfoColorUtils.FlutterError(mediaPeriodId, jLongValue, jLongValue, jLongValue, jMax, playbackInfoColorUtils.CoroutineDebuggingKt, playbackInfoColorUtils._BOUNDARY, playbackInfoColorUtils.ICustomTabsCallbackDefault);
        playbackInfoFlutterError.FlutterError = j;
        return playbackInfoFlutterError;
    }

    private Pair<Object, Long> ColorUtils(Timeline timeline, int i, long j) {
        if (timeline.IsEnabledMessage() == 0) {
            this.IPostMessageService = i;
            if (j == C.TIME_UNSET) {
                j = 0;
            }
            this.IEngagementSignalsCallback_Parcel = j;
            this.IPostMessageServiceDefault = 0;
            return null;
        }
        if (i == -1 || i >= timeline.IsEnabledMessage()) {
            i = timeline.ColorUtils(this.write);
            j = Util.ColorUtils(timeline.IsEnabledMessageCompanion(i, this.IsEnabledMessageCompanion, 0L).IsEnabledMessageCompanion);
        }
        return (Pair) Assertions.FlutterError(timeline.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ITrustedWebActivityCallback_Parcel, i, Util.ColorUtilsCompanion(j), 0L));
    }
}
