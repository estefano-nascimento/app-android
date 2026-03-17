package br.com.xpinc.pix.pix_charge.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentPixChargeSummaryBinding extends ViewDataBinding {
    public final SomaDialog ColorUtils;
    public final SomaLoadingButton ColorUtilsCompanion;

    @Bindable
    protected PixChargeSummaryViewModel FlutterError;
    public final HeaderSummaryInfo IsEnabledMessage;

    @Bindable
    protected PixChargeFlowViewModel IsEnabledMessageCompanion;
    public final SomaXpInfoSheetView Messages_gKt;
    public final SomaXpInfoSheetView ToggleMessage;

    public abstract void ColorUtils(PixChargeSummaryViewModel pixChargeSummaryViewModel);

    public abstract void FlutterError(PixChargeFlowViewModel pixChargeFlowViewModel);

    protected FragmentPixChargeSummaryBinding(Object obj, View view, HeaderSummaryInfo headerSummaryInfo, SomaLoadingButton somaLoadingButton, SomaDialog somaDialog, SomaXpInfoSheetView somaXpInfoSheetView, SomaXpInfoSheetView somaXpInfoSheetView2) {
        super(obj, view, 2);
        this.IsEnabledMessage = headerSummaryInfo;
        this.ColorUtilsCompanion = somaLoadingButton;
        this.ColorUtils = somaDialog;
        this.Messages_gKt = somaXpInfoSheetView;
        this.ToggleMessage = somaXpInfoSheetView2;
    }
}
