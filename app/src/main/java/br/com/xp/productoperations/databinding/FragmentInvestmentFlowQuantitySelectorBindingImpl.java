package br.com.xp.productoperations.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.MutableLiveData;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xp.components.OrderHeader;
import br.com.xp.components.XPAmountView;
import br.com.xp.components.XPNotify;
import br.com.xp.productoperations.BR;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorViewModel;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentInvestmentFlowQuantitySelectorBindingImpl extends FragmentInvestmentFlowQuantitySelectorBinding {
    private static int ArtificialStackFrames = 0;
    private static final SparseIntArray ToggleMessageCompanion;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long WakelockPlusApi;
    private final CoordinatorLayout WakelockPlusApiCodec;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.RemoteActionCompatParcelizer, 2);
        sparseIntArray.put(R.id.INotificationSideChannel_Parcel, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26, 4);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceStub, 5);
        sparseIntArray.put(R.id.MediaDescriptionCompatApi23Impl, 6);
        int i = ArtificialStackFrames + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public FragmentInvestmentFlowQuantitySelectorBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, WakelockPlusApiCompanion, ToggleMessageCompanion));
    }

    private FragmentInvestmentFlowQuantitySelectorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[5], (XPNotify) objArr[3], (OrderHeader) objArr[2], (PortfolioRiskBottomSheetView) objArr[1], (XPAmountView) objArr[4], (SomaButton) objArr[6]);
        this.WakelockPlusApi = -1L;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.WakelockPlusApiCodec = coordinatorLayout;
        coordinatorLayout.setTag(null);
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 16 / 0;
            if (BR.IsEnabledMessageCompanion != i) {
                return false;
            }
        } else if (BR.IsEnabledMessageCompanion != i) {
            return false;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        ColorUtilsCompanion((QuantitySelectorViewModel) obj);
        return true;
    }

    @Override // br.com.xp.productoperations.databinding.FragmentInvestmentFlowQuantitySelectorBinding
    public final void ColorUtilsCompanion(QuantitySelectorViewModel quantitySelectorViewModel) {
        this.ColorUtils = quantitySelectorViewModel;
        synchronized (this) {
            this.WakelockPlusApi |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            obj2.hashCode();
            throw null;
        }
        if (i != 0) {
            return false;
        }
        boolean zColorUtils = ColorUtils(i2);
        int i5 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return zColorUtils;
        }
        obj2.hashCode();
        throw null;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 1;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        boolean zSafeUnbox;
        synchronized (this) {
            j = this.WakelockPlusApi;
            this.WakelockPlusApi = 0L;
        }
        QuantitySelectorViewModel quantitySelectorViewModel = this.ColorUtils;
        long j2 = j & 7;
        if (j2 != 0) {
            MutableLiveData mutableLiveData = quantitySelectorViewModel != null ? (MutableLiveData) QuantitySelectorViewModel.ColorUtilsCompanion(-1552539453, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{quantitySelectorViewModel}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 1552539453) : null;
            updateLiveDataRegistration(0, mutableLiveData);
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
        } else {
            zSafeUnbox = false;
        }
        if (j2 != 0) {
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1058059904, new Object[]{this.IsEnabledMessage, Boolean.valueOf(zSafeUnbox)}, 1058059905, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        }
    }
}
