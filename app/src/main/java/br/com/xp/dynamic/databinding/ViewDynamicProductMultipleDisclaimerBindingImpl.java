package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.component.XPDynamicProductMultipleDisclaimerView;
import br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO;
import br.com.xp.dynamic.data.model.ProductDetailMultipleDisclaimerVO;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductMultipleDisclaimerBindingImpl extends ViewDynamicProductMultipleDisclaimerBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray IsEnabledMessage = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private long WakelockPlusApiCompanion;

    public ViewDynamicProductMultipleDisclaimerBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, FlutterError, IsEnabledMessage));
    }

    private ViewDynamicProductMultipleDisclaimerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (LinearLayout) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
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
        int i3 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 9 / 0;
            if (BR.WakelockPlusApiCodec != i) {
                return false;
            }
        } else if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        FlutterError((ProductDetailMultipleDisclaimerVO) obj);
        int i5 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductMultipleDisclaimerBinding
    public final void FlutterError(ProductDetailMultipleDisclaimerVO productDetailMultipleDisclaimerVO) {
        this.ColorUtilsCompanion = productDetailMultipleDisclaimerVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        ProductDetailMultipleDisclaimerVO productDetailMultipleDisclaimerVO = this.ColorUtilsCompanion;
        long j2 = j & 3;
        List<ProductDetailDisclaimerVO> items = (j2 == 0 || productDetailMultipleDisclaimerVO == null) ? null : productDetailMultipleDisclaimerVO.getItems();
        if (j2 != 0) {
            XPDynamicProductMultipleDisclaimerView.addItems$dynamic_ricoRelease(this.ColorUtils, items);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 13;
        int i5 = i4 % 128;
        ToggleMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 29;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
