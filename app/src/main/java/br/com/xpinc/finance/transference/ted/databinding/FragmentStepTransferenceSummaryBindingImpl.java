package br.com.xpinc.finance.transference.ted.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ted.BR;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountViewModel;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryViewModel;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStepTransferenceSummaryBindingImpl extends FragmentStepTransferenceSummaryBinding {
    private static final SparseIntArray CoroutineDebuggingKt;
    private static int ICustomTabsCallbackDefault = 0;
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static final ViewDataBinding.IncludedLayouts _BOUNDARY = null;
    private static int _CREATION = 1;
    private long ICustomTabsCallback;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        CoroutineDebuggingKt = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 9);
        sparseIntArray.put(R.id._BOUNDARY, 10);
        sparseIntArray.put(R.id.ToggleMessage, 11);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 12);
        int i = ICustomTabsCallbackDefault + 101;
        _CREATION = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FragmentStepTransferenceSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, _BOUNDARY, CoroutineDebuggingKt));
    }

    private FragmentStepTransferenceSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (HeaderSummaryInfo) objArr[2], (SomaEditText) objArr[11], (SomaXpErrorView) objArr[12], (View) objArr[9], (SomaInputLayout) objArr[10], (SomaLoadingButton) objArr[8], (SomaTextView) objArr[6], (SomaXpInfoSheetView) objArr[4], (SomaXpInfoSheetView) objArr[5], (SomaXpInfoSheetView) objArr[7], (SomaXpInfoSheetView) objArr[3], (SomaXpInfoSheetView) objArr[1], (ViewFlipper) objArr[0]);
        this.ICustomTabsCallback = -1L;
        this.IsEnabledMessage.setTag(null);
        this.ToggleMessage.setTag(null);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.WakelockPlusApiCompanioncodec2.setTag(null);
        this.ArtificialStackFrames.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallback = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallback != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackStubProxy + 105;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessage == i) {
            ColorUtilsCompanion((TransferenceUsingAgencyAndAccountViewModel) obj);
        } else {
            if (BR.IsEnabledMessageCompanion != i) {
                return false;
            }
            int i5 = ICustomTabsCallbackStub + 33;
            ICustomTabsCallbackStubProxy = i5 % 128;
            int i6 = i5 % 2;
            FlutterError((StepTransferenceSummaryViewModel) obj);
        }
        return true;
    }

    @Override // br.com.xpinc.finance.transference.ted.databinding.FragmentStepTransferenceSummaryBinding
    public final void ColorUtilsCompanion(TransferenceUsingAgencyAndAccountViewModel transferenceUsingAgencyAndAccountViewModel) {
        this.FlutterError = transferenceUsingAgencyAndAccountViewModel;
        synchronized (this) {
            this.ICustomTabsCallback |= 16;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // br.com.xpinc.finance.transference.ted.databinding.FragmentStepTransferenceSummaryBinding
    public final void FlutterError(StepTransferenceSummaryViewModel stepTransferenceSummaryViewModel) {
        this.ToggleMessageCompanion = stepTransferenceSummaryViewModel;
        synchronized (this) {
            this.ICustomTabsCallback |= 32;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            boolean zColorUtils = ColorUtils(i2);
            int i4 = ICustomTabsCallbackStub + 73;
            ICustomTabsCallbackStubProxy = i4 % 128;
            int i5 = i4 % 2;
            return zColorUtils;
        }
        int i6 = ICustomTabsCallbackStub + 69;
        ICustomTabsCallbackStubProxy = i6 % 128;
        if (i6 % 2 != 0 ? i == 1 : i == 0) {
            return IsEnabledMessage(i2);
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            return ColorUtilsCompanion(i2);
        }
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
        int i7 = ICustomTabsCallbackStubProxy + 101;
        ICustomTabsCallbackStub = i7 % 128;
        if (i7 % 2 == 0) {
            return zIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallback |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallback |= 2;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallback |= 4;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.ICustomTabsCallback |= 8;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0131 A[PHI: r2
      0x0131: PHI (r2v5 long) = (r2v0 long), (r2v7 long) binds: [B:52:0x0104, B:66:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.databinding.FragmentStepTransferenceSummaryBindingImpl.executeBindings():void");
    }
}
