package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class WatchlistFragmentLoadingStateBindingImpl extends WatchlistFragmentLoadingStateBinding {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault = 1;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanioncodec2 = null;
    private static int _CREATION;
    private long WakelockPlusApiCodec;
    private final FrameLayout _BOUNDARY;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityCallback_Parcel, 1);
        sparseIntArray.put(R.id.MediaBrowserCompat, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatConnectionCallback, 3);
        sparseIntArray.put(R.id.AudioAttributesImplBaseParcelizer, 4);
        sparseIntArray.put(R.id.MediaBrowserCompatItemCallback, 5);
        sparseIntArray.put(R.id.MediaBrowserCompatCustomActionCallback, 6);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImpl, 7);
        sparseIntArray.put(R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, 8);
        sparseIntArray.put(R.id.MediaBrowserCompatApi21Impl, 9);
        sparseIntArray.put(R.id.MediaBrowserCompatCustomActionResultReceiver, 10);
        sparseIntArray.put(R.id.MediaBrowserCompatCallbackHandler, 11);
        sparseIntArray.put(R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, 12);
        int i = _CREATION + 101;
        ICustomTabsCallback = i % 128;
        if (i % 2 == 0) {
            int i2 = 58 / 0;
        }
    }

    public WatchlistFragmentLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, WakelockPlusApiCompanioncodec2, WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    private WatchlistFragmentLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ShimmerFrameLayout) objArr[1], (View) objArr[2], (View) objArr[9], (View) objArr[11], (View) objArr[3], (View) objArr[4], (View) objArr[5], (View) objArr[6], (View) objArr[8], (View) objArr[10], (View) objArr[12], (View) objArr[7]);
        this.WakelockPlusApiCodec = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this._BOUNDARY = frameLayout;
        frameLayout.setTag(null);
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
        int i3 = CoroutineDebuggingKt;
        int i4 = i3 + 77;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 45;
        ICustomTabsCallbackDefault = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault;
        int i5 = i4 + 119;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 117;
        CoroutineDebuggingKt = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
