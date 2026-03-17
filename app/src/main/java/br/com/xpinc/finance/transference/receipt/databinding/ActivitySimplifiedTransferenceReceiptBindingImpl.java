package br.com.xpinc.finance.transference.receipt.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.receipt.R;
import br.com.xpinc.mobile.soma.cells.SomaXpStatusCell;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivitySimplifiedTransferenceReceiptBindingImpl extends ActivitySimplifiedTransferenceReceiptBinding {
    private static int ArtificialStackFrames = 1;
    private static int ICustomTabsCallback = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.ArtificialStackFrames, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 3);
        sparseIntArray.put(R.id.Messages_gKt, 4);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 5);
        sparseIntArray.put(R.id.ToggleMessage, 6);
        sparseIntArray.put(R.id.WakelockPlusApi, 7);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 8);
        int i = ArtificialStackFrames + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public ActivitySimplifiedTransferenceReceiptBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, WakelockPlusApi, WakelockPlusApiCompanioncodec2));
    }

    private ActivitySimplifiedTransferenceReceiptBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (SomaXpInfoSheetView) objArr[5], (SomaXpInfoSheetView) objArr[4], (SomaDialog) objArr[7], (SomaXpStatusCell) objArr[6], (SomaTextView) objArr[3], (SomaToolbar) objArr[1], (SomaButton) objArr[8], (ImageView) objArr[2]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -1L;
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 25;
        int i4 = i3 % 128;
        ICustomTabsCallback = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 117;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 13;
        ICustomTabsCallback = i4 % 128;
        return i4 % 2 == 0;
    }
}
