package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.ClickControl;
import br.com.xpinc.stock.dynamic.generated.callback.OnClickListener;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicUnderButtonDataBindingStockBindingImpl extends ViewDynamicUnderButtonDataBindingStockBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray IsEnabledMessage = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private long Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    private final View.OnClickListener WakelockPlusApiCompanion;

    public ViewDynamicUnderButtonDataBindingStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, FlutterError, IsEnabledMessage));
    }

    private ViewDynamicUnderButtonDataBindingStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPUnderButtonStock) objArr[1]);
        this.Messages_gKt = -1L;
        this.ColorUtils.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanion = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Messages_gKt != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 107;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError == i) {
            FlutterError((SimpleVO) obj);
        } else {
            if (BR.IsEnabledMessage != i) {
                return false;
            }
            ColorUtils((ClickControl) obj);
        }
        int i5 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicUnderButtonDataBindingStockBinding
    public final void FlutterError(SimpleVO simpleVO) {
        this.IsEnabledMessageCompanion = simpleVO;
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicUnderButtonDataBindingStockBinding
    public final void ColorUtils(ClickControl clickControl) {
        this.ColorUtilsCompanion = clickControl;
        synchronized (this) {
            this.Messages_gKt |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        SimpleVO simpleVO = this.IsEnabledMessageCompanion;
        ClickControl clickControl = this.ColorUtilsCompanion;
        long j2 = 5 & j;
        String title = (j2 == 0 || simpleVO == null) ? null : simpleVO.getTitle();
        if ((j & 4) != 0) {
            this.ColorUtils.setOnClickListener(this.WakelockPlusApiCompanion);
        }
        if (j2 != 0) {
            XPUnderButtonStock.setUnderButtonText(this.ColorUtils, title);
        }
    }

    @Override // br.com.xpinc.stock.dynamic.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            ClickControl clickControl = this.ColorUtilsCompanion;
        } else {
            ClickControl clickControl2 = this.ColorUtilsCompanion;
            throw null;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 87;
        ToggleMessageCompanion = i4 % 128;
        return i4 % 2 != 0;
    }
}
