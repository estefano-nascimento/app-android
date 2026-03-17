package br.com.xpinc.stock.trading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.trading.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStepper;
import br.com.xpinc.stock.widget.xpviewcomponents.XPTwoTextButtonView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnlock;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityStockTurboTradingBindingImpl extends ActivityStockTurboTradingBinding {
    private static final ViewDataBinding.IncludedLayouts ICustomTabsCallback_Parcel = null;
    private static final SparseIntArray ICustomTabsServiceDefault;
    private static int ICustomTabsServiceStubProxy = 1;
    private static int ICustomTabsService_Parcel = 0;
    private static int IEngagementSignalsCallback = 0;
    private static int IPostMessageService = 1;
    private long ICustomTabsServiceStub;
    private final ConstraintLayout IEngagementSignalsCallbackDefault;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ICustomTabsServiceDefault = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 1);
        sparseIntArray.put(R.id.ICustomTabsCallback, 2);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 3);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 4);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 5);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 6);
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 7);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 8);
        sparseIntArray.put(R.id.WakelockPlusApi, 9);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 10);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 11);
        sparseIntArray.put(R.id.ITrustedWebActivityCallback, 12);
        sparseIntArray.put(R.id.ICustomTabsService, 13);
        sparseIntArray.put(R.id.ICustomTabsService_Parcel, 14);
        sparseIntArray.put(R.id.ToggleMessage, 15);
        sparseIntArray.put(R.id.ICustomTabsServiceStub, 16);
        sparseIntArray.put(R.id.Messages_gKt, 17);
        sparseIntArray.put(R.id.ICustomTabsServiceStubProxy, 18);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackDefault, 19);
        sparseIntArray.put(R.id._CREATION, 20);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 21);
        sparseIntArray.put(R.id.ColorUtils, 22);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 23);
        int i = ICustomTabsServiceStubProxy + 55;
        IEngagementSignalsCallback = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivityStockTurboTradingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 24, ICustomTabsCallback_Parcel, ICustomTabsServiceDefault));
    }

    private ActivityStockTurboTradingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[22], (XPTwoTextButtonView) objArr[17], (SomaButton) objArr[15], (FrameLayout) objArr[9], (FrameLayout) objArr[10], (FrameLayout) objArr[11], (LinearLayout) objArr[8], (SomaXpFeedbackMessageView) objArr[21], (ConstraintLayout) objArr[20], (FrameLayout) objArr[2], (ImageView) objArr[6], (XPStatusView) objArr[3], (LinkText) objArr[13], (ConstraintLayout) objArr[4], (XPProgressView) objArr[23], (XPStepper) objArr[14], (SomaButton) objArr[16], (NestedScrollView) objArr[7], (XPTwoTextButtonView) objArr[18], (LinkText) objArr[5], (SomaToolbar) objArr[1], (ConstraintLayout) objArr[12], (XPUnlock) objArr[19]);
        this.ICustomTabsServiceStub = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.IEngagementSignalsCallbackDefault = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsServiceStub = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsServiceStub != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ICustomTabsServiceStub = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IPostMessageService + 73;
        int i4 = i3 % 128;
        ICustomTabsService_Parcel = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 13;
        IPostMessageService = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsService_Parcel + 83;
        int i5 = i4 % 128;
        IPostMessageService = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 99;
        ICustomTabsService_Parcel = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
