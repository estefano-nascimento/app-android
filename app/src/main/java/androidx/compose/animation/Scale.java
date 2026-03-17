package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.graphics.TransformOrigin;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u001d\u0010\u001d\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/animation/Scale;", "", "", "p0", "Landroidx/compose/ui/graphics/TransformOrigin;", "p1", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "p2", "<init>", "(FJLandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "ColorUtils", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "IsEnabledMessage", "J", "()J", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Scale {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FiniteAnimationSpec<Float> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtils;

    private Scale(float f, long j, FiniteAnimationSpec<Float> finiteAnimationSpec) {
        this.ColorUtils = f;
        this.FlutterError = j;
        this.IsEnabledMessageCompanion = finiteAnimationSpec;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Scale(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", FlutterError=");
        sb.append((Object) TransformOrigin.Messages_gKt(this.FlutterError));
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((Float.floatToIntBits(this.ColorUtils) * 31) + TransformOrigin.ColorUtils(this.FlutterError)) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    public final FiniteAnimationSpec<Float> ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Scale)) {
            return false;
        }
        Scale scale = (Scale) p0;
        return Float.compare(this.ColorUtils, scale.ColorUtils) == 0 && TransformOrigin.IsEnabledMessageCompanion(this.FlutterError, scale.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, scale.IsEnabledMessageCompanion);
    }

    public /* synthetic */ Scale(float f, long j, FiniteAnimationSpec finiteAnimationSpec, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, j, finiteAnimationSpec);
    }
}
