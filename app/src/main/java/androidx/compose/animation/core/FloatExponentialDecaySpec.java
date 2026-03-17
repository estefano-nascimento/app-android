package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\n\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010"}, d2 = {"Landroidx/compose/animation/core/FloatExponentialDecaySpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "", "p0", "p1", "<init>", "(FF)V", "", "ColorUtils", "(F)J", "IsEnabledMessageCompanion", "(FF)F", "p2", "IsEnabledMessage", "(JFF)F", "(JF)F", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FloatExponentialDecaySpec implements FloatDecayAnimationSpec {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    public FloatExponentialDecaySpec(float f, float f2) {
        this.ColorUtilsCompanion = Math.max(1.0E-7f, Math.abs(f2));
        this.IsEnabledMessage = Math.max(1.0E-4f, f) * (-4.2f);
    }

    public /* synthetic */ FloatExponentialDecaySpec(float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 0.1f : f2);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessage(long p0, float p1, float p2) {
        float f = p2 / this.IsEnabledMessage;
        return (p1 - f) + (f * ((float) Math.exp((r0 * (p0 / 1000000)) / 1000.0f)));
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessage(long j, float f) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.IsEnabledMessage));
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final long ColorUtils(float f) {
        return ((long) ((((float) Math.log(getColorUtilsCompanion() / Math.abs(f))) * 1000.0f) / this.IsEnabledMessage)) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    public final float IsEnabledMessageCompanion(float p0, float p1) {
        if (Math.abs(p1) <= getColorUtilsCompanion()) {
            return p0;
        }
        double dLog = Math.log(Math.abs(getColorUtilsCompanion() / p1));
        float f = this.IsEnabledMessage;
        double d = f;
        float f2 = p1 / f;
        return (p0 - f2) + (f2 * ((float) Math.exp((d * ((dLog / d) * 1000.0d)) / 1000.0d)));
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatExponentialDecaySpec() {
        float f = 0.0f;
        this(f, f, 3, null);
    }
}
