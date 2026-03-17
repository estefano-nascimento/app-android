package com.ryanheise.just_audio;

import android.content.Context;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.Equalizer;
import android.media.audiofx.LoudnessEnhancer;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultHttpDataSource;
import androidx.media3.exoplayer.DefaultLivePlaybackSpeedControl;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LivePlaybackSpeedControl;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.source.ConcatenatingMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.metadata.icy.IcyInfo;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.AdkSettings;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.Log;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes10.dex */
public class AudioPlayer implements MethodChannel.MethodCallHandler, Player.Listener, MetadataOutput {
    private static Random ColorUtils = new Random();
    private final BetterEventChannel ArtificialStackFrames;
    private Integer ColorUtilsCompanion;
    private LivePlaybackSpeedControl CoroutineDebuggingKt;
    private LoadControl ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStub;
    private Map<String, Object> ICustomTabsCallbackStubProxy;
    private final MethodChannel ICustomTabsCallback_Parcel;
    private AudioAttributes ICustomTabsService;
    private MethodChannel.Result ICustomTabsServiceStub;
    private List<Object> ICustomTabsServiceStubProxy;
    private MethodChannel.Result ICustomTabsService_Parcel;
    private ExoPlayer IEngagementSignalsCallback;
    private ProcessingState IEngagementSignalsCallbackDefault;
    private long IEngagementSignalsCallbackStub;
    private MethodChannel.Result IEngagementSignalsCallbackStubProxy;
    private Long IEngagementSignalsCallback_Parcel;
    private long IPostMessageService;
    private long Messages_gKt;
    private int ToggleMessage;
    private final Context ToggleMessageCompanion;
    private final BetterEventChannel WakelockPlusApi;
    private IcyHeaders WakelockPlusApiCodec;
    private Integer WakelockPlusApiCompanion;
    private IcyInfo WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Integer WakelockPlusApiCompanioncodec2;
    private long _BOUNDARY;
    private MediaSource _CREATION;
    private Map<String, MediaSource> ICustomTabsServiceDefault = new HashMap();
    private List<AudioEffect> IsEnabledMessage = new ArrayList();
    private Map<String, AudioEffect> FlutterError = new HashMap();
    private int ICustomTabsCallback = 0;
    private final Handler WakelockPlusApiCompanionExternalSyntheticLambda0 = new Handler(Looper.getMainLooper());
    private final Runnable IsEnabledMessageCompanion = new Runnable() { // from class: com.ryanheise.just_audio.AudioPlayer.1
        @Override // java.lang.Runnable
        public void run() {
            if (AudioPlayer.this.IEngagementSignalsCallback == null) {
                return;
            }
            if (AudioPlayer.this.IEngagementSignalsCallback.w_() != AudioPlayer.this.Messages_gKt) {
                AudioPlayer.ColorUtils(AudioPlayer.this);
            }
            int iICustomTabsCallback_Parcel = AudioPlayer.this.IEngagementSignalsCallback.ICustomTabsCallback_Parcel();
            if (iICustomTabsCallback_Parcel == 2) {
                AudioPlayer.this.WakelockPlusApiCompanionExternalSyntheticLambda0.postDelayed(this, 200L);
            } else if (iICustomTabsCallback_Parcel == 3) {
                if (AudioPlayer.this.IEngagementSignalsCallback.ICustomTabsService()) {
                    AudioPlayer.this.WakelockPlusApiCompanionExternalSyntheticLambda0.postDelayed(this, 500L);
                } else {
                    AudioPlayer.this.WakelockPlusApiCompanionExternalSyntheticLambda0.postDelayed(this, 1000L);
                }
            }
        }
    };

    enum ProcessingState {
        none,
        loading,
        buffering,
        ready,
        completed
    }

    public AudioPlayer(Context context, BinaryMessenger binaryMessenger, String str, Map<?, ?> map, List<Object> list, Boolean bool) {
        boolean z = false;
        this.ToggleMessageCompanion = context;
        this.ICustomTabsServiceStubProxy = list;
        this.ICustomTabsCallbackStub = bool != null ? bool.booleanValue() : false;
        StringBuilder sb = new StringBuilder("com.ryanheise.just_audio.methods.");
        sb.append(str);
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, sb.toString());
        this.ICustomTabsCallback_Parcel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        StringBuilder sb2 = new StringBuilder("com.ryanheise.just_audio.events.");
        sb2.append(str);
        this.ArtificialStackFrames = new BetterEventChannel(binaryMessenger, sb2.toString());
        StringBuilder sb3 = new StringBuilder("com.ryanheise.just_audio.data.");
        sb3.append(str);
        this.WakelockPlusApi = new BetterEventChannel(binaryMessenger, sb3.toString());
        this.IEngagementSignalsCallbackDefault = ProcessingState.none;
        if (map != null) {
            Map map2 = (Map) map.get("androidLoadControl");
            if (map2 != null) {
                DefaultLoadControl.Builder builder = new DefaultLoadControl.Builder();
                int iLongValue = (int) (IsEnabledMessage(map2.get("minBufferDuration")).longValue() / 1000);
                int iLongValue2 = (int) (IsEnabledMessage(map2.get("maxBufferDuration")).longValue() / 1000);
                int iLongValue3 = (int) (IsEnabledMessage(map2.get("bufferForPlaybackDuration")).longValue() / 1000);
                int iLongValue4 = (int) (IsEnabledMessage(map2.get("bufferForPlaybackAfterRebufferDuration")).longValue() / 1000);
                Assertions.FlutterError(!builder.ColorUtils);
                DefaultLoadControl.ColorUtils(iLongValue3, 0, "bufferForPlaybackMs", AdkSettings.PLATFORM_TYPE_MOBILE);
                DefaultLoadControl.ColorUtils(iLongValue4, 0, "bufferForPlaybackAfterRebufferMs", AdkSettings.PLATFORM_TYPE_MOBILE);
                DefaultLoadControl.ColorUtils(iLongValue, iLongValue3, "minBufferMs", "bufferForPlaybackMs");
                DefaultLoadControl.ColorUtils(iLongValue, iLongValue4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                DefaultLoadControl.ColorUtils(iLongValue2, iLongValue, "maxBufferMs", "minBufferMs");
                builder.Messages_gKt = iLongValue;
                builder.IsEnabledMessageCompanion = iLongValue2;
                builder.IsEnabledMessage = iLongValue3;
                builder.ColorUtilsCompanion = iLongValue4;
                boolean zBooleanValue = ((Boolean) map2.get("prioritizeTimeOverSizeThresholds")).booleanValue();
                Assertions.FlutterError(!builder.ColorUtils);
                builder.WakelockPlusApiCompanion = zBooleanValue;
                int iLongValue5 = (int) (IsEnabledMessage(map2.get("backBufferDuration")).longValue() / 1000);
                Assertions.FlutterError(!builder.ColorUtils);
                DefaultLoadControl.ColorUtils(iLongValue5, 0, "backBufferDurationMs", AdkSettings.PLATFORM_TYPE_MOBILE);
                builder.FlutterError = iLongValue5;
                builder.ToggleMessageCompanion = false;
                if (map2.get("targetBufferBytes") != null) {
                    int iIntValue = ((Integer) map2.get("targetBufferBytes")).intValue();
                    Assertions.FlutterError(!builder.ColorUtils);
                    builder.WakelockPlusApi = iIntValue;
                }
                this.ICustomTabsCallbackDefault = builder.ColorUtils();
            }
            Map map3 = (Map) map.get("androidLivePlaybackSpeedControl");
            if (map3 != null) {
                DefaultLivePlaybackSpeedControl.Builder builder2 = new DefaultLivePlaybackSpeedControl.Builder();
                float fDoubleValue = (float) ((Double) map3.get("fallbackMinPlaybackSpeed")).doubleValue();
                Assertions.ColorUtilsCompanion(0.0f < fDoubleValue && fDoubleValue <= 1.0f);
                builder2.ColorUtils = fDoubleValue;
                float fDoubleValue2 = (float) ((Double) map3.get("fallbackMaxPlaybackSpeed")).doubleValue();
                Assertions.ColorUtilsCompanion(fDoubleValue2 >= 1.0f);
                builder2.IsEnabledMessage = fDoubleValue2;
                long jLongValue = IsEnabledMessage(map3.get("minUpdateInterval")).longValue() / 1000;
                Assertions.ColorUtilsCompanion(jLongValue > 0);
                builder2.FlutterError = jLongValue;
                float fDoubleValue3 = (float) ((Double) map3.get("proportionalControlFactor")).doubleValue();
                Assertions.ColorUtilsCompanion(fDoubleValue3 > 0.0f);
                builder2.WakelockPlusApiCompanion = fDoubleValue3 / 1000000.0f;
                long jLongValue2 = IsEnabledMessage(map3.get("maxLiveOffsetErrorForUnitSpeed")).longValue() / 1000;
                Assertions.ColorUtilsCompanion(jLongValue2 > 0);
                builder2.ColorUtilsCompanion = Util.ColorUtilsCompanion(jLongValue2);
                long jLongValue3 = IsEnabledMessage(map3.get("targetLiveOffsetIncrementOnRebuffer")).longValue() / 1000;
                Assertions.ColorUtilsCompanion(jLongValue3 >= 0);
                builder2.ToggleMessage = Util.ColorUtilsCompanion(jLongValue3);
                float fDoubleValue4 = (float) ((Double) map3.get("minPossibleLiveOffsetSmoothingFactor")).doubleValue();
                if (fDoubleValue4 >= 0.0f && fDoubleValue4 < 1.0f) {
                    z = true;
                }
                Assertions.ColorUtilsCompanion(z);
                builder2.IsEnabledMessageCompanion = fDoubleValue4;
                this.CoroutineDebuggingKt = builder2.FlutterError();
            }
        }
    }

    private void ColorUtils(int i) {
        AudioEffect equalizer;
        if (i == 0) {
            this.ColorUtilsCompanion = null;
        } else {
            this.ColorUtilsCompanion = Integer.valueOf(i);
        }
        FlutterError();
        if (this.ColorUtilsCompanion != null) {
            Iterator<Object> it = this.ICustomTabsServiceStubProxy.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                int iIntValue = this.ColorUtilsCompanion.intValue();
                String str = (String) map.get("type");
                str.hashCode();
                if (str.equals("AndroidEqualizer")) {
                    equalizer = new Equalizer(0, iIntValue);
                } else if (str.equals("AndroidLoudnessEnhancer")) {
                    int iRound = (int) Math.round(((Double) map.get("targetGain")).doubleValue() * 1000.0d);
                    LoudnessEnhancer loudnessEnhancer = new LoudnessEnhancer(iIntValue);
                    loudnessEnhancer.setTargetGain(iRound);
                    equalizer = loudnessEnhancer;
                } else {
                    StringBuilder sb = new StringBuilder("Unknown AudioEffect type: ");
                    sb.append(map.get("type"));
                    throw new IllegalArgumentException(sb.toString());
                }
                if (((Boolean) map.get("enabled")).booleanValue()) {
                    equalizer.setEnabled(true);
                }
                this.IsEnabledMessage.add(equalizer);
                this.FlutterError.put((String) map.get("type"), equalizer);
            }
        }
        new HashMap();
        this.ICustomTabsCallbackStubProxy = ColorUtilsCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public void onAudioSessionIdChanged(int i) {
        ColorUtils(i);
        Map<String, Object> map = this.ICustomTabsCallbackStubProxy;
        if (map != null) {
            this.ArtificialStackFrames.success(map);
            this.ICustomTabsCallbackStubProxy = null;
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onMetadata(Metadata metadata) {
        for (int i = 0; i < metadata.entries.length; i++) {
            Metadata.Entry entry = metadata.entries[i];
            if (entry instanceof IcyInfo) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (IcyInfo) entry;
                ColorUtils();
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTimelineChanged(Timeline timeline, int i) {
        if (this._BOUNDARY != C.TIME_UNSET || this.WakelockPlusApiCompanioncodec2 != null) {
            Integer num = this.WakelockPlusApiCompanioncodec2;
            this.IEngagementSignalsCallback.FlutterError(num != null ? num.intValue() : 0, this._BOUNDARY);
            this.WakelockPlusApiCompanioncodec2 = null;
            this._BOUNDARY = C.TIME_UNSET;
        }
        if (Messages_gKt()) {
            ColorUtils();
        }
        if (this.IEngagementSignalsCallback.ICustomTabsCallback_Parcel() == 4) {
            try {
                if (this.IEngagementSignalsCallback.ICustomTabsService()) {
                    if (this.ICustomTabsCallback == 0 && this.IEngagementSignalsCallback.FlutterError() > 0) {
                        this.IEngagementSignalsCallback.FlutterError(0, 0L);
                    } else if (this.IEngagementSignalsCallback.IsEnabledMessageCompanion()) {
                        this.IEngagementSignalsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0();
                    }
                } else if (this.IEngagementSignalsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1() < this.IEngagementSignalsCallback.FlutterError()) {
                    ExoPlayer exoPlayer = this.IEngagementSignalsCallback;
                    exoPlayer.FlutterError(exoPlayer.WakelockPlusApiCompanionExternalSyntheticLambda1(), 0L);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.ICustomTabsCallback = this.IEngagementSignalsCallback.FlutterError();
    }

    private boolean Messages_gKt() {
        Integer numValueOf = Integer.valueOf(this.IEngagementSignalsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1());
        if (numValueOf.equals(this.WakelockPlusApiCompanion)) {
            return false;
        }
        this.WakelockPlusApiCompanion = numValueOf;
        return true;
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlaybackStateChanged(int i) {
        if (i == 2) {
            if (IsEnabledMessage() != this.IEngagementSignalsCallbackStub) {
                this.IEngagementSignalsCallbackStub = IsEnabledMessage();
                this.IPostMessageService = System.currentTimeMillis();
            }
            if (this.IEngagementSignalsCallbackDefault != ProcessingState.buffering && this.IEngagementSignalsCallbackDefault != ProcessingState.loading) {
                this.IEngagementSignalsCallbackDefault = ProcessingState.buffering;
                ColorUtils();
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.removeCallbacks(this.IsEnabledMessageCompanion);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.post(this.IsEnabledMessageCompanion);
            return;
        }
        if (i != 3) {
            if (i == 4) {
                if (this.IEngagementSignalsCallbackDefault != ProcessingState.completed) {
                    this.IEngagementSignalsCallbackStub = IsEnabledMessage();
                    this.IPostMessageService = System.currentTimeMillis();
                    this.IEngagementSignalsCallbackDefault = ProcessingState.completed;
                    ColorUtils();
                }
                if (this.ICustomTabsServiceStub != null) {
                    this.ICustomTabsServiceStub.success(new HashMap());
                    this.ICustomTabsServiceStub = null;
                    AudioAttributes audioAttributes = this.ICustomTabsService;
                    if (audioAttributes != null) {
                        this.IEngagementSignalsCallback.ColorUtilsCompanion(audioAttributes, false);
                        this.ICustomTabsService = null;
                    }
                }
                MethodChannel.Result result = this.ICustomTabsService_Parcel;
                if (result != null) {
                    result.success(new HashMap());
                    this.ICustomTabsService_Parcel = null;
                    return;
                }
                return;
            }
            return;
        }
        if (this.IEngagementSignalsCallback.ICustomTabsService()) {
            this.IEngagementSignalsCallbackStub = IsEnabledMessage();
            this.IPostMessageService = System.currentTimeMillis();
        }
        this.IEngagementSignalsCallbackDefault = ProcessingState.ready;
        ColorUtils();
        if (this.ICustomTabsServiceStub != null) {
            HashMap map = new HashMap();
            map.put("duration", WakelockPlusApiCompanion() == C.TIME_UNSET ? null : Long.valueOf(WakelockPlusApiCompanion() * 1000));
            this.ICustomTabsServiceStub.success(map);
            this.ICustomTabsServiceStub = null;
            AudioAttributes audioAttributes2 = this.ICustomTabsService;
            if (audioAttributes2 != null) {
                this.IEngagementSignalsCallback.ColorUtilsCompanion(audioAttributes2, false);
                this.ICustomTabsService = null;
            }
        }
        MethodChannel.Result result2 = this.IEngagementSignalsCallbackStubProxy;
        if (result2 != null) {
            this.IEngagementSignalsCallback_Parcel = null;
            result2.success(new HashMap());
            this.IEngagementSignalsCallbackStubProxy = null;
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerError(PlaybackException playbackException) {
        Integer num;
        int iIntValue;
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            int i = exoPlaybackException.ToggleMessage;
            if (i == 0) {
                StringBuilder sb = new StringBuilder("TYPE_SOURCE: ");
                Assertions.FlutterError(exoPlaybackException.ToggleMessage == 0);
                sb.append(((IOException) Assertions.FlutterError(exoPlaybackException.getCause())).getMessage());
                Log.e("AudioPlayer", sb.toString());
            } else if (i == 1) {
                StringBuilder sb2 = new StringBuilder("TYPE_RENDERER: ");
                Assertions.FlutterError(exoPlaybackException.ToggleMessage == 1);
                sb2.append(((Exception) Assertions.FlutterError(exoPlaybackException.getCause())).getMessage());
                Log.e("AudioPlayer", sb2.toString());
            } else if (i == 2) {
                StringBuilder sb3 = new StringBuilder("TYPE_UNEXPECTED: ");
                Assertions.FlutterError(exoPlaybackException.ToggleMessage == 2);
                sb3.append(((RuntimeException) Assertions.FlutterError(exoPlaybackException.getCause())).getMessage());
                Log.e("AudioPlayer", sb3.toString());
            } else {
                StringBuilder sb4 = new StringBuilder("default ExoPlaybackException: ");
                Assertions.FlutterError(exoPlaybackException.ToggleMessage == 2);
                sb4.append(((RuntimeException) Assertions.FlutterError(exoPlaybackException.getCause())).getMessage());
                Log.e("AudioPlayer", sb4.toString());
            }
            FlutterError(String.valueOf(exoPlaybackException.ToggleMessage), exoPlaybackException.getMessage(), FlutterError(FirebaseAnalytics.Param.INDEX, this.WakelockPlusApiCompanion));
        } else {
            StringBuilder sb5 = new StringBuilder("default PlaybackException: ");
            sb5.append(playbackException.getMessage());
            Log.e("AudioPlayer", sb5.toString());
            FlutterError(String.valueOf(playbackException.IsEnabledMessageCompanion), playbackException.getMessage(), FlutterError(FirebaseAnalytics.Param.INDEX, this.WakelockPlusApiCompanion));
        }
        this.ToggleMessage++;
        if (!this.IEngagementSignalsCallback.IsEnabledMessageCompanion() || (num = this.WakelockPlusApiCompanion) == null || this.ToggleMessage > 5 || (iIntValue = num.intValue() + 1) >= this.IEngagementSignalsCallback.ICustomTabsCallbackDefault().IsEnabledMessage()) {
            return;
        }
        this.IEngagementSignalsCallback.IsEnabledMessage(this._CREATION);
        this.IEngagementSignalsCallback.IPostMessageService();
        this.IEngagementSignalsCallback.FlutterError(iIntValue, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0187  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r23, final io.flutter.plugin.common.MethodChannel.Result r24) {
        /*
            Method dump skipped, instruction units count: 2070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ryanheise.just_audio.AudioPlayer.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    private static ShuffleOrder IsEnabledMessage(List<Integer> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = list.get(i).intValue();
        }
        return new ShuffleOrder.DefaultShuffleOrder(iArr, ColorUtils.nextLong());
    }

    private void ColorUtilsCompanion(Object obj) {
        while (true) {
            Map map = (Map) obj;
            boolean z = map instanceof Map;
            MediaSource mediaSource = this.ICustomTabsServiceDefault.get((String) (z ? map.get("id") : null));
            if (mediaSource == null) {
                return;
            }
            String str = (String) (z ? map.get("type") : null);
            str.hashCode();
            if (str.equals("concatenating")) {
                ((ConcatenatingMediaSource) mediaSource).ColorUtilsCompanion(IsEnabledMessage((List<Integer>) (z ? map.get("shuffleOrder") : null)));
                Iterator it = ((List) (z ? map.get("children") : null)).iterator();
                while (it.hasNext()) {
                    ColorUtilsCompanion(it.next());
                }
                return;
            }
            if (!str.equals("looping")) {
                return;
            } else {
                obj = z ? map.get("child") : null;
            }
        }
    }

    private MediaSource FlutterError(Object obj) {
        Map map = (Map) obj;
        String str = (String) map.get("id");
        MediaSource mediaSource = this.ICustomTabsServiceDefault.get(str);
        if (mediaSource != null) {
            return mediaSource;
        }
        MediaSource mediaSourceColorUtils = ColorUtils(map);
        this.ICustomTabsServiceDefault.put(str, mediaSourceColorUtils);
        return mediaSourceColorUtils;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.media3.exoplayer.source.MediaSource ColorUtils(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ryanheise.just_audio.AudioPlayer.ColorUtils(java.lang.Object):androidx.media3.exoplayer.source.MediaSource");
    }

    private List<MediaSource> IsEnabledMessageCompanion(Object obj) {
        if (!(obj instanceof List)) {
            StringBuilder sb = new StringBuilder("List expected: ");
            sb.append(obj);
            throw new RuntimeException(sb.toString());
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(FlutterError(list.get(i)));
        }
        return arrayList;
    }

    private void FlutterError() {
        Iterator<AudioEffect> it = this.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            it.next().release();
            it.remove();
        }
        this.FlutterError.clear();
    }

    /* JADX INFO: renamed from: com.ryanheise.just_audio.AudioPlayer$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[ProcessingState.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[ProcessingState.none.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[ProcessingState.loading.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private Map<String, Object> ColorUtilsCompanion() {
        HashMap map = new HashMap();
        Long lValueOf = WakelockPlusApiCompanion() == C.TIME_UNSET ? null : Long.valueOf(WakelockPlusApiCompanion() * 1000);
        ExoPlayer exoPlayer = this.IEngagementSignalsCallback;
        this.Messages_gKt = exoPlayer != null ? exoPlayer.w_() : 0L;
        map.put("processingState", Integer.valueOf(this.IEngagementSignalsCallbackDefault.ordinal()));
        map.put("updatePosition", Long.valueOf(this.IEngagementSignalsCallbackStub * 1000));
        map.put("updateTime", Long.valueOf(this.IPostMessageService));
        map.put("bufferedPosition", Long.valueOf(Math.max(this.IEngagementSignalsCallbackStub, this.Messages_gKt) * 1000));
        HashMap map2 = new HashMap();
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            HashMap map3 = new HashMap();
            map3.put("title", this.WakelockPlusApiCompanionExternalSyntheticLambda1.title);
            map3.put("url", this.WakelockPlusApiCompanionExternalSyntheticLambda1.url);
            map2.put("info", map3);
        }
        if (this.WakelockPlusApiCodec != null) {
            HashMap map4 = new HashMap();
            map4.put("bitrate", Integer.valueOf(this.WakelockPlusApiCodec.bitrate));
            map4.put("genre", this.WakelockPlusApiCodec.genre);
            map4.put("name", this.WakelockPlusApiCodec.name);
            map4.put("metadataInterval", Integer.valueOf(this.WakelockPlusApiCodec.metadataInterval));
            map4.put("url", this.WakelockPlusApiCodec.url);
            map4.put("isPublic", Boolean.valueOf(this.WakelockPlusApiCodec.isPublic));
            map2.put("headers", map4);
        }
        map.put("icyMetadata", map2);
        map.put("duration", lValueOf);
        map.put("currentIndex", this.WakelockPlusApiCompanion);
        map.put("androidAudioSessionId", this.ColorUtilsCompanion);
        return map;
    }

    private long IsEnabledMessage() {
        long j = this._BOUNDARY;
        if (j != C.TIME_UNSET) {
            return j;
        }
        if (this.IEngagementSignalsCallbackDefault == ProcessingState.none || this.IEngagementSignalsCallbackDefault == ProcessingState.loading) {
            long jCoroutineDebuggingKt = this.IEngagementSignalsCallback.CoroutineDebuggingKt();
            if (jCoroutineDebuggingKt < 0) {
                return 0L;
            }
            return jCoroutineDebuggingKt;
        }
        Long l = this.IEngagementSignalsCallback_Parcel;
        if (l != null && l.longValue() != C.TIME_UNSET) {
            return this.IEngagementSignalsCallback_Parcel.longValue();
        }
        return this.IEngagementSignalsCallback.CoroutineDebuggingKt();
    }

    private long WakelockPlusApiCompanion() {
        ExoPlayer exoPlayer;
        return (this.IEngagementSignalsCallbackDefault == ProcessingState.none || this.IEngagementSignalsCallbackDefault == ProcessingState.loading || (exoPlayer = this.IEngagementSignalsCallback) == null) ? C.TIME_UNSET : exoPlayer._BOUNDARY();
    }

    private void FlutterError(String str, String str2, Object obj) {
        MethodChannel.Result result = this.ICustomTabsServiceStub;
        if (result != null) {
            result.error(str, str2, obj);
            this.ICustomTabsServiceStub = null;
        }
        this.ArtificialStackFrames.error(str, str2, obj);
    }

    public final void IsEnabledMessageCompanion() {
        if (this.IEngagementSignalsCallbackDefault == ProcessingState.loading) {
            FlutterError("abort", "Connection aborted", null);
        }
        MethodChannel.Result result = this.ICustomTabsService_Parcel;
        if (result != null) {
            result.success(new HashMap());
            this.ICustomTabsService_Parcel = null;
        }
        this.ICustomTabsServiceDefault.clear();
        this._CREATION = null;
        FlutterError();
        ExoPlayer exoPlayer = this.IEngagementSignalsCallback;
        if (exoPlayer != null) {
            exoPlayer.IPostMessageService_Parcel();
            this.IEngagementSignalsCallback = null;
            this.IEngagementSignalsCallbackDefault = ProcessingState.none;
            ColorUtils();
        }
        this.ArtificialStackFrames.endOfStream();
        this.WakelockPlusApi.endOfStream();
    }

    private static Long IsEnabledMessage(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    private static Map<String, Object> FlutterError(Object... objArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < objArr.length; i += 2) {
            map.put((String) objArr[i], objArr[i + 1]);
        }
        return map;
    }

    static /* synthetic */ void ColorUtils(AudioPlayer audioPlayer) {
        new HashMap();
        Map<String, Object> mapColorUtilsCompanion = audioPlayer.ColorUtilsCompanion();
        audioPlayer.ICustomTabsCallbackStubProxy = mapColorUtilsCompanion;
        if (mapColorUtilsCompanion != null) {
            audioPlayer.ArtificialStackFrames.success(mapColorUtilsCompanion);
            audioPlayer.ICustomTabsCallbackStubProxy = null;
        }
    }

    private void ColorUtils() {
        new HashMap();
        Map<String, Object> mapColorUtilsCompanion = ColorUtilsCompanion();
        this.ICustomTabsCallbackStubProxy = mapColorUtilsCompanion;
        if (mapColorUtilsCompanion != null) {
            this.ArtificialStackFrames.success(mapColorUtilsCompanion);
            this.ICustomTabsCallbackStubProxy = null;
        }
    }

    private DataSource.Factory IsEnabledMessage(Map<?, ?> map) {
        HashMap map2;
        String strIsEnabledMessage = null;
        if (map == null) {
            map2 = null;
        } else {
            map2 = new HashMap();
            for (Object obj : map.keySet()) {
                map2.put((String) obj, (String) map.get(obj));
            }
        }
        if (map2 != null && (strIsEnabledMessage = (String) map2.remove(HttpHeaders.USER_AGENT)) == null) {
            strIsEnabledMessage = (String) map2.remove("user-agent");
        }
        if (strIsEnabledMessage == null) {
            strIsEnabledMessage = Util.IsEnabledMessage(this.ToggleMessageCompanion, "just_audio");
        }
        DefaultHttpDataSource.Factory factory = new DefaultHttpDataSource.Factory();
        factory.ColorUtils = strIsEnabledMessage;
        factory.FlutterError = true;
        if (map2 != null && map2.size() > 0) {
            factory.ColorUtilsCompanion(map2);
        }
        return new DefaultDataSource.Factory(this.ToggleMessageCompanion, factory);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onTracksChanged(Tracks tracks) {
        for (int i = 0; i < tracks.ColorUtilsCompanion.size(); i++) {
            TrackGroup trackGroup = tracks.ColorUtilsCompanion.get(i).WakelockPlusApiCompanion;
            for (int i2 = 0; i2 < trackGroup.IsEnabledMessage; i2++) {
                Metadata metadata = trackGroup.IsEnabledMessageCompanion[i2].INotificationSideChannelStubProxy;
                if (metadata != null) {
                    for (int i3 = 0; i3 < metadata.entries.length; i3++) {
                        Metadata.Entry entry = metadata.entries[i3];
                        if (entry instanceof IcyHeaders) {
                            this.WakelockPlusApiCodec = (IcyHeaders) entry;
                            ColorUtils();
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        this.IEngagementSignalsCallbackStub = IsEnabledMessage();
        this.IPostMessageService = System.currentTimeMillis();
        if (i == 0 || i == 1) {
            Messages_gKt();
        }
        ColorUtils();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onVolumeChanged(float f) {
        Player.Listener.CC.ITrustedWebActivityCallback();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
        Player.Listener.CC.IEngagementSignalsCallbackStubProxy();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        Player.Listener.CC.IEngagementSignalsCallbackStub();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        Player.Listener.CC.IPostMessageServiceDefault();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        Player.Listener.CC.ICustomTabsService_Parcel();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        Player.Listener.CC.ICustomTabsServiceStubProxy();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        Player.Listener.CC.IEngagementSignalsCallbackDefault();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onSeekBackIncrementChanged(long j) {
        Player.Listener.CC.ICustomTabsServiceStub();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onRepeatModeChanged(int i) {
        Player.Listener.CC.IEngagementSignalsCallback();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onRenderedFirstFrame() {
        Player.Listener.CC.ICustomTabsCallbackStubProxy();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPositionDiscontinuity(int i) {
        Player.Listener.CC.ICustomTabsServiceDefault();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        Player.Listener.CC.ICustomTabsCallback_Parcel();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        Player.Listener.CC.ICustomTabsCallbackStub();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
        Player.Listener.CC.CoroutineDebuggingKt();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        Player.Listener.CC._BOUNDARY();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        Player.Listener.CC._CREATION();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        Player.Listener.CC.ICustomTabsCallback();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        Player.Listener.CC.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
        Player.Listener.CC.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        Player.Listener.CC.WakelockPlusApiCompanioncodec2();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onLoadingChanged(boolean z) {
        Player.Listener.CC.WakelockPlusApiCodec();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onIsPlayingChanged(boolean z) {
        Player.Listener.CC.ToggleMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onIsLoadingChanged(boolean z) {
        Player.Listener.CC.WakelockPlusApiCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onEvents(Player player, Player.Events events) {
        Player.Listener.CC.WakelockPlusApi();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        Player.Listener.CC.ToggleMessage();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        Player.Listener.CC.Messages_gKt();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onCues(List list) {
        Player.Listener.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onCues(CueGroup cueGroup) {
        Player.Listener.CC.IsEnabledMessage();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
        Player.Listener.CC.ColorUtils();
    }

    @Override // androidx.media3.common.Player.Listener
    public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        Player.Listener.CC.ColorUtilsCompanion();
    }
}
