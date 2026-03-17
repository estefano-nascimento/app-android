package br.com.xpinc.pix.pix_charge.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.inputtransaction.SomaInputTransaction;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentPixChargeAmountBinding extends ViewDataBinding {
    public final RelativeLayout ColorUtils;
    public final SomaEditText ColorUtilsCompanion;

    @Bindable
    protected PixChargeFlowViewModel FlutterError;
    public final Spinner IsEnabledMessage;

    @Bindable
    protected PixChargeAmountViewModel IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaInputTransaction ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaLoadingButton WakelockPlusApiCompanion;

    public abstract void FlutterError(PixChargeFlowViewModel pixChargeFlowViewModel);

    public abstract void IsEnabledMessageCompanion(PixChargeAmountViewModel pixChargeAmountViewModel);

    protected FragmentPixChargeAmountBinding(Object obj, View view, RelativeLayout relativeLayout, Spinner spinner, SomaEditText somaEditText, SomaLoadingButton somaLoadingButton, SomaInputTransaction somaInputTransaction, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 2);
        this.ColorUtils = relativeLayout;
        this.IsEnabledMessage = spinner;
        this.ColorUtilsCompanion = somaEditText;
        this.WakelockPlusApiCompanion = somaLoadingButton;
        this.ToggleMessageCompanion = somaInputTransaction;
        this.Messages_gKt = somaTextView;
        this.WakelockPlusApi = somaTextView2;
    }
}
