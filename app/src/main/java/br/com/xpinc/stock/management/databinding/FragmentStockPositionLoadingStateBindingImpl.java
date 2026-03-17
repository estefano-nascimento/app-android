package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStockPositionLoadingStateBindingImpl extends FragmentStockPositionLoadingStateBinding {
    private static final ViewDataBinding.IncludedLayouts ArtificialStackFrames = null;
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCodec = 0;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;
    private long WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = sparseIntArray;
        sparseIntArray.put(R.id.IPostMessageService_Parcel, 1);
        sparseIntArray.put(R.id.ITrustedWebActivityCallback, 2);
        sparseIntArray.put(R.id.ITrustedWebActivityCallback_Parcel, 3);
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 4);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackStubProxy, 5);
        sparseIntArray.put(R.id.ITrustedWebActivityService_Parcel, 6);
        sparseIntArray.put(R.id.ITrustedWebActivityService, 7);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceStub, 8);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackStub, 9);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceDefault, 10);
        int i = WakelockPlusApiCodec + 97;
        _CREATION = i % 128;
        int i2 = i % 2;
    }

    public FragmentStockPositionLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, ArtificialStackFrames, WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    private FragmentStockPositionLoadingStateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ShimmerFrameLayout) objArr[0], (View) objArr[1], (View) objArr[4], (View) objArr[2], (View) objArr[3], (View) objArr[5], (View) objArr[7], (View) objArr[9], (View) objArr[10], (View) objArr[8], (View) objArr[6]);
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
        int i3 = ICustomTabsCallbackDefault;
        int i4 = i3 + 123;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 19;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _BOUNDARY;
        int i5 = i4 + 39;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 121;
        ICustomTabsCallbackDefault = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
