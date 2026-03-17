package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.internal.compat.quirk.UseTorchAsFlashQuirk;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class ImageCaptureWashedOutImageQuirk implements UseTorchAsFlashQuirk {
    private static final List<String> IsEnabledMessageCompanion = Arrays.asList("SM-G9300", "SM-G930R", "SM-G930A", "SM-G930V", "SM-G930T", "SM-G930U", "SM-G930P", "SM-SC02H", "SM-SCV33", "SM-G9350", "SM-G935R", "SM-G935A", "SM-G935V", "SM-G935T", "SM-G935U", "SM-G935P");

    static boolean FlutterError(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        return "SAMSUNG".equals(Build.BRAND.toUpperCase(Locale.US)) && IsEnabledMessageCompanion.contains(Build.MODEL.toUpperCase(Locale.US)) && ((Integer) cameraCharacteristicsCompat.IsEnabledMessageCompanion(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
