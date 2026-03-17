package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.cell.FinanceCellBetweenMyXpAccountsView;
import br.com.xpinc.financeui.bankcontacts.contacts.BR;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import br.com.xpinc.financeui.bankcontacts.contacts.generated.callback.OnClickListener;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.BankContactsViewModel;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.google.android.material.appbar.AppBarLayout;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityBankContactsBindingImpl extends ActivityBankContactsBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsService;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private final View.OnClickListener ICustomTabsCallback;
    private final CoordinatorLayout ICustomTabsCallbackDefault;
    private long _BOUNDARY;
    private Function0Impl _CREATION;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 5);
        sparseIntArray.put(R.id._BOUNDARY, 6);
        sparseIntArray.put(R.id._CREATION, 7);
        sparseIntArray.put(R.id.WakelockPlusApi, 8);
        sparseIntArray.put(R.id.FlutterError, 9);
        sparseIntArray.put(R.id.ArtificialStackFrames, 10);
        sparseIntArray.put(R.id.IsEnabledMessage, 11);
        sparseIntArray.put(R.id.Messages_gKt, 12);
        int i = ICustomTabsCallback_Parcel + 99;
        CoroutineDebuggingKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ActivityBankContactsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, WakelockPlusApiCompanionExternalSyntheticLambda1, WakelockPlusApiCompanioncodec2));
    }

    private ActivityBankContactsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (AppBarLayout) objArr[5], (SomaXpErrorView) objArr[4], (LinearLayout) objArr[9], (SomaXpSimpleFilterView) objArr[11], (FinanceCellBetweenMyXpAccountsView) objArr[2], (RecyclerView) objArr[12], (RecyclerView) objArr[8], (SomaTextView) objArr[10], (SomaTextView) objArr[1], (SomaToolbar) objArr[7], (ViewFlipper) objArr[3], (LinearLayout) objArr[6]);
        this._BOUNDARY = -1L;
        this.ColorUtilsCompanion.setTag(null);
        this.ColorUtils.setTag(null);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.ICustomTabsCallbackDefault = coordinatorLayout;
        coordinatorLayout.setTag(null);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
        setRootTag(view);
        this.ICustomTabsCallback = new OnClickListener(this);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this._BOUNDARY = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this._BOUNDARY != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStubProxy + 67;
        ICustomTabsService = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.ColorUtilsCompanion != i) {
                return false;
            }
            int i4 = ICustomTabsService + 63;
            ICustomTabsCallbackStubProxy = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessage((BankContactsViewModel) obj);
            return true;
        }
        int i6 = BR.ColorUtilsCompanion;
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBinding
    public final void IsEnabledMessage(BankContactsViewModel bankContactsViewModel) {
        this.ToggleMessage = bankContactsViewModel;
        synchronized (this) {
            this._BOUNDARY |= 8;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
        super.requestRebind();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        r1 = r1 + 77;
        br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.ICustomTabsService = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if ((r1 % 2) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r5 == 5) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if (r5 == 2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0029, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
    
        r6 = (br.com.xpinc.mobile.commons.livedata.SingleLiveEvent) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        return FlutterError(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0031, code lost:
    
        r6 = (br.com.xpinc.mobile.commons.livedata.SingleLiveEvent) r6;
        r5 = IsEnabledMessage(r7);
        r6 = br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.ICustomTabsCallbackStubProxy + 33;
        br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.ICustomTabsService = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        r6 = (androidx.view.MutableLiveData) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        return ColorUtilsCompanion(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r5 == 1) goto L19;
     */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onFieldChange(int r5, java.lang.Object r6, int r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.ICustomTabsCallbackStubProxy
            int r2 = r1 + 107
            int r3 = r2 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.ICustomTabsService = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L15
            r2 = 37
            int r2 = r2 / r3
            if (r5 == 0) goto L41
            goto L17
        L15:
            if (r5 == 0) goto L41
        L17:
            r2 = 1
            if (r5 == r2) goto L31
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.ICustomTabsService = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L27
            r0 = 5
            if (r5 == r0) goto L2a
            goto L29
        L27:
            if (r5 == r0) goto L2a
        L29:
            return r3
        L2a:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r6 = (br.com.xpinc.mobile.commons.livedata.SingleLiveEvent) r6
            boolean r5 = r4.FlutterError(r7)
            return r5
        L31:
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r6 = (br.com.xpinc.mobile.commons.livedata.SingleLiveEvent) r6
            boolean r5 = r4.IsEnabledMessage(r7)
            int r6 = br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.ICustomTabsCallbackStubProxy
            int r6 = r6 + 33
            int r7 = r6 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.ICustomTabsService = r7
            int r6 = r6 % r0
            return r5
        L41:
            androidx.lifecycle.MutableLiveData r6 = (androidx.view.MutableLiveData) r6
            boolean r5 = r4.ColorUtilsCompanion(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.onFieldChange(int, java.lang.Object, int):boolean");
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this._BOUNDARY |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this._BOUNDARY |= 2;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this._BOUNDARY |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006c A[PHI: r15
      0x006c: PHI (r15v2 boolean) = (r15v0 boolean), (r15v4 boolean) binds: [B:17:0x003c, B:28:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a0  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactsBindingImpl.executeBindings():void");
    }

    public static class Function0Impl implements Function0<Unit> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private BankContactsViewModel IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Unit invoke() {
            Unit unitIsEnabledMessageCompanion;
            int i = 2 % 2;
            int i2 = FlutterError + 9;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i3 = 96 / 0;
            } else {
                unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            }
            int i4 = IsEnabledMessage + 57;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return unitIsEnabledMessageCompanion;
        }

        private Unit IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessageCompanion._BOUNDARY();
                return null;
            }
            this.IsEnabledMessageCompanion._BOUNDARY();
            throw null;
        }

        public final Function0Impl FlutterError(BankContactsViewModel bankContactsViewModel) {
            int i = 2 % 2;
            this.IsEnabledMessageCompanion = bankContactsViewModel;
            if (bankContactsViewModel != null) {
                return this;
            }
            int i2 = FlutterError;
            int i3 = i2 + 31;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 51;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return null;
        }
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.generated.callback.OnClickListener.Listener
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        BankContactsViewModel bankContactsViewModel = this.ToggleMessage;
        if (bankContactsViewModel != null) {
            int i2 = ICustomTabsCallbackStubProxy + 3;
            ICustomTabsService = i2 % 128;
            int i3 = i2 % 2;
            bankContactsViewModel._BOUNDARY();
        }
        int i4 = ICustomTabsCallbackStubProxy + 67;
        ICustomTabsService = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
