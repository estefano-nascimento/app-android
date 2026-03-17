package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.impl.utils.Threads;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.view.MutableLiveData;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
final class TorchControl {
    CallbackToFutureAdapter.Completer<Void> ColorUtils;
    final Executor ColorUtilsCompanion;
    final Camera2CameraControlImpl FlutterError;
    boolean IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;
    private final Camera2CameraControlImpl.CaptureResultListener ToggleMessageCompanion;
    boolean WakelockPlusApi;
    final MutableLiveData<Integer> WakelockPlusApiCompanion;

    TorchControl(Camera2CameraControlImpl camera2CameraControlImpl, CameraCharacteristicsCompat cameraCharacteristicsCompat, Executor executor) {
        Camera2CameraControlImpl.CaptureResultListener captureResultListener = new Camera2CameraControlImpl.CaptureResultListener() { // from class: androidx.camera.camera2.internal.TorchControl.1
            @Override // androidx.camera.camera2.internal.Camera2CameraControlImpl.CaptureResultListener
            public final boolean FlutterError(TotalCaptureResult totalCaptureResult) {
                if (TorchControl.this.ColorUtils != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num != null && num.intValue() == 2) == TorchControl.this.WakelockPlusApi) {
                        TorchControl.this.ColorUtils.FlutterError((Void) null);
                        TorchControl.this.ColorUtils = null;
                    }
                }
                return false;
            }
        };
        this.ToggleMessageCompanion = captureResultListener;
        this.FlutterError = camera2CameraControlImpl;
        this.ColorUtilsCompanion = executor;
        Boolean bool = (Boolean) cameraCharacteristicsCompat.IsEnabledMessageCompanion(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        this.IsEnabledMessageCompanion = bool != null && bool.booleanValue();
        this.WakelockPlusApiCompanion = new MutableLiveData<>(0);
        camera2CameraControlImpl.WakelockPlusApiCompanion.IsEnabledMessageCompanion.add(captureResultListener);
    }

    static <T> void IsEnabledMessage(MutableLiveData<T> mutableLiveData, T t) {
        if (Threads.ColorUtils()) {
            mutableLiveData.setValue(t);
        } else {
            mutableLiveData.postValue(t);
        }
    }
}
