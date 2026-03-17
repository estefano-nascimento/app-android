package br.com.xpinc.mobile.commons.mvp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.commons.mvp.R;

/* JADX INFO: loaded from: classes3.dex */
public class ContainerNewErrorBindingImpl extends ContainerNewErrorBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long FlutterError;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtilsCompanion, 1);
        int i = WakelockPlusApiCompanion + 59;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public ContainerNewErrorBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, ColorUtils, IsEnabledMessage));
    }

    private ContainerNewErrorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[0], (TextView) objArr[1]);
        this.FlutterError = -1L;
        this.ColorUtilsCompanion.setTag(null);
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
        int i3 = ToggleMessageCompanion + 43;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 55;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 67 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 111;
        int i5 = i4 % 128;
        ToggleMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 83;
        WakelockPlusApi = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
