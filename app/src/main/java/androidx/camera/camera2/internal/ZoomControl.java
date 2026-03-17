package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.CameraControl;
import androidx.camera.core.ZoomState;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.camera.core.internal.ImmutableZoomState;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.view.MutableLiveData;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
final class ZoomControl {
    final ZoomImpl ColorUtils;
    final Executor ColorUtilsCompanion;
    final ZoomStateImpl FlutterError;
    final Camera2CameraControlImpl IsEnabledMessageCompanion;
    final MutableLiveData<ZoomState> WakelockPlusApi;
    boolean IsEnabledMessage = false;
    private Camera2CameraControlImpl.CaptureResultListener ToggleMessage = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.ZoomControl.1
        @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
        public final boolean FlutterError(TotalCaptureResult totalCaptureResult) {
            ZoomControl.this.ColorUtils.ColorUtilsCompanion(totalCaptureResult);
            return false;
        }
    };

    interface ZoomImpl {
        void ColorUtils();

        void ColorUtilsCompanion(float f, CallbackToFutureAdapter.Completer<Void> completer);

        void ColorUtilsCompanion(TotalCaptureResult totalCaptureResult);

        float FlutterError();

        float IsEnabledMessage();

        void IsEnabledMessage(Camera2ImplConfig.Builder builder);

        Rect IsEnabledMessageCompanion();
    }

    ZoomControl(Camera2CameraControlImpl camera2CameraControlImpl, CameraCharacteristicsCompat cameraCharacteristicsCompat, Executor executor) {
        ZoomImpl cropRegionZoomImpl;
        this.IsEnabledMessageCompanion = camera2CameraControlImpl;
        this.ColorUtilsCompanion = executor;
        if (Build.VERSION.SDK_INT >= 30 && cameraCharacteristicsCompat.IsEnabledMessageCompanion(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE) != null) {
            cropRegionZoomImpl = new AndroidRZoomImpl(cameraCharacteristicsCompat);
        } else {
            cropRegionZoomImpl = new CropRegionZoomImpl(cameraCharacteristicsCompat);
        }
        this.ColorUtils = cropRegionZoomImpl;
        ZoomStateImpl zoomStateImpl = new ZoomStateImpl(cropRegionZoomImpl.IsEnabledMessage(), cropRegionZoomImpl.FlutterError());
        this.FlutterError = zoomStateImpl;
        zoomStateImpl.FlutterError(1.0f);
        this.WakelockPlusApi = new MutableLiveData<>(ImmutableZoomState.IsEnabledMessage(zoomStateImpl));
        camera2CameraControlImpl.WakelockPlusApiCompanion.IsEnabledMessageCompanion.add(this.ToggleMessage);
    }

    final ListenableFuture<Void> ColorUtilsCompanion(float f) {
        final ZoomState zoomStateIsEnabledMessage;
        synchronized (this.FlutterError) {
            try {
                this.FlutterError.FlutterError(f);
                zoomStateIsEnabledMessage = ImmutableZoomState.IsEnabledMessage(this.FlutterError);
            } catch (IllegalArgumentException e) {
                return Futures.ColorUtils(e);
            }
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.WakelockPlusApi.setValue(zoomStateIsEnabledMessage);
        } else {
            this.WakelockPlusApi.postValue(zoomStateIsEnabledMessage);
        }
        return CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.camera2.internal.ZoomControl$$ExternalSyntheticLambda0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(final CallbackToFutureAdapter.Completer completer) {
                final ZoomControl zoomControl = this.FlutterError;
                final ZoomState zoomState = zoomStateIsEnabledMessage;
                zoomControl.ColorUtilsCompanion.execute(new Runnable() { // from class: androidx.camera.camera2.internal.ZoomControl$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        zoomControl.FlutterError(completer, zoomState);
                    }
                });
                return "setZoomRatio";
            }
        });
    }

    final void FlutterError(CallbackToFutureAdapter.Completer<Void> completer, ZoomState zoomState) {
        ZoomState zoomStateIsEnabledMessage;
        if (!this.IsEnabledMessage) {
            synchronized (this.FlutterError) {
                this.FlutterError.FlutterError(1.0f);
                zoomStateIsEnabledMessage = ImmutableZoomState.IsEnabledMessage(this.FlutterError);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.WakelockPlusApi.setValue(zoomStateIsEnabledMessage);
            } else {
                this.WakelockPlusApi.postValue(zoomStateIsEnabledMessage);
            }
            completer.FlutterError(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.WakelockPlusApi.setValue(zoomState);
        } else {
            this.WakelockPlusApi.postValue(zoomState);
        }
        this.ColorUtils.ColorUtilsCompanion(zoomState.IsEnabledMessage(), completer);
        this.IsEnabledMessageCompanion.ToggleMessageCompanion();
    }

    static ZoomState ColorUtils(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        ZoomImpl cropRegionZoomImpl;
        if (Build.VERSION.SDK_INT >= 30 && cameraCharacteristicsCompat.IsEnabledMessageCompanion(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE) != null) {
            cropRegionZoomImpl = new AndroidRZoomImpl(cameraCharacteristicsCompat);
        } else {
            cropRegionZoomImpl = new CropRegionZoomImpl(cameraCharacteristicsCompat);
        }
        ZoomStateImpl zoomStateImpl = new ZoomStateImpl(cropRegionZoomImpl.IsEnabledMessage(), cropRegionZoomImpl.FlutterError());
        zoomStateImpl.FlutterError(1.0f);
        return ImmutableZoomState.IsEnabledMessage(zoomStateImpl);
    }
}
