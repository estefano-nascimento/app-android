package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.chart.bar.BarChartAdapter;
import br.com.xp.components.chart.bar.XPBarChart;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WealthBarChartVO;
import br.com.xp.dynamic.presentation.adapter.DynamicAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewWealthBarChartDatabindingBindingImpl extends ViewWealthBarChartDatabindingBinding {
    private static int Messages_gKt = 0;
    private static final SparseIntArray ToggleMessageCompanion = null;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long ToggleMessage;

    public ViewWealthBarChartDatabindingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, WakelockPlusApi, ToggleMessageCompanion));
    }

    private ViewWealthBarChartDatabindingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPBarChart) objArr[1], (LinearLayout) objArr[0], (RecyclerView) objArr[2]);
        this.ToggleMessage = -1L;
        this.IsEnabledMessage.setTag(null);
        this.ColorUtils.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 8L;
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
        if (BR.WakelockPlusApiCodec == i) {
            int i3 = Messages_gKt + 77;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessage((WealthBarChartVO) obj);
        } else if (BR.IsEnabledMessage == i) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 21;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            ColorUtilsCompanion((DynamicAdapter) obj);
        } else {
            if (BR.ColorUtils != i) {
                int i7 = Messages_gKt + 89;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            ColorUtilsCompanion((BarChartAdapter) obj);
        }
        int i9 = Messages_gKt + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
        int i10 = i9 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewWealthBarChartDatabindingBinding
    public final void IsEnabledMessage(WealthBarChartVO wealthBarChartVO) {
        this.FlutterError = wealthBarChartVO;
        synchronized (this) {
            this.ToggleMessage |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewWealthBarChartDatabindingBinding
    public final void ColorUtilsCompanion(DynamicAdapter dynamicAdapter) {
        this.IsEnabledMessageCompanion = dynamicAdapter;
        synchronized (this) {
            this.ToggleMessage |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewWealthBarChartDatabindingBinding
    public final void ColorUtilsCompanion(BarChartAdapter barChartAdapter) {
        this.ColorUtilsCompanion = barChartAdapter;
        synchronized (this) {
            this.ToggleMessage |= 4;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ToggleMessage;
            this.ToggleMessage = 0L;
        }
        WealthBarChartVO wealthBarChartVO = this.FlutterError;
        DynamicAdapter dynamicAdapter = this.IsEnabledMessageCompanion;
        BarChartAdapter barChartAdapter = this.ColorUtilsCompanion;
        long j2 = 9 & j;
        List<SimpleVO> detail = (j2 == 0 || wealthBarChartVO == null) ? null : wealthBarChartVO.getDetail();
        if ((12 & j) != 0) {
            XPBarChart.IsEnabledMessageCompanion(this.IsEnabledMessage, barChartAdapter);
        }
        if ((j & 10) != 0) {
            DynamicAdapter.setDynamicAdapter$dynamic_ricoRelease(this.WakelockPlusApiCompanion, dynamicAdapter);
        }
        if (j2 != 0) {
            DynamicAdapter.setVos$dynamic_ricoRelease(this.WakelockPlusApiCompanion, detail);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i4 + 27;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 105;
        Messages_gKt = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
