package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015"}, d2 = {"Landroidx/compose/animation/core/TweenSpec;", "T", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "", "p0", "p1", "Landroidx/compose/animation/core/Easing;", "p2", "<init>", "(IILandroidx/compose/animation/core/Easing;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "ColorUtils", "I", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage", "Landroidx/compose/animation/core/Easing;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TweenSpec<T> implements DurationBasedAnimationSpec<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Easing IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public TweenSpec(int i, int i2, Easing easing) {
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = i2;
        this.IsEnabledMessageCompanion = easing;
    }

    public /* synthetic */ TweenSpec(int i, int i2, Easing easing, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 300 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? EasingKt.IsEnabledMessageCompanion() : easing);
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof TweenSpec)) {
            return false;
        }
        TweenSpec tweenSpec = (TweenSpec) p0;
        return tweenSpec.IsEnabledMessage == this.IsEnabledMessage && tweenSpec.ColorUtilsCompanion == this.ColorUtilsCompanion && Intrinsics.areEqual(tweenSpec.IsEnabledMessageCompanion, this.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return (((this.IsEnabledMessage * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final /* synthetic */ VectorizedAnimationSpec IsEnabledMessage(TwoWayConverter twoWayConverter) {
        return new VectorizedTweenSpec(this.IsEnabledMessage, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final /* synthetic */ VectorizedDurationBasedAnimationSpec IsEnabledMessage(TwoWayConverter twoWayConverter) {
        return new VectorizedTweenSpec(this.IsEnabledMessage, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
    }

    public TweenSpec() {
        this(0, 0, null, 7, null);
    }
}
