package br.com.xpinc.trading.orderdetail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.input.stepper.InputStepperView;
import br.com.xpinc.stock.widget.statuschip.StatusChipView;
import br.com.xpinc.trading.orderdetail.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderEditFragmentBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final InputPriceView ColorUtils;
    public final View ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final InputStepperView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaLoadingButton ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final StatusChipView WakelockPlusApiCompanion;
    private final NestedScrollView WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        NestedScrollView nestedScrollViewColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return nestedScrollViewColorUtils;
    }

    private StockTradingOrderEditFragmentBinding(NestedScrollView nestedScrollView, View view, SomaTextView somaTextView, SomaTextView somaTextView2, InputPriceView inputPriceView, InputStepperView inputStepperView, SomaLoadingButton somaLoadingButton, SomaTextView somaTextView3, SomaTextView somaTextView4, StatusChipView statusChipView, SomaTextView somaTextView5) {
        this.WakelockPlusApiCompanioncodec2 = nestedScrollView;
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = somaTextView2;
        this.ColorUtils = inputPriceView;
        this.IsEnabledMessage = inputStepperView;
        this.ToggleMessageCompanion = somaLoadingButton;
        this.Messages_gKt = somaTextView3;
        this.ToggleMessage = somaTextView4;
        this.WakelockPlusApiCompanion = statusChipView;
        this.WakelockPlusApi = somaTextView5;
    }

    public static StockTradingOrderEditFragmentBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderEditFragmentBinding stockTradingOrderEditFragmentBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false));
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return stockTradingOrderEditFragmentBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[PHI: r2
      0x00a5: PHI (r2v8 br.com.xpinc.stock.widget.statuschip.StatusChipView) = (r2v7 br.com.xpinc.stock.widget.statuschip.StatusChipView), (r2v13 br.com.xpinc.stock.widget.statuschip.StatusChipView) binds: [B:28:0x00a3, B:25:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderEditFragmentBinding ColorUtils(android.view.View r14) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderEditFragmentBinding.ColorUtils(android.view.View):br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderEditFragmentBinding");
    }

    public final NestedScrollView ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApiCompanioncodec2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
