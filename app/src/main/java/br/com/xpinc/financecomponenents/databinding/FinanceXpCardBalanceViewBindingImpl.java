package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceXpCardBalanceViewBindingImpl extends FinanceXpCardBalanceViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback;
    private static int WakelockPlusApiCodec;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanioncodec2 = null;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImpl, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi21, 3);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 4);
        sparseIntArray.put(R.id.MediaControllerCompatTransportControlsApi23, 5);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase, 6);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi26, 7);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1, 8);
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 9);
        int i = ArtificialStackFrames + 53;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public FinanceXpCardBalanceViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, WakelockPlusApiCompanioncodec2, WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    private FinanceXpCardBalanceViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (CardView) objArr[0], (ConstraintLayout) objArr[1], (ImageView) objArr[4], (ImageView) objArr[9], (SomaHideableTextView) objArr[3], (SomaTextView) objArr[2], (SomaTextView) objArr[6], (SomaHideableTextView) objArr[7], (SomaTextView) objArr[8], (View) objArr[5]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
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
        int i4 = i3 + 19;
        CoroutineDebuggingKt = i4 % 128;
        boolean z = i4 % 2 != 0;
        int i5 = i3 + 47;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallback;
        int i5 = i4 + 27;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 3;
        CoroutineDebuggingKt = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
