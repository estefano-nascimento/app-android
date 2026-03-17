package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.ZoomControl;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
final class CropRegionZoomImpl implements ZoomControl.ZoomImpl {
    private CallbackToFutureAdapter.Completer<Void> FlutterError;
    private final CameraCharacteristicsCompat IsEnabledMessage;
    private Rect ColorUtils = null;
    private Rect IsEnabledMessageCompanion = null;

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final float FlutterError() {
        return 1.0f;
    }

    CropRegionZoomImpl(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        this.IsEnabledMessage = cameraCharacteristicsCompat;
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final float IsEnabledMessage() {
        Float f = (Float) this.IsEnabledMessage.IsEnabledMessageCompanion(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f != null && f.floatValue() >= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final void IsEnabledMessage(Camera2ImplConfig.Builder builder) {
        if (this.ColorUtils != null) {
            CaptureRequest.Key key = CaptureRequest.SCALER_CROP_REGION;
            Rect rect = this.ColorUtils;
            builder.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(key), rect);
        }
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final void ColorUtils() {
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = null;
        CallbackToFutureAdapter.Completer<Void> completer = this.FlutterError;
        if (completer != null) {
            completer.FlutterError(new CameraControl.OperationCanceledException("Camera is not active."));
            this.FlutterError = null;
        }
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final void ColorUtilsCompanion(float f, CallbackToFutureAdapter.Completer<Void> completer) {
        Rect rect = (Rect) Preconditions.IsEnabledMessage((Rect) this.IsEnabledMessage.IsEnabledMessageCompanion(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
        float fWidth = rect.width() / f;
        float fHeight = rect.height() / f;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        this.ColorUtils = new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
        CallbackToFutureAdapter.Completer<Void> completer2 = this.FlutterError;
        if (completer2 != null) {
            completer2.FlutterError(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.IsEnabledMessageCompanion = this.ColorUtils;
        this.FlutterError = completer;
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final void ColorUtilsCompanion(TotalCaptureResult totalCaptureResult) {
        if (this.FlutterError != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.IsEnabledMessageCompanion;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.FlutterError.FlutterError((Void) null);
            this.FlutterError = null;
            this.IsEnabledMessageCompanion = null;
        }
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final Rect IsEnabledMessageCompanion() {
        Rect rect = this.ColorUtils;
        return rect == null ? (Rect) Preconditions.IsEnabledMessage((Rect) this.IsEnabledMessage.IsEnabledMessageCompanion(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE)) : rect;
    }
}
