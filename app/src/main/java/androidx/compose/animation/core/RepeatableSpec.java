package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\t8\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0015\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/animation/core/RepeatableSpec;", "T", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "p0", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "p1", "Landroidx/compose/animation/core/RepeatMode;", "p2", "Landroidx/compose/animation/core/StartOffset;", "p3", "<init>", "(ILandroidx/compose/animation/core/DurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "ColorUtilsCompanion", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "FlutterError", "J", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/RepeatMode;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RepeatableSpec<T> implements FiniteAnimationSpec<T> {
    private final DurationBasedAnimationSpec<T> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RepeatMode ColorUtils;

    private RepeatableSpec(int i, DurationBasedAnimationSpec<T> durationBasedAnimationSpec, RepeatMode repeatMode, long j) {
        this.FlutterError = i;
        this.ColorUtilsCompanion = durationBasedAnimationSpec;
        this.ColorUtils = repeatMode;
        this.IsEnabledMessage = j;
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof RepeatableSpec)) {
            return false;
        }
        RepeatableSpec repeatableSpec = (RepeatableSpec) p0;
        return repeatableSpec.FlutterError == this.FlutterError && Intrinsics.areEqual(repeatableSpec.ColorUtilsCompanion, this.ColorUtilsCompanion) && repeatableSpec.ColorUtils == this.ColorUtils && StartOffset.ColorUtilsCompanion(repeatableSpec.IsEnabledMessage, this.IsEnabledMessage);
    }

    public final int hashCode() {
        int i = this.FlutterError;
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        return (((((i * 31) + iHashCode) * 31) + this.ColorUtils.hashCode()) * 31) + StartOffset.IsEnabledMessage(this.IsEnabledMessage);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final /* synthetic */ VectorizedAnimationSpec IsEnabledMessage(TwoWayConverter twoWayConverter) {
        return new VectorizedRepeatableSpec(this.FlutterError, this.ColorUtilsCompanion.IsEnabledMessage(twoWayConverter), this.ColorUtils, this.IsEnabledMessage, null);
    }

    public /* synthetic */ RepeatableSpec(int i, DurationBasedAnimationSpec durationBasedAnimationSpec, RepeatMode repeatMode, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, durationBasedAnimationSpec, repeatMode, j);
    }
}
