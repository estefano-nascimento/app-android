package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.ZoomControl;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
final class AndroidRZoomImpl implements ZoomControl.ZoomImpl {
    private final CameraCharacteristicsCompat ColorUtilsCompanion;
    private CallbackToFutureAdapter.Completer<Void> IsEnabledMessage;
    private final Range<Float> IsEnabledMessageCompanion;
    private float ColorUtils = 1.0f;
    private float FlutterError = 1.0f;

    AndroidRZoomImpl(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        this.ColorUtilsCompanion = cameraCharacteristicsCompat;
        this.IsEnabledMessageCompanion = (Range) cameraCharacteristicsCompat.IsEnabledMessageCompanion(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final float FlutterError() {
        return ((Float) this.IsEnabledMessageCompanion.getLower()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final float IsEnabledMessage() {
        return ((Float) this.IsEnabledMessageCompanion.getUpper()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final void IsEnabledMessage(Camera2ImplConfig.Builder builder) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.ColorUtils);
        builder.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(key), fValueOf);
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final void ColorUtils() {
        this.ColorUtils = 1.0f;
        CallbackToFutureAdapter.Completer<Void> completer = this.IsEnabledMessage;
        if (completer != null) {
            completer.FlutterError(new CameraControl.OperationCanceledException("Camera is not active."));
            this.IsEnabledMessage = null;
        }
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final void ColorUtilsCompanion(float f, CallbackToFutureAdapter.Completer<Void> completer) {
        this.ColorUtils = f;
        CallbackToFutureAdapter.Completer<Void> completer2 = this.IsEnabledMessage;
        if (completer2 != null) {
            completer2.FlutterError(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.FlutterError = this.ColorUtils;
        this.IsEnabledMessage = completer;
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final void ColorUtilsCompanion(TotalCaptureResult totalCaptureResult) {
        if (this.IsEnabledMessage != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f == null) {
                return;
            }
            if (this.FlutterError == f.floatValue()) {
                this.IsEnabledMessage.FlutterError((Void) null);
                this.IsEnabledMessage = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.ZoomControl.ZoomImpl
    public final Rect IsEnabledMessageCompanion() {
        return (Rect) Preconditions.IsEnabledMessage((Rect) this.ColorUtilsCompanion.IsEnabledMessageCompanion(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }
}
