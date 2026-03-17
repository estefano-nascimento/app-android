package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import br.com.xpinc.stock.widget.xpviewcomponents.XPButtonStock;

/* JADX INFO: loaded from: classes3.dex */
public class ViewXpbuttonStockBindingImpl extends ViewXpbuttonStockBinding {
    private static final SparseIntArray ColorUtilsCompanion = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private long IsEnabledMessageCompanion;
    private final LinearLayout ToggleMessage;

    public ViewXpbuttonStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessage, ColorUtilsCompanion));
    }

    private ViewXpbuttonStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPButtonStock) objArr[1]);
        this.IsEnabledMessageCompanion = -1L;
        this.ColorUtils.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ToggleMessage = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 37;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError == i) {
            ColorUtilsCompanion((ButtonVO) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = Messages_gKt + 1;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewXpbuttonStockBinding
    public final void ColorUtilsCompanion(ButtonVO buttonVO) {
        this.FlutterError = buttonVO;
        synchronized (this) {
            this.IsEnabledMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String color;
        String textColor;
        Boolean boolIsLoading;
        String title;
        synchronized (this) {
            j = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = 0L;
        }
        ButtonVO buttonVO = this.FlutterError;
        long j2 = j & 3;
        if (j2 == 0 || buttonVO == null) {
            color = null;
            textColor = null;
            boolIsLoading = null;
            title = null;
        } else {
            color = buttonVO.getColor();
            textColor = buttonVO.getTextColor();
            boolIsLoading = buttonVO.isLoading();
            title = buttonVO.getTitle();
        }
        if (j2 != 0) {
            BindingAdapters.FlutterError(this.ColorUtils, color);
            this.ColorUtils.setButtonText(title);
            br.com.xpinc.stock.widget.xpviewcomponents.binding.BindingAdapters.ColorUtils(this.ColorUtils, textColor);
            XPDynamicButtonsViewGroupStock.IsEnabledMessage(this.ColorUtils, boolIsLoading, textColor);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 27;
        int i5 = i4 % 128;
        WakelockPlusApi = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 63;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
