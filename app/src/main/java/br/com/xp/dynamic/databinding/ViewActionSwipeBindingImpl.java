package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.ButtonVO;
import br.com.xp.shared.binding.BindingAdapters;
import br.com.xpinc.credit.servicecore.R;

/* JADX INFO: loaded from: classes2.dex */
public class ViewActionSwipeBindingImpl extends ViewActionSwipeBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    private static final SparseIntArray ToggleMessageCompanion = null;
    private long WakelockPlusApiCompanion;

    public ViewActionSwipeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, IsEnabledMessage, ToggleMessageCompanion));
    }

    private ViewActionSwipeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (TextView) objArr[1], (ImageView) objArr[2], (ConstraintLayout) objArr[0]);
        this.WakelockPlusApiCompanion = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        this.FlutterError.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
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
        int i3 = ToggleMessage + 97;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.WakelockPlusApiCodec == i) {
                ColorUtilsCompanion((ButtonVO) obj);
                return true;
            }
            int i4 = ToggleMessage + 73;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = BR.WakelockPlusApiCodec;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.databinding.ViewActionSwipeBinding
    public final void ColorUtilsCompanion(ButtonVO buttonVO) {
        this.ColorUtils = buttonVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String color;
        String textColor;
        String image;
        String title;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        ButtonVO buttonVO = this.ColorUtils;
        long j2 = j & 3;
        if (j2 == 0 || buttonVO == null) {
            color = null;
            textColor = null;
            image = null;
            title = null;
        } else {
            color = buttonVO.getColor();
            textColor = buttonVO.getTextColor();
            image = buttonVO.getImage();
            title = buttonVO.getTitle();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.IsEnabledMessageCompanion, title);
            BindingAdapters.FlutterError(this.IsEnabledMessageCompanion, textColor);
            BindingAdapters.ColorUtilsCompanion(this.FlutterError, image);
            BindingAdapters.IsEnabledMessageCompanion(1905144204, R.raw.IsEnabledMessage(), new Object[]{this.ColorUtilsCompanion, color}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1905144202, R.raw.IsEnabledMessage());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 117;
        int i5 = i4 % 128;
        ToggleMessage = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 49;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
