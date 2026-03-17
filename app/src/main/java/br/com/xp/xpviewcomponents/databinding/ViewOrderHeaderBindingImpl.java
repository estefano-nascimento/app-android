package br.com.xp.xpviewcomponents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.xpviewcomponents.R;

/* JADX INFO: loaded from: classes3.dex */
public class ViewOrderHeaderBindingImpl extends ViewOrderHeaderBinding {
    private static final SparseIntArray ColorUtilsCompanion;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    private long IsEnabledMessage;
    private final ConstraintLayout ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.id.AudioAttributesImplBaseParcelizer, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatApi21Impl, 2);
        int i = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 7 / 0;
        }
    }

    public ViewOrderHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, IsEnabledMessageCompanion, ColorUtilsCompanion));
    }

    private ViewOrderHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (TextView) objArr[1], (TextView) objArr[2]);
        this.IsEnabledMessage = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessage = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.IsEnabledMessage = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 97;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 3;
        Messages_gKt = i6 % 128;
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
        int i4 = Messages_gKt;
        int i5 = i4 + 61;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 9;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
