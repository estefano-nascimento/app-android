package br.com.xp.productoperations.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.OrderHeader;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentInvestmentFlowBankBindingImpl extends FragmentInvestmentFlowBankBinding {
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCodec = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.INotificationSideChannelStubProxy, 1);
        sparseIntArray.put(R.id.write, 2);
        sparseIntArray.put(R.id.IPostMessageService, 3);
        sparseIntArray.put(R.id.MediaDescriptionCompatApi23Impl, 4);
        int i = WakelockPlusApiCodec + 19;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public FragmentInvestmentFlowBankBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, Messages_gKt, WakelockPlusApiCompanion));
    }

    private FragmentInvestmentFlowBankBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaDialog) objArr[3], (OrderHeader) objArr[1], (RecyclerView) objArr[2], (ConstraintLayout) objArr[0], (SomaLoadingButton) objArr[4]);
        this.ToggleMessageCompanion = -1L;
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        r5 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (br.com.xp.productoperations.BR.IsEnabledMessageCompanion == r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (br.com.xp.productoperations.BR.IsEnabledMessageCompanion == r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        ColorUtilsCompanion((br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel) r6);
     */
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
            int r1 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L16
            int r1 = br.com.xp.productoperations.BR.IsEnabledMessageCompanion
            r3 = 4
            int r3 = r3 / r2
            if (r1 != r5) goto L21
            goto L1a
        L16:
            int r1 = br.com.xp.productoperations.BR.IsEnabledMessageCompanion
            if (r1 != r5) goto L21
        L1a:
            br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel r6 = (br.com.xp.productoperations.flow.bankSelector.BankSelectorViewModel) r6
            r4.ColorUtilsCompanion(r6)
            r2 = 1
            goto L2a
        L21:
            int r5 = br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r5 = r5 + 109
            int r6 = r5 % 128
            br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBindingImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r6
            int r5 = r5 % r0
        L2a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBinding
    public final void ColorUtilsCompanion(BankSelectorViewModel bankSelectorViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = bankSelectorViewModel;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        return i4 % 2 == 0;
    }
}
