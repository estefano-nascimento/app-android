package androidx.compose.animation;

import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.core.FloatDecayAnimationSpec;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014"}, d2 = {"Landroidx/compose/animation/SplineBasedFloatDecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "Landroidx/compose/ui/unit/Density;", "p0", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "", "p1", "", "ColorUtils", "(F)J", "IsEnabledMessageCompanion", "(FF)F", "p2", "IsEnabledMessage", "(JFF)F", "(JF)F", "()F", "ColorUtilsCompanion", "Landroidx/compose/animation/FlingCalculator;", "Landroidx/compose/animation/FlingCalculator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SplineBasedFloatDecayAnimationSpec implements FloatDecayAnimationSpec {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FlingCalculator IsEnabledMessageCompanion;

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final float getColorUtilsCompanion() {
        return 0.0f;
    }

    public SplineBasedFloatDecayAnimationSpec(Density density) {
        this.IsEnabledMessageCompanion = new FlingCalculator(SplineBasedFloatDecayAnimationSpec_androidKt.ColorUtilsCompanion(), density);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessageCompanion(float p0, float p1) {
        FlingCalculator flingCalculator = this.IsEnabledMessageCompanion;
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        return p0 + (((float) (((double) (flingCalculator.IsEnabledMessage * flingCalculator.IsEnabledMessageCompanion)) * Math.exp((((double) FlingCalculatorKt.ColorUtils) / (((double) FlingCalculatorKt.ColorUtils) - 1.0d)) * AndroidFlingSpline.IsEnabledMessageCompanion(p1, flingCalculator.IsEnabledMessage * flingCalculator.IsEnabledMessageCompanion)))) * Math.signum(p1));
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessage(long p0, float p1, float p2) {
        long j = p0 / 1000000;
        FlingCalculator.FlingInfo flingInfoIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p2);
        long j2 = flingInfoIsEnabledMessage.FlutterError;
        float f = j2 > 0 ? j / j2 : 1.0f;
        float fSignum = flingInfoIsEnabledMessage.IsEnabledMessage * Math.signum(flingInfoIsEnabledMessage.IsEnabledMessageCompanion);
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        return p1 + (fSignum * AndroidFlingSpline.ColorUtilsCompanion(f).getIsEnabledMessage());
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessage(long j, float f) {
        long j2 = j / 1000000;
        FlingCalculator.FlingInfo flingInfoIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(f);
        long j3 = flingInfoIsEnabledMessage.FlutterError;
        float f2 = j3 > 0 ? j2 / j3 : 1.0f;
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        return (((AndroidFlingSpline.ColorUtilsCompanion(f2).getFlutterError() * Math.signum(flingInfoIsEnabledMessage.IsEnabledMessageCompanion)) * flingInfoIsEnabledMessage.IsEnabledMessage) / flingInfoIsEnabledMessage.FlutterError) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final long ColorUtils(float f) {
        FlingCalculator flingCalculator = this.IsEnabledMessageCompanion;
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        return ((long) (Math.exp(AndroidFlingSpline.IsEnabledMessageCompanion(f, flingCalculator.IsEnabledMessage * flingCalculator.IsEnabledMessageCompanion) / (((double) FlingCalculatorKt.ColorUtils) - 1.0d)) * 1000.0d)) * 1000000;
    }
}
