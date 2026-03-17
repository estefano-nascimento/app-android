package androidx.camera.core.internal;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_ImmutableZoomState extends ImmutableZoomState {
    private final float ColorUtils;
    private final float ColorUtilsCompanion;
    private final float IsEnabledMessage;
    private final float IsEnabledMessageCompanion;

    AutoValue_ImmutableZoomState(float f, float f2, float f3, float f4) {
        this.ColorUtils = f;
        this.IsEnabledMessageCompanion = f2;
        this.ColorUtilsCompanion = f3;
        this.IsEnabledMessage = f4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableZoomState{zoomRatio=");
        sb.append(this.ColorUtils);
        sb.append(", maxZoomRatio=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", minZoomRatio=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", linearZoom=");
        sb.append(this.IsEnabledMessage);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableZoomState)) {
            return false;
        }
        ImmutableZoomState immutableZoomState = (ImmutableZoomState) obj;
        return Float.floatToIntBits(this.ColorUtils) == Float.floatToIntBits(immutableZoomState.IsEnabledMessage()) && Float.floatToIntBits(this.IsEnabledMessageCompanion) == Float.floatToIntBits(immutableZoomState.IsEnabledMessageCompanion()) && Float.floatToIntBits(this.ColorUtilsCompanion) == Float.floatToIntBits(immutableZoomState.FlutterError()) && Float.floatToIntBits(this.IsEnabledMessage) == Float.floatToIntBits(immutableZoomState.ColorUtilsCompanion());
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.ColorUtils);
        int iFloatToIntBits2 = Float.floatToIntBits(this.IsEnabledMessageCompanion);
        return ((((((iFloatToIntBits ^ 1000003) * 1000003) ^ iFloatToIntBits2) * 1000003) ^ Float.floatToIntBits(this.ColorUtilsCompanion)) * 1000003) ^ Float.floatToIntBits(this.IsEnabledMessage);
    }

    @Override // androidx.camera.core.internal.ImmutableZoomState, androidx.camera.core.ZoomState
    public final float IsEnabledMessage() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.core.internal.ImmutableZoomState, androidx.camera.core.ZoomState
    public final float FlutterError() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.camera.core.internal.ImmutableZoomState, androidx.camera.core.ZoomState
    public final float IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.internal.ImmutableZoomState, androidx.camera.core.ZoomState
    public final float ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}
