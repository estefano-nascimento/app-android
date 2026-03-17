package br.com.xpinc.stock.services.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class StockMarginLoanLandingPageActivityBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return linearLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
