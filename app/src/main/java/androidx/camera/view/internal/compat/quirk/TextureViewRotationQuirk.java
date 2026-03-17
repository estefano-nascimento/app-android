package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.Quirk;

/* JADX INFO: loaded from: classes6.dex */
public class TextureViewRotationQuirk implements Quirk {
    static boolean IsEnabledMessage() {
        return ColorUtils();
    }

    public static int FlutterError(boolean z) {
        return (ColorUtils() && z) ? 180 : 0;
    }

    private static boolean ColorUtils() {
        return "Fairphone".equalsIgnoreCase(Build.MANUFACTURER) && "FP2".equalsIgnoreCase(Build.MODEL);
    }
}
