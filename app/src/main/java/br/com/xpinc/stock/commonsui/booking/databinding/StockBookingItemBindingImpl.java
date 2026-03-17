package br.com.xpinc.stock.commonsui.booking.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.commonsui.booking.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class StockBookingItemBindingImpl extends StockBookingItemBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessage, 1);
        sparseIntArray.put(R.id.FlutterError, 2);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 4);
        int i = ToggleMessageCompanion + 123;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public StockBookingItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, WakelockPlusApi, WakelockPlusApiCompanion));
    }

    private StockBookingItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (SomaTextView) objArr[2], (SomaTextView) objArr[4], (SomaTextView) objArr[3], (ConstraintLayout) objArr[0]);
        this.ToggleMessage = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessage = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 45 / 0;
        }
        return false;
    }
}
