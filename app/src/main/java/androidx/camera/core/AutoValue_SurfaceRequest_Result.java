package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.SurfaceRequest;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_SurfaceRequest_Result extends SurfaceRequest.Result {
    private final Surface FlutterError;
    private final int IsEnabledMessageCompanion;

    AutoValue_SurfaceRequest_Result(int i, Surface surface) {
        this.IsEnabledMessageCompanion = i;
        if (surface == null) {
            throw new NullPointerException("Null surface");
        }
        this.FlutterError = surface;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result{resultCode=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", surface=");
        sb.append(this.FlutterError);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceRequest.Result)) {
            return false;
        }
        SurfaceRequest.Result result = (SurfaceRequest.Result) obj;
        return this.IsEnabledMessageCompanion == result.ColorUtilsCompanion() && this.FlutterError.equals(result.ColorUtils());
    }

    public final int hashCode() {
        return ((this.IsEnabledMessageCompanion ^ 1000003) * 1000003) ^ this.FlutterError.hashCode();
    }

    @Override // androidx.camera.core.SurfaceRequest.Result
    public final Surface ColorUtils() {
        return this.FlutterError;
    }

    @Override // androidx.camera.core.SurfaceRequest.Result
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
