package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceViewBoxInfoBindingImpl extends FinanceViewBoxInfoBinding {
    private static int ArtificialStackFrames = 1;
    private static int ICustomTabsCallback = 0;
    private static final SparseIntArray WakelockPlusApiCodec;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanioncodec2 = null;
    private static int _CREATION = 1;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCodec = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsServiceStub, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase3, 3);
        sparseIntArray.put(R.id.MediaDescriptionCompat, 4);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase4, 5);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi215, 6);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi216, 7);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi211, 8);
        sparseIntArray.put(R.id.MediaBrowserCompatItemReceiver, 9);
        int i = ArtificialStackFrames + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public FinanceViewBoxInfoBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, WakelockPlusApiCompanioncodec2, WakelockPlusApiCodec));
    }

    private FinanceViewBoxInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[0], (AppCompatImageView) objArr[1], (SomaTextView) objArr[9], (SomaTextView) objArr[8], (SomaTextView) objArr[7], (SomaTextView) objArr[6], (AppCompatImageView) objArr[3], (SomaTextView) objArr[5], (SomaTextView) objArr[2], (SomaTextView) objArr[4]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1L;
        this.FlutterError.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback;
        int i4 = i3 + 61;
        _CREATION = i4 % 128;
        boolean z = i4 % 2 != 0;
        int i5 = i3 + 41;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallback;
        int i5 = i4 + 35;
        _CREATION = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 125;
        _CREATION = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
