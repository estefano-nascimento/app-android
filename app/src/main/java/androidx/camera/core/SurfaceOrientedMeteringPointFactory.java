package androidx.camera.core;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes6.dex */
public class SurfaceOrientedMeteringPointFactory extends MeteringPointFactory {
    private final float ColorUtilsCompanion;
    private final float IsEnabledMessageCompanion;

    @Override // androidx.camera.core.MeteringPointFactory
    protected final PointF IsEnabledMessage(float f, float f2) {
        return new PointF(f / this.IsEnabledMessageCompanion, f2 / this.ColorUtilsCompanion);
    }
}
