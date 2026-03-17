package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018"}, d2 = {"Landroidx/compose/animation/Fade;", "", "", "p0", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "p1", "<init>", "(FLandroidx/compose/animation/core/FiniteAnimationSpec;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F", "ColorUtilsCompanion", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "FlutterError", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Fade {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FiniteAnimationSpec<Float> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    public Fade(float f, FiniteAnimationSpec<Float> finiteAnimationSpec) {
        this.ColorUtilsCompanion = f;
        this.IsEnabledMessage = finiteAnimationSpec;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fade(ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.ColorUtilsCompanion) * 31) + this.IsEnabledMessage.hashCode();
    }

    public final FiniteAnimationSpec<Float> FlutterError() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Fade)) {
            return false;
        }
        Fade fade = (Fade) p0;
        return Float.compare(this.ColorUtilsCompanion, fade.ColorUtilsCompanion) == 0 && Intrinsics.areEqual(this.IsEnabledMessage, fade.IsEnabledMessage);
    }
}
