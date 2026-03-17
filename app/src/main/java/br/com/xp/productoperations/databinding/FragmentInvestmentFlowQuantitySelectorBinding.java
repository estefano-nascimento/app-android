package br.com.xp.productoperations.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.OrderHeader;
import br.com.xp.components.XPAmountView;
import br.com.xp.components.XPNotify;
import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorViewModel;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentInvestmentFlowQuantitySelectorBinding extends ViewDataBinding {

    @Bindable
    protected QuantitySelectorViewModel ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final OrderHeader FlutterError;
    public final PortfolioRiskBottomSheetView IsEnabledMessage;
    public final XPNotify IsEnabledMessageCompanion;
    public final XPAmountView Messages_gKt;
    public final SomaButton ToggleMessage;

    public abstract void ColorUtilsCompanion(QuantitySelectorViewModel quantitySelectorViewModel);

    protected FragmentInvestmentFlowQuantitySelectorBinding(Object obj, View view, LinearLayout linearLayout, XPNotify xPNotify, OrderHeader orderHeader, PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, XPAmountView xPAmountView, SomaButton somaButton) {
        super(obj, view, 1);
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessageCompanion = xPNotify;
        this.FlutterError = orderHeader;
        this.IsEnabledMessage = portfolioRiskBottomSheetView;
        this.Messages_gKt = xPAmountView;
        this.ToggleMessage = somaButton;
    }
}
