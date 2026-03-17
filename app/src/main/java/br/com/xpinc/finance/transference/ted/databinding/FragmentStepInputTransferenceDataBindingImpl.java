package br.com.xpinc.finance.transference.ted.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ted.BR;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataStepViewModel;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.textfield.SomaAutoCompleteTextView;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputDropdown;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaSwitch;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStepInputTransferenceDataBindingImpl extends FragmentStepInputTransferenceDataBinding {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsService;
    private static final ViewDataBinding.IncludedLayouts _BOUNDARY = null;
    private static final SparseIntArray _CREATION;
    private long ICustomTabsCallbackDefault;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        _CREATION = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 6);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 7);
        sparseIntArray.put(R.id.FlutterError, 8);
        sparseIntArray.put(R.id.ICustomTabsServiceStub, 9);
        sparseIntArray.put(R.id.Messages_gKt, 10);
        sparseIntArray.put(R.id.WakelockPlusApi, 11);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 12);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 13);
        int i = ICustomTabsCallback + 105;
        CoroutineDebuggingKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FragmentStepInputTransferenceDataBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 14, _BOUNDARY, _CREATION));
    }

    private FragmentStepInputTransferenceDataBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[5], (SomaInputDropdown) objArr[6], (SomaAutoCompleteTextView) objArr[1], (SomaEditText) objArr[2], (SomaEditText) objArr[8], (SomaEditText) objArr[10], (SomaEditText) objArr[11], (SomaXpErrorView) objArr[13], (SomaSwitch) objArr[12], (SomaInputLayout) objArr[9], (SomaInputLayout) objArr[7], (SomaInputLayout) objArr[3], (SomaInputLayout) objArr[4], (ViewFlipper) objArr[0]);
        this.ICustomTabsCallbackDefault = -1L;
        this.ColorUtils.setTag(null);
        this.FlutterError.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        this.WakelockPlusApiCompanioncodec2.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallbackDefault = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallbackDefault != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        if (BR.IsEnabledMessageCompanion == i) {
            int i3 = ICustomTabsCallbackStub + 95;
            ICustomTabsService = i3 % 128;
            int i4 = i3 % 2;
            z = true;
            IsEnabledMessageCompanion((StepInputTransferenceDataStepViewModel) obj);
        } else {
            z = false;
        }
        int i5 = ICustomTabsService + 93;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceDataBinding
    public final void IsEnabledMessageCompanion(StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel) {
        this.Messages_gKt = stepInputTransferenceDataStepViewModel;
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 8;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackStub;
        int i5 = i4 + 53;
        ICustomTabsService = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
        if (i == 0) {
            return IsEnabledMessage(i2);
        }
        int i6 = i4 + 61;
        int i7 = i6 % 128;
        ICustomTabsService = i7;
        if (i6 % 2 == 0 ? i == 1 : i == 1) {
            return IsEnabledMessageCompanion(i2);
        }
        if (i != 2) {
            int i8 = i7 + 109;
            ICustomTabsCallbackStub = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        boolean zColorUtils = ColorUtils(i2);
        int i10 = ICustomTabsService + 45;
        ICustomTabsCallbackStub = i10 % 128;
        int i11 = i10 % 2;
        return zColorUtils;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 2;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 4;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceDataBindingImpl.executeBindings():void");
    }
}
