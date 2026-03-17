package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R;
import br.com.xpinc.financecomponenents.cell.futureinformation.FinanceFutureInformationView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.sheetaction.ActionSheetView;
import br.com.xpinc.mobile.soma.sheetaction.ActionView;
import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView;
import com.xpinc.soma.banners.image.SomaBannerImage;
import com.xpinc.soma.cards.SomaCardBankInfo;
import com.xpinc.soma.toggles.SomaEyeToggle;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentInvestmentAccountHomeWithoutActivationBindingImpl extends FragmentInvestmentAccountHomeWithoutActivationBinding {
    private static final SparseIntArray ICustomTabsServiceStub;
    private static final ViewDataBinding.IncludedLayouts IEngagementSignalsCallbackDefault = null;
    private static int IEngagementSignalsCallbackStub = 1;
    private static int IEngagementSignalsCallback_Parcel = 1;
    private static int IPostMessageService;
    private static int IPostMessageServiceDefault;
    private long ICustomTabsService_Parcel;
    private final LinearLayout IEngagementSignalsCallback;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ICustomTabsServiceStub = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 2);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 3);
        sparseIntArray.put(R.id.ToggleMessage, 4);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 5);
        sparseIntArray.put(R.id.ArtificialStackFrames, 6);
        sparseIntArray.put(R.id.IsEnabledMessage, 7);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 8);
        sparseIntArray.put(R.id._CREATION, 9);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 10);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 11);
        sparseIntArray.put(R.id.Messages_gKt, 12);
        sparseIntArray.put(R.id.WakelockPlusApi, 13);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 14);
        sparseIntArray.put(R.id.ICustomTabsService, 15);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 16);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 17);
        sparseIntArray.put(R.id.FlutterError, 18);
        sparseIntArray.put(R.id.ICustomTabsCallback, 19);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 20);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 21);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 22);
        sparseIntArray.put(R.id._BOUNDARY, 23);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 24);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 25);
        sparseIntArray.put(R.id.ColorUtils, 26);
        int i = IPostMessageServiceDefault + 59;
        IEngagementSignalsCallback_Parcel = i % 128;
        if (i % 2 == 0) {
            int i2 = 4 / 0;
        }
    }

    public FragmentInvestmentAccountHomeWithoutActivationBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 27, IEngagementSignalsCallbackDefault, ICustomTabsServiceStub));
    }

    private FragmentInvestmentAccountHomeWithoutActivationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ActionSheetView) objArr[25], (ActionView) objArr[18], (SomaCardBankInfo) objArr[22], (LinearLayout) objArr[7], (SomaXpErrorView) objArr[26], (SomaEyeToggle) objArr[4], (FinanceFutureInformationView) objArr[13], (SomaHideableTextView) objArr[12], (ImageView) objArr[16], (LinearLayout) objArr[17], (LinearLayout) objArr[14], (NestedScrollView) objArr[6], (RecyclerView) objArr[20], (RelativeLayout) objArr[2], (SomaBannerImage) objArr[8], (SomaBannerImage) objArr[23], (SomaTextView) objArr[9], (SomaTextView) objArr[19], (SomaTextView) objArr[24], (SomaHideableTextView) objArr[10], (SomaTextView) objArr[21], (SomaTextView) objArr[11], (SomaTextView) objArr[15], (SomaXpProgressPullToRefreshView) objArr[5], (SomaToolbar) objArr[3], (ViewFlipper) objArr[1]);
        this.ICustomTabsService_Parcel = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.IEngagementSignalsCallback = linearLayout;
        linearLayout.setTag(null);
        this.ICustomTabsServiceStubProxy.setTag(null);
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
        int i3 = IPostMessageService;
        int i4 = i3 + 63;
        IEngagementSignalsCallbackStub = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 29;
        IEngagementSignalsCallbackStub = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = IPostMessageService + 33;
        int i5 = i4 % 128;
        IEngagementSignalsCallbackStub = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 85;
        IPostMessageService = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
