package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class ExposureControl {
    final Camera2CameraControlImpl ColorUtils;
    final Executor ColorUtilsCompanion;
    boolean FlutterError = false;
    final ExposureStateImpl IsEnabledMessage;
    Camera2CameraControlImpl.CaptureResultListener IsEnabledMessageCompanion;
    CallbackToFutureAdapter.Completer<Integer> WakelockPlusApiCompanion;

    ExposureControl(Camera2CameraControlImpl camera2CameraControlImpl, CameraCharacteristicsCompat cameraCharacteristicsCompat, Executor executor) {
        this.ColorUtils = camera2CameraControlImpl;
        this.IsEnabledMessage = new ExposureStateImpl(cameraCharacteristicsCompat);
        this.ColorUtilsCompanion = executor;
    }

    static /* synthetic */ boolean IsEnabledMessage(int i, CallbackToFutureAdapter.Completer completer, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
        if (num != null && num2 != null) {
            int iIntValue = num.intValue();
            if ((iIntValue != 2 && iIntValue != 3 && iIntValue != 4) || num2.intValue() != i) {
                return false;
            }
            completer.FlutterError(Integer.valueOf(i));
            return true;
        }
        if (num2 == null || num2.intValue() != i) {
            return false;
        }
        completer.FlutterError(Integer.valueOf(i));
        return true;
    }

    final void ColorUtilsCompanion() {
        CallbackToFutureAdapter.Completer<Integer> completer = this.WakelockPlusApiCompanion;
        if (completer != null) {
            completer.FlutterError(new CameraControl.OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.WakelockPlusApiCompanion = null;
        }
        Camera2CameraControlImpl.CaptureResultListener captureResultListener = this.IsEnabledMessageCompanion;
        if (captureResultListener != null) {
            this.ColorUtils.WakelockPlusApiCompanion.IsEnabledMessageCompanion.remove(captureResultListener);
            this.IsEnabledMessageCompanion = null;
        }
    }
}
