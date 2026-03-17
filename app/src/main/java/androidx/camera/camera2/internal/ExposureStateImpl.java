package androidx.camera.camera2.internal;

import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.ExposureState;

/* JADX INFO: loaded from: classes6.dex */
class ExposureStateImpl implements ExposureState {
    private final CameraCharacteristicsCompat IsEnabledMessage;
    final Object IsEnabledMessageCompanion = new Object();
    int ColorUtils = 0;

    ExposureStateImpl(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        this.IsEnabledMessage = cameraCharacteristicsCompat;
    }

    public final int ColorUtils() {
        int i;
        synchronized (this.IsEnabledMessageCompanion) {
            i = this.ColorUtils;
        }
        return i;
    }
}
