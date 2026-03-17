package androidx.transition;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: loaded from: classes6.dex */
class PathProperty<T> extends Property<T, Float> {
    private final float ColorUtils;
    private float ColorUtilsCompanion;
    private final float[] FlutterError;
    private final PathMeasure IsEnabledMessage;
    private final PointF IsEnabledMessageCompanion;
    private final Property<T, PointF> ToggleMessageCompanion;

    @Override // android.util.Property
    public /* synthetic */ Float get(Object obj) {
        return Float.valueOf(this.ColorUtilsCompanion);
    }

    @Override // android.util.Property
    public /* synthetic */ void set(Object obj, Float f) {
        Float f2 = f;
        this.ColorUtilsCompanion = f2.floatValue();
        this.IsEnabledMessage.getPosTan(this.ColorUtils * f2.floatValue(), this.FlutterError, null);
        this.IsEnabledMessageCompanion.x = this.FlutterError[0];
        this.IsEnabledMessageCompanion.y = this.FlutterError[1];
        this.ToggleMessageCompanion.set(obj, this.IsEnabledMessageCompanion);
    }
}
