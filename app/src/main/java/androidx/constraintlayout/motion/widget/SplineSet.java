package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SplineSet {
    protected CurveFit ColorUtilsCompanion;
    String FlutterError;
    private int IsEnabledMessageCompanion;
    protected int[] ColorUtils = new int[10];
    protected float[] IsEnabledMessage = new float[10];

    public abstract void IsEnabledMessage(View view, float f);

    public String toString() {
        String string = this.FlutterError;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.IsEnabledMessageCompanion; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append("[");
            sb.append(this.ColorUtils[i]);
            sb.append(" , ");
            sb.append(decimalFormat.format(this.IsEnabledMessage[i]));
            sb.append("] ");
            string = sb.toString();
        }
        return string;
    }

    public final float FlutterError(float f) {
        return (float) this.ColorUtilsCompanion.FlutterError(f);
    }

    public final float IsEnabledMessage(float f) {
        return (float) this.ColorUtilsCompanion.ColorUtils(f);
    }

    static SplineSet ColorUtilsCompanion(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static androidx.constraintlayout.motion.widget.SplineSet IsEnabledMessageCompanion(java.lang.String r1) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.SplineSet.IsEnabledMessageCompanion(java.lang.String):androidx.constraintlayout.motion.widget.SplineSet");
    }

    public void IsEnabledMessage(int i, float f) {
        int[] iArr = this.ColorUtils;
        if (iArr.length < this.IsEnabledMessageCompanion + 1) {
            this.ColorUtils = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.IsEnabledMessage;
            this.IsEnabledMessage = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.ColorUtils;
        int i2 = this.IsEnabledMessageCompanion;
        iArr2[i2] = i;
        this.IsEnabledMessage[i2] = f;
        this.IsEnabledMessageCompanion = i2 + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ColorUtils(int r10) {
        /*
            r9 = this;
            int r0 = r9.IsEnabledMessageCompanion
            if (r0 != 0) goto L5
            return
        L5:
            int[] r1 = r9.ColorUtils
            float[] r2 = r9.IsEnabledMessage
            r3 = 1
            int r0 = r0 - r3
            androidx.constraintlayout.motion.widget.SplineSet.Sort.ColorUtils(r1, r2, r0)
            r0 = r3
            r1 = r0
        L10:
            int r2 = r9.IsEnabledMessageCompanion
            if (r0 >= r2) goto L23
            int[] r2 = r9.ColorUtils
            int r4 = r0 + (-1)
            r4 = r2[r4]
            r2 = r2[r0]
            if (r4 == r2) goto L20
            int r1 = r1 + 1
        L20:
            int r0 = r0 + 1
            goto L10
        L23:
            double[] r0 = new double[r1]
            int[] r1 = new int[]{r1, r3}
            java.lang.Class r2 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r2, r1)
            double[][] r1 = (double[][]) r1
            r2 = 0
            r3 = r2
            r4 = r3
        L34:
            int r5 = r9.IsEnabledMessageCompanion
            if (r3 >= r5) goto L5f
            if (r3 <= 0) goto L44
            int[] r5 = r9.ColorUtils
            r6 = r5[r3]
            int r7 = r3 + (-1)
            r5 = r5[r7]
            if (r6 == r5) goto L5c
        L44:
            int[] r5 = r9.ColorUtils
            r5 = r5[r3]
            double r5 = (double) r5
            r7 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r5 = r5 * r7
            r0[r4] = r5
            r5 = r1[r4]
            float[] r6 = r9.IsEnabledMessage
            r6 = r6[r3]
            double r6 = (double) r6
            r5[r2] = r6
            int r4 = r4 + 1
        L5c:
            int r3 = r3 + 1
            goto L34
        L5f:
            androidx.constraintlayout.motion.utils.CurveFit r10 = androidx.constraintlayout.motion.utils.CurveFit.ColorUtilsCompanion(r10, r0, r1)
            r9.ColorUtilsCompanion = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.SplineSet.ColorUtils(int):void");
    }

    static class ElevationSet extends SplineSet {
        ElevationSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setElevation(FlutterError(f));
        }
    }

    static class AlphaSet extends SplineSet {
        AlphaSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setAlpha(FlutterError(f));
        }
    }

    static class RotationSet extends SplineSet {
        RotationSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setRotation(FlutterError(f));
        }
    }

    static class RotationXset extends SplineSet {
        RotationXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setRotationX(FlutterError(f));
        }
    }

    static class RotationYset extends SplineSet {
        RotationYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setRotationY(FlutterError(f));
        }
    }

    static class PivotXset extends SplineSet {
        PivotXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setPivotX(FlutterError(f));
        }
    }

    static class PivotYset extends SplineSet {
        PivotYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setPivotY(FlutterError(f));
        }
    }

    static class PathRotate extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
        }

        PathRotate() {
        }
    }

    static class ScaleXset extends SplineSet {
        ScaleXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setScaleX(FlutterError(f));
        }
    }

    static class ScaleYset extends SplineSet {
        ScaleYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setScaleY(FlutterError(f));
        }
    }

    static class TranslationXset extends SplineSet {
        TranslationXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setTranslationX(FlutterError(f));
        }
    }

    static class TranslationYset extends SplineSet {
        TranslationYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setTranslationY(FlutterError(f));
        }
    }

    static class TranslationZset extends SplineSet {
        TranslationZset() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            view.setTranslationZ(FlutterError(f));
        }
    }

    static class CustomSet extends SplineSet {
        String IsEnabledMessageCompanion;
        float[] Messages_gKt;
        SparseArray<ConstraintAttribute> ToggleMessageCompanion;

        public CustomSet(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.IsEnabledMessageCompanion = str.split(",")[1];
            this.ToggleMessageCompanion = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void ColorUtils(int i) {
            int size = this.ToggleMessageCompanion.size();
            int i2 = ConstraintAttribute.AnonymousClass1.FlutterError[this.ToggleMessageCompanion.valueAt(0).FlutterError.ordinal()];
            int i3 = (i2 == 1 || i2 == 2) ? 4 : 1;
            double[] dArr = new double[size];
            this.Messages_gKt = new float[i3];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i3);
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = this.ToggleMessageCompanion.keyAt(i4);
                ConstraintAttribute constraintAttributeValueAt = this.ToggleMessageCompanion.valueAt(i4);
                dArr[i4] = ((double) iKeyAt) * 0.01d;
                constraintAttributeValueAt.IsEnabledMessageCompanion(this.Messages_gKt);
                int i5 = 0;
                while (true) {
                    if (i5 < this.Messages_gKt.length) {
                        dArr2[i4][i5] = r6[i5];
                        i5++;
                    }
                }
            }
            this.ColorUtilsCompanion = CurveFit.ColorUtilsCompanion(i, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(f, this.Messages_gKt);
            this.ToggleMessageCompanion.valueAt(0).IsEnabledMessage(view, this.Messages_gKt);
        }
    }

    static class ProgressSet extends SplineSet {
        boolean IsEnabledMessageCompanion = false;

        ProgressSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        public final void IsEnabledMessage(View view, float f) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(FlutterError(f));
                return;
            }
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.IsEnabledMessageCompanion = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(FlutterError(f)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    static class Sort {
        private Sort() {
        }

        static void ColorUtils(int[] iArr, float[] fArr, int i) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i;
            iArr2[1] = 0;
            int i2 = 2;
            while (i2 > 0) {
                int i3 = i2 - 1;
                int i4 = iArr2[i3];
                int i5 = i2 - 2;
                int i6 = iArr2[i5];
                if (i4 < i6) {
                    int i7 = iArr[i6];
                    int i8 = i4;
                    int i9 = i8;
                    while (i8 < i6) {
                        if (iArr[i8] <= i7) {
                            FlutterError(iArr, fArr, i9, i8);
                            i9++;
                        }
                        i8++;
                    }
                    FlutterError(iArr, fArr, i9, i6);
                    iArr2[i5] = i9 - 1;
                    iArr2[i3] = i4;
                    iArr2[i2] = i6;
                    iArr2[i2 + 1] = i9 + 1;
                    i2 += 2;
                } else {
                    i2 = i5;
                }
            }
        }

        private static void FlutterError(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }
}
