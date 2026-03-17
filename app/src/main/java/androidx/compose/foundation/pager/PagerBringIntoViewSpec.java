package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\t\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/pager/PagerBringIntoViewSpec;", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "Landroidx/compose/foundation/pager/PagerState;", "p0", "<init>", "(Landroidx/compose/foundation/pager/PagerState;)V", "", "p1", "p2", "ColorUtils", "(FFF)F", "ColorUtilsCompanion", "Landroidx/compose/foundation/pager/PagerState;", "Landroidx/compose/animation/core/AnimationSpec;", "FlutterError", "Landroidx/compose/animation/core/AnimationSpec;", "IsEnabledMessageCompanion", "()Landroidx/compose/animation/core/AnimationSpec;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PagerBringIntoViewSpec implements BringIntoViewSpec {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PagerState ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AnimationSpec<Float> IsEnabledMessage = AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7);

    public PagerBringIntoViewSpec(PagerState pagerState) {
        this.ColorUtils = pagerState;
    }

    @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
    public final float ColorUtils(float p0, float p1, float p2) {
        if (p0 >= p2 || p0 < 0.0f) {
            return p0;
        }
        if ((p1 > p2 || p1 + p0 <= p2) && Math.abs(this.ColorUtils.Messages_gKt.ColorUtils()) == 0.0f) {
            return 0.0f;
        }
        return p0;
    }

    @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
    public final AnimationSpec<Float> IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
