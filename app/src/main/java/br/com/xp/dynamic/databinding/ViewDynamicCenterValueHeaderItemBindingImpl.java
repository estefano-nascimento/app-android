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
public class ViewDynamicCenterValueHeaderItemBindingImpl extends ViewDynamicCenterValueHeaderItemBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray ToggleMessage = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private long WakelockPlusApiCompanion;

    public ViewDynamicCenterValueHeaderItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, FlutterError, ToggleMessage));
    }

    private ViewDynamicCenterValueHeaderItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (RelativeLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        this.ColorUtilsCompanion.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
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
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 39;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = BR.WakelockPlusApiCodec;
            throw null;
        }
        if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        IsEnabledMessageCompanion((SimpleVO) obj);
        int i5 = WakelockPlusApi + 33;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicCenterValueHeaderItemBinding
    public final void IsEnabledMessageCompanion(SimpleVO simpleVO) {
        this.ColorUtils = simpleVO;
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
        SimpleVO simpleVO = this.ColorUtils;
        long j2 = j & 3;
        if (j2 == 0 || simpleVO == null) {
            value = null;
            title = null;
        } else {
            value = simpleVO.getValue();
            title = simpleVO.getTitle();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.IsEnabledMessage, (CharSequence) value);
            TextViewBindingAdapter.setText(this.IsEnabledMessageCompanion, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 107;
        int i5 = i4 % 128;
        ToggleMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 107;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
