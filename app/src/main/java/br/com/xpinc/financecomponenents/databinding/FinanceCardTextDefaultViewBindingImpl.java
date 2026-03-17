package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.daimajia.swipe.SwipeLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceCardTextDefaultViewBindingImpl extends FinanceCardTextDefaultViewBinding {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallbackDefault = 0;
    private static final SparseIntArray WakelockPlusApiCodec;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanioncodec2 = null;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;
    private final ConstraintLayout ArtificialStackFrames;
    private final FinanceCardTextDefaultSwipeOptionBinding ICustomTabsCallback;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCodec = sparseIntArray;
        sparseIntArray.put(R.id.IMediaControllerCallbackDefault, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 5);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase5, 6);
        sparseIntArray.put(R.id.ICustomTabsService, 7);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase1, 8);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaItem, 9);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaItem1, 10);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi23, 11);
        sparseIntArray.put(R.id.MediaBrowserCompatSubscription, 12);
        int i = _BOUNDARY + 113;
        _CREATION = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FinanceCardTextDefaultViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, WakelockPlusApiCompanioncodec2, WakelockPlusApiCodec));
    }

    private FinanceCardTextDefaultViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        FinanceCardTextDefaultSwipeOptionBinding financeCardTextDefaultSwipeOptionBindingColorUtilsCompanion;
        super(dataBindingComponent, view, (CardView) objArr[4], (ConstraintLayout) objArr[5], (Guideline) objArr[7], (SomaTextView) objArr[8], (SomaTextView) objArr[11], (SomaTextView) objArr[6], (SomaTextView) objArr[9], (SomaTextView) objArr[12], (SomaTextView) objArr[10], (View) objArr[3], (SwipeLayout) objArr[1]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ArtificialStackFrames = constraintLayout;
        constraintLayout.setTag(null);
        Object obj = objArr[2];
        if (obj != null) {
            financeCardTextDefaultSwipeOptionBindingColorUtilsCompanion = FinanceCardTextDefaultSwipeOptionBinding.ColorUtilsCompanion((View) obj);
            int i = CoroutineDebuggingKt + 51;
            ICustomTabsCallbackDefault = i % 128;
            if (i % 2 == 0) {
                int i2 = 2 % 2;
            }
        } else {
            int i3 = CoroutineDebuggingKt + 63;
            ICustomTabsCallbackDefault = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            financeCardTextDefaultSwipeOptionBindingColorUtilsCompanion = null;
        }
        this.ICustomTabsCallback = financeCardTextDefaultSwipeOptionBindingColorUtilsCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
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
        int i3 = ICustomTabsCallbackDefault;
        int i4 = i3 + 71;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 107;
        CoroutineDebuggingKt = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt + 123;
        int i5 = i4 % 128;
        ICustomTabsCallbackDefault = i5;
        boolean z = i4 % 2 != 0;
        int i6 = i5 + 89;
        CoroutineDebuggingKt = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
