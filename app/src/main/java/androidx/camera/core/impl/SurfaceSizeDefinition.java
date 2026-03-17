package androidx.camera.core.impl;

import android.util.Size;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SurfaceSizeDefinition {
    public abstract Size ColorUtils();

    public abstract Size ColorUtilsCompanion();

    public abstract Size IsEnabledMessageCompanion();

    SurfaceSizeDefinition() {
    }

    public static SurfaceSizeDefinition ColorUtilsCompanion(Size size, Size size2, Size size3) {
        return new AutoValue_SurfaceSizeDefinition(size, size2, size3);
    }
}
