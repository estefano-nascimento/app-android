package br.com.xpinc.finance.transference.scheduled_list.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.scheduled_list.R;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public class ItemTransferenceScheduledListBindingImpl extends ItemTransferenceScheduledListBinding {
    private static int ArtificialStackFrames = 1;
    private static int Messages_gKt = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ConstraintLayout ToggleMessageCompanion;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessage, 1);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 2);
        sparseIntArray.put(R.id.Messages_gKt, 3);
        sparseIntArray.put(R.id.IsEnabledMessage, 4);
        sparseIntArray.put(R.id.ColorUtils, 5);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public ItemTransferenceScheduledListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessage, WakelockPlusApi));
    }

    private ItemTransferenceScheduledListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[5], (SomaXpInfoSheetView) objArr[4], (SomaXpInfoSheetView) objArr[2], (SomaXpInfoSheetView) objArr[3], (SomaXpInfoSheetView) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessageCompanion = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec;
        int i4 = i3 + 15;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 65;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 83;
        int i5 = i4 % 128;
        ArtificialStackFrames = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 33;
        WakelockPlusApiCodec = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
