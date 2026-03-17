package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\r\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\r\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0014\u0010\u0010\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\r\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a"}, d2 = {"Landroidx/compose/animation/core/VectorizedInfiniteRepeatableSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "p0", "Landroidx/compose/animation/core/RepeatMode;", "p1", "Landroidx/compose/animation/core/StartOffset;", "p2", "<init>", "(Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;Landroidx/compose/animation/core/RepeatMode;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "p3", "IsEnabledMessageCompanion", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "IsEnabledMessage", "(J)J", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "FlutterError", "J", "ColorUtils", "", "()Z", "Landroidx/compose/animation/core/RepeatMode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorizedInfiniteRepeatableSpec<V extends AnimationVector> implements VectorizedAnimationSpec<V> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RepeatMode IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final VectorizedDurationBasedAnimationSpec<V> FlutterError;

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final boolean ColorUtils() {
        return true;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final long ColorUtilsCompanion(V p0, V p1, V p2) {
        return Long.MAX_VALUE;
    }

    private VectorizedInfiniteRepeatableSpec(VectorizedDurationBasedAnimationSpec<V> vectorizedDurationBasedAnimationSpec, RepeatMode repeatMode, long j) {
        this.FlutterError = vectorizedDurationBasedAnimationSpec;
        this.IsEnabledMessage = repeatMode;
        this.IsEnabledMessageCompanion = ((long) (vectorizedDurationBasedAnimationSpec.FlutterError() + vectorizedDurationBasedAnimationSpec.ColorUtilsCompanion())) * 1000000;
        this.ColorUtils = j * 1000000;
    }

    private final long IsEnabledMessage(long p0) {
        long j = p0 + this.ColorUtils;
        if (j <= 0) {
            return 0L;
        }
        long j2 = j / this.IsEnabledMessageCompanion;
        return (this.IsEnabledMessage == RepeatMode.Restart || j2 % 2 == 0) ? j - (j2 * this.IsEnabledMessageCompanion) : ((j2 + 1) * this.IsEnabledMessageCompanion) - j;
    }

    private final V ColorUtilsCompanion(long p0, V p1, V p2, V p3) {
        long j = this.ColorUtils;
        long j2 = this.IsEnabledMessageCompanion;
        return p0 + j > j2 ? this.FlutterError.IsEnabledMessage(j2 - j, p1, p3, p2) : p2;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessageCompanion(long p0, V p1, V p2, V p3) {
        return this.FlutterError.IsEnabledMessageCompanion(IsEnabledMessage(p0), p1, p2, ColorUtilsCompanion(p0, p1, p3, p2));
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final V IsEnabledMessage(long p0, V p1, V p2, V p3) {
        return this.FlutterError.IsEnabledMessage(IsEnabledMessage(p0), p1, p2, ColorUtilsCompanion(p0, p1, p3, p2));
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final /* synthetic */ AnimationVector ColorUtils(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return VectorizedAnimationSpec.CC.IsEnabledMessage(this, animationVector, animationVector2, animationVector3);
    }

    public /* synthetic */ VectorizedInfiniteRepeatableSpec(VectorizedDurationBasedAnimationSpec vectorizedDurationBasedAnimationSpec, RepeatMode repeatMode, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(vectorizedDurationBasedAnimationSpec, repeatMode, j);
    }
}
