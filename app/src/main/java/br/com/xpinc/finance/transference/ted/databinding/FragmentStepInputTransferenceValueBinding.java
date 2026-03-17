package br.com.xpinc.finance.transference.ted.databinding;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel;
import br.com.xpinc.financecomponenents.dateoption.DateOptionView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStepInputTransferenceValueBinding extends ViewDataBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    public final SomaLoadingButton ColorUtils;
    public final DateOptionView ColorUtilsCompanion;
    public final SomaXpErrorView FlutterError;

    @Bindable
    protected StepInputTransferenceValueViewModel IsEnabledMessage;
    public final SomaInputLayout IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaXpInfoSheetView ToggleMessage;
    public final SomaXpInfoSheetView ToggleMessageCompanion;
    public final SomaCellItemView WakelockPlusApi;
    public final SomaTransactions WakelockPlusApiCompanion;

    public abstract void ColorUtilsCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel);

    protected FragmentStepInputTransferenceValueBinding(Object obj, View view, DateOptionView dateOptionView, SomaInputLayout somaInputLayout, SomaXpErrorView somaXpErrorView, SomaLoadingButton somaLoadingButton, SomaCellItemView somaCellItemView, SomaTransactions somaTransactions, SomaTextView somaTextView, SomaXpInfoSheetView somaXpInfoSheetView, SomaXpInfoSheetView somaXpInfoSheetView2) {
        super(obj, view, 2);
        this.ColorUtilsCompanion = dateOptionView;
        this.IsEnabledMessageCompanion = somaInputLayout;
        this.FlutterError = somaXpErrorView;
        this.ColorUtils = somaLoadingButton;
        this.WakelockPlusApi = somaCellItemView;
        this.WakelockPlusApiCompanion = somaTransactions;
        this.Messages_gKt = somaTextView;
        this.ToggleMessageCompanion = somaXpInfoSheetView;
        this.ToggleMessage = somaXpInfoSheetView2;
    }

    public static FragmentStepInputTransferenceValueBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(layoutInflater, DataBindingUtil.getDefaultComponent());
            throw null;
        }
        FragmentStepInputTransferenceValueBinding fragmentStepInputTransferenceValueBindingColorUtils = ColorUtils(layoutInflater, DataBindingUtil.getDefaultComponent());
        int i3 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return fragmentStepInputTransferenceValueBindingColorUtils;
    }

    @Deprecated
    private static FragmentStepInputTransferenceValueBinding ColorUtils(LayoutInflater layoutInflater, Object obj) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.IsEnabledMessage;
            z = true;
        } else {
            i = R.layout.IsEnabledMessage;
            z = false;
        }
        return (FragmentStepInputTransferenceValueBinding) ViewDataBinding.inflateInternal(layoutInflater, i, null, z, obj);
    }
}
