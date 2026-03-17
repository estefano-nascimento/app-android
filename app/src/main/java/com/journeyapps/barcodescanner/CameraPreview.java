package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.OrientationEventListener;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.camera.CameraInstance;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.journeyapps.barcodescanner.camera.CameraSurface;
import com.journeyapps.barcodescanner.camera.CameraThread;
import com.journeyapps.barcodescanner.camera.CenterCropStrategy;
import com.journeyapps.barcodescanner.camera.DisplayConfiguration;
import com.journeyapps.barcodescanner.camera.FitCenterStrategy;
import com.journeyapps.barcodescanner.camera.FitXYStrategy;
import com.journeyapps.barcodescanner.camera.PreviewScalingStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class CameraPreview extends ViewGroup {
    private static final String FlutterError = "CameraPreview";
    private int ArtificialStackFrames;
    Rect ColorUtils;
    private CameraSettings ColorUtilsCompanion;
    private final Handler.Callback CoroutineDebuggingKt;
    private Handler ICustomTabsCallback;
    private RotationCallback ICustomTabsCallbackDefault;
    private TextureView ICustomTabsCallbackStub;
    private SurfaceView ICustomTabsCallbackStubProxy;
    private final SurfaceHolder.Callback ICustomTabsCallback_Parcel;
    private Rect ICustomTabsService;
    private boolean ICustomTabsServiceDefault;
    private boolean IEngagementSignalsCallback;
    private WindowManager IEngagementSignalsCallbackDefault;
    CameraInstance IsEnabledMessage;
    private Size IsEnabledMessageCompanion;
    Size Messages_gKt;
    private DisplayConfiguration ToggleMessage;
    private Size ToggleMessageCompanion;
    List<StateListener> WakelockPlusApi;
    private Rect WakelockPlusApiCodec;
    private final StateListener WakelockPlusApiCompanion;
    private Size WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private double WakelockPlusApiCompanioncodec2;
    private RotationListener _BOUNDARY;
    private PreviewScalingStrategy _CREATION;

    public interface StateListener {
        void ColorUtilsCompanion();

        void ColorUtilsCompanion(Exception exc);

        void FlutterError();

        void IsEnabledMessage();

        void IsEnabledMessageCompanion();
    }

    protected void IsEnabledMessage() {
    }

    static /* synthetic */ void FlutterError(CameraPreview cameraPreview, Size size) {
        cameraPreview.Messages_gKt = size;
        Size size2 = cameraPreview.IsEnabledMessageCompanion;
        if (size2 != null) {
            if (size2 != null && size != null && cameraPreview.ToggleMessage != null) {
                int i = size.ColorUtilsCompanion;
                int i2 = cameraPreview.Messages_gKt.IsEnabledMessage;
                int i3 = cameraPreview.IsEnabledMessageCompanion.ColorUtilsCompanion;
                int i4 = cameraPreview.IsEnabledMessageCompanion.IsEnabledMessage;
                DisplayConfiguration displayConfiguration = cameraPreview.ToggleMessage;
                Rect rectFlutterError = displayConfiguration.IsEnabledMessage.FlutterError(cameraPreview.Messages_gKt, displayConfiguration.ColorUtilsCompanion);
                if (rectFlutterError.width() > 0 && rectFlutterError.height() > 0) {
                    cameraPreview.ICustomTabsService = rectFlutterError;
                    Rect rect = new Rect(0, 0, i3, i4);
                    Rect rect2 = cameraPreview.ICustomTabsService;
                    Rect rect3 = new Rect(rect);
                    rect3.intersect(rect2);
                    if (cameraPreview.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
                        rect3.inset(Math.max(0, (rect3.width() - cameraPreview.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion) / 2), Math.max(0, (rect3.height() - cameraPreview.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) / 2));
                    } else {
                        int iMin = (int) Math.min(((double) rect3.width()) * cameraPreview.WakelockPlusApiCompanioncodec2, ((double) rect3.height()) * cameraPreview.WakelockPlusApiCompanioncodec2);
                        rect3.inset(iMin, iMin);
                        if (rect3.height() > rect3.width()) {
                            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
                        }
                    }
                    cameraPreview.ColorUtils = rect3;
                    Rect rect4 = new Rect(cameraPreview.ColorUtils);
                    rect4.offset(-cameraPreview.ICustomTabsService.left, -cameraPreview.ICustomTabsService.top);
                    Rect rect5 = new Rect((rect4.left * i) / cameraPreview.ICustomTabsService.width(), (rect4.top * i2) / cameraPreview.ICustomTabsService.height(), (rect4.right * i) / cameraPreview.ICustomTabsService.width(), (rect4.bottom * i2) / cameraPreview.ICustomTabsService.height());
                    cameraPreview.WakelockPlusApiCodec = rect5;
                    if (rect5.width() <= 0 || cameraPreview.WakelockPlusApiCodec.height() <= 0) {
                        cameraPreview.WakelockPlusApiCodec = null;
                        cameraPreview.ColorUtils = null;
                    } else {
                        cameraPreview.WakelockPlusApiCompanion.ColorUtilsCompanion();
                    }
                }
                cameraPreview.requestLayout();
                cameraPreview.WakelockPlusApiCompanion();
                return;
            }
            cameraPreview.WakelockPlusApiCodec = null;
            cameraPreview.ColorUtils = null;
            cameraPreview.ICustomTabsService = null;
            throw new IllegalStateException("containerSize or previewSize is not set yet");
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.CameraPreview$1, reason: invalid class name */
    class AnonymousClass1 implements TextureView.SurfaceTextureListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        AnonymousClass1() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            CameraPreview.this.ToggleMessageCompanion = new Size(i, i2);
            CameraPreview.this.WakelockPlusApiCompanion();
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.CameraPreview$4, reason: invalid class name */
    class AnonymousClass4 implements RotationCallback {
        AnonymousClass4() {
        }

        @Override // com.journeyapps.barcodescanner.RotationCallback
        public final void FlutterError() {
            CameraPreview.this.ICustomTabsCallback.postDelayed(new Runnable() { // from class: com.journeyapps.barcodescanner.CameraPreview$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CameraPreview.IsEnabledMessage(CameraPreview.this);
                }
            }, 250L);
        }
    }

    public CameraPreview(Context context) {
        super(context);
        this.IEngagementSignalsCallback = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.ArtificialStackFrames = -1;
        this.WakelockPlusApi = new ArrayList();
        this.ColorUtilsCompanion = new CameraSettings();
        this.ColorUtils = null;
        this.WakelockPlusApiCodec = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.WakelockPlusApiCompanioncodec2 = 0.1d;
        this._CREATION = null;
        this.ICustomTabsServiceDefault = false;
        this.ICustomTabsCallback_Parcel = new SurfaceHolder.Callback() { // from class: com.journeyapps.barcodescanner.CameraPreview.2
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                CameraPreview.this.ToggleMessageCompanion = null;
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                if (surfaceHolder != null) {
                    CameraPreview.this.ToggleMessageCompanion = new Size(i2, i3);
                    CameraPreview.this.WakelockPlusApiCompanion();
                    return;
                }
                String unused = CameraPreview.FlutterError;
            }
        };
        this.CoroutineDebuggingKt = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.CameraPreview.3
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == R.id.zxing_prewiew_size_ready) {
                    CameraPreview.FlutterError(CameraPreview.this, (Size) message.obj);
                    return true;
                }
                if (message.what == R.id.zxing_camera_error) {
                    Exception exc = (Exception) message.obj;
                    if (CameraPreview.this.IsEnabledMessage == null) {
                        return false;
                    }
                    CameraPreview.this.FlutterError();
                    CameraPreview.this.WakelockPlusApiCompanion.ColorUtilsCompanion(exc);
                    return false;
                }
                if (message.what != R.id.zxing_camera_closed) {
                    return false;
                }
                CameraPreview.this.WakelockPlusApiCompanion.IsEnabledMessage();
                return false;
            }
        };
        this.ICustomTabsCallbackDefault = new AnonymousClass4();
        this.WakelockPlusApiCompanion = new StateListener() { // from class: com.journeyapps.barcodescanner.CameraPreview.5
            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).ColorUtilsCompanion();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessageCompanion() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).IsEnabledMessageCompanion();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void FlutterError() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).FlutterError();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion(Exception exc) {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).ColorUtilsCompanion(exc);
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessage() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).IsEnabledMessage();
                }
            }
        };
        ColorUtilsCompanion(context, null);
    }

    public CameraPreview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IEngagementSignalsCallback = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.ArtificialStackFrames = -1;
        this.WakelockPlusApi = new ArrayList();
        this.ColorUtilsCompanion = new CameraSettings();
        this.ColorUtils = null;
        this.WakelockPlusApiCodec = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.WakelockPlusApiCompanioncodec2 = 0.1d;
        this._CREATION = null;
        this.ICustomTabsServiceDefault = false;
        this.ICustomTabsCallback_Parcel = new SurfaceHolder.Callback() { // from class: com.journeyapps.barcodescanner.CameraPreview.2
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                CameraPreview.this.ToggleMessageCompanion = null;
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                if (surfaceHolder != null) {
                    CameraPreview.this.ToggleMessageCompanion = new Size(i2, i3);
                    CameraPreview.this.WakelockPlusApiCompanion();
                    return;
                }
                String unused = CameraPreview.FlutterError;
            }
        };
        this.CoroutineDebuggingKt = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.CameraPreview.3
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == R.id.zxing_prewiew_size_ready) {
                    CameraPreview.FlutterError(CameraPreview.this, (Size) message.obj);
                    return true;
                }
                if (message.what == R.id.zxing_camera_error) {
                    Exception exc = (Exception) message.obj;
                    if (CameraPreview.this.IsEnabledMessage == null) {
                        return false;
                    }
                    CameraPreview.this.FlutterError();
                    CameraPreview.this.WakelockPlusApiCompanion.ColorUtilsCompanion(exc);
                    return false;
                }
                if (message.what != R.id.zxing_camera_closed) {
                    return false;
                }
                CameraPreview.this.WakelockPlusApiCompanion.IsEnabledMessage();
                return false;
            }
        };
        this.ICustomTabsCallbackDefault = new AnonymousClass4();
        this.WakelockPlusApiCompanion = new StateListener() { // from class: com.journeyapps.barcodescanner.CameraPreview.5
            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).ColorUtilsCompanion();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessageCompanion() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).IsEnabledMessageCompanion();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void FlutterError() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).FlutterError();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion(Exception exc) {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).ColorUtilsCompanion(exc);
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessage() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).IsEnabledMessage();
                }
            }
        };
        ColorUtilsCompanion(context, attributeSet);
    }

    public CameraPreview(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.IEngagementSignalsCallback = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.ArtificialStackFrames = -1;
        this.WakelockPlusApi = new ArrayList();
        this.ColorUtilsCompanion = new CameraSettings();
        this.ColorUtils = null;
        this.WakelockPlusApiCodec = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        this.WakelockPlusApiCompanioncodec2 = 0.1d;
        this._CREATION = null;
        this.ICustomTabsServiceDefault = false;
        this.ICustomTabsCallback_Parcel = new SurfaceHolder.Callback() { // from class: com.journeyapps.barcodescanner.CameraPreview.2
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                CameraPreview.this.ToggleMessageCompanion = null;
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i22, int i3) {
                if (surfaceHolder != null) {
                    CameraPreview.this.ToggleMessageCompanion = new Size(i22, i3);
                    CameraPreview.this.WakelockPlusApiCompanion();
                    return;
                }
                String unused = CameraPreview.FlutterError;
            }
        };
        this.CoroutineDebuggingKt = new Handler.Callback() { // from class: com.journeyapps.barcodescanner.CameraPreview.3
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == R.id.zxing_prewiew_size_ready) {
                    CameraPreview.FlutterError(CameraPreview.this, (Size) message.obj);
                    return true;
                }
                if (message.what == R.id.zxing_camera_error) {
                    Exception exc = (Exception) message.obj;
                    if (CameraPreview.this.IsEnabledMessage == null) {
                        return false;
                    }
                    CameraPreview.this.FlutterError();
                    CameraPreview.this.WakelockPlusApiCompanion.ColorUtilsCompanion(exc);
                    return false;
                }
                if (message.what != R.id.zxing_camera_closed) {
                    return false;
                }
                CameraPreview.this.WakelockPlusApiCompanion.IsEnabledMessage();
                return false;
            }
        };
        this.ICustomTabsCallbackDefault = new AnonymousClass4();
        this.WakelockPlusApiCompanion = new StateListener() { // from class: com.journeyapps.barcodescanner.CameraPreview.5
            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).ColorUtilsCompanion();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessageCompanion() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).IsEnabledMessageCompanion();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void FlutterError() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).FlutterError();
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void ColorUtilsCompanion(Exception exc) {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).ColorUtilsCompanion(exc);
                }
            }

            @Override // com.journeyapps.barcodescanner.CameraPreview.StateListener
            public final void IsEnabledMessage() {
                Iterator it = CameraPreview.this.WakelockPlusApi.iterator();
                while (it.hasNext()) {
                    ((StateListener) it.next()).IsEnabledMessage();
                }
            }
        };
        ColorUtilsCompanion(context, attributeSet);
    }

    private void ColorUtilsCompanion(Context context, AttributeSet attributeSet) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        ColorUtils(attributeSet);
        this.IEngagementSignalsCallbackDefault = (WindowManager) context.getSystemService("window");
        this.ICustomTabsCallback = new Handler(this.CoroutineDebuggingKt);
        this._BOUNDARY = new RotationListener();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.IEngagementSignalsCallback) {
            TextureView textureView = new TextureView(getContext());
            this.ICustomTabsCallbackStub = textureView;
            textureView.setSurfaceTextureListener(new AnonymousClass1());
            addView(this.ICustomTabsCallbackStub);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.ICustomTabsCallbackStubProxy = surfaceView;
        surfaceView.getHolder().addCallback(this.ICustomTabsCallback_Parcel);
        addView(this.ICustomTabsCallbackStubProxy);
    }

    protected final void ColorUtils(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_camera_preview);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.zxing_camera_preview_zxing_framing_rect_width, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.zxing_camera_preview_zxing_framing_rect_height, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Size(dimension, dimension2);
        }
        this.IEngagementSignalsCallback = typedArrayObtainStyledAttributes.getBoolean(R.styleable.zxing_camera_preview_zxing_use_texture_view, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.zxing_camera_preview_zxing_preview_scaling_strategy, -1);
        if (integer == 1) {
            this._CREATION = new CenterCropStrategy();
        } else if (integer == 2) {
            this._CREATION = new FitCenterStrategy();
        } else if (integer == 3) {
            this._CREATION = new FitXYStrategy();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setTorch(boolean z) {
        this.ICustomTabsServiceDefault = z;
        CameraInstance cameraInstance = this.IsEnabledMessage;
        if (cameraInstance != null) {
            cameraInstance.ColorUtils(z);
        }
    }

    private static Matrix FlutterError(Size size, Size size2) {
        float f;
        float f2 = size.ColorUtilsCompanion / size.IsEnabledMessage;
        float f3 = size2.ColorUtilsCompanion / size2.IsEnabledMessage;
        float f4 = 1.0f;
        if (f2 < f3) {
            float f5 = f3 / f2;
            f = 1.0f;
            f4 = f5;
        } else {
            f = f2 / f3;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f4, f);
        matrix.postTranslate((size.ColorUtilsCompanion - (size.ColorUtilsCompanion * f4)) / 2.0f, (size.IsEnabledMessage - (size.IsEnabledMessage * f)) / 2.0f);
        return matrix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void WakelockPlusApiCompanion() {
        Rect rect;
        Size size = this.ToggleMessageCompanion;
        if (size == null || this.Messages_gKt == null || (rect = this.ICustomTabsService) == null) {
            return;
        }
        if (this.ICustomTabsCallbackStubProxy != null && size.equals(new Size(rect.width(), this.ICustomTabsService.height()))) {
            IsEnabledMessageCompanion(new CameraSurface(this.ICustomTabsCallbackStubProxy.getHolder()));
            return;
        }
        TextureView textureView = this.ICustomTabsCallbackStub;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.Messages_gKt != null) {
            this.ICustomTabsCallbackStub.setTransform(FlutterError(new Size(this.ICustomTabsCallbackStub.getWidth(), this.ICustomTabsCallbackStub.getHeight()), this.Messages_gKt));
        }
        IsEnabledMessageCompanion(new CameraSurface(this.ICustomTabsCallbackStub.getSurfaceTexture()));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Size size = new Size(i3 - i, i4 - i2);
        this.IsEnabledMessageCompanion = size;
        CameraInstance cameraInstance = this.IsEnabledMessage;
        if (cameraInstance != null && cameraInstance.WakelockPlusApi == null) {
            DisplayConfiguration displayConfiguration = new DisplayConfiguration(this.IEngagementSignalsCallbackDefault.getDefaultDisplay().getRotation(), size);
            this.ToggleMessage = displayConfiguration;
            PreviewScalingStrategy fitCenterStrategy = this._CREATION;
            if (fitCenterStrategy == null) {
                if (this.ICustomTabsCallbackStub != null) {
                    fitCenterStrategy = new CenterCropStrategy();
                } else {
                    fitCenterStrategy = new FitCenterStrategy();
                }
            }
            displayConfiguration.IsEnabledMessage = fitCenterStrategy;
            CameraInstance cameraInstance2 = this.IsEnabledMessage;
            DisplayConfiguration displayConfiguration2 = this.ToggleMessage;
            cameraInstance2.WakelockPlusApi = displayConfiguration2;
            cameraInstance2.IsEnabledMessageCompanion.ToggleMessageCompanion = displayConfiguration2;
            CameraInstance cameraInstance3 = this.IsEnabledMessage;
            Util.IsEnabledMessage();
            if (cameraInstance3.ToggleMessage) {
                CameraThread cameraThread = cameraInstance3.ColorUtilsCompanion;
                Runnable runnable = cameraInstance3.ToggleMessageCompanion;
                synchronized (cameraThread.ColorUtils) {
                    cameraThread.IsEnabledMessage();
                    cameraThread.FlutterError.post(runnable);
                }
                boolean z2 = this.ICustomTabsServiceDefault;
                if (z2) {
                    this.IsEnabledMessage.ColorUtils(z2);
                }
            } else {
                throw new IllegalStateException("CameraInstance is not open");
            }
        }
        SurfaceView surfaceView = this.ICustomTabsCallbackStubProxy;
        if (surfaceView == null) {
            TextureView textureView = this.ICustomTabsCallbackStub;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.ICustomTabsService;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, this.ICustomTabsService.top, this.ICustomTabsService.right, this.ICustomTabsService.bottom);
        }
    }

    public final void WakelockPlusApi() {
        Util.IsEnabledMessage();
        IsEnabledMessageCompanion();
        if (this.ToggleMessageCompanion != null) {
            WakelockPlusApiCompanion();
        } else {
            SurfaceView surfaceView = this.ICustomTabsCallbackStubProxy;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.ICustomTabsCallback_Parcel);
            } else {
                TextureView textureView = this.ICustomTabsCallbackStub;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        new AnonymousClass1().onSurfaceTextureAvailable(this.ICustomTabsCallbackStub.getSurfaceTexture(), this.ICustomTabsCallbackStub.getWidth(), this.ICustomTabsCallbackStub.getHeight());
                    } else {
                        this.ICustomTabsCallbackStub.setSurfaceTextureListener(new AnonymousClass1());
                    }
                }
            }
        }
        requestLayout();
        this._BOUNDARY.ColorUtils(getContext(), this.ICustomTabsCallbackDefault);
    }

    public void FlutterError() {
        TextureView textureView;
        SurfaceView surfaceView;
        Util.IsEnabledMessage();
        this.ArtificialStackFrames = -1;
        CameraInstance cameraInstance = this.IsEnabledMessage;
        if (cameraInstance == null) {
            this.ICustomTabsCallback.sendEmptyMessage(R.id.zxing_camera_closed);
        } else {
            Util.IsEnabledMessage();
            if (!cameraInstance.ToggleMessage) {
                cameraInstance.ColorUtils = true;
            } else {
                CameraThread cameraThread = cameraInstance.ColorUtilsCompanion;
                Runnable runnable = cameraInstance.IsEnabledMessage;
                synchronized (cameraThread.ColorUtils) {
                    cameraThread.IsEnabledMessage();
                    cameraThread.FlutterError.post(runnable);
                }
            }
            cameraInstance.ToggleMessage = false;
            this.IsEnabledMessage = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        }
        if (this.ToggleMessageCompanion == null && (surfaceView = this.ICustomTabsCallbackStubProxy) != null) {
            surfaceView.getHolder().removeCallback(this.ICustomTabsCallback_Parcel);
        }
        if (this.ToggleMessageCompanion == null && (textureView = this.ICustomTabsCallbackStub) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.IsEnabledMessageCompanion = null;
        this.Messages_gKt = null;
        this.WakelockPlusApiCodec = null;
        RotationListener rotationListener = this._BOUNDARY;
        OrientationEventListener orientationEventListener = rotationListener.ColorUtilsCompanion;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        rotationListener.ColorUtilsCompanion = null;
        rotationListener.FlutterError = null;
        rotationListener.ColorUtils = null;
        this.WakelockPlusApiCompanion.FlutterError();
    }

    public void setMarginFraction(double d) {
        if (d >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.WakelockPlusApiCompanioncodec2 = d;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.ICustomTabsServiceDefault);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    static /* synthetic */ void IsEnabledMessage(CameraPreview cameraPreview) {
        if (cameraPreview.IsEnabledMessage == null || cameraPreview.IEngagementSignalsCallbackDefault.getDefaultDisplay().getRotation() == cameraPreview.ArtificialStackFrames) {
            return;
        }
        cameraPreview.FlutterError();
        cameraPreview.WakelockPlusApi();
    }

    private void IsEnabledMessageCompanion() {
        if (this.IsEnabledMessage != null) {
            return;
        }
        CameraInstance cameraInstance = new CameraInstance(getContext());
        CameraSettings cameraSettings = this.ColorUtilsCompanion;
        if (!cameraInstance.ToggleMessage) {
            cameraInstance.FlutterError = cameraSettings;
            cameraInstance.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0 = cameraSettings;
        }
        this.IsEnabledMessage = cameraInstance;
        cameraInstance.WakelockPlusApiCompanioncodec2 = this.ICustomTabsCallback;
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        this.ArtificialStackFrames = this.IEngagementSignalsCallbackDefault.getDefaultDisplay().getRotation();
    }

    private void IsEnabledMessageCompanion(CameraSurface cameraSurface) {
        CameraInstance cameraInstance;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 || (cameraInstance = this.IsEnabledMessage) == null) {
            return;
        }
        cameraInstance.WakelockPlusApiCodec = cameraSurface;
        CameraInstance cameraInstance2 = this.IsEnabledMessage;
        Util.IsEnabledMessage();
        if (!cameraInstance2.ToggleMessage) {
            throw new IllegalStateException("CameraInstance is not open");
        }
        CameraThread cameraThread = cameraInstance2.ColorUtilsCompanion;
        Runnable runnable = cameraInstance2.Messages_gKt;
        synchronized (cameraThread.ColorUtils) {
            cameraThread.IsEnabledMessage();
            cameraThread.FlutterError.post(runnable);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        IsEnabledMessage();
        this.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
    }

    public void setUseTextureView(boolean z) {
        this.IEngagementSignalsCallback = z;
    }

    public void setPreviewScalingStrategy(PreviewScalingStrategy previewScalingStrategy) {
        this._CREATION = previewScalingStrategy;
    }

    public void setFramingRectSize(Size size) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = size;
    }

    public void setCameraSettings(CameraSettings cameraSettings) {
        this.ColorUtilsCompanion = cameraSettings;
    }

    public final boolean ToggleMessage() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final Rect ColorUtilsCompanion() {
        return this.WakelockPlusApiCodec;
    }
}
