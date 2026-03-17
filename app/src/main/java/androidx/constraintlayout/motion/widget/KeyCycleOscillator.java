package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.motion.utils.Oscillator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class KeyCycleOscillator {
    public CycleOscillator ColorUtils;
    CurveFit FlutterError;
    protected ConstraintAttribute IsEnabledMessage;
    String IsEnabledMessageCompanion;
    int ToggleMessageCompanion = 0;
    public int ColorUtilsCompanion = 0;
    ArrayList<WavePoint> WakelockPlusApiCompanion = new ArrayList<>();

    public abstract void IsEnabledMessageCompanion(View view, float f);

    static class WavePoint {
        int ColorUtils;
        float ColorUtilsCompanion;
        float IsEnabledMessage;
        float IsEnabledMessageCompanion;

        public WavePoint(int i, float f, float f2, float f3) {
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = f3;
            this.IsEnabledMessage = f2;
            this.ColorUtilsCompanion = f;
        }
    }

    public String toString() {
        String string = this.IsEnabledMessageCompanion;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (WavePoint wavePoint : this.WakelockPlusApiCompanion) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append("[");
            sb.append(wavePoint.ColorUtils);
            sb.append(" , ");
            sb.append(decimalFormat.format(wavePoint.IsEnabledMessageCompanion));
            sb.append("] ");
            string = sb.toString();
        }
        return string;
    }

    public final float ColorUtils(float f) {
        CycleOscillator cycleOscillator = this.ColorUtils;
        CurveFit curveFit = cycleOscillator.FlutterError;
        if (curveFit != null) {
            curveFit.ColorUtilsCompanion(f, cycleOscillator.ToggleMessageCompanion);
        } else {
            double[] dArr = cycleOscillator.ToggleMessageCompanion;
            dArr[0] = cycleOscillator.IsEnabledMessage[0];
            dArr[1] = cycleOscillator.WakelockPlusApiCompanioncodec2[0];
        }
        return (float) (cycleOscillator.ToggleMessageCompanion[0] + (cycleOscillator.ColorUtils.IsEnabledMessageCompanion(f) * cycleOscillator.ToggleMessageCompanion[1]));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static androidx.constraintlayout.motion.widget.KeyCycleOscillator FlutterError(java.lang.String r1) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.KeyCycleOscillator.FlutterError(java.lang.String):androidx.constraintlayout.motion.widget.KeyCycleOscillator");
    }

    public final void FlutterError(int i, int i2, int i3, float f, float f2, float f3, ConstraintAttribute constraintAttribute) {
        this.WakelockPlusApiCompanion.add(new WavePoint(i, f, f2, f3));
        if (i3 != -1) {
            this.ColorUtilsCompanion = i3;
        }
        this.ToggleMessageCompanion = i2;
        this.IsEnabledMessage = constraintAttribute;
    }

    static class ElevationSet extends KeyCycleOscillator {
        ElevationSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setElevation(ColorUtils(f));
        }
    }

    static class AlphaSet extends KeyCycleOscillator {
        AlphaSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setAlpha(ColorUtils(f));
        }
    }

    static class RotationSet extends KeyCycleOscillator {
        RotationSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setRotation(ColorUtils(f));
        }
    }

    static class RotationXset extends KeyCycleOscillator {
        RotationXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setRotationX(ColorUtils(f));
        }
    }

    static class RotationYset extends KeyCycleOscillator {
        RotationYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setRotationY(ColorUtils(f));
        }
    }

    static class PathRotateSet extends KeyCycleOscillator {
        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
        }

        PathRotateSet() {
        }
    }

    static class ScaleXset extends KeyCycleOscillator {
        ScaleXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setScaleX(ColorUtils(f));
        }
    }

    static class ScaleYset extends KeyCycleOscillator {
        ScaleYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setScaleY(ColorUtils(f));
        }
    }

    static class TranslationXset extends KeyCycleOscillator {
        TranslationXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setTranslationX(ColorUtils(f));
        }
    }

    static class TranslationYset extends KeyCycleOscillator {
        TranslationYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setTranslationY(ColorUtils(f));
        }
    }

    static class TranslationZset extends KeyCycleOscillator {
        TranslationZset() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            view.setTranslationZ(ColorUtils(f));
        }
    }

    static class CustomSet extends KeyCycleOscillator {
        float[] Messages_gKt = new float[1];

        CustomSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            this.Messages_gKt[0] = ColorUtils(f);
            this.IsEnabledMessage.IsEnabledMessage(view, this.Messages_gKt);
        }
    }

    static class ProgressSet extends KeyCycleOscillator {
        boolean WakelockPlusApi = false;

        ProgressSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.KeyCycleOscillator
        public final void IsEnabledMessageCompanion(View view, float f) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(ColorUtils(f));
                return;
            }
            if (this.WakelockPlusApi) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.WakelockPlusApi = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(ColorUtils(f)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class IntDoubleSort {
        private IntDoubleSort() {
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class IntFloatFloatSort {
        private IntFloatFloatSort() {
        }
    }

    public static class CycleOscillator {
        private final int ArtificialStackFrames;
        float ColorUtilsCompanion;
        CurveFit FlutterError;
        float[] IsEnabledMessage;
        float[] Messages_gKt;
        double[] ToggleMessage;
        double[] ToggleMessageCompanion;
        float[] WakelockPlusApi;
        double[] WakelockPlusApiCompanion;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        float[] WakelockPlusApiCompanioncodec2;
        Oscillator ColorUtils = new Oscillator();
        public HashMap<String, ConstraintAttribute> IsEnabledMessageCompanion = new HashMap<>();

        CycleOscillator(int i, int i2, int i3) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
            this.ArtificialStackFrames = i2;
            this.ColorUtils.WakelockPlusApiCompanion = i;
            this.WakelockPlusApiCompanioncodec2 = new float[i3];
            this.ToggleMessage = new double[i3];
            this.Messages_gKt = new float[i3];
            this.IsEnabledMessage = new float[i3];
            this.WakelockPlusApi = new float[i3];
        }

        public final double FlutterError(float f) {
            CurveFit curveFit = this.FlutterError;
            if (curveFit != null) {
                double d = f;
                curveFit.FlutterError(d, this.WakelockPlusApiCompanion);
                this.FlutterError.ColorUtilsCompanion(d, this.ToggleMessageCompanion);
            } else {
                double[] dArr = this.WakelockPlusApiCompanion;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            double d2 = f;
            double dIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(d2);
            double dColorUtils = this.ColorUtils.ColorUtils(d2);
            double[] dArr2 = this.WakelockPlusApiCompanion;
            return dArr2[0] + (dIsEnabledMessageCompanion * dArr2[1]) + (dColorUtils * this.ToggleMessageCompanion[1]);
        }
    }
}
