package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.core.impl.CameraCaptureCallback;

/* JADX INFO: loaded from: classes6.dex */
final class CaptureCallbackContainer extends CameraCaptureCallback {
    final CameraCaptureSession.CaptureCallback IsEnabledMessage;

    private CaptureCallbackContainer(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.IsEnabledMessage = captureCallback;
    }

    static CaptureCallbackContainer FlutterError(CameraCaptureSession.CaptureCallback captureCallback) {
        return new CaptureCallbackContainer(captureCallback);
    }
}
