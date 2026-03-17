package androidx.camera.core;

import androidx.camera.core.impl.TagBundle;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_ImmutableImageInfo extends ImmutableImageInfo {
    private final long ColorUtils;
    private final int ColorUtilsCompanion;
    private final TagBundle IsEnabledMessageCompanion;

    AutoValue_ImmutableImageInfo(TagBundle tagBundle, long j, int i) {
        if (tagBundle == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.IsEnabledMessageCompanion = tagBundle;
        this.ColorUtils = j;
        this.ColorUtilsCompanion = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableImageInfo{tagBundle=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", timestamp=");
        sb.append(this.ColorUtils);
        sb.append(", rotationDegrees=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableImageInfo)) {
            return false;
        }
        ImmutableImageInfo immutableImageInfo = (ImmutableImageInfo) obj;
        return this.IsEnabledMessageCompanion.equals(immutableImageInfo.ColorUtils()) && this.ColorUtils == immutableImageInfo.FlutterError() && this.ColorUtilsCompanion == immutableImageInfo.IsEnabledMessageCompanion();
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        long j = this.ColorUtils;
        return ((((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.ColorUtilsCompanion;
    }

    @Override // androidx.camera.core.ImmutableImageInfo, androidx.camera.core.ImageInfo
    public final long FlutterError() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.core.ImmutableImageInfo, androidx.camera.core.ImageInfo
    public final TagBundle ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.ImmutableImageInfo, androidx.camera.core.ImageInfo
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
