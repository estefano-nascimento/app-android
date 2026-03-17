package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TimeCycleSplineSet {
    private static float ToggleMessageCompanion = 6.2831855f;
    protected CurveFit ColorUtilsCompanion;
    long FlutterError;
    String ToggleMessage;
    private int WakelockPlusApi;
    protected int WakelockPlusApiCompanion = 0;
    protected int[] ColorUtils = new int[10];
    protected float[][] Messages_gKt = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
    private float[] WakelockPlusApiCompanionExternalSyntheticLambda1 = new float[3];
    protected boolean IsEnabledMessageCompanion = false;
    float IsEnabledMessage = Float.NaN;

    public abstract boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache);

    public String toString() {
        String string = this.ToggleMessage;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.WakelockPlusApi; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append("[");
            sb.append(this.ColorUtils[i]);
            sb.append(" , ");
            sb.append(decimalFormat.format(this.Messages_gKt[i]));
            sb.append("] ");
            string = sb.toString();
        }
        return string;
    }

    public final float IsEnabledMessageCompanion(float f, long j, View view, KeyCache keyCache) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(f, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        float[] fArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        boolean z = true;
        float f2 = fArr[1];
        if (f2 == 0.0f) {
            this.IsEnabledMessageCompanion = false;
            return fArr[2];
        }
        if (Float.isNaN(this.IsEnabledMessage)) {
            float fFlutterError = keyCache.FlutterError(view, this.ToggleMessage);
            this.IsEnabledMessage = fFlutterError;
            if (Float.isNaN(fFlutterError)) {
                this.IsEnabledMessage = 0.0f;
            }
        }
        float f3 = (float) ((((double) this.IsEnabledMessage) + (((j - this.FlutterError) * 1.0E-9d) * ((double) f2))) % 1.0d);
        this.IsEnabledMessage = f3;
        String str = this.ToggleMessage;
        if (!keyCache.ColorUtils.containsKey(view)) {
            HashMap<String, float[]> map = new HashMap<>();
            map.put(str, new float[]{f3});
            keyCache.ColorUtils.put(view, map);
        } else {
            HashMap<String, float[]> map2 = keyCache.ColorUtils.get(view);
            if (!map2.containsKey(str)) {
                map2.put(str, new float[]{f3});
                keyCache.ColorUtils.put(view, map2);
            } else {
                float[] fArrCopyOf = map2.get(str);
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f3;
                map2.put(str, fArrCopyOf);
            }
        }
        this.FlutterError = j;
        float f4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1[0];
        float fColorUtils = ColorUtils(this.IsEnabledMessage);
        float f5 = this.WakelockPlusApiCompanionExternalSyntheticLambda1[2];
        if (f4 == 0.0f && f2 == 0.0f) {
            z = false;
        }
        this.IsEnabledMessageCompanion = z;
        return (fColorUtils * f4) + f5;
    }

    protected final float ColorUtils(float f) {
        float fAbs;
        switch (this.WakelockPlusApiCompanion) {
            case 1:
                return Math.signum(f * ToggleMessageCompanion);
            case 2:
                fAbs = Math.abs(f);
                break;
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f * ToggleMessageCompanion);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f * ToggleMessageCompanion);
        }
        return 1.0f - fAbs;
    }

    static TimeCycleSplineSet IsEnabledMessage(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static androidx.constraintlayout.motion.widget.TimeCycleSplineSet ColorUtilsCompanion(java.lang.String r1, long r2) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.TimeCycleSplineSet.ColorUtilsCompanion(java.lang.String, long):androidx.constraintlayout.motion.widget.TimeCycleSplineSet");
    }

    public void IsEnabledMessageCompanion(int i, float f, float f2, int i2, float f3) {
        int[] iArr = this.ColorUtils;
        int i3 = this.WakelockPlusApi;
        iArr[i3] = i;
        float[] fArr = this.Messages_gKt[i3];
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        this.WakelockPlusApiCompanion = Math.max(this.WakelockPlusApiCompanion, i2);
        this.WakelockPlusApi++;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ColorUtils(int r12) {
        /*
            r11 = this;
            int r0 = r11.WakelockPlusApi
            if (r0 != 0) goto L5
            return
        L5:
            int[] r1 = r11.ColorUtils
            float[][] r2 = r11.Messages_gKt
            r3 = 1
            int r0 = r0 - r3
            androidx.constraintlayout.motion.widget.TimeCycleSplineSet.Sort.ColorUtils(r1, r2, r0)
            r0 = 0
            r2 = r0
            r1 = r3
        L11:
            int[] r4 = r11.ColorUtils
            int r5 = r4.length
            if (r1 >= r5) goto L23
            r5 = r4[r1]
            int r6 = r1 + (-1)
            r4 = r4[r6]
            if (r5 == r4) goto L20
            int r2 = r2 + 1
        L20:
            int r1 = r1 + 1
            goto L11
        L23:
            if (r2 != 0) goto L26
            r2 = r3
        L26:
            double[] r1 = new double[r2]
            r4 = 3
            int[] r2 = new int[]{r2, r4}
            java.lang.Class r4 = java.lang.Double.TYPE
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r4, r2)
            double[][] r2 = (double[][]) r2
            r4 = r0
            r5 = r4
        L37:
            int r6 = r11.WakelockPlusApi
            if (r4 >= r6) goto L6f
            if (r4 <= 0) goto L47
            int[] r6 = r11.ColorUtils
            r7 = r6[r4]
            int r8 = r4 + (-1)
            r6 = r6[r8]
            if (r7 == r6) goto L6c
        L47:
            int[] r6 = r11.ColorUtils
            r6 = r6[r4]
            double r6 = (double) r6
            r8 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r6 = r6 * r8
            r1[r5] = r6
            r6 = r2[r5]
            float[][] r7 = r11.Messages_gKt
            r7 = r7[r4]
            r8 = r7[r0]
            double r8 = (double) r8
            r6[r0] = r8
            r8 = r7[r3]
            double r8 = (double) r8
            r6[r3] = r8
            r8 = 2
            r7 = r7[r8]
            double r9 = (double) r7
            r6[r8] = r9
            int r5 = r5 + 1
        L6c:
            int r4 = r4 + 1
            goto L37
        L6f:
            androidx.constraintlayout.motion.utils.CurveFit r12 = androidx.constraintlayout.motion.utils.CurveFit.ColorUtilsCompanion(r12, r1, r2)
            r11.ColorUtilsCompanion = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.TimeCycleSplineSet.ColorUtils(int):void");
    }

    static class ElevationSet extends TimeCycleSplineSet {
        ElevationSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setElevation(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class AlphaSet extends TimeCycleSplineSet {
        AlphaSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setAlpha(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class RotationSet extends TimeCycleSplineSet {
        RotationSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setRotation(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class RotationXset extends TimeCycleSplineSet {
        RotationXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setRotationX(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class RotationYset extends TimeCycleSplineSet {
        RotationYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setRotationY(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class PathRotate extends TimeCycleSplineSet {
        PathRotate() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            return this.IsEnabledMessageCompanion;
        }

        public final boolean IsEnabledMessage(View view, KeyCache keyCache, float f, long j, double d, double d2) {
            view.setRotation(IsEnabledMessageCompanion(f, j, view, keyCache) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class ScaleXset extends TimeCycleSplineSet {
        ScaleXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setScaleX(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class ScaleYset extends TimeCycleSplineSet {
        ScaleYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setScaleY(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class TranslationXset extends TimeCycleSplineSet {
        TranslationXset() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationX(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class TranslationYset extends TimeCycleSplineSet {
        TranslationYset() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationY(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class TranslationZset extends TimeCycleSplineSet {
        TranslationZset() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationZ(IsEnabledMessageCompanion(f, j, view, keyCache));
            return this.IsEnabledMessageCompanion;
        }
    }

    static class CustomSet extends TimeCycleSplineSet {
        float[] ArtificialStackFrames;
        float[] ToggleMessageCompanion;
        String WakelockPlusApi;
        SparseArray<ConstraintAttribute> WakelockPlusApiCodec;
        SparseArray<float[]> WakelockPlusApiCompanionExternalSyntheticLambda0 = new SparseArray<>();

        public CustomSet(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.WakelockPlusApi = str.split(",")[1];
            this.WakelockPlusApiCodec = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final void ColorUtils(int i) {
            int size = this.WakelockPlusApiCodec.size();
            int i2 = ConstraintAttribute.AnonymousClass1.FlutterError[this.WakelockPlusApiCodec.valueAt(0).FlutterError.ordinal()];
            int i3 = (i2 == 1 || i2 == 2) ? 4 : 1;
            double[] dArr = new double[size];
            int i4 = i3 + 2;
            this.ArtificialStackFrames = new float[i4];
            this.ToggleMessageCompanion = new float[i3];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i4);
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt = this.WakelockPlusApiCodec.keyAt(i5);
                ConstraintAttribute constraintAttributeValueAt = this.WakelockPlusApiCodec.valueAt(i5);
                float[] fArrValueAt = this.WakelockPlusApiCompanionExternalSyntheticLambda0.valueAt(i5);
                dArr[i5] = ((double) iKeyAt) * 0.01d;
                constraintAttributeValueAt.IsEnabledMessageCompanion(this.ArtificialStackFrames);
                int i6 = 0;
                while (true) {
                    if (i6 < this.ArtificialStackFrames.length) {
                        dArr2[i5][i6] = r8[i6];
                        i6++;
                    }
                }
                double[] dArr3 = dArr2[i5];
                dArr3[i3] = fArrValueAt[0];
                dArr3[i3 + 1] = fArrValueAt[1];
            }
            this.ColorUtilsCompanion = CurveFit.ColorUtilsCompanion(i, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final void IsEnabledMessageCompanion(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public final void IsEnabledMessage(int i, ConstraintAttribute constraintAttribute, float f, int i2, float f2) {
            this.WakelockPlusApiCodec.append(i, constraintAttribute);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.append(i, new float[]{f, f2});
            this.WakelockPlusApiCompanion = Math.max(this.WakelockPlusApiCompanion, i2);
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(f, this.ArtificialStackFrames);
            float[] fArr = this.ArtificialStackFrames;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = this.FlutterError;
            if (Float.isNaN(this.IsEnabledMessage)) {
                this.IsEnabledMessage = keyCache.FlutterError(view, this.WakelockPlusApi);
                if (Float.isNaN(this.IsEnabledMessage)) {
                    this.IsEnabledMessage = 0.0f;
                }
            }
            this.IsEnabledMessage = (float) ((((double) this.IsEnabledMessage) + (((j - j2) * 1.0E-9d) * ((double) f2))) % 1.0d);
            this.FlutterError = j;
            float fColorUtils = ColorUtils(this.IsEnabledMessage);
            this.IsEnabledMessageCompanion = false;
            for (int i = 0; i < this.ToggleMessageCompanion.length; i++) {
                this.IsEnabledMessageCompanion |= ((double) this.ArtificialStackFrames[i]) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                this.ToggleMessageCompanion[i] = (this.ArtificialStackFrames[i] * fColorUtils) + f3;
            }
            this.WakelockPlusApiCodec.valueAt(0).IsEnabledMessage(view, this.ToggleMessageCompanion);
            if (f2 != 0.0f) {
                this.IsEnabledMessageCompanion = true;
            }
            return this.IsEnabledMessageCompanion;
        }
    }

    static class ProgressSet extends TimeCycleSplineSet {
        boolean ToggleMessageCompanion = false;

        ProgressSet() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        public final boolean IsEnabledMessage(View view, float f, long j, KeyCache keyCache) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(IsEnabledMessageCompanion(f, j, view, keyCache));
            } else {
                if (this.ToggleMessageCompanion) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.ToggleMessageCompanion = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(IsEnabledMessageCompanion(f, j, view, keyCache)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            return this.IsEnabledMessageCompanion;
        }
    }

    static class Sort {
        private Sort() {
        }

        static void ColorUtils(int[] iArr, float[][] fArr, int i) {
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
                        int i10 = iArr[i8];
                        if (i10 <= i7) {
                            int i11 = iArr[i9];
                            iArr[i9] = i10;
                            iArr[i8] = i11;
                            float[] fArr2 = fArr[i9];
                            fArr[i9] = fArr[i8];
                            fArr[i8] = fArr2;
                            i9++;
                        }
                        i8++;
                    }
                    int i12 = iArr[i9];
                    iArr[i9] = iArr[i6];
                    iArr[i6] = i12;
                    float[] fArr3 = fArr[i9];
                    fArr[i9] = fArr[i6];
                    fArr[i6] = fArr3;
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
    }
}
