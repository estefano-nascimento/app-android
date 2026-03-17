package br.com.xpinc.credit.component.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.R;

/* JADX INFO: loaded from: classes3.dex */
public class ViewContractItemBodyBindingImpl extends ViewContractItemBodyBinding {
    private static final SparseIntArray FlutterError;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    private long ColorUtilsCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 1);
        int i = ToggleMessage + 55;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public ViewContractItemBodyBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessageCompanion, FlutterError));
    }

    private ViewContractItemBodyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (RecyclerView) objArr[1]);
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
        int i3 = WakelockPlusApiCompanion + 99;
        int i4 = i3 % 128;
        ToggleMessageCompanion = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 45;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion + 89;
        int i5 = i4 % 128;
        ToggleMessageCompanion = i5;
        boolean z = i4 % 2 != 0;
        int i6 = i5 + 5;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
