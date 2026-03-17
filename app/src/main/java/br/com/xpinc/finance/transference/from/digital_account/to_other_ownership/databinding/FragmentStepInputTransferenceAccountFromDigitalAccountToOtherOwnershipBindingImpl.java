package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.BR;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBindingImpl extends FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApiCodec = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ToggleMessage;
    private final ScrollView WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessageCompanion, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 5);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 6);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, ToggleMessageCompanion, WakelockPlusApiCompanion));
    }

    private FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[3], (SomaEditText) objArr[2], (SomaEditText) objArr[6], (SomaTextView) objArr[4], (SomaInputLayout) objArr[1], (SomaInputLayout) objArr[5]);
        this.ToggleMessage = -1L;
        this.ColorUtils.setTag(null);
        this.IsEnabledMessage.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = scrollView;
        scrollView.setTag(null);
        this.WakelockPlusApi.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 8L;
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
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 121;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.ColorUtils != i) {
                return false;
            }
            IsEnabledMessageCompanion((StepInputAccountViewModel) obj);
            int i4 = ArtificialStackFrames + 119;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = BR.ColorUtils;
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBinding
    public final void IsEnabledMessageCompanion(StepInputAccountViewModel stepInputAccountViewModel) {
        this.ColorUtilsCompanion = stepInputAccountViewModel;
        synchronized (this) {
            this.ToggleMessage |= 4;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec;
        int i5 = i4 + 71;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        int i7 = i4 + 43;
        int i8 = i7 % 128;
        ArtificialStackFrames = i8;
        int i9 = i7 % 2;
        if (i != 1) {
            int i10 = i8 + 39;
            WakelockPlusApiCodec = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        boolean zFlutterError = FlutterError(i2);
        int i12 = ArtificialStackFrames + 27;
        WakelockPlusApiCodec = i12 % 128;
        int i13 = i12 % 2;
        return zFlutterError;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessage |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.ToggleMessage     // Catch: java.lang.Throwable -> L93
            r4 = 0
            r1.ToggleMessage = r4     // Catch: java.lang.Throwable -> L93
            monitor-exit(r20)
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.presentation.StepInputAccountViewModel r0 = r1.ColorUtilsCompanion
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 1
            r8 = 0
            r9 = 14
            r11 = 13
            r13 = 0
            if (r6 == 0) goto L50
            long r14 = r2 & r11
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L34
            if (r0 == 0) goto L27
            androidx.lifecycle.MutableLiveData r6 = r0.ToggleMessage()
            goto L28
        L27:
            r6 = r13
        L28:
            r1.updateLiveDataRegistration(r8, r6)
            if (r6 == 0) goto L34
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            goto L35
        L34:
            r6 = r13
        L35:
            long r14 = r2 & r9
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L51
            if (r0 == 0) goto L42
            androidx.lifecycle.MutableLiveData r0 = r0.WakelockPlusApiCompanion()
            goto L43
        L42:
            r0 = r13
        L43:
            r1.updateLiveDataRegistration(r7, r0)
            if (r0 == 0) goto L51
            java.lang.Object r0 = r0.getValue()
            r13 = r0
            br.com.xpinc.financecomponenents.FinanceButtonState r13 = (br.com.xpinc.financecomponenents.FinanceButtonState) r13
            goto L51
        L50:
            r6 = r13
        L51:
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L5b
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r1.ColorUtils
            br.com.xpinc.databinding.BindingAdapters.ColorUtils(r0, r13)
        L5b:
            r9 = 8
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L88
            com.xpinc.soma.textfield.SomaEditText r0 = r1.IsEnabledMessage
            r9 = 2
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r9[r8] = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r9[r7] = r0
            int r13 = com.appsamurai.storyly.j.ColorUtils()
            int r15 = com.appsamurai.storyly.j.ColorUtils()
            int r14 = com.appsamurai.storyly.j.ColorUtils()
            int r17 = com.appsamurai.storyly.j.ColorUtils()
            r19 = -1872768549(0xffffffff905fd1db, float:-4.4140662E-29)
            r18 = 1872768550(0x6fa02e26, float:9.914678E28)
            r16 = r9
            br.com.xpinc.databinding.BindingAdapters.ColorUtilsCompanion(r13, r14, r15, r16, r17, r18, r19)
        L88:
            long r2 = r2 & r11
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L92
            com.xpinc.soma.textfield.SomaInputLayout r0 = r1.WakelockPlusApi
            br.com.xpinc.databinding.BindingAdapters.FlutterError(r0, r6)
        L92:
            return
        L93:
            r0 = move-exception
            monitor-exit(r20)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBindingImpl.executeBindings():void");
    }
}
