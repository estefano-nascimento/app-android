package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.BR;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel;
import br.com.xpinc.financecomponenents.dateoption.DateOptionView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingImpl extends FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding {
    private static int ArtificialStackFrames = 1;
    private static int ICustomTabsCallback = 1;
    private static final SparseIntArray Messages_gKt;
    private static int WakelockPlusApiCodec;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanioncodec2;
    private final ViewFlipper WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.ArtificialStackFrames, 3);
        sparseIntArray.put(R.id.WakelockPlusApi, 4);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 5);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 6);
        sparseIntArray.put(R.id.Messages_gKt, 7);
        int i = WakelockPlusApiCompanioncodec2 + 43;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, WakelockPlusApiCompanion, Messages_gKt));
    }

    private FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (DateOptionView) objArr[2], (SomaInputLayout) objArr[5], (SomaXpErrorView) objArr[7], (SomaLoadingButton) objArr[6], (SomaTransactions) objArr[4], (SomaTextView) objArr[3], (SomaXpInfoSheetView) objArr[1]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        this.ColorUtilsCompanion.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = viewFlipper;
        viewFlipper.setTag(null);
        this.ToggleMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 93;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.FlutterError == i) {
                ColorUtils((StepInputTransferenceValueViewModel) obj);
                z = true;
            } else {
                z = false;
            }
            int i4 = ICustomTabsCallback + 125;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }
        int i6 = BR.FlutterError;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding
    public final void ColorUtils(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        this.IsEnabledMessage = stepInputTransferenceValueViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 4;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallback + 25;
        int i5 = i4 % 128;
        WakelockPlusApiCodec = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            return FlutterError(i2);
        }
        int i7 = i5 + 43;
        ICustomTabsCallback = i7 % 128;
        int i8 = i7 % 2;
        if (i != 1) {
            return false;
        }
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
        int i9 = WakelockPlusApiCodec + 117;
        ICustomTabsCallback = i9 % 128;
        if (i9 % 2 != 0) {
            return zIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> Laf
            r4 = 0
            r1.WakelockPlusApiCompanionExternalSyntheticLambda1 = r4     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r22)
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel r0 = r1.IsEnabledMessage
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 1
            r8 = 14
            r10 = 13
            r12 = 0
            r13 = 0
            if (r6 == 0) goto L68
            long r14 = r2 & r10
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L34
            if (r0 == 0) goto L27
            androidx.lifecycle.MutableLiveData r6 = r0.ArtificialStackFrames()
            goto L28
        L27:
            r6 = r13
        L28:
            r1.updateLiveDataRegistration(r12, r6)
            if (r6 == 0) goto L34
            java.lang.Object r6 = r6.getValue()
            br.com.xpinc.financecomponenents.ScreenState r6 = (br.com.xpinc.financecomponenents.ScreenState) r6
            goto L35
        L34:
            r6 = r13
        L35:
            long r14 = r2 & r8
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L69
            if (r0 == 0) goto L42
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r0 = r0._CREATION()
            goto L43
        L42:
            r0 = r13
        L43:
            r1.updateLiveDataRegistration(r7, r0)
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r0.getValue()
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.InputValueVO r0 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.InputValueVO) r0
            goto L50
        L4f:
            r0 = r13
        L50:
            if (r0 == 0) goto L57
            br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO r0 = r0.getFrom()
            goto L58
        L57:
            r0 = r13
        L58:
            if (r0 == 0) goto L69
            java.lang.String r13 = r0.getValue()
            java.lang.String r0 = r0.getLabel()
            r21 = r13
            r13 = r0
            r0 = r21
            goto L6a
        L68:
            r6 = r13
        L69:
            r0 = r13
        L6a:
            r14 = 8
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L76
            br.com.xpinc.financecomponenents.dateoption.DateOptionView r14 = r1.ColorUtilsCompanion
            r14.setShowDateOptionWhenToggle(r12)
        L76:
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L9f
            android.widget.ViewFlipper r10 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0
            r11 = 2
            java.lang.Object[] r11 = new java.lang.Object[r11]
            r11[r12] = r10
            r11[r7] = r6
            int r14 = com.appsamurai.storyly.j.ColorUtils()
            int r16 = com.appsamurai.storyly.j.ColorUtils()
            int r15 = com.appsamurai.storyly.j.ColorUtils()
            int r18 = com.appsamurai.storyly.j.ColorUtils()
            r20 = -1834606209(0xffffffff92a6217f, float:-1.048433E-27)
            r19 = 1834606209(0x6d59de81, float:4.2142024E27)
            r17 = r11
            br.com.xpinc.databinding.BindingAdapters.ColorUtilsCompanion(r14, r15, r16, r17, r18, r19, r20)
        L9f:
            long r2 = r2 & r8
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lae
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r2 = r1.ToggleMessage
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessageCompanion(r2, r13)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r2 = r1.ToggleMessage
            br.com.xpinc.databinding.BindingAdapters.ColorUtilsCompanion(r2, r0)
        Lae:
            return
        Laf:
            r0 = move-exception
            monitor-exit(r22)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingImpl.executeBindings():void");
    }
}
