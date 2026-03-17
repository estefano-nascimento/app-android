package com.xpinc.soma.donutchart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xp.xpcharts.chart.donut.DonutChartView;
import com.xpinc.soma.donutchart.R;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewSomaDonutChartBinding implements ViewBinding {
    private final DonutChartView ColorUtils;
    public final DonutChartView IsEnabledMessage;

    private ViewSomaDonutChartBinding(DonutChartView donutChartView, DonutChartView donutChartView2) {
        this.ColorUtils = donutChartView;
        this.IsEnabledMessage = donutChartView2;
    }

    public static ViewSomaDonutChartBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        DonutChartView donutChartView = (DonutChartView) viewInflate;
        return new ViewSomaDonutChartBinding(donutChartView, donutChartView);
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtils;
    }
}
