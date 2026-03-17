package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding;

import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding extends ViewDataBinding {
    public final HeaderSummaryInfo ColorUtils;
    public final SomaEditText ColorUtilsCompanion;
    public final View FlutterError;

    @Bindable
    protected StepTransferenceSummaryViewModel IsEnabledMessage;

    @Bindable
    protected ToOtherOwnershipTransferenceViewModel IsEnabledMessageCompanion;
    public final SomaXpInfoSheetView Messages_gKt;
    public final SomaXpInfoSheetView ToggleMessage;
    public final SomaLoadingButton ToggleMessageCompanion;
    public final SomaXpInfoSheetView WakelockPlusApi;
    public final SomaInputLayout WakelockPlusApiCompanion;
    public final ViewFlipper WakelockPlusApiCompanionExternalSyntheticLambda0;

    public abstract void ColorUtils(ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel);

    public abstract void ColorUtils(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel);

    protected FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBinding(Object obj, View view, HeaderSummaryInfo headerSummaryInfo, SomaEditText somaEditText, View view2, SomaLoadingButton somaLoadingButton, SomaXpInfoSheetView somaXpInfoSheetView, SomaXpInfoSheetView somaXpInfoSheetView2, SomaXpInfoSheetView somaXpInfoSheetView3, SomaInputLayout somaInputLayout, ViewFlipper viewFlipper) {
        super(obj, view, 3);
        this.ColorUtils = headerSummaryInfo;
        this.ColorUtilsCompanion = somaEditText;
        this.FlutterError = view2;
        this.ToggleMessageCompanion = somaLoadingButton;
        this.ToggleMessage = somaXpInfoSheetView;
        this.WakelockPlusApi = somaXpInfoSheetView2;
        this.Messages_gKt = somaXpInfoSheetView3;
        this.WakelockPlusApiCompanion = somaInputLayout;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = viewFlipper;
    }
}
