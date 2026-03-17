package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.InfoButtonVO;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicInfoButtonDataBindingBindingImpl extends ViewDynamicInfoButtonDataBindingBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static final SparseIntArray IsEnabledMessage = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApi;
    private final View.OnClickListener WakelockPlusApiCompanion;

    public ViewDynamicInfoButtonDataBindingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, ColorUtilsCompanion, IsEnabledMessage));
    }

    private ViewDynamicInfoButtonDataBindingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPUnderButton) objArr[1]);
        this.WakelockPlusApi = -1L;
        this.FlutterError.setTag(null);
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
            this.WakelockPlusApi = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 15;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            int i5 = ToggleMessageCompanion + 105;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                ColorUtils((InfoButtonVO) obj);
                int i6 = 48 / 0;
            } else {
                ColorUtils((InfoButtonVO) obj);
            }
            int i7 = Messages_gKt + 41;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            if (BR.ToggleMessage != i) {
                return false;
            }
            ColorUtilsCompanion((ActionControl) obj);
        }
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicInfoButtonDataBindingBinding
    public final void ColorUtils(InfoButtonVO infoButtonVO) {
        this.IsEnabledMessageCompanion = infoButtonVO;
        synchronized (this) {
            this.WakelockPlusApi |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicInfoButtonDataBindingBinding
    public final void ColorUtilsCompanion(ActionControl actionControl) {
        this.ColorUtils = actionControl;
        synchronized (this) {
            this.WakelockPlusApi |= 2;
        }
        notifyPropertyChanged(BR.ToggleMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApi;
            this.WakelockPlusApi = 0L;
        }
        InfoButtonVO infoButtonVO = this.IsEnabledMessageCompanion;
        ActionControl actionControl = this.ColorUtils;
        long j2 = 5 & j;
        String title = (j2 == 0 || infoButtonVO == null) ? null : infoButtonVO.getTitle();
        if ((j & 4) != 0) {
            this.FlutterError.setOnClickListener(this.WakelockPlusApiCompanion);
        }
        if (j2 != 0) {
            XPUnderButton.setUnderButtonText(this.FlutterError, title);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        InfoButtonVO infoButtonVO = this.IsEnabledMessageCompanion;
        ActionControl actionControl = this.ColorUtils;
        if (actionControl != null) {
            int i3 = Messages_gKt + 21;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (infoButtonVO != null) {
                actionControl.onActionSelected(infoButtonVO.getAction());
                int i5 = Messages_gKt + 47;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        int i7 = ToggleMessageCompanion + 81;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion;
        int i5 = i4 + 39;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 77;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
