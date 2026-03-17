package com.xpinc.soma.donutchart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.donutchart.R;
import com.xpinc.soma.donutchart.SomaDonutChart;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaDonutChartSimpleLabelBinding implements ViewBinding {
    public final SomaDonutChart FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    private SomaDonutChartSimpleLabelBinding(ConstraintLayout constraintLayout, SomaDonutChart somaDonutChart, SomaTextView somaTextView) {
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = somaDonutChart;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static SomaDonutChartSimpleLabelBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtils;
        SomaDonutChart somaDonutChart = (SomaDonutChart) ViewBindings.findChildViewById(viewInflate, i);
        if (somaDonutChart != null) {
            i = R.id.ColorUtilsCompanion;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                return new SomaDonutChartSimpleLabelBinding((ConstraintLayout) viewInflate, somaDonutChart, somaTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessage;
    }
}
