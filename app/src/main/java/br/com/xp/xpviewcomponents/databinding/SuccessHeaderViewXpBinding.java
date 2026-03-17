package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class SuccessHeaderViewXpBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 88 / 0;
        } else {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.ColorUtilsCompanion;
            int i4 = 81 / 0;
        } else {
            constraintLayout = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
