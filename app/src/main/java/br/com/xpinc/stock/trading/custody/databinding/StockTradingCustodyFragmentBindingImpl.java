package br.com.xpinc.stock.trading.custody.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.custody.R;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingCustodyFragmentBindingImpl extends StockTradingCustodyFragmentBinding {
    private static final SparseIntArray ColorUtilsCompanion;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private long ColorUtils;
    private final LinearLayoutCompat FlutterError;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 1);
        int i = ToggleMessageCompanion + 47;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public StockTradingCustodyFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessage, ColorUtilsCompanion));
    }

    private StockTradingCustodyFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (RecyclerView) objArr[1]);
        this.ColorUtils = -1L;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[0];
        this.FlutterError = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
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
        int i3 = WakelockPlusApiCompanion + 49;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 75;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion;
        int i5 = i4 + 65;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 65;
        Messages_gKt = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
