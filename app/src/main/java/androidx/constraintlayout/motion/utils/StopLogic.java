package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.motion.widget.MotionInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class StopLogic extends MotionInterpolator {
    private float ArtificialStackFrames;
    private float ColorUtils;
    private float ColorUtilsCompanion;
    private float FlutterError;
    private boolean IsEnabledMessage = false;
    private int IsEnabledMessageCompanion;
    private float Messages_gKt;
    private float ToggleMessage;
    private float ToggleMessageCompanion;
    private float WakelockPlusApi;
    private String WakelockPlusApiCodec;
    private float WakelockPlusApiCompanion;
    private float WakelockPlusApiCompanionExternalSyntheticLambda0;
    private float WakelockPlusApiCompanioncodec2;

    public final void IsEnabledMessageCompanion(float f, float f2, float f3, float f4, float f5, float f6) {
        this.ArtificialStackFrames = f;
        boolean z = f > f2;
        this.IsEnabledMessage = z;
        if (z) {
            ColorUtils(-f3, f - f2, f5, f6, f4);
        } else {
            ColorUtils(f3, f2 - f, f5, f6, f4);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
    public final float FlutterError() {
        return this.IsEnabledMessage ? -IsEnabledMessageCompanion(this.FlutterError) : IsEnabledMessageCompanion(this.FlutterError);
    }

    private void ColorUtils(float f, float f2, float f3, float f4, float f5) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.Messages_gKt = f;
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float fSqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (fSqrt < f4) {
                this.WakelockPlusApiCodec = "backward accelerate, decelerate";
                this.IsEnabledMessageCompanion = 2;
                this.Messages_gKt = f;
                this.ToggleMessage = fSqrt;
                this.WakelockPlusApiCompanioncodec2 = 0.0f;
                float f8 = (fSqrt - f) / f3;
                this.ColorUtils = f8;
                this.WakelockPlusApiCompanion = fSqrt / f3;
                this.ColorUtilsCompanion = ((f + fSqrt) * f8) / 2.0f;
                this.ToggleMessageCompanion = f2;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f2;
                return;
            }
            this.WakelockPlusApiCodec = "backward accelerate cruse decelerate";
            this.IsEnabledMessageCompanion = 3;
            this.Messages_gKt = f;
            this.ToggleMessage = f4;
            this.WakelockPlusApiCompanioncodec2 = f4;
            float f9 = (f4 - f) / f3;
            this.ColorUtils = f9;
            float f10 = f4 / f3;
            this.WakelockPlusApi = f10;
            float f11 = ((f + f4) * f9) / 2.0f;
            float f12 = (f10 * f4) / 2.0f;
            this.WakelockPlusApiCompanion = ((f2 - f11) - f12) / f4;
            this.ColorUtilsCompanion = f11;
            this.ToggleMessageCompanion = f2 - f12;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f2;
            return;
        }
        if (f7 >= f2) {
            this.WakelockPlusApiCodec = "hard stop";
            this.IsEnabledMessageCompanion = 1;
            this.Messages_gKt = f;
            this.ToggleMessage = 0.0f;
            this.ColorUtilsCompanion = f2;
            this.ColorUtils = (2.0f * f2) / f;
            return;
        }
        float f13 = f2 - f7;
        float f14 = f13 / f;
        if (f14 + f6 < f5) {
            this.WakelockPlusApiCodec = "cruse decelerate";
            this.IsEnabledMessageCompanion = 2;
            this.Messages_gKt = f;
            this.ToggleMessage = f;
            this.WakelockPlusApiCompanioncodec2 = 0.0f;
            this.ColorUtilsCompanion = f13;
            this.ToggleMessageCompanion = f2;
            this.ColorUtils = f14;
            this.WakelockPlusApiCompanion = f6;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f3 * f2) + ((f * f) / 2.0f));
        float f15 = (fSqrt2 - f) / f3;
        this.ColorUtils = f15;
        float f16 = fSqrt2 / f3;
        this.WakelockPlusApiCompanion = f16;
        if (fSqrt2 < f4) {
            this.WakelockPlusApiCodec = "accelerate decelerate";
            this.IsEnabledMessageCompanion = 2;
            this.Messages_gKt = f;
            this.ToggleMessage = fSqrt2;
            this.WakelockPlusApiCompanioncodec2 = 0.0f;
            this.ColorUtils = f15;
            this.WakelockPlusApiCompanion = f16;
            this.ColorUtilsCompanion = ((f + fSqrt2) * f15) / 2.0f;
            this.ToggleMessageCompanion = f2;
            return;
        }
        this.WakelockPlusApiCodec = "accelerate cruse decelerate";
        this.IsEnabledMessageCompanion = 3;
        this.Messages_gKt = f;
        this.ToggleMessage = f4;
        this.WakelockPlusApiCompanioncodec2 = f4;
        float f17 = (f4 - f) / f3;
        this.ColorUtils = f17;
        float f18 = f4 / f3;
        this.WakelockPlusApi = f18;
        float f19 = ((f + f4) * f17) / 2.0f;
        float f20 = (f18 * f4) / 2.0f;
        this.WakelockPlusApiCompanion = ((f2 - f19) - f20) / f4;
        this.ColorUtilsCompanion = f19;
        this.ToggleMessageCompanion = f2 - f20;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f2;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2;
        float f3 = this.ColorUtils;
        if (f <= f3) {
            float f4 = this.Messages_gKt;
            f2 = (f4 * f) + ((((this.ToggleMessage - f4) * f) * f) / (f3 * 2.0f));
        } else {
            int i = this.IsEnabledMessageCompanion;
            if (i == 1) {
                f2 = this.ColorUtilsCompanion;
            } else {
                float f5 = f - f3;
                float f6 = this.WakelockPlusApiCompanion;
                if (f5 < f6) {
                    float f7 = this.ColorUtilsCompanion;
                    float f8 = this.ToggleMessage;
                    f2 = f7 + (f8 * f5) + ((((this.WakelockPlusApiCompanioncodec2 - f8) * f5) * f5) / (f6 * 2.0f));
                } else if (i == 2) {
                    f2 = this.ToggleMessageCompanion;
                } else {
                    float f9 = f5 - f6;
                    float f10 = this.WakelockPlusApi;
                    if (f9 < f10) {
                        float f11 = this.ToggleMessageCompanion;
                        float f12 = this.WakelockPlusApiCompanioncodec2 * f9;
                        f2 = (f11 + f12) - ((f12 * f9) / (f10 * 2.0f));
                    } else {
                        f2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    }
                }
            }
        }
        this.FlutterError = f;
        return this.IsEnabledMessage ? this.ArtificialStackFrames - f2 : this.ArtificialStackFrames + f2;
    }

    private float IsEnabledMessageCompanion(float f) {
        float f2 = this.ColorUtils;
        if (f <= f2) {
            float f3 = this.Messages_gKt;
            return f3 + (((this.ToggleMessage - f3) * f) / f2);
        }
        int i = this.IsEnabledMessageCompanion;
        if (i == 1) {
            return 0.0f;
        }
        float f4 = f - f2;
        float f5 = this.WakelockPlusApiCompanion;
        if (f4 < f5) {
            float f6 = this.ToggleMessage;
            return f6 + (((this.WakelockPlusApiCompanioncodec2 - f6) * f4) / f5);
        }
        if (i == 2) {
            return this.ToggleMessageCompanion;
        }
        float f7 = f4 - f5;
        float f8 = this.WakelockPlusApi;
        if (f7 >= f8) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        float f9 = this.WakelockPlusApiCompanioncodec2;
        return f9 - ((f7 * f9) / f8);
    }
}
