package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.motion.widget.KeyCycleOscillator;

/* JADX INFO: loaded from: classes6.dex */
public class VelocityMatrix {
    public float ColorUtils;
    public float ColorUtilsCompanion;
    public float FlutterError;
    public float IsEnabledMessage;
    public float IsEnabledMessageCompanion;
    public float WakelockPlusApi;

    public final void ColorUtils(KeyCycleOscillator keyCycleOscillator, KeyCycleOscillator keyCycleOscillator2, float f) {
        if (keyCycleOscillator != null) {
            this.ColorUtils = (float) keyCycleOscillator.ColorUtils.FlutterError(f);
        }
        if (keyCycleOscillator2 != null) {
            this.ColorUtilsCompanion = (float) keyCycleOscillator2.ColorUtils.FlutterError(f);
        }
    }

    public final void ColorUtilsCompanion(KeyCycleOscillator keyCycleOscillator, KeyCycleOscillator keyCycleOscillator2, float f) {
        if (keyCycleOscillator == null && keyCycleOscillator2 == null) {
            return;
        }
        if (keyCycleOscillator == null) {
            this.FlutterError = (float) keyCycleOscillator.ColorUtils.FlutterError(f);
        }
        if (keyCycleOscillator2 == null) {
            this.IsEnabledMessage = (float) keyCycleOscillator2.ColorUtils.FlutterError(f);
        }
    }

    public final void FlutterError(float f, float f2, int i, int i2, float[] fArr) {
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = (f - 0.5f) * 2.0f;
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = this.ColorUtils;
        float f8 = this.ColorUtilsCompanion;
        float f9 = this.FlutterError;
        float f10 = this.IsEnabledMessage;
        float radians = (float) Math.toRadians(this.WakelockPlusApi);
        float radians2 = (float) Math.toRadians(this.IsEnabledMessageCompanion);
        double d = radians;
        double d2 = i2 * f6;
        float fSin = (float) ((((double) ((-i) * f5)) * Math.sin(d)) - (Math.cos(d) * d2));
        float fCos = (float) ((((double) (i * f5)) * Math.cos(d)) - (d2 * Math.sin(d)));
        fArr[0] = f3 + f7 + (f9 * f5) + (fSin * radians2);
        fArr[1] = f4 + f8 + (f10 * f6) + (radians2 * fCos);
    }
}
