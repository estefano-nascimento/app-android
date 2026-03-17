package br.com.xpinc.finance.transference.ui.components.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ui.components.R;
import br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetTransferAccountConfirmationBindingImpl extends BottomSheetTransferAccountConfirmationBinding {
    private static int ArtificialStackFrames = 0;
    private static final SparseIntArray Messages_gKt;
    private static int ToggleMessage = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessage, 1);
        sparseIntArray.put(R.id.FlutterError, 2);
        sparseIntArray.put(R.id.ColorUtils, 3);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 4);
        int i = ToggleMessage + 37;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public BottomSheetTransferAccountConfirmationBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ToggleMessageCompanion, Messages_gKt));
    }

    private BottomSheetTransferAccountConfirmationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[4], (LinearLayout) objArr[0], (ImageView) objArr[1], (SomaTextView) objArr[2], (SummaryContainerInfoView) objArr[3]);
        this.WakelockPlusApi = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApi = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 123;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 73;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 33 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 91;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5;
        boolean z = i4 % 2 == 0;
        int i6 = i5 + 13;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 59 / 0;
        }
        return z;
    }
}
