package androidx.compose.animation.core;

import androidx.compose.animation.core.FloatAnimationSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014"}, d2 = {"Landroidx/compose/animation/core/FloatTweenSpec;", "Landroidx/compose/animation/core/FloatAnimationSpec;", "", "p0", "p1", "Landroidx/compose/animation/core/Easing;", "p2", "<init>", "(IILandroidx/compose/animation/core/Easing;)V", "", "", "ColorUtilsCompanion", "(FFF)J", "p3", "ColorUtils", "(JFFF)F", "IsEnabledMessageCompanion", "FlutterError", "I", "IsEnabledMessage", "Landroidx/compose/animation/core/Easing;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FloatTweenSpec implements FloatAnimationSpec {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Easing ColorUtilsCompanion;

    public FloatTweenSpec(int i, int i2, Easing easing) {
        this.IsEnabledMessage = i;
        this.ColorUtils = i2;
        this.ColorUtilsCompanion = easing;
    }

    public /* synthetic */ FloatTweenSpec(int i, int i2, Easing easing, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 300 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? EasingKt.IsEnabledMessageCompanion() : easing);
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float ColorUtils(long p0, float p1, float p2, float p3) {
        long jCoerceIn = RangesKt.coerceIn((p0 / 1000000) - ((long) this.ColorUtils), 0L, this.IsEnabledMessage);
        int i = this.IsEnabledMessage;
        return VectorConvertersKt.IsEnabledMessage(p1, p2, this.ColorUtilsCompanion.ColorUtils(RangesKt.coerceIn(i == 0 ? 1.0f : jCoerceIn / i, 0.0f, 1.0f)));
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float IsEnabledMessageCompanion(long p0, float p1, float p2, float p3) {
        long jCoerceIn = RangesKt.coerceIn((p0 / 1000000) - ((long) this.ColorUtils), 0L, this.IsEnabledMessage);
        if (jCoerceIn < 0) {
            return 0.0f;
        }
        if (jCoerceIn == 0) {
            return p3;
        }
        return (ColorUtils(jCoerceIn * 1000000, p1, p2, p3) - ColorUtils((jCoerceIn - 1) * 1000000, p1, p2, p3)) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final /* synthetic */ VectorizedFloatAnimationSpec IsEnabledMessage() {
        return FloatAnimationSpec.CC.IsEnabledMessage(this);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final /* bridge */ /* synthetic */ VectorizedAnimationSpec IsEnabledMessage(TwoWayConverter twoWayConverter) {
        return IsEnabledMessage();
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final /* synthetic */ float FlutterError(float f, float f2, float f3) {
        return FloatAnimationSpec.CC.IsEnabledMessageCompanion(this, f, f2, f3);
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final long ColorUtilsCompanion(float p0, float p1, float p2) {
        return ((long) (this.ColorUtils + this.IsEnabledMessage)) * 1000000;
    }

    public FloatTweenSpec() {
        this(0, 0, null, 7, null);
    }
}
