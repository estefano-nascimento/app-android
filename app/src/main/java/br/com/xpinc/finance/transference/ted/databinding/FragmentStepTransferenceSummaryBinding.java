package br.com.xpinc.finance.transference.ted.databinding;

import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStepTransferenceSummaryBinding extends ViewDataBinding {
    public final SomaXpInfoSheetView ArtificialStackFrames;
    public final SomaEditText ColorUtils;
    public final View ColorUtilsCompanion;

    @Bindable
    protected TransferenceUsingAgencyAndAccountViewModel FlutterError;
    public final HeaderSummaryInfo IsEnabledMessage;
    public final SomaXpErrorView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaLoadingButton ToggleMessage;

    @Bindable
    protected StepTransferenceSummaryViewModel ToggleMessageCompanion;
    public final SomaXpInfoSheetView WakelockPlusApi;
    public final ViewFlipper WakelockPlusApiCodec;
    public final SomaInputLayout WakelockPlusApiCompanion;
    public final SomaXpInfoSheetView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaXpInfoSheetView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaXpInfoSheetView WakelockPlusApiCompanioncodec2;

    public abstract void ColorUtilsCompanion(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel);

    public abstract void FlutterError(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel);

    protected FragmentStepTransferenceSummaryBinding(Object obj, View view, HeaderSummaryInfo headerSummaryInfo, SomaEditText somaEditText, SomaXpErrorView somaXpErrorView, View view2, SomaInputLayout somaInputLayout, SomaLoadingButton somaLoadingButton, SomaTextView somaTextView, SomaXpInfoSheetView somaXpInfoSheetView, SomaXpInfoSheetView somaXpInfoSheetView2, SomaXpInfoSheetView somaXpInfoSheetView3, SomaXpInfoSheetView somaXpInfoSheetView4, SomaXpInfoSheetView somaXpInfoSheetView5, ViewFlipper viewFlipper) {
        super(obj, view, 4);
        this.IsEnabledMessage = headerSummaryInfo;
        this.ColorUtils = somaEditText;
        this.IsEnabledMessageCompanion = somaXpErrorView;
        this.ColorUtilsCompanion = view2;
        this.WakelockPlusApiCompanion = somaInputLayout;
        this.ToggleMessage = somaLoadingButton;
        this.Messages_gKt = somaTextView;
        this.WakelockPlusApi = somaXpInfoSheetView;
        this.WakelockPlusApiCompanioncodec2 = somaXpInfoSheetView2;
        this.ArtificialStackFrames = somaXpInfoSheetView3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaXpInfoSheetView4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaXpInfoSheetView5;
        this.WakelockPlusApiCodec = viewFlipper;
    }
}
