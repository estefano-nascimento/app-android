package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.xpinc.soma.cells.SomaCellItemView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemCellTransactionBindingImpl extends ItemCellTransactionBinding {
    private static final SparseIntArray ColorUtils = null;
    private static int ColorUtilsCompanion = 0;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int WakelockPlusApi = 1;
    private long IsEnabledMessageCompanion;

    public ItemCellTransactionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 1, IsEnabledMessage, ColorUtils));
    }

    private ItemCellTransactionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCellItemView) objArr[0]);
        this.IsEnabledMessageCompanion = -1L;
        this.FlutterError.setTag(null);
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
        int i3 = WakelockPlusApi + 103;
        ColorUtilsCompanion = i3 % 128;
        return i3 % 2 == 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 75;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 65;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
