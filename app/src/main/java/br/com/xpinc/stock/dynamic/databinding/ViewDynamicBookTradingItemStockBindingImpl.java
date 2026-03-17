package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.data.model.BookVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicBookTradingItemStockBindingImpl extends ViewDynamicBookTradingItemStockBinding {
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray WakelockPlusApi = null;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessage;

    public ViewDynamicBookTradingItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, Messages_gKt, WakelockPlusApi));
    }

    private ViewDynamicBookTradingItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1], (SomaTextView) objArr[2], (SomaTextView) objArr[4], (SomaTextView) objArr[3], (ConstraintLayout) objArr[0]);
        this.ToggleMessage = -1L;
        this.FlutterError.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.ColorUtils.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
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
        int i2 = 2 % 2;
        if (BR.FlutterError != i) {
            int i3 = WakelockPlusApiCompanion + 119;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = WakelockPlusApiCompanion + 63;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        ColorUtilsCompanion((BookVO) obj);
        int i7 = WakelockPlusApiCompanion + 33;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    private void ColorUtilsCompanion(BookVO bookVO) {
        this.IsEnabledMessageCompanion = bookVO;
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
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
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        BookVO bookVO = this.IsEnabledMessageCompanion;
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
            TextViewBindingAdapter.setText(this.FlutterError, purchaseQuantity);
            TextViewBindingAdapter.setText(this.ColorUtilsCompanion, purchaseValue);
            TextViewBindingAdapter.setText(this.ColorUtils, sellQuantity);
            TextViewBindingAdapter.setText(this.IsEnabledMessage, sellValue);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion + 101;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 61;
        WakelockPlusApiCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 77 / 0;
        }
        return false;
    }
}
