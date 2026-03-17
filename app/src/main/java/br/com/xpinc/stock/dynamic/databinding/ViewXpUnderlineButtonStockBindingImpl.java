package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;

/* JADX INFO: loaded from: classes3.dex */
public class ViewXpUnderlineButtonStockBindingImpl extends ViewXpUnderlineButtonStockBinding {
    private static final SparseIntArray ColorUtilsCompanion = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private long FlutterError;
    private final LinearLayout ToggleMessageCompanion;

    public ViewXpUnderlineButtonStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessage, ColorUtilsCompanion));
    }

    private ViewXpUnderlineButtonStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPUnderButtonStock) objArr[1]);
        this.FlutterError = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ToggleMessageCompanion = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.FlutterError = 2L;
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
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 77;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = BR.FlutterError;
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (BR.FlutterError == i) {
            int i5 = WakelockPlusApi + 3;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessage((ButtonVO) obj);
            z = true;
        } else {
            z = false;
        }
        int i7 = ToggleMessage + 3;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return z;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewXpUnderlineButtonStockBinding
    public final void IsEnabledMessage(ButtonVO buttonVO) {
        this.ColorUtils = buttonVO;
        synchronized (this) {
            this.FlutterError |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.FlutterError;
            this.FlutterError = 0L;
        }
        ButtonVO buttonVO = this.ColorUtils;
        long j2 = j & 3;
        String title = (j2 == 0 || buttonVO == null) ? null : buttonVO.getTitle();
        if (j2 != 0) {
            this.IsEnabledMessageCompanion.setButtonText(title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 117;
        WakelockPlusApi = i4 % 128;
        return true ^ (i4 % 2 == 0);
    }
}
