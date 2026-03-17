package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.impl.Quirk;

/* JADX INFO: loaded from: classes6.dex */
public class AspectRatioLegacyApi21Quirk implements Quirk {
    public int IsEnabledMessageCompanion() {
        return 2;
    }

    static boolean FlutterError(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        return false;
    }
}
