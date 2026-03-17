package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.analysis.BR;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.generated.callback.OnClickListener;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;
import br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog;
import com.xpinc.soma.infoview.SomaInfoView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentWatchlistBindingImpl extends FragmentWatchlistBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts ICustomTabsService;
    private static final SparseIntArray IEngagementSignalsCallback;
    private static int IEngagementSignalsCallbackStub = 1;
    private static int IEngagementSignalsCallbackStubProxy = 1;
    private static int IPostMessageService;
    private static int IPostMessageServiceDefault;
    private long ICustomTabsServiceStub;
    private final View.OnClickListener ICustomTabsServiceStubProxy;
    private final View.OnClickListener ICustomTabsService_Parcel;
    private final View.OnClickListener IEngagementSignalsCallbackDefault;
    private final ConstraintLayout IEngagementSignalsCallback_Parcel;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(24);
        ICustomTabsService = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"watchlist_fragment_loading_state"}, new int[]{6}, new int[]{R.layout.CoroutineDebuggingKt});
        SparseIntArray sparseIntArray = new SparseIntArray();
        IEngagementSignalsCallback = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 7);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 8);
        sparseIntArray.put(R.id.MediaBrowserCompatItemCallbackItemCallbackApi23, 9);
        sparseIntArray.put(R.id.IPostMessageService_Parcel, 10);
        sparseIntArray.put(R.id.WakelockPlusApi, 11);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 12);
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 13);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 14);
        sparseIntArray.put(R.id.INotificationSideChannel, 15);
        sparseIntArray.put(R.id._BOUNDARY, 16);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 17);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 18);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 19);
        sparseIntArray.put(R.id.RemoteActionCompatParcelizer, 20);
        sparseIntArray.put(R.id.write, 21);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 22);
        sparseIntArray.put(R.id.ICustomTabsService, 23);
        int i = IPostMessageService + 7;
        IEngagementSignalsCallbackStubProxy = i % 128;
        int i2 = i % 2;
    }

    public FragmentWatchlistBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 24, ICustomTabsService, IEngagementSignalsCallback));
    }

    private FragmentWatchlistBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPUnderButtonStock) objArr[4], (ServiceDialog) objArr[5], (ConstraintLayout) objArr[3], (View) objArr[17], (LinearLayout) objArr[11], (ConstraintLayout) objArr[18], (SomaXpFeedbackMessageView) objArr[22], (ImageView) objArr[14], (ImageView) objArr[16], (XPStatusView) objArr[7], (ImageView) objArr[19], (ViewFlipper) objArr[12], (ServiceDialog) objArr[23], (View) objArr[8], (OptionPreviewWithButtonView) objArr[2], (RecyclerView) objArr[13], (NestedScrollView) objArr[10], (SomaTextView) objArr[15], (SomaTextView) objArr[20], (SomaTextView) objArr[21], (SomaInfoView) objArr[1], (ViewFlipper) objArr[9], (WatchlistFragmentLoadingStateBinding) objArr[6]);
        this.ICustomTabsServiceStub = -1L;
        this.FlutterError.setTag(null);
        this.ColorUtils.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.IEngagementSignalsCallback_Parcel = constraintLayout;
        constraintLayout.setTag(null);
        this._BOUNDARY.setTag(null);
        this.ICustomTabsCallback_Parcel.setTag(null);
        setContainedBinding(this.ICustomTabsCallbackStubProxy);
        setRootTag(view);
        this.ICustomTabsService_Parcel = new OnClickListener(this, 2);
        this.IEngagementSignalsCallbackDefault = new OnClickListener(this, 3);
        this.ICustomTabsServiceStubProxy = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsServiceStub = 16L;
        }
        this.ICustomTabsCallbackStubProxy.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.ICustomTabsServiceStub != 0) {
                return true;
            }
            return this.ICustomTabsCallbackStubProxy.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 35;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessageCompanion == i) {
            IsEnabledMessageCompanion((WatchlistViewModel) obj);
            return true;
        }
        int i5 = IPostMessageServiceDefault + 89;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding
    public final void IsEnabledMessageCompanion(WatchlistViewModel watchlistViewModel) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = watchlistViewModel;
        synchronized (this) {
            this.ICustomTabsServiceStub |= 8;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = IPostMessageServiceDefault + 65;
        IEngagementSignalsCallbackStub = i2 % 128;
        if (i2 % 2 == 0) {
            super.setLifecycleOwner(lifecycleOwner);
            this.ICustomTabsCallbackStubProxy.setLifecycleOwner(lifecycleOwner);
            int i3 = 13 / 0;
        } else {
            super.setLifecycleOwner(lifecycleOwner);
            this.ICustomTabsCallbackStubProxy.setLifecycleOwner(lifecycleOwner);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return FlutterError(i2);
        }
        int i4 = IEngagementSignalsCallbackStub + 73;
        IPostMessageServiceDefault = i4 % 128;
        if (i4 % 2 == 0 ? i != 1 : i != 0) {
            if (i != 2) {
                return false;
            }
            return IsEnabledMessageCompanion(i2);
        }
        boolean zColorUtils = ColorUtils(i2);
        int i5 = IPostMessageServiceDefault + 3;
        IEngagementSignalsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return zColorUtils;
    }

    private boolean FlutterError(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsServiceStub |= 1;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsServiceStub |= 2;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsServiceStub |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.stock.analysis.generated.callback.OnClickListener.Listener
    public final void ColorUtilsCompanion(int i) {
        WatchlistViewModel watchlistViewModel;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackStub + 93;
        IPostMessageServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        if (i == 1) {
            WatchlistViewModel watchlistViewModel2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (watchlistViewModel2 != null) {
                int i5 = IPostMessageServiceDefault + 27;
                IEngagementSignalsCallbackStub = i5 % 128;
                int i6 = i5 % 2;
                watchlistViewModel2.ICustomTabsServiceDefault();
            }
        } else if (i == 2) {
            WatchlistViewModel watchlistViewModel3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (watchlistViewModel3 != null) {
                watchlistViewModel3.ICustomTabsCallbackStubProxy();
                return;
            }
        } else if (i == 3 && (watchlistViewModel = this.WakelockPlusApiCompanionExternalSyntheticLambda1) != null) {
            watchlistViewModel.IEngagementSignalsCallbackDefault();
            return;
        }
        int i7 = IPostMessageServiceDefault + 19;
        IEngagementSignalsCallbackStub = i7 % 128;
        int i8 = i7 % 2;
    }
}
