package androidx.transition;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class ViewUtilsApi23 extends ViewUtilsApi22 {
    private static boolean ColorUtils = true;

    ViewUtilsApi23() {
    }

    @Override // androidx.transition.ViewUtilsBase
    public void IsEnabledMessageCompanion(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.IsEnabledMessageCompanion(view, i);
        } else if (ColorUtils) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                ColorUtils = false;
            }
        }
    }
}
