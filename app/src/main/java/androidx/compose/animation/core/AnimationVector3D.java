package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\fH\u0090\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\r\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0002H\u0090\u0002¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\f8\u0011X\u0090D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0016\u0010\u0018\u001a\u00020\u00028\u0006@@X\u0087\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00028\u0006@@X\u0087\f¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0016\u0010\u001a\u001a\u00020\u00028\u0006@@X\u0087\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u001b"}, d2 = {"Landroidx/compose/animation/core/AnimationVector3D;", "Landroidx/compose/animation/core/AnimationVector;", "", "p0", "p1", "p2", "<init>", "(FFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "FlutterError", "(I)F", "hashCode", "()I", "", "ColorUtils", "()V", "(IF)V", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnimationVector3D extends AnimationVector {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public float IsEnabledMessage;

    public AnimationVector3D(float f, float f2, float f3) {
        super(null);
        this.IsEnabledMessage = f;
        this.ColorUtilsCompanion = f2;
        this.IsEnabledMessageCompanion = f3;
        this.ColorUtils = 3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationVector3D: v1 = ");
        sb.append(this.IsEnabledMessage);
        sb.append(", v2 = ");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", v3 = ");
        sb.append(this.IsEnabledMessageCompanion);
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof AnimationVector3D) {
            AnimationVector3D animationVector3D = (AnimationVector3D) p0;
            if (animationVector3D.IsEnabledMessage == this.IsEnabledMessage && animationVector3D.ColorUtilsCompanion == this.ColorUtilsCompanion && animationVector3D.IsEnabledMessageCompanion == this.IsEnabledMessageCompanion) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((Float.floatToIntBits(this.IsEnabledMessage) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final /* synthetic */ AnimationVector FlutterError() {
        return new AnimationVector3D(0.0f, 0.0f, 0.0f);
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final void FlutterError(int p0, float p1) {
        if (p0 == 0) {
            this.IsEnabledMessage = p1;
        } else if (p0 == 1) {
            this.ColorUtilsCompanion = p1;
        } else if (p0 == 2) {
            this.IsEnabledMessageCompanion = p1;
        }
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final void ColorUtils() {
        this.IsEnabledMessage = 0.0f;
        this.ColorUtilsCompanion = 0.0f;
        this.IsEnabledMessageCompanion = 0.0f;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public final float FlutterError(int p0) {
        if (p0 == 0) {
            return this.IsEnabledMessage;
        }
        if (p0 == 1) {
            return this.ColorUtilsCompanion;
        }
        if (p0 != 2) {
            return 0.0f;
        }
        return this.IsEnabledMessageCompanion;
    }
}
