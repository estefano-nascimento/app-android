package br.com.xpinc.stock.trading.custody.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.custody.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StockTradingCustodyFragmentBinding extends ViewDataBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;

    protected StockTradingCustodyFragmentBinding(Object obj, View view, RecyclerView recyclerView) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = recyclerView;
    }

    public static StockTradingCustodyFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessage(layoutInflater, viewGroup, i3 == 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static StockTradingCustodyFragmentBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        return (StockTradingCustodyFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.FlutterError, viewGroup, i2 % 2 != 0, obj);
    }
}
