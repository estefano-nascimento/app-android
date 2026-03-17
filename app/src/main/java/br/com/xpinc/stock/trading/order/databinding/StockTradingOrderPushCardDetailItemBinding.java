package br.com.xpinc.stock.trading.order.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.trading.order.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderPushCardDetailItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final SomaTextView ColorUtils;
    private final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private StockTradingOrderPushCardDetailItemBinding(LinearLayout linearLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.FlutterError = linearLayout;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static StockTradingOrderPushCardDetailItemBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        return IsEnabledMessage(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.ToggleMessageCompanion : R.layout.ToggleMessageCompanion, viewGroup, false));
    }

    private static StockTradingOrderPushCardDetailItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id._CREATION;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            i4 = R.id.ITrustedWebActivityCallbackStub;
            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView2 != null) {
                StockTradingOrderPushCardDetailItemBinding stockTradingOrderPushCardDetailItemBinding = new StockTradingOrderPushCardDetailItemBinding((LinearLayout) view, somaTextView, somaTextView2);
                int i5 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return stockTradingOrderPushCardDetailItemBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = this.FlutterError;
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return linearLayout;
    }
}
