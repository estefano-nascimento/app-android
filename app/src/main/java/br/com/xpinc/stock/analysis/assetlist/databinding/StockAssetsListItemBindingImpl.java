package br.com.xpinc.stock.analysis.assetlist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.assetlist.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class StockAssetsListItemBindingImpl extends StockAssetsListItemBinding {
    private static final ViewDataBinding.IncludedLayouts ArtificialStackFrames = null;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _CREATION = 1;
    private long WakelockPlusApiCodec;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.FlutterError, 1);
        sparseIntArray.put(R.id.ColorUtils, 2);
        sparseIntArray.put(R.id.IsEnabledMessage, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 4);
        sparseIntArray.put(R.id.Messages_gKt, 5);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 6);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 7);
        sparseIntArray.put(R.id.WakelockPlusApi, 8);
        sparseIntArray.put(R.id.ToggleMessage, 9);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 10);
        int i = _CREATION + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public StockAssetsListItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, ArtificialStackFrames, WakelockPlusApiCompanioncodec2));
    }

    private StockAssetsListItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (CardView) objArr[2], (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[1], (ShimmerFrameLayout) objArr[0], (AppCompatImageView) objArr[7], (SomaTextView) objArr[9], (SomaTextView) objArr[8], (SomaTextView) objArr[5], (SomaTextView) objArr[6], (SomaTextView) objArr[4], (View) objArr[10]);
        this.WakelockPlusApiCodec = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCodec != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 45;
        int i4 = i3 % 128;
        ICustomTabsCallbackDefault = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 7;
        ICustomTabsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault + 7;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
