package br.com.xpinc.finance.transference.ted.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ted.BR;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel;
import br.com.xpinc.financecomponenents.dateoption.DateOptionView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStepInputTransferenceValueBindingImpl extends FragmentStepInputTransferenceValueBinding {
    private static final ViewDataBinding.IncludedLayouts ArtificialStackFrames = null;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault = 1;
    private static final SparseIntArray WakelockPlusApiCodec;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int _CREATION;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ViewFlipper WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCodec = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 3);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 4);
        sparseIntArray.put(R.id._CREATION, 5);
        sparseIntArray.put(R.id.ICustomTabsCallback, 6);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 7);
        sparseIntArray.put(R.id.ICustomTabsService, 8);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 9);
        int i = ICustomTabsCallback + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public FragmentStepInputTransferenceValueBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, ArtificialStackFrames, WakelockPlusApiCodec));
    }

    private FragmentStepInputTransferenceValueBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (DateOptionView) objArr[2], (SomaInputLayout) objArr[7], (SomaXpErrorView) objArr[9], (SomaLoadingButton) objArr[8], (SomaCellItemView) objArr[6], (SomaTransactions) objArr[5], (SomaTextView) objArr[4], (SomaXpInfoSheetView) objArr[3], (SomaXpInfoSheetView) objArr[1]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1L;
        this.ColorUtilsCompanion.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = viewFlipper;
        viewFlipper.setTag(null);
        this.ToggleMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl._CREATION
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl.ICustomTabsCallbackDefault = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L17
            int r1 = br.com.xpinc.finance.transference.ted.BR.IsEnabledMessageCompanion
            r3 = 44
            int r3 = r3 / r2
            if (r1 != r5) goto L2a
            goto L1b
        L17:
            int r1 = br.com.xpinc.finance.transference.ted.BR.IsEnabledMessageCompanion
            if (r1 != r5) goto L2a
        L1b:
            int r5 = br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl.ICustomTabsCallbackDefault
            int r5 = r5 + 77
            int r1 = r5 % 128
            br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl._CREATION = r1
            int r5 = r5 % r0
            r2 = 1
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel r6 = (br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel) r6
            r4.ColorUtilsCompanion(r6)
        L2a:
            int r5 = br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl._CREATION
            int r5 = r5 + 99
            int r6 = r5 % 128
            br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl.ICustomTabsCallbackDefault = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L36
            return r2
        L36:
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBinding
    public final void ColorUtilsCompanion(StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel) {
        this.IsEnabledMessage = stepInputTransferenceValueViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 4;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _CREATION + 39;
        int i5 = i4 % 128;
        ICustomTabsCallbackDefault = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
            int i7 = ICustomTabsCallbackDefault + 21;
            _CREATION = i7 % 128;
            int i8 = i7 % 2;
            return zIsEnabledMessageCompanion;
        }
        int i9 = i5 + 79;
        _CREATION = i9 % 128;
        if (i9 % 2 != 0) {
            if (i != 0) {
                return false;
            }
        } else if (i != 1) {
            return false;
        }
        return ColorUtils(i2);
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 1;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> La2
            r4 = 0
            r1.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4     // Catch: java.lang.Throwable -> La2
            monitor-exit(r21)
            br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueViewModel r0 = r1.IsEnabledMessage
            r6 = 15
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 1
            r8 = 14
            r10 = 13
            r12 = 0
            r13 = 0
            if (r6 == 0) goto L5b
            long r14 = r2 & r10
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L34
            if (r0 == 0) goto L27
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r6 = r0.ICustomTabsCallbackStubProxy()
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
            if (r14 == 0) goto L5c
            if (r0 == 0) goto L42
            br.com.xpinc.mobile.commons.livedata.SingleLiveEvent r0 = r0.CoroutineDebuggingKt()
            goto L43
        L42:
            r0 = r13
        L43:
            r1.updateLiveDataRegistration(r7, r0)
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r0.getValue()
            br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO r0 = (br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO) r0
            goto L50
        L4f:
            r0 = r13
        L50:
            if (r0 == 0) goto L5c
            java.lang.String r13 = r0.getLabel()
            java.lang.String r0 = r0.getValue()
            goto L5d
        L5b:
            r6 = r13
        L5c:
            r0 = r13
        L5d:
            r14 = 8
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L69
            br.com.xpinc.financecomponenents.dateoption.DateOptionView r14 = r1.ColorUtilsCompanion
            r14.setShowDateOptionWhenToggle(r12)
        L69:
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L92
            android.widget.ViewFlipper r10 = r1.WakelockPlusApiCompanioncodec2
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
        L92:
            long r2 = r2 & r8
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto La1
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r2 = r1.ToggleMessage
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessageCompanion(r2, r13)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r2 = r1.ToggleMessage
            br.com.xpinc.databinding.BindingAdapters.ColorUtilsCompanion(r2, r0)
        La1:
            return
        La2:
            r0 = move-exception
            monitor-exit(r21)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl.executeBindings():void");
    }
}
