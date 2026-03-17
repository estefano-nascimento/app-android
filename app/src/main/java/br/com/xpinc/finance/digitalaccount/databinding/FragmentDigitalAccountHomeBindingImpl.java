package br.com.xpinc.finance.digitalaccount.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.digitalaccount.BR;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.generated.callback.OnClickListener;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeViewModel;
import br.com.xpinc.financecomponenents.balanceWidget.FinanceXpBalanceCardView;
import br.com.xpinc.financecomponenents.cell.FinanceBalanceWidgetView;
import br.com.xpinc.financecomponenents.databinding.SkeletonHomeBinding;
import br.com.xpinc.mobile.soma.bannerview.SomaXpBannerButtonView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.widgets.pulltorefresh.SomaXpProgressPullToRefreshView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.shortcuts.sm.SomaShortcutSM;
import com.xpinc.soma.toggles.SomaEyeToggle;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentDigitalAccountHomeBindingImpl extends FragmentDigitalAccountHomeBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts ICustomTabsCallbackDefault = null;
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceStubProxy = 1;
    private static int ICustomTabsService_Parcel = 0;
    private static int IEngagementSignalsCallbackDefault = 1;
    private static final SparseIntArray _BOUNDARY;
    private final View.OnClickListener ICustomTabsCallback;
    private long ICustomTabsCallbackStub;
    private final SomaTextView ICustomTabsCallbackStubProxy;
    private final SkeletonHomeBinding ICustomTabsService;
    private final SomaTextView ICustomTabsServiceDefault;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        _BOUNDARY = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 8);
        sparseIntArray.put(R.id.IPostMessageService_Parcel, 9);
        sparseIntArray.put(R.id.ToggleMessage, 10);
        sparseIntArray.put(R.id.ICustomTabsServiceStub, 11);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 12);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 13);
        sparseIntArray.put(R.id.IPostMessageServiceStub, 14);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 15);
        sparseIntArray.put(R.id.ICustomTabsServiceStubProxy, 16);
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 17);
        sparseIntArray.put(R.id.WakelockPlusApi, 18);
        int i = IEngagementSignalsCallbackDefault + 93;
        ICustomTabsCallback_Parcel = i % 128;
        if (i % 2 != 0) {
            int i2 = 70 / 0;
        }
    }

    public FragmentDigitalAccountHomeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 19, ICustomTabsCallbackDefault, _BOUNDARY));
    }

    private FragmentDigitalAccountHomeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        SkeletonHomeBinding skeletonHomeBindingColorUtilsCompanion;
        super(dataBindingComponent, view, (ConstraintLayout) objArr[3], (SomaXpErrorView) objArr[18], (SomaEyeToggle) objArr[10], (FinanceBalanceWidgetView) objArr[15], (NestedScrollView) objArr[12], (SomaXpProgressPullToRefreshView) objArr[11], (RecyclerView) objArr[16], (RelativeLayout) objArr[8], (SomaButton) objArr[6], (SomaShortcutSM) objArr[1], (SomaDialog) objArr[13], (LinkText) objArr[2], (SomaXpBannerButtonView) objArr[17], (FinanceXpBalanceCardView) objArr[14], (SomaToolbar) objArr[9], (ViewFlipper) objArr[0]);
        this.ICustomTabsCallbackStub = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        Object obj = objArr[7];
        if (obj != null) {
            skeletonHomeBindingColorUtilsCompanion = SkeletonHomeBinding.ColorUtilsCompanion((View) obj);
            int i = ICustomTabsService_Parcel + 91;
            ICustomTabsServiceStubProxy = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        } else {
            int i4 = ICustomTabsServiceStubProxy + 99;
            ICustomTabsService_Parcel = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            skeletonHomeBindingColorUtilsCompanion = null;
        }
        this.ICustomTabsService = skeletonHomeBindingColorUtilsCompanion;
        SomaTextView somaTextView = (SomaTextView) objArr[4];
        this.ICustomTabsCallbackStubProxy = somaTextView;
        somaTextView.setTag(null);
        SomaTextView somaTextView2 = (SomaTextView) objArr[5];
        this.ICustomTabsServiceDefault = somaTextView2;
        somaTextView2.setTag(null);
        this.ToggleMessage.setTag(null);
        this.WakelockPlusApiCompanioncodec2.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        this.CoroutineDebuggingKt.setTag(null);
        setRootTag(view);
        this.ICustomTabsCallback = new OnClickListener(this);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallbackStub = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallbackStub != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 55;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = BR.IsEnabledMessage;
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (BR.IsEnabledMessage != i) {
            return false;
        }
        ColorUtils((DigitalAccountHomeViewModel) obj);
        int i5 = ICustomTabsServiceStubProxy + 45;
        ICustomTabsService_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.finance.digitalaccount.databinding.FragmentDigitalAccountHomeBinding
    public final void ColorUtils(DigitalAccountHomeViewModel digitalAccountHomeViewModel) {
        this.ColorUtilsCompanion = digitalAccountHomeViewModel;
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 32;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return FlutterError(i2);
        }
        int i4 = ICustomTabsService_Parcel + 81;
        int i5 = i4 % 128;
        ICustomTabsServiceStubProxy = i5;
        if (i4 % 2 != 0 ? i == 1 : i == 0) {
            return ColorUtilsCompanion(i2);
        }
        if (i == 2) {
            return ColorUtils(i2);
        }
        int i6 = i5 + 47;
        ICustomTabsService_Parcel = i6 % 128;
        if (i6 % 2 == 0 ? i != 3 : i != 4) {
            if (i != 4) {
                return false;
            }
            return IsEnabledMessage(i2);
        }
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
        int i7 = ICustomTabsService_Parcel + 93;
        ICustomTabsServiceStubProxy = i7 % 128;
        int i8 = i7 % 2;
        return zIsEnabledMessageCompanion;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 1;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 2;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 4;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 8;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 16;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[PHI: r2
      0x004f: PHI (r2v4 long) = (r2v0 long), (r2v18 long) binds: [B:9:0x0022, B:23:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080 A[PHI: r2
      0x0080: PHI (r2v6 long) = (r2v5 long), (r2v16 long) binds: [B:27:0x0055, B:41:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3 A[PHI: r2
      0x00b3: PHI (r2v8 long) = (r2v7 long), (r2v14 long) binds: [B:45:0x0085, B:59:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1 A[PHI: r2
      0x00e1: PHI (r2v10 long) = (r2v9 long), (r2v12 long) binds: [B:63:0x00b8, B:77:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.databinding.FragmentDigitalAccountHomeBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.finance.digitalaccount.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsService_Parcel + 1;
        ICustomTabsServiceStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            DigitalAccountHomeViewModel digitalAccountHomeViewModel = this.ColorUtilsCompanion;
            if (digitalAccountHomeViewModel != null) {
                int i3 = ICustomTabsServiceStubProxy + 69;
                ICustomTabsService_Parcel = i3 % 128;
                int i4 = i3 % 2;
                digitalAccountHomeViewModel.ICustomTabsCallback_Parcel();
                if (i4 != 0) {
                    throw null;
                }
            }
            int i5 = ICustomTabsServiceStubProxy + 45;
            ICustomTabsService_Parcel = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            return;
        }
        DigitalAccountHomeViewModel digitalAccountHomeViewModel2 = this.ColorUtilsCompanion;
        throw null;
    }
}
