package br.com.oiti.certiface.camera2;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Display;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.widget.FrameLayout;
import br.com.oiti.certiface.DebugHelper;
import br.com.oiti.certiface.FaceCaptchaFragment;
import br.com.oiti.certiface.R;
import br.com.oiti.certiface.data.FaceCaptchaErrorCode;
import br.com.oiti.certiface.data.util.CameraSizesKt;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 62\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J;\u0010\u000b\u001a\u00020\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00112\u0016\u0010\u0016\u001a\u0012\u0012\b\u0012\u00060\u0014j\u0002`\u0015\u0012\u0004\u0012\u00020\r0\u0011H\u0016¢\u0006\u0004\b\u000b\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000b\u001a\u00020\u001f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u000b\u0010 R\u0014\u0010\u001c\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0015\u0010%\u001a\u00020#8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b$\u0010 R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010(\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010,R\u0014\u0010\u0005\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001dR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0016\u0010-\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00102R\u0018\u0010/\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00105"}, d2 = {"Lbr/com/oiti/certiface/camera2/FaceCaptchaCamera2Fragment;", "Lbr/com/oiti/certiface/FaceCaptchaFragment;", "<init>", "()V", "Landroid/view/View;", "Messages_gKt", "()Landroid/view/View;", "", "WakelockPlusApiCompanioncodec2", "()Ljava/lang/String;", "", "IsEnabledMessage", "()I", "", "onDestroy", "onResume", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lkotlin/Function1;", "", "p0", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p1", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/hardware/camera2/CameraDevice;", "ColorUtils", "Landroid/hardware/camera2/CameraDevice;", "Landroid/os/Handler;", "ColorUtilsCompanion", "Landroid/os/Handler;", "FlutterError", "Landroid/hardware/camera2/CameraManager;", "Lkotlin/Lazy;", "Landroid/os/HandlerThread;", "Landroid/os/HandlerThread;", "Landroid/hardware/camera2/CameraCharacteristics;", "ToggleMessage", "IsEnabledMessageCompanion", "Ljava/util/concurrent/ArrayBlockingQueue;", "Landroid/media/Image;", "WakelockPlusApiCompanion", "Ljava/util/concurrent/ArrayBlockingQueue;", "WakelockPlusApi", "Landroid/media/ImageReader;", "Landroid/media/ImageReader;", "ToggleMessageCompanion", "", "ArtificialStackFrames", "Z", "Landroid/hardware/camera2/CameraCaptureSession;", "Landroid/hardware/camera2/CameraCaptureSession;", "WakelockPlusApiCodec", "Lbr/com/oiti/certiface/camera2/AutoFitSurfaceView;", "Lbr/com/oiti/certiface/camera2/AutoFitSurfaceView;", "Companion_"}, k = 1, mv = {1, 4, 2})
public final class FaceCaptchaCamera2Fragment extends FaceCaptchaFragment {
    private static final String IsEnabledMessageCompanion = "FaceCaptchaCamera2Fragment";

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;
    private CameraDevice ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Handler FlutterError;
    private HashMap FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final HandlerThread ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Handler Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private ImageReader WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private AutoFitSurfaceView ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ArrayBlockingQueue<Image> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private CameraCaptureSession WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final HandlerThread ToggleMessage;
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0<CameraManager>() { // from class: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$cameraManager$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final CameraManager invoke() {
            Context contextRequireContext = this.IsEnabledMessage.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            Object systemService = contextRequireContext.getApplicationContext().getSystemService("camera");
            if (systemService != null) {
                return (CameraManager) systemService;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0<CameraCharacteristics>() { // from class: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$characteristics$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final CameraCharacteristics invoke() throws CameraAccessException {
            CameraManager cameraManagerColorUtils = FaceCaptchaCamera2Fragment.ColorUtils(this.IsEnabledMessage);
            String strWakelockPlusApiCompanioncodec2 = this.IsEnabledMessage.WakelockPlusApiCompanioncodec2();
            if (strWakelockPlusApiCompanioncodec2 == null) {
                strWakelockPlusApiCompanioncodec2 = "";
            }
            CameraCharacteristics cameraCharacteristics = cameraManagerColorUtils.getCameraCharacteristics(strWakelockPlusApiCompanioncodec2);
            Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "");
            return cameraCharacteristics;
        }

        {
            super(0);
        }
    });

    public FaceCaptchaCamera2Fragment() {
        HandlerThread handlerThread = new HandlerThread("CameraThread");
        handlerThread.start();
        Unit unit = Unit.INSTANCE;
        this.ColorUtilsCompanion = handlerThread;
        this.FlutterError = new Handler(handlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("imageReaderThread");
        handlerThread2.start();
        Unit unit2 = Unit.INSTANCE;
        this.ToggleMessage = handlerThread2;
        this.Messages_gKt = new Handler(handlerThread2.getLooper());
        this.WakelockPlusApi = new ArrayBlockingQueue<>(10);
    }

    public static final /* synthetic */ void ColorUtilsCompanion(FaceCaptchaCamera2Fragment faceCaptchaCamera2Fragment, CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
        CameraDevice cameraDevice = faceCaptchaCamera2Fragment.ColorUtils;
        if (cameraDevice == null || faceCaptchaCamera2Fragment.ArtificialStackFrames == null) {
            return;
        }
        faceCaptchaCamera2Fragment.WakelockPlusApiCodec = cameraCaptureSession;
        Intrinsics.checkNotNull(cameraDevice);
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
        AutoFitSurfaceView autoFitSurfaceView = faceCaptchaCamera2Fragment.ArtificialStackFrames;
        Intrinsics.checkNotNull(autoFitSurfaceView);
        SurfaceHolder holder = autoFitSurfaceView.getHolder();
        Intrinsics.checkNotNullExpressionValue(holder, "");
        builderCreateCaptureRequest.addTarget(holder.getSurface());
        Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "");
        CameraCaptureSession cameraCaptureSession2 = faceCaptchaCamera2Fragment.WakelockPlusApiCodec;
        if (cameraCaptureSession2 != null) {
            cameraCaptureSession2.setRepeatingRequest(builderCreateCaptureRequest.build(), null, faceCaptchaCamera2Fragment.FlutterError);
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(final FaceCaptchaCamera2Fragment faceCaptchaCamera2Fragment, final CameraDevice cameraDevice) throws CameraAccessException {
        Object next;
        faceCaptchaCamera2Fragment.ColorUtils = cameraDevice;
        if (faceCaptchaCamera2Fragment.ArtificialStackFrames == null || cameraDevice == null) {
            return;
        }
        Object obj = ((CameraCharacteristics) faceCaptchaCamera2Fragment.IsEnabledMessageCompanion.getValue()).get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        Intrinsics.checkNotNull(obj);
        Size[] outputSizes = ((StreamConfigurationMap) obj).getOutputSizes(256);
        Intrinsics.checkNotNullExpressionValue(outputSizes, "");
        ArraysKt.joinToString$default(outputSizes, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        Iterator it = ArraysKt.sortedWith(outputSizes, new Comparator<T>() { // from class: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$getBestSupportedImageSize$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Size size = (Size) t;
                Size size2 = (Size) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(size.getWidth() * size.getHeight()), Integer.valueOf(size2.getWidth() * size2.getHeight()));
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Size size = (Size) next;
            if (size.getWidth() * size.getHeight() > 153600) {
                break;
            }
        }
        Size size2 = (Size) next;
        if (size2 == null) {
            size2 = new Size(320, 480);
        }
        ImageReader imageReaderNewInstance = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), 256, 10);
        faceCaptchaCamera2Fragment.WakelockPlusApiCompanion = imageReaderNewInstance;
        if (imageReaderNewInstance != null) {
            imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$onCameraOpened$1
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    Image imageAcquireNextImage = imageReader.acquireNextImage();
                    String unused = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
                    Intrinsics.checkNotNullExpressionValue(imageAcquireNextImage, "");
                    imageAcquireNextImage.getTimestamp();
                    this.ColorUtilsCompanion.WakelockPlusApi.add(imageAcquireNextImage);
                }
            }, faceCaptchaCamera2Fragment.Messages_gKt);
        }
        AutoFitSurfaceView autoFitSurfaceView = faceCaptchaCamera2Fragment.ArtificialStackFrames;
        Intrinsics.checkNotNull(autoFitSurfaceView);
        SurfaceHolder holder = autoFitSurfaceView.getHolder();
        Intrinsics.checkNotNullExpressionValue(holder, "");
        Surface surface = holder.getSurface();
        ImageReader imageReader = faceCaptchaCamera2Fragment.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(imageReader);
        cameraDevice.createCaptureSession(CollectionsKt.listOf((Object[]) new Surface[]{surface, imageReader.getSurface()}), new CameraCaptureSession.StateCallback() { // from class: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$onCameraOpened$2
            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public final void onConfigured(CameraCaptureSession p0) throws CameraAccessException {
                Intrinsics.checkNotNullParameter(p0, "");
                FaceCaptchaCamera2Fragment.ColorUtilsCompanion(this.ColorUtilsCompanion, p0);
            }

            @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
            public final void onConfigureFailed(CameraCaptureSession p0) {
                Intrinsics.checkNotNullParameter(p0, "");
                StringBuilder sb = new StringBuilder("Camera ");
                sb.append(cameraDevice.getId());
                sb.append(" session configuration failed");
                String string = sb.toString();
                RuntimeException runtimeException = new RuntimeException(string);
                String unused = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
                RuntimeException runtimeException2 = runtimeException;
                DebugHelper.Companion companion = DebugHelper.INSTANCE;
                DebugHelper debugHelperFlutterError = DebugHelper.Companion.FlutterError();
                Intrinsics.checkNotNullParameter(runtimeException2, "");
                debugHelperFlutterError.IsEnabledMessage(runtimeException2.toString());
                this.ColorUtilsCompanion.IsEnabledMessage(FaceCaptchaErrorCode.ERROR_CAMERA_SETUP, string);
            }
        }, faceCaptchaCamera2Fragment.FlutterError);
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        SurfaceHolder holder;
        super.onResume();
        if (!ToggleMessage() || this.ToggleMessageCompanion) {
            return;
        }
        this.ToggleMessageCompanion = true;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        this.ArtificialStackFrames = new AutoFitSurfaceView(contextRequireContext);
        ((FrameLayout) FlutterError(R.id.ColorUtils)).addView(this.ArtificialStackFrames);
        AutoFitSurfaceView autoFitSurfaceView = this.ArtificialStackFrames;
        if (autoFitSurfaceView == null || (holder = autoFitSurfaceView.getHolder()) == null) {
            return;
        }
        holder.addCallback(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$onResume$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/oiti/certiface/camera2/FaceCaptchaCamera2Fragment$onResume$1;", "Landroid/view/SurfaceHolder$Callback;", "Landroid/view/SurfaceHolder;", "p0", "", "p1", "p2", "p3", "", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "surfaceDestroyed"}, k = 1, mv = {1, 4, 2})
    public static final class AnonymousClass1 implements SurfaceHolder.Callback {
        AnonymousClass1() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            AutoFitSurfaceView autoFitSurfaceView = FaceCaptchaCamera2Fragment.this.ArtificialStackFrames;
            if (autoFitSurfaceView != null) {
                Display display = autoFitSurfaceView.getDisplay();
                Intrinsics.checkNotNullExpressionValue(display, "");
                Size sizeFlutterError = CameraSizesKt.FlutterError(display, FaceCaptchaCamera2Fragment.FlutterError(FaceCaptchaCamera2Fragment.this), SurfaceHolder.class);
                String unused = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
                autoFitSurfaceView.getWidth();
                autoFitSurfaceView.getHeight();
                autoFitSurfaceView.setAspectRatio(sizeFlutterError.getWidth(), sizeFlutterError.getHeight());
                View view = FaceCaptchaCamera2Fragment.this.getView();
                if (view != null) {
                    view.post(new Runnable() { // from class: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$onResume$1$surfaceCreated$$inlined$let$lambda$1
                        @Override // java.lang.Runnable
                        public final void run() throws CameraAccessException {
                            FaceCaptchaCamera2Fragment.ToggleMessage(FaceCaptchaCamera2Fragment.this);
                        }
                    });
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder p0) {
            Intrinsics.checkNotNullParameter(p0, "");
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder p0, int p1, int p2, int p3) {
            Intrinsics.checkNotNullParameter(p0, "");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ImageReader imageReader = this.WakelockPlusApiCompanion;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(null, null);
        }
        this.ColorUtilsCompanion.quitSafely();
        this.ToggleMessage.quitSafely();
        while (this.WakelockPlusApi.size() > 0) {
            this.WakelockPlusApi.take().close();
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment
    public final View Messages_gKt() {
        return this.ArtificialStackFrames;
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void IsEnabledMessage(Function1<? super byte[], Unit> p0, Function1<? super Exception, Unit> p1) throws CameraAccessException {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        CameraCaptureSession cameraCaptureSession = this.WakelockPlusApiCodec;
        if (cameraCaptureSession == null && this.WakelockPlusApiCompanion == null) {
            p1.invoke(new RuntimeException("Camera session or imageReader is null"));
            return;
        }
        Intrinsics.checkNotNull(cameraCaptureSession);
        CaptureRequest.Builder builderCreateCaptureRequest = cameraCaptureSession.getDevice().createCaptureRequest(2);
        ImageReader imageReader = this.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(imageReader);
        builderCreateCaptureRequest.addTarget(imageReader.getSurface());
        builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, (byte) 95);
        Intrinsics.checkNotNullExpressionValue(builderCreateCaptureRequest, "");
        CameraCaptureSession cameraCaptureSession2 = this.WakelockPlusApiCodec;
        if (cameraCaptureSession2 != null) {
            cameraCaptureSession2.capture(builderCreateCaptureRequest.build(), new FaceCaptchaCamera2Fragment$takePhoto$1(this, p1, p0), this.FlutterError);
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        try {
            CameraDevice cameraDevice = this.ColorUtils;
            if (cameraDevice != null) {
                cameraDevice.close();
            }
        } catch (Throwable unused) {
        }
    }

    public static final /* synthetic */ CameraManager ColorUtils(FaceCaptchaCamera2Fragment faceCaptchaCamera2Fragment) {
        return (CameraManager) faceCaptchaCamera2Fragment.IsEnabledMessage.getValue();
    }

    public static final /* synthetic */ CameraCharacteristics FlutterError(FaceCaptchaCamera2Fragment faceCaptchaCamera2Fragment) {
        return (CameraCharacteristics) faceCaptchaCamera2Fragment.IsEnabledMessageCompanion.getValue();
    }

    public static final /* synthetic */ void ToggleMessage(final FaceCaptchaCamera2Fragment faceCaptchaCamera2Fragment) throws CameraAccessException {
        final String strWakelockPlusApiCompanioncodec2 = faceCaptchaCamera2Fragment.WakelockPlusApiCompanioncodec2();
        if (strWakelockPlusApiCompanioncodec2 == null) {
            strWakelockPlusApiCompanioncodec2 = "";
        }
        ((CameraManager) faceCaptchaCamera2Fragment.IsEnabledMessage.getValue()).openCamera(strWakelockPlusApiCompanioncodec2, new CameraDevice.StateCallback() { // from class: br.com.oiti.certiface.camera2.FaceCaptchaCamera2Fragment$initializeCamera$1
            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onOpened(CameraDevice p0) throws CameraAccessException {
                Intrinsics.checkNotNullParameter(p0, "");
                FaceCaptchaCamera2Fragment.ColorUtilsCompanion(this.FlutterError, p0);
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onDisconnected(CameraDevice p0) {
                Intrinsics.checkNotNullParameter(p0, "");
                String unused = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
                this.FlutterError.IsEnabledMessage(FaceCaptchaErrorCode.ERROR_CAMERA_SETUP, "Camera disconnected");
            }

            @Override // android.hardware.camera2.CameraDevice.StateCallback
            public final void onError(CameraDevice p0, int p1) {
                Intrinsics.checkNotNullParameter(p0, "");
                StringBuilder sb = new StringBuilder("Camera ");
                sb.append(strWakelockPlusApiCompanioncodec2);
                sb.append(" error: ");
                sb.append(p1);
                String string = sb.toString();
                RuntimeException runtimeException = new RuntimeException(string);
                String unused = FaceCaptchaCamera2Fragment.IsEnabledMessageCompanion;
                runtimeException.getMessage();
                RuntimeException runtimeException2 = runtimeException;
                DebugHelper.Companion companion = DebugHelper.INSTANCE;
                DebugHelper debugHelperFlutterError = DebugHelper.Companion.FlutterError();
                Intrinsics.checkNotNullParameter(runtimeException2, "");
                debugHelperFlutterError.IsEnabledMessage(runtimeException2.toString());
                this.FlutterError.IsEnabledMessage(FaceCaptchaErrorCode.ERROR_CAMERA_SETUP, string);
            }
        }, faceCaptchaCamera2Fragment.FlutterError);
    }

    public final String WakelockPlusApiCompanioncodec2() throws CameraAccessException {
        String[] cameraIdList = ((CameraManager) this.IsEnabledMessage.getValue()).getCameraIdList();
        Intrinsics.checkNotNullExpressionValue(cameraIdList, "");
        for (String str : cameraIdList) {
            CameraCharacteristics cameraCharacteristics = ((CameraManager) this.IsEnabledMessage.getValue()).getCameraCharacteristics(str);
            Intrinsics.checkNotNullExpressionValue(cameraCharacteristics, "");
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            if (num != null && num.intValue() == 0) {
                return str;
            }
        }
        return null;
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final int IsEnabledMessage() {
        Integer num = (Integer) ((CameraCharacteristics) this.IsEnabledMessageCompanion.getValue()).get(CameraCharacteristics.SENSOR_ORIENTATION);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment, androidx.fragment.app.Fragment
    public final /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        HashMap map = this.FlutterError;
        if (map != null) {
            map.clear();
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment
    public final View FlutterError(int i) {
        if (this.FlutterError == null) {
            this.FlutterError = new HashMap();
        }
        View view = (View) this.FlutterError.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View viewFindViewById = view2.findViewById(i);
        this.FlutterError.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // br.com.oiti.certiface.FaceCaptchaFragment
    public final void WakelockPlusApi() {
        HashMap map = this.FlutterError;
        if (map != null) {
            map.clear();
        }
    }
}
