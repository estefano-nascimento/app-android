package androidx.camera.view.internal.compat.quirk;

import androidx.camera.core.impl.Quirk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceQuirksLoader {
    private DeviceQuirksLoader() {
    }

    static List<Quirk> IsEnabledMessageCompanion() {
        ArrayList arrayList = new ArrayList();
        if (PreviewOneThirdWiderQuirk.ColorUtils()) {
            arrayList.add(new PreviewOneThirdWiderQuirk());
        }
        if (SurfaceViewStretchedQuirk.ColorUtilsCompanion()) {
            arrayList.add(new SurfaceViewStretchedQuirk());
        }
        if (TextureViewRotationQuirk.IsEnabledMessage()) {
            arrayList.add(new TextureViewRotationQuirk());
        }
        return arrayList;
    }
}
