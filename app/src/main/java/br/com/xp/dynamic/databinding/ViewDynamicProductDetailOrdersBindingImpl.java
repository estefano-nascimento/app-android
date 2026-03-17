package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.ProductDetailOrdersVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.presentation.adapter.Dynamic;
import br.com.xp.dynamic.presentation.adapter.DynamicAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductDetailOrdersBindingImpl extends ViewDynamicProductDetailOrdersBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int WakelockPlusApiCompanioncodec2;
    private final ConstraintLayout WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStubProxy, 3);
        sparseIntArray.put(R.id.RatingCompatStarStyle, 4);
        int i = WakelockPlusApiCompanioncodec2 + 51;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicProductDetailOrdersBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ToggleMessage, Messages_gKt));
    }

    private ViewDynamicProductDetailOrdersBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[3], (RecyclerView) objArr[2], (TextView) objArr[1], (View) objArr[4]);
        this.WakelockPlusApiCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApi = constraintLayout;
        constraintLayout.setTag(null);
        this.FlutterError.setTag(null);
        this.IsEnabledMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 4L;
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            ColorUtilsCompanion((ProductDetailOrdersVO) obj);
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 / 4;
            }
        } else {
            if (BR.ToggleMessageCompanion != i) {
                return false;
            }
            ColorUtilsCompanion((Dynamic) obj);
        }
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDetailOrdersBinding
    public final void ColorUtilsCompanion(ProductDetailOrdersVO productDetailOrdersVO) {
        this.ColorUtilsCompanion = productDetailOrdersVO;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDetailOrdersBinding
    public final void ColorUtilsCompanion(Dynamic dynamic) {
        this.ColorUtils = dynamic;
        synchronized (this) {
            this.WakelockPlusApiCompanion |= 2;
        }
        notifyPropertyChanged(BR.ToggleMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String title;
        List<SimpleVO> orders;
        synchronized (this) {
            j = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanion = 0L;
        }
        ProductDetailOrdersVO productDetailOrdersVO = this.ColorUtilsCompanion;
        Dynamic dynamic = this.ColorUtils;
        long j2 = 5 & j;
        if (j2 == 0 || productDetailOrdersVO == null) {
            title = null;
            orders = null;
        } else {
            title = productDetailOrdersVO.getTitle();
            orders = productDetailOrdersVO.getOrders();
        }
        if ((j & 6) != 0) {
            DynamicAdapter.setDynamicAdapter$dynamic_ricoRelease(this.FlutterError, dynamic);
        }
        if (j2 != 0) {
            DynamicAdapter.setVos$dynamic_ricoRelease(this.FlutterError, orders);
            TextViewBindingAdapter.setText(this.IsEnabledMessage, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
