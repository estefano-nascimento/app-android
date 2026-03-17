package br.com.xpinc.riskgenius.riskgenius.databinding;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toggles.SomaCheckBox;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PortfolioRiskBottomSheetBinding extends ViewDataBinding {
    public final SomaDialog ColorUtils;
    public final NestedScrollView ColorUtilsCompanion;
    public final SomaDialog FlutterError;
    public final SomaCardRisk IsEnabledMessage;
    public final SomaDialog IsEnabledMessageCompanion;
    public final SomaCheckBox ToggleMessage;

    protected PortfolioRiskBottomSheetBinding(Object obj, View view, SomaCardRisk somaCardRisk, SomaDialog somaDialog, SomaDialog somaDialog2, SomaDialog somaDialog3, NestedScrollView nestedScrollView, SomaCheckBox somaCheckBox) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaCardRisk;
        this.FlutterError = somaDialog;
        this.ColorUtils = somaDialog2;
        this.IsEnabledMessageCompanion = somaDialog3;
        this.ColorUtilsCompanion = nestedScrollView;
        this.ToggleMessage = somaCheckBox;
    }
}
