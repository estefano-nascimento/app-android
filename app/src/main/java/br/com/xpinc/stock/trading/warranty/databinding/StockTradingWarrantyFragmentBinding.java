package br.com.xpinc.stock.trading.warranty.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.warranty.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StockTradingWarrantyFragmentBinding extends ViewDataBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final SomaTextView ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final ShimmerFrameLayout FlutterError;
    public final LinearLayoutCompat IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final View Messages_gKt;

    protected StockTradingWarrantyFragmentBinding(Object obj, View view, SomaTextView somaTextView, ShimmerFrameLayout shimmerFrameLayout, SomaTextView somaTextView2, ShimmerFrameLayout shimmerFrameLayout2, LinearLayoutCompat linearLayoutCompat, View view2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = shimmerFrameLayout;
        this.ColorUtils = somaTextView2;
        this.ColorUtilsCompanion = shimmerFrameLayout2;
        this.IsEnabledMessage = linearLayoutCompat;
        this.Messages_gKt = view2;
    }

    public static StockTradingWarrantyFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBindingFlutterError = FlutterError(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApi + 9;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return stockTradingWarrantyFragmentBindingFlutterError;
    }

    @Deprecated
    private static StockTradingWarrantyFragmentBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyFragmentBinding stockTradingWarrantyFragmentBinding = (StockTradingWarrantyFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtilsCompanion, viewGroup, false, obj);
        int i4 = WakelockPlusApi + 63;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 42 / 0;
        }
        return stockTradingWarrantyFragmentBinding;
    }
}
