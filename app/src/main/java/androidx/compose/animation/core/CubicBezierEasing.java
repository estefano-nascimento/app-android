package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013"}, d2 = {"Landroidx/compose/animation/core/CubicBezierEasing;", "Landroidx/compose/animation/core/Easing;", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "(F)F", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CubicBezierEasing implements Easing {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float FlutterError;
    private final float ColorUtilsCompanion;
    private final float IsEnabledMessage;
    private final float IsEnabledMessageCompanion;

    public CubicBezierEasing(float f, float f2, float f3, float f4) {
        this.ColorUtilsCompanion = f;
        this.IsEnabledMessageCompanion = f2;
        this.IsEnabledMessage = f3;
        this.FlutterError = f4;
        if (Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) {
            StringBuilder sb = new StringBuilder("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: ");
            sb.append(f);
            sb.append(", ");
            sb.append(f2);
            sb.append(", ");
            sb.append(f3);
            sb.append(", ");
            sb.append(f4);
            sb.append('.');
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    @Override // androidx.compose.animation.core.Easing
    public final float ColorUtils(float p0) {
        float f = 0.0f;
        if (p0 <= 0.0f || p0 >= 1.0f) {
            return p0;
        }
        float f2 = 1.0f;
        while (true) {
            float f3 = (f + f2) / 2.0f;
            float f4 = 1.0f - f3;
            float f5 = f3 * f3 * f3;
            float f6 = (this.ColorUtilsCompanion * 3.0f * f4 * f4 * f3) + (this.IsEnabledMessage * 3.0f * f4 * f3 * f3) + f5;
            if (Math.abs(p0 - f6) < 0.001f) {
                return (this.IsEnabledMessageCompanion * 3.0f * f4 * f4 * f3) + (this.FlutterError * 3.0f * f4 * f3 * f3) + f5;
            }
            if (f6 < p0) {
                f = f3;
            } else {
                f2 = f3;
            }
        }
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof CubicBezierEasing) {
            CubicBezierEasing cubicBezierEasing = (CubicBezierEasing) p0;
            if (this.ColorUtilsCompanion == cubicBezierEasing.ColorUtilsCompanion && this.IsEnabledMessageCompanion == cubicBezierEasing.IsEnabledMessageCompanion && this.IsEnabledMessage == cubicBezierEasing.IsEnabledMessage && this.FlutterError == cubicBezierEasing.FlutterError) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.ColorUtilsCompanion) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.FlutterError);
    }
}
