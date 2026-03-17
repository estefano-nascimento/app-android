package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class CameraValidator {
    private CameraValidator() {
    }

    public static void FlutterError(Context context, CameraRepository cameraRepository, CameraSelector cameraSelector) throws CameraIdListIncorrectException {
        Integer numIsEnabledMessageCompanion;
        if (cameraSelector != null) {
            try {
                numIsEnabledMessageCompanion = cameraSelector.IsEnabledMessageCompanion();
                if (numIsEnabledMessageCompanion == null) {
                    Logger.IsEnabledMessageCompanion();
                    return;
                }
            } catch (IllegalStateException unused) {
                Logger.IsEnabledMessage("CameraValidator");
                return;
            }
        } else {
            numIsEnabledMessageCompanion = null;
        }
        Logger.ColorUtilsCompanion();
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (cameraSelector == null || numIsEnabledMessageCompanion.intValue() == 1)) {
                CameraSelector.IsEnabledMessage.FlutterError(cameraRepository.ColorUtilsCompanion()).iterator().next();
            }
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (cameraSelector == null || numIsEnabledMessageCompanion.intValue() == 0) {
                    CameraSelector.ColorUtilsCompanion.FlutterError(cameraRepository.ColorUtilsCompanion()).iterator().next();
                }
            }
        } catch (IllegalArgumentException e) {
            cameraRepository.ColorUtilsCompanion();
            Logger.FlutterError();
            throw new CameraIdListIncorrectException("Expected camera missing from device.", e);
        }
    }

    public static class CameraIdListIncorrectException extends Exception {
        public CameraIdListIncorrectException(String str, Throwable th) {
            super(str, th);
        }
    }
}
