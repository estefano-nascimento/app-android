package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class ViewUtilsApi21 extends ViewUtilsApi19 {
    private static boolean ColorUtilsCompanion = true;
    private static boolean FlutterError = true;
    private static boolean IsEnabledMessageCompanion = true;

    ViewUtilsApi21() {
    }

    @Override // androidx.transition.ViewUtilsBase
    public void FlutterError(View view, Matrix matrix) {
        if (ColorUtilsCompanion) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                ColorUtilsCompanion = false;
            }
        }
    }

    @Override // androidx.transition.ViewUtilsBase
    public void ColorUtilsCompanion(View view, Matrix matrix) {
        if (IsEnabledMessageCompanion) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                IsEnabledMessageCompanion = false;
            }
        }
    }

    @Override // androidx.transition.ViewUtilsBase
    public void IsEnabledMessage(View view, Matrix matrix) {
        if (FlutterError) {
            try {
                view.setAnimationMatrix(matrix);
            } catch (NoSuchMethodError unused) {
                FlutterError = false;
            }
        }
    }
}
