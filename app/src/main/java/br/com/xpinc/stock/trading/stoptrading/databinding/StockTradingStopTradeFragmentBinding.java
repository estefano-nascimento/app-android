package br.com.xpinc.stock.trading.stoptrading.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.stoptrading.R;
import br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.input.stepper.InputStepperView;
import com.xpinc.soma.buttons.SomaIconButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StockTradingStopTradeFragmentBinding extends ViewDataBinding {
    private static int ICustomTabsCallbackDefault = 0;
    private static int _BOUNDARY = 1;
    public final SomaTextView ArtificialStackFrames;
    public final SomaTextView ColorUtils;
    public final SomaEditText ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaIconButton IsEnabledMessage;
    public final SomaIconButton IsEnabledMessageCompanion;
    public final InputPriceView Messages_gKt;
    public final InputPriceView ToggleMessage;
    public final InputPriceView ToggleMessageCompanion;
    public final SomaInputLayout WakelockPlusApi;
    public final View WakelockPlusApiCodec;
    public final InputPriceView WakelockPlusApiCompanion;
    public final InputStepperView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final InputBottomSheetOptionsView WakelockPlusApiCompanioncodec2;
    public final SomaSwitch _CREATION;

    protected StockTradingStopTradeFragmentBinding(Object obj, View view, SomaEditText somaEditText, SomaTextView somaTextView, SomaTextView somaTextView2, SomaIconButton somaIconButton, SomaIconButton somaIconButton2, SomaInputLayout somaInputLayout, InputPriceView inputPriceView, InputPriceView inputPriceView2, InputPriceView inputPriceView3, InputPriceView inputPriceView4, InputStepperView inputStepperView, InputBottomSheetOptionsView inputBottomSheetOptionsView, SomaTextView somaTextView3, SomaTextView somaTextView4, View view2, SomaSwitch somaSwitch) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaEditText;
        this.ColorUtils = somaTextView;
        this.FlutterError = somaTextView2;
        this.IsEnabledMessageCompanion = somaIconButton;
        this.IsEnabledMessage = somaIconButton2;
        this.WakelockPlusApi = somaInputLayout;
        this.ToggleMessageCompanion = inputPriceView;
        this.Messages_gKt = inputPriceView2;
        this.ToggleMessage = inputPriceView3;
        this.WakelockPlusApiCompanion = inputPriceView4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = inputStepperView;
        this.WakelockPlusApiCompanioncodec2 = inputBottomSheetOptionsView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaTextView3;
        this.ArtificialStackFrames = somaTextView4;
        this.WakelockPlusApiCodec = view2;
        this._CREATION = somaSwitch;
    }

    public static StockTradingStopTradeFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 1;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = ICustomTabsCallbackDefault + 63;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeFragmentBindingColorUtilsCompanion;
    }

    @Deprecated
    private static StockTradingStopTradeFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i;
        boolean z2;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 121;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ColorUtilsCompanion;
            z2 = true;
        } else {
            i = R.layout.ColorUtilsCompanion;
            z2 = false;
        }
        StockTradingStopTradeFragmentBinding stockTradingStopTradeFragmentBinding = (StockTradingStopTradeFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, i, viewGroup, z2, obj);
        int i4 = _BOUNDARY + 85;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingStopTradeFragmentBinding;
    }
}
