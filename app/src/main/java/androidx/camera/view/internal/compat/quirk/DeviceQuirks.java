package androidx.camera.view.internal.compat.quirk;

import androidx.camera.core.impl.Quirk;
import androidx.camera.core.impl.Quirks;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceQuirks {
    private static final Quirks ColorUtils = new Quirks(DeviceQuirksLoader.IsEnabledMessageCompanion());

    private DeviceQuirks() {
    }

    public static <T extends Quirk> T ColorUtils(Class<T> cls) {
        return (T) ColorUtils.IsEnabledMessageCompanion(cls);
    }
}
