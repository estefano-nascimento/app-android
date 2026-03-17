package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.chart.bar.BarChartAdapter;
import br.com.xp.components.chart.bar.XPBarChart;
import br.com.xp.dynamic.data.model.WealthBarChartVO;
import br.com.xp.dynamic.presentation.adapter.DynamicAdapter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewWealthBarChartDatabindingBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    public final LinearLayout ColorUtils;

    @Bindable
    protected BarChartAdapter ColorUtilsCompanion;

    @Bindable
    protected WealthBarChartVO FlutterError;
    public final XPBarChart IsEnabledMessage;

    @Bindable
    protected DynamicAdapter IsEnabledMessageCompanion;
    public final RecyclerView WakelockPlusApiCompanion;

    public abstract void ColorUtilsCompanion(BarChartAdapter barChartAdapter);

    public abstract void ColorUtilsCompanion(DynamicAdapter dynamicAdapter);

    public abstract void IsEnabledMessage(WealthBarChartVO wealthBarChartVO);

    protected ViewWealthBarChartDatabindingBinding(Object obj, View view, XPBarChart xPBarChart, LinearLayout linearLayout, RecyclerView recyclerView) {
        super(obj, view, 0);
        this.IsEnabledMessage = xPBarChart;
        this.ColorUtils = linearLayout;
        this.WakelockPlusApiCompanion = recyclerView;
    }

    public final WealthBarChartVO ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        WealthBarChartVO wealthBarChartVO = this.FlutterError;
        int i5 = i3 + 37;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return wealthBarChartVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
