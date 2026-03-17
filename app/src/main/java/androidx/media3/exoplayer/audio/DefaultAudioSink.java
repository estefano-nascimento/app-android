package androidx.media3.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.audio.AudioProcessingPipeline;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.Sonic;
import androidx.media3.common.audio.ToInt16PcmAudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.AudioTrackPositionTracker;
import androidx.media3.exoplayer.audio.DefaultAudioTrackBufferSizeProvider;
import androidx.transition.ImageViewUtils$$ExternalSyntheticApiModelOutline0;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.audio.Ac3Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.maps.android.BuildConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultAudioSink implements AudioSink {
    private static int FlutterError = 0;
    public static boolean IsEnabledMessage = false;
    private static final Object WakelockPlusApi = new Object();
    private static ExecutorService WakelockPlusApiCompanion;
    private AudioProcessingPipeline ArtificialStackFrames;
    private boolean AudioAttributesCompatParcelizer;
    private long AudioAttributesImplApi21Parcelizer;
    private long AudioAttributesImplApi26Parcelizer;
    private final ImmutableList<AudioProcessor> AudioAttributesImplBaseParcelizer;
    AudioSink.Listener ColorUtils;
    Looper ColorUtilsCompanion;
    private AuxEffectInfo CoroutineDebuggingKt;
    private AudioTrack ICustomTabsCallback;
    private final AudioTrackPositionTracker ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStub;
    private final ChannelMappingAudioProcessor ICustomTabsCallbackStubProxy;
    private Configuration ICustomTabsCallback_Parcel;
    private final Context ICustomTabsService;
    private ByteBuffer ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private boolean ICustomTabsServiceStubProxy;
    private final boolean ICustomTabsService_Parcel;
    private boolean IEngagementSignalsCallback;
    private boolean IEngagementSignalsCallbackDefault;
    private boolean IEngagementSignalsCallbackStub;
    private long IEngagementSignalsCallbackStubProxy;
    private int IEngagementSignalsCallback_Parcel;
    private int INotificationSideChannel;
    private PlayerId INotificationSideChannelDefault;
    private AudioDeviceInfoApi23 INotificationSideChannelStub;
    private boolean INotificationSideChannelStubProxy;
    private Handler INotificationSideChannel_Parcel;
    private ByteBuffer IPostMessageService;
    private final PendingExceptionHolder<AudioSink.InitializationException> IPostMessageServiceDefault;
    private boolean IPostMessageServiceStub;
    private long IPostMessageServiceStubProxy;
    private int IPostMessageService_Parcel;
    private final ArrayDeque<MediaPositionParameters> ITrustedWebActivityCallback;
    private MediaPositionParameters ITrustedWebActivityCallbackDefault;
    private PlaybackParameters ITrustedWebActivityCallbackStub;
    private ByteBuffer ITrustedWebActivityCallbackStubProxy;
    private OnRoutingChangedListenerApi24 ITrustedWebActivityCallback_Parcel;
    private StreamEventCallbackV29 ITrustedWebActivityService;
    private Configuration ITrustedWebActivityServiceDefault;
    private boolean ITrustedWebActivityServiceStub;
    private final boolean ITrustedWebActivityServiceStubProxy;
    private byte[] ITrustedWebActivityService_Parcel;
    private boolean IconCompatParcelizer;
    AudioCapabilities IsEnabledMessageCompanion;
    private final ImmutableList<AudioProcessor> MediaBrowserCompat;
    private final TrimmingAudioProcessor MediaBrowserCompatApi21Impl;
    private boolean MediaBrowserCompatCallbackHandler;
    private long MediaBrowserCompatConnectionCallback;
    private final PendingExceptionHolder<AudioSink.WriteException> MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
    private float MediaBrowserCompatCustomActionCallback;
    private long MediaBrowserCompatCustomActionResultReceiver;
    private long MediaBrowserCompatItemCallback;
    private MediaPositionParameters Messages_gKt;
    private final ConditionVariable RemoteActionCompatParcelizer;
    private long ToggleMessage;
    private AudioAttributes ToggleMessageCompanion;
    private AudioCapabilitiesReceiver WakelockPlusApiCodec;
    private final AudioOffloadSupportProvider WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ExoPlayer.AudioOffloadListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final androidx.media3.common.audio.AudioProcessorChain WakelockPlusApiCompanioncodec2;
    private final AudioTrackBufferSizeProvider _BOUNDARY;
    private int _CREATION;
    private long read;
    private boolean write;

    public interface AudioOffloadSupportProvider {
        AudioOffloadSupport IsEnabledMessageCompanion(Format format, AudioAttributes audioAttributes);
    }

    @Deprecated
    public interface AudioProcessorChain extends androidx.media3.common.audio.AudioProcessorChain {
    }

    public interface AudioTrackBufferSizeProvider {
        public static final AudioTrackBufferSizeProvider FlutterError = new DefaultAudioTrackBufferSizeProvider.Builder().ColorUtils();

        int IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, double d);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface OutputMode {
    }

    /* synthetic */ DefaultAudioSink(Builder builder, byte b) {
        this(builder);
    }

    static /* synthetic */ boolean ColorUtils(DefaultAudioSink defaultAudioSink) {
        defaultAudioSink.ICustomTabsServiceStubProxy = true;
        return true;
    }

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        /* synthetic */ InvalidAudioTrackTimestampException(String str, byte b) {
            this(str);
        }

        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    public static class DefaultAudioProcessorChain implements AudioProcessorChain {
        private final AudioProcessor[] ColorUtils;
        private final androidx.media3.common.audio.SonicAudioProcessor IsEnabledMessage;
        private final SilenceSkippingAudioProcessor IsEnabledMessageCompanion;

        public DefaultAudioProcessorChain(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new SilenceSkippingAudioProcessor(), new androidx.media3.common.audio.SonicAudioProcessor());
        }

        private DefaultAudioProcessorChain(AudioProcessor[] audioProcessorArr, SilenceSkippingAudioProcessor silenceSkippingAudioProcessor, androidx.media3.common.audio.SonicAudioProcessor sonicAudioProcessor) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.ColorUtils = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.IsEnabledMessageCompanion = silenceSkippingAudioProcessor;
            this.IsEnabledMessage = sonicAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length] = silenceSkippingAudioProcessor;
            audioProcessorArr2[audioProcessorArr.length + 1] = sonicAudioProcessor;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        public final PlaybackParameters FlutterError(PlaybackParameters playbackParameters) {
            androidx.media3.common.audio.SonicAudioProcessor sonicAudioProcessor = this.IsEnabledMessage;
            float f = playbackParameters.FlutterError;
            if (sonicAudioProcessor.ToggleMessageCompanion != f) {
                sonicAudioProcessor.ToggleMessageCompanion = f;
                sonicAudioProcessor.WakelockPlusApi = true;
            }
            androidx.media3.common.audio.SonicAudioProcessor sonicAudioProcessor2 = this.IsEnabledMessage;
            float f2 = playbackParameters.ColorUtilsCompanion;
            if (sonicAudioProcessor2.WakelockPlusApiCompanion != f2) {
                sonicAudioProcessor2.WakelockPlusApiCompanion = f2;
                sonicAudioProcessor2.WakelockPlusApi = true;
            }
            return playbackParameters;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        public final long ColorUtilsCompanion(long j) {
            if (!this.IsEnabledMessage.ColorUtils()) {
                return j;
            }
            androidx.media3.common.audio.SonicAudioProcessor sonicAudioProcessor = this.IsEnabledMessage;
            if (sonicAudioProcessor.ColorUtilsCompanion < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
                return (long) (((double) sonicAudioProcessor.ToggleMessageCompanion) * j);
            }
            long j2 = sonicAudioProcessor.ColorUtils;
            Sonic sonic = (Sonic) Assertions.FlutterError(sonicAudioProcessor.Messages_gKt);
            long j3 = j2 - ((long) ((sonic.ColorUtilsCompanion * sonic.IsEnabledMessageCompanion) * 2));
            if (sonicAudioProcessor.IsEnabledMessage.ColorUtils == sonicAudioProcessor.FlutterError.ColorUtils) {
                return Util.ColorUtils(j, j3, sonicAudioProcessor.ColorUtilsCompanion);
            }
            return Util.ColorUtils(j, j3 * ((long) sonicAudioProcessor.IsEnabledMessage.ColorUtils), sonicAudioProcessor.ColorUtilsCompanion * ((long) sonicAudioProcessor.FlutterError.ColorUtils));
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        public final boolean IsEnabledMessage(boolean z) {
            this.IsEnabledMessageCompanion.FlutterError = z;
            return z;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        public final long IsEnabledMessage() {
            return this.IsEnabledMessageCompanion.IsEnabledMessage;
        }

        @Override // androidx.media3.common.audio.AudioProcessorChain
        public final AudioProcessor[] FlutterError() {
            return this.ColorUtils;
        }
    }

    public static final class Builder {
        AudioCapabilities ColorUtils;
        private ExoPlayer.AudioOffloadListener ColorUtilsCompanion;
        public boolean FlutterError;
        public boolean IsEnabledMessage;
        androidx.media3.common.audio.AudioProcessorChain IsEnabledMessageCompanion;
        private final Context Messages_gKt;
        private boolean ToggleMessage;
        private AudioTrackBufferSizeProvider ToggleMessageCompanion;
        private AudioOffloadSupportProvider WakelockPlusApiCompanion;

        @Deprecated
        public Builder() {
            this.Messages_gKt = null;
            this.ColorUtils = AudioCapabilities.IsEnabledMessage;
            this.ToggleMessageCompanion = AudioTrackBufferSizeProvider.FlutterError;
        }

        public Builder(Context context) {
            this.Messages_gKt = context;
            this.ColorUtils = AudioCapabilities.IsEnabledMessage;
            this.ToggleMessageCompanion = AudioTrackBufferSizeProvider.FlutterError;
        }

        public final DefaultAudioSink FlutterError() {
            Assertions.FlutterError(!this.ToggleMessage);
            this.ToggleMessage = true;
            byte b = 0;
            if (this.IsEnabledMessageCompanion == null) {
                this.IsEnabledMessageCompanion = new DefaultAudioProcessorChain(new AudioProcessor[0]);
            }
            if (this.WakelockPlusApiCompanion == null) {
                this.WakelockPlusApiCompanion = new DefaultAudioOffloadSupportProvider(this.Messages_gKt);
            }
            return new DefaultAudioSink(this, b);
        }
    }

    @RequiresNonNull
    private DefaultAudioSink(Builder builder) {
        AudioCapabilities audioCapabilitiesIsEnabledMessageCompanion;
        Context context = builder.Messages_gKt;
        this.ICustomTabsService = context;
        AudioAttributes audioAttributes = AudioAttributes.IsEnabledMessageCompanion;
        this.ToggleMessageCompanion = audioAttributes;
        if (context == null) {
            audioCapabilitiesIsEnabledMessageCompanion = builder.ColorUtils;
        } else {
            audioCapabilitiesIsEnabledMessageCompanion = AudioCapabilities.IsEnabledMessageCompanion(context, audioAttributes);
        }
        this.IsEnabledMessageCompanion = audioCapabilitiesIsEnabledMessageCompanion;
        this.WakelockPlusApiCompanioncodec2 = builder.IsEnabledMessageCompanion;
        byte b = 0;
        this.ICustomTabsService_Parcel = Util.ToggleMessage >= 21 && builder.FlutterError;
        this.ITrustedWebActivityServiceStubProxy = Util.ToggleMessage >= 23 && builder.IsEnabledMessage;
        this.IPostMessageService_Parcel = 0;
        this._BOUNDARY = builder.ToggleMessageCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (AudioOffloadSupportProvider) Assertions.FlutterError(builder.WakelockPlusApiCompanion);
        ConditionVariable conditionVariable = new ConditionVariable(Clock.ColorUtilsCompanion);
        this.RemoteActionCompatParcelizer = conditionVariable;
        conditionVariable.IsEnabledMessageCompanion();
        this.ICustomTabsCallbackDefault = new AudioTrackPositionTracker(new PositionTrackerListener(this, b));
        ChannelMappingAudioProcessor channelMappingAudioProcessor = new ChannelMappingAudioProcessor();
        this.ICustomTabsCallbackStubProxy = channelMappingAudioProcessor;
        TrimmingAudioProcessor trimmingAudioProcessor = new TrimmingAudioProcessor();
        this.MediaBrowserCompatApi21Impl = trimmingAudioProcessor;
        this.MediaBrowserCompat = ImmutableList.of((TrimmingAudioProcessor) new ToInt16PcmAudioProcessor(), (TrimmingAudioProcessor) channelMappingAudioProcessor, trimmingAudioProcessor);
        this.AudioAttributesImplBaseParcelizer = ImmutableList.of(new ToFloatPcmAudioProcessor());
        this.MediaBrowserCompatCustomActionCallback = 1.0f;
        this._CREATION = 0;
        this.CoroutineDebuggingKt = new AuxEffectInfo();
        this.ITrustedWebActivityCallbackDefault = new MediaPositionParameters(PlaybackParameters.ColorUtils, 0L, 0L, (byte) 0);
        this.ITrustedWebActivityCallbackStub = PlaybackParameters.ColorUtils;
        this.INotificationSideChannelStubProxy = false;
        this.ITrustedWebActivityCallback = new ArrayDeque<>();
        this.IPostMessageServiceDefault = new PendingExceptionHolder<>();
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = new PendingExceptionHolder<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.ColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean IsEnabledMessage(Format format) {
        return ColorUtilsCompanion(format) != 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final int ColorUtilsCompanion(Format format) {
        ICustomTabsCallback();
        if (!MimeTypes.AUDIO_RAW.equals(format.MediaBrowserCompatApi21Impl)) {
            return this.IsEnabledMessageCompanion.ColorUtils(format, this.ToggleMessageCompanion) != null ? 2 : 0;
        }
        if (Util.WakelockPlusApiCompanioncodec2(format.read)) {
            return (format.read == 2 || (this.ICustomTabsService_Parcel && format.read == 4)) ? 2 : 1;
        }
        StringBuilder sb = new StringBuilder("Invalid PCM encoding: ");
        sb.append(format.read);
        Log.ColorUtils("DefaultAudioSink", sb.toString());
        return 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final AudioOffloadSupport FlutterError(Format format) {
        if (this.IPostMessageServiceStub) {
            return AudioOffloadSupport.ColorUtilsCompanion;
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(format, this.ToggleMessageCompanion);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtils(Format format, int i, int[] iArr) throws AudioSink.ConfigurationException {
        AudioOffloadSupport audioOffloadSupportIsEnabledMessageCompanion;
        AudioProcessingPipeline audioProcessingPipeline;
        int iIsEnabledMessage;
        int iIsEnabledMessage2;
        boolean z;
        int i2;
        int iIntValue;
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int iIsEnabledMessage3;
        int[] iArr2;
        ICustomTabsCallback();
        if (MimeTypes.AUDIO_RAW.equals(format.MediaBrowserCompatApi21Impl)) {
            Assertions.ColorUtilsCompanion(Util.WakelockPlusApiCompanioncodec2(format.read));
            iIsEnabledMessage = Util.IsEnabledMessage(format.read, format.IPostMessageService);
            ImmutableList.Builder builder = new ImmutableList.Builder();
            int i9 = format.read;
            if (this.ICustomTabsService_Parcel && Util.ArtificialStackFrames(i9)) {
                builder.addAll((Iterable) this.AudioAttributesImplBaseParcelizer);
            } else {
                builder.addAll((Iterable) this.MediaBrowserCompat);
                builder.add((Object[]) this.WakelockPlusApiCompanioncodec2.FlutterError());
            }
            AudioProcessingPipeline audioProcessingPipeline2 = new AudioProcessingPipeline(builder.build());
            if (audioProcessingPipeline2.equals(this.ArtificialStackFrames)) {
                audioProcessingPipeline2 = this.ArtificialStackFrames;
            }
            TrimmingAudioProcessor trimmingAudioProcessor = this.MediaBrowserCompatApi21Impl;
            int i10 = format.ITrustedWebActivityCallbackStubProxy;
            int i11 = format.ITrustedWebActivityCallbackStub;
            trimmingAudioProcessor.IsEnabledMessage = i10;
            trimmingAudioProcessor.FlutterError = i11;
            if (Util.ToggleMessage < 21 && format.IPostMessageService == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i12 = 0; i12 < 6; i12++) {
                    iArr2[i12] = i12;
                }
            } else {
                iArr2 = iArr;
            }
            this.ICustomTabsCallbackStubProxy.FlutterError = iArr2;
            AudioProcessor.AudioFormat audioFormat = new AudioProcessor.AudioFormat(format);
            try {
                if (audioFormat.equals(AudioProcessor.AudioFormat.IsEnabledMessage)) {
                    throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
                }
                for (int i13 = 0; i13 < audioProcessingPipeline2.ColorUtilsCompanion.size(); i13++) {
                    AudioProcessor audioProcessor = audioProcessingPipeline2.ColorUtilsCompanion.get(i13);
                    AudioProcessor.AudioFormat audioFormatColorUtils = audioProcessor.ColorUtils(audioFormat);
                    if (audioProcessor.ColorUtils()) {
                        Assertions.FlutterError(!audioFormatColorUtils.equals(AudioProcessor.AudioFormat.IsEnabledMessage));
                        audioFormat = audioFormatColorUtils;
                    }
                }
                audioProcessingPipeline2.Messages_gKt = audioFormat;
                int i14 = audioFormat.FlutterError;
                int i15 = audioFormat.ColorUtils;
                int iColorUtilsCompanion = Util.ColorUtilsCompanion(audioFormat.IsEnabledMessageCompanion);
                i4 = 0;
                z = false;
                iIsEnabledMessage2 = Util.IsEnabledMessage(i14, audioFormat.IsEnabledMessageCompanion);
                audioProcessingPipeline = audioProcessingPipeline2;
                i2 = i15;
                iIntValue = iColorUtilsCompanion;
                z2 = this.ITrustedWebActivityServiceStubProxy;
                i3 = i14;
            } catch (AudioProcessor.UnhandledAudioFormatException e) {
                throw new AudioSink.ConfigurationException(e, format);
            }
        } else {
            AudioProcessingPipeline audioProcessingPipeline3 = new AudioProcessingPipeline(ImmutableList.of());
            int i16 = format.AudioAttributesImplBaseParcelizer;
            if (this.IPostMessageService_Parcel == 0 || this.IPostMessageServiceStub) {
                audioOffloadSupportIsEnabledMessageCompanion = AudioOffloadSupport.ColorUtilsCompanion;
            } else {
                audioOffloadSupportIsEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion(format, this.ToggleMessageCompanion);
            }
            if (this.IPostMessageService_Parcel != 0 && audioOffloadSupportIsEnabledMessageCompanion.IsEnabledMessage) {
                int iFlutterError = androidx.media3.common.MimeTypes.FlutterError((String) Assertions.FlutterError(format.MediaBrowserCompatApi21Impl), format.IPostMessageServiceStub);
                int iColorUtilsCompanion2 = Util.ColorUtilsCompanion(format.IPostMessageService);
                audioProcessingPipeline = audioProcessingPipeline3;
                iIsEnabledMessage = -1;
                iIsEnabledMessage2 = -1;
                i4 = 1;
                z2 = true;
                i2 = i16;
                z = audioOffloadSupportIsEnabledMessageCompanion.IsEnabledMessageCompanion;
                i3 = iFlutterError;
                iIntValue = iColorUtilsCompanion2;
            } else {
                Pair<Integer, Integer> pairColorUtils = this.IsEnabledMessageCompanion.ColorUtils(format, this.ToggleMessageCompanion);
                if (pairColorUtils == null) {
                    StringBuilder sb = new StringBuilder("Unable to configure passthrough for: ");
                    sb.append(format);
                    throw new AudioSink.ConfigurationException(sb.toString(), format);
                }
                int iIntValue2 = ((Integer) pairColorUtils.first).intValue();
                audioProcessingPipeline = audioProcessingPipeline3;
                iIsEnabledMessage = -1;
                iIsEnabledMessage2 = -1;
                z = false;
                i2 = i16;
                iIntValue = ((Integer) pairColorUtils.second).intValue();
                i3 = iIntValue2;
                z2 = this.ITrustedWebActivityServiceStubProxy;
                i4 = 2;
            }
        }
        if (i3 == 0) {
            StringBuilder sb2 = new StringBuilder("Invalid output encoding (mode=");
            sb2.append(i4);
            sb2.append(") for: ");
            sb2.append(format);
            throw new AudioSink.ConfigurationException(sb2.toString(), format);
        }
        if (iIntValue == 0) {
            StringBuilder sb3 = new StringBuilder("Invalid output channel config (mode=");
            sb3.append(i4);
            sb3.append(") for: ");
            sb3.append(format);
            throw new AudioSink.ConfigurationException(sb3.toString(), format);
        }
        int i17 = format.IEngagementSignalsCallbackStubProxy;
        if (MimeTypes.AUDIO_DTS_EXPRESS.equals(format.MediaBrowserCompatApi21Impl) && i17 == -1) {
            i17 = Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
        }
        int i18 = i17;
        if (i == 0) {
            AudioTrackBufferSizeProvider audioTrackBufferSizeProvider = this._BOUNDARY;
            int minBufferSize = AudioTrack.getMinBufferSize(i2, iIntValue, i3);
            Assertions.FlutterError(minBufferSize != -2);
            i5 = i3;
            i6 = iIntValue;
            i7 = iIsEnabledMessage2;
            i8 = i2;
            iIsEnabledMessage3 = audioTrackBufferSizeProvider.IsEnabledMessage(minBufferSize, i3, i4, iIsEnabledMessage2 != -1 ? iIsEnabledMessage2 : 1, i2, i18, z2 ? 8.0d : 1.0d);
        } else {
            i5 = i3;
            i6 = iIntValue;
            i7 = iIsEnabledMessage2;
            i8 = i2;
            iIsEnabledMessage3 = i;
        }
        this.IPostMessageServiceStub = false;
        Configuration configuration = new Configuration(format, iIsEnabledMessage, i4, i7, i8, i6, i5, iIsEnabledMessage3, audioProcessingPipeline, z2, z, this.MediaBrowserCompatCallbackHandler);
        if (this.ICustomTabsCallback != null) {
            this.ITrustedWebActivityServiceDefault = configuration;
        } else {
            this.ICustomTabsCallback_Parcel = configuration;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x023f, code lost:
    
        if (r5.FlutterError() == 0) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02e0  */
    @Override // androidx.media3.exoplayer.audio.AudioSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessageCompanion(java.nio.ByteBuffer r17, long r18, int r20) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1000
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.DefaultAudioSink.IsEnabledMessageCompanion(java.nio.ByteBuffer, long, int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.media.AudioTrack WakelockPlusApiCompanioncodec2() throws androidx.media3.exoplayer.audio.AudioSink.InitializationException {
        /*
            r17 = this;
            r1 = r17
            androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration r0 = r1.ICustomTabsCallback_Parcel     // Catch: androidx.media3.exoplayer.audio.AudioSink.InitializationException -> Lf
            java.lang.Object r0 = androidx.media3.common.util.Assertions.FlutterError(r0)     // Catch: androidx.media3.exoplayer.audio.AudioSink.InitializationException -> Lf
            androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration r0 = (androidx.media3.exoplayer.audio.DefaultAudioSink.Configuration) r0     // Catch: androidx.media3.exoplayer.audio.AudioSink.InitializationException -> Lf
            android.media.AudioTrack r0 = r1.ColorUtilsCompanion(r0)     // Catch: androidx.media3.exoplayer.audio.AudioSink.InitializationException -> Lf
            return r0
        Lf:
            r0 = move-exception
            r2 = r0
            androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration r0 = r1.ICustomTabsCallback_Parcel
            int r0 = r0.ColorUtils
            r3 = 1000000(0xf4240, float:1.401298E-39)
            if (r0 <= r3) goto L4c
            androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration r0 = r1.ICustomTabsCallback_Parcel
            androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration r15 = new androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration
            androidx.media3.common.Format r4 = r0.FlutterError
            int r5 = r0.WakelockPlusApi
            int r6 = r0.ToggleMessageCompanion
            int r7 = r0.ToggleMessage
            int r8 = r0.WakelockPlusApiCompanioncodec2
            int r9 = r0.WakelockPlusApiCompanion
            int r10 = r0.Messages_gKt
            r11 = 1000000(0xf4240, float:1.401298E-39)
            androidx.media3.common.audio.AudioProcessingPipeline r12 = r0.IsEnabledMessageCompanion
            boolean r13 = r0.ColorUtilsCompanion
            boolean r14 = r0.IsEnabledMessage
            boolean r0 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0
            r3 = r15
            r16 = r2
            r2 = r15
            r15 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            android.media.AudioTrack r0 = r1.ColorUtilsCompanion(r2)     // Catch: androidx.media3.exoplayer.audio.AudioSink.InitializationException -> L46
            r1.ICustomTabsCallback_Parcel = r2     // Catch: androidx.media3.exoplayer.audio.AudioSink.InitializationException -> L46
            return r0
        L46:
            r0 = move-exception
            r2 = r16
            r2.addSuppressed(r0)
        L4c:
            androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration r0 = r1.ICustomTabsCallback_Parcel
            int r0 = r0.ToggleMessageCompanion
            r3 = 1
            if (r0 == r3) goto L54
            goto L56
        L54:
            r1.IPostMessageServiceStub = r3
        L56:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.DefaultAudioSink.WakelockPlusApiCompanioncodec2():android.media.AudioTrack");
    }

    private AudioTrack ColorUtilsCompanion(Configuration configuration) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackColorUtilsCompanion = configuration.ColorUtilsCompanion(this.ToggleMessageCompanion, this._CREATION);
            ExoPlayer.AudioOffloadListener audioOffloadListener = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (audioOffloadListener != null) {
                if (Util.ToggleMessage >= 29) {
                    audioTrackColorUtilsCompanion.isOffloadedPlayback();
                }
                audioOffloadListener.IsEnabledMessageCompanion();
            }
            return audioTrackColorUtilsCompanion;
        } catch (AudioSink.InitializationException e) {
            AudioSink.Listener listener = this.ColorUtils;
            if (listener != null) {
                listener.ColorUtilsCompanion(e);
            }
            throw e;
        }
    }

    private void ColorUtils(long j) throws Exception {
        ByteBuffer byteBufferIsEnabledMessage;
        if (!(!this.ArtificialStackFrames.FlutterError.isEmpty())) {
            ByteBuffer byteBuffer = this.IPostMessageService;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.IsEnabledMessageCompanion;
            }
            FlutterError(byteBuffer, j);
            return;
        }
        while (!this.ArtificialStackFrames.ColorUtilsCompanion()) {
            do {
                byteBufferIsEnabledMessage = this.ArtificialStackFrames.IsEnabledMessage();
                if (byteBufferIsEnabledMessage.hasRemaining()) {
                    FlutterError(byteBufferIsEnabledMessage, j);
                } else {
                    ByteBuffer byteBuffer2 = this.IPostMessageService;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    }
                    AudioProcessingPipeline audioProcessingPipeline = this.ArtificialStackFrames;
                    ByteBuffer byteBuffer3 = this.IPostMessageService;
                    if ((!audioProcessingPipeline.FlutterError.isEmpty()) && !audioProcessingPipeline.IsEnabledMessageCompanion) {
                        audioProcessingPipeline.IsEnabledMessageCompanion(byteBuffer3);
                    }
                }
            } while (!byteBufferIsEnabledMessage.hasRemaining());
            return;
        }
    }

    private boolean ArtificialStackFrames() throws Exception {
        ByteBuffer byteBuffer;
        if (!(!this.ArtificialStackFrames.FlutterError.isEmpty())) {
            ByteBuffer byteBuffer2 = this.ITrustedWebActivityCallbackStubProxy;
            if (byteBuffer2 == null) {
                return true;
            }
            FlutterError(byteBuffer2, Long.MIN_VALUE);
            return this.ITrustedWebActivityCallbackStubProxy == null;
        }
        AudioProcessingPipeline audioProcessingPipeline = this.ArtificialStackFrames;
        if ((!audioProcessingPipeline.FlutterError.isEmpty()) && !audioProcessingPipeline.IsEnabledMessageCompanion) {
            audioProcessingPipeline.IsEnabledMessageCompanion = true;
            audioProcessingPipeline.FlutterError.get(0).IsEnabledMessageCompanion();
        }
        ColorUtils(Long.MIN_VALUE);
        return this.ArtificialStackFrames.ColorUtilsCompanion() && ((byteBuffer = this.ITrustedWebActivityCallbackStubProxy) == null || !byteBuffer.hasRemaining());
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void FlutterError(java.nio.ByteBuffer r13, long r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.DefaultAudioSink.FlutterError(java.nio.ByteBuffer, long):void");
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessageCompanion(PlaybackParameters playbackParameters) {
        this.ITrustedWebActivityCallbackStub = new PlaybackParameters(Util.ColorUtilsCompanion(playbackParameters.FlutterError, 0.1f, 8.0f), Util.ColorUtilsCompanion(playbackParameters.ColorUtilsCompanion, 0.1f, 8.0f));
        if (ICustomTabsServiceDefault()) {
            CoroutineDebuggingKt();
        } else {
            IsEnabledMessage(playbackParameters);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(boolean z) {
        this.INotificationSideChannelStubProxy = z;
        IsEnabledMessage(ICustomTabsServiceDefault() ? PlaybackParameters.ColorUtils : this.ITrustedWebActivityCallbackStub);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(AudioAttributes audioAttributes) {
        if (this.ToggleMessageCompanion.equals(audioAttributes)) {
            return;
        }
        this.ToggleMessageCompanion = audioAttributes;
        if (this.MediaBrowserCompatCallbackHandler) {
            return;
        }
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.WakelockPlusApiCodec;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.ColorUtils = audioAttributes;
            audioCapabilitiesReceiver.ColorUtilsCompanion(AudioCapabilities.IsEnabledMessage(audioCapabilitiesReceiver.IsEnabledMessageCompanion, audioAttributes, audioCapabilitiesReceiver.ToggleMessage));
        }
        IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtilsCompanion(int i) {
        if (this._CREATION != i) {
            this._CREATION = i;
            this.IEngagementSignalsCallbackDefault = i != 0;
            IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtilsCompanion(AuxEffectInfo auxEffectInfo) {
        if (this.CoroutineDebuggingKt.equals(auxEffectInfo)) {
            return;
        }
        int i = auxEffectInfo.FlutterError;
        float f = auxEffectInfo.IsEnabledMessage;
        if (this.ICustomTabsCallback != null) {
            if (this.CoroutineDebuggingKt.FlutterError != i) {
                this.ICustomTabsCallback.attachAuxEffect(i);
            }
            if (i != 0) {
                this.ICustomTabsCallback.setAuxEffectSendLevel(f);
            }
        }
        this.CoroutineDebuggingKt = auxEffectInfo;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessageCompanion(AudioDeviceInfo audioDeviceInfo) {
        this.INotificationSideChannelStub = audioDeviceInfo == null ? null : new AudioDeviceInfoApi23(audioDeviceInfo);
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.WakelockPlusApiCodec;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.FlutterError(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.ICustomTabsCallback;
        if (audioTrack != null) {
            Api23.ColorUtils(audioTrack, this.INotificationSideChannelStub);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtils() {
        Assertions.FlutterError(Util.ToggleMessage >= 21);
        Assertions.FlutterError(this.IEngagementSignalsCallbackDefault);
        if (this.MediaBrowserCompatCallbackHandler) {
            return;
        }
        this.MediaBrowserCompatCallbackHandler = true;
        IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage() {
        if (this.MediaBrowserCompatCallbackHandler) {
            this.MediaBrowserCompatCallbackHandler = false;
            IsEnabledMessageCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void FlutterError(int i) {
        Assertions.FlutterError(Util.ToggleMessage >= 29);
        this.IPostMessageService_Parcel = i;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(float f) {
        if (this.MediaBrowserCompatCustomActionCallback != f) {
            this.MediaBrowserCompatCustomActionCallback = f;
            ICustomTabsService();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void WakelockPlusApiCodec() {
        IsEnabledMessageCompanion();
        UnmodifiableIterator<AudioProcessor> it = this.MediaBrowserCompat.iterator();
        while (it.hasNext()) {
            it.next().WakelockPlusApi();
        }
        UnmodifiableIterator<AudioProcessor> it2 = this.AudioAttributesImplBaseParcelizer.iterator();
        while (it2.hasNext()) {
            it2.next().WakelockPlusApi();
        }
        AudioProcessingPipeline audioProcessingPipeline = this.ArtificialStackFrames;
        if (audioProcessingPipeline != null) {
            for (int i = 0; i < audioProcessingPipeline.ColorUtilsCompanion.size(); i++) {
                AudioProcessor audioProcessor = audioProcessingPipeline.ColorUtilsCompanion.get(i);
                audioProcessor.ColorUtilsCompanion();
                audioProcessor.WakelockPlusApi();
            }
            audioProcessingPipeline.ColorUtils = new ByteBuffer[0];
            audioProcessingPipeline.IsEnabledMessage = AudioProcessor.AudioFormat.IsEnabledMessage;
            audioProcessingPipeline.Messages_gKt = AudioProcessor.AudioFormat.IsEnabledMessage;
            audioProcessingPipeline.IsEnabledMessageCompanion = false;
        }
        this.ITrustedWebActivityServiceStub = false;
        this.IPostMessageServiceStub = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        AudioCapabilitiesReceiver.AudioDeviceCallbackV23 audioDeviceCallbackV23;
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.WakelockPlusApiCodec;
        if (audioCapabilitiesReceiver == null || !audioCapabilitiesReceiver.ToggleMessageCompanion) {
            return;
        }
        audioCapabilitiesReceiver.FlutterError = null;
        if (Util.ToggleMessage >= 23 && (audioDeviceCallbackV23 = audioCapabilitiesReceiver.ColorUtilsCompanion) != null) {
            AudioCapabilitiesReceiver.Api23.ColorUtilsCompanion(audioCapabilitiesReceiver.IsEnabledMessageCompanion, audioDeviceCallbackV23);
        }
        BroadcastReceiver broadcastReceiver = audioCapabilitiesReceiver.WakelockPlusApi;
        if (broadcastReceiver != null) {
            audioCapabilitiesReceiver.IsEnabledMessageCompanion.unregisterReceiver(broadcastReceiver);
        }
        AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = audioCapabilitiesReceiver.IsEnabledMessage;
        if (externalSurroundSoundSettingObserver != null) {
            externalSurroundSoundSettingObserver.ColorUtilsCompanion.unregisterContentObserver(externalSurroundSoundSettingObserver);
        }
        audioCapabilitiesReceiver.ToggleMessageCompanion = false;
    }

    private void _CREATION() {
        this.MediaBrowserCompatConnectionCallback = 0L;
        this.AudioAttributesImplApi26Parcelizer = 0L;
        this.MediaBrowserCompatCustomActionResultReceiver = 0L;
        this.MediaBrowserCompatItemCallback = 0L;
        this.IEngagementSignalsCallbackStub = false;
        this.ICustomTabsServiceStub = 0;
        this.ITrustedWebActivityCallbackDefault = new MediaPositionParameters(this.ITrustedWebActivityCallbackStub, 0L, 0L, (byte) 0);
        this.AudioAttributesImplApi21Parcelizer = 0L;
        this.Messages_gKt = null;
        this.ITrustedWebActivityCallback.clear();
        this.IPostMessageService = null;
        this.IEngagementSignalsCallback_Parcel = 0;
        this.ITrustedWebActivityCallbackStubProxy = null;
        this.AudioAttributesCompatParcelizer = false;
        this.IEngagementSignalsCallback = false;
        this.ICustomTabsServiceStubProxy = false;
        this.ICustomTabsServiceDefault = null;
        this.ICustomTabsCallbackStub = 0;
        this.MediaBrowserCompatApi21Impl.ToggleMessage = 0L;
        AudioProcessingPipeline audioProcessingPipeline = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        this.ArtificialStackFrames = audioProcessingPipeline;
        audioProcessingPipeline.FlutterError();
    }

    private void IsEnabledMessage(PlaybackParameters playbackParameters) {
        MediaPositionParameters mediaPositionParameters = new MediaPositionParameters(playbackParameters, C.TIME_UNSET, C.TIME_UNSET, (byte) 0);
        if (this.ICustomTabsCallback != null) {
            this.Messages_gKt = mediaPositionParameters;
        } else {
            this.ITrustedWebActivityCallbackDefault = mediaPositionParameters;
        }
    }

    private void ColorUtilsCompanion(long j) {
        PlaybackParameters playbackParametersFlutterError;
        if (!ICustomTabsServiceDefault()) {
            if (ICustomTabsCallbackStub()) {
                playbackParametersFlutterError = this.WakelockPlusApiCompanioncodec2.FlutterError(this.ITrustedWebActivityCallbackStub);
            } else {
                playbackParametersFlutterError = PlaybackParameters.ColorUtils;
            }
            this.ITrustedWebActivityCallbackStub = playbackParametersFlutterError;
        } else {
            playbackParametersFlutterError = PlaybackParameters.ColorUtils;
        }
        PlaybackParameters playbackParameters = playbackParametersFlutterError;
        this.INotificationSideChannelStubProxy = ICustomTabsCallbackStub() ? this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(this.INotificationSideChannelStubProxy) : false;
        this.ITrustedWebActivityCallback.add(new MediaPositionParameters(playbackParameters, Math.max(0L, j), Util.ColorUtils(ICustomTabsCallbackDefault(), this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanioncodec2), (byte) 0));
        AudioProcessingPipeline audioProcessingPipeline = this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion;
        this.ArtificialStackFrames = audioProcessingPipeline;
        audioProcessingPipeline.FlutterError();
        AudioSink.Listener listener = this.ColorUtils;
        if (listener != null) {
            listener.IsEnabledMessage(this.INotificationSideChannelStubProxy);
        }
    }

    private boolean ICustomTabsCallbackStub() {
        if (!this.MediaBrowserCompatCallbackHandler && this.ICustomTabsCallback_Parcel.ToggleMessageCompanion == 0) {
            int i = this.ICustomTabsCallback_Parcel.FlutterError.read;
            if (!this.ICustomTabsService_Parcel || !Util.ArtificialStackFrames(i)) {
                return true;
            }
        }
        return false;
    }

    private boolean ICustomTabsServiceDefault() {
        Configuration configuration = this.ICustomTabsCallback_Parcel;
        return configuration != null && configuration.ColorUtilsCompanion && Util.ToggleMessage >= 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.ICustomTabsCallback_Parcel.ToggleMessageCompanion == 0 ? this.MediaBrowserCompatConnectionCallback / ((long) this.ICustomTabsCallback_Parcel.WakelockPlusApi) : this.AudioAttributesImplApi26Parcelizer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long ICustomTabsCallbackDefault() {
        return this.ICustomTabsCallback_Parcel.ToggleMessageCompanion == 0 ? Util.ColorUtilsCompanion(this.MediaBrowserCompatCustomActionResultReceiver, this.ICustomTabsCallback_Parcel.ToggleMessage) : this.MediaBrowserCompatItemCallback;
    }

    private void ICustomTabsCallback() {
        AudioCapabilities audioCapabilities;
        AudioCapabilitiesReceiver.AudioDeviceCallbackV23 audioDeviceCallbackV23;
        if (this.WakelockPlusApiCodec != null || this.ICustomTabsService == null) {
            return;
        }
        this.ColorUtilsCompanion = Looper.myLooper();
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = new AudioCapabilitiesReceiver(this.ICustomTabsService, new AudioCapabilitiesReceiver.Listener() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink$$ExternalSyntheticLambda6
            @Override // androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver.Listener
            public final void IsEnabledMessageCompanion(AudioCapabilities audioCapabilities2) {
                DefaultAudioSink defaultAudioSink = this.ColorUtilsCompanion;
                Looper looperMyLooper = Looper.myLooper();
                Looper looper = defaultAudioSink.ColorUtilsCompanion;
                if (looper == looperMyLooper) {
                    if (audioCapabilities2.equals(defaultAudioSink.IsEnabledMessageCompanion)) {
                        return;
                    }
                    defaultAudioSink.IsEnabledMessageCompanion = audioCapabilities2;
                    AudioSink.Listener listener = defaultAudioSink.ColorUtils;
                    if (listener != null) {
                        listener.ColorUtils();
                        return;
                    }
                    return;
                }
                String name = BuildConfig.TRAVIS;
                String name2 = looper == null ? BuildConfig.TRAVIS : looper.getThread().getName();
                if (looperMyLooper != null) {
                    name = looperMyLooper.getThread().getName();
                }
                StringBuilder sb = new StringBuilder("Current looper (");
                sb.append(name);
                sb.append(") is not the playback looper (");
                sb.append(name2);
                sb.append(")");
                throw new IllegalStateException(sb.toString());
            }
        }, this.ToggleMessageCompanion, this.INotificationSideChannelStub);
        this.WakelockPlusApiCodec = audioCapabilitiesReceiver;
        if (audioCapabilitiesReceiver.ToggleMessageCompanion) {
            audioCapabilities = (AudioCapabilities) Assertions.FlutterError(audioCapabilitiesReceiver.FlutterError);
        } else {
            audioCapabilitiesReceiver.ToggleMessageCompanion = true;
            AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver = audioCapabilitiesReceiver.IsEnabledMessage;
            if (externalSurroundSoundSettingObserver != null) {
                externalSurroundSoundSettingObserver.ColorUtilsCompanion.registerContentObserver(externalSurroundSoundSettingObserver.IsEnabledMessage, false, externalSurroundSoundSettingObserver);
            }
            if (Util.ToggleMessage >= 23 && (audioDeviceCallbackV23 = audioCapabilitiesReceiver.ColorUtilsCompanion) != null) {
                AudioCapabilitiesReceiver.Api23.IsEnabledMessageCompanion(audioCapabilitiesReceiver.IsEnabledMessageCompanion, audioDeviceCallbackV23, audioCapabilitiesReceiver.Messages_gKt);
            }
            AudioCapabilities audioCapabilitiesColorUtilsCompanion = AudioCapabilities.ColorUtilsCompanion(audioCapabilitiesReceiver.IsEnabledMessageCompanion, audioCapabilitiesReceiver.WakelockPlusApi != null ? audioCapabilitiesReceiver.IsEnabledMessageCompanion.registerReceiver(audioCapabilitiesReceiver.WakelockPlusApi, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, audioCapabilitiesReceiver.Messages_gKt) : null, audioCapabilitiesReceiver.ColorUtils, audioCapabilitiesReceiver.ToggleMessage);
            audioCapabilitiesReceiver.FlutterError = audioCapabilitiesColorUtilsCompanion;
            audioCapabilities = audioCapabilitiesColorUtilsCompanion;
        }
        this.IsEnabledMessageCompanion = audioCapabilities;
    }

    private int FlutterError(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (Util.ToggleMessage >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.ICustomTabsServiceDefault == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.ICustomTabsServiceDefault = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.ICustomTabsServiceDefault.putInt(1431633921);
        }
        if (this.ICustomTabsCallbackStub == 0) {
            this.ICustomTabsServiceDefault.putInt(4, i);
            this.ICustomTabsServiceDefault.putLong(8, j * 1000);
            this.ICustomTabsServiceDefault.position(0);
            this.ICustomTabsCallbackStub = i;
        }
        int iRemaining = this.ICustomTabsServiceDefault.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.ICustomTabsServiceDefault, iRemaining, 1);
            if (iWrite < 0) {
                this.ICustomTabsCallbackStub = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iWrite2 = audioTrack.write(byteBuffer, i, 1);
        if (iWrite2 < 0) {
            this.ICustomTabsCallbackStub = 0;
            return iWrite2;
        }
        this.ICustomTabsCallbackStub -= iWrite2;
        return iWrite2;
    }

    private void _BOUNDARY() {
        if (this.AudioAttributesCompatParcelizer) {
            return;
        }
        this.AudioAttributesCompatParcelizer = true;
        AudioTrackPositionTracker audioTrackPositionTracker = this.ICustomTabsCallbackDefault;
        long jICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        audioTrackPositionTracker.ICustomTabsService = audioTrackPositionTracker.FlutterError();
        audioTrackPositionTracker.ICustomTabsServiceDefault = Util.ColorUtilsCompanion(audioTrackPositionTracker.ToggleMessage.FlutterError());
        audioTrackPositionTracker.WakelockPlusApiCompanion = jICustomTabsCallbackDefault;
        AudioTrack audioTrack = this.ICustomTabsCallback;
        if (Util.ToggleMessage >= 29 && audioTrack.isOffloadedPlayback()) {
            this.ICustomTabsServiceStubProxy = false;
        }
        this.ICustomTabsCallback.stop();
        this.ICustomTabsCallbackStub = 0;
    }

    private static void FlutterError(final AudioTrack audioTrack, final ConditionVariable conditionVariable, final AudioSink.Listener listener, final AudioSink.AudioTrackConfig audioTrackConfig) {
        conditionVariable.IsEnabledMessage();
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (WakelockPlusApi) {
            if (WakelockPlusApiCompanion == null) {
                WakelockPlusApiCompanion = Util.IsEnabledMessageCompanion("ExoPlayer:AudioTrackReleaseThread");
            }
            FlutterError++;
            WakelockPlusApiCompanion.execute(new Runnable() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultAudioSink.FlutterError(audioTrack, listener, handler, audioTrackConfig, conditionVariable);
                }
            });
        }
    }

    static /* synthetic */ void FlutterError(AudioTrack audioTrack, final AudioSink.Listener listener, Handler handler, final AudioSink.AudioTrackConfig audioTrackConfig, ConditionVariable conditionVariable) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (listener != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        listener.ColorUtilsCompanion(audioTrackConfig);
                    }
                });
            }
            conditionVariable.IsEnabledMessageCompanion();
            synchronized (WakelockPlusApi) {
                int i = FlutterError - 1;
                FlutterError = i;
                if (i == 0) {
                    WakelockPlusApiCompanion.shutdown();
                    WakelockPlusApiCompanion = null;
                }
            }
        } catch (Throwable th) {
            if (listener != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        listener.ColorUtilsCompanion(audioTrackConfig);
                    }
                });
            }
            conditionVariable.IsEnabledMessageCompanion();
            synchronized (WakelockPlusApi) {
                int i2 = FlutterError - 1;
                FlutterError = i2;
                if (i2 == 0) {
                    WakelockPlusApiCompanion.shutdown();
                    WakelockPlusApiCompanion = null;
                }
                throw th;
            }
        }
    }

    static final class OnRoutingChangedListenerApi24 {
        private final AudioTrack ColorUtilsCompanion;
        private final AudioCapabilitiesReceiver IsEnabledMessage;
        private AudioRouting.OnRoutingChangedListener IsEnabledMessageCompanion = new AudioRouting.OnRoutingChangedListener() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink$OnRoutingChangedListenerApi24$$ExternalSyntheticLambda4
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.ColorUtilsCompanion.mY_(audioRouting);
            }
        };

        public OnRoutingChangedListenerApi24(AudioTrack audioTrack, AudioCapabilitiesReceiver audioCapabilitiesReceiver) {
            this.ColorUtilsCompanion = audioTrack;
            this.IsEnabledMessage = audioCapabilitiesReceiver;
            audioTrack.addOnRoutingChangedListener(this.IsEnabledMessageCompanion, new Handler(Looper.myLooper()));
        }

        public final void IsEnabledMessageCompanion() {
            this.ColorUtilsCompanion.removeOnRoutingChangedListener(ImageViewUtils$$ExternalSyntheticApiModelOutline0.nl_(Assertions.FlutterError(this.IsEnabledMessageCompanion)));
            this.IsEnabledMessageCompanion = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mY_(AudioRouting audioRouting) {
            if (this.IsEnabledMessageCompanion == null || audioRouting.getRoutedDevice() == null) {
                return;
            }
            this.IsEnabledMessage.FlutterError(audioRouting.getRoutedDevice());
        }
    }

    final class StreamEventCallbackV29 {
        final Handler FlutterError = new Handler(Looper.myLooper());
        final AudioTrack$StreamEventCallback IsEnabledMessage;

        public StreamEventCallbackV29() {
            this.IsEnabledMessage = new AudioTrack$StreamEventCallback() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink.StreamEventCallbackV29.1
                public void onDataRequest(AudioTrack audioTrack, int i) {
                    if (audioTrack.equals(DefaultAudioSink.this.ICustomTabsCallback) && DefaultAudioSink.this.ColorUtils != null && DefaultAudioSink.this.ITrustedWebActivityServiceStub) {
                        DefaultAudioSink.this.ColorUtils.FlutterError();
                    }
                }

                public void onPresentationEnded(AudioTrack audioTrack) {
                    if (audioTrack.equals(DefaultAudioSink.this.ICustomTabsCallback)) {
                        DefaultAudioSink.ColorUtils(DefaultAudioSink.this);
                    }
                }

                public void onTearDown(AudioTrack audioTrack) {
                    if (audioTrack.equals(DefaultAudioSink.this.ICustomTabsCallback) && DefaultAudioSink.this.ColorUtils != null && DefaultAudioSink.this.ITrustedWebActivityServiceStub) {
                        DefaultAudioSink.this.ColorUtils.FlutterError();
                    }
                }
            };
        }
    }

    static final class MediaPositionParameters {
        public final long FlutterError;
        public final long IsEnabledMessage;
        public final PlaybackParameters IsEnabledMessageCompanion;

        /* synthetic */ MediaPositionParameters(PlaybackParameters playbackParameters, long j, long j2, byte b) {
            this(playbackParameters, j, j2);
        }

        private MediaPositionParameters(PlaybackParameters playbackParameters, long j, long j2) {
            this.IsEnabledMessageCompanion = playbackParameters;
            this.FlutterError = j;
            this.IsEnabledMessage = j2;
        }
    }

    final class PositionTrackerListener implements AudioTrackPositionTracker.Listener {
        private PositionTrackerListener() {
        }

        /* synthetic */ PositionTrackerListener(DefaultAudioSink defaultAudioSink, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public final void IsEnabledMessage(long j, long j2, long j3, long j4) {
            StringBuilder sb = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
            sb.append(j);
            sb.append(", ");
            sb.append(j2);
            sb.append(", ");
            sb.append(j3);
            sb.append(", ");
            sb.append(j4);
            sb.append(", ");
            sb.append(DefaultAudioSink.this.WakelockPlusApiCompanionExternalSyntheticLambda0());
            sb.append(", ");
            sb.append(DefaultAudioSink.this.ICustomTabsCallbackDefault());
            String string = sb.toString();
            if (DefaultAudioSink.IsEnabledMessage) {
                throw new InvalidAudioTrackTimestampException(string, (byte) 0);
            }
            Log.ColorUtils("DefaultAudioSink", string);
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public final void ColorUtilsCompanion(long j, long j2, long j3, long j4) {
            StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
            sb.append(j);
            sb.append(", ");
            sb.append(j2);
            sb.append(", ");
            sb.append(j3);
            sb.append(", ");
            sb.append(j4);
            sb.append(", ");
            sb.append(DefaultAudioSink.this.WakelockPlusApiCompanionExternalSyntheticLambda0());
            sb.append(", ");
            sb.append(DefaultAudioSink.this.ICustomTabsCallbackDefault());
            String string = sb.toString();
            if (DefaultAudioSink.IsEnabledMessage) {
                throw new InvalidAudioTrackTimestampException(string, (byte) 0);
            }
            Log.ColorUtils("DefaultAudioSink", string);
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public final void ColorUtils(long j) {
            StringBuilder sb = new StringBuilder("Ignoring impossibly large audio latency: ");
            sb.append(j);
            Log.ColorUtils("DefaultAudioSink", sb.toString());
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public final void IsEnabledMessageCompanion(long j) {
            if (DefaultAudioSink.this.ColorUtils != null) {
                DefaultAudioSink.this.ColorUtils.ColorUtils(j);
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackPositionTracker.Listener
        public final void ColorUtilsCompanion(int i, long j) {
            if (DefaultAudioSink.this.ColorUtils != null) {
                DefaultAudioSink.this.ColorUtils.IsEnabledMessage(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.IEngagementSignalsCallbackStubProxy);
            }
        }
    }

    static final class Configuration {
        public final int ColorUtils;
        public final boolean ColorUtilsCompanion;
        public final Format FlutterError;
        public final boolean IsEnabledMessage;
        public final AudioProcessingPipeline IsEnabledMessageCompanion;
        public final int Messages_gKt;
        public final int ToggleMessage;
        public final int ToggleMessageCompanion;
        public final int WakelockPlusApi;
        public final int WakelockPlusApiCompanion;
        public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        public final int WakelockPlusApiCompanioncodec2;

        public Configuration(Format format, int i, int i2, int i3, int i4, int i5, int i6, int i7, AudioProcessingPipeline audioProcessingPipeline, boolean z, boolean z2, boolean z3) {
            this.FlutterError = format;
            this.WakelockPlusApi = i;
            this.ToggleMessageCompanion = i2;
            this.ToggleMessage = i3;
            this.WakelockPlusApiCompanioncodec2 = i4;
            this.WakelockPlusApiCompanion = i5;
            this.Messages_gKt = i6;
            this.ColorUtils = i7;
            this.IsEnabledMessageCompanion = audioProcessingPipeline;
            this.ColorUtilsCompanion = z;
            this.IsEnabledMessage = z2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z3;
        }

        public final AudioSink.AudioTrackConfig ColorUtils() {
            return new AudioSink.AudioTrackConfig(this.Messages_gKt, this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ToggleMessageCompanion == 1, this.ColorUtils);
        }

        private static android.media.AudioAttributes ColorUtils(AudioAttributes audioAttributes, boolean z) {
            if (!z) {
                if (audioAttributes.FlutterError == null) {
                    audioAttributes.FlutterError = new AudioAttributes.AudioAttributesV21();
                }
                return audioAttributes.FlutterError.IsEnabledMessage;
            }
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public final AudioTrack ColorUtilsCompanion(androidx.media3.common.AudioAttributes audioAttributes, int i) throws AudioSink.InitializationException {
            AudioTrack audioTrack;
            try {
                if (Util.ToggleMessage < 29) {
                    if (Util.ToggleMessage >= 21) {
                        audioTrack = new AudioTrack(ColorUtils(audioAttributes, this.WakelockPlusApiCompanionExternalSyntheticLambda0), Util.ColorUtils(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, this.Messages_gKt), this.ColorUtils, 1, i);
                    } else {
                        int iToggleMessageCompanion = Util.ToggleMessageCompanion(audioAttributes.ToggleMessage);
                        if (i == 0) {
                            audioTrack = new AudioTrack(iToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, this.Messages_gKt, this.ColorUtils, 1);
                        } else {
                            audioTrack = new AudioTrack(iToggleMessageCompanion, this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, this.Messages_gKt, this.ColorUtils, 1, i);
                        }
                    }
                } else {
                    audioTrack = new AudioTrack.Builder().setAudioAttributes(ColorUtils(audioAttributes, this.WakelockPlusApiCompanionExternalSyntheticLambda0)).setAudioFormat(Util.ColorUtils(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, this.Messages_gKt)).setTransferMode(1).setBufferSizeInBytes(this.ColorUtils).setSessionId(i).setOffloadedPlayback(this.ToggleMessageCompanion == 1).build();
                }
                int state = audioTrack.getState();
                if (state == 1) {
                    return audioTrack;
                }
                try {
                    audioTrack.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, this.ColorUtils, this.FlutterError, this.ToggleMessageCompanion == 1, null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AudioSink.InitializationException(0, this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, this.ColorUtils, this.FlutterError, this.ToggleMessageCompanion == 1, e);
            }
        }
    }

    static final class PendingExceptionHolder<T extends Exception> {
        T FlutterError;
        private final long IsEnabledMessage = 100;
        private long IsEnabledMessageCompanion;

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public final void IsEnabledMessageCompanion(T t) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.FlutterError == null) {
                this.FlutterError = t;
                this.IsEnabledMessageCompanion = this.IsEnabledMessage + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.IsEnabledMessageCompanion) {
                T t2 = this.FlutterError;
                if (t2 != t) {
                    t2.addSuppressed(t);
                }
                T t3 = this.FlutterError;
                this.FlutterError = null;
                throw t3;
            }
        }
    }

    static final class Api23 {
        private Api23() {
        }

        public static void ColorUtils(AudioTrack audioTrack, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
            audioTrack.setPreferredDevice(audioDeviceInfoApi23 == null ? null : audioDeviceInfoApi23.ColorUtils);
        }
    }

    static final class Api31 {
        private Api31() {
        }

        public static void IsEnabledMessage(AudioTrack audioTrack, PlayerId playerId) {
            LogSessionId logSessionId = ((PlayerId.LogSessionIdApi31) Assertions.FlutterError(playerId.ColorUtilsCompanion)).ColorUtilsCompanion;
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionId);
        }
    }

    public static /* synthetic */ void FlutterError(DefaultAudioSink defaultAudioSink) {
        if (defaultAudioSink.ToggleMessage >= 300000) {
            defaultAudioSink.ColorUtils.IsEnabledMessageCompanion();
            defaultAudioSink.ToggleMessage = 0L;
        }
    }

    private void CoroutineDebuggingKt() {
        if (this.ICustomTabsCallback != null) {
            try {
                this.ICustomTabsCallback.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.ITrustedWebActivityCallbackStub.FlutterError).setPitch(this.ITrustedWebActivityCallbackStub.ColorUtilsCompanion).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                Log.IsEnabledMessage("DefaultAudioSink", "Failed to set playback params", e);
            }
            PlaybackParameters playbackParameters = new PlaybackParameters(this.ICustomTabsCallback.getPlaybackParams().getSpeed(), this.ICustomTabsCallback.getPlaybackParams().getPitch());
            this.ITrustedWebActivityCallbackStub = playbackParameters;
            AudioTrackPositionTracker audioTrackPositionTracker = this.ICustomTabsCallbackDefault;
            audioTrackPositionTracker.ColorUtils = playbackParameters.FlutterError;
            AudioTimestampPoller audioTimestampPoller = audioTrackPositionTracker.IsEnabledMessageCompanion;
            if (audioTimestampPoller != null && audioTimestampPoller.ColorUtils != null) {
                audioTimestampPoller.IsEnabledMessageCompanion(0);
            }
            audioTrackPositionTracker.ColorUtilsCompanion();
        }
    }

    private void ICustomTabsService() {
        if (this.ICustomTabsCallback != null) {
            if (Util.ToggleMessage < 21) {
                AudioTrack audioTrack = this.ICustomTabsCallback;
                float f = this.MediaBrowserCompatCustomActionCallback;
                audioTrack.setStereoVolume(f, f);
                return;
            }
            this.ICustomTabsCallback.setVolume(this.MediaBrowserCompatCustomActionCallback);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessageCompanion() {
        OnRoutingChangedListenerApi24 onRoutingChangedListenerApi24;
        if (this.ICustomTabsCallback != null) {
            _CREATION();
            if (((AudioTrack) Assertions.FlutterError(this.ICustomTabsCallbackDefault.IsEnabledMessage)).getPlayState() == 3) {
                this.ICustomTabsCallback.pause();
            }
            AudioTrack audioTrack = this.ICustomTabsCallback;
            if (Util.ToggleMessage >= 29 && audioTrack.isOffloadedPlayback()) {
                StreamEventCallbackV29 streamEventCallbackV29 = (StreamEventCallbackV29) Assertions.FlutterError(this.ITrustedWebActivityService);
                this.ICustomTabsCallback.unregisterStreamEventCallback(streamEventCallbackV29.IsEnabledMessage);
                streamEventCallbackV29.FlutterError.removeCallbacksAndMessages(null);
            }
            if (Util.ToggleMessage < 21 && !this.IEngagementSignalsCallbackDefault) {
                this._CREATION = 0;
            }
            AudioSink.AudioTrackConfig audioTrackConfigColorUtils = this.ICustomTabsCallback_Parcel.ColorUtils();
            Configuration configuration = this.ITrustedWebActivityServiceDefault;
            if (configuration != null) {
                this.ICustomTabsCallback_Parcel = configuration;
                this.ITrustedWebActivityServiceDefault = null;
            }
            AudioTrackPositionTracker audioTrackPositionTracker = this.ICustomTabsCallbackDefault;
            audioTrackPositionTracker.ColorUtilsCompanion();
            audioTrackPositionTracker.IsEnabledMessage = null;
            audioTrackPositionTracker.IsEnabledMessageCompanion = null;
            if (Util.ToggleMessage >= 24 && (onRoutingChangedListenerApi24 = this.ITrustedWebActivityCallback_Parcel) != null) {
                onRoutingChangedListenerApi24.IsEnabledMessageCompanion();
                this.ITrustedWebActivityCallback_Parcel = null;
            }
            FlutterError(this.ICustomTabsCallback, this.RemoteActionCompatParcelizer, this.ColorUtils, audioTrackConfigColorUtils);
            this.ICustomTabsCallback = null;
        }
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal.FlutterError = null;
        this.IPostMessageServiceDefault.FlutterError = null;
        this.read = 0L;
        this.ToggleMessage = 0L;
        Handler handler = this.INotificationSideChannel_Parcel;
        if (handler != null) {
            ((Handler) Assertions.FlutterError(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final long FlutterError(boolean z) {
        long jIsEnabledMessageCompanion;
        if (this.ICustomTabsCallback == null || this.write) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.ICustomTabsCallbackDefault.FlutterError(z), Util.ColorUtils(ICustomTabsCallbackDefault(), this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanioncodec2));
        while (!this.ITrustedWebActivityCallback.isEmpty() && jMin >= this.ITrustedWebActivityCallback.getFirst().IsEnabledMessage) {
            this.ITrustedWebActivityCallbackDefault = this.ITrustedWebActivityCallback.remove();
        }
        long j = this.ITrustedWebActivityCallbackDefault.IsEnabledMessage;
        if (this.ITrustedWebActivityCallback.isEmpty()) {
            jIsEnabledMessageCompanion = this.ITrustedWebActivityCallbackDefault.FlutterError + this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(jMin - j);
        } else {
            MediaPositionParameters first = this.ITrustedWebActivityCallback.getFirst();
            jIsEnabledMessageCompanion = first.FlutterError - Util.IsEnabledMessageCompanion(first.IsEnabledMessage - jMin, this.ITrustedWebActivityCallbackDefault.IsEnabledMessageCompanion.FlutterError);
        }
        long jIsEnabledMessage = this.WakelockPlusApiCompanioncodec2.IsEnabledMessage();
        long jColorUtils = Util.ColorUtils(jIsEnabledMessage, this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanioncodec2);
        long j2 = this.read;
        if (jIsEnabledMessage > j2) {
            long jColorUtils2 = Util.ColorUtils(jIsEnabledMessage - j2, this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanioncodec2);
            this.read = jIsEnabledMessage;
            this.ToggleMessage += jColorUtils2;
            if (this.INotificationSideChannel_Parcel == null) {
                this.INotificationSideChannel_Parcel = new Handler(Looper.myLooper());
            }
            this.INotificationSideChannel_Parcel.removeCallbacksAndMessages(null);
            this.INotificationSideChannel_Parcel.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.audio.DefaultAudioSink$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultAudioSink.FlutterError(this.FlutterError);
                }
            }, 100L);
        }
        return jIsEnabledMessageCompanion + jColorUtils;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean WakelockPlusApiCompanion() {
        return this.ICustomTabsCallback != null && !(Util.ToggleMessage >= 29 && this.ICustomTabsCallback.isOffloadedPlayback() && this.ICustomTabsServiceStubProxy) && this.ICustomTabsCallbackDefault.IsEnabledMessageCompanion(ICustomTabsCallbackDefault());
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final boolean ToggleMessageCompanion() {
        return this.ICustomTabsCallback == null || (this.IEngagementSignalsCallback && !WakelockPlusApiCompanion());
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void Messages_gKt() {
        this.ITrustedWebActivityServiceStub = false;
        if (this.ICustomTabsCallback != null) {
            AudioTrackPositionTracker audioTrackPositionTracker = this.ICustomTabsCallbackDefault;
            audioTrackPositionTracker.ColorUtilsCompanion();
            if (audioTrackPositionTracker.ICustomTabsServiceDefault == C.TIME_UNSET) {
                AudioTimestampPoller audioTimestampPoller = (AudioTimestampPoller) Assertions.FlutterError(audioTrackPositionTracker.IsEnabledMessageCompanion);
                if (audioTimestampPoller.ColorUtils != null) {
                    audioTimestampPoller.IsEnabledMessageCompanion(0);
                }
            } else {
                audioTrackPositionTracker.ICustomTabsService = audioTrackPositionTracker.FlutterError();
                AudioTrack audioTrack = this.ICustomTabsCallback;
                if (Util.ToggleMessage < 29 || !audioTrack.isOffloadedPlayback()) {
                    return;
                }
            }
            this.ICustomTabsCallback.pause();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void WakelockPlusApi() {
        this.ITrustedWebActivityServiceStub = true;
        if (this.ICustomTabsCallback != null) {
            this.ICustomTabsCallbackDefault.IsEnabledMessage();
            this.ICustomTabsCallback.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ToggleMessage() throws AudioSink.WriteException {
        if (this.IEngagementSignalsCallback || this.ICustomTabsCallback == null || !ArtificialStackFrames()) {
            return;
        }
        _BOUNDARY();
        this.IEngagementSignalsCallback = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void ColorUtilsCompanion(Clock clock) {
        this.ICustomTabsCallbackDefault.ToggleMessage = clock;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(int i, int i2) {
        Configuration configuration;
        AudioTrack audioTrack = this.ICustomTabsCallback;
        if (audioTrack == null || Util.ToggleMessage < 29 || !audioTrack.isOffloadedPlayback() || (configuration = this.ICustomTabsCallback_Parcel) == null || !configuration.IsEnabledMessage) {
            return;
        }
        this.ICustomTabsCallback.setOffloadDelayPadding(i, i2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessageCompanion(PlayerId playerId) {
        this.INotificationSideChannelDefault = playerId;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final /* synthetic */ void FlutterError(long j) {
        AudioSink.CC.FlutterError();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void IsEnabledMessage(AudioSink.Listener listener) {
        this.ColorUtils = listener;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final void FlutterError() {
        this.IconCompatParcelizer = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public final PlaybackParameters ColorUtilsCompanion() {
        return this.ITrustedWebActivityCallbackStub;
    }
}
