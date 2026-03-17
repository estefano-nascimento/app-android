package androidx.media3.exoplayer.video;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.Effect;
import androidx.media3.common.Format;
import androidx.media3.common.FrameInfo;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PreviewingVideoGraph;
import androidx.media3.common.SurfaceInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.VideoGraph;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.CompositingVideoSinkProvider;
import androidx.media3.exoplayer.video.VideoFrameRenderControl;
import androidx.media3.exoplayer.video.VideoSink;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes6.dex */
public final class CompositingVideoSinkProvider implements VideoSinkProvider, VideoGraph.Listener {
    private static final Executor WakelockPlusApi = new Executor() { // from class: androidx.media3.exoplayer.video.CompositingVideoSinkProvider$$ExternalSyntheticLambda2
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            CompositingVideoSinkProvider.FlutterError();
        }
    };
    private Format ArtificialStackFrames;
    int ColorUtils;
    int ColorUtilsCompanion;
    private final VideoSinkImpl CoroutineDebuggingKt;
    Pair<Surface, Size> FlutterError;
    final VideoFrameRenderControl IsEnabledMessage;
    HandlerWrapper IsEnabledMessageCompanion;
    private long Messages_gKt;
    PreviewingVideoGraph ToggleMessage;
    private final Context ToggleMessageCompanion;
    private final CopyOnWriteArraySet<Listener> WakelockPlusApiCodec;
    private final Clock WakelockPlusApiCompanion;
    private VideoFrameMetadataListener WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final PreviewingVideoGraph.Factory WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final VideoFrameReleaseControl WakelockPlusApiCompanioncodec2;

    public interface Listener {
        void ColorUtils();

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(VideoSize videoSize);
    }

    static /* synthetic */ void FlutterError() {
    }

    /* synthetic */ CompositingVideoSinkProvider(Builder builder, byte b) {
        this(builder);
    }

    static /* synthetic */ boolean ColorUtilsCompanion(CompositingVideoSinkProvider compositingVideoSinkProvider, long j) {
        if (compositingVideoSinkProvider.ColorUtils == 0) {
            long j2 = compositingVideoSinkProvider.IsEnabledMessage.IsEnabledMessageCompanion;
            if (j2 != C.TIME_UNSET && j2 >= j) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ void FlutterError(CompositingVideoSinkProvider compositingVideoSinkProvider, float f) {
        VideoFrameRenderControl videoFrameRenderControl = compositingVideoSinkProvider.IsEnabledMessage;
        Assertions.ColorUtilsCompanion(f > 0.0f);
        VideoFrameReleaseControl videoFrameReleaseControl = videoFrameRenderControl.Messages_gKt;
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

    static /* synthetic */ void IsEnabledMessage(CompositingVideoSinkProvider compositingVideoSinkProvider, long j, long j2, long j3) {
        compositingVideoSinkProvider.Messages_gKt = j;
        compositingVideoSinkProvider.IsEnabledMessage.ToggleMessageCompanion.IsEnabledMessage(j2, Long.valueOf(j3));
    }

    static /* synthetic */ boolean IsEnabledMessage(CompositingVideoSinkProvider compositingVideoSinkProvider) {
        return compositingVideoSinkProvider.ColorUtils == 0 && compositingVideoSinkProvider.IsEnabledMessage.Messages_gKt.IsEnabledMessageCompanion(true);
    }

    public static final class Builder {
        VideoFrameProcessor.Factory ColorUtils;
        private final Context ColorUtilsCompanion;
        Clock FlutterError = Clock.ColorUtilsCompanion;
        PreviewingVideoGraph.Factory IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        private final VideoFrameReleaseControl ToggleMessageCompanion;

        public Builder(Context context, VideoFrameReleaseControl videoFrameReleaseControl) {
            this.ColorUtilsCompanion = context.getApplicationContext();
            this.ToggleMessageCompanion = videoFrameReleaseControl;
        }
    }

    private CompositingVideoSinkProvider(Builder builder) {
        Context context = builder.ColorUtilsCompanion;
        this.ToggleMessageCompanion = context;
        VideoSinkImpl videoSinkImpl = new VideoSinkImpl(context);
        this.CoroutineDebuggingKt = videoSinkImpl;
        Clock clock = builder.FlutterError;
        this.WakelockPlusApiCompanion = clock;
        VideoFrameReleaseControl videoFrameReleaseControl = builder.ToggleMessageCompanion;
        this.WakelockPlusApiCompanioncodec2 = videoFrameReleaseControl;
        videoFrameReleaseControl.ColorUtils = clock;
        this.IsEnabledMessage = new VideoFrameRenderControl(new FrameRendererImpl(this, (byte) 0), videoFrameReleaseControl);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (PreviewingVideoGraph.Factory) Assertions.IsEnabledMessageCompanion(builder.IsEnabledMessage);
        CopyOnWriteArraySet<Listener> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        this.WakelockPlusApiCodec = copyOnWriteArraySet;
        this.ColorUtilsCompanion = 0;
        copyOnWriteArraySet.add(videoSinkImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public VideoFrameProcessor IsEnabledMessage(Format format) throws VideoSink.VideoSinkException {
        Assertions.FlutterError(this.ColorUtilsCompanion == 0);
        ColorInfo colorInfoIsEnabledMessageCompanion = format.ITrustedWebActivityCallbackDefault;
        if (colorInfoIsEnabledMessageCompanion == null || !colorInfoIsEnabledMessageCompanion.IsEnabledMessage()) {
            colorInfoIsEnabledMessageCompanion = ColorInfo.WakelockPlusApi;
        }
        if (colorInfoIsEnabledMessageCompanion.WakelockPlusApiCodec == 7 && Util.ToggleMessage < 34) {
            ColorInfo.Builder builder = new ColorInfo.Builder(colorInfoIsEnabledMessageCompanion, (byte) 0);
            builder.IsEnabledMessage = 6;
            colorInfoIsEnabledMessageCompanion = builder.IsEnabledMessageCompanion();
        }
        ColorInfo colorInfo = colorInfoIsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = this.WakelockPlusApiCompanion.FlutterError((Looper) Assertions.IsEnabledMessageCompanion(Looper.myLooper()), null);
        try {
            PreviewingVideoGraph.Factory factory = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Context context = this.ToggleMessageCompanion;
            DebugViewProvider debugViewProvider = DebugViewProvider.FlutterError;
            final HandlerWrapper handlerWrapper = this.IsEnabledMessageCompanion;
            Objects.requireNonNull(handlerWrapper);
            this.ToggleMessage = factory.IsEnabledMessage(context, colorInfo, debugViewProvider, this, new Executor() { // from class: androidx.media3.exoplayer.video.CompositingVideoSinkProvider$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    handlerWrapper.ColorUtils(runnable);
                }
            }, ImmutableList.of(), 0L);
            Pair<Surface, Size> pair = this.FlutterError;
            if (pair != null) {
                Surface surface = (Surface) pair.first;
                Size size = (Size) this.FlutterError.second;
                IsEnabledMessage(surface, size.IsEnabledMessage, size.ColorUtils);
            }
            PreviewingVideoGraph previewingVideoGraph = this.ToggleMessage;
            this.ColorUtilsCompanion = 1;
            return previewingVideoGraph.IsEnabledMessageCompanion();
        } catch (VideoFrameProcessingException e) {
            throw new VideoSink.VideoSinkException(e, format);
        }
    }

    final void IsEnabledMessage(Surface surface, int i, int i2) {
        if (this.ToggleMessage != null) {
            if (surface != null) {
                new SurfaceInfo(surface, i, i2);
            }
            VideoFrameReleaseControl videoFrameReleaseControl = this.WakelockPlusApiCompanioncodec2;
            videoFrameReleaseControl.ColorUtilsCompanion.FlutterError(surface);
            videoFrameReleaseControl.IsEnabledMessage = Math.min(videoFrameReleaseControl.IsEnabledMessage, 1);
        }
    }

    final class VideoSinkImpl implements VideoSink, Listener {
        private long ArtificialStackFrames;
        private final Context ColorUtilsCompanion;
        private final int ICustomTabsCallback;
        private boolean IsEnabledMessage;
        Format IsEnabledMessageCompanion;
        private long Messages_gKt;
        private int ToggleMessageCompanion;
        private long WakelockPlusApi;
        private boolean WakelockPlusApiCodec;
        private Effect WakelockPlusApiCompanioncodec2;
        private VideoFrameProcessor _CREATION;
        private final ArrayList<Effect> WakelockPlusApiCompanionExternalSyntheticLambda0 = new ArrayList<>();
        private long ColorUtils = C.TIME_UNSET;
        private long WakelockPlusApiCompanion = C.TIME_UNSET;
        private VideoSink.Listener ToggleMessage = VideoSink.Listener.IsEnabledMessageCompanion;
        private Executor WakelockPlusApiCompanionExternalSyntheticLambda1 = CompositingVideoSinkProvider.WakelockPlusApi;

        public VideoSinkImpl(Context context) {
            this.ColorUtilsCompanion = context;
            this.ICustomTabsCallback = Util.FlutterError(context);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void IsEnabledMessage(boolean z) {
            CompositingVideoSinkProvider.this.WakelockPlusApiCompanioncodec2.IsEnabledMessage = z ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void WakelockPlusApi() {
            VideoFrameReleaseControl videoFrameReleaseControl = CompositingVideoSinkProvider.this.WakelockPlusApiCompanioncodec2;
            videoFrameReleaseControl.IsEnabledMessage = Math.min(videoFrameReleaseControl.IsEnabledMessage, 0);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void WakelockPlusApiCompanioncodec2() {
            VideoFrameReleaseControl videoFrameReleaseControl = CompositingVideoSinkProvider.this.WakelockPlusApiCompanioncodec2;
            videoFrameReleaseControl.ToggleMessage = true;
            videoFrameReleaseControl.IsEnabledMessageCompanion = Util.ColorUtilsCompanion(videoFrameReleaseControl.ColorUtils.FlutterError());
            videoFrameReleaseControl.ColorUtilsCompanion.FlutterError();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
            VideoFrameReleaseControl videoFrameReleaseControl = CompositingVideoSinkProvider.this.WakelockPlusApiCompanioncodec2;
            videoFrameReleaseControl.ToggleMessage = false;
            videoFrameReleaseControl.FlutterError = C.TIME_UNSET;
            videoFrameReleaseControl.ColorUtilsCompanion.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void ColorUtilsCompanion(boolean z) {
            this.IsEnabledMessage = false;
            this.ColorUtils = C.TIME_UNSET;
            this.WakelockPlusApiCompanion = C.TIME_UNSET;
            CompositingVideoSinkProvider.ColorUtils(CompositingVideoSinkProvider.this);
            if (z) {
                CompositingVideoSinkProvider.this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final boolean WakelockPlusApiCompanion() {
            return Util.Messages_gKt(this.ColorUtilsCompanion);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void IsEnabledMessage(VideoFrameMetadataListener videoFrameMetadataListener) {
            CompositingVideoSinkProvider.this.WakelockPlusApiCompanionExternalSyntheticLambda0 = videoFrameMetadataListener;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void ColorUtilsCompanion(float f) {
            CompositingVideoSinkProvider.FlutterError(CompositingVideoSinkProvider.this, f);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void FlutterError(List<Effect> list) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.equals(list)) {
                return;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.addAll(list);
            ArtificialStackFrames();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void ColorUtils(Surface surface, Size size) {
            CompositingVideoSinkProvider compositingVideoSinkProvider = CompositingVideoSinkProvider.this;
            Pair<Surface, Size> pair = compositingVideoSinkProvider.FlutterError;
            if (pair != null && ((Surface) pair.first).equals(surface) && ((Size) compositingVideoSinkProvider.FlutterError.second).equals(size)) {
                return;
            }
            compositingVideoSinkProvider.FlutterError = Pair.create(surface, size);
            compositingVideoSinkProvider.IsEnabledMessage(surface, size.IsEnabledMessage, size.ColorUtils);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void IsEnabledMessage() {
            VideoFrameReleaseControl videoFrameReleaseControl = CompositingVideoSinkProvider.this.WakelockPlusApiCompanioncodec2;
            if (videoFrameReleaseControl.IsEnabledMessage == 0) {
                videoFrameReleaseControl.IsEnabledMessage = 1;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void ColorUtilsCompanion(long j, long j2) throws VideoSink.VideoSinkException {
            try {
                CompositingVideoSinkProvider compositingVideoSinkProvider = CompositingVideoSinkProvider.this;
                if (compositingVideoSinkProvider.ColorUtils == 0) {
                    VideoFrameRenderControl videoFrameRenderControl = compositingVideoSinkProvider.IsEnabledMessage;
                    while (videoFrameRenderControl.FlutterError.ColorUtilsCompanion != 0) {
                        LongArrayQueue longArrayQueue = videoFrameRenderControl.FlutterError;
                        if (longArrayQueue.ColorUtilsCompanion == 0) {
                            throw new NoSuchElementException();
                        }
                        long j3 = longArrayQueue.FlutterError[longArrayQueue.IsEnabledMessage];
                        Long lColorUtils = videoFrameRenderControl.ToggleMessageCompanion.ColorUtils(j3);
                        if (lColorUtils != null && lColorUtils.longValue() != videoFrameRenderControl.ColorUtils) {
                            videoFrameRenderControl.ColorUtils = lColorUtils.longValue();
                            VideoFrameReleaseControl videoFrameReleaseControl = videoFrameRenderControl.Messages_gKt;
                            videoFrameReleaseControl.IsEnabledMessage = Math.min(videoFrameReleaseControl.IsEnabledMessage, 2);
                        }
                        int iIsEnabledMessage = videoFrameRenderControl.Messages_gKt.IsEnabledMessage(j3, j, j2, videoFrameRenderControl.ColorUtils, false, videoFrameRenderControl.ToggleMessage);
                        if (iIsEnabledMessage == 0 || iIsEnabledMessage == 1) {
                            videoFrameRenderControl.IsEnabledMessageCompanion = j3;
                            boolean z = iIsEnabledMessage == 0;
                            long jLongValue = ((Long) Assertions.IsEnabledMessageCompanion(Long.valueOf(videoFrameRenderControl.FlutterError.IsEnabledMessage()))).longValue();
                            VideoSize videoSizeColorUtils = videoFrameRenderControl.WakelockPlusApi.ColorUtils(jLongValue);
                            if (videoSizeColorUtils != null && !videoSizeColorUtils.equals(VideoSize.FlutterError) && !videoSizeColorUtils.equals(videoFrameRenderControl.IsEnabledMessage)) {
                                videoFrameRenderControl.IsEnabledMessage = videoSizeColorUtils;
                                videoFrameRenderControl.ColorUtilsCompanion.IsEnabledMessageCompanion(videoFrameRenderControl.IsEnabledMessage);
                            }
                            if (!z) {
                                long j4 = videoFrameRenderControl.ToggleMessage.FlutterError;
                            }
                            VideoFrameRenderControl.FrameRenderer frameRenderer = videoFrameRenderControl.ColorUtilsCompanion;
                            long j5 = videoFrameRenderControl.ColorUtils;
                            frameRenderer.IsEnabledMessage(jLongValue, videoFrameRenderControl.Messages_gKt.FlutterError());
                        } else if (iIsEnabledMessage != 2 && iIsEnabledMessage != 3 && iIsEnabledMessage != 4) {
                            if (iIsEnabledMessage != 5) {
                                throw new IllegalStateException(String.valueOf(iIsEnabledMessage));
                            }
                            return;
                        } else {
                            videoFrameRenderControl.IsEnabledMessageCompanion = j3;
                            Assertions.IsEnabledMessageCompanion(Long.valueOf(videoFrameRenderControl.FlutterError.IsEnabledMessage()));
                            videoFrameRenderControl.ColorUtilsCompanion.ColorUtils();
                        }
                    }
                }
            } catch (ExoPlaybackException e) {
                Format format = this.IsEnabledMessageCompanion;
                if (format == null) {
                    format = new Format(new Format.Builder(), (byte) 0);
                }
                throw new VideoSink.VideoSinkException(e, format);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
            CompositingVideoSinkProvider compositingVideoSinkProvider = CompositingVideoSinkProvider.this;
            if (compositingVideoSinkProvider.ColorUtilsCompanion != 2) {
                HandlerWrapper handlerWrapper = compositingVideoSinkProvider.IsEnabledMessageCompanion;
                if (handlerWrapper != null) {
                    handlerWrapper.IsEnabledMessage();
                }
                PreviewingVideoGraph previewingVideoGraph = compositingVideoSinkProvider.ToggleMessage;
                compositingVideoSinkProvider.FlutterError = null;
                compositingVideoSinkProvider.ColorUtilsCompanion = 2;
            }
        }

        private void ArtificialStackFrames() {
            if (this.IsEnabledMessageCompanion == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Effect effect = this.WakelockPlusApiCompanioncodec2;
            if (effect != null) {
                arrayList.add(effect);
            }
            arrayList.addAll(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            Format format = (Format) Assertions.FlutterError(this.IsEnabledMessageCompanion);
            FrameInfo.Builder builder = new FrameInfo.Builder(CompositingVideoSinkProvider.IsEnabledMessageCompanion(format.ITrustedWebActivityCallbackDefault), format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, format.INotificationSideChannel);
            builder.FlutterError = format.AudioAttributesCompatParcelizer;
            new FrameInfo(builder.IsEnabledMessageCompanion, builder.IsEnabledMessage, builder.ColorUtilsCompanion, builder.FlutterError, builder.ColorUtils, (byte) 0);
            this.ColorUtils = C.TIME_UNSET;
        }

        @Override // androidx.media3.exoplayer.video.CompositingVideoSinkProvider.Listener
        public final void ColorUtils() {
            final VideoSink.Listener listener = this.ToggleMessage;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.CompositingVideoSinkProvider$VideoSinkImpl$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    listener.IsEnabledMessageCompanion();
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.CompositingVideoSinkProvider.Listener
        public final void ColorUtilsCompanion() {
            final VideoSink.Listener listener = this.ToggleMessage;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.CompositingVideoSinkProvider$VideoSinkImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CompositingVideoSinkProvider.VideoSinkImpl videoSinkImpl = this.ColorUtilsCompanion;
                    VideoSink.Listener listener2 = listener;
                    listener2.ColorUtils();
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.CompositingVideoSinkProvider.Listener
        public final void ColorUtilsCompanion(final VideoSize videoSize) {
            final VideoSink.Listener listener = this.ToggleMessage;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.CompositingVideoSinkProvider$VideoSinkImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void IsEnabledMessageCompanion() {
            CompositingVideoSinkProvider compositingVideoSinkProvider = CompositingVideoSinkProvider.this;
            compositingVideoSinkProvider.IsEnabledMessage(null, Size.IsEnabledMessageCompanion.IsEnabledMessage, Size.IsEnabledMessageCompanion.ColorUtils);
            compositingVideoSinkProvider.FlutterError = null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final Surface FlutterError() {
            Assertions.FlutterError(this._CREATION != null);
            return ((VideoFrameProcessor) Assertions.IsEnabledMessageCompanion(this._CREATION)).ColorUtils();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void FlutterError(Format format) throws VideoSink.VideoSinkException {
            Assertions.FlutterError(!(this._CREATION != null));
            this._CREATION = CompositingVideoSinkProvider.this.IsEnabledMessage(format);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final boolean ToggleMessageCompanion() {
            if (this._CREATION != null) {
                long j = this.ColorUtils;
                if (j != C.TIME_UNSET && CompositingVideoSinkProvider.ColorUtilsCompanion(CompositingVideoSinkProvider.this, j)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final boolean Messages_gKt() {
            return this._CREATION != null && CompositingVideoSinkProvider.IsEnabledMessage(CompositingVideoSinkProvider.this);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final long IsEnabledMessageCompanion(long j, boolean z) {
            Assertions.FlutterError(this._CREATION != null);
            Assertions.FlutterError(this.ICustomTabsCallback != -1);
            long j2 = this.ArtificialStackFrames;
            if (j2 != C.TIME_UNSET) {
                if (!CompositingVideoSinkProvider.ColorUtilsCompanion(CompositingVideoSinkProvider.this, j2)) {
                    return C.TIME_UNSET;
                }
                ArtificialStackFrames();
                this.ArtificialStackFrames = C.TIME_UNSET;
            }
            if (((VideoFrameProcessor) Assertions.IsEnabledMessageCompanion(this._CREATION)).IsEnabledMessage() >= this.ICustomTabsCallback || !((VideoFrameProcessor) Assertions.IsEnabledMessageCompanion(this._CREATION)).ColorUtilsCompanion()) {
                return C.TIME_UNSET;
            }
            long j3 = this.WakelockPlusApi;
            long j4 = j - j3;
            if (this.WakelockPlusApiCodec) {
                CompositingVideoSinkProvider.IsEnabledMessage(CompositingVideoSinkProvider.this, j3, j4, this.Messages_gKt);
                this.WakelockPlusApiCodec = false;
            }
            this.WakelockPlusApiCompanion = j4;
            if (z) {
                this.ColorUtils = j4;
            }
            return j * 1000;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
        @Override // androidx.media3.exoplayer.video.VideoSink
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void IsEnabledMessageCompanion(androidx.media3.common.Format r8) {
            /*
                r7 = this;
                androidx.media3.common.VideoFrameProcessor r0 = r7._CREATION
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L8
                r0 = r2
                goto L9
            L8:
                r0 = r1
            L9:
                androidx.media3.common.util.Assertions.FlutterError(r0)
                androidx.media3.exoplayer.video.CompositingVideoSinkProvider r0 = androidx.media3.exoplayer.video.CompositingVideoSinkProvider.this
                androidx.media3.exoplayer.video.VideoFrameReleaseControl r0 = androidx.media3.exoplayer.video.CompositingVideoSinkProvider.ToggleMessageCompanion(r0)
                float r3 = r8.ITrustedWebActivityServiceDefault
                androidx.media3.exoplayer.video.VideoFrameReleaseHelper r0 = r0.ColorUtilsCompanion
                r0.FlutterError = r3
                androidx.media3.exoplayer.video.FixedFrameRateEstimator r3 = r0.ColorUtils
                r3.ColorUtilsCompanion()
                r0.IsEnabledMessageCompanion()
                int r0 = androidx.media3.common.util.Util.ToggleMessage
                r3 = 21
                if (r0 >= r3) goto L45
                int r0 = r8.AudioAttributesImplApi21Parcelizer
                r3 = -1
                if (r0 == r3) goto L45
                int r0 = r8.AudioAttributesImplApi21Parcelizer
                if (r0 == 0) goto L45
                androidx.media3.common.Effect r0 = r7.WakelockPlusApiCompanioncodec2
                if (r0 == 0) goto L3d
                androidx.media3.common.Format r0 = r7.IsEnabledMessageCompanion
                if (r0 == 0) goto L3d
                int r0 = r0.AudioAttributesImplApi21Parcelizer
                int r3 = r8.AudioAttributesImplApi21Parcelizer
                if (r0 == r3) goto L48
            L3d:
                int r0 = r8.AudioAttributesImplApi21Parcelizer
                float r0 = (float) r0
                androidx.media3.common.Effect r0 = androidx.media3.exoplayer.video.CompositingVideoSinkProvider.ScaleAndRotateAccessor.ColorUtils(r0)
                goto L46
            L45:
                r0 = 0
            L46:
                r7.WakelockPlusApiCompanioncodec2 = r0
            L48:
                r7.ToggleMessageCompanion = r2
                r7.IsEnabledMessageCompanion = r8
                boolean r8 = r7.IsEnabledMessage
                r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                if (r8 != 0) goto L5d
                r7.ArtificialStackFrames()
                r7.IsEnabledMessage = r2
                r7.ArtificialStackFrames = r3
                return
            L5d:
                long r5 = r7.WakelockPlusApiCompanion
                int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r8 != 0) goto L64
                goto L65
            L64:
                r1 = r2
            L65:
                androidx.media3.common.util.Assertions.FlutterError(r1)
                long r0 = r7.WakelockPlusApiCompanion
                r7.ArtificialStackFrames = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.CompositingVideoSinkProvider.VideoSinkImpl.IsEnabledMessageCompanion(androidx.media3.common.Format):void");
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void FlutterError(long j, long j2) {
            this.WakelockPlusApiCodec |= (this.Messages_gKt == j && this.WakelockPlusApi == 0) ? false : true;
            this.Messages_gKt = j;
            this.WakelockPlusApi = 0L;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public final void IsEnabledMessageCompanion(VideoSink.Listener listener, Executor executor) {
            this.ToggleMessage = listener;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = executor;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        @EnsuresNonNullIf
        public final boolean ToggleMessage() {
            return this._CREATION != null;
        }
    }

    final class FrameRendererImpl implements VideoFrameRenderControl.FrameRenderer {
        private FrameRendererImpl() {
        }

        /* synthetic */ FrameRendererImpl(CompositingVideoSinkProvider compositingVideoSinkProvider, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameRenderControl.FrameRenderer
        public final void IsEnabledMessageCompanion(VideoSize videoSize) {
            CompositingVideoSinkProvider compositingVideoSinkProvider = CompositingVideoSinkProvider.this;
            Format.Builder builder = new Format.Builder();
            builder.IPostMessageServiceStub = videoSize.IsEnabledMessage;
            builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = videoSize.ColorUtils;
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames("video/raw");
            compositingVideoSinkProvider.ArtificialStackFrames = new Format(builder, (byte) 0);
            Iterator it = CompositingVideoSinkProvider.this.WakelockPlusApiCodec.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).ColorUtilsCompanion(videoSize);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameRenderControl.FrameRenderer
        public final void IsEnabledMessage(long j, boolean z) {
            Format format;
            if (z && CompositingVideoSinkProvider.this.FlutterError != null) {
                Iterator it = CompositingVideoSinkProvider.this.WakelockPlusApiCodec.iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).ColorUtils();
                }
            }
            if (CompositingVideoSinkProvider.this.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
                if (CompositingVideoSinkProvider.this.ArtificialStackFrames != null) {
                    format = CompositingVideoSinkProvider.this.ArtificialStackFrames;
                } else {
                    format = new Format(new Format.Builder(), (byte) 0);
                }
                CompositingVideoSinkProvider.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(j, CompositingVideoSinkProvider.this.WakelockPlusApiCompanion.ColorUtilsCompanion(), format, null);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameRenderControl.FrameRenderer
        public final void ColorUtils() {
            Iterator it = CompositingVideoSinkProvider.this.WakelockPlusApiCodec.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).ColorUtilsCompanion();
            }
        }
    }

    static final class ReflectivePreviewingSingleInputVideoGraphFactory implements PreviewingVideoGraph.Factory {
        private final VideoFrameProcessor.Factory IsEnabledMessageCompanion;

        public ReflectivePreviewingSingleInputVideoGraphFactory(VideoFrameProcessor.Factory factory) {
            this.IsEnabledMessageCompanion = factory;
        }

        @Override // androidx.media3.common.PreviewingVideoGraph.Factory
        public final PreviewingVideoGraph IsEnabledMessage(Context context, ColorInfo colorInfo, DebugViewProvider debugViewProvider, VideoGraph.Listener listener, Executor executor, List<Effect> list, long j) throws VideoFrameProcessingException {
            Constructor<?> constructor;
            Object[] objArr;
            try {
                constructor = Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(VideoFrameProcessor.Factory.class);
                objArr = new Object[1];
            } catch (Exception e) {
                e = e;
            }
            try {
                objArr[0] = this.IsEnabledMessageCompanion;
                return ((PreviewingVideoGraph.Factory) constructor.newInstance(objArr)).IsEnabledMessage(context, colorInfo, debugViewProvider, listener, executor, list, j);
            } catch (Exception e2) {
                e = e2;
                throw VideoFrameProcessingException.FlutterError(e);
            }
        }
    }

    static final class ReflectiveDefaultVideoFrameProcessorFactory implements VideoFrameProcessor.Factory {
        private static final Supplier<VideoFrameProcessor.Factory> ColorUtilsCompanion = Suppliers.memoize(new Supplier() { // from class: androidx.media3.exoplayer.video.CompositingVideoSinkProvider$ReflectiveDefaultVideoFrameProcessorFactory$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return CompositingVideoSinkProvider.ReflectiveDefaultVideoFrameProcessorFactory.ColorUtils();
            }
        });

        private ReflectiveDefaultVideoFrameProcessorFactory() {
        }

        /* synthetic */ ReflectiveDefaultVideoFrameProcessorFactory(byte b) {
            this();
        }

        static /* synthetic */ VideoFrameProcessor.Factory ColorUtils() {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (VideoFrameProcessor.Factory) Assertions.FlutterError(cls.getMethod(JsonPOJOBuilder.DEFAULT_BUILD_METHOD, new Class[0]).invoke(cls.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]));
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    static final class ScaleAndRotateAccessor {
        private static Method ColorUtils;
        private static Constructor<?> IsEnabledMessage;
        private static Method IsEnabledMessageCompanion;

        private ScaleAndRotateAccessor() {
        }

        public static Effect ColorUtils(float f) {
            try {
                if (IsEnabledMessage == null || IsEnabledMessageCompanion == null || ColorUtils == null) {
                    Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                    IsEnabledMessage = cls.getConstructor(new Class[0]);
                    IsEnabledMessageCompanion = cls.getMethod("setRotationDegrees", Float.TYPE);
                    ColorUtils = cls.getMethod(JsonPOJOBuilder.DEFAULT_BUILD_METHOD, new Class[0]);
                }
                Object objNewInstance = IsEnabledMessage.newInstance(new Object[0]);
                IsEnabledMessageCompanion.invoke(objNewInstance, Float.valueOf(f));
                return (Effect) Assertions.FlutterError(ColorUtils.invoke(objNewInstance, new Object[0]));
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(CompositingVideoSinkProvider compositingVideoSinkProvider) {
        int i = compositingVideoSinkProvider.ColorUtils - 1;
        compositingVideoSinkProvider.ColorUtils = i;
        if (i <= 0) {
            if (i < 0) {
                throw new IllegalStateException(String.valueOf(compositingVideoSinkProvider.ColorUtils));
            }
            compositingVideoSinkProvider.IsEnabledMessage.IsEnabledMessageCompanion();
        }
    }

    static /* synthetic */ void ColorUtils(final CompositingVideoSinkProvider compositingVideoSinkProvider) {
        if (compositingVideoSinkProvider.ColorUtilsCompanion != 1) {
            return;
        }
        compositingVideoSinkProvider.ColorUtils++;
        compositingVideoSinkProvider.IsEnabledMessage.IsEnabledMessageCompanion();
        ((HandlerWrapper) Assertions.IsEnabledMessageCompanion(compositingVideoSinkProvider.IsEnabledMessageCompanion)).ColorUtils(new Runnable() { // from class: androidx.media3.exoplayer.video.CompositingVideoSinkProvider$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CompositingVideoSinkProvider.IsEnabledMessageCompanion(this.FlutterError);
            }
        });
    }

    static /* synthetic */ ColorInfo IsEnabledMessageCompanion(ColorInfo colorInfo) {
        return (colorInfo == null || !colorInfo.IsEnabledMessage()) ? ColorInfo.WakelockPlusApi : colorInfo;
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    public final VideoSink IsEnabledMessageCompanion() {
        return this.CoroutineDebuggingKt;
    }
}
