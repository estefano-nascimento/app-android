package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.BR;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class IncludeStockPositionErrorStateGraphBindingImpl extends IncludeStockPositionErrorStateGraphBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray IsEnabledMessageCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private long FlutterError;
    private final ConstraintLayout ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 1);
        int i = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public IncludeStockPositionErrorStateGraphBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, ColorUtils, IsEnabledMessageCompanion));
    }

    private IncludeStockPositionErrorStateGraphBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1]);
        this.FlutterError = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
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
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 21;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessage != i) {
            return false;
        }
        int i5 = Messages_gKt + 121;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        FlutterError((StockPositionGraphFragmentViewModel) obj);
        return true;
    }

    @Override // br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateGraphBinding
    public final void FlutterError(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = stockPositionGraphFragmentViewModel;
        int i4 = WakelockPlusApi + 25;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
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
        int i4 = Messages_gKt + 33;
        WakelockPlusApi = i4 % 128;
        return i4 % 2 == 0;
    }
}
