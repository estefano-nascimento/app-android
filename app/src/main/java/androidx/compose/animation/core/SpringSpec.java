package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0010\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016"}, d2 = {"Landroidx/compose/animation/core/SpringSpec;", "T", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "p0", "p1", "p2", "<init>", "(FFLjava/lang/Object;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SpringSpec<T> implements FiniteAnimationSpec<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final T ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    public SpringSpec(float f, float f2, T t) {
        this.FlutterError = f;
        this.IsEnabledMessage = f2;
        this.ColorUtils = t;
    }

    public /* synthetic */ SpringSpec(float f, float f2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1500.0f : f2, (i & 4) != 0 ? null : obj);
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof SpringSpec)) {
            return false;
        }
        SpringSpec springSpec = (SpringSpec) p0;
        return springSpec.FlutterError == this.FlutterError && springSpec.IsEnabledMessage == this.IsEnabledMessage && Intrinsics.areEqual(springSpec.ColorUtils, this.ColorUtils);
    }

    public final int hashCode() {
        T t = this.ColorUtils;
        return ((((t != null ? t.hashCode() : 0) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final /* synthetic */ VectorizedAnimationSpec IsEnabledMessage(TwoWayConverter twoWayConverter) {
        return new VectorizedSpringSpec(this.FlutterError, this.IsEnabledMessage, AnimationSpecKt.IsEnabledMessage(twoWayConverter, this.ColorUtils));
    }

    public final T IsEnabledMessage() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final float getFlutterError() {
        return this.FlutterError;
    }

    public SpringSpec() {
        this(0.0f, 0.0f, null, 7, null);
    }
}
