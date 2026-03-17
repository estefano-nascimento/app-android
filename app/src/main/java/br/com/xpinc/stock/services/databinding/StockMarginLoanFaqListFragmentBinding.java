package br.com.xpinc.stock.services.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class StockMarginLoanFaqListFragmentBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        int i4 = i2 + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayout;
        }
        obj.hashCode();
        throw null;
    }
}
