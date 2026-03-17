package androidx.camera.camera2.internal.compat.workaround;

import androidx.camera.camera2.internal.compat.quirk.DeviceQuirks;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;

/* JADX INFO: loaded from: classes6.dex */
public class StillCaptureFlow {
    public final boolean IsEnabledMessage;

    public StillCaptureFlow() {
        this.IsEnabledMessage = ((StillCaptureFlashStopRepeatingQuirk) DeviceQuirks.ColorUtilsCompanion(StillCaptureFlashStopRepeatingQuirk.class)) != null;
    }
}
