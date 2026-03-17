package br.com.xp.productoperations.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.productoperations.BR;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.generated.callback.OnClickListener;
import br.com.xp.productoperations.success.deflector.presentation.SuccessDeflectorViewModel;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.controllers.SomaPageControl;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityRedemptionDeflectorSuccessBindingImpl extends ActivityRedemptionDeflectorSuccessBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts ICustomTabsCallback = null;
    private static final SparseIntArray ICustomTabsCallbackDefault;
    private static int ICustomTabsService = 0;
    private static int ICustomTabsServiceDefault = 1;
    private static int ICustomTabsServiceStubProxy = 1;
    private static int IEngagementSignalsCallback;
    private final ConstraintLayout ICustomTabsCallbackStub;
    private final SkeletonDeflectorBinding ICustomTabsCallbackStubProxy;
    private long ICustomTabsCallback_Parcel;
    private final View.OnClickListener _CREATION;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ICustomTabsCallbackDefault = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, 4);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserServiceCallbackImpl, 5);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 6);
        sparseIntArray.put(R.id.IPostMessageService_Parcel, 7);
        sparseIntArray.put(R.id.ITrustedWebActivityService, 8);
        sparseIntArray.put(R.id._CREATION, 9);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 10);
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 11);
        sparseIntArray.put(R.id.ICustomTabsServiceStubProxy, 12);
        sparseIntArray.put(R.id.ICustomTabsService_Parcel, 13);
        sparseIntArray.put(R.id.MediaBrowserCompatApi21Impl, 14);
        sparseIntArray.put(R.id.IsEnabledMessage, 15);
        sparseIntArray.put(R.id._BOUNDARY, 16);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 17);
        int i = ICustomTabsService + 3;
        ICustomTabsServiceDefault = i % 128;
        if (i % 2 == 0) {
            int i2 = 70 / 0;
        }
    }

    public ActivityRedemptionDeflectorSuccessBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 18, ICustomTabsCallback, ICustomTabsCallbackDefault));
    }

    private ActivityRedemptionDeflectorSuccessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        SkeletonDeflectorBinding skeletonDeflectorBindingIsEnabledMessage;
        super(dataBindingComponent, view, (SomaPageControl) objArr[15], (SomaButton) objArr[17], (SomaCellItemView) objArr[16], (SomaCellItemView) objArr[9], (SomaTextView) objArr[13], (SomaTextView) objArr[12], (View) objArr[11], (View) objArr[10], (SomaFeedback) objArr[6], (SomaTextView) objArr[7], (LinearLayout) objArr[8], (LinkText) objArr[2], (RecyclerView) objArr[14], (ShimmerFrameLayout) objArr[1], (ConstraintLayout) objArr[4], (SomaToolbar) objArr[5]);
        this.ICustomTabsCallback_Parcel = -1L;
        this.WakelockPlusApiCompanioncodec2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ICustomTabsCallbackStub = constraintLayout;
        constraintLayout.setTag(null);
        Object obj = objArr[3];
        if (obj != null) {
            skeletonDeflectorBindingIsEnabledMessage = SkeletonDeflectorBinding.IsEnabledMessage((View) obj);
            int i = IEngagementSignalsCallback + 15;
            ICustomTabsServiceStubProxy = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        } else {
            int i4 = IEngagementSignalsCallback + 99;
            ICustomTabsServiceStubProxy = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            skeletonDeflectorBindingIsEnabledMessage = null;
        }
        this.ICustomTabsCallbackStubProxy = skeletonDeflectorBindingIsEnabledMessage;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        setRootTag(view);
        this._CREATION = new OnClickListener(this);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallback_Parcel = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallback_Parcel != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback + 21;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError != i) {
            return false;
        }
        int i5 = ICustomTabsServiceStubProxy + 59;
        IEngagementSignalsCallback = i5 % 128;
        int i6 = i5 % 2;
        ColorUtils((SuccessDeflectorViewModel) obj);
        int i7 = ICustomTabsServiceStubProxy + 37;
        IEngagementSignalsCallback = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    @Override // br.com.xp.productoperations.databinding.ActivityRedemptionDeflectorSuccessBinding
    public final void ColorUtils(SuccessDeflectorViewModel successDeflectorViewModel) {
        this.WakelockPlusApiCodec = successDeflectorViewModel;
        synchronized (this) {
            this.ICustomTabsCallback_Parcel |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ICustomTabsCallback_Parcel;
            this.ICustomTabsCallback_Parcel = 0L;
        }
        SuccessDeflectorViewModel successDeflectorViewModel = this.WakelockPlusApiCodec;
        if ((j & 2) != 0) {
            this.WakelockPlusApiCompanioncodec2.setOnClickListener(this._CREATION);
        }
    }

    @Override // br.com.xp.productoperations.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceStubProxy + 21;
        IEngagementSignalsCallback = i2 % 128;
        int i3 = i2 % 2;
        SuccessDeflectorViewModel successDeflectorViewModel = this.WakelockPlusApiCodec;
        if (successDeflectorViewModel != null) {
            int i4 = IEngagementSignalsCallback + 37;
            ICustomTabsServiceStubProxy = i4 % 128;
            if (i4 % 2 != 0) {
                SuccessDeflectorViewModel.FlutterError(XPValueSelectorView.FlutterError(), 1534388038, new Object[]{successDeflectorViewModel}, XPValueSelectorView.FlutterError(), -1534388037, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError());
            } else {
                SuccessDeflectorViewModel.FlutterError(XPValueSelectorView.FlutterError(), 1534388038, new Object[]{successDeflectorViewModel}, XPValueSelectorView.FlutterError(), -1534388037, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = IEngagementSignalsCallback + 125;
        int i5 = i4 % 128;
        ICustomTabsServiceStubProxy = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 69;
        IEngagementSignalsCallback = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
