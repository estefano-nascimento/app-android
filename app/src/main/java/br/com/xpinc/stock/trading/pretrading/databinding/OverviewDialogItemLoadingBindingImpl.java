package br.com.xpinc.stock.trading.pretrading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.pretrading.R;

/* JADX INFO: loaded from: classes4.dex */
public class OverviewDialogItemLoadingBindingImpl extends OverviewDialogItemLoadingBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private long IsEnabledMessageCompanion;
    private final LinearLayoutCompat WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 1);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 2);
        int i = ToggleMessage + 27;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public OverviewDialogItemLoadingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, FlutterError, IsEnabledMessage));
    }

    private OverviewDialogItemLoadingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (CardView) objArr[1], (CardView) objArr[2]);
        this.IsEnabledMessageCompanion = -1L;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[0];
        this.WakelockPlusApiCompanion = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 91;
        int i4 = i3 % 128;
        ToggleMessageCompanion = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 57;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 87;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
