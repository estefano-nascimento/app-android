package androidx.compose.foundation.layout;

import androidx.compose.animation.core.FloatDecayAnimationSpec;
import androidx.compose.foundation.layout.AndroidFlingSpline;
import androidx.compose.ui.unit.Density;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/layout/SplineBasedFloatDecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "Landroidx/compose/ui/unit/Density;", "p0", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "", "ColorUtilsCompanion", "(F)F", "p1", "", "ColorUtils", "(F)J", "IsEnabledMessageCompanion", "(FF)F", "p2", "IsEnabledMessage", "(JFF)F", "(JF)F", "()F", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SplineBasedFloatDecayAnimationSpec implements FloatDecayAnimationSpec {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float FlutterError;

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final float getColorUtilsCompanion() {
        return 0.0f;
    }

    public SplineBasedFloatDecayAnimationSpec(Density density) {
        this.FlutterError = density.getIsEnabledMessageCompanion() * 386.0878f * 160.0f * 0.84f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessageCompanion(float p0, float p1) {
        return p0 + ColorUtilsCompanion(p1);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessage(long p0, float p1, float p2) {
        long jColorUtils = ColorUtils(p2);
        float f = jColorUtils > 0 ? p0 / jColorUtils : 1.0f;
        float fColorUtilsCompanion = ColorUtilsCompanion(p2);
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        return p1 + (fColorUtilsCompanion * AndroidFlingSpline.FlingResult.IsEnabledMessageCompanion(AndroidFlingSpline.FlutterError(f)));
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessage(long j, float f) {
        long jColorUtils = ColorUtils(f);
        float f2 = jColorUtils > 0 ? j / jColorUtils : 1.0f;
        float fColorUtilsCompanion = ColorUtilsCompanion(f);
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        return ((AndroidFlingSpline.FlingResult.FlutterError(AndroidFlingSpline.FlutterError(f2)) * fColorUtilsCompanion) / jColorUtils) * 1.0E9f;
    }

    public final float ColorUtilsCompanion(float p0) {
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        return ((float) (((double) (WindowInsetsConnection_androidKt.IsEnabledMessage * this.FlutterError)) * Math.exp((WindowInsetsConnection_androidKt.ColorUtilsCompanion / WindowInsetsConnection_androidKt.IsEnabledMessageCompanion) * AndroidFlingSpline.ColorUtilsCompanion(p0, WindowInsetsConnection_androidKt.IsEnabledMessage * this.FlutterError)))) * Math.signum(p0);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final long ColorUtils(float f) {
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        return (long) (Math.exp(AndroidFlingSpline.ColorUtilsCompanion(f, WindowInsetsConnection_androidKt.IsEnabledMessage * this.FlutterError) / WindowInsetsConnection_androidKt.IsEnabledMessageCompanion) * 1.0E9d);
    }
}
