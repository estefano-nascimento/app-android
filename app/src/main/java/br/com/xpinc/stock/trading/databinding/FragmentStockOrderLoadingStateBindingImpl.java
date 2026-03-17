package br.com.xpinc.stock.trading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentStockOrderLoadingStateBindingImpl extends FragmentStockOrderLoadingStateBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long ColorUtils;
    private final IncludeStockOrderLoadingBinding ToggleMessage;
    private final IncludeStockOrderLoadingBinding ToggleMessageCompanion;
    private final LinearLayoutCompat WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackStub, 4);
        int i = Messages_gKt + 71;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public FragmentStockOrderLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ColorUtilsCompanion, IsEnabledMessage));
    }

    private FragmentStockOrderLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        IncludeStockOrderLoadingBinding includeStockOrderLoadingBindingColorUtils;
        IncludeStockOrderLoadingBinding includeStockOrderLoadingBindingColorUtils2;
        super(dataBindingComponent, view, (ShimmerFrameLayout) objArr[0], (View) objArr[4]);
        this.ColorUtils = -1L;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[1];
        this.WakelockPlusApi = linearLayoutCompat;
        Object obj = null;
        linearLayoutCompat.setTag(null);
        Object obj2 = objArr[2];
        if (obj2 != null) {
            includeStockOrderLoadingBindingColorUtils = IncludeStockOrderLoadingBinding.ColorUtils((View) obj2);
            int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        } else {
            int i4 = 2 % 2;
            includeStockOrderLoadingBindingColorUtils = null;
        }
        this.ToggleMessageCompanion = includeStockOrderLoadingBindingColorUtils;
        Object obj3 = objArr[3];
        if (obj3 != null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 == 0) {
                IncludeStockOrderLoadingBinding.ColorUtils((View) obj3);
                obj.hashCode();
                throw null;
            }
            includeStockOrderLoadingBindingColorUtils2 = IncludeStockOrderLoadingBinding.ColorUtils((View) obj3);
            int i6 = 2 % 2;
        } else {
            includeStockOrderLoadingBindingColorUtils2 = null;
        }
        this.ToggleMessage = includeStockOrderLoadingBindingColorUtils2;
        this.FlutterError.setTag(null);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
