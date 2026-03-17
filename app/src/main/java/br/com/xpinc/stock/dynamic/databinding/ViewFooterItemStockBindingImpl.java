package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup;
import br.com.xpinc.stock.dynamic.data.model.FooterItemVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewFooterItemStockBindingImpl extends ViewFooterItemStockBinding {
    private static final SparseIntArray FlutterError = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    public ViewFooterItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, IsEnabledMessageCompanion, FlutterError));
    }

    private ViewFooterItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (SomaTextView) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.ColorUtils.setTag(null);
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
        int i3 = ToggleMessageCompanion + 91;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError != i) {
            return false;
        }
        int i5 = ToggleMessageCompanion + 39;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        IsEnabledMessageCompanion((FooterItemVO) obj);
        return true;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewFooterItemStockBinding
    public final void IsEnabledMessageCompanion(FooterItemVO footerItemVO) {
        this.ColorUtilsCompanion = footerItemVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String color;
        String value;
        String title;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        FooterItemVO footerItemVO = this.ColorUtilsCompanion;
        long j2 = j & 3;
        if (j2 == 0 || footerItemVO == null) {
            color = null;
            value = null;
            title = null;
        } else {
            color = footerItemVO.getColor();
            value = footerItemVO.getValue();
            title = footerItemVO.getTitle();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.IsEnabledMessage, title);
            TextViewBindingAdapter.setText(this.ColorUtils, value);
            PopulateItemsViewGroup.setTextColor(this.ColorUtils, color);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt;
        int i5 = i4 + 17;
        ToggleMessageCompanion = i5 % 128;
        boolean z = i5 % 2 != 0;
        int i6 = i4 + 51;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
