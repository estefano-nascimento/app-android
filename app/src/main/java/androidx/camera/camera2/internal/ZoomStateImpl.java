package androidx.camera.camera2.internal;

import androidx.camera.core.ZoomState;

/* JADX INFO: loaded from: classes6.dex */
class ZoomStateImpl implements ZoomState {
    private float ColorUtils;
    private float FlutterError;
    private final float IsEnabledMessage;
    private final float IsEnabledMessageCompanion;

    ZoomStateImpl(float f, float f2) {
        this.IsEnabledMessage = f;
        this.IsEnabledMessageCompanion = f2;
    }

    final void FlutterError(float f) throws IllegalArgumentException {
        if (f > this.IsEnabledMessage || f < this.IsEnabledMessageCompanion) {
            StringBuilder sb = new StringBuilder("Requested zoomRatio ");
            sb.append(f);
            sb.append(" is not within valid range [");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(" , ");
            sb.append(this.IsEnabledMessage);
            sb.append("]");
            throw new IllegalArgumentException(sb.toString());
        }
        this.ColorUtils = f;
        this.FlutterError = ColorUtils(f);
    }

    @Override // androidx.camera.core.ZoomState
    public final float IsEnabledMessage() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.core.ZoomState
    public final float FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.core.ZoomState
    public final float IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.camera.core.ZoomState
    public final float ColorUtilsCompanion() {
        return this.FlutterError;
    }

    private float ColorUtils(float f) {
        float f2 = this.IsEnabledMessage;
        float f3 = this.IsEnabledMessageCompanion;
        if (f2 == f3) {
            return 0.0f;
        }
        if (f == f2) {
            return 1.0f;
        }
        if (f == f3) {
            return 0.0f;
        }
        float f4 = 1.0f / f3;
        return ((1.0f / f) - f4) / ((1.0f / f2) - f4);
    }
}
