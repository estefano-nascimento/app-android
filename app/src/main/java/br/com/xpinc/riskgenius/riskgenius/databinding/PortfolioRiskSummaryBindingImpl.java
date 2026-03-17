package br.com.xpinc.riskgenius.riskgenius.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.riskgenius.riskgenius.BR;
import br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryViewModel;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;

/* JADX INFO: loaded from: classes3.dex */
public class PortfolioRiskSummaryBindingImpl extends PortfolioRiskSummaryBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray ColorUtilsCompanion = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private long FlutterError;

    public PortfolioRiskSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 1, ColorUtils, ColorUtilsCompanion));
    }

    private PortfolioRiskSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCardRisk) objArr[0]);
        this.FlutterError = -1L;
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.FlutterError = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.FlutterError != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        if (BR.FlutterError == i) {
            int i3 = ToggleMessageCompanion + 5;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessageCompanion((PortfolioRiskSummaryViewModel) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = ToggleMessageCompanion + 59;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 40 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskSummaryBinding
    public final void IsEnabledMessageCompanion(PortfolioRiskSummaryViewModel portfolioRiskSummaryViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = portfolioRiskSummaryViewModel;
        int i4 = Messages_gKt + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.FlutterError = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 67;
        ToggleMessageCompanion = i4 % 128;
        return i4 % 2 != 0;
    }
}
