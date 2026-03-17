package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.component.PopulateItemsViewGroup;
import br.com.xp.dynamic.data.model.FooterItemVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewFooterItemBindingImpl extends ViewFooterItemBinding {
    private static final SparseIntArray ColorUtils = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private long ToggleMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    public ViewFooterItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, IsEnabledMessageCompanion, ColorUtils));
    }

    private ViewFooterItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (TextView) objArr[1], (TextView) objArr[2]);
        this.ToggleMessageCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanion = constraintLayout;
        constraintLayout.setTag(null);
        this.FlutterError.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 2L;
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
        int i3 = Messages_gKt + 23;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        int i5 = ToggleMessage + 59;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        ColorUtils((FooterItemVO) obj);
        return i6 == 0;
    }

    @Override // br.com.xp.dynamic.databinding.ViewFooterItemBinding
    public final void ColorUtils(FooterItemVO footerItemVO) {
        this.IsEnabledMessage = footerItemVO;
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String color;
        String value;
        String title;
        synchronized (this) {
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        FooterItemVO footerItemVO = this.IsEnabledMessage;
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
            TextViewBindingAdapter.setText(this.FlutterError, title);
            TextViewBindingAdapter.setText(this.ColorUtilsCompanion, value);
            PopulateItemsViewGroup.setTextColor(this.ColorUtilsCompanion, color);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 65;
        Messages_gKt = i4 % 128;
        return true ^ (i4 % 2 == 0);
    }
}
