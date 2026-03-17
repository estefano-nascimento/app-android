package br.com.xpinc.stock.trading.termtrading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LifecycleOwner;
import br.com.xpinc.stock.trading.termtrading.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingTermTradeListLoadingStateBindingImpl extends StockTradingTermTradeListLoadingStateBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long FlutterError;
    private final LinearLayoutCompat IsEnabledMessageCompanion;
    private final StockTradingTermTradeListLoadingItemBinding Messages_gKt;
    private final StockTradingTermTradeListLoadingItemBinding ToggleMessage;
    private final StockTradingTermTradeListLoadingItemBinding WakelockPlusApi;
    private final StockTradingTermTradeListLoadingItemBinding WakelockPlusApiCompanion;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(6);
        ColorUtilsCompanion = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"stock_trading_term_trade_list_loading_item", "stock_trading_term_trade_list_loading_item", "stock_trading_term_trade_list_loading_item", "stock_trading_term_trade_list_loading_item"}, new int[]{2, 3, 4, 5}, new int[]{R.layout.FlutterError, R.layout.FlutterError, R.layout.FlutterError, R.layout.FlutterError});
        ColorUtils = null;
        int i = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public StockTradingTermTradeListLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ColorUtilsCompanion, ColorUtils));
    }

    private StockTradingTermTradeListLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ShimmerFrameLayout) objArr[0]);
        this.FlutterError = -1L;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[1];
        this.IsEnabledMessageCompanion = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        StockTradingTermTradeListLoadingItemBinding stockTradingTermTradeListLoadingItemBinding = (StockTradingTermTradeListLoadingItemBinding) objArr[2];
        this.Messages_gKt = stockTradingTermTradeListLoadingItemBinding;
        setContainedBinding(stockTradingTermTradeListLoadingItemBinding);
        StockTradingTermTradeListLoadingItemBinding stockTradingTermTradeListLoadingItemBinding2 = (StockTradingTermTradeListLoadingItemBinding) objArr[3];
        this.ToggleMessage = stockTradingTermTradeListLoadingItemBinding2;
        setContainedBinding(stockTradingTermTradeListLoadingItemBinding2);
        StockTradingTermTradeListLoadingItemBinding stockTradingTermTradeListLoadingItemBinding3 = (StockTradingTermTradeListLoadingItemBinding) objArr[4];
        this.WakelockPlusApiCompanion = stockTradingTermTradeListLoadingItemBinding3;
        setContainedBinding(stockTradingTermTradeListLoadingItemBinding3);
        StockTradingTermTradeListLoadingItemBinding stockTradingTermTradeListLoadingItemBinding4 = (StockTradingTermTradeListLoadingItemBinding) objArr[5];
        this.WakelockPlusApi = stockTradingTermTradeListLoadingItemBinding4;
        setContainedBinding(stockTradingTermTradeListLoadingItemBinding4);
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.FlutterError = 1L;
        }
        this.Messages_gKt.invalidateAll();
        this.ToggleMessage.invalidateAll();
        this.WakelockPlusApiCompanion.invalidateAll();
        this.WakelockPlusApi.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.FlutterError != 0) {
                return true;
            }
            return this.Messages_gKt.hasPendingBindings() || this.ToggleMessage.hasPendingBindings() || this.WakelockPlusApiCompanion.hasPendingBindings() || this.WakelockPlusApi.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.setLifecycleOwner(lifecycleOwner);
        this.Messages_gKt.setLifecycleOwner(lifecycleOwner);
        this.ToggleMessage.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApiCompanion.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApi.setLifecycleOwner(lifecycleOwner);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.FlutterError = 0L;
        }
        executeBindingsOn(this.Messages_gKt);
        executeBindingsOn(this.ToggleMessage);
        executeBindingsOn(this.WakelockPlusApiCompanion);
        executeBindingsOn(this.WakelockPlusApi);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 101;
        int i4 = i3 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 113;
        WakelockPlusApiCompanioncodec2 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2;
        int i5 = i4 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
