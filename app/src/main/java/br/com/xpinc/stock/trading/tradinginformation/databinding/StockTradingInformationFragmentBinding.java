package br.com.xpinc.stock.trading.tradinginformation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.tradinginformation.R;
import br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StockTradingInformationFragmentBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final XpTwoLineItemView ColorUtils;
    public final View FlutterError;
    public final XpTwoLineItemView IsEnabledMessageCompanion;

    protected StockTradingInformationFragmentBinding(Object obj, View view, XpTwoLineItemView xpTwoLineItemView, XpTwoLineItemView xpTwoLineItemView2, View view2) {
        super(obj, view, 0);
        this.ColorUtils = xpTwoLineItemView;
        this.IsEnabledMessageCompanion = xpTwoLineItemView2;
        this.FlutterError = view2;
    }

    public static StockTradingInformationFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StockTradingInformationFragmentBinding stockTradingInformationFragmentBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingInformationFragmentBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static StockTradingInformationFragmentBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingInformationFragmentBinding stockTradingInformationFragmentBinding = (StockTradingInformationFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, false, obj);
        int i4 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTradingInformationFragmentBinding;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
