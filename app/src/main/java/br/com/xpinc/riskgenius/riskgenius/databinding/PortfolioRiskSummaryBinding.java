package br.com.xpinc.riskgenius.riskgenius.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PortfolioRiskSummaryBinding extends ViewDataBinding {
    public final SomaCardRisk IsEnabledMessage;

    @Bindable
    protected PortfolioRiskSummaryViewModel IsEnabledMessageCompanion;

    public abstract void IsEnabledMessageCompanion(PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel);

    protected PortfolioRiskSummaryBinding(Object obj, View view, SomaCardRisk somaCardRisk) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaCardRisk;
    }
}
