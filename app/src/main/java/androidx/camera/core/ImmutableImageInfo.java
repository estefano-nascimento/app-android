package androidx.camera.core;

import androidx.camera.core.impl.TagBundle;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: loaded from: classes2.dex */
abstract class ImmutableImageInfo implements ImageInfo {
    @Override // androidx.camera.core.ImageInfo
    public abstract TagBundle ColorUtils();

    @Override // androidx.camera.core.ImageInfo
    public abstract long FlutterError();

    @Override // androidx.camera.core.ImageInfo
    public abstract int IsEnabledMessageCompanion();

    ImmutableImageInfo() {
    }

    public static ImageInfo FlutterError(TagBundle tagBundle, long j, int i) {
        return new AutoValue_ImmutableImageInfo(tagBundle, j, i);
    }

    @Override // androidx.camera.core.ImageInfo
    public final void FlutterError(ExifData.Builder builder) {
        builder.FlutterError(IsEnabledMessageCompanion());
    }
}
