package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ButtonUnderXpBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ConstraintLayout ColorUtils() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.FlutterError;
            int i4 = 98 / 0;
        } else {
            constraintLayout = this.FlutterError;
        }
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
