package br.com.xpinc.stock.services.databinding;

import android.view.View;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class StockMarginLoanContractsListFragmentBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final ViewFlipper FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ViewFlipper viewFlipperFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return viewFlipperFlutterError;
    }

    private ViewFlipper FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
