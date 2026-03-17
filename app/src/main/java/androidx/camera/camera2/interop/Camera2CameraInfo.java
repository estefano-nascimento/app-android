package androidx.camera.camera2.interop;

import androidx.camera.camera2.internal.Camera2CameraInfoImpl;
import androidx.camera.core.CameraInfo;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class Camera2CameraInfo {
    private final Camera2CameraInfoImpl FlutterError;

    public Camera2CameraInfo(Camera2CameraInfoImpl camera2CameraInfoImpl) {
        this.FlutterError = camera2CameraInfoImpl;
    }

    public static Camera2CameraInfo IsEnabledMessageCompanion(CameraInfo cameraInfo) {
        Preconditions.FlutterError(cameraInfo instanceof Camera2CameraInfoImpl, "CameraInfo doesn't contain Camera2 implementation.");
        return ((Camera2CameraInfoImpl) cameraInfo).ColorUtilsCompanion;
    }
}
