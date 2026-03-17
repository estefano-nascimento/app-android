package br.com.xp.productoperations.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.OrderHeader;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerViewModel;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentInvestmentFlowValuePickerBinding extends ViewDataBinding {
    public final SomaButton ArtificialStackFrames;
    public final SomaDialog ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final XPValueSelectorView IsEnabledMessageCompanion;

    @Bindable
    protected ValuePickerViewModel Messages_gKt;
    public final LinearLayout ToggleMessage;
    public final PortfolioRiskBottomSheetView ToggleMessageCompanion;
    public final OrderHeader WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;

    public abstract void IsEnabledMessage(ValuePickerViewModel valuePickerViewModel);

    protected FragmentInvestmentFlowValuePickerBinding(Object obj, View view, XPValueSelectorView xPValueSelectorView, FrameLayout frameLayout, LinearLayout linearLayout, SomaDialog somaDialog, LinearLayout linearLayout2, LinearLayout linearLayout3, OrderHeader orderHeader, PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, TextView textView, SomaButton somaButton) {
        super(obj, view, 1);
        this.IsEnabledMessageCompanion = xPValueSelectorView;
        this.IsEnabledMessage = frameLayout;
        this.FlutterError = linearLayout;
        this.ColorUtils = somaDialog;
        this.ColorUtilsCompanion = linearLayout2;
        this.ToggleMessage = linearLayout3;
        this.WakelockPlusApi = orderHeader;
        this.ToggleMessageCompanion = portfolioRiskBottomSheetView;
        this.WakelockPlusApiCompanion = textView;
        this.ArtificialStackFrames = somaButton;
    }
}
