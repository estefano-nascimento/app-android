package androidx.camera.camera2.internal.compat.workaround;

import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.CameraQuirks;
import androidx.camera.camera2.internal.compat.quirk.DeviceQuirks;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.camera.camera2.internal.compat.quirk.SamsungPreviewTargetAspectRatioQuirk;
import androidx.camera.core.impl.ImageOutputConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class TargetAspectRatio {

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Ratio {
    }

    public static int ColorUtilsCompanion(ImageOutputConfig imageOutputConfig, CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        if (((SamsungPreviewTargetAspectRatioQuirk) DeviceQuirks.ColorUtilsCompanion(SamsungPreviewTargetAspectRatioQuirk.class)) != null && SamsungPreviewTargetAspectRatioQuirk.FlutterError(imageOutputConfig)) {
            return 1;
        }
        if (((Nexus4AndroidLTargetAspectRatioQuirk) DeviceQuirks.ColorUtilsCompanion(Nexus4AndroidLTargetAspectRatioQuirk.class)) != null) {
            return Nexus4AndroidLTargetAspectRatioQuirk.IsEnabledMessageCompanion();
        }
        AspectRatioLegacyApi21Quirk aspectRatioLegacyApi21Quirk = (AspectRatioLegacyApi21Quirk) CameraQuirks.IsEnabledMessage(cameraCharacteristicsCompat).IsEnabledMessageCompanion(AspectRatioLegacyApi21Quirk.class);
        if (aspectRatioLegacyApi21Quirk != null) {
            return aspectRatioLegacyApi21Quirk.IsEnabledMessageCompanion();
        }
        return 3;
    }
}
