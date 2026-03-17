package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class StockMarginLoanLandingPageFaqIncludeBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        View view = this.IsEnabledMessageCompanion;
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }
}
