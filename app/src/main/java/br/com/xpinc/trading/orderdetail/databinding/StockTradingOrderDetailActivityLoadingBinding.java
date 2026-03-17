package br.com.xpinc.trading.orderdetail.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class StockTradingOrderDetailActivityLoadingBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ShimmerFrameLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private ShimmerFrameLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }
}
