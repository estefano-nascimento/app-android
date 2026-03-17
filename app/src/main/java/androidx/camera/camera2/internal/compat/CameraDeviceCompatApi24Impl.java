package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraCaptureSessionCompat;
import androidx.camera.camera2.internal.compat.CameraDeviceCompatBaseImpl;
import androidx.camera.camera2.internal.compat.params.InputConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.core.util.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class CameraDeviceCompatApi24Impl extends CameraDeviceCompatApi23Impl {
    CameraDeviceCompatApi24Impl(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    static CameraDeviceCompatApi24Impl ColorUtilsCompanion(CameraDevice cameraDevice, Handler handler) {
        return new CameraDeviceCompatApi24Impl(cameraDevice, new CameraDeviceCompatBaseImpl.CameraDeviceCompatParamsApi21(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.CameraDeviceCompatApi23Impl, androidx.camera.camera2.internal.compat.CameraDeviceCompatBaseImpl, androidx.camera.camera2.internal.compat.CameraDeviceCompat.CameraDeviceCompatImpl
    public void IsEnabledMessage(SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessException {
        IsEnabledMessage(this.IsEnabledMessage, sessionConfigurationCompat);
        CameraCaptureSessionCompat.StateCallbackExecutorWrapper stateCallbackExecutorWrapper = new CameraCaptureSessionCompat.StateCallbackExecutorWrapper(sessionConfigurationCompat.IsEnabledMessage(), sessionConfigurationCompat.FlutterError());
        List<OutputConfigurationCompat> listColorUtilsCompanion = sessionConfigurationCompat.ColorUtilsCompanion();
        Handler handler = ((CameraDeviceCompatBaseImpl.CameraDeviceCompatParamsApi21) Preconditions.IsEnabledMessage((CameraDeviceCompatBaseImpl.CameraDeviceCompatParamsApi21) this.ColorUtilsCompanion)).IsEnabledMessageCompanion;
        InputConfigurationCompat inputConfigurationCompatIsEnabledMessageCompanion = sessionConfigurationCompat.IsEnabledMessageCompanion();
        if (inputConfigurationCompatIsEnabledMessageCompanion != null) {
            InputConfiguration inputConfiguration = (InputConfiguration) inputConfigurationCompatIsEnabledMessageCompanion.IsEnabledMessage();
            Preconditions.IsEnabledMessage(inputConfiguration);
            this.IsEnabledMessage.createReprocessableCaptureSessionByConfigurations(inputConfiguration, SessionConfigurationCompat.ColorUtilsCompanion(listColorUtilsCompanion), stateCallbackExecutorWrapper, handler);
        } else if (sessionConfigurationCompat.ColorUtils() == 1) {
            this.IsEnabledMessage.createConstrainedHighSpeedCaptureSession(ColorUtilsCompanion(listColorUtilsCompanion), stateCallbackExecutorWrapper, handler);
        } else {
            this.IsEnabledMessage.createCaptureSessionByOutputConfigurations(SessionConfigurationCompat.ColorUtilsCompanion(listColorUtilsCompanion), stateCallbackExecutorWrapper, handler);
        }
    }
}
