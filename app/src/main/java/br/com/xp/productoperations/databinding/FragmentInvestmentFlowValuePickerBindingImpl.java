package br.com.xp.productoperations.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.MutableLiveData;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xp.components.OrderHeader;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.productoperations.BR;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerViewModel;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentInvestmentFlowValuePickerBindingImpl extends FragmentInvestmentFlowValuePickerBinding {
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault = 0;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanioncodec2 = null;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;
    private long WakelockPlusApiCodec;
    private final CoordinatorLayout WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda1 = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityService_Parcel, 2);
        sparseIntArray.put(R.id.read, 3);
        sparseIntArray.put(R.id.FlutterError, 4);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 5);
        sparseIntArray.put(R.id.IPostMessageService, 6);
        sparseIntArray.put(R.id.INotificationSideChannelDefault, 7);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi26, 8);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 9);
        sparseIntArray.put(R.id.MediaDescriptionCompatBuilder, 10);
        int i = ICustomTabsCallback + 7;
        ICustomTabsCallbackDefault = i % 128;
        int i2 = i % 2;
    }

    public FragmentInvestmentFlowValuePickerBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, WakelockPlusApiCompanioncodec2, WakelockPlusApiCompanionExternalSyntheticLambda1));
    }

    private FragmentInvestmentFlowValuePickerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPValueSelectorView) objArr[4], (FrameLayout) objArr[9], (LinearLayout) objArr[5], (SomaDialog) objArr[6], (LinearLayout) objArr[7], (LinearLayout) objArr[2], (OrderHeader) objArr[3], (PortfolioRiskBottomSheetView) objArr[1], (TextView) objArr[8], (SomaButton) objArr[10]);
        this.WakelockPlusApiCodec = -1L;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = coordinatorLayout;
        coordinatorLayout.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCodec != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _CREATION + 35;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessageCompanion != i) {
            return false;
        }
        IsEnabledMessage((ValuePickerViewModel) obj);
        int i5 = _BOUNDARY + 97;
        _CREATION = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 % 2;
        }
        return true;
    }

    @Override // br.com.xp.productoperations.databinding.FragmentInvestmentFlowValuePickerBinding
    public final void IsEnabledMessage(ValuePickerViewModel valuePickerViewModel) {
        this.Messages_gKt = valuePickerViewModel;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        int i4 = _BOUNDARY + 91;
        int i5 = i4 % 128;
        _CREATION = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 11;
        _BOUNDARY = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCodec |= 1;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        boolean zSafeUnbox;
        synchronized (this) {
            j = this.WakelockPlusApiCodec;
            this.WakelockPlusApiCodec = 0L;
        }
        ValuePickerViewModel valuePickerViewModel = this.Messages_gKt;
        long j2 = j & 7;
        if (j2 != 0) {
            MutableLiveData mutableLiveData = valuePickerViewModel != null ? (MutableLiveData) ValuePickerViewModel.IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{valuePickerViewModel}, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 1954261567, -1954261566, PdfViewerRepositoryImpl.FlutterError()) : null;
            updateLiveDataRegistration(0, mutableLiveData);
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? (Boolean) mutableLiveData.getValue() : null);
        } else {
            zSafeUnbox = false;
        }
        if (j2 != 0) {
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1058059904, new Object[]{this.ToggleMessageCompanion, Boolean.valueOf(zSafeUnbox)}, 1058059905, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        }
    }
}
