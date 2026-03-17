package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import com.xpinc.soma.cards.SomaCardButtonShortcut;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicCallToActionBindingImpl extends ViewDynamicCallToActionBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final ConstraintLayout IsEnabledMessage;
    private long IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 1);
        int i = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicCallToActionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, ColorUtils, ColorUtilsCompanion));
    }

    private ViewDynamicCallToActionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCardButtonShortcut) objArr[1]);
        this.IsEnabledMessageCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.IsEnabledMessage = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage;
        int i4 = i3 + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 73;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 43;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
