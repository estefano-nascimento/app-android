package br.com.xpinc.riskgenius.riskgenius.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;

/* JADX INFO: loaded from: classes3.dex */
public class WidgetPortfolioRiskSummaryBindingImpl extends WidgetPortfolioRiskSummaryBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static int IsEnabledMessage = 0;
    private static final SparseIntArray IsEnabledMessageCompanion = null;
    private static int ToggleMessageCompanion = 1;
    private long ColorUtilsCompanion;

    public WidgetPortfolioRiskSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 1, FlutterError, IsEnabledMessageCompanion));
    }

    private WidgetPortfolioRiskSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCardRisk) objArr[0]);
        this.ColorUtilsCompanion = -1L;
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtilsCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtilsCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ColorUtilsCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 119;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 65;
        int i5 = i4 % 128;
        ToggleMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 69;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 37 / 0;
        }
        return false;
    }
}
