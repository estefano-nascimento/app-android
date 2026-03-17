package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.Camera2CameraControlImpl;
import androidx.camera.core.impl.CameraCaptureCallback;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class Camera2CameraControlImpl$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ CameraCaptureCallback ColorUtilsCompanion;
    public final /* synthetic */ Camera2CameraControlImpl FlutterError;
    public final /* synthetic */ Executor IsEnabledMessage;

    @Override // java.lang.Runnable
    public final void run() {
        Camera2CameraControlImpl camera2CameraControlImpl = this.FlutterError;
        Executor executor = this.IsEnabledMessage;
        CameraCaptureCallback cameraCaptureCallback = this.ColorUtilsCompanion;
        Camera2CameraControlImpl.CameraCaptureCallbackSet cameraCaptureCallbackSet = camera2CameraControlImpl.ColorUtilsCompanion;
        cameraCaptureCallbackSet.ColorUtils.add(cameraCaptureCallback);
        cameraCaptureCallbackSet.ColorUtilsCompanion.put(cameraCaptureCallback, executor);
    }

    public /* synthetic */ Camera2CameraControlImpl$$ExternalSyntheticLambda7(Camera2CameraControlImpl camera2CameraControlImpl, Executor executor, CameraCaptureCallback cameraCaptureCallback) {
        this.FlutterError = camera2CameraControlImpl;
        this.IsEnabledMessage = executor;
        this.ColorUtilsCompanion = cameraCaptureCallback;
    }
}
