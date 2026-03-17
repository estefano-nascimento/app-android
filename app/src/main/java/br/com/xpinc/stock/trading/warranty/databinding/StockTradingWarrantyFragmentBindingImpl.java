package br.com.xpinc.stock.trading.warranty.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.warranty.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingWarrantyFragmentBindingImpl extends StockTradingWarrantyFragmentBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray ToggleMessage;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessage, 1);
        sparseIntArray.put(R.id.ColorUtils, 2);
        sparseIntArray.put(R.id.FlutterError, 3);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 4);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public StockTradingWarrantyFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApi, ToggleMessage));
    }

    private StockTradingWarrantyFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (ShimmerFrameLayout) objArr[2], (SomaTextView) objArr[4], (ShimmerFrameLayout) objArr[5], (LinearLayoutCompat) objArr[0], (View) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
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
        int i3 = ArtificialStackFrames + 13;
        int i4 = i3 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 37;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 63 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 21;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 25;
        ArtificialStackFrames = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
