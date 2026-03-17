package androidx.compose.foundation.shape;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a0\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/Dp;", "p0", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ColorUtilsCompanion", "(F)Landroidx/compose/foundation/shape/RoundedCornerShape;", "p1", "p2", "p3", "IsEnabledMessage", "(FFFF)Landroidx/compose/foundation/shape/RoundedCornerShape;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "ColorUtils", "()Landroidx/compose/foundation/shape/RoundedCornerShape;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RoundedCornerShapeKt {
    private static final RoundedCornerShape IsEnabledMessageCompanion;

    public static final RoundedCornerShape ColorUtilsCompanion(float f) {
        CornerSize cornerSizeIsEnabledMessageCompanion = CornerSizeKt.IsEnabledMessageCompanion(f);
        return new RoundedCornerShape(cornerSizeIsEnabledMessageCompanion, cornerSizeIsEnabledMessageCompanion, cornerSizeIsEnabledMessageCompanion, cornerSizeIsEnabledMessageCompanion);
    }

    public static final RoundedCornerShape IsEnabledMessage(float f, float f2, float f3, float f4) {
        return new RoundedCornerShape(CornerSizeKt.IsEnabledMessageCompanion(f), CornerSizeKt.IsEnabledMessageCompanion(f2), CornerSizeKt.IsEnabledMessageCompanion(f3), CornerSizeKt.IsEnabledMessageCompanion(f4));
    }

    static {
        CornerSize cornerSizeIsEnabledMessage = CornerSizeKt.IsEnabledMessage(50);
        IsEnabledMessageCompanion = new RoundedCornerShape(cornerSizeIsEnabledMessage, cornerSizeIsEnabledMessage, cornerSizeIsEnabledMessage, cornerSizeIsEnabledMessage);
    }

    public static final RoundedCornerShape ColorUtils() {
        return IsEnabledMessageCompanion;
    }
}
