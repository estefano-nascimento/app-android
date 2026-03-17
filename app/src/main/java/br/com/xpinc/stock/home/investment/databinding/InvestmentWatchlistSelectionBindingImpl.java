package br.com.xpinc.stock.home.investment.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.home.investment.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class InvestmentWatchlistSelectionBindingImpl extends InvestmentWatchlistSelectionBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static int Messages_gKt = 0;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final NestedScrollView ToggleMessage;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessageCompanion, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 2);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 3);
        sparseIntArray.put(R.id.ICustomTabsCallback, 4);
        int i = WakelockPlusApiCompanion + 31;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public InvestmentWatchlistSelectionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, FlutterError, WakelockPlusApi));
    }

    private InvestmentWatchlistSelectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[1], (RecyclerView) objArr[2], (SomaTextView) objArr[4], (XPUnderButtonStock) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.ToggleMessage = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 1L;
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
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        int i4 = i3 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 49 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 11 / 0;
        }
        return false;
    }
}
