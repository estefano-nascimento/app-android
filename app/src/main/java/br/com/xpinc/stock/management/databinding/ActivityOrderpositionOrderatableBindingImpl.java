package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.management.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityOrderpositionOrderatableBindingImpl extends ActivityOrderpositionOrderatableBinding {
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray ToggleMessage;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 1);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStubProxy, 2);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 3);
        sparseIntArray.put(R.id.ColorUtils, 4);
        int i = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ActivityOrderpositionOrderatableBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, Messages_gKt, ToggleMessage));
    }

    private ActivityOrderpositionOrderatableBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[4], (RecyclerView) objArr[3], (ConstraintLayout) objArr[0], (SomaTextView) objArr[2], (SomaToolbar) objArr[1]);
        this.ToggleMessageCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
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
        int i3 = WakelockPlusApiCodec + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 67;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 95;
        WakelockPlusApiCodec = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
