package androidx.camera.core.impl;

import android.util.Size;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_SurfaceSizeDefinition extends SurfaceSizeDefinition {
    private final Size ColorUtils;
    private final Size ColorUtilsCompanion;
    private final Size FlutterError;

    AutoValue_SurfaceSizeDefinition(Size size, Size size2, Size size3) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.FlutterError = size;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.ColorUtils = size2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.ColorUtilsCompanion = size3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceSizeDefinition{analysisSize=");
        sb.append(this.FlutterError);
        sb.append(", previewSize=");
        sb.append(this.ColorUtils);
        sb.append(", recordSize=");
        sb.append(this.ColorUtilsCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceSizeDefinition)) {
            return false;
        }
        SurfaceSizeDefinition surfaceSizeDefinition = (SurfaceSizeDefinition) obj;
        return this.FlutterError.equals(surfaceSizeDefinition.IsEnabledMessageCompanion()) && this.ColorUtils.equals(surfaceSizeDefinition.ColorUtils()) && this.ColorUtilsCompanion.equals(surfaceSizeDefinition.ColorUtilsCompanion());
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        return ((((iHashCode ^ 1000003) * 1000003) ^ this.ColorUtils.hashCode()) * 1000003) ^ this.ColorUtilsCompanion.hashCode();
    }

    @Override // androidx.camera.core.impl.SurfaceSizeDefinition
    public final Size ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.camera.core.impl.SurfaceSizeDefinition
    public final Size ColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.core.impl.SurfaceSizeDefinition
    public final Size IsEnabledMessageCompanion() {
        return this.FlutterError;
    }
}
