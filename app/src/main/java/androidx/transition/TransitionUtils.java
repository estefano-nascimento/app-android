package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
class TransitionUtils {
    private static final boolean FlutterError;
    private static final boolean IsEnabledMessage = true;
    private static final boolean IsEnabledMessageCompanion = true;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static android.view.View ColorUtils(android.view.ViewGroup r18, android.view.View r19, android.view.View r20) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.TransitionUtils.ColorUtils(android.view.ViewGroup, android.view.View, android.view.View):android.view.View");
    }

    static Animator ColorUtils(Animator animator, Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animator, animator2);
        return animatorSet;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class MatrixEvaluator implements TypeEvaluator<Matrix> {
        final float[] ColorUtils = new float[9];
        final float[] IsEnabledMessageCompanion = new float[9];
        final Matrix IsEnabledMessage = new Matrix();

        MatrixEvaluator() {
        }

        @Override // android.animation.TypeEvaluator
        public /* synthetic */ Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            matrix.getValues(this.ColorUtils);
            matrix2.getValues(this.IsEnabledMessageCompanion);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.IsEnabledMessageCompanion;
                float f2 = fArr[i];
                float f3 = this.ColorUtils[i];
                fArr[i] = f3 + ((f2 - f3) * f);
            }
            this.IsEnabledMessage.setValues(this.IsEnabledMessageCompanion);
            return this.IsEnabledMessage;
        }
    }

    private TransitionUtils() {
    }

    static {
        FlutterError = Build.VERSION.SDK_INT >= 28;
    }
}
