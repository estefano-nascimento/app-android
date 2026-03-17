package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.CameraCaptureSessionCompat;
import androidx.camera.camera2.internal.compat.CameraDeviceCompat;
import androidx.camera.camera2.internal.compat.params.OutputConfigurationCompat;
import androidx.camera.camera2.internal.compat.params.SessionConfigurationCompat;
import androidx.camera.core.Logger;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class CameraDeviceCompatBaseImpl implements CameraDeviceCompat.CameraDeviceCompatImpl {
    final Object ColorUtilsCompanion;
    final CameraDevice IsEnabledMessage;

    CameraDeviceCompatBaseImpl(CameraDevice cameraDevice, Object obj) {
        this.IsEnabledMessage = (CameraDevice) Preconditions.IsEnabledMessage(cameraDevice);
        this.ColorUtilsCompanion = obj;
    }

    static List<Surface> ColorUtilsCompanion(List<OutputConfigurationCompat> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<OutputConfigurationCompat> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().ColorUtilsCompanion());
        }
        return arrayList;
    }

    static void IsEnabledMessage(CameraDevice cameraDevice, SessionConfigurationCompat sessionConfigurationCompat) {
        Preconditions.IsEnabledMessage(cameraDevice);
        Preconditions.IsEnabledMessage(sessionConfigurationCompat);
        Preconditions.IsEnabledMessage(sessionConfigurationCompat.FlutterError());
        List<OutputConfigurationCompat> listColorUtilsCompanion = sessionConfigurationCompat.ColorUtilsCompanion();
        if (listColorUtilsCompanion == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (sessionConfigurationCompat.IsEnabledMessage() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        ColorUtilsCompanion(cameraDevice, listColorUtilsCompanion);
    }

    private static void ColorUtilsCompanion(CameraDevice cameraDevice, List<OutputConfigurationCompat> list) {
        cameraDevice.getId();
        Iterator<OutputConfigurationCompat> it = list.iterator();
        while (it.hasNext()) {
            String strFlutterError = it.next().FlutterError();
            if (strFlutterError != null && !strFlutterError.isEmpty()) {
                Logger.IsEnabledMessageCompanion();
            }
        }
    }

    void FlutterError(CameraDevice cameraDevice, List<Surface> list, CameraCaptureSession.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        cameraDevice.createCaptureSession(list, stateCallback, handler);
    }

    @Override // androidx.camera.camera2.internal.compat.CameraDeviceCompat.CameraDeviceCompatImpl
    public void IsEnabledMessage(SessionConfigurationCompat sessionConfigurationCompat) throws CameraAccessException {
        IsEnabledMessage(this.IsEnabledMessage, sessionConfigurationCompat);
        if (sessionConfigurationCompat.IsEnabledMessageCompanion() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        }
        if (sessionConfigurationCompat.ColorUtils() == 1) {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
        CameraCaptureSessionCompat.StateCallbackExecutorWrapper stateCallbackExecutorWrapper = new CameraCaptureSessionCompat.StateCallbackExecutorWrapper(sessionConfigurationCompat.IsEnabledMessage(), sessionConfigurationCompat.FlutterError());
        FlutterError(this.IsEnabledMessage, ColorUtilsCompanion(sessionConfigurationCompat.ColorUtilsCompanion()), stateCallbackExecutorWrapper, ((CameraDeviceCompatParamsApi21) this.ColorUtilsCompanion).IsEnabledMessageCompanion);
    }

    static class CameraDeviceCompatParamsApi21 {
        final Handler IsEnabledMessageCompanion;

        CameraDeviceCompatParamsApi21(Handler handler) {
            this.IsEnabledMessageCompanion = handler;
        }
    }
}
