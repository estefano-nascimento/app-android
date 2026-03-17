package br.com.xpinc.financeui.bankcontacts.contacts.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financeui.bankcontacts.contacts.BR;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.BankContactDetailViewModel;
import br.com.xpinc.mobile.commons.bindingadapters.CoreBindingAdapters;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityBankContactDetailBindingImpl extends ActivityBankContactDetailBinding {
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 2);
        sparseIntArray.put(R.id._CREATION, 3);
        sparseIntArray.put(R.id.ToggleMessage, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 5);
        int i = WakelockPlusApiCompanioncodec2 + 9;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public ActivityBankContactDetailBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessageCompanion, WakelockPlusApi));
    }

    private ActivityBankContactDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[1], (ConstraintLayout) objArr[2], (RecyclerView) objArr[4], (SomaXpFeedbackMessageView) objArr[5], (SomaToolbar) objArr[3], (ViewFlipper) objArr[0]);
        this.ToggleMessage = -1L;
        this.ColorUtils.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        if (BR.ColorUtilsCompanion == i) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessage((BankContactDetailViewModel) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.contacts.databinding.ActivityBankContactDetailBinding
    public final void IsEnabledMessage(BankContactDetailViewModel bankContactDetailViewModel) {
        this.IsEnabledMessageCompanion = bankContactDetailViewModel;
        synchronized (this) {
            this.ToggleMessage |= 2;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i != 0) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 79;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            return i4 % 2 != 0;
        }
        boolean zFlutterError = FlutterError(i2);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return zFlutterError;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        BankContactDetailViewModel bankContactDetailViewModel = this.IsEnabledMessageCompanion;
        long j2 = j & 7;
        Boolean value = null;
        if (j2 != 0) {
            SingleLiveEvent<Boolean> singleLiveEventColorUtils = bankContactDetailViewModel != null ? bankContactDetailViewModel.ColorUtils() : null;
            updateLiveDataRegistration(0, singleLiveEventColorUtils);
            if (singleLiveEventColorUtils != null) {
                value = singleLiveEventColorUtils.getValue();
            }
        }
        if (j2 != 0) {
            CoreBindingAdapters.FlutterError(this.ColorUtils, value);
        }
    }
}
