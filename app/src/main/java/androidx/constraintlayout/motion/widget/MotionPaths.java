package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class MotionPaths implements Comparable<MotionPaths> {
    static String[] ColorUtilsCompanion = {"position", "x", "y", "width", "height", "pathRotate"};
    public float ArtificialStackFrames;
    LinkedHashMap<String, ConstraintAttribute> ColorUtils;
    Easing FlutterError;
    public float IsEnabledMessage;
    int IsEnabledMessageCompanion;
    int Messages_gKt;
    double[] ToggleMessage;
    float ToggleMessageCompanion;
    int WakelockPlusApi;
    float WakelockPlusApiCodec;
    float WakelockPlusApiCompanion;
    public float WakelockPlusApiCompanionExternalSyntheticLambda0;
    float WakelockPlusApiCompanionExternalSyntheticLambda1;
    double[] WakelockPlusApiCompanioncodec2;
    public float _CREATION;

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(MotionPaths motionPaths) {
        return Float.compare(this.WakelockPlusApiCompanionExternalSyntheticLambda1, motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    public MotionPaths() {
        this.IsEnabledMessageCompanion = 0;
        this.WakelockPlusApiCompanion = Float.NaN;
        this.ToggleMessageCompanion = Float.NaN;
        this.Messages_gKt = Key.ColorUtils;
        this.ColorUtils = new LinkedHashMap<>();
        this.WakelockPlusApi = 0;
        this.WakelockPlusApiCompanioncodec2 = new double[18];
        this.ToggleMessage = new double[18];
    }

    public MotionPaths(int i, int i2, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        this.IsEnabledMessageCompanion = 0;
        this.WakelockPlusApiCompanion = Float.NaN;
        this.ToggleMessageCompanion = Float.NaN;
        this.Messages_gKt = Key.ColorUtils;
        this.ColorUtils = new LinkedHashMap<>();
        this.WakelockPlusApi = 0;
        this.WakelockPlusApiCompanioncodec2 = new double[18];
        this.ToggleMessage = new double[18];
        int i3 = keyPosition.WakelockPlusApiCompanioncodec2;
        if (i3 == 1) {
            float f = keyPosition.IsEnabledMessage / 100.0f;
            this.WakelockPlusApiCodec = f;
            this.IsEnabledMessageCompanion = keyPosition.WakelockPlusApiCompanion;
            float f2 = Float.isNaN(keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1) ? f : keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1;
            float f3 = Float.isNaN(keyPosition.WakelockPlusApiCodec) ? f : keyPosition.WakelockPlusApiCodec;
            float f4 = motionPaths2.ArtificialStackFrames;
            float f5 = motionPaths.ArtificialStackFrames;
            float f6 = motionPaths2.IsEnabledMessage;
            float f7 = motionPaths.IsEnabledMessage;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCodec;
            f = Float.isNaN(keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda0) ? f : keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda0;
            float f8 = motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0;
            float f9 = motionPaths.ArtificialStackFrames;
            float f10 = motionPaths._CREATION;
            float f11 = motionPaths.IsEnabledMessage;
            float f12 = (motionPaths2.WakelockPlusApiCompanionExternalSyntheticLambda0 + (motionPaths2.ArtificialStackFrames / 2.0f)) - ((f9 / 2.0f) + f8);
            float f13 = (motionPaths2._CREATION + (motionPaths2.IsEnabledMessage / 2.0f)) - ((f11 / 2.0f) + f10);
            float f14 = f12 * f;
            float f15 = ((f4 - f5) * f2) / 2.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (int) ((f8 + f14) - f15);
            float f16 = f * f13;
            float f17 = ((f6 - f7) * f3) / 2.0f;
            this._CREATION = (int) ((f10 + f16) - f17);
            this.ArtificialStackFrames = (int) (f9 + r9);
            this.IsEnabledMessage = (int) (f11 + r11);
            float f18 = Float.isNaN(keyPosition.ArtificialStackFrames) ? 0.0f : keyPosition.ArtificialStackFrames;
            this.WakelockPlusApi = 1;
            float f19 = (int) ((motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0 + f14) - f15);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f19;
            float f20 = (int) ((motionPaths._CREATION + f16) - f17);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f19 + ((-f13) * f18);
            this._CREATION = f20 + (f12 * f18);
            this.FlutterError = Easing.FlutterError(keyPosition.ICustomTabsCallback);
            this.Messages_gKt = keyPosition.Messages_gKt;
            return;
        }
        if (i3 != 2) {
            float f21 = keyPosition.IsEnabledMessage / 100.0f;
            this.WakelockPlusApiCodec = f21;
            this.IsEnabledMessageCompanion = keyPosition.WakelockPlusApiCompanion;
            float f22 = Float.isNaN(keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1) ? f21 : keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1;
            float f23 = Float.isNaN(keyPosition.WakelockPlusApiCodec) ? f21 : keyPosition.WakelockPlusApiCodec;
            float f24 = motionPaths2.ArtificialStackFrames;
            float f25 = motionPaths.ArtificialStackFrames;
            float f26 = motionPaths2.IsEnabledMessage;
            float f27 = motionPaths.IsEnabledMessage;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCodec;
            float f28 = motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0;
            float f29 = motionPaths._CREATION;
            float f30 = (motionPaths2.WakelockPlusApiCompanionExternalSyntheticLambda0 + (f24 / 2.0f)) - ((f25 / 2.0f) + f28);
            float f31 = (motionPaths2._CREATION + (f26 / 2.0f)) - (f29 + (f27 / 2.0f));
            float f32 = ((f24 - f25) * f22) / 2.0f;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (int) ((f28 + (f30 * f21)) - f32);
            float f33 = ((f26 - f27) * f23) / 2.0f;
            this._CREATION = (int) ((f29 + (f31 * f21)) - f33);
            this.ArtificialStackFrames = (int) (f25 + r10);
            this.IsEnabledMessage = (int) (f27 + r12);
            float f34 = Float.isNaN(keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda0) ? f21 : keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda0;
            float f35 = Float.isNaN(keyPosition.ToggleMessageCompanion) ? 0.0f : keyPosition.ToggleMessageCompanion;
            f21 = Float.isNaN(keyPosition.ArtificialStackFrames) ? f21 : keyPosition.ArtificialStackFrames;
            float f36 = !Float.isNaN(keyPosition.WakelockPlusApi) ? keyPosition.WakelockPlusApi : 0.0f;
            this.WakelockPlusApi = 2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (int) (((motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0 + (f34 * f30)) + (f36 * f31)) - f32);
            this._CREATION = (int) (((motionPaths._CREATION + (f30 * f35)) + (f31 * f21)) - f33);
            this.FlutterError = Easing.FlutterError(keyPosition.ICustomTabsCallback);
            this.Messages_gKt = keyPosition.Messages_gKt;
            return;
        }
        float f37 = keyPosition.IsEnabledMessage / 100.0f;
        this.WakelockPlusApiCodec = f37;
        this.IsEnabledMessageCompanion = keyPosition.WakelockPlusApiCompanion;
        float f38 = Float.isNaN(keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1) ? f37 : keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda1;
        float f39 = Float.isNaN(keyPosition.WakelockPlusApiCodec) ? f37 : keyPosition.WakelockPlusApiCodec;
        float f40 = motionPaths2.ArtificialStackFrames;
        float f41 = motionPaths.ArtificialStackFrames;
        float f42 = motionPaths2.IsEnabledMessage;
        float f43 = motionPaths.IsEnabledMessage;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCodec;
        float f44 = motionPaths.WakelockPlusApiCompanionExternalSyntheticLambda0;
        float f45 = motionPaths._CREATION;
        float f46 = motionPaths2.WakelockPlusApiCompanionExternalSyntheticLambda0;
        float f47 = f40 / 2.0f;
        float f48 = motionPaths2._CREATION;
        float f49 = f42 / 2.0f;
        float f50 = (f40 - f41) * f38;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (int) ((f44 + (((f46 + f47) - ((f41 / 2.0f) + f44)) * f37)) - (f50 / 2.0f));
        float f51 = (f42 - f43) * f39;
        this._CREATION = (int) ((f45 + (((f48 + f49) - ((f43 / 2.0f) + f45)) * f37)) - (f51 / 2.0f));
        this.ArtificialStackFrames = (int) (f41 + f50);
        this.IsEnabledMessage = (int) (f43 + f51);
        this.WakelockPlusApi = 3;
        if (!Float.isNaN(keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (int) (keyPosition.WakelockPlusApiCompanionExternalSyntheticLambda0 * ((int) (i - this.ArtificialStackFrames)));
        }
        if (!Float.isNaN(keyPosition.ArtificialStackFrames)) {
            this._CREATION = (int) (keyPosition.ArtificialStackFrames * ((int) (i2 - this.IsEnabledMessage)));
        }
        this.FlutterError = Easing.FlutterError(keyPosition.ICustomTabsCallback);
        this.Messages_gKt = keyPosition.Messages_gKt;
    }

    static boolean ColorUtils(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    final void FlutterError(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        float f2 = this._CREATION;
        float f3 = this.ArtificialStackFrames;
        float f4 = this.IsEnabledMessage;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        fArr[i] = f + (f3 / 2.0f) + 0.0f;
        fArr[i + 1] = f2 + (f4 / 2.0f) + 0.0f;
    }

    public static void IsEnabledMessage(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((f4 * 0.0f) / 2.0f);
        float f9 = f5 - ((f6 * 0.0f) / 2.0f);
        fArr[0] = ((1.0f - f) * f8) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = ((1.0f - f2) * f9) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    public final void FlutterError(ConstraintSet.Constraint constraint) {
        this.FlutterError = Easing.FlutterError(constraint.ColorUtils.ToggleMessageCompanion);
        this.Messages_gKt = constraint.ColorUtils.FlutterError;
        this.WakelockPlusApiCompanion = constraint.ColorUtils.Messages_gKt;
        this.IsEnabledMessageCompanion = constraint.ColorUtils.IsEnabledMessage;
        this.ToggleMessageCompanion = constraint.FlutterError.FlutterError;
        for (String str : constraint.IsEnabledMessageCompanion.keySet()) {
            ConstraintAttribute constraintAttribute = constraint.IsEnabledMessageCompanion.get(str);
            if (constraintAttribute.FlutterError != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.ColorUtils.put(str, constraintAttribute);
            }
        }
    }
}
