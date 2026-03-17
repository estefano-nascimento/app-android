package androidx.compose.foundation.shape;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\"\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0003\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/Dp;", "p0", "Landroidx/compose/foundation/shape/CornerSize;", "IsEnabledMessageCompanion", "(F)Landroidx/compose/foundation/shape/CornerSize;", "", "IsEnabledMessage", "(I)Landroidx/compose/foundation/shape/CornerSize;", "FlutterError", "Landroidx/compose/foundation/shape/CornerSize;", "()Landroidx/compose/foundation/shape/CornerSize;", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CornerSizeKt {
    private static final CornerSize FlutterError = new CornerSizeKt$ZeroCornerSize$1();

    public static final CornerSize IsEnabledMessageCompanion(float f) {
        return new DpCornerSize(f, null);
    }

    public static final CornerSize IsEnabledMessage(int i) {
        return new PercentCornerSize(50.0f);
    }

    public static final CornerSize IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
