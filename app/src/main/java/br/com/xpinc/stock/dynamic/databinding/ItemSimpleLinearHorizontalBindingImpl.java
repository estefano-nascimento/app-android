package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.data.model.SimpleHorizontalItemVO;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.XPLinearHorizontalViewRendererDataBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemSimpleLinearHorizontalBindingImpl extends ItemSimpleLinearHorizontalBinding {
    private static final SparseIntArray ColorUtilsCompanion = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private long ColorUtils;
    private final RelativeLayout FlutterError;
    private final SomaTextView Messages_gKt;
    private final SomaTextView WakelockPlusApiCompanion;

    public ItemSimpleLinearHorizontalBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, IsEnabledMessageCompanion, ColorUtilsCompanion));
    }

    private ItemSimpleLinearHorizontalBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view);
        this.ColorUtils = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.FlutterError = relativeLayout;
        relativeLayout.setTag(null);
        SomaTextView somaTextView = (SomaTextView) objArr[1];
        this.WakelockPlusApiCompanion = somaTextView;
        somaTextView.setTag(null);
        SomaTextView somaTextView2 = (SomaTextView) objArr[2];
        this.Messages_gKt = somaTextView2;
        somaTextView2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtils = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtils != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        if (BR.FlutterError == i) {
            int i3 = ToggleMessage + 121;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            ColorUtilsCompanion((SimpleHorizontalItemVO) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = ToggleMessage + 11;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ItemSimpleLinearHorizontalBinding
    public final void ColorUtilsCompanion(SimpleHorizontalItemVO simpleHorizontalItemVO) {
        this.IsEnabledMessage = simpleHorizontalItemVO;
        synchronized (this) {
            this.ColorUtils |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String label;
        Integer valueColor;
        String value;
        synchronized (this) {
            j = this.ColorUtils;
            this.ColorUtils = 0L;
        }
        SimpleHorizontalItemVO simpleHorizontalItemVO = this.IsEnabledMessage;
        long j2 = j & 3;
        if (j2 == 0 || simpleHorizontalItemVO == null) {
            label = null;
            valueColor = null;
            value = null;
        } else {
            label = simpleHorizontalItemVO.getLabel();
            valueColor = simpleHorizontalItemVO.getValueColor();
            value = simpleHorizontalItemVO.getValue();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanion, label);
            TextViewBindingAdapter.setText(this.Messages_gKt, value);
            XPLinearHorizontalViewRendererDataBinding.setTextColor$dynamic_release(this.Messages_gKt, valueColor);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 33;
        int i5 = i4 % 128;
        WakelockPlusApi = i5;
        boolean z = !(i4 % 2 == 0);
        int i6 = i5 + 37;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
