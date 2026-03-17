package androidx.compose.animation.core;

import androidx.compose.animation.core.FloatAnimationSpec;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0011\u0010\t\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011"}, d2 = {"Landroidx/compose/animation/core/FloatSpringSpec;", "Landroidx/compose/animation/core/FloatAnimationSpec;", "", "p0", "p1", "p2", "<init>", "(FFF)V", "", "ColorUtilsCompanion", "(FFF)J", "FlutterError", "(FFF)F", "p3", "ColorUtils", "(JFFF)F", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/animation/core/SpringSimulation;", "Landroidx/compose/animation/core/SpringSimulation;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FloatSpringSpec implements FloatAnimationSpec {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SpringSimulation IsEnabledMessage;
    private final float FlutterError;
    private final float IsEnabledMessageCompanion;

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float FlutterError(float p0, float p1, float p2) {
        return 0.0f;
    }

    public FloatSpringSpec(float f, float f2, float f3) {
        this.IsEnabledMessageCompanion = f;
        this.ColorUtilsCompanion = f2;
        this.FlutterError = f3;
        SpringSimulation springSimulation = new SpringSimulation();
        if (f >= 0.0f) {
            springSimulation.IsEnabledMessageCompanion = f;
            springSimulation.ToggleMessage = false;
            double d = springSimulation.Messages_gKt;
            if (((float) (d * d)) <= 0.0f) {
                throw new IllegalArgumentException("Spring stiffness constant must be positive.");
            }
            springSimulation.Messages_gKt = Math.sqrt(f2);
            springSimulation.ToggleMessage = false;
            this.IsEnabledMessage = springSimulation;
            return;
        }
        throw new IllegalArgumentException("Damping ratio must be non-negative");
    }

    public /* synthetic */ FloatSpringSpec(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1500.0f : f2, (i & 4) != 0 ? 0.01f : f3);
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float ColorUtils(long p0, float p1, float p2, float p3) {
        this.IsEnabledMessage.FlutterError = p2;
        return Motion.ColorUtilsCompanion(this.IsEnabledMessage.ColorUtils(p1, p3, p0 / 1000000));
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float IsEnabledMessageCompanion(long p0, float p1, float p2, float p3) {
        this.IsEnabledMessage.FlutterError = p2;
        return Motion.IsEnabledMessageCompanion(this.IsEnabledMessage.ColorUtils(p1, p3, p0 / 1000000));
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final long ColorUtilsCompanion(float p0, float p1, float p2) {
        double d = this.IsEnabledMessage.Messages_gKt;
        float f = this.IsEnabledMessage.IsEnabledMessageCompanion;
        float f2 = this.FlutterError;
        return SpringEstimationKt.IsEnabledMessage((float) (d * d), f, p2 / f2, (p0 - p1) / f2) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final /* synthetic */ VectorizedFloatAnimationSpec IsEnabledMessage() {
        return FloatAnimationSpec.CC.IsEnabledMessage(this);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public final /* bridge */ /* synthetic */ VectorizedAnimationSpec IsEnabledMessage(TwoWayConverter twoWayConverter) {
        return IsEnabledMessage();
    }

    public FloatSpringSpec() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }
}
