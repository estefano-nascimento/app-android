package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.ProductDetailTextVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductDetailTextBindingImpl extends ViewDynamicProductDetailTextBinding {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static final SparseIntArray WakelockPlusApiCompanion = null;
    private long ToggleMessage;

    public ViewDynamicProductDetailTextBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, FlutterError, WakelockPlusApiCompanion));
    }

    private ViewDynamicProductDetailTextBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[0], (TextView) objArr[2], (TextView) objArr[1]);
        this.ToggleMessage = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        this.ColorUtils.setTag(null);
        this.IsEnabledMessage.setTag(null);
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
        int i3 = ToggleMessageCompanion + 73;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        int i5 = Messages_gKt + 45;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        ColorUtilsCompanion((ProductDetailTextVO) obj);
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDetailTextBinding
    public final void ColorUtilsCompanion(ProductDetailTextVO productDetailTextVO) {
        this.ColorUtilsCompanion = productDetailTextVO;
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String title;
        String body;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        ProductDetailTextVO productDetailTextVO = this.ColorUtilsCompanion;
        long j2 = j & 3;
        if (j2 == 0 || productDetailTextVO == null) {
            title = null;
            body = null;
        } else {
            title = productDetailTextVO.getTitle();
            body = productDetailTextVO.getBody();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.ColorUtils, body);
            TextViewBindingAdapter.setText(this.IsEnabledMessage, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion;
        int i5 = i4 + 65;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 115;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
