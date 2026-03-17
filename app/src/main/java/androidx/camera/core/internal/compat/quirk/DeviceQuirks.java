package androidx.camera.core.internal.compat.quirk;

import androidx.camera.core.impl.Quirk;
import androidx.camera.core.impl.Quirks;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceQuirks {
    private static final Quirks IsEnabledMessage = new Quirks(DeviceQuirksLoader.IsEnabledMessageCompanion());

    private DeviceQuirks() {
    }

    public static <T extends Quirk> T ColorUtils(Class<T> cls) {
        return (T) IsEnabledMessage.IsEnabledMessageCompanion(cls);
    }
}
