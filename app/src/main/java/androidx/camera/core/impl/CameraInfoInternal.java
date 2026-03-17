package androidx.camera.core.impl;

import androidx.camera.core.CameraInfo;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public interface CameraInfoInternal extends CameraInfo {
    Quirks ColorUtils();

    Integer ColorUtilsCompanion();

    String FlutterError();

    void FlutterError(CameraCaptureCallback cameraCaptureCallback);

    void IsEnabledMessageCompanion(Executor executor, CameraCaptureCallback cameraCaptureCallback);
}
