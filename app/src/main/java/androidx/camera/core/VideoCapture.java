package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.location.Location;
import android.media.AudioRecord;
import android.media.CamcorderProfile;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.VideoCapture;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ConfigProvider;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.ImmediateSurface;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.VideoCaptureConfig;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.ThreadConfig;
import androidx.camera.core.internal.utils.VideoUtil;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.dynatrace.android.agent.Global;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class VideoCapture extends UseCase {
    MediaCodec ColorUtils;
    private int ICustomTabsCallbackDefault;
    private MediaCodec ICustomTabsCallbackStub;
    private HandlerThread ICustomTabsCallbackStubProxy;
    private AudioRecord ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private Handler ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private DeferrableSurface ICustomTabsServiceStubProxy;
    private final AtomicBoolean ICustomTabsService_Parcel;
    private final AtomicBoolean IEngagementSignalsCallback;
    private final AtomicBoolean IEngagementSignalsCallbackDefault;
    private final AtomicBoolean IEngagementSignalsCallbackStub;
    private final Object IEngagementSignalsCallbackStubProxy;
    private MediaMuxer IEngagementSignalsCallback_Parcel;
    private boolean IPostMessageService;
    private final AtomicBoolean IPostMessageServiceDefault;
    private ListenableFuture<Void> IPostMessageServiceStub;
    private final MediaCodec.BufferInfo IPostMessageServiceStubProxy;
    private ParcelFileDescriptor IPostMessageService_Parcel;
    private Handler ITrustedWebActivityCallback;
    private boolean ITrustedWebActivityCallbackDefault;
    private int ITrustedWebActivityCallbackStub;
    private HandlerThread ITrustedWebActivityServiceDefault;
    Surface IsEnabledMessage;
    Uri IsEnabledMessageCompanion;
    private int ToggleMessage;
    private int WakelockPlusApi;
    private final MediaCodec.BufferInfo WakelockPlusApiCompanion;
    public static final Defaults FlutterError = new Defaults();
    private static final int[] ColorUtilsCompanion = {8, 6, 5, 4};
    private static final short[] ToggleMessageCompanion = {2, 3, 4};

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Metadata {
        public Location IsEnabledMessage;
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnVideoSavedCallback {
        void IsEnabledMessageCompanion(int i, String str, Throwable th);

        void IsEnabledMessageCompanion(OutputFileResults outputFileResults);
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class OutputFileOptions {
        private static final Metadata Messages_gKt = new Metadata();
        final ContentResolver ColorUtils;
        final FileDescriptor ColorUtilsCompanion;
        final Metadata FlutterError;
        final File IsEnabledMessage;
        final ContentValues IsEnabledMessageCompanion;
        final Uri WakelockPlusApi;

        public static final class Builder {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface VideoCaptureError {
    }

    private static MediaFormat IsEnabledMessageCompanion(VideoCaptureConfig videoCaptureConfig, Size size) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", size.getWidth(), size.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", ((Integer) videoCaptureConfig.FlutterError(VideoCaptureConfig.ToggleMessageCompanion)).intValue());
        mediaFormatCreateVideoFormat.setInteger("frame-rate", ((Integer) videoCaptureConfig.FlutterError(VideoCaptureConfig.WakelockPlusApiCompanion)).intValue());
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", ((Integer) videoCaptureConfig.FlutterError(VideoCaptureConfig.WakelockPlusApi)).intValue());
        return mediaFormatCreateVideoFormat;
    }

    @Override // androidx.camera.core.UseCase
    public final UseCaseConfig<?> ColorUtils(boolean z, UseCaseConfigFactory useCaseConfigFactory) {
        Config configColorUtilsCompanion = useCaseConfigFactory.ColorUtilsCompanion(UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE);
        if (z) {
            configColorUtilsCompanion = Config.CC.IsEnabledMessageCompanion(configColorUtilsCompanion, Defaults.IsEnabledMessageCompanion());
        }
        if (configColorUtilsCompanion == null) {
            return null;
        }
        return Builder.IsEnabledMessage(configColorUtilsCompanion).ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.UseCase
    public final void ColorUtilsCompanion() {
        this.ITrustedWebActivityServiceDefault = new HandlerThread("CameraX-video encoding thread");
        this.ICustomTabsCallbackStubProxy = new HandlerThread("CameraX-audio encoding thread");
        this.ITrustedWebActivityServiceDefault.start();
        this.ITrustedWebActivityCallback = new Handler(this.ITrustedWebActivityServiceDefault.getLooper());
        this.ICustomTabsCallbackStubProxy.start();
        this.ICustomTabsServiceDefault = new Handler(this.ICustomTabsCallbackStubProxy.getLooper());
    }

    @Override // androidx.camera.core.UseCase
    protected final Size IsEnabledMessage(Size size) {
        if (this.IsEnabledMessage != null) {
            this.ColorUtils.stop();
            this.ColorUtils.release();
            this.ICustomTabsCallbackStub.stop();
            this.ICustomTabsCallbackStub.release();
            IsEnabledMessage(false);
        }
        try {
            this.ColorUtils = MediaCodec.createEncoderByType("video/avc");
            this.ICustomTabsCallbackStub = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
            FlutterError(WakelockPlusApiCodec(), size);
            return size;
        } catch (IOException e) {
            StringBuilder sb = new StringBuilder("Unable to create MediaCodec due to: ");
            sb.append(e.getCause());
            throw new IllegalStateException(sb.toString());
        }
    }

    static /* synthetic */ Object ColorUtilsCompanion(AtomicReference atomicReference, CallbackToFutureAdapter.Completer completer) throws Exception {
        atomicReference.set(completer);
        return "startRecording";
    }

    final /* synthetic */ void IsEnabledMessageCompanion() {
        this.IPostMessageServiceStub = null;
        if (WakelockPlusApi() != null) {
            FlutterError(WakelockPlusApiCodec(), this.Messages_gKt);
            _CREATION();
        }
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion */
    public void FlutterError() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            CameraXExecutors.ColorUtilsCompanion().execute(new Runnable() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtils.FlutterError();
                }
            });
            return;
        }
        Logger.IsEnabledMessage();
        WakelockPlusApiCompanioncodec2();
        if (this.IEngagementSignalsCallbackDefault.get() || !this.IPostMessageService) {
            return;
        }
        this.ICustomTabsService_Parcel.set(true);
    }

    @Override // androidx.camera.core.UseCase
    public final void ColorUtils() {
        FlutterError();
        ListenableFuture<Void> listenableFuture = this.IPostMessageServiceStub;
        if (listenableFuture != null) {
            listenableFuture.addListener(new Runnable() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtils.IsEnabledMessage();
                }
            }, CameraXExecutors.ColorUtilsCompanion());
        } else {
            IsEnabledMessage();
        }
    }

    final void IsEnabledMessage() {
        this.ITrustedWebActivityServiceDefault.quitSafely();
        this.ICustomTabsCallbackStubProxy.quitSafely();
        MediaCodec mediaCodec = this.ICustomTabsCallbackStub;
        if (mediaCodec != null) {
            mediaCodec.release();
            this.ICustomTabsCallbackStub = null;
        }
        AudioRecord audioRecord = this.ICustomTabsCallback_Parcel;
        if (audioRecord != null) {
            audioRecord.release();
            this.ICustomTabsCallback_Parcel = null;
        }
        if (this.IsEnabledMessage != null) {
            IsEnabledMessage(true);
        }
    }

    @Override // androidx.camera.core.UseCase
    public final UseCaseConfig.Builder<?, ?, ?> ColorUtils(Config config) {
        return Builder.IsEnabledMessage(config);
    }

    @Override // androidx.camera.core.UseCase
    public final void WakelockPlusApiCompanion() {
        FlutterError();
    }

    private void IsEnabledMessage(final boolean z) {
        DeferrableSurface deferrableSurface = this.ICustomTabsServiceStubProxy;
        if (deferrableSurface == null) {
            return;
        }
        final MediaCodec mediaCodec = this.ColorUtils;
        deferrableSurface.ColorUtils();
        Futures.ColorUtils(this.ICustomTabsServiceStubProxy.WakelockPlusApiCompanioncodec2).addListener(new Runnable() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                VideoCapture.IsEnabledMessageCompanion(z, mediaCodec);
            }
        }, CameraXExecutors.ColorUtilsCompanion());
        if (z) {
            this.ColorUtils = null;
        }
        this.IsEnabledMessage = null;
        this.ICustomTabsServiceStubProxy = null;
    }

    static /* synthetic */ void IsEnabledMessageCompanion(boolean z, MediaCodec mediaCodec) {
        if (!z || mediaCodec == null) {
            return;
        }
        mediaCodec.release();
    }

    public final void FlutterError(int i) {
        IsEnabledMessage(i);
    }

    /* JADX INFO: renamed from: androidx.camera.core.VideoCapture$1 */
    class AnonymousClass1 implements SessionConfig.ErrorListener {
        final /* synthetic */ String ColorUtils;
        final /* synthetic */ Size FlutterError;

        AnonymousClass1(String str, Size size) {
            str = str;
            size = size;
        }

        @Override // androidx.camera.core.impl.SessionConfig.ErrorListener
        public void FlutterError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
            if (VideoCapture.this.ColorUtilsCompanion(str)) {
                VideoCapture.this.FlutterError(str, size);
                VideoCapture.this._CREATION();
            }
        }
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i < 0) {
            Logger.FlutterError();
            return false;
        }
        ByteBuffer outputBuffer = this.ColorUtils.getOutputBuffer(i);
        if (outputBuffer == null) {
            Logger.ColorUtilsCompanion();
            return false;
        }
        if (this.ICustomTabsServiceStub >= 0 && this.ITrustedWebActivityCallbackStub >= 0 && this.IPostMessageServiceStubProxy.size > 0) {
            outputBuffer.position(this.IPostMessageServiceStubProxy.offset);
            outputBuffer.limit(this.IPostMessageServiceStubProxy.offset + this.IPostMessageServiceStubProxy.size);
            this.IPostMessageServiceStubProxy.presentationTimeUs = System.nanoTime() / 1000;
            synchronized (this.IEngagementSignalsCallbackStubProxy) {
                if (!this.IPostMessageServiceDefault.get()) {
                    Logger.IsEnabledMessage();
                    this.IPostMessageServiceDefault.set(true);
                }
                this.IEngagementSignalsCallback_Parcel.writeSampleData(this.ITrustedWebActivityCallbackStub, outputBuffer, this.IPostMessageServiceStubProxy);
            }
        }
        this.ColorUtils.releaseOutputBuffer(i, false);
        return (this.IPostMessageServiceStubProxy.flags & 4) != 0;
    }

    final boolean IsEnabledMessage(OnVideoSavedCallback onVideoSavedCallback) {
        boolean zColorUtilsCompanion = false;
        boolean z = false;
        while (!zColorUtilsCompanion && !z) {
            if (this.IEngagementSignalsCallback.get()) {
                this.ColorUtils.signalEndOfInputStream();
                this.IEngagementSignalsCallback.set(false);
            }
            int iDequeueOutputBuffer = this.ColorUtils.dequeueOutputBuffer(this.IPostMessageServiceStubProxy, RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
            if (iDequeueOutputBuffer == -2) {
                if (this.ITrustedWebActivityCallbackDefault) {
                    onVideoSavedCallback.IsEnabledMessageCompanion(1, "Unexpected change in video encoding format.", null);
                    z = true;
                }
                synchronized (this.IEngagementSignalsCallbackStubProxy) {
                    int iAddTrack = this.IEngagementSignalsCallback_Parcel.addTrack(this.ColorUtils.getOutputFormat());
                    this.ITrustedWebActivityCallbackStub = iAddTrack;
                    if (this.ICustomTabsServiceStub >= 0 && iAddTrack >= 0) {
                        this.ITrustedWebActivityCallbackDefault = true;
                        Logger.IsEnabledMessage();
                        this.IEngagementSignalsCallback_Parcel.start();
                    }
                }
            } else if (iDequeueOutputBuffer != -1) {
                zColorUtilsCompanion = ColorUtilsCompanion(iDequeueOutputBuffer);
            }
        }
        try {
            Logger.IsEnabledMessage();
            this.ColorUtils.stop();
        } catch (IllegalStateException e) {
            onVideoSavedCallback.IsEnabledMessageCompanion(1, "Video encoder stop failed!", e);
            z = true;
        }
        try {
            synchronized (this.IEngagementSignalsCallbackStubProxy) {
                MediaMuxer mediaMuxer = this.IEngagementSignalsCallback_Parcel;
                if (mediaMuxer != null) {
                    if (this.ITrustedWebActivityCallbackDefault) {
                        mediaMuxer.stop();
                    }
                    this.IEngagementSignalsCallback_Parcel.release();
                    this.IEngagementSignalsCallback_Parcel = null;
                }
            }
        } catch (IllegalStateException e2) {
            onVideoSavedCallback.IsEnabledMessageCompanion(2, "Muxer stop failed!", e2);
            z = true;
        }
        ParcelFileDescriptor parcelFileDescriptor = this.IPostMessageService_Parcel;
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
                this.IPostMessageService_Parcel = null;
            } catch (IOException e3) {
                onVideoSavedCallback.IsEnabledMessageCompanion(2, "File descriptor close failed!", e3);
                z = true;
            }
        }
        this.ITrustedWebActivityCallbackDefault = false;
        this.IEngagementSignalsCallbackDefault.set(true);
        Logger.IsEnabledMessage();
        return z;
    }

    final boolean ColorUtils(OnVideoSavedCallback onVideoSavedCallback) {
        boolean zIsEnabledMessageCompanion = false;
        while (!zIsEnabledMessageCompanion && this.IPostMessageService) {
            if (this.ICustomTabsService_Parcel.get()) {
                this.ICustomTabsService_Parcel.set(false);
                this.IPostMessageService = false;
            }
            MediaCodec mediaCodec = this.ICustomTabsCallbackStub;
            if (mediaCodec != null && this.ICustomTabsCallback_Parcel != null) {
                int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(-1L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = this.ICustomTabsCallbackStub.getInputBuffer(iDequeueInputBuffer);
                    inputBuffer.clear();
                    int i = this.ICustomTabsCallback_Parcel.read(inputBuffer, this.WakelockPlusApi);
                    if (i > 0) {
                        this.ICustomTabsCallbackStub.queueInputBuffer(iDequeueInputBuffer, 0, i, System.nanoTime() / 1000, this.IPostMessageService ? 0 : 4);
                    }
                }
                do {
                    int iDequeueOutputBuffer = this.ICustomTabsCallbackStub.dequeueOutputBuffer(this.WakelockPlusApiCompanion, 0L);
                    if (iDequeueOutputBuffer == -2) {
                        synchronized (this.IEngagementSignalsCallbackStubProxy) {
                            int iAddTrack = this.IEngagementSignalsCallback_Parcel.addTrack(this.ICustomTabsCallbackStub.getOutputFormat());
                            this.ICustomTabsServiceStub = iAddTrack;
                            if (iAddTrack >= 0 && this.ITrustedWebActivityCallbackStub >= 0) {
                                this.ITrustedWebActivityCallbackDefault = true;
                                this.IEngagementSignalsCallback_Parcel.start();
                            }
                        }
                    } else if (iDequeueOutputBuffer != -1) {
                        zIsEnabledMessageCompanion = IsEnabledMessageCompanion(iDequeueOutputBuffer);
                    }
                    if (iDequeueOutputBuffer >= 0) {
                    }
                } while (!zIsEnabledMessageCompanion);
            }
        }
        try {
            Logger.IsEnabledMessage();
            this.ICustomTabsCallback_Parcel.stop();
        } catch (IllegalStateException e) {
            onVideoSavedCallback.IsEnabledMessageCompanion(1, "Audio recorder stop failed!", e);
        }
        try {
            this.ICustomTabsCallbackStub.stop();
        } catch (IllegalStateException e2) {
            onVideoSavedCallback.IsEnabledMessageCompanion(1, "Audio encoder stop failed!", e2);
        }
        Logger.IsEnabledMessage();
        this.IEngagementSignalsCallback.set(true);
        return false;
    }

    private MediaFormat Messages_gKt() {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, this.ICustomTabsService, this.ICustomTabsCallbackDefault);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.ToggleMessage);
        return mediaFormatCreateAudioFormat;
    }

    private AudioRecord FlutterError(VideoCaptureConfig videoCaptureConfig) {
        for (short s : ToggleMessageCompanion) {
            int i = this.ICustomTabsCallbackDefault == 1 ? 16 : 12;
            int iIntValue = ((Integer) videoCaptureConfig.FlutterError(VideoCaptureConfig.IsEnabledMessage)).intValue();
            try {
                int minBufferSize = AudioRecord.getMinBufferSize(this.ICustomTabsService, i, s);
                if (minBufferSize <= 0) {
                    minBufferSize = ((Integer) videoCaptureConfig.FlutterError(VideoCaptureConfig.FlutterError)).intValue();
                }
                int i2 = minBufferSize;
                AudioRecord audioRecord = new AudioRecord(iIntValue, this.ICustomTabsService, i, s, i2 * 2);
                if (audioRecord.getState() == 1) {
                    this.WakelockPlusApi = i2;
                    Logger.IsEnabledMessage();
                    return audioRecord;
                }
                continue;
            } catch (Exception unused) {
                Logger.IsEnabledMessage("VideoCapture");
            }
        }
        return null;
    }

    private void ColorUtils(Size size, String str) {
        int i;
        try {
        } catch (NumberFormatException unused) {
            Logger.IsEnabledMessage();
        }
        for (int i2 : ColorUtilsCompanion) {
            if (CamcorderProfile.hasProfile(Integer.parseInt(str), i2)) {
                CamcorderProfile camcorderProfile = CamcorderProfile.get(Integer.parseInt(str), i2);
                if (size.getWidth() == camcorderProfile.videoFrameWidth && size.getHeight() == camcorderProfile.videoFrameHeight) {
                    this.ICustomTabsCallbackDefault = camcorderProfile.audioChannels;
                    this.ICustomTabsService = camcorderProfile.audioSampleRate;
                    this.ToggleMessage = camcorderProfile.audioBitRate;
                    return;
                }
                VideoCaptureConfig videoCaptureConfig = (VideoCaptureConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                this.ICustomTabsCallbackDefault = ((Integer) videoCaptureConfig.FlutterError(VideoCaptureConfig.ColorUtilsCompanion)).intValue();
                this.ICustomTabsService = ((Integer) videoCaptureConfig.FlutterError(VideoCaptureConfig.ColorUtils)).intValue();
                this.ToggleMessage = ((Integer) videoCaptureConfig.FlutterError(VideoCaptureConfig.IsEnabledMessageCompanion)).intValue();
            }
        }
        VideoCaptureConfig videoCaptureConfig2 = (VideoCaptureConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.ICustomTabsCallbackDefault = ((Integer) videoCaptureConfig2.FlutterError(VideoCaptureConfig.ColorUtilsCompanion)).intValue();
        this.ICustomTabsService = ((Integer) videoCaptureConfig2.FlutterError(VideoCaptureConfig.ColorUtils)).intValue();
        this.ToggleMessage = ((Integer) videoCaptureConfig2.FlutterError(VideoCaptureConfig.IsEnabledMessageCompanion)).intValue();
    }

    public static final class Defaults implements ConfigProvider<VideoCaptureConfig> {
        private static final Size ColorUtilsCompanion;
        private static final VideoCaptureConfig IsEnabledMessageCompanion;

        static {
            Size size = new Size(1920, 1080);
            ColorUtilsCompanion = size;
            Builder builder = new Builder();
            builder.ColorUtils.FlutterError(VideoCaptureConfig.WakelockPlusApiCompanion, 30);
            builder.ColorUtils.FlutterError(VideoCaptureConfig.ToggleMessageCompanion, 8388608);
            builder.ColorUtils.FlutterError(VideoCaptureConfig.WakelockPlusApi, 1);
            builder.ColorUtils.FlutterError(VideoCaptureConfig.IsEnabledMessageCompanion, 64000);
            builder.ColorUtils.FlutterError(VideoCaptureConfig.ColorUtils, 8000);
            builder.ColorUtils.FlutterError(VideoCaptureConfig.ColorUtilsCompanion, 1);
            builder.ColorUtils.FlutterError(VideoCaptureConfig.IsEnabledMessage, 1);
            builder.ColorUtils.FlutterError(VideoCaptureConfig.FlutterError, 1024);
            builder.ColorUtils.FlutterError(ImageOutputConfig.c_, size);
            builder.ColorUtils.FlutterError(UseCaseConfig.ArtificialStackFrames, 3);
            builder.ColorUtils.FlutterError(ImageOutputConfig.g_, 1);
            IsEnabledMessageCompanion = new VideoCaptureConfig(OptionsBundle.ColorUtils(builder.ColorUtils));
        }

        public static VideoCaptureConfig IsEnabledMessageCompanion() {
            return IsEnabledMessageCompanion;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class VideoSavedListenerWrapper implements OnVideoSavedCallback {
        Executor ColorUtils;
        OnVideoSavedCallback IsEnabledMessage;

        VideoSavedListenerWrapper(Executor executor, OnVideoSavedCallback onVideoSavedCallback) {
            this.ColorUtils = executor;
            this.IsEnabledMessage = onVideoSavedCallback;
        }

        @Override // androidx.camera.core.VideoCapture.OnVideoSavedCallback
        public final void IsEnabledMessageCompanion(final OutputFileResults outputFileResults) {
            try {
                this.ColorUtils.execute(new Runnable() { // from class: androidx.camera.core.VideoCapture$VideoSavedListenerWrapper$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoCapture.VideoSavedListenerWrapper videoSavedListenerWrapper = this.FlutterError;
                        videoSavedListenerWrapper.IsEnabledMessage.IsEnabledMessageCompanion(outputFileResults);
                    }
                });
            } catch (RejectedExecutionException unused) {
                Logger.FlutterError();
            }
        }

        @Override // androidx.camera.core.VideoCapture.OnVideoSavedCallback
        public final void IsEnabledMessageCompanion(final int i, final String str, final Throwable th) {
            try {
                this.ColorUtils.execute(new Runnable() { // from class: androidx.camera.core.VideoCapture$VideoSavedListenerWrapper$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoCapture.VideoSavedListenerWrapper videoSavedListenerWrapper = this.FlutterError;
                        videoSavedListenerWrapper.IsEnabledMessage.IsEnabledMessageCompanion(i, str, th);
                    }
                });
            } catch (RejectedExecutionException unused) {
                Logger.FlutterError();
            }
        }
    }

    public static final class Builder implements UseCaseConfig.Builder<VideoCapture, VideoCaptureConfig, Builder>, ImageOutputConfig.Builder<Builder>, ThreadConfig.Builder<Builder> {
        final MutableOptionsBundle ColorUtils;

        public Builder() {
            this(MutableOptionsBundle.ColorUtils());
        }

        private Builder(MutableOptionsBundle mutableOptionsBundle) {
            this.ColorUtils = mutableOptionsBundle;
            Class cls = (Class) mutableOptionsBundle.IsEnabledMessageCompanion(TargetConfig.ICustomTabsCallback, (Object) null);
            if (cls != null && !cls.equals(VideoCapture.class)) {
                StringBuilder sb = new StringBuilder("Invalid target class configuration for ");
                sb.append(this);
                sb.append(": ");
                sb.append(cls);
                throw new IllegalArgumentException(sb.toString());
            }
            mutableOptionsBundle.FlutterError(TargetConfig.ICustomTabsCallback, VideoCapture.class);
            if (mutableOptionsBundle.IsEnabledMessageCompanion(TargetConfig._BOUNDARY, (Object) null) == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(VideoCapture.class.getCanonicalName());
                sb2.append(Global.HYPHEN);
                sb2.append(UUID.randomUUID());
                mutableOptionsBundle.FlutterError(TargetConfig._BOUNDARY, sb2.toString());
            }
        }

        static Builder IsEnabledMessage(Config config) {
            return new Builder(MutableOptionsBundle.ColorUtilsCompanion(config));
        }

        @Override // androidx.camera.core.impl.UseCaseConfig.Builder
        public final /* synthetic */ UseCaseConfig ColorUtilsCompanion() {
            return new VideoCaptureConfig(OptionsBundle.ColorUtils(this.ColorUtils));
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.Builder
        public final /* bridge */ /* synthetic */ Builder FlutterError(Size size) {
            this.ColorUtils.FlutterError(ImageOutputConfig.h_, size);
            return this;
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.Builder
        public final /* synthetic */ Builder ColorUtils(int i) {
            this.ColorUtils.FlutterError(ImageOutputConfig.i_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.core.ExtendableBuilder
        public final MutableConfig IsEnabledMessage() {
            return this.ColorUtils;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class OutputFileResults {
        public Uri ColorUtils;

        OutputFileResults(Uri uri) {
            this.ColorUtils = uri;
        }
    }

    private MediaMuxer IsEnabledMessageCompanion(OutputFileOptions outputFileOptions) throws Throwable {
        ContentValues contentValues;
        MediaMuxer mediaMuxerIsEnabledMessageCompanion;
        if (outputFileOptions.IsEnabledMessage != null) {
            File file = outputFileOptions.IsEnabledMessage;
            this.IsEnabledMessageCompanion = Uri.fromFile(outputFileOptions.IsEnabledMessage);
            return new MediaMuxer(file.getAbsolutePath(), 0);
        }
        if (outputFileOptions.ColorUtilsCompanion != null) {
            if (Build.VERSION.SDK_INT < 26) {
                throw new IllegalArgumentException("Using a FileDescriptor to record a video is only supported for Android 8.0 or above.");
            }
            ComponentDialog$$ExternalSyntheticApiModelOutline0.ToggleMessageCompanion();
            return ComponentDialog$$ExternalSyntheticApiModelOutline0.IsEnabledMessageCompanion(outputFileOptions.ColorUtilsCompanion, 0);
        }
        if (outputFileOptions.WakelockPlusApi == null || outputFileOptions.ColorUtils == null || outputFileOptions.IsEnabledMessageCompanion == null) {
            throw new IllegalArgumentException("The OutputFileOptions should assign before recording");
        }
        if (outputFileOptions.IsEnabledMessageCompanion != null) {
            contentValues = new ContentValues(outputFileOptions.IsEnabledMessageCompanion);
        } else {
            contentValues = new ContentValues();
        }
        Uri uriInsert = outputFileOptions.ColorUtils.insert(outputFileOptions.WakelockPlusApi, contentValues);
        this.IsEnabledMessageCompanion = uriInsert;
        if (uriInsert == null) {
            throw new IOException("Invalid Uri!");
        }
        try {
            if (Build.VERSION.SDK_INT < 26) {
                String strColorUtils = VideoUtil.ColorUtils(outputFileOptions.ColorUtils, this.IsEnabledMessageCompanion);
                Logger.IsEnabledMessage();
                mediaMuxerIsEnabledMessageCompanion = new MediaMuxer(strColorUtils, 0);
            } else {
                this.IPostMessageService_Parcel = outputFileOptions.ColorUtils.openFileDescriptor(this.IsEnabledMessageCompanion, "rw");
                ComponentDialog$$ExternalSyntheticApiModelOutline0.ToggleMessageCompanion();
                mediaMuxerIsEnabledMessageCompanion = ComponentDialog$$ExternalSyntheticApiModelOutline0.IsEnabledMessageCompanion(this.IPostMessageService_Parcel.getFileDescriptor(), 0);
            }
            return mediaMuxerIsEnabledMessageCompanion;
        } catch (IOException e) {
            this.IsEnabledMessageCompanion = null;
            throw e;
        }
    }

    private boolean IsEnabledMessageCompanion(int i) {
        ByteBuffer outputBuffer = this.ICustomTabsCallbackStub.getOutputBuffer(i);
        outputBuffer.position(this.WakelockPlusApiCompanion.offset);
        if (this.ICustomTabsServiceStub >= 0 && this.ITrustedWebActivityCallbackStub >= 0 && this.WakelockPlusApiCompanion.size > 0 && this.WakelockPlusApiCompanion.presentationTimeUs > 0) {
            try {
                synchronized (this.IEngagementSignalsCallbackStubProxy) {
                    if (!this.IEngagementSignalsCallbackStub.get()) {
                        Logger.IsEnabledMessage();
                        this.IEngagementSignalsCallbackStub.set(true);
                    }
                    this.IEngagementSignalsCallback_Parcel.writeSampleData(this.ICustomTabsServiceStub, outputBuffer, this.WakelockPlusApiCompanion);
                }
            } catch (Exception e) {
                int i2 = this.WakelockPlusApiCompanion.size;
                int i3 = this.WakelockPlusApiCompanion.offset;
                long j = this.WakelockPlusApiCompanion.presentationTimeUs;
                Logger.FlutterError();
                e.printStackTrace();
            }
        }
        this.ICustomTabsCallbackStub.releaseOutputBuffer(i, false);
        return (this.WakelockPlusApiCompanion.flags & 4) != 0;
    }

    final /* synthetic */ void IsEnabledMessage(final OutputFileOptions outputFileOptions, final Executor executor, final OnVideoSavedCallback onVideoSavedCallback) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            CameraXExecutors.ColorUtilsCompanion().execute(new Runnable() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.IsEnabledMessageCompanion.IsEnabledMessage(outputFileOptions, executor, onVideoSavedCallback);
                }
            });
            return;
        }
        Logger.IsEnabledMessage();
        this.IPostMessageServiceDefault.set(false);
        this.IEngagementSignalsCallbackStub.set(false);
        final VideoSavedListenerWrapper videoSavedListenerWrapper = new VideoSavedListenerWrapper(executor, onVideoSavedCallback);
        CameraInternal cameraInternalWakelockPlusApi = WakelockPlusApi();
        if (cameraInternalWakelockPlusApi == null) {
            StringBuilder sb = new StringBuilder("Not bound to a Camera [");
            sb.append(this);
            sb.append("]");
            videoSavedListenerWrapper.IsEnabledMessageCompanion(5, sb.toString(), null);
            return;
        }
        if (!this.IEngagementSignalsCallbackDefault.get()) {
            videoSavedListenerWrapper.IsEnabledMessageCompanion(3, "It is still in video recording!", null);
            return;
        }
        try {
            this.ICustomTabsCallback_Parcel.startRecording();
            final AtomicReference atomicReference = new AtomicReference();
            this.IPostMessageServiceStub = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda4
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                    return VideoCapture.ColorUtilsCompanion(atomicReference, completer);
                }
            });
            final CallbackToFutureAdapter.Completer completer = (CallbackToFutureAdapter.Completer) Preconditions.IsEnabledMessage((CallbackToFutureAdapter.Completer) atomicReference.get());
            this.IPostMessageServiceStub.addListener(new Runnable() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.ColorUtils.IsEnabledMessageCompanion();
                }
            }, CameraXExecutors.ColorUtilsCompanion());
            try {
                Logger.IsEnabledMessage();
                this.ColorUtils.start();
                Logger.IsEnabledMessage();
                this.ICustomTabsCallbackStub.start();
                try {
                    synchronized (this.IEngagementSignalsCallbackStubProxy) {
                        MediaMuxer mediaMuxerIsEnabledMessageCompanion = IsEnabledMessageCompanion(outputFileOptions);
                        this.IEngagementSignalsCallback_Parcel = mediaMuxerIsEnabledMessageCompanion;
                        Preconditions.IsEnabledMessage(mediaMuxerIsEnabledMessageCompanion);
                        this.IEngagementSignalsCallback_Parcel.setOrientationHint(cameraInternalWakelockPlusApi.WakelockPlusApi().FlutterError(((ImageOutputConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(0)));
                        Metadata metadata = outputFileOptions.FlutterError;
                        if (metadata != null && metadata.IsEnabledMessage != null) {
                            this.IEngagementSignalsCallback_Parcel.setLocation((float) metadata.IsEnabledMessage.getLatitude(), (float) metadata.IsEnabledMessage.getLongitude());
                        }
                    }
                    this.IEngagementSignalsCallback.set(false);
                    this.ICustomTabsService_Parcel.set(false);
                    this.IEngagementSignalsCallbackDefault.set(false);
                    this.IPostMessageService = true;
                    WakelockPlusApiCompanionExternalSyntheticLambda0();
                    this.ICustomTabsServiceDefault.post(new Runnable() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda6
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.IsEnabledMessage.ColorUtils(videoSavedListenerWrapper);
                        }
                    });
                    final String strWakelockPlusApiCodec = WakelockPlusApiCodec();
                    final Size size = this.Messages_gKt;
                    this.ITrustedWebActivityCallback.post(new Runnable() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoCapture videoCapture = this.IsEnabledMessageCompanion;
                            VideoCapture.OnVideoSavedCallback onVideoSavedCallback2 = videoSavedListenerWrapper;
                            CallbackToFutureAdapter.Completer completer2 = completer;
                            if (!videoCapture.IsEnabledMessage(onVideoSavedCallback2)) {
                                onVideoSavedCallback2.IsEnabledMessageCompanion(new VideoCapture.OutputFileResults(videoCapture.IsEnabledMessageCompanion));
                                videoCapture.IsEnabledMessageCompanion = null;
                            }
                            completer2.FlutterError((Object) null);
                        }
                    });
                } catch (IOException e) {
                    completer.FlutterError((Object) null);
                    videoSavedListenerWrapper.IsEnabledMessageCompanion(2, "MediaMuxer creation failed!", e);
                }
            } catch (IllegalStateException e2) {
                completer.FlutterError((Object) null);
                videoSavedListenerWrapper.IsEnabledMessageCompanion(1, "Audio/Video encoder start fail", e2);
            }
        } catch (IllegalStateException e3) {
            videoSavedListenerWrapper.IsEnabledMessageCompanion(1, "AudioRecorder start fail", e3);
        }
    }

    final void FlutterError(String str, Size size) {
        VideoCaptureConfig videoCaptureConfig = (VideoCaptureConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.ColorUtils.reset();
        this.ColorUtils.configure(IsEnabledMessageCompanion(videoCaptureConfig, size), (Surface) null, (MediaCrypto) null, 1);
        if (this.IsEnabledMessage != null) {
            IsEnabledMessage(false);
        }
        final Surface surfaceCreateInputSurface = this.ColorUtils.createInputSurface();
        this.IsEnabledMessage = surfaceCreateInputSurface;
        SessionConfig.Builder builderColorUtils = SessionConfig.Builder.ColorUtils(videoCaptureConfig);
        DeferrableSurface deferrableSurface = this.ICustomTabsServiceStubProxy;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
        }
        ImmediateSurface immediateSurface = new ImmediateSurface(this.IsEnabledMessage);
        this.ICustomTabsServiceStubProxy = immediateSurface;
        ListenableFuture listenableFutureColorUtils = Futures.ColorUtils(immediateSurface.WakelockPlusApiCompanioncodec2);
        Objects.requireNonNull(surfaceCreateInputSurface);
        listenableFutureColorUtils.addListener(new Runnable() { // from class: androidx.camera.core.VideoCapture$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                surfaceCreateInputSurface.release();
            }
        }, CameraXExecutors.ColorUtilsCompanion());
        DeferrableSurface deferrableSurface2 = this.ICustomTabsServiceStubProxy;
        builderColorUtils.WakelockPlusApi.add(deferrableSurface2);
        builderColorUtils.ColorUtilsCompanion.IsEnabledMessageCompanion.add(deferrableSurface2);
        builderColorUtils.ColorUtils.add(new SessionConfig.ErrorListener() { // from class: androidx.camera.core.VideoCapture.1
            final /* synthetic */ String ColorUtils;
            final /* synthetic */ Size FlutterError;

            AnonymousClass1(String str2, Size size2) {
                str = str2;
                size = size2;
            }

            @Override // androidx.camera.core.impl.SessionConfig.ErrorListener
            public void FlutterError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                if (VideoCapture.this.ColorUtilsCompanion(str)) {
                    VideoCapture.this.FlutterError(str, size);
                    VideoCapture.this._CREATION();
                }
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builderColorUtils.FlutterError();
        ColorUtils(size2, str2);
        this.ICustomTabsCallbackStub.reset();
        this.ICustomTabsCallbackStub.configure(Messages_gKt(), (Surface) null, (MediaCrypto) null, 1);
        AudioRecord audioRecord = this.ICustomTabsCallback_Parcel;
        if (audioRecord != null) {
            audioRecord.release();
        }
        AudioRecord audioRecordFlutterError = FlutterError(videoCaptureConfig);
        this.ICustomTabsCallback_Parcel = audioRecordFlutterError;
        if (audioRecordFlutterError == null) {
            Logger.FlutterError();
        }
        this.ITrustedWebActivityCallbackStub = -1;
        this.ICustomTabsServiceStub = -1;
        this.IPostMessageService = false;
    }
}
