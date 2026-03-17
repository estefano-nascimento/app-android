package br.com.xpinc.stock.analysis.assetlist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.assetlist.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class StockAssetsListLoadingStateBindingImpl extends StockAssetsListLoadingStateBinding {
    private static final ViewDataBinding.IncludedLayouts ArtificialStackFrames = null;
    private static int ICustomTabsCallback = 1;
    private static int WakelockPlusApiCodec = 0;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;
    private long WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda0 = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 1);
        sparseIntArray.put(R.id.ArtificialStackFrames, 2);
        sparseIntArray.put(R.id._BOUNDARY, 3);
        sparseIntArray.put(R.id.ICustomTabsCallback, 4);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 5);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 6);
        sparseIntArray.put(R.id._CREATION, 7);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 8);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 9);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 10);
        int i = _CREATION + 31;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public StockAssetsListLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, ArtificialStackFrames, WakelockPlusApiCompanionExternalSyntheticLambda0));
    }

    private StockAssetsListLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ShimmerFrameLayout) objArr[0], (CardView) objArr[1], (CardView) objArr[2], (CardView) objArr[3], (CardView) objArr[4], (CardView) objArr[5], (CardView) objArr[6], (CardView) objArr[7], (CardView) objArr[8], (CardView) objArr[9], (CardView) objArr[10]);
        this.WakelockPlusApiCompanioncodec2 = -1L;
        this.FlutterError.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanioncodec2 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback;
        int i4 = i3 + 109;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 1;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _BOUNDARY + 19;
        ICustomTabsCallback = i4 % 128;
        return i4 % 2 == 0;
    }
}
