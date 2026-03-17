package br.com.xpinc.stock.trading.custody.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.custody.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StockTradingCustodyItemBinding extends ViewDataBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final View IsEnabledMessageCompanion;

    protected StockTradingCustodyItemBinding(Object obj, View view, SomaTextView somaTextView, View view2, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = view2;
        this.FlutterError = somaTextView2;
    }

    public static StockTradingCustodyItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        DataBindingComponent defaultComponent;
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            defaultComponent = DataBindingUtil.getDefaultComponent();
            z = true;
        } else {
            defaultComponent = DataBindingUtil.getDefaultComponent();
            z = false;
        }
        StockTradingCustodyItemBinding stockTradingCustodyItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater, viewGroup, z, defaultComponent);
        int i3 = IsEnabledMessage + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingCustodyItemBindingIsEnabledMessage;
    }

    @Deprecated
    private static StockTradingCustodyItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTradingCustodyItemBinding stockTradingCustodyItemBinding = (StockTradingCustodyItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, false, obj);
        int i4 = ColorUtils + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingCustodyItemBinding;
    }
}
