package br.com.xpinc.pix.pix_charge.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.pix.pix_charge.BR;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import br.com.xpinc.pix.pix_charge.generated.callback.OnClickListener;
import br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentPixChargeSummaryBindingImpl extends FragmentPixChargeSummaryBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 1;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ArtificialStackFrames;
    private final View.OnClickListener WakelockPlusApi;
    private final LinearLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FragmentPixChargeSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApiCompanion, ToggleMessageCompanion));
    }

    private FragmentPixChargeSummaryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (HeaderSummaryInfo) objArr[1], (SomaLoadingButton) objArr[4], (SomaDialog) objArr[5], (SomaXpInfoSheetView) objArr[3], (SomaXpInfoSheetView) objArr[2]);
        this.ArtificialStackFrames = -1L;
        this.IsEnabledMessage.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = linearLayout;
        linearLayout.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.Messages_gKt.setTag(null);
        this.ToggleMessage.setTag(null);
        setRootTag(view);
        this.WakelockPlusApi = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ArtificialStackFrames != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessageCompanion != i) {
            if (BR.FlutterError != i) {
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
                CoroutineDebuggingKt = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            ColorUtils((PixChargeSummaryViewModel) obj);
            int i7 = CoroutineDebuggingKt + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
            int i8 = i7 % 2;
        } else {
            int i9 = CoroutineDebuggingKt + 47;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
            int i10 = i9 % 2;
            FlutterError((PixChargeFlowViewModel) obj);
        }
        int i11 = CoroutineDebuggingKt + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i11 % 128;
        int i12 = i11 % 2;
        return true;
    }

    @Override // br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBinding
    public final void FlutterError(PixChargeFlowViewModel pixChargeFlowViewModel) {
        this.IsEnabledMessageCompanion = pixChargeFlowViewModel;
        synchronized (this) {
            this.ArtificialStackFrames |= 4;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBinding
    public final void ColorUtils(PixChargeSummaryViewModel pixChargeSummaryViewModel) {
        this.FlutterError = pixChargeSummaryViewModel;
        synchronized (this) {
            this.ArtificialStackFrames |= 8;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        r2 = r2 + 5;
        br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl.CoroutineDebuggingKt = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        r7 = (androidx.view.MutableLiveData) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        return FlutterError(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        r7 = (androidx.view.MutableLiveData) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        return ColorUtilsCompanion(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r6 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r6 != 0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r1 = r2 + 95;
        br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl.CoroutineDebuggingKt = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r6 == 1) goto L12;
     */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onFieldChange(int r6, java.lang.Object r7, int r8) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl.CoroutineDebuggingKt
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L15
            r1 = 22
            int r1 = r1 / r3
            if (r6 == 0) goto L30
            goto L17
        L15:
            if (r6 == 0) goto L30
        L17:
            int r1 = r2 + 95
            int r4 = r1 % 128
            br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl.CoroutineDebuggingKt = r4
            int r1 = r1 % r0
            r1 = 1
            if (r6 == r1) goto L29
            int r2 = r2 + 5
            int r6 = r2 % 128
            br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl.CoroutineDebuggingKt = r6
            int r2 = r2 % r0
            return r3
        L29:
            androidx.lifecycle.MutableLiveData r7 = (androidx.view.MutableLiveData) r7
            boolean r6 = r5.FlutterError(r8)
            return r6
        L30:
            androidx.lifecycle.MutableLiveData r7 = (androidx.view.MutableLiveData) r7
            boolean r6 = r5.ColorUtilsCompanion(r8)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl.onFieldChange(int, java.lang.Object, int):boolean");
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ArtificialStackFrames |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.ArtificialStackFrames |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.ArtificialStackFrames     // Catch: java.lang.Throwable -> La7
            r2 = 0
            r14.ArtificialStackFrames = r2     // Catch: java.lang.Throwable -> La7
            monitor-exit(r14)
            br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel r4 = r14.IsEnabledMessageCompanion
            br.com.xpinc.pix.pix_charge.steps.summary.presentation.PixChargeSummaryViewModel r5 = r14.FlutterError
            r6 = 22
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 0
            if (r6 == 0) goto L29
            if (r4 == 0) goto L1b
            androidx.lifecycle.MutableLiveData r4 = r4.ColorUtilsCompanion()
            goto L1c
        L1b:
            r4 = r7
        L1c:
            r8 = 1
            r14.updateLiveDataRegistration(r8, r4)
            if (r4 == 0) goto L29
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L2a
        L29:
            r4 = r7
        L2a:
            r8 = 25
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L66
            if (r5 == 0) goto L39
            androidx.lifecycle.MutableLiveData r5 = r5.ColorUtils()
            goto L3a
        L39:
            r5 = r7
        L3a:
            r14.updateLiveDataRegistration(r9, r5)
            if (r5 == 0) goto L46
            java.lang.Object r5 = r5.getValue()
            br.com.xpinc.pix.pix_charge.steps.summary.domain.model.PixChargeSummaryVO r5 = (br.com.xpinc.pix.pix_charge.steps.summary.domain.model.PixChargeSummaryVO) r5
            goto L47
        L46:
            r5 = r7
        L47:
            if (r5 == 0) goto L66
            java.lang.String r7 = r5.getBankName()
            java.lang.String r9 = r5.getLabel()
            boolean r10 = r5.getShowDescription()
            java.lang.String r11 = r5.getKey()
            java.lang.String r12 = r5.getAmount()
            java.lang.String r13 = r5.getDescription()
            java.lang.String r5 = r5.getReceiverName()
            goto L6c
        L66:
            r5 = r7
            r11 = r5
            r12 = r11
            r13 = r12
            r10 = r9
            r9 = r13
        L6c:
            if (r8 == 0) goto L91
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo r8 = r14.IsEnabledMessage
            r8.setBank(r7)
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo r7 = r14.IsEnabledMessage
            r7.setDocument(r11)
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo r7 = r14.IsEnabledMessage
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo.setHeaderValueText(r7, r5)
            br.com.xpinc.financecomponenents.cell.HeaderSummaryInfo r5 = r14.IsEnabledMessage
            r5.setLabelText(r9)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r5 = r14.Messages_gKt
            r5.setValue(r13)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r5 = r14.Messages_gKt
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessageCompanion(r5, r10)
            br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView r5 = r14.ToggleMessage
            r5.setValue(r12)
        L91:
            if (r6 == 0) goto L98
            com.xpinc.soma.buttons.SomaLoadingButton r5 = r14.ColorUtilsCompanion
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage(r5, r4)
        L98:
            r4 = 16
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La6
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r14.ColorUtilsCompanion
            android.view.View$OnClickListener r1 = r14.WakelockPlusApi
            r0.setOnClickListener(r1)
        La6:
            return
        La7:
            r0 = move-exception
            monitor-exit(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl.executeBindings():void");
    }

    @Override // br.com.xpinc.pix.pix_charge.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        CoroutineDebuggingKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            PixChargeFlowViewModel pixChargeFlowViewModel = this.IsEnabledMessageCompanion;
            if (pixChargeFlowViewModel != null) {
                int i4 = CoroutineDebuggingKt + 45;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                int i5 = i4 % 2;
                pixChargeFlowViewModel.IsEnabledMessage();
                if (i5 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            return;
        }
        PixChargeFlowViewModel pixChargeFlowViewModel2 = this.IsEnabledMessageCompanion;
        throw null;
    }
}
