package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: loaded from: classes6.dex */
public final class ImageWriterCompat {
    public static ImageWriter IsEnabledMessage(Surface surface, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ImageWriterCompatApi26Impl.IsEnabledMessage(surface, i, i2);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return ImageWriterCompatApi29Impl.ColorUtils(surface, i, i2);
        }
        StringBuilder sb = new StringBuilder("Unable to call newInstance(Surface, int, int) on API ");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(". Version 26 or higher required.");
        throw new RuntimeException(sb.toString());
    }

    private ImageWriterCompat() {
    }
}
