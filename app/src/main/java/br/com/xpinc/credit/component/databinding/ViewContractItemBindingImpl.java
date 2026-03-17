package br.com.xpinc.credit.component.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.R;
import br.com.xpinc.credit.component.ui.LoadingIconButton;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewContractItemBindingImpl extends ViewContractItemBinding {
    private static int ArtificialStackFrames = 0;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCodec;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 1);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 3);
        sparseIntArray.put(R.id.IsEnabledMessage, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 5);
        sparseIntArray.put(R.id.ToggleMessage, 6);
        sparseIntArray.put(R.id.WakelockPlusApi, 7);
        int i = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ViewContractItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, ToggleMessage, Messages_gKt));
    }

    private ViewContractItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaBadgeNotification) objArr[4], (LoadingIconButton) objArr[2], (SomaButton) objArr[7], (RecyclerView) objArr[6], (SomaTextView) objArr[3], (SomaTextView) objArr[1], (View) objArr[5]);
        this.ToggleMessageCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCodec = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 1L;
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
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        int i4 = i3 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 40 / 0;
        }
        return false;
    }
}
