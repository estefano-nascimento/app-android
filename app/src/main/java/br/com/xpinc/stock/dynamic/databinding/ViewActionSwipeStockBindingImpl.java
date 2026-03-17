package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewActionSwipeStockBindingImpl extends ViewActionSwipeStockBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static final SparseIntArray WakelockPlusApi = null;
    private static int WakelockPlusApiCompanion;
    private long ToggleMessageCompanion;

    public ViewActionSwipeStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, IsEnabledMessageCompanion, WakelockPlusApi));
    }

    private ViewActionSwipeStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (ImageView) objArr[2], (ConstraintLayout) objArr[0]);
        this.ToggleMessageCompanion = -1L;
        this.FlutterError.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.ColorUtils.setTag(null);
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
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i3 % 128;
        Object obj2 = null;
        if (i3 % 2 != 0) {
            if (BR.FlutterError == i) {
                FlutterError((ButtonVO) obj);
                z = true;
            } else {
                z = false;
            }
            int i4 = Messages_gKt + 89;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return z;
            }
            throw null;
        }
        int i5 = BR.FlutterError;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewActionSwipeStockBinding
    public final void FlutterError(ButtonVO buttonVO) {
        this.IsEnabledMessage = buttonVO;
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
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
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        ButtonVO buttonVO = this.IsEnabledMessage;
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
            TextViewBindingAdapter.setText(this.FlutterError, title);
            BindingAdapters.ColorUtilsCompanion(this.FlutterError, textColor);
            BindingAdapters.ColorUtils(this.ColorUtilsCompanion, image);
            BindingAdapters.ColorUtils(this.ColorUtils, color);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
