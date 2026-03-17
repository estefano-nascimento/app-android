package androidx.compose.animation.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00028\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\u00028\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0016\u0010\u0014\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/animation/core/SpringSimulation;", "", "", "p0", "<init>", "()V", "", "ColorUtilsCompanion", "p1", "", "p2", "Landroidx/compose/animation/core/Motion;", "ColorUtils", "(FFJ)J", "", "D", "IsEnabledMessage", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanion", "", "Z", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SpringSimulation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private double ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private double ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    float FlutterError = 1.0f;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    double Messages_gKt = Math.sqrt(50.0d);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    float IsEnabledMessageCompanion = 1.0f;

    private final void ColorUtilsCompanion() {
        if (this.ToggleMessage) {
            return;
        }
        if (this.FlutterError == SpringSimulationKt.IsEnabledMessageCompanion()) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        float f = this.IsEnabledMessageCompanion;
        double d = f;
        double d2 = d * d;
        if (f > 1.0f) {
            double d3 = this.Messages_gKt;
            double d4 = d2 - 1.0d;
            this.ColorUtilsCompanion = (((double) (-f)) * d3) + (d3 * Math.sqrt(d4));
            double d5 = -this.IsEnabledMessageCompanion;
            double d6 = this.Messages_gKt;
            this.ColorUtils = (d5 * d6) - (d6 * Math.sqrt(d4));
        } else if (f >= 0.0f && f < 1.0f) {
            this.IsEnabledMessage = this.Messages_gKt * Math.sqrt(1.0d - d2);
        }
        this.ToggleMessage = true;
    }

    public final long ColorUtils(float p0, float p1, long p2) {
        double dExp;
        double dCos;
        ColorUtilsCompanion();
        float f = p0 - this.FlutterError;
        double d = p2 / 1000.0d;
        float f2 = this.IsEnabledMessageCompanion;
        if (f2 > 1.0f) {
            double d2 = f;
            double d3 = this.ColorUtils;
            double d4 = ((d3 * d2) - ((double) p1)) / (d3 - this.ColorUtilsCompanion);
            double d5 = d2 - d4;
            dExp = (Math.exp(d3 * d) * d5) + (Math.exp(this.ColorUtilsCompanion * d) * d4);
            double d6 = this.ColorUtils;
            double dExp2 = Math.exp(d6 * d);
            double d7 = this.ColorUtilsCompanion;
            dCos = (d5 * d6 * dExp2) + (d4 * d7 * Math.exp(d7 * d));
        } else if (f2 == 1.0f) {
            double d8 = this.Messages_gKt;
            double d9 = f;
            double d10 = ((double) p1) + (d8 * d9);
            double d11 = d9 + (d10 * d);
            double dExp3 = Math.exp((-d8) * d);
            double dExp4 = Math.exp((-this.Messages_gKt) * d);
            double d12 = -this.Messages_gKt;
            dCos = (d10 * Math.exp(d12 * d)) + (dExp4 * d11 * d12);
            dExp = d11 * dExp3;
        } else {
            double d13 = 1.0d / this.IsEnabledMessage;
            double d14 = this.Messages_gKt;
            double d15 = f;
            double d16 = d13 * ((((double) f2) * d14 * d15) + ((double) p1));
            dExp = Math.exp(((double) (-f2)) * d14 * d) * ((Math.cos(this.IsEnabledMessage * d) * d15) + (Math.sin(this.IsEnabledMessage * d) * d16));
            double d17 = this.Messages_gKt;
            float f3 = this.IsEnabledMessageCompanion;
            double d18 = f3;
            double dExp5 = Math.exp(((double) (-f3)) * d17 * d);
            double d19 = this.IsEnabledMessage;
            double d20 = -d19;
            double dSin = Math.sin(d19 * d);
            double d21 = this.IsEnabledMessage;
            dCos = (((d20 * d15 * dSin) + (d16 * d21 * Math.cos(d21 * d))) * dExp5) + ((-d17) * dExp * d18);
        }
        return SpringSimulationKt.IsEnabledMessage((float) (dExp + ((double) this.FlutterError)), (float) dCos);
    }
}
