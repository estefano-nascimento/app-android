package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.Effect;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.video.CompositingVideoSinkProvider;
import androidx.media3.exoplayer.video.VideoFrameReleaseControl;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.VideoSink;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import com.google.android.gms.common.Scopes;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.firebase.messaging.Constants;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import io.flutter.plugin.platform.PlatformPlugin;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer implements VideoFrameReleaseControl.FrameTimingEvaluator {
    private static final int[] ColorUtils = {1920, 1600, 1440, PlatformPlugin.DEFAULT_SYSTEM_UI, 960, 854, 640, 540, 480};
    private static boolean IsEnabledMessage;
    private static boolean WakelockPlusApi;
    private VideoSize ArtificialStackFrames;
    private int CoroutineDebuggingKt;
    OnFrameRenderedListenerV23 FlutterError;
    private VideoFrameMetadataListener ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private final boolean ICustomTabsCallbackStub;
    private boolean ICustomTabsCallbackStubProxy;
    private long ICustomTabsCallback_Parcel;
    private final int ICustomTabsService;
    private Size ICustomTabsServiceDefault;
    private PlaceholderSurface ICustomTabsServiceStub;
    private VideoSize ICustomTabsServiceStubProxy;
    private long ICustomTabsService_Parcel;
    private int IEngagementSignalsCallback;
    private int IEngagementSignalsCallbackDefault;
    private final VideoFrameReleaseControl IEngagementSignalsCallbackStub;
    private List<Effect> IEngagementSignalsCallbackStubProxy;
    private boolean IEngagementSignalsCallback_Parcel;
    private int IPostMessageService;
    private int IPostMessageServiceDefault;
    private VideoSink IPostMessageServiceStubProxy;
    private final VideoSinkProvider IPostMessageService_Parcel;
    private final VideoFrameReleaseControl.FrameReleaseInfo ITrustedWebActivityCallback;
    private CodecMaxValues Messages_gKt;
    private int ToggleMessage;
    private boolean ToggleMessageCompanion;
    private Surface WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Context WakelockPlusApiCompanioncodec2;
    private final VideoRendererEventListener.EventDispatcher _BOUNDARY;
    private long _CREATION;

    @Override // androidx.media3.exoplayer.video.VideoFrameReleaseControl.FrameTimingEvaluator
    public final boolean IsEnabledMessageCompanion(long j, long j2) {
        return j < -30000 && j2 > 100000;
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameReleaseControl.FrameTimingEvaluator
    public final boolean IsEnabledMessageCompanion(long j, boolean z) {
        return j < -30000 && !z;
    }

    static /* synthetic */ void IsEnabledMessage(MediaCodecVideoRenderer mediaCodecVideoRenderer) {
        VideoRendererEventListener.EventDispatcher eventDispatcher = mediaCodecVideoRenderer._BOUNDARY;
        Surface surface = mediaCodecVideoRenderer.WakelockPlusApiCodec;
        if (eventDispatcher.FlutterError != null) {
            eventDispatcher.FlutterError.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1(eventDispatcher, surface, SystemClock.elapsedRealtime()));
        }
        mediaCodecVideoRenderer.ICustomTabsCallbackStubProxy = true;
    }

    static /* synthetic */ ExoPlaybackException IsEnabledMessageCompanion(MediaCodecVideoRenderer mediaCodecVideoRenderer, Throwable th, Format format) {
        return mediaCodecVideoRenderer.IsEnabledMessage(th, format, 7001);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, Handler handler, VideoRendererEventListener videoRendererEventListener) {
        this(context, factory, mediaCodecSelector, j, z, handler, videoRendererEventListener, 50);
    }

    private MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, Handler handler, VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, factory, mediaCodecSelector, j, z, handler, videoRendererEventListener, 50, 30.0f);
    }

    private MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, Handler handler, VideoRendererEventListener videoRendererEventListener, int i, float f) {
        super(2, factory, mediaCodecSelector, z, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.WakelockPlusApiCompanioncodec2 = applicationContext;
        this.ICustomTabsService = i;
        this.IPostMessageService_Parcel = null;
        this._BOUNDARY = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.ICustomTabsCallbackStub = true;
        this.IEngagementSignalsCallbackStub = new VideoFrameReleaseControl(applicationContext, this, j);
        this.ITrustedWebActivityCallback = new VideoFrameReleaseControl.FrameReleaseInfo();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = "NVIDIA".equals(Util.FlutterError);
        this.ICustomTabsServiceDefault = Size.IsEnabledMessageCompanion;
        this.IEngagementSignalsCallbackDefault = 1;
        this.ArtificialStackFrames = VideoSize.FlutterError;
        this.IPostMessageService = 0;
        this.ICustomTabsServiceStubProxy = null;
        this.IEngagementSignalsCallback = -1000;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final int IsEnabledMessage(MediaCodecSelector mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        int i = 0;
        if (!MimeTypes.WakelockPlusApiCompanion(format.MediaBrowserCompatApi21Impl)) {
            return RendererCapabilities.CC.ColorUtilsCompanion(0);
        }
        boolean z2 = format.ITrustedWebActivityService != null;
        List<MediaCodecInfo> listColorUtilsCompanion = ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, mediaCodecSelector, format, z2, false);
        if (z2 && listColorUtilsCompanion.isEmpty()) {
            listColorUtilsCompanion = ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, mediaCodecSelector, format, false, false);
        }
        if (listColorUtilsCompanion.isEmpty()) {
            return RendererCapabilities.CC.ColorUtilsCompanion(1);
        }
        if (format.ITrustedWebActivityCallback != 0 && format.ITrustedWebActivityCallback != 2) {
            return RendererCapabilities.CC.ColorUtilsCompanion(2);
        }
        MediaCodecInfo mediaCodecInfo = listColorUtilsCompanion.get(0);
        boolean zIsEnabledMessage = mediaCodecInfo.IsEnabledMessage(format);
        if (zIsEnabledMessage) {
            z = true;
        } else {
            for (int i2 = 1; i2 < listColorUtilsCompanion.size(); i2++) {
                MediaCodecInfo mediaCodecInfo2 = listColorUtilsCompanion.get(i2);
                if (mediaCodecInfo2.IsEnabledMessage(format)) {
                    z = false;
                    zIsEnabledMessage = true;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
            z = true;
        }
        int i3 = zIsEnabledMessage ? 4 : 3;
        int i4 = mediaCodecInfo.FlutterError(format) ? 16 : 8;
        int i5 = mediaCodecInfo.ColorUtilsCompanion ? 64 : 0;
        int i6 = z ? 128 : 0;
        if (Util.ToggleMessage >= 26 && com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_DOLBY_VISION.equals(format.MediaBrowserCompatApi21Impl) && !Api26.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2)) {
            i6 = 256;
        }
        if (zIsEnabledMessage) {
            List<MediaCodecInfo> listColorUtilsCompanion2 = ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, mediaCodecSelector, format, z2, true);
            if (!listColorUtilsCompanion2.isEmpty()) {
                MediaCodecInfo mediaCodecInfo3 = MediaCodecUtil.ColorUtils(listColorUtilsCompanion2, format).get(0);
                if (mediaCodecInfo3.IsEnabledMessage(format) && mediaCodecInfo3.FlutterError(format)) {
                    i = 32;
                }
            }
        }
        return RendererCapabilities.CC.ColorUtilsCompanion(i3, i4, i, i5, i6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final List<MediaCodecInfo> FlutterError(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.ColorUtils(ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, mediaCodecSelector, format, z, this.IEngagementSignalsCallback_Parcel), format);
    }

    private static List<MediaCodecInfo> ColorUtilsCompanion(Context context, MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) throws MediaCodecUtil.DecoderQueryException {
        if (format.MediaBrowserCompatApi21Impl == null) {
            return ImmutableList.of();
        }
        if (Util.ToggleMessage >= 26 && com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_DOLBY_VISION.equals(format.MediaBrowserCompatApi21Impl) && !Api26.IsEnabledMessage(context)) {
            List<MediaCodecInfo> listIsEnabledMessage = MediaCodecUtil.IsEnabledMessage(mediaCodecSelector, format, z, z2);
            if (!listIsEnabledMessage.isEmpty()) {
                return listIsEnabledMessage;
            }
        }
        return MediaCodecUtil.ColorUtilsCompanion(mediaCodecSelector, format, z, z2);
    }

    static final class Api26 {
        private Api26() {
        }

        public static boolean IsEnabledMessage(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void FlutterError(boolean z, boolean z2) throws ExoPlaybackException {
        super.FlutterError(z, z2);
        boolean z3 = ToggleMessageCompanion().IsEnabledMessageCompanion;
        Assertions.FlutterError((z3 && this.IPostMessageService == 0) ? false : true);
        if (this.IEngagementSignalsCallback_Parcel != z3) {
            this.IEngagementSignalsCallback_Parcel = z3;
            ITrustedWebActivityServiceStubProxy();
        }
        final VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
        final DecoderCounters decoderCounters = this.IsEnabledMessageCompanion;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.IsEnabledMessageCompanion)).IsEnabledMessage(decoderCounters);
                }
            });
        }
        if (!this.ICustomTabsCallbackDefault) {
            if ((this.IEngagementSignalsCallbackStubProxy != null || !this.ICustomTabsCallbackStub) && this.IPostMessageServiceStubProxy == null) {
                VideoSinkProvider videoSinkProvider = this.IPostMessageService_Parcel;
                if (videoSinkProvider == null) {
                    CompositingVideoSinkProvider.Builder builder = new CompositingVideoSinkProvider.Builder(this.WakelockPlusApiCompanioncodec2, this.IEngagementSignalsCallbackStub);
                    builder.FlutterError = IsEnabledMessageCompanion();
                    Assertions.FlutterError(!builder.IsEnabledMessageCompanion);
                    if (builder.IsEnabledMessage == null) {
                        if (builder.ColorUtils == null) {
                            builder.ColorUtils = new CompositingVideoSinkProvider.ReflectiveDefaultVideoFrameProcessorFactory((byte) 0);
                        }
                        builder.IsEnabledMessage = new CompositingVideoSinkProvider.ReflectivePreviewingSingleInputVideoGraphFactory(builder.ColorUtils);
                    }
                    CompositingVideoSinkProvider compositingVideoSinkProvider = new CompositingVideoSinkProvider(builder, (byte) 0);
                    builder.IsEnabledMessageCompanion = true;
                    videoSinkProvider = compositingVideoSinkProvider;
                }
                this.IPostMessageServiceStubProxy = videoSinkProvider.IsEnabledMessageCompanion();
            }
            this.ICustomTabsCallbackDefault = true;
        }
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.IsEnabledMessageCompanion(new VideoSink.Listener() { // from class: androidx.media3.exoplayer.video.MediaCodecVideoRenderer.1
                @Override // androidx.media3.exoplayer.video.VideoSink.Listener
                public final void IsEnabledMessageCompanion() {
                    Assertions.IsEnabledMessageCompanion(MediaCodecVideoRenderer.this.WakelockPlusApiCodec);
                    MediaCodecVideoRenderer.IsEnabledMessage(MediaCodecVideoRenderer.this);
                }

                @Override // androidx.media3.exoplayer.video.VideoSink.Listener
                public final void ColorUtils() {
                    MediaCodecVideoRenderer.this.FlutterError(0, 1);
                }

                @Override // androidx.media3.exoplayer.video.VideoSink.Listener
                public final void IsEnabledMessage(VideoSink.VideoSinkException videoSinkException) {
                    MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
                    mediaCodecVideoRenderer.ColorUtilsCompanion(MediaCodecVideoRenderer.IsEnabledMessageCompanion(mediaCodecVideoRenderer, videoSinkException, videoSinkException.IsEnabledMessageCompanion));
                }
            }, MoreExecutors.directExecutor());
            VideoFrameMetadataListener videoFrameMetadataListener = this.ICustomTabsCallback;
            if (videoFrameMetadataListener != null) {
                this.IPostMessageServiceStubProxy.IsEnabledMessage(videoFrameMetadataListener);
            }
            if (this.WakelockPlusApiCodec != null && !this.ICustomTabsServiceDefault.equals(Size.IsEnabledMessageCompanion)) {
                this.IPostMessageServiceStubProxy.ColorUtils(this.WakelockPlusApiCodec, this.ICustomTabsServiceDefault);
            }
            this.IPostMessageServiceStubProxy.ColorUtilsCompanion(ITrustedWebActivityCallbackStubProxy());
            List<Effect> list = this.IEngagementSignalsCallbackStubProxy;
            if (list != null) {
                this.IPostMessageServiceStubProxy.FlutterError(list);
            }
            this.IPostMessageServiceStubProxy.IsEnabledMessage(z2);
            return;
        }
        this.IEngagementSignalsCallbackStub.ColorUtils = IsEnabledMessageCompanion();
        this.IEngagementSignalsCallbackStub.IsEnabledMessage = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    public final void ColorUtilsCompanion() {
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.IsEnabledMessage();
            return;
        }
        VideoFrameReleaseControl videoFrameReleaseControl = this.IEngagementSignalsCallbackStub;
        if (videoFrameReleaseControl.IsEnabledMessage == 0) {
            videoFrameReleaseControl.IsEnabledMessage = 1;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void ColorUtils(long j, boolean z) throws ExoPlaybackException {
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.ColorUtilsCompanion(true);
            this.IPostMessageServiceStubProxy.FlutterError(ITrustedWebActivityServiceDefault(), 0L);
        }
        super.ColorUtils(j, z);
        if (this.IPostMessageServiceStubProxy == null) {
            this.IEngagementSignalsCallbackStub.ColorUtilsCompanion();
        }
        if (z) {
            this.IEngagementSignalsCallbackStub.ColorUtilsCompanion(false);
        }
        RemoteActionCompatParcelizer();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public final boolean IPostMessageServiceDefault() {
        VideoSink videoSink;
        return super.IPostMessageServiceDefault() && ((videoSink = this.IPostMessageServiceStubProxy) == null || videoSink.ToggleMessageCompanion());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public final boolean IEngagementSignalsCallback_Parcel() {
        PlaceholderSurface placeholderSurface;
        VideoSink videoSink;
        boolean z = super.IEngagementSignalsCallback_Parcel() && ((videoSink = this.IPostMessageServiceStubProxy) == null || videoSink.Messages_gKt());
        if (z && (((placeholderSurface = this.ICustomTabsServiceStub) != null && this.WakelockPlusApiCodec == placeholderSurface) || ITrustedWebActivityCallback() == null || this.IEngagementSignalsCallback_Parcel)) {
            return true;
        }
        return this.IEngagementSignalsCallbackStub.IsEnabledMessageCompanion(z);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsServiceDefault() {
        super.ICustomTabsServiceDefault();
        this.CoroutineDebuggingKt = 0;
        this._CREATION = IsEnabledMessageCompanion().FlutterError();
        this.ICustomTabsService_Parcel = 0L;
        this.IPostMessageServiceDefault = 0;
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.WakelockPlusApiCompanioncodec2();
            return;
        }
        VideoFrameReleaseControl videoFrameReleaseControl = this.IEngagementSignalsCallbackStub;
        videoFrameReleaseControl.ToggleMessage = true;
        videoFrameReleaseControl.IsEnabledMessageCompanion = Util.ColorUtilsCompanion(videoFrameReleaseControl.ColorUtils.FlutterError());
        videoFrameReleaseControl.ColorUtilsCompanion.FlutterError();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsCallbackStubProxy() {
        INotificationSideChannel_Parcel();
        final int i = this.IPostMessageServiceDefault;
        if (i != 0) {
            final VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
            final long j = this.ICustomTabsService_Parcel;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                        ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.IsEnabledMessageCompanion)).IsEnabledMessage(j, i);
                    }
                });
            }
            this.ICustomTabsService_Parcel = 0L;
            this.IPostMessageServiceDefault = 0;
        }
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.WakelockPlusApiCompanionExternalSyntheticLambda1();
        } else {
            VideoFrameReleaseControl videoFrameReleaseControl = this.IEngagementSignalsCallbackStub;
            videoFrameReleaseControl.ToggleMessage = false;
            videoFrameReleaseControl.FlutterError = C.TIME_UNSET;
            videoFrameReleaseControl.ColorUtilsCompanion.IsEnabledMessage();
        }
        super.ICustomTabsCallbackStubProxy();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void CoroutineDebuggingKt() {
        this.ICustomTabsServiceStubProxy = null;
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.WakelockPlusApi();
        } else {
            VideoFrameReleaseControl videoFrameReleaseControl = this.IEngagementSignalsCallbackStub;
            videoFrameReleaseControl.IsEnabledMessage = Math.min(videoFrameReleaseControl.IsEnabledMessage, 0);
        }
        RemoteActionCompatParcelizer();
        this.ICustomTabsCallbackStubProxy = false;
        this.FlutterError = null;
        try {
            super.CoroutineDebuggingKt();
            final VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
            final DecoderCounters decoderCounters = this.IsEnabledMessageCompanion;
            synchronized (decoderCounters) {
            }
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                        DecoderCounters decoderCounters2 = decoderCounters;
                        synchronized (decoderCounters2) {
                        }
                        ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.IsEnabledMessageCompanion)).a_(decoderCounters2);
                    }
                });
            }
            VideoRendererEventListener.EventDispatcher eventDispatcher2 = this._BOUNDARY;
            VideoSize videoSize = VideoSize.FlutterError;
            Handler handler2 = eventDispatcher2.FlutterError;
            if (handler2 != null) {
                handler2.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(eventDispatcher2, videoSize));
            }
        } catch (Throwable th) {
            final VideoRendererEventListener.EventDispatcher eventDispatcher3 = this._BOUNDARY;
            final DecoderCounters decoderCounters2 = this.IsEnabledMessageCompanion;
            synchronized (decoderCounters2) {
                Handler handler3 = eventDispatcher3.FlutterError;
                if (handler3 != null) {
                    handler3.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoRendererEventListener.EventDispatcher eventDispatcher22 = eventDispatcher3;
                            DecoderCounters decoderCounters22 = decoderCounters2;
                            synchronized (decoderCounters22) {
                            }
                            ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher22.IsEnabledMessageCompanion)).a_(decoderCounters22);
                        }
                    });
                }
                VideoRendererEventListener.EventDispatcher eventDispatcher4 = this._BOUNDARY;
                VideoSize videoSize2 = VideoSize.FlutterError;
                Handler handler4 = eventDispatcher4.FlutterError;
                if (handler4 != null) {
                    handler4.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(eventDispatcher4, videoSize2));
                }
                throw th;
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsCallbackStub() {
        try {
            super.ICustomTabsCallbackStub();
        } finally {
            this.ICustomTabsCallbackDefault = false;
            if (this.ICustomTabsServiceStub != null) {
                AudioAttributesImplApi26Parcelizer();
            }
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void ICustomTabsService() {
        super.ICustomTabsService();
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink == null || !this.ICustomTabsCallbackStub) {
            return;
        }
        videoSink.WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.media3.exoplayer.mediacodec.MediaCodecAdapter] */
    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.media3.exoplayer.video.VideoFrameReleaseHelper] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [androidx.media3.exoplayer.video.PlaceholderSurface] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void FlutterError(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            ?? IsEnabledMessageCompanion = obj instanceof Surface ? (Surface) obj : 0;
            if (IsEnabledMessageCompanion == 0) {
                PlaceholderSurface placeholderSurface = this.ICustomTabsServiceStub;
                if (placeholderSurface == null) {
                    MediaCodecInfo mediaCodecInfoIPostMessageService_Parcel = IPostMessageService_Parcel();
                    if (mediaCodecInfoIPostMessageService_Parcel != null && IsEnabledMessageCompanion(mediaCodecInfoIPostMessageService_Parcel)) {
                        IsEnabledMessageCompanion = PlaceholderSurface.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, mediaCodecInfoIPostMessageService_Parcel.WakelockPlusApiCompanion);
                        this.ICustomTabsServiceStub = IsEnabledMessageCompanion;
                    }
                } else {
                    IsEnabledMessageCompanion = placeholderSurface;
                }
            }
            if (this.WakelockPlusApiCodec == IsEnabledMessageCompanion) {
                if (IsEnabledMessageCompanion == 0 || IsEnabledMessageCompanion == this.ICustomTabsServiceStub) {
                    return;
                }
                INotificationSideChannelStub();
                Surface surface = this.WakelockPlusApiCodec;
                if (surface == null || !this.ICustomTabsCallbackStubProxy) {
                    return;
                }
                VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
                if (eventDispatcher.FlutterError != null) {
                    eventDispatcher.FlutterError.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1(eventDispatcher, surface, SystemClock.elapsedRealtime()));
                    return;
                }
                return;
            }
            this.WakelockPlusApiCodec = IsEnabledMessageCompanion;
            if (this.IPostMessageServiceStubProxy == null) {
                VideoFrameReleaseControl videoFrameReleaseControl = this.IEngagementSignalsCallbackStub;
                videoFrameReleaseControl.ColorUtilsCompanion.FlutterError(IsEnabledMessageCompanion);
                videoFrameReleaseControl.IsEnabledMessage = Math.min(videoFrameReleaseControl.IsEnabledMessage, 1);
            }
            this.ICustomTabsCallbackStubProxy = false;
            int iWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
            ?? ITrustedWebActivityCallback = ITrustedWebActivityCallback();
            if (ITrustedWebActivityCallback != 0 && this.IPostMessageServiceStubProxy == null) {
                if (Util.ToggleMessage < 23 || IsEnabledMessageCompanion == 0 || this.ToggleMessageCompanion) {
                    ITrustedWebActivityServiceStubProxy();
                    INotificationSideChannelDefault();
                } else {
                    ITrustedWebActivityCallback.ColorUtilsCompanion(IsEnabledMessageCompanion);
                }
            }
            if (IsEnabledMessageCompanion == 0 || IsEnabledMessageCompanion == this.ICustomTabsServiceStub) {
                this.ICustomTabsServiceStubProxy = null;
                VideoSink videoSink = this.IPostMessageServiceStubProxy;
                if (videoSink != null) {
                    videoSink.IsEnabledMessageCompanion();
                }
            } else {
                INotificationSideChannelStub();
                if (iWakelockPlusApiCompanionExternalSyntheticLambda1 == 2) {
                    this.IEngagementSignalsCallbackStub.ColorUtilsCompanion(true);
                }
            }
            RemoteActionCompatParcelizer();
            return;
        }
        if (i == 7) {
            VideoFrameMetadataListener videoFrameMetadataListener = (VideoFrameMetadataListener) Assertions.FlutterError(obj);
            this.ICustomTabsCallback = videoFrameMetadataListener;
            VideoSink videoSink2 = this.IPostMessageServiceStubProxy;
            if (videoSink2 != null) {
                videoSink2.IsEnabledMessage(videoFrameMetadataListener);
                return;
            }
            return;
        }
        if (i == 10) {
            int iIntValue = ((Integer) Assertions.FlutterError(obj)).intValue();
            if (this.IPostMessageService != iIntValue) {
                this.IPostMessageService = iIntValue;
                if (this.IEngagementSignalsCallback_Parcel) {
                    ITrustedWebActivityServiceStubProxy();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 16) {
            this.IEngagementSignalsCallback = ((Integer) Assertions.FlutterError(obj)).intValue();
            MediaCodecAdapter mediaCodecAdapterITrustedWebActivityCallback = ITrustedWebActivityCallback();
            if (mediaCodecAdapterITrustedWebActivityCallback == null || Util.ToggleMessage < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.IEngagementSignalsCallback));
            mediaCodecAdapterITrustedWebActivityCallback.ColorUtils(bundle);
            return;
        }
        if (i == 4) {
            this.IEngagementSignalsCallbackDefault = ((Integer) Assertions.FlutterError(obj)).intValue();
            MediaCodecAdapter mediaCodecAdapterITrustedWebActivityCallback2 = ITrustedWebActivityCallback();
            if (mediaCodecAdapterITrustedWebActivityCallback2 != null) {
                mediaCodecAdapterITrustedWebActivityCallback2.FlutterError(this.IEngagementSignalsCallbackDefault);
                return;
            }
            return;
        }
        if (i == 5) {
            VideoFrameReleaseControl videoFrameReleaseControl2 = this.IEngagementSignalsCallbackStub;
            int iIntValue2 = ((Integer) Assertions.FlutterError(obj)).intValue();
            VideoFrameReleaseHelper videoFrameReleaseHelper = videoFrameReleaseControl2.ColorUtilsCompanion;
            if (videoFrameReleaseHelper.IsEnabledMessage != iIntValue2) {
                videoFrameReleaseHelper.IsEnabledMessage = iIntValue2;
                videoFrameReleaseHelper.IsEnabledMessageCompanion(true);
                return;
            }
            return;
        }
        if (i == 13) {
            List<Effect> list = (List) Assertions.FlutterError(obj);
            this.IEngagementSignalsCallbackStubProxy = list;
            VideoSink videoSink3 = this.IPostMessageServiceStubProxy;
            if (videoSink3 != null) {
                videoSink3.FlutterError(list);
                return;
            }
            return;
        }
        if (i == 14) {
            Size size = (Size) Assertions.FlutterError(obj);
            if (size.IsEnabledMessage == 0 || size.ColorUtils == 0) {
                return;
            }
            this.ICustomTabsServiceDefault = size;
            VideoSink videoSink4 = this.IPostMessageServiceStubProxy;
            if (videoSink4 != null) {
                videoSink4.ColorUtils((Surface) Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCodec), size);
                return;
            }
            return;
        }
        super.FlutterError(i, obj);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean ColorUtilsCompanion(MediaCodecInfo mediaCodecInfo) {
        return this.WakelockPlusApiCodec != null || IsEnabledMessageCompanion(mediaCodecInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean ITrustedWebActivityCallbackDefault() {
        return this.IEngagementSignalsCallback_Parcel && Util.ToggleMessage < 23;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final MediaCodecAdapter.Configuration ColorUtils(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f) {
        CodecMaxValues codecMaxValues;
        boolean z;
        Pair<Integer, Integer> pairColorUtils;
        int iColorUtils;
        PlaceholderSurface placeholderSurface = this.ICustomTabsServiceStub;
        if (placeholderSurface != null && placeholderSurface.secure != mediaCodecInfo.WakelockPlusApiCompanion) {
            AudioAttributesImplApi26Parcelizer();
        }
        String str = mediaCodecInfo.IsEnabledMessageCompanion;
        Format[] formatArrWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        int iMax = format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
        int iMax2 = format.INotificationSideChannel;
        int iColorUtilsCompanion = ColorUtilsCompanion(mediaCodecInfo, format);
        if (formatArrWakelockPlusApiCompanionExternalSyntheticLambda0.length == 1) {
            if (iColorUtilsCompanion != -1 && (iColorUtils = ColorUtils(mediaCodecInfo, format)) != -1) {
                iColorUtilsCompanion = Math.min((int) (iColorUtilsCompanion * 1.5f), iColorUtils);
            }
            codecMaxValues = new CodecMaxValues(iMax, iMax2, iColorUtilsCompanion);
        } else {
            int length = formatArrWakelockPlusApiCompanionExternalSyntheticLambda0.length;
            boolean z2 = false;
            for (int i = 0; i < length; i++) {
                Format format2 = formatArrWakelockPlusApiCompanionExternalSyntheticLambda0[i];
                if (format.ITrustedWebActivityCallbackDefault != null && format2.ITrustedWebActivityCallbackDefault == null) {
                    Format.Builder builder = new Format.Builder(format2, (byte) 0);
                    builder.ColorUtils = format.ITrustedWebActivityCallbackDefault;
                    format2 = new Format(builder, (byte) 0);
                }
                if (mediaCodecInfo.IsEnabledMessage(format, format2).ColorUtils != 0) {
                    z2 |= format2.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal == -1 || format2.INotificationSideChannel == -1;
                    iMax = Math.max(iMax, format2.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
                    iMax2 = Math.max(iMax2, format2.INotificationSideChannel);
                    iColorUtilsCompanion = Math.max(iColorUtilsCompanion, ColorUtilsCompanion(mediaCodecInfo, format2));
                }
            }
            if (z2) {
                StringBuilder sb = new StringBuilder("Resolutions unknown. Codec max resolution: ");
                sb.append(iMax);
                sb.append("x");
                sb.append(iMax2);
                Log.ColorUtils("MediaCodecVideoRenderer", sb.toString());
                Point pointIsEnabledMessage = IsEnabledMessage(mediaCodecInfo, format);
                if (pointIsEnabledMessage != null) {
                    iMax = Math.max(iMax, pointIsEnabledMessage.x);
                    iMax2 = Math.max(iMax2, pointIsEnabledMessage.y);
                    Format.Builder builder2 = new Format.Builder(format, (byte) 0);
                    builder2.IPostMessageServiceStub = iMax;
                    builder2.WakelockPlusApiCompanionExternalSyntheticLambda1 = iMax2;
                    iColorUtilsCompanion = Math.max(iColorUtilsCompanion, ColorUtils(mediaCodecInfo, new Format(builder2, (byte) 0)));
                    StringBuilder sb2 = new StringBuilder("Codec max resolution adjusted to: ");
                    sb2.append(iMax);
                    sb2.append("x");
                    sb2.append(iMax2);
                    Log.ColorUtils("MediaCodecVideoRenderer", sb2.toString());
                }
            }
            codecMaxValues = new CodecMaxValues(iMax, iMax2, iColorUtilsCompanion);
        }
        this.Messages_gKt = codecMaxValues;
        boolean z3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i2 = this.IEngagementSignalsCallback_Parcel ? this.IPostMessageService : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        mediaFormat.setInteger("height", format.INotificationSideChannel);
        MediaFormatUtil.IsEnabledMessage(mediaFormat, format.INotificationSideChannelDefault);
        MediaFormatUtil.IsEnabledMessageCompanion(mediaFormat, "frame-rate", format.ITrustedWebActivityServiceDefault);
        MediaFormatUtil.FlutterError(mediaFormat, "rotation-degrees", format.AudioAttributesImplApi21Parcelizer);
        MediaFormatUtil.FlutterError(mediaFormat, format.ITrustedWebActivityCallbackDefault);
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_DOLBY_VISION.equals(format.MediaBrowserCompatApi21Impl) && (pairColorUtils = MediaCodecUtil.ColorUtils(format)) != null) {
            MediaFormatUtil.FlutterError(mediaFormat, Scopes.PROFILE, ((Integer) pairColorUtils.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues.ColorUtils);
        mediaFormat.setInteger("max-height", codecMaxValues.ColorUtilsCompanion);
        MediaFormatUtil.FlutterError(mediaFormat, "max-input-size", codecMaxValues.IsEnabledMessageCompanion);
        if (Util.ToggleMessage >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z3) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i2 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i2);
        }
        if (Util.ToggleMessage >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.IEngagementSignalsCallback));
        }
        if (this.WakelockPlusApiCodec == null) {
            if (!IsEnabledMessageCompanion(mediaCodecInfo)) {
                throw new IllegalStateException();
            }
            if (this.ICustomTabsServiceStub == null) {
                this.ICustomTabsServiceStub = PlaceholderSurface.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, mediaCodecInfo.WakelockPlusApiCompanion);
            }
            this.WakelockPlusApiCodec = this.ICustomTabsServiceStub;
        }
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null && !videoSink.WakelockPlusApiCompanion()) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        VideoSink videoSink2 = this.IPostMessageServiceStubProxy;
        return MediaCodecAdapter.Configuration.IsEnabledMessage(mediaCodecInfo, mediaFormat, format, videoSink2 != null ? videoSink2.FlutterError() : this.WakelockPlusApiCodec, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation ColorUtilsCompanion(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationIsEnabledMessage = mediaCodecInfo.IsEnabledMessage(format, format2);
        int i = decoderReuseEvaluationIsEnabledMessage.ColorUtilsCompanion;
        CodecMaxValues codecMaxValues = (CodecMaxValues) Assertions.FlutterError(this.Messages_gKt);
        if (format2.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal > codecMaxValues.ColorUtils || format2.INotificationSideChannel > codecMaxValues.ColorUtilsCompanion) {
            i |= 256;
        }
        if (ColorUtilsCompanion(mediaCodecInfo, format2) > codecMaxValues.IsEnabledMessageCompanion) {
            i |= 64;
        }
        int i2 = i;
        return new DecoderReuseEvaluation(mediaCodecInfo.WakelockPlusApi, format, format2, i2 != 0 ? 0 : decoderReuseEvaluationIsEnabledMessage.ColorUtils, i2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public final void ColorUtilsCompanion(long j, long j2) throws ExoPlaybackException {
        super.ColorUtilsCompanion(j, j2);
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            try {
                videoSink.ColorUtilsCompanion(j, j2);
            } catch (VideoSink.VideoSinkException e) {
                throw IsEnabledMessage(e, e.IsEnabledMessageCompanion, 7001);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void ITrustedWebActivityService_Parcel() {
        super.ITrustedWebActivityService_Parcel();
        this.ToggleMessage = 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    public final void IsEnabledMessage(float f, float f2) throws ExoPlaybackException {
        super.IsEnabledMessage(f, f2);
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.ColorUtilsCompanion(f);
            return;
        }
        VideoFrameReleaseControl videoFrameReleaseControl = this.IEngagementSignalsCallbackStub;
        if (f != videoFrameReleaseControl.Messages_gKt) {
            videoFrameReleaseControl.Messages_gKt = f;
            VideoFrameReleaseHelper videoFrameReleaseHelper = videoFrameReleaseControl.ColorUtilsCompanion;
            videoFrameReleaseHelper.WakelockPlusApiCompanion = f;
            videoFrameReleaseHelper.IsEnabledMessageCompanion = 0L;
            videoFrameReleaseHelper.ColorUtilsCompanion = -1L;
            videoFrameReleaseHelper.ToggleMessage = -1L;
            videoFrameReleaseHelper.IsEnabledMessageCompanion(false);
        }
    }

    private static int ColorUtils(MediaCodecInfo mediaCodecInfo, Format format) {
        int iIntValue;
        int i = format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
        int i2 = format.INotificationSideChannel;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        String str = (String) Assertions.FlutterError(format.MediaBrowserCompatApi21Impl);
        byte b = 2;
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_DOLBY_VISION.equals(str)) {
            Pair<Integer, Integer> pairColorUtils = MediaCodecUtil.ColorUtils(format);
            str = (pairColorUtils == null || !((iIntValue = ((Integer) pairColorUtils.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_H265 : "video/avc";
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1664118616:
                b = !str.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_H263) ? (byte) -1 : (byte) 0;
                break;
            case -1662735862:
                b = !str.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_AV1) ? (byte) -1 : (byte) 1;
                break;
            case -1662541442:
                if (!str.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_H265)) {
                    b = -1;
                }
                break;
            case 1187890754:
                b = !str.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MP4V) ? (byte) -1 : (byte) 3;
                break;
            case 1331836730:
                b = !str.equals("video/avc") ? (byte) -1 : (byte) 4;
                break;
            case 1599127256:
                b = !str.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_VP8) ? (byte) -1 : (byte) 5;
                break;
            case 1599127257:
                b = !str.equals(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_VP9) ? (byte) -1 : (byte) 6;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 3:
            case 5:
                return ((i * i2) * 3) / 4;
            case 2:
                return Math.max(2097152, ((i * i2) * 3) / 4);
            case 4:
                if ("BRAVIA 4K 2015".equals(Util.Messages_gKt) || ("Amazon".equals(Util.FlutterError) && ("KFSOWI".equals(Util.Messages_gKt) || ("AFTS".equals(Util.Messages_gKt) && mediaCodecInfo.WakelockPlusApiCompanion)))) {
                    return -1;
                }
                return ((Util.FlutterError(i, 16) * Util.FlutterError(i2, 16)) * 768) / 4;
            case 6:
                return ((i * i2) * 3) / 8;
            default:
                return -1;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final float ColorUtils(float f, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format : formatArr) {
            float f2 = format.ITrustedWebActivityServiceDefault;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void FlutterError(Format format) throws ExoPlaybackException {
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink == null || videoSink.ToggleMessage()) {
            return;
        }
        try {
            this.IPostMessageServiceStubProxy.FlutterError(format);
        } catch (VideoSink.VideoSinkException e) {
            throw IsEnabledMessage(e, format, AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void ColorUtils(final String str, final long j, final long j2) {
        final VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.IsEnabledMessageCompanion)).IsEnabledMessage(str, j, j2);
                }
            });
        }
        this.ToggleMessageCompanion = FlutterError(str);
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) Assertions.FlutterError(IPostMessageService_Parcel());
        boolean z = false;
        if (Util.ToggleMessage >= 29 && com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_VP9.equals(mediaCodecInfo.FlutterError)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrColorUtils = mediaCodecInfo.ColorUtils();
            int length = codecProfileLevelArrColorUtils.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (codecProfileLevelArrColorUtils[i].profile == 16384) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.WakelockPlusApiCompanion = z;
        RemoteActionCompatParcelizer();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void ColorUtils(final String str) {
        final VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.IsEnabledMessageCompanion)).ColorUtils(str);
                }
            });
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void ColorUtils(final Exception exc) {
        Log.ColorUtilsCompanion("MediaCodecVideoRenderer", "Video codec error", exc);
        final VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.IsEnabledMessageCompanion)).IsEnabledMessageCompanion(exc);
                }
            });
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final DecoderReuseEvaluation IsEnabledMessage(FormatHolder formatHolder) throws ExoPlaybackException {
        final DecoderReuseEvaluation decoderReuseEvaluationIsEnabledMessage = super.IsEnabledMessage(formatHolder);
        final VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
        final Format format = (Format) Assertions.FlutterError(formatHolder.IsEnabledMessageCompanion);
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    VideoRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                    ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.IsEnabledMessageCompanion)).a_(format, decoderReuseEvaluationIsEnabledMessage);
                }
            });
        }
        return decoderReuseEvaluationIsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void IsEnabledMessage(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (!this.IEngagementSignalsCallback_Parcel) {
            this.ToggleMessage++;
        }
        if (Util.ToggleMessage >= 23 || !this.IEngagementSignalsCallback_Parcel) {
            return;
        }
        ToggleMessage(decoderInputBuffer.ToggleMessage);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final int ColorUtils(DecoderInputBuffer decoderInputBuffer) {
        return (Util.ToggleMessage < 34 || !this.IEngagementSignalsCallback_Parcel || decoderInputBuffer.ToggleMessage >= WakelockPlusApiCompanion()) ? 0 : 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(androidx.media3.common.Format r9, android.media.MediaFormat r10) {
        /*
            r8 = this;
            androidx.media3.exoplayer.mediacodec.MediaCodecAdapter r0 = r8.ITrustedWebActivityCallback()
            if (r0 == 0) goto Lb
            int r1 = r8.IEngagementSignalsCallbackDefault
            r0.FlutterError(r1)
        Lb:
            boolean r0 = r8.IEngagementSignalsCallback_Parcel
            r1 = 0
            if (r0 == 0) goto L15
            int r10 = r9.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            int r0 = r9.INotificationSideChannel
            goto L66
        L15:
            androidx.media3.common.util.Assertions.FlutterError(r10)
            java.lang.String r0 = "crop-right"
            boolean r2 = r10.containsKey(r0)
            java.lang.String r3 = "crop-top"
            java.lang.String r4 = "crop-bottom"
            java.lang.String r5 = "crop-left"
            r6 = 1
            if (r2 == 0) goto L3b
            boolean r2 = r10.containsKey(r5)
            if (r2 == 0) goto L3b
            boolean r2 = r10.containsKey(r4)
            if (r2 == 0) goto L3b
            boolean r2 = r10.containsKey(r3)
            if (r2 == 0) goto L3b
            r2 = r6
            goto L3c
        L3b:
            r2 = r1
        L3c:
            if (r2 == 0) goto L49
            int r0 = r10.getInteger(r0)
            int r5 = r10.getInteger(r5)
            int r0 = r0 - r5
            int r0 = r0 + r6
            goto L4f
        L49:
            java.lang.String r0 = "width"
            int r0 = r10.getInteger(r0)
        L4f:
            if (r2 == 0) goto L5d
            int r2 = r10.getInteger(r4)
            int r10 = r10.getInteger(r3)
            int r2 = r2 - r10
            int r2 = r2 + r6
            r10 = r2
            goto L63
        L5d:
            java.lang.String r2 = "height"
            int r10 = r10.getInteger(r2)
        L63:
            r7 = r0
            r0 = r10
            r10 = r7
        L66:
            float r2 = r9.AudioAttributesCompatParcelizer
            int r3 = androidx.media3.common.util.Util.ToggleMessage
            r4 = 21
            if (r3 < r4) goto L83
            int r3 = r9.AudioAttributesImplApi21Parcelizer
            r4 = 90
            if (r3 == r4) goto L7a
            int r3 = r9.AudioAttributesImplApi21Parcelizer
            r4 = 270(0x10e, float:3.78E-43)
            if (r3 != r4) goto L8a
        L7a:
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = r3 / r2
            r3 = r1
            r7 = r0
            r0 = r10
            r10 = r7
            goto L8b
        L83:
            androidx.media3.exoplayer.video.VideoSink r3 = r8.IPostMessageServiceStubProxy
            if (r3 != 0) goto L8a
            int r3 = r9.AudioAttributesImplApi21Parcelizer
            goto L8b
        L8a:
            r3 = r1
        L8b:
            androidx.media3.common.VideoSize r4 = new androidx.media3.common.VideoSize
            r4.<init>(r10, r0, r3, r2)
            r8.ArtificialStackFrames = r4
            androidx.media3.exoplayer.video.VideoSink r4 = r8.IPostMessageServiceStubProxy
            if (r4 == 0) goto Lac
            androidx.media3.common.Format$Builder r5 = new androidx.media3.common.Format$Builder
            r5.<init>(r9, r1)
            r5.IPostMessageServiceStub = r10
            r5.WakelockPlusApiCompanionExternalSyntheticLambda1 = r0
            r5.ICustomTabsServiceStub = r3
            r5.ICustomTabsService = r2
            androidx.media3.common.Format r9 = new androidx.media3.common.Format
            r9.<init>(r5, r1)
            r4.IsEnabledMessageCompanion(r9)
            return
        Lac:
            androidx.media3.exoplayer.video.VideoFrameReleaseControl r10 = r8.IEngagementSignalsCallbackStub
            float r9 = r9.ITrustedWebActivityServiceDefault
            androidx.media3.exoplayer.video.VideoFrameReleaseHelper r10 = r10.ColorUtilsCompanion
            r10.FlutterError = r9
            androidx.media3.exoplayer.video.FixedFrameRateEstimator r9 = r10.ColorUtils
            r9.ColorUtilsCompanion()
            r10.IsEnabledMessageCompanion()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.MediaCodecVideoRenderer.IsEnabledMessageCompanion(androidx.media3.common.Format, android.media.MediaFormat):void");
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void FlutterError(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.WakelockPlusApiCompanion) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.FlutterError(decoderInputBuffer.FlutterError);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        MediaCodecAdapter mediaCodecAdapter = (MediaCodecAdapter) Assertions.FlutterError(ITrustedWebActivityCallback());
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        mediaCodecAdapter.ColorUtils(bundle);
                    }
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final boolean IsEnabledMessage(long j, long j2, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        Assertions.FlutterError(mediaCodecAdapter);
        long jITrustedWebActivityServiceDefault = j3 - ITrustedWebActivityServiceDefault();
        int iIsEnabledMessage = this.IEngagementSignalsCallbackStub.IsEnabledMessage(j3, j, j2, ITrustedWebActivityCallback_Parcel(), z2, this.ITrustedWebActivityCallback);
        if (iIsEnabledMessage == 4) {
            return false;
        }
        if (z && !z2) {
            IsEnabledMessage(mediaCodecAdapter, i);
            return true;
        }
        if (this.WakelockPlusApiCodec == this.ICustomTabsServiceStub && this.IPostMessageServiceStubProxy == null) {
            if (this.ITrustedWebActivityCallback.ColorUtilsCompanion >= HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT) {
                return false;
            }
            IsEnabledMessage(mediaCodecAdapter, i);
            long j4 = this.ITrustedWebActivityCallback.ColorUtilsCompanion;
            DecoderCounters decoderCounters = this.IsEnabledMessageCompanion;
            decoderCounters.WakelockPlusApiCompanionExternalSyntheticLambda0 += j4;
            decoderCounters.ArtificialStackFrames++;
            this.ICustomTabsService_Parcel += j4;
            this.IPostMessageServiceDefault++;
            return true;
        }
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            try {
                videoSink.ColorUtilsCompanion(j, j2);
                long jIsEnabledMessageCompanion = this.IPostMessageServiceStubProxy.IsEnabledMessageCompanion(j3, z2);
                if (jIsEnabledMessageCompanion == C.TIME_UNSET) {
                    return false;
                }
                if (Util.ToggleMessage >= 21) {
                    IsEnabledMessageCompanion(mediaCodecAdapter, i, jIsEnabledMessageCompanion);
                } else {
                    ColorUtilsCompanion(mediaCodecAdapter, i);
                }
                return true;
            } catch (VideoSink.VideoSinkException e) {
                throw IsEnabledMessage(e, e.IsEnabledMessageCompanion, 7001);
            }
        }
        if (iIsEnabledMessage == 0) {
            long jColorUtilsCompanion = IsEnabledMessageCompanion().ColorUtilsCompanion();
            VideoFrameMetadataListener videoFrameMetadataListener = this.ICustomTabsCallback;
            if (videoFrameMetadataListener != null) {
                videoFrameMetadataListener.ColorUtilsCompanion(jITrustedWebActivityServiceDefault, jColorUtilsCompanion, format, ITrustedWebActivityService());
            }
            if (Util.ToggleMessage >= 21) {
                IsEnabledMessageCompanion(mediaCodecAdapter, i, jColorUtilsCompanion);
            } else {
                ColorUtilsCompanion(mediaCodecAdapter, i);
            }
            long j5 = this.ITrustedWebActivityCallback.ColorUtilsCompanion;
            DecoderCounters decoderCounters2 = this.IsEnabledMessageCompanion;
            decoderCounters2.WakelockPlusApiCompanionExternalSyntheticLambda0 += j5;
            decoderCounters2.ArtificialStackFrames++;
            this.ICustomTabsService_Parcel += j5;
            this.IPostMessageServiceDefault++;
            return true;
        }
        if (iIsEnabledMessage == 1) {
            return ColorUtilsCompanion((MediaCodecAdapter) Assertions.IsEnabledMessageCompanion(mediaCodecAdapter), i, jITrustedWebActivityServiceDefault, format);
        }
        if (iIsEnabledMessage == 2) {
            TraceUtil.IsEnabledMessageCompanion("dropVideoBuffer");
            mediaCodecAdapter.ColorUtils(i, false);
            TraceUtil.IsEnabledMessage();
            FlutterError(0, 1);
            long j6 = this.ITrustedWebActivityCallback.ColorUtilsCompanion;
            DecoderCounters decoderCounters3 = this.IsEnabledMessageCompanion;
            decoderCounters3.WakelockPlusApiCompanionExternalSyntheticLambda0 += j6;
            decoderCounters3.ArtificialStackFrames++;
            this.ICustomTabsService_Parcel += j6;
            this.IPostMessageServiceDefault++;
            return true;
        }
        if (iIsEnabledMessage != 3) {
            if (iIsEnabledMessage == 5) {
                return false;
            }
            throw new IllegalStateException(String.valueOf(iIsEnabledMessage));
        }
        IsEnabledMessage(mediaCodecAdapter, i);
        long j7 = this.ITrustedWebActivityCallback.ColorUtilsCompanion;
        DecoderCounters decoderCounters4 = this.IsEnabledMessageCompanion;
        decoderCounters4.WakelockPlusApiCompanionExternalSyntheticLambda0 += j7;
        decoderCounters4.ArtificialStackFrames++;
        this.ICustomTabsService_Parcel += j7;
        this.IPostMessageServiceDefault++;
        return true;
    }

    protected final void ToggleMessage(long j) throws ExoPlaybackException {
        FlutterError(j);
        FlutterError(this.ArtificialStackFrames);
        this.IsEnabledMessageCompanion.ToggleMessage++;
        read();
        super.IsEnabledMessage(j);
        if (this.IEngagementSignalsCallback_Parcel) {
            return;
        }
        this.ToggleMessage--;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void IsEnabledMessage(long j) {
        super.IsEnabledMessage(j);
        if (this.IEngagementSignalsCallback_Parcel) {
            return;
        }
        this.ToggleMessage--;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final void IEngagementSignalsCallbackStubProxy() {
        super.IEngagementSignalsCallbackStubProxy();
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.FlutterError(ITrustedWebActivityServiceDefault(), 0L);
        } else {
            VideoFrameReleaseControl videoFrameReleaseControl = this.IEngagementSignalsCallbackStub;
            videoFrameReleaseControl.IsEnabledMessage = Math.min(videoFrameReleaseControl.IsEnabledMessage, 2);
        }
        RemoteActionCompatParcelizer();
    }

    private void IsEnabledMessage(MediaCodecAdapter mediaCodecAdapter, int i) {
        TraceUtil.IsEnabledMessageCompanion("skipVideoBuffer");
        mediaCodecAdapter.ColorUtils(i, false);
        TraceUtil.IsEnabledMessage();
        this.IsEnabledMessageCompanion.ToggleMessageCompanion++;
    }

    protected final void FlutterError(int i, int i2) {
        this.IsEnabledMessageCompanion.ColorUtils += i;
        int i3 = i + i2;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion += i3;
        this.CoroutineDebuggingKt += i3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 += i3;
        this.IsEnabledMessageCompanion.Messages_gKt = Math.max(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.IsEnabledMessageCompanion.Messages_gKt);
        int i4 = this.ICustomTabsService;
        if (i4 <= 0 || this.CoroutineDebuggingKt < i4) {
            return;
        }
        INotificationSideChannel_Parcel();
    }

    private void ColorUtilsCompanion(MediaCodecAdapter mediaCodecAdapter, int i) {
        TraceUtil.IsEnabledMessageCompanion("releaseOutputBuffer");
        mediaCodecAdapter.ColorUtils(i, true);
        TraceUtil.IsEnabledMessage();
        this.IsEnabledMessageCompanion.ToggleMessage++;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        if (this.IPostMessageServiceStubProxy == null) {
            FlutterError(this.ArtificialStackFrames);
            read();
        }
    }

    private void IsEnabledMessageCompanion(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.IsEnabledMessageCompanion("releaseOutputBuffer");
        mediaCodecAdapter.FlutterError(i, j);
        TraceUtil.IsEnabledMessage();
        this.IsEnabledMessageCompanion.ToggleMessage++;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        if (this.IPostMessageServiceStubProxy == null) {
            FlutterError(this.ArtificialStackFrames);
            read();
        }
    }

    private boolean IsEnabledMessageCompanion(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        return Util.ToggleMessage >= 23 && !this.IEngagementSignalsCallback_Parcel && !FlutterError(mediaCodecInfo.WakelockPlusApi) && (!mediaCodecInfo.WakelockPlusApiCompanion || PlaceholderSurface.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2));
    }

    private void AudioAttributesImplApi26Parcelizer() {
        Surface surface = this.WakelockPlusApiCodec;
        PlaceholderSurface placeholderSurface = this.ICustomTabsServiceStub;
        if (surface == placeholderSurface) {
            this.WakelockPlusApiCodec = null;
        }
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.ICustomTabsServiceStub = null;
        }
    }

    private void RemoteActionCompatParcelizer() {
        MediaCodecAdapter mediaCodecAdapterITrustedWebActivityCallback;
        if (!this.IEngagementSignalsCallback_Parcel || Util.ToggleMessage < 23 || (mediaCodecAdapterITrustedWebActivityCallback = ITrustedWebActivityCallback()) == null) {
            return;
        }
        this.FlutterError = new OnFrameRenderedListenerV23(mediaCodecAdapterITrustedWebActivityCallback);
        if (Util.ToggleMessage >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            mediaCodecAdapterITrustedWebActivityCallback.ColorUtils(bundle);
        }
    }

    private void read() {
        Surface surface;
        if (!this.IEngagementSignalsCallbackStub.FlutterError() || (surface = this.WakelockPlusApiCodec) == null) {
            return;
        }
        VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
        if (eventDispatcher.FlutterError != null) {
            eventDispatcher.FlutterError.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda1(eventDispatcher, surface, SystemClock.elapsedRealtime()));
        }
        this.ICustomTabsCallbackStubProxy = true;
    }

    private void FlutterError(VideoSize videoSize) {
        if (videoSize.equals(VideoSize.FlutterError) || videoSize.equals(this.ICustomTabsServiceStubProxy)) {
            return;
        }
        this.ICustomTabsServiceStubProxy = videoSize;
        VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
        Handler handler = eventDispatcher.FlutterError;
        if (handler != null) {
            handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(eventDispatcher, videoSize));
        }
    }

    private void INotificationSideChannelStub() {
        VideoRendererEventListener.EventDispatcher eventDispatcher;
        Handler handler;
        VideoSize videoSize = this.ICustomTabsServiceStubProxy;
        if (videoSize == null || (handler = (eventDispatcher = this._BOUNDARY).FlutterError) == null) {
            return;
        }
        handler.post(new VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda8(eventDispatcher, videoSize));
    }

    private void INotificationSideChannel_Parcel() {
        if (this.CoroutineDebuggingKt > 0) {
            long jFlutterError = IsEnabledMessageCompanion().FlutterError();
            long j = this._CREATION;
            final VideoRendererEventListener.EventDispatcher eventDispatcher = this._BOUNDARY;
            final int i = this.CoroutineDebuggingKt;
            final long j2 = jFlutterError - j;
            Handler handler = eventDispatcher.FlutterError;
            if (handler != null) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRendererEventListener.EventDispatcher eventDispatcher2 = eventDispatcher;
                        ((VideoRendererEventListener) Util.ColorUtilsCompanion(eventDispatcher2.IsEnabledMessageCompanion)).FlutterError(i, j2);
                    }
                });
            }
            this.CoroutineDebuggingKt = 0;
            this._CREATION = jFlutterError;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    public final MediaCodecDecoderException IsEnabledMessageCompanion(Throwable th, androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.WakelockPlusApiCodec);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x006c, code lost:
    
        if (r0 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006e, code lost:
    
        r13 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0070, code lost:
    
        r13 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0071, code lost:
    
        if (r0 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0073, code lost:
    
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0079, code lost:
    
        return new android.graphics.Point(r13, r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.graphics.Point IsEnabledMessage(androidx.media3.exoplayer.mediacodec.MediaCodecInfo r13, androidx.media3.common.Format r14) {
        /*
            int r0 = r14.INotificationSideChannel
            int r1 = r14.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            r2 = 0
            if (r0 <= r1) goto L9
            r0 = 1
            goto La
        L9:
            r0 = r2
        La:
            if (r0 == 0) goto Lf
            int r1 = r14.INotificationSideChannel
            goto L11
        Lf:
            int r1 = r14.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
        L11:
            if (r0 == 0) goto L16
            int r3 = r14.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal
            goto L18
        L16:
            int r3 = r14.INotificationSideChannel
        L18:
            float r4 = (float) r3
            float r5 = (float) r1
            float r4 = r4 / r5
            int[] r5 = androidx.media3.exoplayer.video.MediaCodecVideoRenderer.ColorUtils
            int r6 = r5.length
        L1e:
            r7 = 0
            if (r2 >= r6) goto L7d
            r8 = r5[r2]
            float r9 = (float) r8
            float r9 = r9 * r4
            int r9 = (int) r9
            if (r8 <= r1) goto L7d
            if (r9 <= r3) goto L7d
            int r10 = androidx.media3.common.util.Util.ToggleMessage
            r11 = 21
            if (r10 < r11) goto L58
            if (r0 == 0) goto L34
            r10 = r9
            goto L35
        L34:
            r10 = r8
        L35:
            if (r0 != 0) goto L38
            r8 = r9
        L38:
            android.media.MediaCodecInfo$CodecCapabilities r9 = r13.ColorUtils
            if (r9 != 0) goto L3d
            goto L48
        L3d:
            android.media.MediaCodecInfo$VideoCapabilities r9 = r9.getVideoCapabilities()
            if (r9 != 0) goto L44
            goto L48
        L44:
            android.graphics.Point r7 = androidx.media3.exoplayer.mediacodec.MediaCodecInfo.ColorUtils(r9, r10, r8)
        L48:
            float r8 = r14.ITrustedWebActivityServiceDefault
            if (r7 == 0) goto L7a
            int r9 = r7.x
            int r10 = r7.y
            double r11 = (double) r8
            boolean r8 = r13.FlutterError(r9, r10, r11)
            if (r8 == 0) goto L7a
            return r7
        L58:
            r10 = 16
            int r8 = androidx.media3.common.util.Util.FlutterError(r8, r10)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L7d
            int r8 = r8 * r10
            int r9 = androidx.media3.common.util.Util.FlutterError(r9, r10)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L7d
            int r9 = r9 * r10
            int r10 = r8 * r9
            int r11 = androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ColorUtils()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L7d
            if (r10 > r11) goto L7a
            if (r0 == 0) goto L70
            r13 = r9
            goto L71
        L70:
            r13 = r8
        L71:
            if (r0 != 0) goto L74
            r8 = r9
        L74:
            android.graphics.Point r14 = new android.graphics.Point     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L7d
            r14.<init>(r13, r8)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L7d
            return r14
        L7a:
            int r2 = r2 + 1
            goto L1e
        L7d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.MediaCodecVideoRenderer.IsEnabledMessage(androidx.media3.exoplayer.mediacodec.MediaCodecInfo, androidx.media3.common.Format):android.graphics.Point");
    }

    private static int ColorUtilsCompanion(androidx.media3.exoplayer.mediacodec.MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.RemoteActionCompatParcelizer != -1) {
            int size = format.INotificationSideChannelDefault.size();
            int length = 0;
            for (int i = 0; i < size; i++) {
                length += format.INotificationSideChannelDefault.get(i).length;
            }
            return format.RemoteActionCompatParcelizer + length;
        }
        return ColorUtils(mediaCodecInfo, format);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0101 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean FlutterError(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 2928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.MediaCodecVideoRenderer.FlutterError(java.lang.String):boolean");
    }

    protected static final class CodecMaxValues {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int IsEnabledMessageCompanion;

        public CodecMaxValues(int i, int i2, int i3) {
            this.ColorUtils = i;
            this.ColorUtilsCompanion = i2;
            this.IsEnabledMessageCompanion = i3;
        }
    }

    final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {
        private final Handler IsEnabledMessageCompanion;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerColorUtils = Util.ColorUtils(this);
            this.IsEnabledMessageCompanion = handlerColorUtils;
            mediaCodecAdapter.FlutterError(this, handlerColorUtils);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.OnFrameRenderedListener
        public final void ColorUtils(MediaCodecAdapter mediaCodecAdapter, long j, long j2) {
            if (Util.ToggleMessage < 30) {
                this.IsEnabledMessageCompanion.sendMessageAtFrontOfQueue(Message.obtain(this.IsEnabledMessageCompanion, 0, (int) (j >> 32), (int) j));
            } else {
                FlutterError(j);
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            FlutterError(Util.IsEnabledMessageCompanion(message.arg1, message.arg2));
            return true;
        }

        private void FlutterError(long j) {
            if (this != MediaCodecVideoRenderer.this.FlutterError || MediaCodecVideoRenderer.this.ITrustedWebActivityCallback() == null) {
                return;
            }
            if (j != Long.MAX_VALUE) {
                try {
                    MediaCodecVideoRenderer.this.ToggleMessage(j);
                    return;
                } catch (ExoPlaybackException e) {
                    MediaCodecVideoRenderer.this.ColorUtilsCompanion(e);
                    return;
                }
            }
            MediaCodecVideoRenderer.this.INotificationSideChannelStubProxy();
        }
    }

    private boolean ColorUtilsCompanion(MediaCodecAdapter mediaCodecAdapter, int i, long j, Format format) {
        long j2 = this.ITrustedWebActivityCallback.FlutterError;
        long j3 = this.ITrustedWebActivityCallback.ColorUtilsCompanion;
        if (Util.ToggleMessage >= 21) {
            if (j2 == this.ICustomTabsCallback_Parcel) {
                IsEnabledMessage(mediaCodecAdapter, i);
            } else {
                VideoFrameMetadataListener videoFrameMetadataListener = this.ICustomTabsCallback;
                if (videoFrameMetadataListener != null) {
                    videoFrameMetadataListener.ColorUtilsCompanion(j, j2, format, ITrustedWebActivityService());
                }
                IsEnabledMessageCompanion(mediaCodecAdapter, i, j2);
            }
            DecoderCounters decoderCounters = this.IsEnabledMessageCompanion;
            decoderCounters.WakelockPlusApiCompanionExternalSyntheticLambda0 += j3;
            decoderCounters.ArtificialStackFrames++;
            this.ICustomTabsService_Parcel += j3;
            this.IPostMessageServiceDefault++;
            this.ICustomTabsCallback_Parcel = j2;
            return true;
        }
        if (j3 >= HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT) {
            return false;
        }
        if (j3 > 11000) {
            try {
                Thread.sleep((j3 - RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        VideoFrameMetadataListener videoFrameMetadataListener2 = this.ICustomTabsCallback;
        if (videoFrameMetadataListener2 != null) {
            videoFrameMetadataListener2.ColorUtilsCompanion(j, j2, format, ITrustedWebActivityService());
        }
        ColorUtilsCompanion(mediaCodecAdapter, i);
        DecoderCounters decoderCounters2 = this.IsEnabledMessageCompanion;
        decoderCounters2.WakelockPlusApiCompanionExternalSyntheticLambda0 += j3;
        decoderCounters2.ArtificialStackFrames++;
        this.ICustomTabsService_Parcel += j3;
        this.IPostMessageServiceDefault++;
        return true;
    }

    @Override // androidx.media3.exoplayer.video.VideoFrameReleaseControl.FrameTimingEvaluator
    public final boolean ColorUtils(long j, long j2, boolean z, boolean z2) throws ExoPlaybackException {
        int iColorUtilsCompanion;
        if (j >= -500000 || z || (iColorUtilsCompanion = ColorUtilsCompanion(j2)) == 0) {
            return false;
        }
        if (z2) {
            this.IsEnabledMessageCompanion.WakelockPlusApi += iColorUtilsCompanion;
            this.IsEnabledMessageCompanion.ToggleMessageCompanion += this.ToggleMessage;
        } else {
            this.IsEnabledMessageCompanion.FlutterError++;
            FlutterError(iColorUtilsCompanion, this.ToggleMessage);
        }
        IPostMessageServiceStub();
        VideoSink videoSink = this.IPostMessageServiceStubProxy;
        if (videoSink != null) {
            videoSink.ColorUtilsCompanion(false);
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public final String IPostMessageService() {
        return "MediaCodecVideoRenderer";
    }
}
