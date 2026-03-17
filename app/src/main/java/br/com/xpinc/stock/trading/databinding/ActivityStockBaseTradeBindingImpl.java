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
import br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPProgressView;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toggles.SomaSwitchText;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityStockBaseTradeBindingImpl extends ActivityStockBaseTradeBinding {
    private static final ViewDataBinding.IncludedLayouts ICustomTabsCallbackStub = null;
    private static final SparseIntArray ICustomTabsCallback_Parcel;
    private static int ICustomTabsServiceStub = 1;
    private static int ICustomTabsServiceStubProxy = 0;
    private static int IEngagementSignalsCallback = 0;
    private static int IEngagementSignalsCallbackDefault = 1;
    private long ICustomTabsCallbackStubProxy;
    private final ConstraintLayout ICustomTabsService_Parcel;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ICustomTabsCallback_Parcel = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 1);
        sparseIntArray.put(R.id.ICustomTabsCallback, 2);
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 4);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 5);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStubProxy, 6);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 7);
        sparseIntArray.put(R.id.IPostMessageServiceStub, 8);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 9);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 10);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 11);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 12);
        sparseIntArray.put(R.id.IPostMessageService, 13);
        sparseIntArray.put(R.id._BOUNDARY, 14);
        sparseIntArray.put(R.id.WakelockPlusApi, 15);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 16);
        sparseIntArray.put(R.id.ArtificialStackFrames, 17);
        sparseIntArray.put(R.id._CREATION, 18);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 19);
        sparseIntArray.put(R.id.ColorUtils, 20);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 21);
        sparseIntArray.put(R.id.IsEnabledMessage, 22);
        int i = ICustomTabsServiceStubProxy + 95;
        IEngagementSignalsCallbackDefault = i % 128;
        int i2 = i % 2;
    }

    public ActivityStockBaseTradeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 23, ICustomTabsCallbackStub, ICustomTabsCallback_Parcel));
    }

    private ActivityStockBaseTradeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[22], (SomaButton) objArr[20], (FrameLayout) objArr[15], (FrameLayout) objArr[16], (FrameLayout) objArr[12], (FrameLayout) objArr[17], (FrameLayout) objArr[9], (FrameLayout) objArr[10], (LinearLayout) objArr[4], (SomaXpFeedbackMessageView) objArr[19], (ConstraintLayout) objArr[18], (FrameLayout) objArr[2], (ImageView) objArr[14], (XPStatusView) objArr[5], (XPProgressView) objArr[21], (NestedScrollView) objArr[3], (View) objArr[11], (SomaSwitchText) objArr[6], (SomaTextView) objArr[13], (SomaTextView) objArr[7], (SomaToolbar) objArr[1], (InputBottomSheetOptionsView) objArr[8]);
        this.ICustomTabsCallbackStubProxy = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ICustomTabsService_Parcel = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallbackStubProxy = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallbackStubProxy != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ICustomTabsCallbackStubProxy = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallback;
        int i4 = i3 + 29;
        ICustomTabsServiceStub = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 77;
        ICustomTabsServiceStub = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsServiceStub + 71;
        int i5 = i4 % 128;
        IEngagementSignalsCallback = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 49;
        ICustomTabsServiceStub = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 95 / 0;
        }
        return false;
    }
}
