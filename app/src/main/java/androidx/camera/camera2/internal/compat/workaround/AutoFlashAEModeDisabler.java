package androidx.camera.camera2.internal.compat.workaround;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.DeviceQuirks;

/* JADX INFO: loaded from: classes6.dex */
public class AutoFlashAEModeDisabler {
    public static int IsEnabledMessageCompanion() {
        return ((CrashWhenTakingPhotoWithAutoFlashAEModeQuirk) DeviceQuirks.ColorUtilsCompanion(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class)) != null ? 1 : 2;
    }
}
