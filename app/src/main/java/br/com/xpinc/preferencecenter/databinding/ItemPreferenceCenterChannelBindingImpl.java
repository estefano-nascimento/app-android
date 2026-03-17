package br.com.xpinc.preferencecenter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.preferencecenter.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemPreferenceCenterChannelBindingImpl extends ItemPreferenceCenterChannelBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long FlutterError;
    private final FrameLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 1);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 2);
        int i = Messages_gKt + 103;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public ItemPreferenceCenterChannelBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtilsCompanion, IsEnabledMessage));
    }

    private ItemPreferenceCenterChannelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaCheckBox) objArr[2], (SomaTextView) objArr[1]);
        this.FlutterError = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.WakelockPlusApi = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.FlutterError = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.FlutterError != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.FlutterError = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 61;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 73;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 23 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanion = i4 % 128;
        return i4 % 2 == 0;
    }
}
