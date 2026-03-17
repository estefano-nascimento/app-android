package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.compat.quirk.DeviceQuirks;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* JADX INFO: loaded from: classes6.dex */
public class ImageCapturePixelHDRPlus {
    public static void ColorUtils(int i, Camera2ImplConfig.Builder builder) {
        if (((ImageCapturePixelHDRPlusQuirk) DeviceQuirks.ColorUtilsCompanion(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i == 0) {
            CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
            Boolean bool = Boolean.TRUE;
            builder.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(key), bool);
            return;
        }
        if (i == 1) {
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
            Boolean bool2 = Boolean.FALSE;
            builder.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(key2), bool2);
        }
    }
}
