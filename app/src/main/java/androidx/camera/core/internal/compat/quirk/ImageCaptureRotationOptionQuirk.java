package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.Quirk;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageCaptureRotationOptionQuirk implements Quirk {
    public static boolean ColorUtilsCompanion(Config.Option<?> option) {
        return option != CaptureConfig.IsEnabledMessage;
    }

    static boolean ColorUtils() {
        return ("HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL));
    }
}
