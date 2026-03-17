package androidx.compose.animation;

import androidx.compose.ui.unit.Density;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e"}, d2 = {"Landroidx/compose/animation/FlingCalculator;", "", "", "p0", "Landroidx/compose/ui/unit/Density;", "p1", "<init>", "(FLandroidx/compose/ui/unit/Density;)V", "Landroidx/compose/animation/FlingCalculator$FlingInfo;", "IsEnabledMessage", "(F)Landroidx/compose/animation/FlingCalculator$FlingInfo;", "FlutterError", "Landroidx/compose/ui/unit/Density;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "FlingInfo"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FlingCalculator {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final float IsEnabledMessage;
    private final Density FlutterError;
    final float IsEnabledMessageCompanion;

    public FlingCalculator(float f, Density density) {
        this.IsEnabledMessage = f;
        this.FlutterError = density;
        this.IsEnabledMessageCompanion = FlingCalculatorKt.ColorUtilsCompanion(density.getColorUtils());
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013"}, d2 = {"Landroidx/compose/animation/FlingCalculator$FlingInfo;", "", "", "p0", "p1", "", "p2", "<init>", "(FFJ)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "ColorUtilsCompanion", "J", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class FlingInfo {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        final long FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final float IsEnabledMessage;

        public FlingInfo(float f, float f2, long j) {
            this.IsEnabledMessageCompanion = f;
            this.IsEnabledMessage = f2;
            this.FlutterError = j;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FlingInfo(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((Float.floatToIntBits(this.IsEnabledMessageCompanion) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof FlingInfo)) {
                return false;
            }
            FlingInfo flingInfo = (FlingInfo) p0;
            return Float.compare(this.IsEnabledMessageCompanion, flingInfo.IsEnabledMessageCompanion) == 0 && Float.compare(this.IsEnabledMessage, flingInfo.IsEnabledMessage) == 0 && this.FlutterError == flingInfo.FlutterError;
        }
    }

    public final FlingInfo IsEnabledMessage(float p0) {
        AndroidFlingSpline androidFlingSpline = AndroidFlingSpline.INSTANCE;
        double dIsEnabledMessageCompanion = AndroidFlingSpline.IsEnabledMessageCompanion(p0, this.IsEnabledMessage * this.IsEnabledMessageCompanion);
        double d = ((double) FlingCalculatorKt.ColorUtils) - 1.0d;
        return new FlingInfo(p0, (float) (((double) (this.IsEnabledMessage * this.IsEnabledMessageCompanion)) * Math.exp((((double) FlingCalculatorKt.ColorUtils) / d) * dIsEnabledMessageCompanion)), (long) (Math.exp(dIsEnabledMessageCompanion / d) * 1000.0d));
    }
}
