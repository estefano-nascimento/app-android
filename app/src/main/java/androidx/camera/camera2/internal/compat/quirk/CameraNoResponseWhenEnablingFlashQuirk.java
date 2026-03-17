package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.internal.compat.quirk.UseTorchAsFlashQuirk;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
class CameraNoResponseWhenEnablingFlashQuirk implements UseTorchAsFlashQuirk {
    CameraNoResponseWhenEnablingFlashQuirk() {
    }

    static boolean ColorUtilsCompanion(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        return "SAMSUNG".equals(Build.BRAND.toUpperCase(Locale.US)) && Build.MODEL.toUpperCase(Locale.US).startsWith("SM-N920") && ((Integer) cameraCharacteristicsCompat.IsEnabledMessageCompanion(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
