package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.component.XPDynamicMultipleLineChartView;
import br.com.xp.dynamic.data.model.WealthLineChartVO;
import br.com.xp.dynamic.presentation.adapter.renderers.SelectableTextViewRenderer;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicMultipleLineChartDataBindingBindingImpl extends ViewDynamicMultipleLineChartDataBindingBinding {
    private static int Messages_gKt = 1;
    private static final SparseIntArray ToggleMessage = null;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanion;
    private long ToggleMessageCompanion;

    public ViewDynamicMultipleLineChartDataBindingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, WakelockPlusApi, ToggleMessage));
    }

    private ViewDynamicMultipleLineChartDataBindingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPDynamicMultipleLineChartView) objArr[1], (LinearLayout) objArr[0]);
        this.ToggleMessageCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 8L;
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
        if (BR.WakelockPlusApi == i) {
            IsEnabledMessage((XPDynamicMultipleLineChartView.OnIndexerChangeListener) obj);
        } else if (BR.WakelockPlusApiCodec != i) {
            if (BR.WakelockPlusApiCompanionExternalSyntheticLambda1 != i) {
                return false;
            }
            ColorUtilsCompanion((SelectableTextViewRenderer.TextSelectedListener) obj);
        } else {
            int i3 = Messages_gKt + 81;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessageCompanion((WealthLineChartVO) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion((WealthLineChartVO) obj);
        }
        int i4 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicMultipleLineChartDataBindingBinding
    public final void IsEnabledMessage(XPDynamicMultipleLineChartView.OnIndexerChangeListener onIndexerChangeListener) {
        this.IsEnabledMessageCompanion = onIndexerChangeListener;
        synchronized (this) {
            this.ToggleMessageCompanion |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApi);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicMultipleLineChartDataBindingBinding
    public final void IsEnabledMessageCompanion(WealthLineChartVO wealthLineChartVO) {
        this.FlutterError = wealthLineChartVO;
        synchronized (this) {
            this.ToggleMessageCompanion |= 2;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicMultipleLineChartDataBindingBinding
    public final void ColorUtilsCompanion(SelectableTextViewRenderer.TextSelectedListener textSelectedListener) {
        this.ColorUtils = textSelectedListener;
        synchronized (this) {
            this.ToggleMessageCompanion |= 4;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCompanionExternalSyntheticLambda1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = 0L;
        }
        XPDynamicMultipleLineChartView.OnIndexerChangeListener onIndexerChangeListener = this.IsEnabledMessageCompanion;
        WealthLineChartVO wealthLineChartVO = this.FlutterError;
        SelectableTextViewRenderer.TextSelectedListener textSelectedListener = this.ColorUtils;
        if ((9 & j) != 0) {
            XPDynamicMultipleLineChartView.onIndexerChangeListener(this.IsEnabledMessage, onIndexerChangeListener);
        }
        if ((12 & j) != 0) {
            XPDynamicMultipleLineChartView.onTextSelectedListener(this.IsEnabledMessage, textSelectedListener);
        }
        if ((j & 10) != 0) {
            XPDynamicMultipleLineChartView.setChartData(this.IsEnabledMessage, wealthLineChartVO);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
