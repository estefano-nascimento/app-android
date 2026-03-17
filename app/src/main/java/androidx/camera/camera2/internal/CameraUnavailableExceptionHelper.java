package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraUnavailableExceptionHelper {
    private CameraUnavailableExceptionHelper() {
    }

    public static CameraUnavailableException FlutterError(CameraAccessExceptionCompat cameraAccessExceptionCompat) {
        int iFlutterError = cameraAccessExceptionCompat.FlutterError();
        int i = 1;
        if (iFlutterError != 1) {
            i = 2;
            if (iFlutterError != 2) {
                i = 3;
                if (iFlutterError != 3) {
                    i = 4;
                    if (iFlutterError != 4) {
                        i = 5;
                        if (iFlutterError != 5) {
                            i = iFlutterError != 10001 ? 0 : 6;
                        }
                    }
                }
            }
        }
        return new CameraUnavailableException(i, cameraAccessExceptionCompat);
    }
}
