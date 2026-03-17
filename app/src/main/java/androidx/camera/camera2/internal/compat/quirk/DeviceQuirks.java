package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.core.impl.Quirk;
import androidx.camera.core.impl.Quirks;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceQuirks {
    private static final Quirks FlutterError = new Quirks(DeviceQuirksLoader.IsEnabledMessageCompanion());

    private DeviceQuirks() {
    }

    public static <T extends Quirk> T ColorUtilsCompanion(Class<T> cls) {
        return (T) FlutterError.IsEnabledMessageCompanion(cls);
    }
}
