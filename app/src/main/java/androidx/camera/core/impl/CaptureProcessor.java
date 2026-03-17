package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: loaded from: classes2.dex */
public interface CaptureProcessor {
    void ColorUtils(Size size);

    void ColorUtils(Surface surface, int i);

    void IsEnabledMessage(ImageProxyBundle imageProxyBundle);
}
