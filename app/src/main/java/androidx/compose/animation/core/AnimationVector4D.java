package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\rH\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\u000e\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\r8\u0011X\u0090D¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0016\u0010\u001c\u001a\u00020\u00028\u0007@@X\u0087\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001a\u001a\u00020\u00028\u0007@@X\u0087\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u0013\u001a\u00020\u00028\u0007@@X\u0087\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00028\u0007@@X\u0087\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b"}, d2 = {"Landroidx/compose/animation/core/AnimationVector4D;", "Landroidx/compose/animation/core/AnimationVector;", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "FlutterError", "(I)F", "hashCode", "()I", "", "ColorUtils", "()V", "(IF)V", "", "toString", "()Ljava/lang/String;", "I", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnimationVector4D extends AnimationVector {
    public float ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public float IsEnabledMessage;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public float ColorUtilsCompanion;
    public float IsEnabledMessageCompanion;

    public AnimationVector4D(float f, float f2, float f3, float f4) {
        super(null);
        this.ColorUtilsCompanion = f;
        this.IsEnabledMessage = f2;
        this.ColorUtils = f3;
        this.IsEnabledMessageCompanion = f4;
        this.FlutterError = 4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationVector4D: v1 = ");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", v2 = ");
        sb.append(this.IsEnabledMessage);
        sb.append(", v3 = ");
        sb.append(this.ColorUtils);
        sb.append(", v4 = ");
        sb.append(this.IsEnabledMessageCompanion);
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof AnimationVector4D) {
            AnimationVector4D animationVector4D = (AnimationVector4D) p0;
            if (animationVector4D.ColorUtilsCompanion == this.ColorUtilsCompanion && animationVector4D.IsEnabledMessage == this.IsEnabledMessage && animationVector4D.ColorUtils == this.ColorUtils && animationVector4D.IsEnabledMessageCompanion == this.IsEnabledMessageCompanion) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((Float.floatToIntBits(this.ColorUtilsCompanion) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.ColorUtils)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final /* synthetic */ AnimationVector FlutterError() {
        return new AnimationVector4D(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final void FlutterError(int p0, float p1) {
        if (p0 == 0) {
            this.ColorUtilsCompanion = p1;
            return;
        }
        if (p0 == 1) {
            this.IsEnabledMessage = p1;
        } else if (p0 == 2) {
            this.ColorUtils = p1;
        } else if (p0 == 3) {
            this.IsEnabledMessageCompanion = p1;
        }
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final void ColorUtils() {
        this.ColorUtilsCompanion = 0.0f;
        this.IsEnabledMessage = 0.0f;
        this.ColorUtils = 0.0f;
        this.IsEnabledMessageCompanion = 0.0f;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final float FlutterError(int p0) {
        if (p0 == 0) {
            return this.ColorUtilsCompanion;
        }
        if (p0 == 1) {
            return this.IsEnabledMessage;
        }
        if (p0 == 2) {
            return this.ColorUtils;
        }
        if (p0 != 3) {
            return 0.0f;
        }
        return this.IsEnabledMessageCompanion;
    }
}
