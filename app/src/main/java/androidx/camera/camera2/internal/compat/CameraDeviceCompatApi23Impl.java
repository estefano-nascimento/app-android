package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.CameraCaptureSessionCompat;
import androidx.camera.camera2.internal.compat.CameraDeviceCompatBaseImpl;
import androidx.camera.camera2.internal.compat.params.InputConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.core.util.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class CameraDeviceCompatApi23Impl extends CameraDeviceCompatBaseImpl {
    CameraDeviceCompatApi23Impl(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    static CameraDeviceCompatApi23Impl FlutterError(CameraDevice cameraDevice, Handler handler) {
        return new CameraDeviceCompatApi23Impl(cameraDevice, new CameraDeviceCompatBaseImpl.CameraDeviceCompatParamsApi21(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.CameraDeviceCompatBaseImpl, androidx.camera.camera2.internal.compat.CameraDeviceCompat.CameraDeviceCompatImpl
    public void IsEnabledMessage(SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessException {
        IsEnabledMessage(this.IsEnabledMessage, sessionConfigurationCompat);
        CameraCaptureSessionCompat.StateCallbackExecutorWrapper stateCallbackExecutorWrapper = new CameraCaptureSessionCompat.StateCallbackExecutorWrapper(sessionConfigurationCompat.IsEnabledMessage(), sessionConfigurationCompat.FlutterError());
        List<Surface> listColorUtilsCompanion = ColorUtilsCompanion(sessionConfigurationCompat.ColorUtilsCompanion());
        Handler handler = ((CameraDeviceCompatBaseImpl.CameraDeviceCompatParamsApi21) Preconditions.IsEnabledMessage((CameraDeviceCompatBaseImpl.CameraDeviceCompatParamsApi21) this.ColorUtilsCompanion)).IsEnabledMessageCompanion;
        InputConfigurationCompat inputConfigurationCompatIsEnabledMessageCompanion = sessionConfigurationCompat.IsEnabledMessageCompanion();
        if (inputConfigurationCompatIsEnabledMessageCompanion != null) {
            InputConfiguration inputConfiguration = (InputConfiguration) inputConfigurationCompatIsEnabledMessageCompanion.IsEnabledMessage();
            Preconditions.IsEnabledMessage(inputConfiguration);
            this.IsEnabledMessage.createReprocessableCaptureSession(inputConfiguration, listColorUtilsCompanion, stateCallbackExecutorWrapper, handler);
        } else if (sessionConfigurationCompat.ColorUtils() == 1) {
            this.IsEnabledMessage.createConstrainedHighSpeedCaptureSession(listColorUtilsCompanion, stateCallbackExecutorWrapper, handler);
        } else {
            FlutterError(this.IsEnabledMessage, listColorUtilsCompanion, stateCallbackExecutorWrapper, handler);
        }
    }
}
