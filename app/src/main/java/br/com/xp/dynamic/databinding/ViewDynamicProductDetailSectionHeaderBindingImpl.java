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
import br.com.xp.dynamic.data.model.ProductDetailSectionHeaderVO;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicProductDetailSectionHeaderBindingImpl extends ViewDynamicProductDetailSectionHeaderBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray Messages_gKt;
    private static int WakelockPlusApiCodec = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final View.OnClickListener ToggleMessageCompanion;
    private long WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompat, 3);
        sparseIntArray.put(R.id.MediaDescriptionCompatApi23Impl, 4);
        int i = WakelockPlusApiCodec + 85;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicProductDetailSectionHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, WakelockPlusApiCompanion, Messages_gKt));
    }

    private ViewDynamicProductDetailSectionHeaderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (View) objArr[3], (TextView) objArr[2], (TextView) objArr[1], (View) objArr[4]);
        this.WakelockPlusApi = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtils.setTag(null);
        this.FlutterError.setTag(null);
        setRootTag(view);
        this.ToggleMessageCompanion = new OnClickListener(this, 1);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            IsEnabledMessage((ProductDetailSectionHeaderVO) obj);
            int i5 = WakelockPlusApiCompanioncodec2 + 65;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (BR.ToggleMessage != i) {
            return false;
        }
        int i7 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        int i8 = i7 % 2;
        ColorUtilsCompanion((ActionControl) obj);
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDetailSectionHeaderBinding
    public final void IsEnabledMessage(ProductDetailSectionHeaderVO productDetailSectionHeaderVO) {
        this.ColorUtilsCompanion = productDetailSectionHeaderVO;
        synchronized (this) {
            this.WakelockPlusApi |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicProductDetailSectionHeaderBinding
    public final void ColorUtilsCompanion(ActionControl actionControl) {
        this.IsEnabledMessageCompanion = actionControl;
        synchronized (this) {
            this.WakelockPlusApi |= 2;
        }
        notifyPropertyChanged(BR.ToggleMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String actionTitle;
        String title;
        synchronized (this) {
            j = this.WakelockPlusApi;
            this.WakelockPlusApi = 0L;
        }
        ProductDetailSectionHeaderVO productDetailSectionHeaderVO = this.ColorUtilsCompanion;
        ActionControl actionControl = this.IsEnabledMessageCompanion;
        long j2 = 5 & j;
        if (j2 == 0 || productDetailSectionHeaderVO == null) {
            actionTitle = null;
            title = null;
        } else {
            actionTitle = productDetailSectionHeaderVO.getActionTitle();
            title = productDetailSectionHeaderVO.getTitle();
        }
        if ((j & 4) != 0) {
            this.ColorUtils.setOnClickListener(this.ToggleMessageCompanion);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.ColorUtils, actionTitle);
            TextViewBindingAdapter.setText(this.FlutterError, title);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        ProductDetailSectionHeaderVO productDetailSectionHeaderVO = this.ColorUtilsCompanion;
        ActionControl actionControl = this.IsEnabledMessageCompanion;
        if (actionControl != null) {
            int i5 = WakelockPlusApiCompanioncodec2 + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            if (productDetailSectionHeaderVO != null) {
                actionControl.onActionSelected(productDetailSectionHeaderVO.getAction());
            }
        }
        int i6 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2;
        int i5 = i4 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        boolean z = i5 % 2 != 0;
        int i6 = i4 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 85 / 0;
        }
        return z;
    }
}
