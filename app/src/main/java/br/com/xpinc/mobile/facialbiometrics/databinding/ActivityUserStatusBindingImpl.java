package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LiveData;
import br.com.xpinc.mobile.facialbiometrics.BR;
import br.com.xpinc.mobile.facialbiometrics.R;
import br.com.xpinc.mobile.facialbiometrics.shared.bindadapter.ViewFlipperBindingAdapter;
import br.com.xpinc.mobile.facialbiometrics.userstatus.viewmodel.UserStatusViewModel;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityUserStatusBindingImpl extends ActivityUserStatusBinding {
    private static final ViewDataBinding.IncludedLayouts ICustomTabsCallbackStub = null;
    private static final SparseIntArray ICustomTabsServiceDefault;
    private static int ICustomTabsServiceStub = 0;
    private static int ICustomTabsServiceStubProxy = 0;
    private static int IEngagementSignalsCallback = 1;
    private static int IEngagementSignalsCallbackDefault = 1;
    private final ConstraintLayout ICustomTabsCallbackStubProxy;
    private final ViewFlipper ICustomTabsCallback_Parcel;
    private long ICustomTabsService;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ICustomTabsServiceDefault = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 2);
        sparseIntArray.put(R.id.ICustomTabsService, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 4);
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 5);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 6);
        sparseIntArray.put(R.id.ArtificialStackFrames, 7);
        sparseIntArray.put(R.id.ICustomTabsServiceStub, 8);
        sparseIntArray.put(R.id._CREATION, 9);
        sparseIntArray.put(R.id.Messages_gKt, 10);
        sparseIntArray.put(R.id.IsEnabledMessage, 11);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 12);
        sparseIntArray.put(R.id.ColorUtils, 13);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 14);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 15);
        sparseIntArray.put(R.id.ToggleMessage, 16);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 17);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 18);
        sparseIntArray.put(R.id.ICustomTabsCallback, 19);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 20);
        int i = IEngagementSignalsCallbackDefault + 115;
        ICustomTabsServiceStub = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ActivityUserStatusBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 21, ICustomTabsCallbackStub, ICustomTabsServiceDefault));
    }

    private ActivityUserStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaDialog) objArr[11], (SomaDialog) objArr[12], (SomaDialog) objArr[13], (LinkText) objArr[14], (SomaFeedback) objArr[4], (SomaFeedback) objArr[10], (SomaFeedback) objArr[16], (SomaFeedback) objArr[20], (SomaFeedback) objArr[18], (SomaFeedback) objArr[7], (LinearLayout) objArr[9], (LinearLayout) objArr[19], (LinearLayout) objArr[15], (LinearLayout) objArr[17], (LinearLayout) objArr[6], (LinearLayout) objArr[3], (SomaDialog) objArr[8], (SomaDialog) objArr[5], (SomaToolbar) objArr[2]);
        this.ICustomTabsService = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ICustomTabsCallbackStubProxy = constraintLayout;
        constraintLayout.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.ICustomTabsCallback_Parcel = viewFlipper;
        viewFlipper.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsService = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsService != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback + 103;
        ICustomTabsServiceStubProxy = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessageCompanion == i) {
            int i5 = IEngagementSignalsCallback + 99;
            ICustomTabsServiceStubProxy = i5 % 128;
            int i6 = i5 % 2;
            z = true;
            FlutterError((UserStatusViewModel) obj);
        } else {
            int i7 = IEngagementSignalsCallback + 97;
            ICustomTabsServiceStubProxy = i7 % 128;
            int i8 = i7 % 2;
            z = false;
        }
        int i9 = ICustomTabsServiceStubProxy + 19;
        IEngagementSignalsCallback = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 55 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.databinding.ActivityUserStatusBinding
    public final void FlutterError(UserStatusViewModel userStatusViewModel) {
        this._CREATION = userStatusViewModel;
        synchronized (this) {
            this.ICustomTabsService |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = IEngagementSignalsCallback + 109;
        int i5 = i4 % 128;
        ICustomTabsServiceStubProxy = i5;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        int i6 = i5 + 115;
        IEngagementSignalsCallback = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsService |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ICustomTabsService;
            this.ICustomTabsService = 0L;
        }
        UserStatusViewModel userStatusViewModel = this._CREATION;
        long j2 = j & 7;
        int iSafeUnbox = 0;
        if (j2 != 0) {
            LiveData<Integer> liveDataIsEnabledMessage = userStatusViewModel != null ? userStatusViewModel.IsEnabledMessage() : null;
            updateLiveDataRegistration(0, liveDataIsEnabledMessage);
            iSafeUnbox = ViewDataBinding.safeUnbox(liveDataIsEnabledMessage != null ? liveDataIsEnabledMessage.getValue() : null);
        }
        if (j2 != 0) {
            ViewFlipperBindingAdapter.IsEnabledMessageCompanion(this.ICustomTabsCallback_Parcel, iSafeUnbox);
        }
    }
}
