package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.SimpleVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicSimpleVerticalItemBindingImpl extends ViewDynamicSimpleVerticalItemBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static final SparseIntArray WakelockPlusApi = null;
    private long WakelockPlusApiCompanion;

    public ViewDynamicSimpleVerticalItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtils, WakelockPlusApi));
    }

    private ViewDynamicSimpleVerticalItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 2L;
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
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 93;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = BR.WakelockPlusApiCodec;
            throw null;
        }
        if (BR.WakelockPlusApiCodec == i) {
            ColorUtils((SimpleVO) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = ToggleMessageCompanion + 103;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicSimpleVerticalItemBinding
    public final void ColorUtils(SimpleVO simpleVO) {
        this.FlutterError = simpleVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        Object value;
        String title;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        SimpleVO simpleVO = this.FlutterError;
        long j2 = j & 3;
        if (j2 == 0 || simpleVO == null) {
            value = null;
            title = null;
        } else {
            value = simpleVO.getValue();
            title = simpleVO.getTitle();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.IsEnabledMessageCompanion, title);
            TextViewBindingAdapter.setText(this.ColorUtilsCompanion, (CharSequence) value);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 93;
        int i5 = i4 % 128;
        ToggleMessage = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 21;
        ToggleMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
