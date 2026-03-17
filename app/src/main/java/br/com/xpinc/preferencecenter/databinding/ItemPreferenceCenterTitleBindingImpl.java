package br.com.xpinc.preferencecenter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.preferencecenter.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemPreferenceCenterTitleBindingImpl extends ItemPreferenceCenterTitleBinding {
    private static final SparseIntArray IsEnabledMessage;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private long ColorUtils;
    private final FrameLayout ColorUtilsCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 1);
        int i = ToggleMessageCompanion + 69;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public ItemPreferenceCenterTitleBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessageCompanion, IsEnabledMessage));
    }

    private ItemPreferenceCenterTitleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1]);
        this.ColorUtils = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.ColorUtilsCompanion = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtils = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtils != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ColorUtils = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 41;
        int i4 = i3 % 128;
        ToggleMessage = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 67;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 57;
        int i5 = i4 % 128;
        WakelockPlusApi = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 59;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
