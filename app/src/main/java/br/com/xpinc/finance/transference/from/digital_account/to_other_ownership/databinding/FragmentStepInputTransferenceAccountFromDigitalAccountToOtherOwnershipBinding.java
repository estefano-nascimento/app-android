package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding extends ViewDataBinding {
    public final SomaLoadingButton ColorUtils;

    @Bindable
    protected StepInputAccountViewModel ColorUtilsCompanion;
    public final SomaEditText FlutterError;
    public final SomaEditText IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaInputLayout Messages_gKt;
    public final SomaInputLayout WakelockPlusApi;

    public abstract void IsEnabledMessageCompanion(StepInputAccountViewModel stepInputAccountViewModel);

    protected FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, SomaEditText somaEditText, SomaEditText somaEditText2, SomaTextView somaTextView, SomaInputLayout somaInputLayout, SomaInputLayout somaInputLayout2) {
        super(obj, view, 2);
        this.ColorUtils = somaLoadingButton;
        this.IsEnabledMessage = somaEditText;
        this.FlutterError = somaEditText2;
        this.IsEnabledMessageCompanion = somaTextView;
        this.WakelockPlusApi = somaInputLayout;
        this.Messages_gKt = somaInputLayout2;
    }
}
