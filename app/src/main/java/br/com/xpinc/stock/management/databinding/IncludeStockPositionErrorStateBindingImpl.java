package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class IncludeStockPositionErrorStateBindingImpl extends IncludeStockPositionErrorStateBinding {
    private static final SparseIntArray IsEnabledMessage;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long ColorUtilsCompanion;
    private final ConstraintLayout ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 1);
        int i = Messages_gKt + 65;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public IncludeStockPositionErrorStateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessageCompanion, IsEnabledMessage));
    }

    private IncludeStockPositionErrorStateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1]);
        this.ColorUtilsCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtilsCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtilsCompanion != 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBindingImpl.WakelockPlusApi
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBindingImpl.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L17
            int r1 = br.com.xpinc.stock.management.BR.IsEnabledMessage
            r3 = 46
            int r3 = r3 / r2
            if (r1 != r5) goto L22
            goto L1b
        L17:
            int r1 = br.com.xpinc.stock.management.BR.IsEnabledMessage
            if (r1 != r5) goto L22
        L1b:
            br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel r6 = (br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel) r6
            r4.ColorUtilsCompanion(r6)
            r5 = 1
            goto L23
        L22:
            r5 = r2
        L23:
            int r6 = br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBindingImpl.WakelockPlusApi
            int r6 = r6 + 101
            int r1 = r6 % 128
            br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBindingImpl.ToggleMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L31
            r6 = 95
            int r6 = r6 / r2
        L31:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.stock.management.databinding.IncludeStockPositionErrorStateBinding
    public final void ColorUtilsCompanion(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = stockPositionTableFragmentViewModel;
        int i4 = ToggleMessageCompanion + 11;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ColorUtilsCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 43;
        int i5 = i4 % 128;
        ToggleMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 67;
        WakelockPlusApi = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
