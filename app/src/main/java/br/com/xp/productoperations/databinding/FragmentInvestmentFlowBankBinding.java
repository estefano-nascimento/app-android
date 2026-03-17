package br.com.xp.productoperations.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.OrderHeader;
import br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentInvestmentFlowBankBinding extends ViewDataBinding {
    public final OrderHeader ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;

    @Bindable
    protected BankSelectorViewModel FlutterError;
    public final SomaDialog IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;
    public final SomaLoadingButton ToggleMessage;

    public abstract void ColorUtilsCompanion(BankSelectorViewModel bankSelectorViewModel);

    protected FragmentInvestmentFlowBankBinding(Object obj, View view, SomaDialog somaDialog, OrderHeader orderHeader, RecyclerView recyclerView, ConstraintLayout constraintLayout, SomaLoadingButton somaLoadingButton) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaDialog;
        this.ColorUtils = orderHeader;
        this.IsEnabledMessageCompanion = recyclerView;
        this.ColorUtilsCompanion = constraintLayout;
        this.ToggleMessage = somaLoadingButton;
    }
}
