package br.com.xpinc.stock.management.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class TableViewCornerLayoutBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            constraintLayout = this.IsEnabledMessageCompanion;
            int i4 = 60 / 0;
        } else {
            constraintLayout = this.IsEnabledMessageCompanion;
        }
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
