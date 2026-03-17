package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.view.Surface;

/* JADX INFO: loaded from: classes6.dex */
final class ImageWriterCompatApi29Impl {
    static ImageWriter ColorUtils(Surface surface, int i, int i2) {
        return ImageWriter.newInstance(surface, i, i2);
    }

    private ImageWriterCompatApi29Impl() {
    }
}
