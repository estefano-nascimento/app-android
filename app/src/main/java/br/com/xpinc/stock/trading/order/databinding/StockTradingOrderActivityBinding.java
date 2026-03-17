package br.com.xpinc.stock.trading.order.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.trading.order.R;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderActivityBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final SomaToolbar IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private StockTradingOrderActivityBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, SomaToolbar somaToolbar) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = frameLayout;
        this.IsEnabledMessage = somaToolbar;
    }

    public static StockTradingOrderActivityBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(layoutInflater);
            throw null;
        }
        StockTradingOrderActivityBinding stockTradingOrderActivityBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = FlutterError + 113;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 9 / 0;
        }
        return stockTradingOrderActivityBindingColorUtils;
    }

    private static StockTradingOrderActivityBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        StockTradingOrderActivityBinding stockTradingOrderActivityBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
        int i4 = FlutterError + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingOrderActivityBindingColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static StockTradingOrderActivityBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtilsCompanion;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i4);
        if (frameLayout != null) {
            int i5 = FlutterError + 65;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.ITrustedWebActivityServiceDefault;
            SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i4);
            if (somaToolbar != null) {
                StockTradingOrderActivityBinding stockTradingOrderActivityBinding = new StockTradingOrderActivityBinding((ConstraintLayout) view, frameLayout, somaToolbar);
                int i7 = FlutterError + 107;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return stockTradingOrderActivityBinding;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
