package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceViewReceiptFooterWithActionBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtils + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutColorUtilsCompanion;
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 24 / 0;
        }
        return linearLayout;
    }
}
