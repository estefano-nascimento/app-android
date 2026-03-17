package br.com.xpinc.riskgenius.riskgenius.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public class WidgetPortfolioRiskScheduledTermBindingImpl extends WidgetPortfolioRiskScheduledTermBinding {
    private static int FlutterError = 0;
    private static final SparseIntArray IsEnabledMessage = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int WakelockPlusApi = 1;
    private long ColorUtils;

    public WidgetPortfolioRiskScheduledTermBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 1, IsEnabledMessageCompanion, IsEnabledMessage));
    }

    private WidgetPortfolioRiskScheduledTermBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaDialog) objArr[0]);
        this.ColorUtils = -1L;
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtils = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtils != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ColorUtils = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi;
        int i4 = i3 + 31;
        FlutterError = i4 % 128;
        boolean z = i4 % 2 == 0;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 105;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 49;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
