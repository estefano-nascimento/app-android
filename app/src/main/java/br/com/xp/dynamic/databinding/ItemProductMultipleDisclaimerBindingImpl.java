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
import br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO;
import br.com.xp.shared.binding.BindingAdapters;

/* JADX INFO: loaded from: classes2.dex */
public class ItemProductMultipleDisclaimerBindingImpl extends ItemProductMultipleDisclaimerBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray FlutterError = null;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private long ToggleMessage;
    private final ConstraintLayout WakelockPlusApi;

    public ItemProductMultipleDisclaimerBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtils, FlutterError));
    }

    private ItemProductMultipleDisclaimerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[1], (TextView) objArr[2]);
        this.ToggleMessage = -1L;
        this.ColorUtilsCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            int i3 = Messages_gKt + 53;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            FlutterError((ProductDetailDisclaimerVO) obj);
            z = true;
        } else {
            int i5 = WakelockPlusApiCompanion + 99;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            z = false;
        }
        int i7 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i7 % 128;
        if (i7 % 2 != 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.databinding.ItemProductMultipleDisclaimerBinding
    public final void FlutterError(ProductDetailDisclaimerVO productDetailDisclaimerVO) {
        this.IsEnabledMessage = productDetailDisclaimerVO;
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String title;
        String icon;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        ProductDetailDisclaimerVO productDetailDisclaimerVO = this.IsEnabledMessage;
        long j2 = j & 3;
        if (j2 == 0 || productDetailDisclaimerVO == null) {
            title = null;
            icon = null;
        } else {
            title = productDetailDisclaimerVO.getTitle();
            icon = productDetailDisclaimerVO.getIcon();
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(this.ColorUtilsCompanion, icon);
            TextViewBindingAdapter.setText(this.IsEnabledMessageCompanion, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion + 35;
        int i5 = i4 % 128;
        Messages_gKt = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 35;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 80 / 0;
        }
        return false;
    }
}
