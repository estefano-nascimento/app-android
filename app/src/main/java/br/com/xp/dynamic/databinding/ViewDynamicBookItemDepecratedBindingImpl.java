package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.BookVO;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicBookItemDepecratedBindingImpl extends ViewDynamicBookItemDepecratedBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray IsEnabledMessageCompanion = null;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long ColorUtilsCompanion;
    private final RelativeLayout IsEnabledMessage;
    private final TextView Messages_gKt;
    private final TextView ToggleMessage;
    private final TextView ToggleMessageCompanion;
    private final TextView WakelockPlusApiCompanion;

    public ViewDynamicBookItemDepecratedBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ColorUtils, IsEnabledMessageCompanion));
    }

    private ViewDynamicBookItemDepecratedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view);
        this.ColorUtilsCompanion = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.IsEnabledMessage = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.Messages_gKt = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[2];
        this.ToggleMessageCompanion = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[3];
        this.ToggleMessage = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[4];
        this.WakelockPlusApiCompanion = textView4;
        textView4.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtilsCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtilsCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 15 / 0;
            if (BR.WakelockPlusApiCodec != i) {
                return false;
            }
        } else if (BR.WakelockPlusApiCodec != i) {
            return false;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        ColorUtilsCompanion((BookVO) obj);
        return true;
    }

    private void ColorUtilsCompanion(BookVO bookVO) {
        this.FlutterError = bookVO;
        synchronized (this) {
            this.ColorUtilsCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String purchaseQuantity;
        String sellQuantity;
        String purchaseValue;
        String sellValue;
        synchronized (this) {
            j = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = 0L;
        }
        BookVO bookVO = this.FlutterError;
        long j2 = j & 3;
        if (j2 == 0 || bookVO == null) {
            purchaseQuantity = null;
            sellQuantity = null;
            purchaseValue = null;
            sellValue = null;
        } else {
            purchaseQuantity = bookVO.getPurchaseQuantity();
            sellQuantity = bookVO.getSellQuantity();
            purchaseValue = bookVO.getPurchaseValue();
            sellValue = bookVO.getSellValue();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.Messages_gKt, purchaseQuantity);
            TextViewBindingAdapter.setText(this.ToggleMessageCompanion, purchaseValue);
            TextViewBindingAdapter.setText(this.ToggleMessage, sellValue);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanion, sellQuantity);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApi = i4 % 128;
        return true ^ (i4 % 2 == 0);
    }
}
