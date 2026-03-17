package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.CameraCaptureSessionCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
interface SynchronizedCaptureSession {

    public static abstract class StateCallback {
        void ColorUtils(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        void ColorUtilsCompanion(SynchronizedCaptureSession synchronizedCaptureSession, Surface surface) {
        }

        void FlutterError(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        void IsEnabledMessage(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        void IsEnabledMessageCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        void Messages_gKt(SynchronizedCaptureSession synchronizedCaptureSession) {
        }

        void WakelockPlusApiCompanion(SynchronizedCaptureSession synchronizedCaptureSession) {
        }
    }

    int ColorUtils(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    void ColorUtils() throws CameraAccessException;

    void ColorUtilsCompanion();

    StateCallback FlutterError();

    CameraDevice IsEnabledMessage();

    int IsEnabledMessageCompanion(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    ListenableFuture<Void> IsEnabledMessageCompanion(String str);

    void IsEnabledMessageCompanion();

    void Messages_gKt() throws CameraAccessException;

    CameraCaptureSessionCompat WakelockPlusApi();
}
