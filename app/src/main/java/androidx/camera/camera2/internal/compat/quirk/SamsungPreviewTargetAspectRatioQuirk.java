package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.PreviewConfig;
import androidx.camera.core.impl.Quirk;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SamsungPreviewTargetAspectRatioQuirk implements Quirk {
    private static final List<String> FlutterError = Arrays.asList("SM-J710MN", "SM-T580");

    static boolean ColorUtils() {
        return "SAMSUNG".equals(Build.BRAND.toUpperCase()) && FlutterError.contains(Build.MODEL.toUpperCase());
    }

    public static boolean FlutterError(Config config) {
        return config instanceof PreviewConfig;
    }
}
