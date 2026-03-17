package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.components.XPBadge;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.ProductSectionVO;
import br.com.xp.shared.binding.BindingAdapters;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductSectionBindingImpl extends ViewDynamicProductSectionBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray ToggleMessage = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private long WakelockPlusApiCompanion;

    public ViewDynamicProductSectionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtils, ToggleMessage));
    }

    private ViewDynamicProductSectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (TextView) objArr[1], (XPBadge) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
        this.FlutterError.setTag(null);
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
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 71;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        int i5 = WakelockPlusApi + 15;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        IsEnabledMessageCompanion((ProductSectionVO) obj);
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductSectionBinding
    public final void IsEnabledMessageCompanion(ProductSectionVO productSectionVO) {
        this.IsEnabledMessageCompanion = productSectionVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        int badge;
        String title;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        ProductSectionVO productSectionVO = this.IsEnabledMessageCompanion;
        long j2 = j & 3;
        if (j2 == 0 || productSectionVO == null) {
            badge = 0;
            title = null;
        } else {
            badge = productSectionVO.getBadge();
            title = productSectionVO.getTitle();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.FlutterError, title);
            this.ColorUtilsCompanion.setBadge(badge);
            BindingAdapters.ColorUtilsCompanion(this.ColorUtilsCompanion, badge);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 61;
        int i5 = i4 % 128;
        WakelockPlusApi = i5;
        boolean z = i4 % 2 == 0;
        int i6 = i5 + 61;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return z;
        }
        throw null;
    }
}
