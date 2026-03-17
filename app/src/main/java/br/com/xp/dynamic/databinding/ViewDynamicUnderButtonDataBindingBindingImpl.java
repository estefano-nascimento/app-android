package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPUnderButton;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.ClickControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicUnderButtonDataBindingBindingImpl extends ViewDynamicUnderButtonDataBindingBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static final SparseIntArray IsEnabledMessageCompanion = null;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final View.OnClickListener Messages_gKt;
    private long ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApi;

    public ViewDynamicUnderButtonDataBindingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, FlutterError, IsEnabledMessageCompanion));
    }

    private ViewDynamicUnderButtonDataBindingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPUnderButton) objArr[1]);
        this.ToggleMessageCompanion = -1L;
        this.ColorUtils.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        this.Messages_gKt = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            FlutterError((SimpleVO) obj);
            int i3 = ToggleMessage + 53;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (BR.ToggleMessage != i) {
                return false;
            }
            int i5 = WakelockPlusApiCompanion + 49;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessage((ClickControl) obj);
            if (i6 != 0) {
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }
        int i7 = WakelockPlusApiCompanion + 27;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicUnderButtonDataBindingBinding
    public final void FlutterError(SimpleVO simpleVO) {
        this.ColorUtilsCompanion = simpleVO;
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicUnderButtonDataBindingBinding
    public final void IsEnabledMessage(ClickControl clickControl) {
        this.IsEnabledMessage = clickControl;
        synchronized (this) {
            this.ToggleMessageCompanion |= 2;
        }
        notifyPropertyChanged(BR.ToggleMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        SimpleVO simpleVO = this.ColorUtilsCompanion;
        ClickControl clickControl = this.IsEnabledMessage;
        long j2 = 5 & j;
        String title = (j2 == 0 || simpleVO == null) ? null : simpleVO.getTitle();
        if ((j & 4) != 0) {
            this.ColorUtils.setOnClickListener(this.Messages_gKt);
        }
        if (j2 != 0) {
            XPUnderButton.setUnderButtonText(this.ColorUtils, title);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        ClickControl clickControl = this.IsEnabledMessage;
        if (clickControl != null) {
            int i3 = WakelockPlusApiCompanion + 65;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            clickControl.onClicked();
            if (i4 != 0) {
                throw null;
            }
            int i5 = WakelockPlusApiCompanion + 45;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        int i7 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 83 / 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 5;
        int i5 = i4 % 128;
        WakelockPlusApiCompanion = i5;
        boolean z = i4 % 2 == 0;
        int i6 = i5 + 113;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
