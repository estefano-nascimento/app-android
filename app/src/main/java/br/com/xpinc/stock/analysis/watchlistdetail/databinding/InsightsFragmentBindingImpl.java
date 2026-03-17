package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.analysis.watchlistdetail.BR;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class InsightsFragmentBindingImpl extends InsightsFragmentBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static final SparseIntArray IsEnabledMessageCompanion = null;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final ConstraintLayout ColorUtils;
    private long IsEnabledMessage;
    private final RecyclerView Messages_gKt;

    public InsightsFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, ColorUtilsCompanion, IsEnabledMessageCompanion));
    }

    private InsightsFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view);
        this.IsEnabledMessage = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ColorUtils = constraintLayout;
        constraintLayout.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArr[1];
        this.Messages_gKt = recyclerView;
        recyclerView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessage = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        if (BR.ColorUtils == i) {
            int i3 = ToggleMessageCompanion + 79;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            FlutterError((InsightsViewModel) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = ToggleMessage + 61;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.databinding.InsightsFragmentBinding
    public final void FlutterError(InsightsViewModel insightsViewModel) {
        this.FlutterError = insightsViewModel;
        synchronized (this) {
            this.IsEnabledMessage |= 4;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 19;
        int i5 = i4 % 128;
        ToggleMessage = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            return ColorUtils(i2);
        }
        if (i != 1) {
            int i7 = i5 + 67;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        boolean zIsEnabledMessage = IsEnabledMessage(i2);
        int i9 = ToggleMessageCompanion + 15;
        ToggleMessage = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 3 / 0;
        }
        return zIsEnabledMessage;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.IsEnabledMessage |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.IsEnabledMessage |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.databinding.InsightsFragmentBindingImpl.executeBindings():void");
    }
}
