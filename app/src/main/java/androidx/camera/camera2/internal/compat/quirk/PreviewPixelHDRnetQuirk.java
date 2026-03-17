package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.Quirk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class PreviewPixelHDRnetQuirk implements Quirk {
    private static final List<String> IsEnabledMessage = new ArrayList(Arrays.asList("sunfish", "bramble", "redfin"));

    static boolean ColorUtilsCompanion() {
        return "Google".equals(Build.MANUFACTURER) && IsEnabledMessage.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
