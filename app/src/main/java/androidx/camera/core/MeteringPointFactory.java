package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MeteringPointFactory {
    private Rational ColorUtilsCompanion;

    protected abstract PointF IsEnabledMessage(float f, float f2);

    public MeteringPointFactory() {
        this((byte) 0);
    }

    private MeteringPointFactory(byte b) {
        this.ColorUtilsCompanion = null;
    }

    public final MeteringPoint FlutterError(float f, float f2, float f3) {
        PointF pointFIsEnabledMessage = IsEnabledMessage(f, f2);
        return new MeteringPoint(pointFIsEnabledMessage.x, pointFIsEnabledMessage.y, f3, this.ColorUtilsCompanion);
    }
}
