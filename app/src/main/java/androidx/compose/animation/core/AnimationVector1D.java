package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\nH\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\n8\u0011X\u0090D¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00028\u0007@@X\u0087\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/AnimationVector;", "", "p0", "<init>", "(F)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "FlutterError", "(I)F", "hashCode", "()I", "", "ColorUtils", "()V", "p1", "(IF)V", "", "toString", "()Ljava/lang/String;", "I", "IsEnabledMessage", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnimationVector1D extends AnimationVector {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public float ColorUtils;

    public AnimationVector1D(float f) {
        super(null);
        this.ColorUtils = f;
        this.IsEnabledMessage = 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationVector1D: value = ");
        sb.append(this.ColorUtils);
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        return (p0 instanceof AnimationVector1D) && ((AnimationVector1D) p0).ColorUtils == this.ColorUtils;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.ColorUtils);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final /* synthetic */ AnimationVector FlutterError() {
        return new AnimationVector1D(0.0f);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final void FlutterError(int p0, float p1) {
        if (p0 == 0) {
            this.ColorUtils = p1;
        }
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final void ColorUtils() {
        this.ColorUtils = 0.0f;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final float FlutterError(int p0) {
        if (p0 == 0) {
            return this.ColorUtils;
        }
        return 0.0f;
    }
}
