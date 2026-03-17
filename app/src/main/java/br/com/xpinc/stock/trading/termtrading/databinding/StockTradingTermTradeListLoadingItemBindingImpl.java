package br.com.xpinc.stock.trading.termtrading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.termtrading.R;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingTermTradeListLoadingItemBindingImpl extends StockTradingTermTradeListLoadingItemBinding {
    private static final SparseIntArray ToggleMessage;
    private static int WakelockPlusApiCodec = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 0;
    private static int _BOUNDARY = 1;
    private final CardView ArtificialStackFrames;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessageCompanion, 1);
        sparseIntArray.put(R.id.WakelockPlusApi, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 4);
        sparseIntArray.put(R.id.ArtificialStackFrames, 5);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 6);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 7);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 8);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public StockTradingTermTradeListLoadingItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, WakelockPlusApiCompanion, ToggleMessage));
    }

    private StockTradingTermTradeListLoadingItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (View) objArr[1], (View) objArr[2], (View) objArr[3], (View) objArr[4], (View) objArr[5], (View) objArr[6], (View) objArr[7], (View) objArr[8]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        CardView cardView = (CardView) objArr[0];
        this.ArtificialStackFrames = cardView;
        cardView.setTag(null);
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
        int i3 = WakelockPlusApiCompanioncodec2 + 117;
        int i4 = i3 % 128;
        _BOUNDARY = i4;
        boolean z = i3 % 2 != 0;
        int i5 = i4 + 65;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _BOUNDARY + 65;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        return i4 % 2 != 0;
    }
}
