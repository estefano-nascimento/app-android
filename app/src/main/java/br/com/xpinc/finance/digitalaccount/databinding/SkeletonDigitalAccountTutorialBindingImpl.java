package br.com.xpinc.finance.digitalaccount.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.digitalaccount.R;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class SkeletonDigitalAccountTutorialBindingImpl extends SkeletonDigitalAccountTutorialBinding {
    private static final SparseIntArray ICustomTabsServiceStubProxy;
    private static final ViewDataBinding.IncludedLayouts IEngagementSignalsCallbackDefault = null;
    private static int IEngagementSignalsCallbackStub = 0;
    private static int IEngagementSignalsCallbackStubProxy = 0;
    private static int IPostMessageService = 1;
    private static int IPostMessageServiceDefault = 1;
    private long ICustomTabsService_Parcel;
    private final ShimmerFrameLayout IEngagementSignalsCallback;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ICustomTabsServiceStubProxy = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackDefault, 1);
        sparseIntArray.put(R.id._CREATION, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 4);
        sparseIntArray.put(R.id.ICustomTabsCallback, 5);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 6);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 7);
        sparseIntArray.put(R.id._BOUNDARY, 8);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 9);
        sparseIntArray.put(R.id.ICustomTabsService, 10);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 11);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackStub, 12);
        sparseIntArray.put(R.id.ITrustedWebActivityService, 13);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceDefault, 14);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackStubProxy, 15);
        sparseIntArray.put(R.id.ITrustedWebActivityCallback_Parcel, 16);
        sparseIntArray.put(R.id.INotificationSideChannel, 17);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 18);
        sparseIntArray.put(R.id.ICustomTabsService_Parcel, 19);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 20);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 21);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 22);
        sparseIntArray.put(R.id.ArtificialStackFrames, 23);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceStubProxy, 24);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceStub, 25);
        sparseIntArray.put(R.id.INotificationSideChannelDefault, 26);
        int i = IPostMessageService + 35;
        IEngagementSignalsCallbackStubProxy = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public SkeletonDigitalAccountTutorialBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 27, IEngagementSignalsCallbackDefault, ICustomTabsServiceStubProxy));
    }

    private SkeletonDigitalAccountTutorialBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (Guideline) objArr[20], (Guideline) objArr[21], (Guideline) objArr[22], (Guideline) objArr[23], (Guideline) objArr[3], (Guideline) objArr[4], (Guideline) objArr[5], (Guideline) objArr[18], (Guideline) objArr[2], (Guideline) objArr[8], (Guideline) objArr[9], (Guideline) objArr[10], (Guideline) objArr[11], (Guideline) objArr[7], (Guideline) objArr[6], (ConstraintLayout) objArr[19], (SomaTextView) objArr[1], (CardView) objArr[12], (CardView) objArr[13], (CardView) objArr[14], (CardView) objArr[15], (CardView) objArr[16], (CardView) objArr[17], (View) objArr[24], (View) objArr[25], (View) objArr[26]);
        this.ICustomTabsService_Parcel = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArr[0];
        this.IEngagementSignalsCallback = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsService_Parcel = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsService_Parcel != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ICustomTabsService_Parcel = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub;
        int i4 = i3 + 63;
        IPostMessageServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 51;
        IPostMessageServiceDefault = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = IEngagementSignalsCallbackStub;
        int i5 = i4 + 17;
        IPostMessageServiceDefault = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 95;
        IPostMessageServiceDefault = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
