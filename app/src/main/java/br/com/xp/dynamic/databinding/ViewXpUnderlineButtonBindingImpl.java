package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.ButtonVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewXpUnderlineButtonBindingImpl extends ViewXpUnderlineButtonBinding {
    private static final SparseIntArray ColorUtilsCompanion = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private long IsEnabledMessage;
    private final LinearLayout WakelockPlusApi;

    public ViewXpUnderlineButtonBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessageCompanion, ColorUtilsCompanion));
    }

    private ViewXpUnderlineButtonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPUnderButton) objArr[1]);
        this.IsEnabledMessage = -1L;
        this.ColorUtils.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApi = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessage = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 39;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            ColorUtilsCompanion((ButtonVO) obj);
            return true;
        }
        int i5 = ToggleMessage + 79;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBinding
    public final void ColorUtilsCompanion(ButtonVO buttonVO) {
        this.FlutterError = buttonVO;
        synchronized (this) {
            this.IsEnabledMessage |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.IsEnabledMessage;
            this.IsEnabledMessage = 0L;
        }
        ButtonVO buttonVO = this.FlutterError;
        long j2 = j & 3;
        String title = (j2 == 0 || buttonVO == null) ? null : buttonVO.getTitle();
        if (j2 != 0) {
            this.ColorUtils.setButtonText(title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage;
        int i5 = i4 + 9;
        ToggleMessageCompanion = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 45;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
