package br.com.xpinc.finance.transference.receipt.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ListView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.receipt.BR;
import br.com.xpinc.finance.transference.receipt.R;
import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityExpandedTransferReceiptBindingImpl extends ActivityExpandedTransferReceiptBinding {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final ConstraintLayout ToggleMessage;
    private long ToggleMessageCompanion;
    private final ViewFlipper WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ArtificialStackFrames, 3);
        sparseIntArray.put(R.id.IsEnabledMessage, 4);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivityExpandedTransferReceiptBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, Messages_gKt, WakelockPlusApi));
    }

    private ActivityExpandedTransferReceiptBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (HeaderView) objArr[4], (ListView) objArr[5], (SomaLoadingButton) objArr[2], (SomaToolbar) objArr[3]);
        this.ToggleMessageCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.WakelockPlusApiCompanion = viewFlipper;
        viewFlipper.setTag(null);
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.ColorUtilsCompanion != i) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        int i8 = i7 % 2;
        FlutterError((ExpandedTransferReceiptViewModel) obj);
        int i9 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCompanioncodec2 = i9 % 128;
        int i10 = i9 % 2;
        return true;
    }

    @Override // br.com.xpinc.finance.transference.receipt.databinding.ActivityExpandedTransferReceiptBinding
    public final void FlutterError(ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel) {
        this.ColorUtils = expandedTransferReceiptViewModel;
        synchronized (this) {
            this.ToggleMessageCompanion |= 4;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            return FlutterError(i2);
        }
        int i7 = i5 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0 ? i == 1 : i == 0) {
            return IsEnabledMessage(i2);
        }
        int i8 = i5 + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.ToggleMessageCompanion |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L64
            r2 = 0
            r13.ToggleMessageCompanion = r2     // Catch: java.lang.Throwable -> L64
            monitor-exit(r13)
            br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel r4 = r13.ColorUtils
            r5 = 15
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 14
            r8 = 13
            r10 = 0
            if (r5 == 0) goto L4e
            long r11 = r0 & r8
            int r5 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r5 == 0) goto L31
            if (r4 == 0) goto L23
            androidx.lifecycle.MutableLiveData r5 = r4.ColorUtils()
            goto L24
        L23:
            r5 = r10
        L24:
            r11 = 0
            r13.updateLiveDataRegistration(r11, r5)
            if (r5 == 0) goto L31
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L32
        L31:
            r5 = r10
        L32:
            long r11 = r0 & r6
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L4f
            if (r4 == 0) goto L3f
            androidx.lifecycle.MutableLiveData r4 = r4.WakelockPlusApi()
            goto L40
        L3f:
            r4 = r10
        L40:
            r11 = 1
            r13.updateLiveDataRegistration(r11, r4)
            if (r4 == 0) goto L4f
            java.lang.Object r4 = r4.getValue()
            r10 = r4
            java.lang.Integer r10 = (java.lang.Integer) r10
            goto L4f
        L4e:
            r5 = r10
        L4f:
            long r6 = r6 & r0
            int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r4 == 0) goto L59
            android.widget.ViewFlipper r4 = r13.WakelockPlusApiCompanion
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessageCompanion(r4, r10)
        L59:
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L63
            com.xpinc.soma.buttons.SomaLoadingButton r0 = r13.IsEnabledMessage
            br.com.xpinc.databinding.BindingAdapters.IsEnabledMessage(r0, r5)
        L63:
            return
        L64:
            r0 = move-exception
            monitor-exit(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.receipt.databinding.ActivityExpandedTransferReceiptBindingImpl.executeBindings():void");
    }
}
