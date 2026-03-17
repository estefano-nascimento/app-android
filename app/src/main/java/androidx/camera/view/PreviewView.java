package androidx.camera.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.camera.core.CameraControl;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.FocusMeteringResult;
import androidx.camera.core.Logger;
import androidx.camera.core.Preview;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.ZoomState;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.view.PreviewView;
import androidx.camera.view.PreviewViewImplementation;
import androidx.camera.view.internal.compat.quirk.DeviceQuirks;
import androidx.camera.view.internal.compat.quirk.PreviewOneThirdWiderQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.view.MutableLiveData;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class PreviewView extends FrameLayout {
    private static final ImplementationMode Messages_gKt = ImplementationMode.PERFORMANCE;
    ImplementationMode ColorUtils;
    final MutableLiveData<StreamState> ColorUtilsCompanion;
    final AtomicReference<PreviewStreamStateObserver> FlutterError;
    CameraController IsEnabledMessage;
    PreviewViewImplementation IsEnabledMessageCompanion;
    private final View.OnLayoutChangeListener ToggleMessage;
    final PreviewTransformation ToggleMessageCompanion;
    public final Preview.SurfaceProvider WakelockPlusApi;
    private MotionEvent WakelockPlusApiCodec;
    PreviewViewMeteringPointFactory WakelockPlusApiCompanion;
    private final ScaleGestureDetector WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: loaded from: classes6.dex */
    public enum StreamState {
        IDLE,
        STREAMING
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$1 */
    class AnonymousClass1 implements Preview.SurfaceProvider {
        AnonymousClass1() {
        }

        @Override // androidx.camera.core.Preview.SurfaceProvider
        public final void ColorUtils(final SurfaceRequest surfaceRequest) {
            PreviewViewImplementation surfaceViewImplementation;
            if (!Threads.ColorUtils()) {
                ContextCompat.getMainExecutor(PreviewView.this.getContext()).execute(new Runnable() { // from class: androidx.camera.view.PreviewView$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewView.AnonymousClass1 anonymousClass1 = this.ColorUtilsCompanion;
                        PreviewView.this.WakelockPlusApi.ColorUtils(surfaceRequest);
                    }
                });
                return;
            }
            Logger.ColorUtilsCompanion();
            final CameraInternal cameraInternal = surfaceRequest.IsEnabledMessage;
            Executor mainExecutor = ContextCompat.getMainExecutor(PreviewView.this.getContext());
            final SurfaceRequest.TransformationInfoListener transformationInfoListener = new SurfaceRequest.TransformationInfoListener() { // from class: androidx.camera.view.PreviewView$1$$ExternalSyntheticLambda2
                @Override // androidx.camera.core.SurfaceRequest.TransformationInfoListener
                public final void IsEnabledMessageCompanion(SurfaceRequest.TransformationInfo transformationInfo) {
                    PreviewView.AnonymousClass1 anonymousClass1 = this.FlutterError;
                    CameraInternal cameraInternal2 = cameraInternal;
                    SurfaceRequest surfaceRequest2 = surfaceRequest;
                    Logger.ColorUtilsCompanion();
                    boolean z = cameraInternal2.WakelockPlusApi().ColorUtilsCompanion().intValue() == 0;
                    PreviewTransformation previewTransformation = PreviewView.this.ToggleMessageCompanion;
                    Size size = surfaceRequest2.ColorUtils;
                    Logger.ColorUtilsCompanion();
                    Rect rectIsEnabledMessageCompanion = transformationInfo.IsEnabledMessageCompanion();
                    if (((PreviewOneThirdWiderQuirk) DeviceQuirks.ColorUtils(PreviewOneThirdWiderQuirk.class)) != null) {
                        RectF rectF = new RectF(rectIsEnabledMessageCompanion);
                        Matrix matrix = new Matrix();
                        matrix.setScale(0.75f, 1.0f, rectIsEnabledMessageCompanion.centerX(), rectIsEnabledMessageCompanion.centerY());
                        matrix.mapRect(rectF);
                        rectIsEnabledMessageCompanion = new Rect();
                        rectF.round(rectIsEnabledMessageCompanion);
                    }
                    previewTransformation.IsEnabledMessageCompanion = rectIsEnabledMessageCompanion;
                    previewTransformation.WakelockPlusApi = transformationInfo.IsEnabledMessageCompanion();
                    previewTransformation.IsEnabledMessage = transformationInfo.ColorUtils();
                    previewTransformation.Messages_gKt = transformationInfo.IsEnabledMessage();
                    previewTransformation.FlutterError = size;
                    previewTransformation.ColorUtils = z;
                    PreviewView.this.ColorUtilsCompanion();
                }
            };
            surfaceRequest.WakelockPlusApi = transformationInfoListener;
            surfaceRequest.ToggleMessageCompanion = mainExecutor;
            final SurfaceRequest.TransformationInfo transformationInfo = surfaceRequest.WakelockPlusApiCompanion;
            if (transformationInfo != null) {
                mainExecutor.execute(new Runnable() { // from class: androidx.camera.core.SurfaceRequest$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        transformationInfoListener.IsEnabledMessageCompanion(transformationInfo);
                    }
                });
            }
            PreviewView previewView = PreviewView.this;
            if (PreviewView.ColorUtilsCompanion(surfaceRequest, previewView.ColorUtils)) {
                PreviewView previewView2 = PreviewView.this;
                surfaceViewImplementation = new TextureViewImplementation(previewView2, previewView2.ToggleMessageCompanion);
            } else {
                PreviewView previewView3 = PreviewView.this;
                surfaceViewImplementation = new SurfaceViewImplementation(previewView3, previewView3.ToggleMessageCompanion);
            }
            previewView.IsEnabledMessageCompanion = surfaceViewImplementation;
            final PreviewStreamStateObserver previewStreamStateObserver = new PreviewStreamStateObserver(cameraInternal.WakelockPlusApi(), PreviewView.this.ColorUtilsCompanion, PreviewView.this.IsEnabledMessageCompanion);
            PreviewView.this.FlutterError.set(previewStreamStateObserver);
            cameraInternal.WakelockPlusApiCompanion().FlutterError(ContextCompat.getMainExecutor(PreviewView.this.getContext()), previewStreamStateObserver);
            PreviewView.this.IsEnabledMessageCompanion.IsEnabledMessage(surfaceRequest, new PreviewViewImplementation.OnSurfaceNotInUseListener() { // from class: androidx.camera.view.PreviewView$1$$ExternalSyntheticLambda3
                @Override // androidx.camera.view.PreviewViewImplementation.OnSurfaceNotInUseListener
                public final void ColorUtils() {
                    PreviewView.AnonymousClass1 anonymousClass1 = this.ColorUtils;
                    PreviewStreamStateObserver previewStreamStateObserver2 = previewStreamStateObserver;
                    CameraInternal cameraInternal2 = cameraInternal;
                    if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(PreviewView.this.FlutterError, previewStreamStateObserver2, null)) {
                        previewStreamStateObserver2.IsEnabledMessageCompanion(PreviewView.StreamState.IDLE);
                    }
                    ListenableFuture<Void> listenableFuture = previewStreamStateObserver2.ColorUtils;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(false);
                        previewStreamStateObserver2.ColorUtils = null;
                    }
                    cameraInternal2.WakelockPlusApiCompanion().IsEnabledMessage(previewStreamStateObserver2);
                }
            });
        }
    }

    public PreviewView(Context context) {
        this(context, null);
    }

    public PreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PreviewView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, (byte) 0);
    }

    private PreviewView(Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i, 0);
        ImplementationMode implementationMode = Messages_gKt;
        this.ColorUtils = implementationMode;
        PreviewTransformation previewTransformation = new PreviewTransformation();
        this.ToggleMessageCompanion = previewTransformation;
        this.ColorUtilsCompanion = new MutableLiveData<>(StreamState.IDLE);
        this.FlutterError = new AtomicReference<>();
        this.WakelockPlusApiCompanion = new PreviewViewMeteringPointFactory(previewTransformation);
        this.ToggleMessage = new View.OnLayoutChangeListener() { // from class: androidx.camera.view.PreviewView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                PreviewView previewView = this.IsEnabledMessageCompanion;
                if (i4 - i2 == i8 - i6 && i5 - i3 == i9 - i7) {
                    return;
                }
                previewView.ColorUtilsCompanion();
                previewView.ColorUtils(true);
            }
        };
        this.WakelockPlusApi = new AnonymousClass1();
        Threads.FlutterError();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.ColorUtils, i, 0);
        ViewCompat.IsEnabledMessage(this, context, R.styleable.ColorUtils, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        try {
            setScaleType(ScaleType.IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getInteger(R.styleable.FlutterError, previewTransformation.ColorUtilsCompanion.ToggleMessageCompanion)));
            setImplementationMode(ImplementationMode.FlutterError(typedArrayObtainStyledAttributes.getInteger(R.styleable.IsEnabledMessageCompanion, implementationMode.ColorUtilsCompanion)));
            typedArrayObtainStyledAttributes.recycle();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ScaleGestureDetector(context, new PinchToZoomOnScaleGestureListener());
            if (getBackground() == null) {
                setBackgroundColor(ContextCompat.getColor(getContext(), android.R.color.black));
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        addOnLayoutChangeListener(this.ToggleMessage);
        PreviewViewImplementation previewViewImplementation = this.IsEnabledMessageCompanion;
        if (previewViewImplementation != null) {
            previewViewImplementation.IsEnabledMessageCompanion();
        }
        ColorUtils(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.ToggleMessage);
        PreviewViewImplementation previewViewImplementation = this.IsEnabledMessageCompanion;
        if (previewViewImplementation != null) {
            previewViewImplementation.ColorUtils();
        }
        CameraController cameraController = this.IsEnabledMessage;
        if (cameraController != null) {
            cameraController.IsEnabledMessage();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.IsEnabledMessage == null) {
            return super.onTouchEvent(motionEvent);
        }
        boolean z = motionEvent.getPointerCount() == 1;
        boolean z2 = motionEvent.getAction() == 1;
        boolean z3 = motionEvent.getEventTime() - motionEvent.getDownTime() < ((long) ViewConfiguration.getLongPressTimeout());
        if (!z || !z2 || !z3) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
        }
        this.WakelockPlusApiCodec = motionEvent;
        performClick();
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.IsEnabledMessage != null) {
            MotionEvent motionEvent = this.WakelockPlusApiCodec;
            float x2 = motionEvent != null ? motionEvent.getX() : getWidth() / 2.0f;
            MotionEvent motionEvent2 = this.WakelockPlusApiCodec;
            float y = motionEvent2 != null ? motionEvent2.getY() : getHeight() / 2.0f;
            CameraController cameraController = this.IsEnabledMessage;
            PreviewViewMeteringPointFactory previewViewMeteringPointFactory = this.WakelockPlusApiCompanion;
            if (cameraController.ColorUtils != null) {
                if (!cameraController.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    Logger.ColorUtilsCompanion();
                } else {
                    Logger.ColorUtilsCompanion();
                    cameraController.ICustomTabsCallback.postValue(1);
                    Futures.ColorUtils(cameraController.ColorUtils.Messages_gKt().ColorUtils(new FocusMeteringAction(new FocusMeteringAction.Builder(previewViewMeteringPointFactory.FlutterError(x2, y, 0.16666667f)).ColorUtilsCompanion(previewViewMeteringPointFactory.FlutterError(x2, y, 0.25f), 2))), new FutureCallback<FocusMeteringResult>() { // from class: androidx.camera.view.CameraController.2
                        AnonymousClass2() {
                        }

                        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                        public final /* synthetic */ void IsEnabledMessageCompanion(FocusMeteringResult focusMeteringResult) {
                            FocusMeteringResult focusMeteringResult2 = focusMeteringResult;
                            if (focusMeteringResult2 != null) {
                                boolean z = focusMeteringResult2.FlutterError;
                                Logger.ColorUtilsCompanion();
                                CameraController.this.ICustomTabsCallback.postValue(Integer.valueOf(focusMeteringResult2.FlutterError ? 2 : 3));
                            }
                        }

                        @Override // androidx.camera.core.impl.utils.futures.FutureCallback
                        public final void FlutterError(Throwable th) {
                            if (th instanceof CameraControl.OperationCanceledException) {
                                Logger.ColorUtilsCompanion();
                            } else {
                                Logger.IsEnabledMessageCompanion("CameraController");
                                CameraController.this.ICustomTabsCallback.postValue(4);
                            }
                        }
                    }, CameraXExecutors.FlutterError());
                }
            } else {
                Logger.IsEnabledMessageCompanion();
            }
        }
        this.WakelockPlusApiCodec = null;
        return super.performClick();
    }

    public final void setImplementationMode(ImplementationMode implementationMode) {
        Threads.FlutterError();
        this.ColorUtils = implementationMode;
    }

    public final void setScaleType(ScaleType scaleType) {
        Threads.FlutterError();
        this.ToggleMessageCompanion.ColorUtilsCompanion = scaleType;
        ColorUtilsCompanion();
        ColorUtils(false);
    }

    final void ColorUtilsCompanion() {
        PreviewViewImplementation previewViewImplementation = this.IsEnabledMessageCompanion;
        if (previewViewImplementation != null) {
            previewViewImplementation.ToggleMessageCompanion();
        }
        this.WakelockPlusApiCompanion.ColorUtilsCompanion(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    /* JADX INFO: renamed from: androidx.camera.view.PreviewView$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] FlutterError;
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[ImplementationMode.values().length];
            FlutterError = iArr;
            try {
                iArr[ImplementationMode.COMPATIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[ImplementationMode.PERFORMANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ScaleType.values().length];
            IsEnabledMessageCompanion = iArr2;
            try {
                iArr2[ScaleType.FILL_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[ScaleType.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IsEnabledMessageCompanion[ScaleType.FILL_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IsEnabledMessageCompanion[ScaleType.FIT_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                IsEnabledMessageCompanion[ScaleType.FIT_CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                IsEnabledMessageCompanion[ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum ImplementationMode {
        PERFORMANCE(0),
        COMPATIBLE(1);

        final int ColorUtilsCompanion;

        ImplementationMode(int i) {
            this.ColorUtilsCompanion = i;
        }

        static ImplementationMode FlutterError(int i) {
            for (ImplementationMode implementationMode : values()) {
                if (implementationMode.ColorUtilsCompanion == i) {
                    return implementationMode;
                }
            }
            StringBuilder sb = new StringBuilder("Unknown implementation mode id ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public enum ScaleType {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);

        final int ToggleMessageCompanion;

        ScaleType(int i) {
            this.ToggleMessageCompanion = i;
        }

        static ScaleType IsEnabledMessageCompanion(int i) {
            for (ScaleType scaleType : values()) {
                if (scaleType.ToggleMessageCompanion == i) {
                    return scaleType;
                }
            }
            StringBuilder sb = new StringBuilder("Unknown scale type id ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    class PinchToZoomOnScaleGestureListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        PinchToZoomOnScaleGestureListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            if (PreviewView.this.IsEnabledMessage == null) {
                return true;
            }
            CameraController cameraController = PreviewView.this.IsEnabledMessage;
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (cameraController.ColorUtils != null) {
                if (!cameraController.ToggleMessage) {
                    Logger.ColorUtilsCompanion();
                    return true;
                }
                Logger.ColorUtilsCompanion();
                Threads.FlutterError();
                ZoomState value = cameraController._BOUNDARY.getValue();
                if (value == null) {
                    return true;
                }
                float fMin = Math.min(Math.max(value.IsEnabledMessage() * (scaleFactor > 1.0f ? ((scaleFactor - 1.0f) * 2.0f) + 1.0f : 1.0f - ((1.0f - scaleFactor) * 2.0f)), value.FlutterError()), value.IsEnabledMessageCompanion());
                Threads.FlutterError();
                if (cameraController.ColorUtils == null) {
                    Logger.IsEnabledMessageCompanion();
                    Futures.ColorUtilsCompanion((Object) null);
                    return true;
                }
                cameraController.ColorUtils.Messages_gKt().IsEnabledMessage(fMin);
                return true;
            }
            Logger.IsEnabledMessageCompanion();
            return true;
        }
    }

    public final void setController(CameraController cameraController) {
        Threads.FlutterError();
        CameraController cameraController2 = this.IsEnabledMessage;
        if (cameraController2 != null && cameraController2 != cameraController) {
            cameraController2.IsEnabledMessage();
        }
        this.IsEnabledMessage = cameraController;
        ColorUtils(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void ColorUtils(boolean r7) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.PreviewView.ColorUtils(boolean):void");
    }

    static boolean ColorUtilsCompanion(SurfaceRequest surfaceRequest, ImplementationMode implementationMode) {
        int i;
        boolean zEquals = surfaceRequest.IsEnabledMessage.WakelockPlusApi().IsEnabledMessageCompanion().equals("androidx.camera.camera2.legacy");
        boolean z = DeviceQuirks.ColorUtils(SurfaceViewStretchedQuirk.class) != null;
        if (surfaceRequest.FlutterError || Build.VERSION.SDK_INT <= 24 || zEquals || z || (i = AnonymousClass2.FlutterError[implementationMode.ordinal()]) == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        StringBuilder sb = new StringBuilder("Invalid implementation mode: ");
        sb.append(implementationMode);
        throw new IllegalArgumentException(sb.toString());
    }
}
