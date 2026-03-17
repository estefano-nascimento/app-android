package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Rational;
import android.util.Size;
import androidx.arch.core.util.Function;
import androidx.camera.core.ForwardingImageProxy;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageSaver;
import androidx.camera.core.impl.CameraCaptureCallback;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraCaptureMetaData;
import androidx.camera.core.impl.CameraCaptureResult;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInfoInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CaptureBundle;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.CaptureProcessor;
import androidx.camera.core.impl.CaptureStage;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.ConfigProvider;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageCaptureConfig;
import androidx.camera.core.impl.ImageInputConfig;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.ImmediateSurface;
import androidx.camera.core.impl.MutableConfig;
import androidx.camera.core.impl.MutableOptionsBundle;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.ReadableConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.CameraOrientationUtil;
import androidx.camera.core.impl.utils.Exif;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.AsyncFunction;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.FutureChain;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.IoConfig;
import androidx.camera.core.internal.TargetConfig;
import androidx.camera.core.internal.YuvToJpegProcessor;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import androidx.camera.core.internal.compat.quirk.UseTorchAsFlashQuirk;
import androidx.camera.core.internal.compat.workaround.ExifRotationAvailability;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.util.Preconditions;
import com.dynatrace.android.agent.Global;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageCapture extends UseCase {
    public static final Defaults ColorUtilsCompanion = new Defaults();
    final boolean ColorUtils;
    final Executor FlutterError;
    private CaptureBundle ICustomTabsCallbackDefault;
    private final ImageReaderProxy.OnImageAvailableListener ICustomTabsCallbackStub;
    private DeferrableSurface ICustomTabsCallbackStubProxy;
    private CaptureConfig ICustomTabsCallback_Parcel;
    private final int ICustomTabsService;
    private CaptureProcessor ICustomTabsServiceDefault;
    private int ICustomTabsServiceStub;
    private ImageCaptureRequestProcessor ICustomTabsServiceStubProxy;
    private int ICustomTabsService_Parcel;
    private ExecutorService IEngagementSignalsCallback;
    private final AtomicReference<Integer> IEngagementSignalsCallbackDefault;
    private boolean IEngagementSignalsCallbackStub;
    private CameraCaptureCallback IEngagementSignalsCallbackStubProxy;
    private boolean IEngagementSignalsCallback_Parcel;
    Rational IsEnabledMessage;
    SafeCloseImageReaderProxy IsEnabledMessageCompanion;
    final CaptureCallbackChecker ToggleMessage;
    final Executor ToggleMessageCompanion;
    SessionConfig.Builder WakelockPlusApi;
    ProcessingImageReader WakelockPlusApiCompanion;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CaptureMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FlashMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ImageCaptureError {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Metadata {
        private boolean ColorUtils = false;
        Location ColorUtilsCompanion;
        boolean FlutterError;
        boolean IsEnabledMessageCompanion;
    }

    public static abstract class OnImageCapturedCallback {
        public void FlutterError(ImageCaptureException imageCaptureException) {
        }

        public void IsEnabledMessage(ImageProxy imageProxy) {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnImageSavedCallback {
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class OutputFileOptions {
        final ContentResolver ColorUtils;
        final OutputStream ColorUtilsCompanion;
        final ContentValues FlutterError;
        final File IsEnabledMessage;
        final Metadata IsEnabledMessageCompanion;
        final Uri WakelockPlusApiCompanion;

        public static final class Builder {
        }
    }

    static /* synthetic */ void FlutterError() {
    }

    static /* synthetic */ Void IsEnabledMessage() {
        return null;
    }

    static /* synthetic */ Void IsEnabledMessageCompanion() {
        return null;
    }

    static /* synthetic */ Void Messages_gKt() {
        return null;
    }

    static /* synthetic */ void ToggleMessageCompanion() {
    }

    static /* synthetic */ void IsEnabledMessageCompanion(ImageReaderProxy imageReaderProxy) {
        try {
            ImageProxy imageProxyIsEnabledMessage = imageReaderProxy.IsEnabledMessage();
            if (imageProxyIsEnabledMessage != null) {
                imageProxyIsEnabledMessage.close();
            }
        } catch (IllegalStateException unused) {
        }
    }

    ImageCapture(ImageCaptureConfig imageCaptureConfig) {
        super(imageCaptureConfig);
        this.ToggleMessage = new CaptureCallbackChecker();
        this.ICustomTabsCallbackStub = new ImageReaderProxy.OnImageAvailableListener() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda0
            @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
            public final void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy) {
                ImageCapture.IsEnabledMessageCompanion(imageReaderProxy);
            }
        };
        this.IEngagementSignalsCallbackDefault = new AtomicReference<>(null);
        this.ICustomTabsService_Parcel = -1;
        this.IsEnabledMessage = null;
        this.IEngagementSignalsCallbackStub = false;
        this.IEngagementSignalsCallback_Parcel = false;
        ImageCaptureConfig imageCaptureConfig2 = (ImageCaptureConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (imageCaptureConfig2.ColorUtils(ImageCaptureConfig.ColorUtilsCompanion)) {
            this.ICustomTabsService = ((Integer) ReadableConfig.CC.ColorUtilsCompanion(imageCaptureConfig2, ImageCaptureConfig.ColorUtilsCompanion)).intValue();
        } else {
            this.ICustomTabsService = 1;
        }
        Executor executor = (Executor) Preconditions.IsEnabledMessage((Executor) imageCaptureConfig2.IsEnabledMessageCompanion(ImageCaptureConfig.k_, CameraXExecutors.IsEnabledMessageCompanion()));
        this.FlutterError = executor;
        this.ToggleMessageCompanion = CameraXExecutors.IsEnabledMessageCompanion(executor);
        if (this.ICustomTabsService == 0) {
            this.ColorUtils = true;
        } else {
            this.ColorUtils = false;
        }
    }

    private SessionConfig.Builder FlutterError(final String str, final ImageCaptureConfig imageCaptureConfig, final Size size) {
        CaptureProcessor captureProcessor;
        int i;
        Threads.FlutterError();
        SessionConfig.Builder builderColorUtils = SessionConfig.Builder.ColorUtils(imageCaptureConfig);
        builderColorUtils.ColorUtilsCompanion.IsEnabledMessageCompanion(this.ToggleMessage);
        final YuvToJpegProcessor yuvToJpegProcessor = null;
        if (((ImageReaderProxyProvider) imageCaptureConfig.IsEnabledMessageCompanion(ImageCaptureConfig.WakelockPlusApi, (Object) null)) != null) {
            ImageReaderProxyProvider imageReaderProxyProvider = (ImageReaderProxyProvider) imageCaptureConfig.IsEnabledMessageCompanion(ImageCaptureConfig.WakelockPlusApi, (Object) null);
            size.getWidth();
            size.getHeight();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion();
            this.IsEnabledMessageCompanion = new SafeCloseImageReaderProxy(imageReaderProxyProvider.IsEnabledMessageCompanion());
            this.IEngagementSignalsCallbackStubProxy = new CameraCaptureCallback() { // from class: androidx.camera.core.ImageCapture.1
                AnonymousClass1() {
                }
            };
        } else {
            CaptureProcessor captureProcessor2 = this.ICustomTabsServiceDefault;
            if (captureProcessor2 == null && !this.IEngagementSignalsCallbackStub) {
                MetadataImageReader metadataImageReader = new MetadataImageReader(size.getWidth(), size.getHeight(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion(), 2);
                this.IEngagementSignalsCallbackStubProxy = metadataImageReader.IsEnabledMessage;
                this.IsEnabledMessageCompanion = new SafeCloseImageReaderProxy(metadataImageReader);
            } else {
                int iWakelockPlusApiCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion();
                int iWakelockPlusApiCompanion2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion();
                if (this.IEngagementSignalsCallbackStub) {
                    Preconditions.IsEnabledMessage(this.ICustomTabsServiceDefault == null, "CaptureProcessor should not be set if software JPEG is to be used.");
                    if (Build.VERSION.SDK_INT >= 26) {
                        Logger.IsEnabledMessage();
                        yuvToJpegProcessor = new YuvToJpegProcessor(CoroutineDebuggingKt(), this.ICustomTabsServiceStub);
                        i = 256;
                        captureProcessor = yuvToJpegProcessor;
                    } else {
                        throw new IllegalStateException("Software JPEG only supported on API 26+");
                    }
                } else {
                    captureProcessor = captureProcessor2;
                    i = iWakelockPlusApiCompanion2;
                }
                ProcessingImageReader processingImageReader = new ProcessingImageReader(size.getWidth(), size.getHeight(), iWakelockPlusApiCompanion, this.ICustomTabsServiceStub, this.IEngagementSignalsCallback, FlutterError(CaptureBundles.IsEnabledMessage()), captureProcessor, i);
                this.WakelockPlusApiCompanion = processingImageReader;
                this.IEngagementSignalsCallbackStubProxy = processingImageReader.ToggleMessageCompanion();
                this.IsEnabledMessageCompanion = new SafeCloseImageReaderProxy(this.WakelockPlusApiCompanion);
                if (yuvToJpegProcessor != null) {
                    this.WakelockPlusApiCompanion.ToggleMessage().addListener(new Runnable() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda17
                        @Override // java.lang.Runnable
                        public final void run() {
                            ImageCapture.ColorUtils(yuvToJpegProcessor);
                        }
                    }, CameraXExecutors.FlutterError());
                }
            }
        }
        this.ICustomTabsServiceStubProxy = new ImageCaptureRequestProcessor(new ImageCaptureRequestProcessor.ImageCaptor() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda18
            @Override // androidx.camera.core.ImageCapture.ImageCaptureRequestProcessor.ImageCaptor
            public final ListenableFuture ColorUtilsCompanion(final ImageCapture.ImageCaptureRequest imageCaptureRequest) {
                final ImageCapture imageCapture = this.FlutterError;
                return CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda8
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                        return imageCapture.FlutterError(imageCaptureRequest, completer);
                    }
                });
            }
        });
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.ICustomTabsCallbackStub, CameraXExecutors.ColorUtilsCompanion());
        SafeCloseImageReaderProxy safeCloseImageReaderProxy = this.IsEnabledMessageCompanion;
        DeferrableSurface deferrableSurface = this.ICustomTabsCallbackStubProxy;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
        }
        ImmediateSurface immediateSurface = new ImmediateSurface(this.IsEnabledMessageCompanion.Messages_gKt());
        this.ICustomTabsCallbackStubProxy = immediateSurface;
        ListenableFuture listenableFutureColorUtils = Futures.ColorUtils(immediateSurface.WakelockPlusApiCompanioncodec2);
        Objects.requireNonNull(safeCloseImageReaderProxy);
        listenableFutureColorUtils.addListener(new ImageAnalysis$$ExternalSyntheticLambda0(safeCloseImageReaderProxy), CameraXExecutors.ColorUtilsCompanion());
        builderColorUtils.WakelockPlusApi.add(this.ICustomTabsCallbackStubProxy);
        builderColorUtils.ColorUtils.add(new SessionConfig.ErrorListener() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda19
            @Override // androidx.camera.core.impl.SessionConfig.ErrorListener
            public final void FlutterError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(str, imageCaptureConfig, size);
            }
        });
        return builderColorUtils;
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$1 */
    class AnonymousClass1 extends CameraCaptureCallback {
        AnonymousClass1() {
        }
    }

    static /* synthetic */ void ColorUtils(YuvToJpegProcessor yuvToJpegProcessor) {
        if (Build.VERSION.SDK_INT >= 26) {
            synchronized (yuvToJpegProcessor.FlutterError) {
                if (!yuvToJpegProcessor.ColorUtils) {
                    yuvToJpegProcessor.ColorUtils = true;
                    if (yuvToJpegProcessor.ColorUtilsCompanion == 0 && yuvToJpegProcessor.IsEnabledMessageCompanion != null) {
                        Logger.ColorUtilsCompanion();
                        yuvToJpegProcessor.IsEnabledMessageCompanion.close();
                    } else {
                        Logger.ColorUtilsCompanion();
                    }
                }
            }
        }
    }

    @Override // androidx.camera.core.UseCase
    public final UseCaseConfig<?> ColorUtils(boolean z, UseCaseConfigFactory useCaseConfigFactory) {
        Config configColorUtilsCompanion = useCaseConfigFactory.ColorUtilsCompanion(UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE);
        if (z) {
            configColorUtilsCompanion = Config.CC.IsEnabledMessageCompanion(configColorUtilsCompanion, Defaults.IsEnabledMessageCompanion());
        }
        if (configColorUtilsCompanion == null) {
            return null;
        }
        return Builder.FlutterError(configColorUtilsCompanion).ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.UseCase
    public final UseCaseConfig.Builder<?, ?, ?> ColorUtils(Config config) {
        return Builder.FlutterError(config);
    }

    @Override // androidx.camera.core.UseCase
    final UseCaseConfig<?> IsEnabledMessage(CameraInfoInternal cameraInfoInternal, UseCaseConfig.Builder<?, ?, ?> builder) {
        boolean z;
        boolean zColorUtilsCompanion = cameraInfoInternal.ColorUtils().ColorUtilsCompanion(SoftwareJpegEncodingPreferredQuirk.class);
        Boolean bool = Boolean.TRUE;
        if (zColorUtilsCompanion) {
            if (!((Boolean) builder.IsEnabledMessage().IsEnabledMessageCompanion(ImageCaptureConfig.WakelockPlusApiCompanion, bool)).booleanValue()) {
                Logger.IsEnabledMessageCompanion();
            } else {
                Logger.IsEnabledMessage();
                builder.IsEnabledMessage().FlutterError(ImageCaptureConfig.WakelockPlusApiCompanion, bool);
            }
        }
        MutableConfig mutableConfigIsEnabledMessage = builder.IsEnabledMessage();
        Config.Option<Boolean> option = ImageCaptureConfig.WakelockPlusApiCompanion;
        Boolean bool2 = Boolean.FALSE;
        if (((Boolean) mutableConfigIsEnabledMessage.IsEnabledMessageCompanion(option, bool2)).booleanValue()) {
            if (Build.VERSION.SDK_INT < 26) {
                Logger.IsEnabledMessageCompanion();
                z = false;
            } else {
                z = true;
            }
            Integer num = (Integer) mutableConfigIsEnabledMessage.IsEnabledMessageCompanion(ImageCaptureConfig.IsEnabledMessage, (Object) null);
            if (num != null && num.intValue() != 256) {
                Logger.IsEnabledMessageCompanion();
                z = false;
            }
            if (mutableConfigIsEnabledMessage.IsEnabledMessageCompanion(ImageCaptureConfig.FlutterError, (Object) null) != null) {
                Logger.IsEnabledMessageCompanion();
                z = false;
            }
            if (!z) {
                Logger.IsEnabledMessageCompanion();
                mutableConfigIsEnabledMessage.FlutterError(ImageCaptureConfig.WakelockPlusApiCompanion, bool2);
            }
        } else {
            z = false;
        }
        Integer num2 = (Integer) builder.IsEnabledMessage().IsEnabledMessageCompanion(ImageCaptureConfig.IsEnabledMessage, (Object) null);
        if (num2 != null) {
            Preconditions.FlutterError(builder.IsEnabledMessage().IsEnabledMessageCompanion(ImageCaptureConfig.FlutterError, (Object) null) == null, "Cannot set buffer format with CaptureProcessor defined.");
            builder.IsEnabledMessage().FlutterError(ImageInputConfig.a_, Integer.valueOf(z ? 35 : num2.intValue()));
        } else if (builder.IsEnabledMessage().IsEnabledMessageCompanion(ImageCaptureConfig.FlutterError, (Object) null) != null || z) {
            builder.IsEnabledMessage().FlutterError(ImageInputConfig.a_, 35);
        } else {
            builder.IsEnabledMessage().FlutterError(ImageInputConfig.a_, 256);
        }
        Preconditions.FlutterError(((Integer) builder.IsEnabledMessage().IsEnabledMessageCompanion((Config.Option<int>) ImageCaptureConfig.ToggleMessageCompanion, 2)).intValue() > 0, "Maximum outstanding image count must be at least 1");
        return builder.ColorUtilsCompanion();
    }

    @Override // androidx.camera.core.UseCase
    protected final void ToggleMessage() {
        ICustomTabsCallbackStubProxy();
    }

    private int ICustomTabsCallbackStub() {
        int iIntValue;
        synchronized (this.IEngagementSignalsCallbackDefault) {
            iIntValue = this.ICustomTabsService_Parcel;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((ImageCaptureConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).IsEnabledMessageCompanion((Config.Option) ImageCaptureConfig.IsEnabledMessageCompanion, (Object) 2)).intValue();
            }
        }
        return iIntValue;
    }

    public final void FlutterError(final Executor executor, final OnImageCapturedCallback onImageCapturedCallback) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            CameraXExecutors.ColorUtilsCompanion().execute(new Runnable() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.IsEnabledMessage.FlutterError(executor, onImageCapturedCallback);
                }
            });
        } else {
            IsEnabledMessageCompanion(executor, onImageCapturedCallback);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$2 */
    class AnonymousClass2 implements ImageSaver.OnImageSavedCallback {
        final /* synthetic */ OnImageSavedCallback ColorUtils;

        AnonymousClass2(OnImageSavedCallback onImageSavedCallback) {
            onImageSavedCallback = onImageSavedCallback;
        }

        @Override // androidx.camera.core.ImageSaver.OnImageSavedCallback
        public final void IsEnabledMessage(ImageSaver.SaveError saveError, String str, Throwable th) {
            new ImageCaptureException(AnonymousClass9.ColorUtils[saveError.ordinal()] != 1 ? 0 : 1, str, th);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$9 */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[ImageSaver.SaveError.values().length];
            ColorUtils = iArr;
            try {
                iArr[ImageSaver.SaveError.FILE_IO_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$3 */
    class AnonymousClass3 extends OnImageCapturedCallback {
        final /* synthetic */ OutputFileOptions ColorUtils;
        final /* synthetic */ ImageSaver.OnImageSavedCallback ColorUtilsCompanion;
        final /* synthetic */ Executor FlutterError;
        final /* synthetic */ OnImageSavedCallback IsEnabledMessageCompanion;

        @Override // androidx.camera.core.ImageCapture.OnImageCapturedCallback
        public final void FlutterError(ImageCaptureException imageCaptureException) {
        }

        AnonymousClass3(OutputFileOptions outputFileOptions, Executor executor, ImageSaver.OnImageSavedCallback onImageSavedCallback, OnImageSavedCallback onImageSavedCallback2) {
            outputFileOptions = outputFileOptions;
            executor = executor;
            onImageSavedCallback = onImageSavedCallback;
            onImageSavedCallback = onImageSavedCallback2;
        }

        @Override // androidx.camera.core.ImageCapture.OnImageCapturedCallback
        public final void IsEnabledMessage(ImageProxy imageProxy) {
            ImageCapture.this.FlutterError.execute(new ImageSaver(imageProxy, outputFileOptions, imageProxy.IsEnabledMessage().IsEnabledMessageCompanion(), executor, ImageCapture.this.ToggleMessageCompanion, onImageSavedCallback));
        }
    }

    @Override // androidx.camera.core.UseCase
    public final void WakelockPlusApiCompanion() {
        ICustomTabsCallbackDefault();
    }

    private void ICustomTabsCallbackDefault() {
        ImageCaptureRequest imageCaptureRequest;
        ListenableFuture<ImageProxy> listenableFuture;
        ArrayList arrayList;
        CameraClosedException cameraClosedException = new CameraClosedException("Camera is closed.");
        ImageCaptureRequestProcessor imageCaptureRequestProcessor = this.ICustomTabsServiceStubProxy;
        synchronized (imageCaptureRequestProcessor.IsEnabledMessageCompanion) {
            imageCaptureRequest = imageCaptureRequestProcessor.ColorUtils;
            imageCaptureRequestProcessor.ColorUtils = null;
            listenableFuture = imageCaptureRequestProcessor.FlutterError;
            imageCaptureRequestProcessor.FlutterError = null;
            arrayList = new ArrayList(imageCaptureRequestProcessor.IsEnabledMessage);
            imageCaptureRequestProcessor.IsEnabledMessage.clear();
        }
        if (imageCaptureRequest != null && listenableFuture != null) {
            imageCaptureRequest.IsEnabledMessageCompanion(3, cameraClosedException.getMessage(), cameraClosedException);
            listenableFuture.cancel(true);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ImageCaptureRequest) it.next()).IsEnabledMessageCompanion(3, cameraClosedException.getMessage(), cameraClosedException);
        }
    }

    final void IsEnabledMessageCompanion(Executor executor, final OnImageCapturedCallback onImageCapturedCallback) {
        CameraInternal cameraInternalWakelockPlusApi = WakelockPlusApi();
        if (cameraInternalWakelockPlusApi == null) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    ImageCapture imageCapture = this.IsEnabledMessage;
                    ImageCapture.OnImageCapturedCallback onImageCapturedCallback2 = onImageCapturedCallback;
                    StringBuilder sb = new StringBuilder("Not bound to a valid Camera [");
                    sb.append(imageCapture);
                    sb.append("]");
                    onImageCapturedCallback2.FlutterError(new ImageCaptureException(4, sb.toString(), null));
                }
            });
            return;
        }
        ImageCaptureRequestProcessor imageCaptureRequestProcessor = this.ICustomTabsServiceStubProxy;
        ImageCaptureRequest imageCaptureRequest = new ImageCaptureRequest(cameraInternalWakelockPlusApi.WakelockPlusApi().FlutterError(((ImageOutputConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(0)), CoroutineDebuggingKt(), this.IsEnabledMessage, this._CREATION, executor, onImageCapturedCallback);
        synchronized (imageCaptureRequestProcessor.IsEnabledMessageCompanion) {
            imageCaptureRequestProcessor.IsEnabledMessage.offer(imageCaptureRequest);
            Integer.valueOf(imageCaptureRequestProcessor.ColorUtils != null ? 1 : 0);
            Integer.valueOf(imageCaptureRequestProcessor.IsEnabledMessage.size());
            Logger.ColorUtilsCompanion();
            imageCaptureRequestProcessor.IsEnabledMessage();
        }
    }

    private void ICustomTabsCallbackStubProxy() {
        synchronized (this.IEngagementSignalsCallbackDefault) {
            if (this.IEngagementSignalsCallbackDefault.get() != null) {
                return;
            }
            WakelockPlusApiCompanionExternalSyntheticLambda1().IsEnabledMessage(ICustomTabsCallbackStub());
        }
    }

    private int CoroutineDebuggingKt() {
        int i = this.ICustomTabsService;
        if (i == 0) {
            return 100;
        }
        if (i == 1) {
            return 95;
        }
        StringBuilder sb = new StringBuilder("CaptureMode ");
        sb.append(this.ICustomTabsService);
        sb.append(" is invalid");
        throw new IllegalStateException(sb.toString());
    }

    final /* synthetic */ Object FlutterError(final ImageCaptureRequest imageCaptureRequest, final CallbackToFutureAdapter.Completer completer) throws Exception {
        this.IsEnabledMessageCompanion.IsEnabledMessage(new ImageReaderProxy.OnImageAvailableListener() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda2
            @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
            public final void ColorUtilsCompanion(ImageReaderProxy imageReaderProxy) {
                ImageCapture.ColorUtilsCompanion(completer, imageReaderProxy);
            }
        }, CameraXExecutors.ColorUtilsCompanion());
        TakePictureState takePictureState = new TakePictureState();
        final FutureChain futureChain = (FutureChain) Futures.ColorUtils(FutureChain.IsEnabledMessageCompanion(IsEnabledMessageCompanion(takePictureState)), new AsyncFunction() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda3
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final ListenableFuture IsEnabledMessage(Object obj) {
                return this.ColorUtils.ColorUtilsCompanion(imageCaptureRequest);
            }
        }, this.IEngagementSignalsCallback);
        Futures.ColorUtils(futureChain, new FutureCallback<Void>() { // from class: androidx.camera.core.ImageCapture.4
            final /* synthetic */ TakePictureState IsEnabledMessage;
            final /* synthetic */ CallbackToFutureAdapter.Completer IsEnabledMessageCompanion;

            AnonymousClass4(TakePictureState takePictureState2, final CallbackToFutureAdapter.Completer completer2) {
                takePictureState = takePictureState2;
                completer = completer2;
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
                ImageCapture.this.ColorUtils(takePictureState);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                ImageCapture.this.ColorUtils(takePictureState);
                completer.FlutterError(th);
            }
        }, this.IEngagementSignalsCallback);
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                futureChain.cancel(true);
            }
        };
        Executor executorFlutterError = CameraXExecutors.FlutterError();
        ResolvableFuture<Void> resolvableFuture = completer2.IsEnabledMessage;
        if (resolvableFuture == null) {
            return "takePictureInternal";
        }
        resolvableFuture.addListener(runnable, executorFlutterError);
        return "takePictureInternal";
    }

    static /* synthetic */ void ColorUtilsCompanion(CallbackToFutureAdapter.Completer completer, ImageReaderProxy imageReaderProxy) {
        try {
            ImageProxy imageProxyIsEnabledMessage = imageReaderProxy.IsEnabledMessage();
            if (imageProxyIsEnabledMessage != null) {
                if (completer.FlutterError(imageProxyIsEnabledMessage)) {
                    return;
                }
                imageProxyIsEnabledMessage.close();
                return;
            }
            completer.FlutterError((Throwable) new IllegalStateException("Unable to acquire image"));
        } catch (IllegalStateException e) {
            completer.FlutterError((Throwable) e);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$4 */
    class AnonymousClass4 implements FutureCallback<Void> {
        final /* synthetic */ TakePictureState IsEnabledMessage;
        final /* synthetic */ CallbackToFutureAdapter.Completer IsEnabledMessageCompanion;

        AnonymousClass4(TakePictureState takePictureState2, final CallbackToFutureAdapter.Completer completer2) {
            takePictureState = takePictureState2;
            completer = completer2;
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public final /* synthetic */ void IsEnabledMessageCompanion(Void r2) {
            ImageCapture.this.ColorUtils(takePictureState);
        }

        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
        public final void FlutterError(Throwable th) {
            ImageCapture.this.ColorUtils(takePictureState);
            completer.FlutterError(th);
        }
    }

    static class ImageCaptureRequestProcessor implements ForwardingImageProxy.OnImageCloseListener {
        private final ImageCaptor WakelockPlusApiCompanion;
        final Deque<ImageCaptureRequest> IsEnabledMessage = new ArrayDeque();
        ImageCaptureRequest ColorUtils = null;
        ListenableFuture<ImageProxy> FlutterError = null;
        int ColorUtilsCompanion = 0;
        final Object IsEnabledMessageCompanion = new Object();
        private final int ToggleMessageCompanion = 2;

        interface ImageCaptor {
            ListenableFuture<ImageProxy> ColorUtilsCompanion(ImageCaptureRequest imageCaptureRequest);
        }

        ImageCaptureRequestProcessor(ImageCaptor imageCaptor) {
            this.WakelockPlusApiCompanion = imageCaptor;
        }

        @Override // androidx.camera.core.ForwardingImageProxy.OnImageCloseListener
        public final void ColorUtilsCompanion(ImageProxy imageProxy) {
            synchronized (this.IsEnabledMessageCompanion) {
                this.ColorUtilsCompanion--;
                IsEnabledMessage();
            }
        }

        final void IsEnabledMessage() {
            synchronized (this.IsEnabledMessageCompanion) {
                if (this.ColorUtils != null) {
                    return;
                }
                if (this.ColorUtilsCompanion >= this.ToggleMessageCompanion) {
                    Logger.IsEnabledMessageCompanion();
                    return;
                }
                ImageCaptureRequest imageCaptureRequestPoll = this.IsEnabledMessage.poll();
                if (imageCaptureRequestPoll == null) {
                    return;
                }
                this.ColorUtils = imageCaptureRequestPoll;
                ListenableFuture<ImageProxy> listenableFutureColorUtilsCompanion = this.WakelockPlusApiCompanion.ColorUtilsCompanion(imageCaptureRequestPoll);
                this.FlutterError = listenableFutureColorUtilsCompanion;
                Futures.ColorUtils(listenableFutureColorUtilsCompanion, new FutureCallback<ImageProxy>() { // from class: androidx.camera.core.ImageCapture.ImageCaptureRequestProcessor.1
                    final /* synthetic */ ImageCaptureRequest IsEnabledMessage;

                    AnonymousClass1(ImageCaptureRequest imageCaptureRequestPoll2) {
                        imageCaptureRequest = imageCaptureRequestPoll2;
                    }

                    @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                    public final /* synthetic */ void IsEnabledMessageCompanion(ImageProxy imageProxy) {
                        Size size;
                        int iColorUtilsCompanion;
                        ImageProxy imageProxy2 = imageProxy;
                        synchronized (ImageCaptureRequestProcessor.this.IsEnabledMessageCompanion) {
                            Preconditions.IsEnabledMessage(imageProxy2);
                            SingleCloseImageProxy singleCloseImageProxy = new SingleCloseImageProxy(imageProxy2);
                            ImageCaptureRequestProcessor imageCaptureRequestProcessor = ImageCaptureRequestProcessor.this;
                            synchronized (singleCloseImageProxy) {
                                singleCloseImageProxy.FlutterError.add(imageCaptureRequestProcessor);
                            }
                            ImageCaptureRequestProcessor.this.ColorUtilsCompanion++;
                            final ImageCaptureRequest imageCaptureRequest = imageCaptureRequest;
                            if (!imageCaptureRequest.FlutterError.compareAndSet(false, true)) {
                                singleCloseImageProxy.close();
                            } else {
                                new ExifRotationAvailability();
                                if (ExifRotationAvailability.ColorUtilsCompanion(singleCloseImageProxy)) {
                                    try {
                                        ByteBuffer byteBufferIsEnabledMessage = singleCloseImageProxy.FlutterError()[0].IsEnabledMessage();
                                        byteBufferIsEnabledMessage.rewind();
                                        byte[] bArr = new byte[byteBufferIsEnabledMessage.capacity()];
                                        byteBufferIsEnabledMessage.get(bArr);
                                        Exif exifIsEnabledMessage = Exif.IsEnabledMessage(new ByteArrayInputStream(bArr));
                                        byteBufferIsEnabledMessage.rewind();
                                        size = new Size(exifIsEnabledMessage.FlutterError.IsEnabledMessage("ImageWidth", 0), exifIsEnabledMessage.FlutterError.IsEnabledMessage("ImageLength", 0));
                                        iColorUtilsCompanion = exifIsEnabledMessage.ColorUtilsCompanion();
                                    } catch (IOException e) {
                                        imageCaptureRequest.IsEnabledMessageCompanion(1, "Unable to parse JPEG exif", e);
                                        singleCloseImageProxy.close();
                                    }
                                } else {
                                    size = new Size(singleCloseImageProxy.ToggleMessage(), singleCloseImageProxy.IsEnabledMessageCompanion());
                                    iColorUtilsCompanion = imageCaptureRequest.IsEnabledMessage;
                                }
                                final SettableImageProxy settableImageProxy = new SettableImageProxy(singleCloseImageProxy, size, ImmutableImageInfo.FlutterError(singleCloseImageProxy.IsEnabledMessage().ColorUtils(), singleCloseImageProxy.IsEnabledMessage().FlutterError(), iColorUtilsCompanion));
                                Rect rect = imageCaptureRequest.ToggleMessageCompanion;
                                if (rect != null) {
                                    int i = imageCaptureRequest.IsEnabledMessage;
                                    Matrix matrix = new Matrix();
                                    matrix.setRotate(iColorUtilsCompanion - i);
                                    float[] fArrColorUtils = ImageUtil.ColorUtils(size);
                                    matrix.mapPoints(fArrColorUtils);
                                    matrix.postTranslate(-ImageUtil.IsEnabledMessageCompanion(fArrColorUtils[0], fArrColorUtils[2], fArrColorUtils[4], fArrColorUtils[6]), -ImageUtil.IsEnabledMessageCompanion(fArrColorUtils[1], fArrColorUtils[3], fArrColorUtils[5], fArrColorUtils[7]));
                                    matrix.invert(matrix);
                                    RectF rectF = new RectF();
                                    matrix.mapRect(rectF, new RectF(rect));
                                    rectF.sort();
                                    Rect rect2 = new Rect();
                                    rectF.round(rect2);
                                    settableImageProxy.ColorUtils(rect2);
                                } else {
                                    Rational rational = imageCaptureRequest.WakelockPlusApiCompanion;
                                    if (rational != null) {
                                        if (iColorUtilsCompanion % 180 != 0) {
                                            rational = new Rational(imageCaptureRequest.WakelockPlusApiCompanion.getDenominator(), imageCaptureRequest.WakelockPlusApiCompanion.getNumerator());
                                        }
                                        Size size2 = new Size(settableImageProxy.ToggleMessage(), settableImageProxy.IsEnabledMessageCompanion());
                                        if (ImageUtil.FlutterError(size2, rational)) {
                                            settableImageProxy.ColorUtils(ImageUtil.ColorUtilsCompanion(size2, rational));
                                        }
                                    }
                                }
                                try {
                                    imageCaptureRequest.ColorUtils.execute(new Runnable() { // from class: androidx.camera.core.ImageCapture$ImageCaptureRequest$$ExternalSyntheticLambda1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ImageCapture.ImageCaptureRequest imageCaptureRequest2 = imageCaptureRequest;
                                            imageCaptureRequest2.ColorUtilsCompanion.IsEnabledMessage(settableImageProxy);
                                        }
                                    });
                                } catch (RejectedExecutionException unused) {
                                    Logger.FlutterError();
                                    singleCloseImageProxy.close();
                                }
                            }
                            ImageCaptureRequestProcessor.this.ColorUtils = null;
                            ImageCaptureRequestProcessor.this.FlutterError = null;
                            ImageCaptureRequestProcessor.this.IsEnabledMessage();
                        }
                    }

                    @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                    public final void FlutterError(Throwable th) {
                        synchronized (ImageCaptureRequestProcessor.this.IsEnabledMessageCompanion) {
                            if (!(th instanceof CancellationException)) {
                                imageCaptureRequest.IsEnabledMessageCompanion(ImageCapture.FlutterError(th), th != null ? th.getMessage() : "Unknown error", th);
                                ImageCaptureRequestProcessor.this.ColorUtils = null;
                                ImageCaptureRequestProcessor.this.FlutterError = null;
                                ImageCaptureRequestProcessor.this.IsEnabledMessage();
                            } else {
                                ImageCaptureRequestProcessor.this.ColorUtils = null;
                                ImageCaptureRequestProcessor.this.FlutterError = null;
                                ImageCaptureRequestProcessor.this.IsEnabledMessage();
                            }
                        }
                    }
                }, CameraXExecutors.FlutterError());
            }
        }

        /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$ImageCaptureRequestProcessor$1 */
        class AnonymousClass1 implements FutureCallback<ImageProxy> {
            final /* synthetic */ ImageCaptureRequest IsEnabledMessage;

            AnonymousClass1(ImageCaptureRequest imageCaptureRequestPoll2) {
                imageCaptureRequest = imageCaptureRequestPoll2;
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final /* synthetic */ void IsEnabledMessageCompanion(ImageProxy imageProxy) {
                Size size;
                int iColorUtilsCompanion;
                ImageProxy imageProxy2 = imageProxy;
                synchronized (ImageCaptureRequestProcessor.this.IsEnabledMessageCompanion) {
                    Preconditions.IsEnabledMessage(imageProxy2);
                    SingleCloseImageProxy singleCloseImageProxy = new SingleCloseImageProxy(imageProxy2);
                    ImageCaptureRequestProcessor imageCaptureRequestProcessor = ImageCaptureRequestProcessor.this;
                    synchronized (singleCloseImageProxy) {
                        singleCloseImageProxy.FlutterError.add(imageCaptureRequestProcessor);
                    }
                    ImageCaptureRequestProcessor.this.ColorUtilsCompanion++;
                    final ImageCaptureRequest imageCaptureRequest = imageCaptureRequest;
                    if (!imageCaptureRequest.FlutterError.compareAndSet(false, true)) {
                        singleCloseImageProxy.close();
                    } else {
                        new ExifRotationAvailability();
                        if (ExifRotationAvailability.ColorUtilsCompanion(singleCloseImageProxy)) {
                            try {
                                ByteBuffer byteBufferIsEnabledMessage = singleCloseImageProxy.FlutterError()[0].IsEnabledMessage();
                                byteBufferIsEnabledMessage.rewind();
                                byte[] bArr = new byte[byteBufferIsEnabledMessage.capacity()];
                                byteBufferIsEnabledMessage.get(bArr);
                                Exif exifIsEnabledMessage = Exif.IsEnabledMessage(new ByteArrayInputStream(bArr));
                                byteBufferIsEnabledMessage.rewind();
                                size = new Size(exifIsEnabledMessage.FlutterError.IsEnabledMessage("ImageWidth", 0), exifIsEnabledMessage.FlutterError.IsEnabledMessage("ImageLength", 0));
                                iColorUtilsCompanion = exifIsEnabledMessage.ColorUtilsCompanion();
                            } catch (IOException e) {
                                imageCaptureRequest.IsEnabledMessageCompanion(1, "Unable to parse JPEG exif", e);
                                singleCloseImageProxy.close();
                            }
                        } else {
                            size = new Size(singleCloseImageProxy.ToggleMessage(), singleCloseImageProxy.IsEnabledMessageCompanion());
                            iColorUtilsCompanion = imageCaptureRequest.IsEnabledMessage;
                        }
                        final ImageProxy settableImageProxy = new SettableImageProxy(singleCloseImageProxy, size, ImmutableImageInfo.FlutterError(singleCloseImageProxy.IsEnabledMessage().ColorUtils(), singleCloseImageProxy.IsEnabledMessage().FlutterError(), iColorUtilsCompanion));
                        Rect rect = imageCaptureRequest.ToggleMessageCompanion;
                        if (rect != null) {
                            int i = imageCaptureRequest.IsEnabledMessage;
                            Matrix matrix = new Matrix();
                            matrix.setRotate(iColorUtilsCompanion - i);
                            float[] fArrColorUtils = ImageUtil.ColorUtils(size);
                            matrix.mapPoints(fArrColorUtils);
                            matrix.postTranslate(-ImageUtil.IsEnabledMessageCompanion(fArrColorUtils[0], fArrColorUtils[2], fArrColorUtils[4], fArrColorUtils[6]), -ImageUtil.IsEnabledMessageCompanion(fArrColorUtils[1], fArrColorUtils[3], fArrColorUtils[5], fArrColorUtils[7]));
                            matrix.invert(matrix);
                            RectF rectF = new RectF();
                            matrix.mapRect(rectF, new RectF(rect));
                            rectF.sort();
                            Rect rect2 = new Rect();
                            rectF.round(rect2);
                            settableImageProxy.ColorUtils(rect2);
                        } else {
                            Rational rational = imageCaptureRequest.WakelockPlusApiCompanion;
                            if (rational != null) {
                                if (iColorUtilsCompanion % 180 != 0) {
                                    rational = new Rational(imageCaptureRequest.WakelockPlusApiCompanion.getDenominator(), imageCaptureRequest.WakelockPlusApiCompanion.getNumerator());
                                }
                                Size size2 = new Size(settableImageProxy.ToggleMessage(), settableImageProxy.IsEnabledMessageCompanion());
                                if (ImageUtil.FlutterError(size2, rational)) {
                                    settableImageProxy.ColorUtils(ImageUtil.ColorUtilsCompanion(size2, rational));
                                }
                            }
                        }
                        try {
                            imageCaptureRequest.ColorUtils.execute(new Runnable() { // from class: androidx.camera.core.ImageCapture$ImageCaptureRequest$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ImageCapture.ImageCaptureRequest imageCaptureRequest2 = imageCaptureRequest;
                                    imageCaptureRequest2.ColorUtilsCompanion.IsEnabledMessage(settableImageProxy);
                                }
                            });
                        } catch (RejectedExecutionException unused) {
                            Logger.FlutterError();
                            singleCloseImageProxy.close();
                        }
                    }
                    ImageCaptureRequestProcessor.this.ColorUtils = null;
                    ImageCaptureRequestProcessor.this.FlutterError = null;
                    ImageCaptureRequestProcessor.this.IsEnabledMessage();
                }
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                synchronized (ImageCaptureRequestProcessor.this.IsEnabledMessageCompanion) {
                    if (!(th instanceof CancellationException)) {
                        imageCaptureRequest.IsEnabledMessageCompanion(ImageCapture.FlutterError(th), th != null ? th.getMessage() : "Unknown error", th);
                        ImageCaptureRequestProcessor.this.ColorUtils = null;
                        ImageCaptureRequestProcessor.this.FlutterError = null;
                        ImageCaptureRequestProcessor.this.IsEnabledMessage();
                    } else {
                        ImageCaptureRequestProcessor.this.ColorUtils = null;
                        ImageCaptureRequestProcessor.this.FlutterError = null;
                        ImageCaptureRequestProcessor.this.IsEnabledMessage();
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageCapture:");
        sb.append(ArtificialStackFrames());
        return sb.toString();
    }

    static int FlutterError(Throwable th) {
        if (th instanceof CameraClosedException) {
            return 3;
        }
        return th instanceof CaptureFailedException ? 2 : 0;
    }

    @Override // androidx.camera.core.UseCase
    public final void ColorUtils() {
        ICustomTabsCallbackDefault();
        Threads.FlutterError();
        DeferrableSurface deferrableSurface = this.ICustomTabsCallbackStubProxy;
        this.ICustomTabsCallbackStubProxy = null;
        this.IsEnabledMessageCompanion = null;
        this.WakelockPlusApiCompanion = null;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
        }
        this.IEngagementSignalsCallbackStub = false;
        this.IEngagementSignalsCallback.shutdown();
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$5 */
    class AnonymousClass5 implements ThreadFactory {
        private final AtomicInteger IsEnabledMessage = new AtomicInteger(0);

        AnonymousClass5() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder("CameraX-image_capture_");
            sb.append(this.IsEnabledMessage.getAndIncrement());
            return new Thread(runnable, sb.toString());
        }
    }

    @Override // androidx.camera.core.UseCase
    protected final Size IsEnabledMessage(Size size) {
        SessionConfig.Builder builderFlutterError = FlutterError(WakelockPlusApiCodec(), (ImageCaptureConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0, size);
        this.WakelockPlusApi = builderFlutterError;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builderFlutterError.FlutterError();
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        return size;
    }

    private ListenableFuture<Void> IsEnabledMessageCompanion(final TakePictureState takePictureState) {
        ListenableFuture listenableFutureIsEnabledMessage;
        synchronized (this.IEngagementSignalsCallbackDefault) {
            if (this.IEngagementSignalsCallbackDefault.get() == null) {
                this.IEngagementSignalsCallbackDefault.set(Integer.valueOf(ICustomTabsCallbackStub()));
            }
        }
        if (!this.ColorUtils && ICustomTabsCallbackStub() != 0) {
            listenableFutureIsEnabledMessage = Futures.ColorUtilsCompanion((Object) null);
        } else {
            listenableFutureIsEnabledMessage = this.ToggleMessage.IsEnabledMessage(new CaptureCallbackChecker.CaptureResultChecker<CameraCaptureResult>() { // from class: androidx.camera.core.ImageCapture.6
                AnonymousClass6() {
                }

                @Override // androidx.camera.core.ImageCapture.CaptureCallbackChecker.CaptureResultChecker
                public final /* synthetic */ CameraCaptureResult IsEnabledMessage(CameraCaptureResult cameraCaptureResult) {
                    if (Logger.FlutterError("ImageCapture")) {
                        cameraCaptureResult.FlutterError();
                        cameraCaptureResult.IsEnabledMessage();
                        cameraCaptureResult.ColorUtils();
                        Logger.ColorUtilsCompanion();
                    }
                    return cameraCaptureResult;
                }
            }, 0L, null);
        }
        return (FutureChain) Futures.ColorUtils((FutureChain) Futures.ColorUtils((FutureChain) Futures.ColorUtils(FutureChain.IsEnabledMessageCompanion(listenableFutureIsEnabledMessage), new AsyncFunction() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda5
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final ListenableFuture IsEnabledMessage(Object obj) {
                return this.ColorUtils.ColorUtilsCompanion(takePictureState, (CameraCaptureResult) obj);
            }
        }, this.IEngagementSignalsCallback), new AsyncFunction() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda6
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final ListenableFuture IsEnabledMessage(Object obj) {
                ImageCapture imageCapture = this.ColorUtilsCompanion;
                ImageCapture.TakePictureState takePictureState2 = takePictureState;
                boolean z = imageCapture.ColorUtils;
                Boolean bool = Boolean.FALSE;
                if (z || takePictureState2.IsEnabledMessage || takePictureState2.IsEnabledMessageCompanion) {
                    return imageCapture.ToggleMessage.IsEnabledMessage(new ImageCapture.CaptureCallbackChecker.CaptureResultChecker<Boolean>() { // from class: androidx.camera.core.ImageCapture.7
                        AnonymousClass7() {
                        }

                        @Override // androidx.camera.core.ImageCapture.CaptureCallbackChecker.CaptureResultChecker
                        public final /* synthetic */ Boolean IsEnabledMessage(CameraCaptureResult cameraCaptureResult) {
                            if (Logger.FlutterError("ImageCapture")) {
                                cameraCaptureResult.FlutterError();
                                cameraCaptureResult.IsEnabledMessage();
                                cameraCaptureResult.ColorUtils();
                                Logger.ColorUtilsCompanion();
                            }
                            if (ImageCapture.IsEnabledMessageCompanion(cameraCaptureResult)) {
                                return Boolean.TRUE;
                            }
                            return null;
                        }
                    }, (takePictureState2.IsEnabledMessage || takePictureState2.IsEnabledMessageCompanion) ? 5000L : 1000L, bool);
                }
                return Futures.ColorUtilsCompanion(bool);
            }
        }, this.IEngagementSignalsCallback), new Function() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda7
            @Override // androidx.arch.core.util.Function
            public final Object FlutterError(Object obj) {
                return ImageCapture.IsEnabledMessageCompanion();
            }
        }, this.IEngagementSignalsCallback);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x0053, code lost:
    
        if (r4.FlutterError.FlutterError() == androidx.camera.core.impl.CameraCaptureMetaData.AeState.FLASH_REQUIRED) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ com.google.common.util.concurrent.ListenableFuture ColorUtilsCompanion(final androidx.camera.core.ImageCapture.TakePictureState r4, androidx.camera.core.impl.CameraCaptureResult r5) throws java.lang.Exception {
        /*
            r3 = this;
            r4.FlutterError = r5
            boolean r5 = r3.ColorUtils
            r0 = 1
            if (r5 == 0) goto L34
            androidx.camera.core.impl.CameraCaptureResult r5 = r4.FlutterError
            androidx.camera.core.impl.CameraCaptureMetaData$AfMode r5 = r5.IsEnabledMessageCompanion()
            androidx.camera.core.impl.CameraCaptureMetaData$AfMode r1 = androidx.camera.core.impl.CameraCaptureMetaData.AfMode.ON_MANUAL_AUTO
            if (r5 != r1) goto L34
            androidx.camera.core.impl.CameraCaptureResult r5 = r4.FlutterError
            androidx.camera.core.impl.CameraCaptureMetaData$AfState r5 = r5.IsEnabledMessage()
            androidx.camera.core.impl.CameraCaptureMetaData$AfState r1 = androidx.camera.core.impl.CameraCaptureMetaData.AfState.INACTIVE
            if (r5 != r1) goto L34
            androidx.camera.core.Logger.ColorUtilsCompanion()
            r4.ColorUtilsCompanion = r0
            androidx.camera.core.impl.CameraControlInternal r5 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1()
            com.google.common.util.concurrent.ListenableFuture r5 = r5.ToggleMessage()
            androidx.camera.core.ImageCapture$$ExternalSyntheticLambda20 r1 = new androidx.camera.core.ImageCapture$$ExternalSyntheticLambda20
            r1.<init>()
            java.util.concurrent.Executor r2 = androidx.camera.core.impl.utils.executor.CameraXExecutors.FlutterError()
            r5.addListener(r1, r2)
        L34:
            int r5 = r3.ICustomTabsCallbackStub()
            r1 = 0
            if (r5 == 0) goto L4b
            if (r5 == r0) goto L55
            r4 = 2
            if (r5 != r4) goto L41
            goto La0
        L41:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            int r5 = r3.ICustomTabsCallbackStub()
            r4.<init>(r5)
            throw r4
        L4b:
            androidx.camera.core.impl.CameraCaptureResult r5 = r4.FlutterError
            androidx.camera.core.impl.CameraCaptureMetaData$AeState r5 = r5.FlutterError()
            androidx.camera.core.impl.CameraCaptureMetaData$AeState r2 = androidx.camera.core.impl.CameraCaptureMetaData.AeState.FLASH_REQUIRED
            if (r5 != r2) goto La0
        L55:
            boolean r5 = r3.IEngagementSignalsCallback_Parcel
            if (r5 == 0) goto L85
            androidx.camera.core.impl.CameraInternal r5 = r3.WakelockPlusApi()
            if (r5 == 0) goto L78
            androidx.camera.core.CameraInfo r5 = r5.ToggleMessage()
            androidx.lifecycle.LiveData r5 = r5.IsEnabledMessage()
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            if (r5 != r0) goto L78
            com.google.common.util.concurrent.ListenableFuture r4 = androidx.camera.core.impl.utils.futures.Futures.ColorUtilsCompanion(r1)
            return r4
        L78:
            androidx.camera.core.Logger.ColorUtilsCompanion()
            androidx.camera.core.ImageCapture$$ExternalSyntheticLambda16 r5 = new androidx.camera.core.ImageCapture$$ExternalSyntheticLambda16
            r5.<init>()
            com.google.common.util.concurrent.ListenableFuture r4 = androidx.concurrent.futures.CallbackToFutureAdapter.FlutterError(r5)
            return r4
        L85:
            androidx.camera.core.Logger.ColorUtilsCompanion()
            r4.IsEnabledMessage = r0
            androidx.camera.core.impl.CameraControlInternal r4 = r3.WakelockPlusApiCompanionExternalSyntheticLambda1()
            com.google.common.util.concurrent.ListenableFuture r4 = r4.WakelockPlusApi()
            androidx.camera.core.ImageCapture$$ExternalSyntheticLambda15 r5 = new androidx.camera.core.ImageCapture$$ExternalSyntheticLambda15
            r5.<init>()
            java.util.concurrent.Executor r0 = androidx.camera.core.impl.utils.executor.CameraXExecutors.FlutterError()
            com.google.common.util.concurrent.ListenableFuture r4 = androidx.camera.core.impl.utils.futures.Futures.ColorUtils(r4, r5, r0)
            return r4
        La0:
            com.google.common.util.concurrent.ListenableFuture r4 = androidx.camera.core.impl.utils.futures.Futures.ColorUtilsCompanion(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageCapture.ColorUtilsCompanion(androidx.camera.core.ImageCapture$TakePictureState, androidx.camera.core.impl.CameraCaptureResult):com.google.common.util.concurrent.ListenableFuture");
    }

    final /* synthetic */ Object ColorUtils(TakePictureState takePictureState, final CallbackToFutureAdapter.Completer completer) throws Exception {
        CameraControlInternal cameraControlInternalWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        takePictureState.IsEnabledMessageCompanion = true;
        cameraControlInternalWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(true).addListener(new Runnable() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                completer.FlutterError((Object) null);
            }
        }, CameraXExecutors.FlutterError());
        return "openTorch";
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$6 */
    class AnonymousClass6 implements CaptureCallbackChecker.CaptureResultChecker<CameraCaptureResult> {
        AnonymousClass6() {
        }

        @Override // androidx.camera.core.ImageCapture.CaptureCallbackChecker.CaptureResultChecker
        public final /* synthetic */ CameraCaptureResult IsEnabledMessage(CameraCaptureResult cameraCaptureResult) {
            if (Logger.FlutterError("ImageCapture")) {
                cameraCaptureResult.FlutterError();
                cameraCaptureResult.IsEnabledMessage();
                cameraCaptureResult.ColorUtils();
                Logger.ColorUtilsCompanion();
            }
            return cameraCaptureResult;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$7 */
    class AnonymousClass7 implements CaptureCallbackChecker.CaptureResultChecker<Boolean> {
        AnonymousClass7() {
        }

        @Override // androidx.camera.core.ImageCapture.CaptureCallbackChecker.CaptureResultChecker
        public final /* synthetic */ Boolean IsEnabledMessage(CameraCaptureResult cameraCaptureResult) {
            if (Logger.FlutterError("ImageCapture")) {
                cameraCaptureResult.FlutterError();
                cameraCaptureResult.IsEnabledMessage();
                cameraCaptureResult.ColorUtils();
                Logger.ColorUtilsCompanion();
            }
            if (ImageCapture.IsEnabledMessageCompanion(cameraCaptureResult)) {
                return Boolean.TRUE;
            }
            return null;
        }
    }

    static boolean IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
        if (cameraCaptureResult == null) {
            return false;
        }
        return (cameraCaptureResult.IsEnabledMessageCompanion() == CameraCaptureMetaData.AfMode.OFF || cameraCaptureResult.IsEnabledMessageCompanion() == CameraCaptureMetaData.AfMode.UNKNOWN || cameraCaptureResult.IsEnabledMessage() == CameraCaptureMetaData.AfState.PASSIVE_FOCUSED || cameraCaptureResult.IsEnabledMessage() == CameraCaptureMetaData.AfState.PASSIVE_NOT_FOCUSED || cameraCaptureResult.IsEnabledMessage() == CameraCaptureMetaData.AfState.LOCKED_FOCUSED || cameraCaptureResult.IsEnabledMessage() == CameraCaptureMetaData.AfState.LOCKED_NOT_FOCUSED) && (cameraCaptureResult.FlutterError() == CameraCaptureMetaData.AeState.CONVERGED || cameraCaptureResult.FlutterError() == CameraCaptureMetaData.AeState.FLASH_REQUIRED || cameraCaptureResult.FlutterError() == CameraCaptureMetaData.AeState.UNKNOWN) && (cameraCaptureResult.ColorUtils() == CameraCaptureMetaData.AwbState.CONVERGED || cameraCaptureResult.ColorUtils() == CameraCaptureMetaData.AwbState.UNKNOWN);
    }

    final ListenableFuture<Void> ColorUtilsCompanion(ImageCaptureRequest imageCaptureRequest) {
        CaptureBundle captureBundleFlutterError;
        Logger.ColorUtilsCompanion();
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        String str = null;
        if (this.WakelockPlusApiCompanion != null) {
            if (this.IEngagementSignalsCallbackStub) {
                captureBundleFlutterError = FlutterError(CaptureBundles.IsEnabledMessage());
                if (captureBundleFlutterError.ColorUtils().size() > 1) {
                    return Futures.ColorUtils(new IllegalArgumentException("Software JPEG not supported with CaptureBundle size > 1."));
                }
            } else {
                captureBundleFlutterError = FlutterError((CaptureBundle) null);
            }
            if (captureBundleFlutterError == null) {
                return Futures.ColorUtils(new IllegalArgumentException("ImageCapture cannot set empty CaptureBundle."));
            }
            if (captureBundleFlutterError.ColorUtils().size() > this.ICustomTabsServiceStub) {
                return Futures.ColorUtils(new IllegalArgumentException("ImageCapture has CaptureStages > Max CaptureStage size"));
            }
            this.WakelockPlusApiCompanion.ColorUtils(captureBundleFlutterError);
            str = this.WakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2;
        } else {
            captureBundleFlutterError = FlutterError(CaptureBundles.IsEnabledMessage());
            if (captureBundleFlutterError.ColorUtils().size() > 1) {
                return Futures.ColorUtils(new IllegalArgumentException("ImageCapture have no CaptureProcess set with CaptureBundle size > 1."));
            }
        }
        for (final CaptureStage captureStage : captureBundleFlutterError.ColorUtils()) {
            final CaptureConfig.Builder builder = new CaptureConfig.Builder();
            builder.FlutterError = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
            builder.IsEnabledMessageCompanion(this.ICustomTabsCallback_Parcel.FlutterError);
            builder.FlutterError(Collections.unmodifiableList(this.WakelockPlusApi.FlutterError));
            builder.IsEnabledMessageCompanion.add(this.ICustomTabsCallbackStubProxy);
            new ExifRotationAvailability();
            if (ExifRotationAvailability.FlutterError()) {
                builder.IsEnabledMessage.FlutterError(CaptureConfig.IsEnabledMessage, Integer.valueOf(imageCaptureRequest.IsEnabledMessage));
            }
            builder.IsEnabledMessage.FlutterError(CaptureConfig.IsEnabledMessageCompanion, Integer.valueOf(imageCaptureRequest.IsEnabledMessageCompanion));
            builder.IsEnabledMessageCompanion(captureStage.ColorUtilsCompanion().FlutterError);
            if (str != null) {
                builder.ColorUtilsCompanion.FlutterError(str, Integer.valueOf(captureStage.FlutterError()));
            }
            builder.IsEnabledMessageCompanion(this.IEngagementSignalsCallbackStubProxy);
            arrayList.add(CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda9
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                    ImageCapture imageCapture = this.ColorUtilsCompanion;
                    CaptureConfig.Builder builder2 = builder;
                    List list = arrayList2;
                    CaptureStage captureStage2 = captureStage;
                    builder2.IsEnabledMessageCompanion(new CameraCaptureCallback() { // from class: androidx.camera.core.ImageCapture.8
                        final /* synthetic */ CallbackToFutureAdapter.Completer ColorUtilsCompanion;

                        AnonymousClass8(CallbackToFutureAdapter.Completer completer2) {
                            completer = completer2;
                        }

                        @Override // androidx.camera.core.impl.CameraCaptureCallback
                        public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
                            completer.FlutterError((Object) null);
                        }

                        @Override // androidx.camera.core.impl.CameraCaptureCallback
                        public final void IsEnabledMessageCompanion(CameraCaptureFailure cameraCaptureFailure) {
                            StringBuilder sb = new StringBuilder("Capture request failed with reason ");
                            sb.append(cameraCaptureFailure.IsEnabledMessageCompanion);
                            completer.FlutterError((Throwable) new CaptureFailedException(sb.toString()));
                        }

                        @Override // androidx.camera.core.impl.CameraCaptureCallback
                        public final void IsEnabledMessage() {
                            completer.FlutterError((Throwable) new CameraClosedException("Capture request is cancelled because camera is closed"));
                        }
                    });
                    list.add(builder2.FlutterError());
                    StringBuilder sb = new StringBuilder("issueTakePicture[stage=");
                    sb.append(captureStage2.FlutterError());
                    sb.append("]");
                    return sb.toString();
                }
            }));
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1().IsEnabledMessage(arrayList2);
        return Futures.ColorUtils(Futures.ColorUtilsCompanion((Collection) arrayList), new Function() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda10
            @Override // androidx.arch.core.util.Function
            public final Object FlutterError(Object obj) {
                return ImageCapture.IsEnabledMessage();
            }
        }, CameraXExecutors.FlutterError());
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$8 */
    class AnonymousClass8 extends CameraCaptureCallback {
        final /* synthetic */ CallbackToFutureAdapter.Completer ColorUtilsCompanion;

        AnonymousClass8(CallbackToFutureAdapter.Completer completer2) {
            completer = completer2;
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
            completer.FlutterError((Object) null);
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(CameraCaptureFailure cameraCaptureFailure) {
            StringBuilder sb = new StringBuilder("Capture request failed with reason ");
            sb.append(cameraCaptureFailure.IsEnabledMessageCompanion);
            completer.FlutterError((Throwable) new CaptureFailedException(sb.toString()));
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessage() {
            completer.FlutterError((Throwable) new CameraClosedException("Capture request is cancelled because camera is closed"));
        }
    }

    static final class CaptureFailedException extends RuntimeException {
        CaptureFailedException(String str) {
            super(str);
        }
    }

    private CaptureBundle FlutterError(CaptureBundle captureBundle) {
        List<CaptureStage> listColorUtils = this.ICustomTabsCallbackDefault.ColorUtils();
        return (listColorUtils == null || listColorUtils.isEmpty()) ? captureBundle : CaptureBundles.ColorUtils(listColorUtils);
    }

    public static final class Defaults implements ConfigProvider<ImageCaptureConfig> {
        private static final ImageCaptureConfig IsEnabledMessage;

        static {
            Builder builder = new Builder();
            builder.FlutterError.FlutterError(ImageCaptureConfig.ArtificialStackFrames, 4);
            builder.FlutterError.FlutterError(ImageCaptureConfig.g_, 0);
            IsEnabledMessage = new ImageCaptureConfig(OptionsBundle.ColorUtils(builder.FlutterError));
        }

        public static ImageCaptureConfig IsEnabledMessageCompanion() {
            return IsEnabledMessage;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static class OutputFileResults {
        private Uri FlutterError;

        OutputFileResults(Uri uri) {
            this.FlutterError = uri;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class TakePictureState {
        CameraCaptureResult FlutterError = CameraCaptureResult.EmptyCameraCaptureResult.WakelockPlusApiCompanion();
        boolean IsEnabledMessageCompanion = false;
        boolean ColorUtilsCompanion = false;
        boolean IsEnabledMessage = false;

        TakePictureState() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class CaptureCallbackChecker extends CameraCaptureCallback {
        private final Set<CaptureResultListener> ColorUtilsCompanion = new HashSet();

        public interface CaptureResultChecker<T> {
            T IsEnabledMessage(CameraCaptureResult cameraCaptureResult);
        }

        interface CaptureResultListener {
            boolean FlutterError(CameraCaptureResult cameraCaptureResult);
        }

        CaptureCallbackChecker() {
        }

        @Override // androidx.camera.core.impl.CameraCaptureCallback
        public final void IsEnabledMessageCompanion(CameraCaptureResult cameraCaptureResult) {
            synchronized (this.ColorUtilsCompanion) {
                HashSet hashSet = null;
                for (CaptureResultListener captureResultListener : new HashSet(this.ColorUtilsCompanion)) {
                    if (captureResultListener.FlutterError(cameraCaptureResult)) {
                        if (hashSet == null) {
                            hashSet = new HashSet();
                        }
                        hashSet.add(captureResultListener);
                    }
                }
                if (hashSet != null) {
                    this.ColorUtilsCompanion.removeAll(hashSet);
                }
            }
        }

        final <T> ListenableFuture<T> IsEnabledMessage(final CaptureResultChecker<T> captureResultChecker, final long j, final T t) {
            if (j < 0) {
                StringBuilder sb = new StringBuilder("Invalid timeout value: ");
                sb.append(j);
                throw new IllegalArgumentException(sb.toString());
            }
            final long jElapsedRealtime = j != 0 ? SystemClock.elapsedRealtime() : 0L;
            return CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.ImageCapture$CaptureCallbackChecker$$ExternalSyntheticLambda0
                @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                    return this.ColorUtilsCompanion.FlutterError(captureResultChecker, jElapsedRealtime, j, t, completer);
                }
            });
        }

        /* JADX INFO: renamed from: androidx.camera.core.ImageCapture$CaptureCallbackChecker$1 */
        class AnonymousClass1 implements CaptureResultListener {
            final /* synthetic */ Object ColorUtils;
            final /* synthetic */ CallbackToFutureAdapter.Completer ColorUtilsCompanion;
            final /* synthetic */ CaptureResultChecker FlutterError;
            final /* synthetic */ long IsEnabledMessageCompanion;
            final /* synthetic */ long WakelockPlusApiCompanion;

            AnonymousClass1(CaptureResultChecker captureResultChecker, CallbackToFutureAdapter.Completer completer, long j, long j2, Object obj) {
                captureResultChecker = captureResultChecker;
                completer = completer;
                j = j;
                j = j2;
                obj = obj;
            }

            @Override // androidx.camera.core.ImageCapture.CaptureCallbackChecker.CaptureResultListener
            public final boolean FlutterError(CameraCaptureResult cameraCaptureResult) {
                Object objIsEnabledMessage = captureResultChecker.IsEnabledMessage(cameraCaptureResult);
                if (objIsEnabledMessage != null) {
                    completer.FlutterError(objIsEnabledMessage);
                    return true;
                }
                if (j <= 0 || SystemClock.elapsedRealtime() - j <= j) {
                    return false;
                }
                completer.FlutterError(obj);
                return true;
            }
        }

        final /* synthetic */ Object FlutterError(CaptureResultChecker captureResultChecker, long j, long j2, Object obj, CallbackToFutureAdapter.Completer completer) throws Exception {
            AnonymousClass1 anonymousClass1 = new CaptureResultListener() { // from class: androidx.camera.core.ImageCapture.CaptureCallbackChecker.1
                final /* synthetic */ Object ColorUtils;
                final /* synthetic */ CallbackToFutureAdapter.Completer ColorUtilsCompanion;
                final /* synthetic */ CaptureResultChecker FlutterError;
                final /* synthetic */ long IsEnabledMessageCompanion;
                final /* synthetic */ long WakelockPlusApiCompanion;

                AnonymousClass1(CaptureResultChecker captureResultChecker2, CallbackToFutureAdapter.Completer completer2, long j3, long j22, Object obj2) {
                    captureResultChecker = captureResultChecker2;
                    completer = completer2;
                    j = j3;
                    j = j22;
                    obj = obj2;
                }

                @Override // androidx.camera.core.ImageCapture.CaptureCallbackChecker.CaptureResultListener
                public final boolean FlutterError(CameraCaptureResult cameraCaptureResult) {
                    Object objIsEnabledMessage = captureResultChecker.IsEnabledMessage(cameraCaptureResult);
                    if (objIsEnabledMessage != null) {
                        completer.FlutterError(objIsEnabledMessage);
                        return true;
                    }
                    if (j <= 0 || SystemClock.elapsedRealtime() - j <= j) {
                        return false;
                    }
                    completer.FlutterError(obj);
                    return true;
                }
            };
            synchronized (this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion.add(anonymousClass1);
            }
            return "checkCaptureResult";
        }
    }

    static class ImageCaptureRequest {
        final Executor ColorUtils;
        final OnImageCapturedCallback ColorUtilsCompanion;
        AtomicBoolean FlutterError = new AtomicBoolean(false);
        final int IsEnabledMessage;
        final int IsEnabledMessageCompanion;
        final Rect ToggleMessageCompanion;
        final Rational WakelockPlusApiCompanion;

        ImageCaptureRequest(int i, int i2, Rational rational, Rect rect, Executor executor, OnImageCapturedCallback onImageCapturedCallback) {
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = i2;
            if (rational != null) {
                Preconditions.FlutterError(!rational.isZero(), "Target ratio cannot be zero");
                Preconditions.FlutterError(rational.floatValue() > 0.0f, "Target ratio must be positive");
            }
            this.WakelockPlusApiCompanion = rational;
            this.ToggleMessageCompanion = rect;
            this.ColorUtils = executor;
            this.ColorUtilsCompanion = onImageCapturedCallback;
        }

        final void IsEnabledMessageCompanion(final int i, final String str, final Throwable th) {
            if (this.FlutterError.compareAndSet(false, true)) {
                try {
                    this.ColorUtils.execute(new Runnable() { // from class: androidx.camera.core.ImageCapture$ImageCaptureRequest$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.IsEnabledMessageCompanion.ColorUtilsCompanion.FlutterError(new ImageCaptureException(i, str, th));
                        }
                    });
                } catch (RejectedExecutionException unused) {
                    Logger.FlutterError();
                }
            }
        }
    }

    public static final class Builder implements UseCaseConfig.Builder<ImageCapture, ImageCaptureConfig, Builder>, ImageOutputConfig.Builder<Builder>, IoConfig.Builder<Builder> {
        public final MutableOptionsBundle FlutterError;

        public Builder() {
            this(MutableOptionsBundle.ColorUtils());
        }

        private Builder(MutableOptionsBundle mutableOptionsBundle) {
            this.FlutterError = mutableOptionsBundle;
            Class cls = (Class) mutableOptionsBundle.IsEnabledMessageCompanion(TargetConfig.ICustomTabsCallback, (Object) null);
            if (cls != null && !cls.equals(ImageCapture.class)) {
                StringBuilder sb = new StringBuilder("Invalid target class configuration for ");
                sb.append(this);
                sb.append(": ");
                sb.append(cls);
                throw new IllegalArgumentException(sb.toString());
            }
            mutableOptionsBundle.FlutterError(ImageCaptureConfig.ICustomTabsCallback, ImageCapture.class);
            if (mutableOptionsBundle.IsEnabledMessageCompanion(ImageCaptureConfig._BOUNDARY, (Object) null) == null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ImageCapture.class.getCanonicalName());
                sb2.append(Global.HYPHEN);
                sb2.append(UUID.randomUUID());
                mutableOptionsBundle.FlutterError(ImageCaptureConfig._BOUNDARY, sb2.toString());
            }
        }

        public static Builder FlutterError(Config config) {
            return new Builder(MutableOptionsBundle.ColorUtilsCompanion(config));
        }

        public final ImageCapture FlutterError() {
            int iIntValue;
            if (this.FlutterError.IsEnabledMessageCompanion(ImageCaptureConfig.g_, (Object) null) != null && this.FlutterError.IsEnabledMessageCompanion(ImageCaptureConfig.h_, (Object) null) != null) {
                throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
            }
            Integer num = (Integer) this.FlutterError.IsEnabledMessageCompanion(ImageCaptureConfig.IsEnabledMessage, (Object) null);
            if (num != null) {
                Preconditions.FlutterError(this.FlutterError.IsEnabledMessageCompanion(ImageCaptureConfig.FlutterError, (Object) null) == null, "Cannot set buffer format with CaptureProcessor defined.");
                this.FlutterError.FlutterError(ImageInputConfig.a_, num);
            } else if (this.FlutterError.IsEnabledMessageCompanion(ImageCaptureConfig.FlutterError, (Object) null) != null) {
                this.FlutterError.FlutterError(ImageInputConfig.a_, 35);
            } else {
                this.FlutterError.FlutterError(ImageInputConfig.a_, 256);
            }
            ImageCapture imageCapture = new ImageCapture(new ImageCaptureConfig(OptionsBundle.ColorUtils(this.FlutterError)));
            Size size = (Size) this.FlutterError.IsEnabledMessageCompanion(ImageCaptureConfig.h_, (Object) null);
            if (size != null) {
                imageCapture.IsEnabledMessage = new Rational(size.getWidth(), size.getHeight());
            }
            Preconditions.FlutterError(((Integer) this.FlutterError.IsEnabledMessageCompanion((Config.Option<int>) ImageCaptureConfig.ToggleMessageCompanion, 2)).intValue() > 0, "Maximum outstanding image count must be at least 1");
            Preconditions.IsEnabledMessageCompanion((Executor) this.FlutterError.IsEnabledMessageCompanion(ImageCaptureConfig.k_, CameraXExecutors.IsEnabledMessageCompanion()), "The IO executor can't be null");
            if (!this.FlutterError.ColorUtils(ImageCaptureConfig.IsEnabledMessageCompanion) || (iIntValue = ((Integer) this.FlutterError.FlutterError(ImageCaptureConfig.IsEnabledMessageCompanion)).intValue()) == 0 || iIntValue == 1 || iIntValue == 2) {
                return imageCapture;
            }
            StringBuilder sb = new StringBuilder("The flash mode is not allowed to set: ");
            sb.append(iIntValue);
            throw new IllegalArgumentException(sb.toString());
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.Builder
        public final /* bridge */ /* synthetic */ Builder FlutterError(Size size) {
            this.FlutterError.FlutterError(ImageCaptureConfig.h_, size);
            return this;
        }

        @Override // androidx.camera.core.impl.UseCaseConfig.Builder
        public final /* synthetic */ UseCaseConfig ColorUtilsCompanion() {
            return new ImageCaptureConfig(OptionsBundle.ColorUtils(this.FlutterError));
        }

        @Override // androidx.camera.core.impl.ImageOutputConfig.Builder
        public final /* synthetic */ Builder ColorUtils(int i) {
            this.FlutterError.FlutterError(ImageCaptureConfig.i_, Integer.valueOf(i));
            return this;
        }

        @Override // androidx.camera.core.ExtendableBuilder
        public final MutableConfig IsEnabledMessage() {
            return this.FlutterError;
        }
    }

    final /* synthetic */ void ColorUtilsCompanion(String str, ImageCaptureConfig imageCaptureConfig, Size size) {
        Threads.FlutterError();
        DeferrableSurface deferrableSurface = this.ICustomTabsCallbackStubProxy;
        this.ICustomTabsCallbackStubProxy = null;
        this.IsEnabledMessageCompanion = null;
        this.WakelockPlusApiCompanion = null;
        if (deferrableSurface != null) {
            deferrableSurface.ColorUtils();
        }
        if (ColorUtilsCompanion(str)) {
            SessionConfig.Builder builderFlutterError = FlutterError(str, imageCaptureConfig, size);
            this.WakelockPlusApi = builderFlutterError;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builderFlutterError.FlutterError();
            _CREATION();
        }
    }

    @Override // androidx.camera.core.UseCase
    public final void ColorUtilsCompanion() {
        ImageCaptureConfig imageCaptureConfig = (ImageCaptureConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.ICustomTabsCallback_Parcel = CaptureConfig.Builder.ColorUtils(imageCaptureConfig).FlutterError();
        this.ICustomTabsServiceDefault = (CaptureProcessor) imageCaptureConfig.IsEnabledMessageCompanion(ImageCaptureConfig.FlutterError, (Object) null);
        this.ICustomTabsServiceStub = ((Integer) imageCaptureConfig.IsEnabledMessageCompanion((Config.Option) ImageCaptureConfig.ToggleMessageCompanion, (Object) 2)).intValue();
        this.ICustomTabsCallbackDefault = (CaptureBundle) imageCaptureConfig.IsEnabledMessageCompanion(ImageCaptureConfig.ColorUtils, CaptureBundles.IsEnabledMessage());
        this.IEngagementSignalsCallbackStub = ((Boolean) imageCaptureConfig.IsEnabledMessageCompanion(ImageCaptureConfig.WakelockPlusApiCompanion, Boolean.FALSE)).booleanValue();
        CameraInternal cameraInternalWakelockPlusApi = WakelockPlusApi();
        Preconditions.IsEnabledMessageCompanion(cameraInternalWakelockPlusApi, "Attached camera cannot be null");
        boolean zColorUtilsCompanion = cameraInternalWakelockPlusApi.WakelockPlusApi().ColorUtils().ColorUtilsCompanion(UseTorchAsFlashQuirk.class);
        this.IEngagementSignalsCallback_Parcel = zColorUtilsCompanion;
        if (zColorUtilsCompanion) {
            Logger.ColorUtilsCompanion();
        }
        this.IEngagementSignalsCallback = Executors.newFixedThreadPool(1, new ThreadFactory() { // from class: androidx.camera.core.ImageCapture.5
            private final AtomicInteger IsEnabledMessage = new AtomicInteger(0);

            AnonymousClass5() {
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                StringBuilder sb = new StringBuilder("CameraX-image_capture_");
                sb.append(this.IsEnabledMessage.getAndIncrement());
                return new Thread(runnable, sb.toString());
            }
        });
    }

    public final void ColorUtils(int i) {
        int iColorUtils = ((ImageOutputConfig) this.WakelockPlusApiCompanionExternalSyntheticLambda0).ColorUtils(0);
        if (!IsEnabledMessage(i) || this.IsEnabledMessage == null) {
            return;
        }
        this.IsEnabledMessage = ImageUtil.ColorUtilsCompanion(Math.abs(CameraOrientationUtil.IsEnabledMessageCompanion(i) - CameraOrientationUtil.IsEnabledMessageCompanion(iColorUtils)), this.IsEnabledMessage);
    }

    final void ColorUtils(TakePictureState takePictureState) {
        if (takePictureState.IsEnabledMessageCompanion) {
            CameraControlInternal cameraControlInternalWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
            takePictureState.IsEnabledMessageCompanion = false;
            cameraControlInternalWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(false).addListener(new Runnable() { // from class: androidx.camera.core.ImageCapture$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    ImageCapture.FlutterError();
                }
            }, CameraXExecutors.FlutterError());
        }
        if (takePictureState.ColorUtilsCompanion || takePictureState.IsEnabledMessage) {
            WakelockPlusApiCompanionExternalSyntheticLambda1().FlutterError(takePictureState.ColorUtilsCompanion, takePictureState.IsEnabledMessage);
            takePictureState.ColorUtilsCompanion = false;
            takePictureState.IsEnabledMessage = false;
        }
        synchronized (this.IEngagementSignalsCallbackDefault) {
            Integer andSet = this.IEngagementSignalsCallbackDefault.getAndSet(null);
            if (andSet == null) {
                return;
            }
            if (andSet.intValue() != ICustomTabsCallbackStub()) {
                ICustomTabsCallbackStubProxy();
            }
        }
    }
}
