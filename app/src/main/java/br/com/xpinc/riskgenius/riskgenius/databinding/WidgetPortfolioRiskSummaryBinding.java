package br.com.xpinc.riskgenius.riskgenius.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class WidgetPortfolioRiskSummaryBinding extends ViewDataBinding {
    public final SomaCardRisk ColorUtils;

    protected WidgetPortfolioRiskSummaryBinding(Object obj, View view, SomaCardRisk somaCardRisk) {
        super(obj, view, 0);
        this.ColorUtils = somaCardRisk;
    }
}
