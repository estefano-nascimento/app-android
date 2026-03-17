package br.com.xpinc.stock.trading.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityStockTurboTradingTermsBinding extends ViewDataBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final XPButtonStock ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaToolbar FlutterError;
    public final View IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ActivityStockTurboTradingTermsBinding(Object obj, View view, XPButtonStock xPButtonStock, View view2, SomaToolbar somaToolbar, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.ColorUtils = xPButtonStock;
        this.IsEnabledMessage = view2;
        this.FlutterError = somaToolbar;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static ActivityStockTurboTradingTermsBinding ColorUtils(LayoutInflater layoutInflater) {
        ActivityStockTurboTradingTermsBinding activityStockTurboTradingTermsBindingIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            activityStockTurboTradingTermsBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
            int i3 = 52 / 0;
        } else {
            activityStockTurboTradingTermsBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        }
        int i4 = WakelockPlusApi + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 60 / 0;
        }
        return activityStockTurboTradingTermsBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static ActivityStockTurboTradingTermsBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockTurboTradingTermsBinding activityStockTurboTradingTermsBinding = (ActivityStockTurboTradingTermsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessageCompanion, null, false, obj);
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return activityStockTurboTradingTermsBinding;
        }
        throw null;
    }
}
