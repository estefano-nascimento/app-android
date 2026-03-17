package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.SimpleVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicSimpleHeaderItemBindingImpl extends ViewDynamicSimpleHeaderItemBinding {
    private static final SparseIntArray IsEnabledMessage = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long ToggleMessage;

    public ViewDynamicSimpleHeaderItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessageCompanion, IsEnabledMessage));
    }

    private ViewDynamicSimpleHeaderItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (RelativeLayout) objArr[0], (TextView) objArr[1]);
        this.ToggleMessage = -1L;
        this.ColorUtilsCompanion.setTag(null);
        this.FlutterError.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.WakelockPlusApiCodec != i) {
                return false;
            }
            int i4 = WakelockPlusApiCompanion + 23;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            ColorUtils((SimpleVO) obj);
            return true;
        }
        int i6 = BR.WakelockPlusApiCodec;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicSimpleHeaderItemBinding
    public final void ColorUtils(SimpleVO simpleVO) {
        this.ColorUtils = simpleVO;
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        SimpleVO simpleVO = this.ColorUtils;
        long j2 = j & 3;
        String title = (j2 == 0 || simpleVO == null) ? null : simpleVO.getTitle();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.FlutterError, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion + 3;
        int i5 = i4 % 128;
        ToggleMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 7;
        WakelockPlusApiCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
