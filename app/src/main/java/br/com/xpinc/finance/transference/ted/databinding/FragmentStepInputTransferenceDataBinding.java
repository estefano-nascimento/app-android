package br.com.xpinc.finance.transference.ted.databinding;

import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.textfield.SomaAutoCompleteTextView;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputDropdown;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaSwitch;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStepInputTransferenceDataBinding extends ViewDataBinding {
    public final SomaInputLayout ArtificialStackFrames;
    public final SomaButton ColorUtils;
    public final SomaEditText ColorUtilsCompanion;
    public final SomaAutoCompleteTextView FlutterError;
    public final SomaEditText IsEnabledMessage;
    public final SomaInputDropdown IsEnabledMessageCompanion;

    @Bindable
    protected StepInputTransferenceDataStepViewModel Messages_gKt;
    public final SomaSwitch ToggleMessage;
    public final SomaXpErrorView ToggleMessageCompanion;
    public final SomaEditText WakelockPlusApi;
    public final ViewFlipper WakelockPlusApiCodec;
    public final SomaEditText WakelockPlusApiCompanion;
    public final SomaInputLayout WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaInputLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaInputLayout WakelockPlusApiCompanioncodec2;

    public abstract void IsEnabledMessageCompanion(StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel);

    protected FragmentStepInputTransferenceDataBinding(Object obj, View view, SomaButton somaButton, SomaInputDropdown somaInputDropdown, SomaAutoCompleteTextView somaAutoCompleteTextView, SomaEditText somaEditText, SomaEditText somaEditText2, SomaEditText somaEditText3, SomaEditText somaEditText4, SomaXpErrorView somaXpErrorView, SomaSwitch somaSwitch, SomaInputLayout somaInputLayout, SomaInputLayout somaInputLayout2, SomaInputLayout somaInputLayout3, SomaInputLayout somaInputLayout4, ViewFlipper viewFlipper) {
        super(obj, view, 3);
        this.ColorUtils = somaButton;
        this.IsEnabledMessageCompanion = somaInputDropdown;
        this.FlutterError = somaAutoCompleteTextView;
        this.IsEnabledMessage = somaEditText;
        this.ColorUtilsCompanion = somaEditText2;
        this.WakelockPlusApiCompanion = somaEditText3;
        this.WakelockPlusApi = somaEditText4;
        this.ToggleMessageCompanion = somaXpErrorView;
        this.ToggleMessage = somaSwitch;
        this.ArtificialStackFrames = somaInputLayout;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaInputLayout2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaInputLayout3;
        this.WakelockPlusApiCompanioncodec2 = somaInputLayout4;
        this.WakelockPlusApiCodec = viewFlipper;
    }
}
