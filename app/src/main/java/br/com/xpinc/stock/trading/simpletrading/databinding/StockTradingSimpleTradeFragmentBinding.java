package br.com.xpinc.stock.trading.simpletrading.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.simpletrading.R;
import br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.input.stepper.InputStepperView;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StockTradingSimpleTradeFragmentBinding extends ViewDataBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final SomaEditText ColorUtils;
    public final InputPriceView ColorUtilsCompanion;
    public final SomaInputLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final InputBottomSheetOptionsView Messages_gKt;
    public final View ToggleMessage;
    public final InputStepperView WakelockPlusApiCompanion;

    protected StockTradingSimpleTradeFragmentBinding(Object obj, View view, SomaEditText somaEditText, SomaTextView somaTextView, SomaTextView somaTextView2, SomaInputLayout somaInputLayout, InputPriceView inputPriceView, InputStepperView inputStepperView, InputBottomSheetOptionsView inputBottomSheetOptionsView, View view2) {
        super(obj, view, 0);
        this.ColorUtils = somaEditText;
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
        this.FlutterError = somaInputLayout;
        this.ColorUtilsCompanion = inputPriceView;
        this.WakelockPlusApiCompanion = inputStepperView;
        this.Messages_gKt = inputBottomSheetOptionsView;
        this.ToggleMessage = view2;
    }

    public static StockTradingSimpleTradeFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i2 % 128;
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, i2 % 2 != 0, DataBindingUtil.getDefaultComponent());
        int i3 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingSimpleTradeFragmentBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static StockTradingSimpleTradeFragmentBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeFragmentBinding stockTradingSimpleTradeFragmentBinding = (StockTradingSimpleTradeFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessageCompanion, viewGroup, false, obj);
        int i4 = WakelockPlusApi + 69;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSimpleTradeFragmentBinding;
    }
}
