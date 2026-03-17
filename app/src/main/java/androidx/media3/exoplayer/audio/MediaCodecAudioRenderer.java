package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.MediaClock;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.extractor.VorbisUtil;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {
    private Format ArtificialStackFrames;
    boolean ColorUtils;
    private boolean FlutterError;
    private long ICustomTabsCallback;
    private final AudioSink IsEnabledMessage;
    private int Messages_gKt;
    private boolean ToggleMessage;
    private final Context ToggleMessageCompanion;
    private long WakelockPlusApi;
    private Format WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final AudioRendererEventListener.EventDispatcher WakelockPlusApiCompanioncodec2;
    private int _BOUNDARY;

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    public final MediaClock WakelockPlusApi() {
        return this;
    }

    static /* synthetic */ boolean ColorUtils(MediaCodecAudioRenderer mediaCodecAudioRenderer) {
        mediaCodecAudioRenderer.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        return true;
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z, Handler handler, AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1, factory, mediaCodecSelector, z, 44100.0f);
        this.ToggleMessageCompanion = context.getApplicationContext();
        this.IsEnabledMessage = audioSink;
        this._BOUNDARY = -1000;
        this.WakelockPlusApiCompanioncodec2 = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        this.ICustomTabsCallback = C.TIME_UNSET;
        audioSink.IsEnabledMessage(new AudioSinkListener(this, (byte) 0));
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final int IsEnabledMessage(MediaCodecSelector mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException {
        int iColorUtils;
        boolean z;
        if (!MimeTypes.WakelockPlusApi(format.MediaBrowserCompatApi21Impl)) {
            return RendererCapabilities.CC.ColorUtilsCompanion(0);
        }
        int i = Util.ToggleMessage >= 21 ? 32 : 0;
        boolean z2 = true;
        boolean z3 = format.ITrustedWebActivityCallback != 0;
        boolean z4 = format.ITrustedWebActivityCallback == 0 || format.ITrustedWebActivityCallback == 2;
        if (!z4 || (z3 && MediaCodecUtil.FlutterError() == null)) {
            iColorUtils = 0;
        } else {
            iColorUtils = ColorUtils(format);
            if (this.IsEnabledMessage.IsEnabledMessage(format)) {
                return RendererCapabilities.CC.ColorUtilsCompanion(4, 8, i, iColorUtils);
            }
        }
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_RAW.equals(format.MediaBrowserCompatApi21Impl) && !this.IsEnabledMessage.IsEnabledMessage(format)) {
            return RendererCapabilities.CC.ColorUtilsCompanion(1);
        }
        if (!this.IsEnabledMessage.IsEnabledMessage(Util.IsEnabledMessageCompanion(2, format.IPostMessageService, format.AudioAttributesImplBaseParcelizer))) {
            return RendererCapabilities.CC.ColorUtilsCompanion(1);
        }
        List<MediaCodecInfo> listIsEnabledMessage = IsEnabledMessage(mediaCodecSelector, format, false, this.IsEnabledMessage);
        if (listIsEnabledMessage.isEmpty()) {
            return RendererCapabilities.CC.ColorUtilsCompanion(1);
        }
        if (!z4) {
            return RendererCapabilities.CC.ColorUtilsCompanion(2);
        }
        MediaCodecInfo mediaCodecInfo = listIsEnabledMessage.get(0);
        boolean zIsEnabledMessage = mediaCodecInfo.IsEnabledMessage(format);
        if (zIsEnabledMessage) {
            z = true;
            z2 = zIsEnabledMessage;
        } else {
            for (int i2 = 1; i2 < listIsEnabledMessage.size(); i2++) {
                MediaCodecInfo mediaCodecInfo2 = listIsEnabledMessage.get(i2);
                if (mediaCodecInfo2.IsEnabledMessage(format)) {
                    z = false;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
            z = true;
            z2 = zIsEnabledMessage;
        }
        return RendererCapabilities.CC.ColorUtils(z2 ? 4 : 3, (z2 && mediaCodecInfo.FlutterError(format)) ? 16 : 8, i, mediaCodecInfo.ColorUtilsCompanion ? 64 : 0, z ? 128 : 0, iColorUtils);
    }

    private int ColorUtils(Format format) {
        AudioOffloadSupport audioOffloadSupportFlutterError = this.IsEnabledMessage.FlutterError(format);
        if (!audioOffloadSupportFlutterError.IsEnabledMessage) {
            return 0;
        }
        int i = audioOffloadSupportFlutterError.IsEnabledMessageCompanion ? 1536 : 512;
        return audioOffloadSupportFlutterError.FlutterError ? i | 2048 : i;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final List<MediaCodecInfo> FlutterError(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.ColorUtils(IsEnabledMessage(mediaCodecSelector, format, z, this.IsEnabledMessage), format);
    }

    private static List<MediaCodecInfo> IsEnabledMessage(MediaCodecSelector mediaCodecSelector, Format format, boolean z, AudioSink audioSink) throws MediaCodecUtil.DecoderQueryException {
        MediaCodecInfo mediaCodecInfoFlutterError;
        if (format.MediaBrowserCompatApi21Impl == null) {
            return ImmutableList.of();
        }
        if (audioSink.IsEnabledMessage(format) && (mediaCodecInfoFlutterError = MediaCodecUtil.FlutterError()) != null) {
            return ImmutableList.of(mediaCodecInfoFlutterError);
        }
        return MediaCodecUtil.ColorUtilsCompanion(mediaCodecSelector, format, z, false);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean IsEnabledMessageCompanion(Format format) {
        if (ToggleMessageCompanion().FlutterError != 0) {
            int iColorUtils = ColorUtils(format);
            if ((iColorUtils & 512) != 0) {
                if (ToggleMessageCompanion().FlutterError == 2 || (iColorUtils & 1024) != 0) {
                    return true;
                }
                if (format.ITrustedWebActivityCallbackStubProxy == 0 && format.ITrustedWebActivityCallbackStub == 0) {
                    return true;
                }
            }
        }
        return this.IsEnabledMessage.IsEnabledMessage(format);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final MediaCodecAdapter.Configuration ColorUtils(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f) {
        Format[] formatArrWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        int iColorUtilsCompanion = ColorUtilsCompanion(mediaCodecInfo, format);
        if (formatArrWakelockPlusApiCompanionExternalSyntheticLambda0.length != 1) {
            for (Format format2 : formatArrWakelockPlusApiCompanionExternalSyntheticLambda0) {
                if (mediaCodecInfo.IsEnabledMessage(format, format2).ColorUtils != 0) {
                    iColorUtilsCompanion = Math.max(iColorUtilsCompanion, ColorUtilsCompanion(mediaCodecInfo, format2));
                }
            }
        }
        this.Messages_gKt = iColorUtilsCompanion;
        this.WakelockPlusApiCompanion = Util.ToggleMessage < 24 && "OMX.SEC.aac.dec".equals(mediaCodecInfo.WakelockPlusApi) && "samsung".equals(Util.FlutterError) && (Util.IsEnabledMessage.startsWith("zeroflte") || Util.IsEnabledMessage.startsWith("herolte") || Util.IsEnabledMessage.startsWith("heroqlte"));
        String str = mediaCodecInfo.WakelockPlusApi;
        this.ToggleMessage = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str2 = mediaCodecInfo.IsEnabledMessageCompanion;
        int i = this.Messages_gKt;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str2);
        mediaFormat.setInteger("channel-count", format.IPostMessageService);
        mediaFormat.setInteger("sample-rate", format.AudioAttributesImplBaseParcelizer);
        MediaFormatUtil.IsEnabledMessage(mediaFormat, format.INotificationSideChannelDefault);
        MediaFormatUtil.FlutterError(mediaFormat, "max-input-size", i);
        if (Util.ToggleMessage >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && (Util.ToggleMessage != 23 || (!"ZTE B2017G".equals(Util.Messages_gKt) && !"AXON 7 mini".equals(Util.Messages_gKt)))) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (Util.ToggleMessage <= 28 && com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC4.equals(format.MediaBrowserCompatApi21Impl)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (Util.ToggleMessage >= 24 && this.IsEnabledMessage.ColorUtilsCompanion(Util.IsEnabledMessageCompanion(4, format.IPostMessageService, format.AudioAttributesImplBaseParcelizer)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (Util.ToggleMessage >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (Util.ToggleMessage >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this._BOUNDARY));
        }
        this.WakelockPlusApiCodec = (!com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_RAW.equals(mediaCodecInfo.FlutterError) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_RAW.equals(format.MediaBrowserCompatApi21Impl)) ? null : format;
        return MediaCodecAdapter.Configuration.IsEnabledMessageCompanion(mediaCodecInfo, mediaFormat, format, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation ColorUtilsCompanion(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationIsEnabledMessage = mediaCodecInfo.IsEnabledMessage(format, format2);
        int i = decoderReuseEvaluationIsEnabledMessage.ColorUtilsCompanion;
        if (ColorUtilsCompanion(format2)) {
            i |= 32768;
        }
        if (ColorUtilsCompanion(mediaCodecInfo, format2) > this.Messages_gKt) {
            i |= 64;
        }
        int i2 = i;
        return new DecoderReuseEvaluation(mediaCodecInfo.WakelockPlusApi, format, format2, i2 != 0 ? 0 : decoderReuseEvaluationIsEnabledMessage.ColorUtils, i2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final long ColorUtilsCompanion(boolean z, long j, long j2) {
        if (this.ICustomTabsCallback != C.TIME_UNSET) {
            long jColorUtilsCompanion = (long) (((r0 - j) / (this.IsEnabledMessage.ColorUtilsCompanion() != null ? this.IsEnabledMessage.ColorUtilsCompanion().FlutterError : 1.0f)) / 2.0f);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                jColorUtilsCompanion -= Util.ColorUtilsCompanion(IsEnabledMessageCompanion().FlutterError()) - j2;
            }
            return Math.max(RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT, jColorUtilsCompanion);
        }
        return super.ColorUtilsCompanion(z, j, j2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final float ColorUtils(float f, Format[] formatArr) {
        int iMax = -1;
        for (Format format : formatArr) {
            int i = format.AudioAttributesImplBaseParcelizer;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f * iMax;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void ColorUtils(final String str, final long j, final long j2) {
        final AudioRendererEventListener.EventDispatcher eventDispatcher = this.WakelockPlusApiCompanioncodec2;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.ColorUtils)).ColorUtils(str, j, j2);
                }
            });
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void ColorUtils(final String str) {
        final AudioRendererEventListener.EventDispatcher eventDispatcher = this.WakelockPlusApiCompanioncodec2;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.ColorUtils)).FlutterError(str);
                }
            });
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void ColorUtils(final Exception exc) {
        Log.ColorUtilsCompanion("MediaCodecAudioRenderer", "Audio codec error", exc);
        final AudioRendererEventListener.EventDispatcher eventDispatcher = this.WakelockPlusApiCompanioncodec2;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.ColorUtils)).ColorUtilsCompanion(exc);
                }
            });
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation IsEnabledMessage(FormatHolder formatHolder) throws ExoPlaybackException {
        final Format format = (Format) Assertions.FlutterError(formatHolder.IsEnabledMessageCompanion);
        this.ArtificialStackFrames = format;
        final DecoderReuseEvaluation decoderReuseEvaluationIsEnabledMessage = super.IsEnabledMessage(formatHolder);
        final AudioRendererEventListener.EventDispatcher eventDispatcher = this.WakelockPlusApiCompanioncodec2;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.ColorUtils)).FlutterError(format, decoderReuseEvaluationIsEnabledMessage);
                }
            });
        }
        return decoderReuseEvaluationIsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void IsEnabledMessageCompanion(Format format, MediaFormat mediaFormat) throws ExoPlaybackException {
        int iFlutterError;
        Format format2 = this.WakelockPlusApiCodec;
        int[] iArrColorUtilsCompanion = null;
        if (format2 != null) {
            format = format2;
        } else if (ITrustedWebActivityCallback() != null) {
            Assertions.FlutterError(mediaFormat);
            if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_RAW.equals(format.MediaBrowserCompatApi21Impl)) {
                iFlutterError = format.read;
            } else if (Util.ToggleMessage >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                iFlutterError = mediaFormat.getInteger("pcm-encoding");
            } else {
                iFlutterError = mediaFormat.containsKey("v-bits-per-sample") ? Util.FlutterError(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            }
            Format.Builder builder = new Format.Builder();
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_RAW);
            builder.ICustomTabsCallback_Parcel = iFlutterError;
            builder.ArtificialStackFrames = format.ITrustedWebActivityCallbackStubProxy;
            builder.WakelockPlusApiCodec = format.ITrustedWebActivityCallbackStub;
            builder.ICustomTabsCallbackStub = format.INotificationSideChannelStubProxy;
            builder.WakelockPlusApi = format.ITrustedWebActivityCallback_Parcel;
            builder.WakelockPlusApiCompanioncodec2 = format.ITrustedWebActivityServiceStub;
            builder.CoroutineDebuggingKt = format.ITrustedWebActivityService_Parcel;
            builder.ICustomTabsCallbackDefault = ImmutableList.copyOf((Collection) format.ITrustedWebActivityServiceStubProxy);
            builder._BOUNDARY = format.INotificationSideChannel_Parcel;
            builder.IEngagementSignalsCallbackStub = format.MediaBrowserCompatCallbackHandler;
            builder.ICustomTabsService_Parcel = format.write;
            builder.FlutterError = mediaFormat.getInteger("channel-count");
            builder.ICustomTabsServiceStubProxy = mediaFormat.getInteger("sample-rate");
            Format format3 = new Format(builder, (byte) 0);
            if (this.WakelockPlusApiCompanion && format3.IPostMessageService == 6 && format.IPostMessageService < 6) {
                int[] iArr = new int[format.IPostMessageService];
                for (int i = 0; i < format.IPostMessageService; i++) {
                    iArr[i] = i;
                }
                iArrColorUtilsCompanion = iArr;
            } else if (this.ToggleMessage) {
                iArrColorUtilsCompanion = VorbisUtil.ColorUtilsCompanion(format3.IPostMessageService);
            }
            format = format3;
        }
        try {
            if (Util.ToggleMessage >= 29) {
                if (ITrustedWebActivityServiceStub() && ToggleMessageCompanion().FlutterError != 0) {
                    this.IsEnabledMessage.FlutterError(ToggleMessageCompanion().FlutterError);
                } else {
                    this.IsEnabledMessage.FlutterError(0);
                }
            }
            this.IsEnabledMessage.ColorUtils(format, 0, iArrColorUtilsCompanion);
        } catch (AudioSink.ConfigurationException e) {
            throw IsEnabledMessage(e, e.ColorUtils, PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void FlutterError(boolean z, boolean z2) throws ExoPlaybackException {
        super.FlutterError(z, z2);
        final AudioRendererEventListener.EventDispatcher eventDispatcher = this.WakelockPlusApiCompanioncodec2;
        final DecoderCounters decoderCounters = this.IsEnabledMessageCompanion;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.ColorUtils)).ColorUtils(decoderCounters);
                }
            });
        }
        if (ToggleMessageCompanion().IsEnabledMessageCompanion) {
            this.IsEnabledMessage.ColorUtils();
        } else {
            this.IsEnabledMessage.IsEnabledMessage();
        }
        this.IsEnabledMessage.IsEnabledMessageCompanion(Messages_gKt());
        this.IsEnabledMessage.ColorUtilsCompanion(IsEnabledMessageCompanion());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtils(long j, boolean z) throws ExoPlaybackException {
        super.ColorUtils(j, z);
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        this.WakelockPlusApi = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.ColorUtils = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsServiceDefault() {
        super.ICustomTabsServiceDefault();
        this.IsEnabledMessage.WakelockPlusApi();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsCallbackStubProxy() {
        INotificationSideChannelStub();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.IsEnabledMessage.Messages_gKt();
        super.ICustomTabsCallbackStubProxy();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void CoroutineDebuggingKt() {
        this.FlutterError = true;
        this.ArtificialStackFrames = null;
        try {
            this.IsEnabledMessage.IsEnabledMessageCompanion();
            try {
                super.CoroutineDebuggingKt();
                final AudioRendererEventListener.EventDispatcher eventDispatcher = this.WakelockPlusApiCompanioncodec2;
                final DecoderCounters decoderCounters = this.IsEnabledMessageCompanion;
                synchronized (decoderCounters) {
                }
                Handler handler = eventDispatcher.FlutterError;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            AudioRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                            DecoderCounters decoderCounters2 = decoderCounters;
                            synchronized (decoderCounters2) {
                            }
                            ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.ColorUtils)).FlutterError(decoderCounters2);
                        }
                    });
                }
            } catch (Throwable th) {
                final AudioRendererEventListener.EventDispatcher eventDispatcher2 = this.WakelockPlusApiCompanioncodec2;
                final DecoderCounters decoderCounters2 = this.IsEnabledMessageCompanion;
                synchronized (decoderCounters2) {
                    Handler handler2 = eventDispatcher2.FlutterError;
                    if (handler2 != null) {
                        handler2.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5
                            @Override // java.lang.Runnable
                            public final void run() {
                                AudioRendererEventListener.EventDispatcher eventDispatcher22 = eventDispatcher2;
                                DecoderCounters decoderCounters22 = decoderCounters2;
                                synchronized (decoderCounters22) {
                                }
                                ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher22.ColorUtils)).FlutterError(decoderCounters22);
                            }
                        });
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                super.CoroutineDebuggingKt();
                final AudioRendererEventListener.EventDispatcher eventDispatcher3 = this.WakelockPlusApiCompanioncodec2;
                final DecoderCounters decoderCounters3 = this.IsEnabledMessageCompanion;
                synchronized (decoderCounters3) {
                    Handler handler3 = eventDispatcher3.FlutterError;
                    if (handler3 != null) {
                        handler3.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5
                            @Override // java.lang.Runnable
                            public final void run() {
                                AudioRendererEventListener.EventDispatcher eventDispatcher22 = eventDispatcher3;
                                DecoderCounters decoderCounters22 = decoderCounters3;
                                synchronized (decoderCounters22) {
                                }
                                ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher22.ColorUtils)).FlutterError(decoderCounters22);
                            }
                        });
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                final AudioRendererEventListener.EventDispatcher eventDispatcher4 = this.WakelockPlusApiCompanioncodec2;
                final DecoderCounters decoderCounters4 = this.IsEnabledMessageCompanion;
                synchronized (decoderCounters4) {
                    Handler handler4 = eventDispatcher4.FlutterError;
                    if (handler4 != null) {
                        handler4.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5
                            @Override // java.lang.Runnable
                            public final void run() {
                                AudioRendererEventListener.EventDispatcher eventDispatcher22 = eventDispatcher4;
                                DecoderCounters decoderCounters22 = decoderCounters4;
                                synchronized (decoderCounters22) {
                                }
                                ((AudioRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher22.ColorUtils)).FlutterError(decoderCounters22);
                            }
                        });
                    }
                    throw th3;
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsCallbackStub() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        try {
            super.ICustomTabsCallbackStub();
        } finally {
            if (this.FlutterError) {
                this.FlutterError = false;
                this.IsEnabledMessage.WakelockPlusApiCodec();
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsService() {
        this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public final boolean IPostMessageServiceDefault() {
        return super.IPostMessageServiceDefault() && this.IsEnabledMessage.ToggleMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public final boolean IEngagementSignalsCallback_Parcel() {
        return this.IsEnabledMessage.WakelockPlusApiCompanion() || super.IEngagementSignalsCallback_Parcel();
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final long y_() {
        if (WakelockPlusApiCompanionExternalSyntheticLambda1() == 2) {
            INotificationSideChannelStub();
        }
        return this.WakelockPlusApi;
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final void FlutterError(PlaybackParameters playbackParameters) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final PlaybackParameters x_() {
        return this.IsEnabledMessage.ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void IEngagementSignalsCallbackStubProxy() {
        super.IEngagementSignalsCallbackStubProxy();
        this.IsEnabledMessage.FlutterError();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean IsEnabledMessage(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        Assertions.FlutterError(byteBuffer);
        this.ICustomTabsCallback = C.TIME_UNSET;
        if (this.WakelockPlusApiCodec != null && (i2 & 2) != 0) {
            ((MediaCodecAdapter) Assertions.FlutterError(mediaCodecAdapter)).ColorUtils(i, false);
            return true;
        }
        if (z) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.ColorUtils(i, false);
            }
            this.IsEnabledMessageCompanion.ToggleMessageCompanion += i3;
            this.IsEnabledMessage.FlutterError();
            return true;
        }
        try {
            if (!this.IsEnabledMessage.IsEnabledMessageCompanion(byteBuffer, j3, i3)) {
                this.ICustomTabsCallback = j3;
                return false;
            }
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.ColorUtils(i, false);
            }
            this.IsEnabledMessageCompanion.ToggleMessage += i3;
            return true;
        } catch (AudioSink.InitializationException e) {
            throw ColorUtils(e, this.ArtificialStackFrames, e.IsEnabledMessageCompanion, (!ITrustedWebActivityServiceStub() || ToggleMessageCompanion().FlutterError == 0) ? PlaybackException.ERROR_CODE_AUDIO_TRACK_INIT_FAILED : 5004);
        } catch (AudioSink.WriteException e2) {
            throw ColorUtils(e2, format, e2.ColorUtils, (!ITrustedWebActivityServiceStub() || ToggleMessageCompanion().FlutterError == 0) ? PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED : 5003);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void IPostMessageServiceStubProxy() throws ExoPlaybackException {
        try {
            this.IsEnabledMessage.ToggleMessage();
            if (ITrustedWebActivityCallbackStub() != C.TIME_UNSET) {
                this.ICustomTabsCallback = ITrustedWebActivityCallbackStub();
            }
        } catch (AudioSink.WriteException e) {
            throw ColorUtils(e, e.IsEnabledMessage, e.ColorUtils, ITrustedWebActivityServiceStub() ? 5003 : PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void ColorUtils(long j) {
        this.IsEnabledMessage.FlutterError(j);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void FlutterError(int i, Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.IsEnabledMessage.IsEnabledMessage(((Float) Assertions.FlutterError(obj)).floatValue());
            return;
        }
        if (i == 3) {
            this.IsEnabledMessage.IsEnabledMessage((AudioAttributes) Assertions.FlutterError((AudioAttributes) obj));
            return;
        }
        if (i == 6) {
            this.IsEnabledMessage.ColorUtilsCompanion((AuxEffectInfo) Assertions.FlutterError((AuxEffectInfo) obj));
            return;
        }
        if (i == 12) {
            if (Util.ToggleMessage >= 23) {
                Api23.IsEnabledMessageCompanion(this.IsEnabledMessage, obj);
                return;
            }
            return;
        }
        if (i != 16) {
            if (i == 9) {
                this.IsEnabledMessage.IsEnabledMessage(((Boolean) Assertions.FlutterError(obj)).booleanValue());
                return;
            } else if (i == 10) {
                this.IsEnabledMessage.ColorUtilsCompanion(((Integer) Assertions.FlutterError(obj)).intValue());
                return;
            } else {
                super.FlutterError(i, obj);
                return;
            }
        }
        this._BOUNDARY = ((Integer) Assertions.FlutterError(obj)).intValue();
        MediaCodecAdapter mediaCodecAdapterITrustedWebActivityCallback = ITrustedWebActivityCallback();
        if (mediaCodecAdapterITrustedWebActivityCallback == null || Util.ToggleMessage < 35) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("importance", Math.max(0, -this._BOUNDARY));
        mediaCodecAdapterITrustedWebActivityCallback.ColorUtils(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void FlutterError(DecoderInputBuffer decoderInputBuffer) {
        if (Util.ToggleMessage < 29 || decoderInputBuffer.ColorUtilsCompanion == null || !Objects.equals(decoderInputBuffer.ColorUtilsCompanion.MediaBrowserCompatApi21Impl, com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_OPUS) || !ITrustedWebActivityServiceStub()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.FlutterError(decoderInputBuffer.FlutterError);
        int i = ((Format) Assertions.FlutterError(decoderInputBuffer.ColorUtilsCompanion)).ITrustedWebActivityCallbackStubProxy;
        if (byteBuffer.remaining() == 8) {
            this.IsEnabledMessage.IsEnabledMessage(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C.NANOS_PER_SECOND));
        }
    }

    private int ColorUtilsCompanion(MediaCodecInfo mediaCodecInfo, Format format) {
        if (!"OMX.google.raw.decoder".equals(mediaCodecInfo.WakelockPlusApi) || Util.ToggleMessage >= 24 || (Util.ToggleMessage == 23 && Util.ToggleMessage(this.ToggleMessageCompanion))) {
            return format.RemoteActionCompatParcelizer;
        }
        return -1;
    }

    final class AudioSinkListener implements AudioSink.Listener {
        private AudioSinkListener() {
        }

        /* synthetic */ AudioSinkListener(MediaCodecAudioRenderer mediaCodecAudioRenderer, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessageCompanion() {
            MediaCodecAudioRenderer.ColorUtils(MediaCodecAudioRenderer.this);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtils(long j) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = MediaCodecAudioRenderer.this.WakelockPlusApiCompanioncodec2;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda7(eventDispatcher, j));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessage(int i, long j, long j2) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = MediaCodecAudioRenderer.this.WakelockPlusApiCompanioncodec2;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2(eventDispatcher, i, j, j2));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessage(boolean z) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = MediaCodecAudioRenderer.this.WakelockPlusApiCompanioncodec2;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(eventDispatcher, z));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void FlutterError() {
            Renderer.WakeupListener wakeupListenerINotificationSideChannel = MediaCodecAudioRenderer.this.INotificationSideChannel();
            if (wakeupListenerINotificationSideChannel != null) {
                wakeupListenerINotificationSideChannel.IsEnabledMessageCompanion();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessage() {
            Renderer.WakeupListener wakeupListenerINotificationSideChannel = MediaCodecAudioRenderer.this.INotificationSideChannel();
            if (wakeupListenerINotificationSideChannel != null) {
                wakeupListenerINotificationSideChannel.ColorUtils();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtilsCompanion(Exception exc) {
            Log.ColorUtilsCompanion("MediaCodecAudioRenderer", "Audio sink error", exc);
            AudioRendererEventListener.EventDispatcher eventDispatcher = MediaCodecAudioRenderer.this.WakelockPlusApiCompanioncodec2;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda10(eventDispatcher, exc));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtils() {
            MediaCodecAudioRenderer.this.ICustomTabsCallback_Parcel();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void IsEnabledMessageCompanion(AudioSink.AudioTrackConfig audioTrackConfig) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = MediaCodecAudioRenderer.this.WakelockPlusApiCompanioncodec2;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda4(eventDispatcher, audioTrackConfig));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtilsCompanion(AudioSink.AudioTrackConfig audioTrackConfig) {
            AudioRendererEventListener.EventDispatcher eventDispatcher = MediaCodecAudioRenderer.this.WakelockPlusApiCompanioncodec2;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(eventDispatcher, audioTrackConfig));
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.Listener
        public final void ColorUtilsCompanion() {
            MediaCodecAudioRenderer.this.ColorUtils = true;
        }
    }

    static final class Api23 {
        private Api23() {
        }

        public static void IsEnabledMessageCompanion(AudioSink audioSink, Object obj) {
            audioSink.IsEnabledMessageCompanion((AudioDeviceInfo) obj);
        }
    }

    private void INotificationSideChannelStub() {
        long jFlutterError = this.IsEnabledMessage.FlutterError(super.IPostMessageServiceDefault() && this.IsEnabledMessage.ToggleMessageCompanion());
        if (jFlutterError != Long.MIN_VALUE) {
            if (!this.ColorUtils) {
                jFlutterError = Math.max(this.WakelockPlusApi, jFlutterError);
            }
            this.WakelockPlusApi = jFlutterError;
            this.ColorUtils = false;
        }
    }

    @Override // androidx.media3.exoplayer.MediaClock
    public final boolean z_() {
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        return z;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final String IPostMessageService() {
        return "MediaCodecAudioRenderer";
    }
}
