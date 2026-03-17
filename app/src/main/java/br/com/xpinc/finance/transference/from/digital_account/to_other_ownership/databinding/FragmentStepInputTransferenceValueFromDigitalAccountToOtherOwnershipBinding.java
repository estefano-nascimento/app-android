package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel;
import br.com.xpinc.financecomponenents.dateoption.DateOptionView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding extends ViewDataBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaInputLayout ColorUtils;
    public final DateOptionView ColorUtilsCompanion;
    public final SomaLoadingButton FlutterError;

    @Bindable
    protected StepInputTransferenceValueViewModel IsEnabledMessage;
    public final SomaXpErrorView IsEnabledMessageCompanion;
    public final SomaXpInfoSheetView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTransactions WakelockPlusApi;

    public abstract void ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel);

    protected FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding(Object obj, View view, DateOptionView dateOptionView, SomaInputLayout somaInputLayout, SomaXpErrorView somaXpErrorView, SomaLoadingButton somaLoadingButton, SomaTransactions somaTransactions, SomaTextView somaTextView, SomaXpInfoSheetView somaXpInfoSheetView) {
        super(obj, view, 2);
        this.ColorUtilsCompanion = dateOptionView;
        this.ColorUtils = somaInputLayout;
        this.IsEnabledMessageCompanion = somaXpErrorView;
        this.FlutterError = somaLoadingButton;
        this.WakelockPlusApi = somaTransactions;
        this.ToggleMessageCompanion = somaTextView;
        this.ToggleMessage = somaXpInfoSheetView;
    }

    public static FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError = FlutterError(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i4 = Messages_gKt + 97;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError;
    }

    @Deprecated
    private static FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding FlutterError(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding = (FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessageCompanion, null, false, obj);
        int i4 = WakelockPlusApiCompanion + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding;
    }
}
