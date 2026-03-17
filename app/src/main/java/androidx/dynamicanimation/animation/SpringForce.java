package androidx.dynamicanimation.animation;

import androidx.dynamicanimation.animation.DynamicAnimation;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class SpringForce implements Force {
    public boolean ColorUtils;
    double ColorUtilsCompanion;
    double FlutterError;
    public double IsEnabledMessage;
    public double IsEnabledMessageCompanion;
    private final DynamicAnimation.MassState Messages_gKt;
    private double ToggleMessage;
    private double ToggleMessageCompanion;
    double WakelockPlusApi;
    private double WakelockPlusApiCompanion;

    public SpringForce() {
        this.ColorUtilsCompanion = Math.sqrt(1500.0d);
        this.IsEnabledMessage = 0.5d;
        this.ColorUtils = false;
        this.IsEnabledMessageCompanion = Double.MAX_VALUE;
        this.Messages_gKt = new DynamicAnimation.MassState();
    }

    public SpringForce(float f) {
        this.ColorUtilsCompanion = Math.sqrt(1500.0d);
        this.IsEnabledMessage = 0.5d;
        this.ColorUtils = false;
        this.IsEnabledMessageCompanion = Double.MAX_VALUE;
        this.Messages_gKt = new DynamicAnimation.MassState();
        this.IsEnabledMessageCompanion = f;
    }

    public final SpringForce ColorUtils(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.ColorUtilsCompanion = Math.sqrt(f);
        this.ColorUtils = false;
        return this;
    }

    private void IsEnabledMessageCompanion() {
        if (this.ColorUtils) {
            return;
        }
        if (this.IsEnabledMessageCompanion == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d = this.IsEnabledMessage;
        if (d > 1.0d) {
            double d2 = this.ColorUtilsCompanion;
            this.WakelockPlusApiCompanion = ((-d) * d2) + (d2 * Math.sqrt((d * d) - 1.0d));
            double d3 = this.IsEnabledMessage;
            double d4 = this.ColorUtilsCompanion;
            this.ToggleMessageCompanion = ((-d3) * d4) - (d4 * Math.sqrt((d3 * d3) - 1.0d));
        } else if (d >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d < 1.0d) {
            this.ToggleMessage = this.ColorUtilsCompanion * Math.sqrt(1.0d - (d * d));
        }
        this.ColorUtils = true;
    }

    final DynamicAnimation.MassState ColorUtils(double d, double d2, long j) {
        double dPow;
        double dCos;
        IsEnabledMessageCompanion();
        double d3 = j / 1000.0d;
        double d4 = d - this.IsEnabledMessageCompanion;
        double d5 = this.IsEnabledMessage;
        if (d5 > 1.0d) {
            double d6 = this.ToggleMessageCompanion;
            double d7 = ((d6 * d4) - d2) / (d6 - this.WakelockPlusApiCompanion);
            double d8 = d4 - d7;
            dPow = (Math.pow(2.718281828459045d, d6 * d3) * d8) + (Math.pow(2.718281828459045d, this.WakelockPlusApiCompanion * d3) * d7);
            double d9 = this.ToggleMessageCompanion;
            double dPow2 = Math.pow(2.718281828459045d, d9 * d3);
            double d10 = this.WakelockPlusApiCompanion;
            dCos = (d8 * d9 * dPow2) + (d7 * d10 * Math.pow(2.718281828459045d, d10 * d3));
        } else if (d5 == 1.0d) {
            double d11 = this.ColorUtilsCompanion;
            double d12 = d2 + (d11 * d4);
            double d13 = d4 + (d12 * d3);
            dPow = Math.pow(2.718281828459045d, (-d11) * d3) * d13;
            double dPow3 = Math.pow(2.718281828459045d, (-this.ColorUtilsCompanion) * d3);
            double d14 = -this.ColorUtilsCompanion;
            dCos = (d13 * dPow3 * d14) + (d12 * Math.pow(2.718281828459045d, d3 * d14));
        } else {
            double d15 = 1.0d / this.ToggleMessage;
            double d16 = this.ColorUtilsCompanion;
            double d17 = d15 * ((d5 * d16 * d4) + d2);
            dPow = Math.pow(2.718281828459045d, (-d5) * d16 * d3) * ((Math.cos(this.ToggleMessage * d3) * d4) + (Math.sin(this.ToggleMessage * d3) * d17));
            double d18 = this.ColorUtilsCompanion;
            double d19 = -d18;
            double d20 = this.IsEnabledMessage;
            double dPow4 = Math.pow(2.718281828459045d, (-d20) * d18 * d3);
            double d21 = this.ToggleMessage;
            double d22 = -d21;
            double dSin = Math.sin(d21 * d3);
            double d23 = this.ToggleMessage;
            dCos = (d19 * dPow * d20) + (((d22 * d4 * dSin) + (d17 * d23 * Math.cos(d23 * d3))) * dPow4);
        }
        this.Messages_gKt.ColorUtils = (float) (dPow + this.IsEnabledMessageCompanion);
        this.Messages_gKt.IsEnabledMessage = (float) dCos;
        return this.Messages_gKt;
    }
}
