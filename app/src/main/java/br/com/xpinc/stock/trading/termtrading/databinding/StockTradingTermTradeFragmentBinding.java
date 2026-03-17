package br.com.xpinc.stock.trading.termtrading.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.termtrading.R;
import br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.input.stepper.InputStepperView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StockTradingTermTradeFragmentBinding extends ViewDataBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    public final InputPriceView ColorUtils;
    public final InputStepperView ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final FeedbackLayoutView IsEnabledMessage;
    public final StockTradingTermTradeListLoadingStateBinding IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;

    protected StockTradingTermTradeFragmentBinding(Object obj, View view, InputPriceView inputPriceView, InputStepperView inputStepperView, FeedbackLayoutView feedbackLayoutView, StockTradingTermTradeListLoadingStateBinding stockTradingTermTradeListLoadingStateBinding, RecyclerView recyclerView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 1);
        this.ColorUtils = inputPriceView;
        this.ColorUtilsCompanion = inputStepperView;
        this.IsEnabledMessage = feedbackLayoutView;
        this.IsEnabledMessageCompanion = stockTradingTermTradeListLoadingStateBinding;
        this.FlutterError = recyclerView;
        this.ToggleMessageCompanion = somaTextView;
        this.WakelockPlusApi = somaTextView2;
    }

    public static StockTradingTermTradeFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessageCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static StockTradingTermTradeFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return (StockTradingTermTradeFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessageCompanion, viewGroup, false, obj);
    }
}
