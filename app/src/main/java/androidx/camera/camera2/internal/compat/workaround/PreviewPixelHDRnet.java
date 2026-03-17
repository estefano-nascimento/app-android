package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.impl.Camera2ImplConfig;
import androidx.camera.camera2.internal.compat.quirk.DeviceQuirks;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import androidx.camera.core.impl.OptionsBundle;
import androidx.camera.core.impl.SessionConfig;

/* JADX INFO: loaded from: classes6.dex */
public class PreviewPixelHDRnet {
    private PreviewPixelHDRnet() {
    }

    public static void IsEnabledMessage(SessionConfig.Builder builder) {
        if (((PreviewPixelHDRnetQuirk) DeviceQuirks.ColorUtilsCompanion(PreviewPixelHDRnetQuirk.class)) == null) {
            return;
        }
        Camera2ImplConfig.Builder builder2 = new Camera2ImplConfig.Builder();
        builder2.ColorUtils.FlutterError(Camera2ImplConfig.ColorUtilsCompanion(CaptureRequest.TONEMAP_MODE), 2);
        builder.ColorUtilsCompanion.IsEnabledMessageCompanion(new Camera2ImplConfig(OptionsBundle.ColorUtils(builder2.ColorUtils)));
    }
}
