package br.com.xpinc.stock.trading.termtrading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.termtrading.R;
import com.xpinc.soma.toggles.SomaRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingTermTradeItemBindingImpl extends StockTradingTermTradeItemBinding {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCodec = null;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;
    private final LinearLayoutCompat ICustomTabsCallback;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 1);
        sparseIntArray.put(R.id.Messages_gKt, 2);
        sparseIntArray.put(R.id.IsEnabledMessage, 3);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 4);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 5);
        sparseIntArray.put(R.id.FlutterError, 6);
        sparseIntArray.put(R.id.ICustomTabsCallback, 7);
        sparseIntArray.put(R.id._CREATION, 8);
        sparseIntArray.put(R.id.ToggleMessage, 9);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 10);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 11);
        sparseIntArray.put(R.id._BOUNDARY, 12);
        int i = CoroutineDebuggingKt + 67;
        _CREATION = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public StockTradingTermTradeItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, WakelockPlusApiCodec, WakelockPlusApiCompanioncodec2));
    }

    private StockTradingTermTradeItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[1], (LinearLayoutCompat) objArr[6], (LinearLayoutCompat) objArr[3], (LinearLayoutCompat) objArr[9], (AppCompatTextView) objArr[2], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[7], (SomaRadioButton) objArr[12], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[11], (AppCompatTextView) objArr[10]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[0];
        this.ICustomTabsCallback = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY;
        int i4 = i3 + 87;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 57;
        ICustomTabsCallbackDefault = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _BOUNDARY + 103;
        int i5 = i4 % 128;
        ICustomTabsCallbackDefault = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 39;
        _BOUNDARY = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
