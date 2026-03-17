package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.ProductDetailHeaderVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductDetailHeaderBindingImpl extends ViewDynamicProductDetailHeaderBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 0;
    private static final SparseIntArray ToggleMessage;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.MediaDescriptionCompatApi23Impl, 3);
        int i = Messages_gKt + 93;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicProductDetailHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessageCompanion, ToggleMessage));
    }

    private ViewDynamicProductDetailHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (TextView) objArr[2], (TextView) objArr[1], (View) objArr[3]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.FlutterError.setTag(null);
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
        int i3 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        ColorUtils((ProductDetailHeaderVO) obj);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDetailHeaderBinding
    public final void ColorUtils(ProductDetailHeaderVO productDetailHeaderVO) {
        this.IsEnabledMessage = productDetailHeaderVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String title;
        String name;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        ProductDetailHeaderVO productDetailHeaderVO = this.IsEnabledMessage;
        long j2 = j & 3;
        if (j2 == 0 || productDetailHeaderVO == null) {
            title = null;
            name = null;
        } else {
            title = productDetailHeaderVO.getTitle();
            name = productDetailHeaderVO.getName();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.ColorUtilsCompanion, name);
            TextViewBindingAdapter.setText(this.FlutterError, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
