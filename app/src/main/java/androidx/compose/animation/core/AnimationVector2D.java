package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000bH\u0090\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\f\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\f\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\f\u001a\u00020\u000b8\u0011X\u0090D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0016\u0010\u001a\u001a\u00020\u00028\u0007@@X\u0087\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0016\u0010\u0017\u001a\u00020\u00028\u0007@@X\u0087\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019"}, d2 = {"Landroidx/compose/animation/core/AnimationVector2D;", "Landroidx/compose/animation/core/AnimationVector;", "", "p0", "p1", "<init>", "(FF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "FlutterError", "(I)F", "hashCode", "()I", "", "ColorUtils", "()V", "(IF)V", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnimationVector2D extends AnimationVector {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public float IsEnabledMessage;

    public AnimationVector2D(float f, float f2) {
        super(null);
        this.IsEnabledMessageCompanion = f;
        this.IsEnabledMessage = f2;
        this.FlutterError = 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationVector2D: v1 = ");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", v2 = ");
        sb.append(this.IsEnabledMessage);
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof AnimationVector2D) {
            AnimationVector2D animationVector2D = (AnimationVector2D) p0;
            if (animationVector2D.IsEnabledMessageCompanion == this.IsEnabledMessageCompanion && animationVector2D.IsEnabledMessage == this.IsEnabledMessage) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.IsEnabledMessageCompanion) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final /* synthetic */ AnimationVector FlutterError() {
        return new AnimationVector2D(0.0f, 0.0f);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final void FlutterError(int p0, float p1) {
        if (p0 == 0) {
            this.IsEnabledMessageCompanion = p1;
        } else if (p0 == 1) {
            this.IsEnabledMessage = p1;
        }
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final void ColorUtils() {
        this.IsEnabledMessageCompanion = 0.0f;
        this.IsEnabledMessage = 0.0f;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final float FlutterError(int p0) {
        if (p0 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        if (p0 != 1) {
            return 0.0f;
        }
        return this.IsEnabledMessage;
    }
}
