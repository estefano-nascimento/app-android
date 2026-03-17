package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a"}, d2 = {"Landroidx/compose/animation/core/VectorizedRepeatableSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "", "p0", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "p1", "Landroidx/compose/animation/core/RepeatMode;", "p2", "Landroidx/compose/animation/core/StartOffset;", "p3", "<init>", "(ILandroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "IsEnabledMessageCompanion", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "IsEnabledMessage", "ColorUtils", "(J)J", "FlutterError", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "J", "I", "Landroidx/compose/animation/core/RepeatMode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorizedRepeatableSpec<V extends AnimationVector> implements VectorizedFiniteAnimationSpec<V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long FlutterError;
    private final RepeatMode ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final VectorizedDurationBasedAnimationSpec<V> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    private VectorizedRepeatableSpec(int i, VectorizedDurationBasedAnimationSpec<V> vectorizedDurationBasedAnimationSpec, RepeatMode repeatMode, long j) {
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = vectorizedDurationBasedAnimationSpec;
        this.ColorUtilsCompanion = repeatMode;
        if (i <= 0) {
            throw new IllegalArgumentException("Iterations count can't be less than 1");
        }
        this.FlutterError = ((long) (vectorizedDurationBasedAnimationSpec.getColorUtils() + vectorizedDurationBasedAnimationSpec.ColorUtilsCompanion())) * 1000000;
        this.ColorUtils = j * 1000000;
    }

    private final long ColorUtils(long p0) {
        long j = p0 + this.ColorUtils;
        if (j <= 0) {
            return 0L;
        }
        long jMin = Math.min(j / this.FlutterError, ((long) this.IsEnabledMessage) - 1);
        return (this.ColorUtilsCompanion == RepeatMode.Restart || jMin % 2 == 0) ? j - (jMin * this.FlutterError) : ((jMin + 1) * this.FlutterError) - j;
    }

    private final V FlutterError(long p0, V p1, V p2, V p3) {
        long j = this.ColorUtils;
        long j2 = this.FlutterError;
        return p0 + j > j2 ? (V) IsEnabledMessage(j2 - j, p1, p2, p3) : p2;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessageCompanion(long p0, V p1, V p2, V p3) {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(ColorUtils(p0), p1, p2, FlutterError(p0, p1, p3, p2));
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessage(long p0, V p1, V p2, V p3) {
        return this.IsEnabledMessageCompanion.IsEnabledMessage(ColorUtils(p0), p1, p2, FlutterError(p0, p1, p3, p2));
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ boolean ColorUtils() {
        return VectorizedFiniteAnimationSpec.CC.FlutterError();
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ AnimationVector ColorUtils(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return VectorizedAnimationSpec.CC.IsEnabledMessage(this, animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final long ColorUtilsCompanion(V p0, V p1, V p2) {
        return (((long) this.IsEnabledMessage) * this.FlutterError) - this.ColorUtils;
    }

    public /* synthetic */ VectorizedRepeatableSpec(int i, VectorizedDurationBasedAnimationSpec vectorizedDurationBasedAnimationSpec, RepeatMode repeatMode, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, vectorizedDurationBasedAnimationSpec, repeatMode, j);
    }
}
