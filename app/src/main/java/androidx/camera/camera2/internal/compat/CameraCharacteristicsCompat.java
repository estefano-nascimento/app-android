package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class CameraCharacteristicsCompat {
    private final CameraCharacteristics ColorUtilsCompanion;
    private final Map<CameraCharacteristics.Key<?>, Object> IsEnabledMessage = new HashMap();

    private CameraCharacteristicsCompat(CameraCharacteristics cameraCharacteristics) {
        this.ColorUtilsCompanion = cameraCharacteristics;
    }

    public static CameraCharacteristicsCompat IsEnabledMessageCompanion(CameraCharacteristics cameraCharacteristics) {
        return new CameraCharacteristicsCompat(cameraCharacteristics);
    }

    public <T> T IsEnabledMessageCompanion(CameraCharacteristics.Key<T> key) {
        synchronized (this) {
            T t = (T) this.IsEnabledMessage.get(key);
            if (t != null) {
                return t;
            }
            T t2 = (T) this.ColorUtilsCompanion.get(key);
            if (t2 != null) {
                this.IsEnabledMessage.put((CameraCharacteristics.Key<?>) key, t2);
            }
            return t2;
        }
    }
}
