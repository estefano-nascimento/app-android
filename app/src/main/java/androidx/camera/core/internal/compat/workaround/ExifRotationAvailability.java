package androidx.camera.core.internal.compat.workaround;

import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.internal.compat.quirk.DeviceQuirks;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;

/* JADX INFO: loaded from: classes2.dex */
public class ExifRotationAvailability {
    public static boolean FlutterError() {
        if (((ImageCaptureRotationOptionQuirk) DeviceQuirks.ColorUtils(ImageCaptureRotationOptionQuirk.class)) != null) {
            return ImageCaptureRotationOptionQuirk.ColorUtilsCompanion(CaptureConfig.IsEnabledMessage);
        }
        return true;
    }

    public static boolean ColorUtilsCompanion(ImageProxy imageProxy) {
        return (((ImageCaptureRotationOptionQuirk) DeviceQuirks.ColorUtils(ImageCaptureRotationOptionQuirk.class)) == null || ImageCaptureRotationOptionQuirk.ColorUtilsCompanion(CaptureConfig.IsEnabledMessage)) && imageProxy.ColorUtilsCompanion() == 256;
    }
}
