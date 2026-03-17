package androidx.camera.core;

import android.graphics.Rect;
import androidx.camera.core.SurfaceRequest;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_SurfaceRequest_TransformationInfo extends SurfaceRequest.TransformationInfo {
    private final int ColorUtils;
    private final Rect FlutterError;
    private final int IsEnabledMessageCompanion;

    AutoValue_SurfaceRequest_TransformationInfo(Rect rect, int i, int i2) {
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.FlutterError = rect;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformationInfo{cropRect=");
        sb.append(this.FlutterError);
        sb.append(", rotationDegrees=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", targetRotation=");
        sb.append(this.ColorUtils);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceRequest.TransformationInfo)) {
            return false;
        }
        SurfaceRequest.TransformationInfo transformationInfo = (SurfaceRequest.TransformationInfo) obj;
        return this.FlutterError.equals(transformationInfo.IsEnabledMessageCompanion()) && this.IsEnabledMessageCompanion == transformationInfo.ColorUtils() && this.ColorUtils == transformationInfo.IsEnabledMessage();
    }

    public final int hashCode() {
        return ((((this.FlutterError.hashCode() ^ 1000003) * 1000003) ^ this.IsEnabledMessageCompanion) * 1000003) ^ this.ColorUtils;
    }

    @Override // androidx.camera.core.SurfaceRequest.TransformationInfo
    public final int IsEnabledMessage() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.core.SurfaceRequest.TransformationInfo
    public final int ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.SurfaceRequest.TransformationInfo
    public final Rect IsEnabledMessageCompanion() {
        return this.FlutterError;
    }
}
