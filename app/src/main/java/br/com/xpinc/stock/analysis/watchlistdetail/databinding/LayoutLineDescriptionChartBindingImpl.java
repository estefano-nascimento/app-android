package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.BR;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartDescription;
import br.com.xpinc.stock.widget.xpviewcomponents.XPTitleDescriptionRowView;

/* JADX INFO: loaded from: classes3.dex */
public class LayoutLineDescriptionChartBindingImpl extends LayoutLineDescriptionChartBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static final SparseIntArray Messages_gKt = null;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private long ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    public LayoutLineDescriptionChartBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessage, Messages_gKt));
    }

    private LayoutLineDescriptionChartBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPTitleDescriptionRowView) objArr[1], (XPTitleDescriptionRowView) objArr[2], (XPTitleDescriptionRowView) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        this.FlutterError.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanion = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtils.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 55;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError != i) {
            return false;
        }
        int i5 = WakelockPlusApi + 73;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        FlutterError((ChartDescription) obj);
        return true;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.databinding.LayoutLineDescriptionChartBinding
    public final void FlutterError(ChartDescription chartDescription) {
        this.IsEnabledMessageCompanion = chartDescription;
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String dateAndTime;
        String close;
        String amountVolume;
        synchronized (this) {
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        ChartDescription chartDescription = this.IsEnabledMessageCompanion;
        long j2 = j & 3;
        if (j2 == 0 || chartDescription == null) {
            dateAndTime = null;
            close = null;
            amountVolume = null;
        } else {
            dateAndTime = chartDescription.getDateAndTime();
            close = chartDescription.getClose();
            amountVolume = chartDescription.getAmountVolume();
        }
        if (j2 != 0) {
            this.FlutterError.setDescriptionRow(amountVolume);
            this.ColorUtils.setDescriptionRow(dateAndTime);
            this.ColorUtilsCompanion.setDescriptionRow(close);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 3;
        ToggleMessage = i4 % 128;
        return i4 % 2 != 0;
    }
}
