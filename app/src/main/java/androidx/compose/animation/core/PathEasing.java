package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\b"}, d2 = {"Landroidx/compose/animation/core/PathEasing;", "Landroidx/compose/animation/core/Easing;", "", "p0", "ColorUtils", "(F)F", "", "IsEnabledMessage", "[F", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PathEasing implements Easing {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float[] IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float[] IsEnabledMessageCompanion;

    @Override // androidx.compose.animation.core.Easing
    public final float ColorUtils(float p0) {
        if (p0 <= 0.0f) {
            return 0.0f;
        }
        if (p0 >= 1.0f) {
            return 1.0f;
        }
        int iBinarySearch$default = ArraysKt.binarySearch$default(this.IsEnabledMessageCompanion, p0, 0, 0, 6, (Object) null);
        if (iBinarySearch$default > 0) {
            return this.IsEnabledMessage[iBinarySearch$default];
        }
        int iAbs = Math.abs(iBinarySearch$default);
        float[] fArr = this.IsEnabledMessageCompanion;
        if (iAbs >= fArr.length - 1) {
            return ArraysKt.last(this.IsEnabledMessage);
        }
        int i = iAbs + 1;
        float f = fArr[i];
        float f2 = fArr[iAbs];
        float f3 = (p0 - f2) / (f - f2);
        float[] fArr2 = this.IsEnabledMessage;
        float f4 = fArr2[iAbs];
        return f4 + (f3 * (fArr2[i] - f4));
    }
}
