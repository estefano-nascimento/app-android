package androidx.transition;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class ViewUtilsApi19 extends ViewUtilsBase {
    private static boolean ColorUtilsCompanion = true;

    @Override // androidx.transition.ViewUtilsBase
    public void ColorUtils(View view) {
    }

    @Override // androidx.transition.ViewUtilsBase
    public void IsEnabledMessageCompanion(View view) {
    }

    ViewUtilsApi19() {
    }

    @Override // androidx.transition.ViewUtilsBase
    public void IsEnabledMessage(View view, float f) {
        if (ColorUtilsCompanion) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                ColorUtilsCompanion = false;
            }
        }
        view.setAlpha(f);
    }

    @Override // androidx.transition.ViewUtilsBase
    public float FlutterError(View view) {
        if (ColorUtilsCompanion) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                ColorUtilsCompanion = false;
            }
        }
        return view.getAlpha();
    }
}
