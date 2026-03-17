package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPButton;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.component.XPDynamicButtonsViewGroup;
import br.com.xp.dynamic.data.model.ButtonVO;
import br.com.xp.shared.binding.BindingAdapters;

/* JADX INFO: loaded from: classes2.dex */
public class ViewXpbuttonBindingImpl extends ViewXpbuttonBinding {
    private static final SparseIntArray ColorUtilsCompanion = null;
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private long IsEnabledMessageCompanion;
    private final LinearLayout WakelockPlusApi;

    public ViewXpbuttonBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, FlutterError, ColorUtilsCompanion));
    }

    private ViewXpbuttonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPButton) objArr[1]);
        this.IsEnabledMessageCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApi = linearLayout;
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
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        FlutterError((ButtonVO) obj);
        int i5 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewXpbuttonBinding
    public final void FlutterError(ButtonVO buttonVO) {
        this.ColorUtils = buttonVO;
        synchronized (this) {
            this.IsEnabledMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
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
        ButtonVO buttonVO = this.ColorUtils;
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
            this.IsEnabledMessage.setButtonText(title);
            BindingAdapters.ColorUtilsCompanion(this.IsEnabledMessage, color);
            XPDynamicButtonsViewGroup.showButtonLoading(this.IsEnabledMessage, boolIsLoading, textColor);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
