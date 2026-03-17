package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class StockMarginLoanDeactivateSidingActivityBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return constraintLayoutIsEnabledMessage;
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return constraintLayout;
    }
}
