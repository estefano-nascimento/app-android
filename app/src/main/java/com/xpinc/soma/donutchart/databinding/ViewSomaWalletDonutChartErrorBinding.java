package com.xpinc.soma.donutchart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.donutchart.R;
import com.xpinc.soma.donutchart.SomaDonutChart;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewSomaWalletDonutChartErrorBinding implements ViewBinding {
    private final ConstraintLayout ColorUtils;
    public final SomaDonutChart ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;

    private ViewSomaWalletDonutChartErrorBinding(ConstraintLayout constraintLayout, SomaDonutChart somaDonutChart, LinearLayout linearLayout, SomaTextView somaTextView, ImageView imageView) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = somaDonutChart;
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = imageView;
    }

    public static ViewSomaWalletDonutChartErrorBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id._BOUNDARY;
        SomaDonutChart somaDonutChart = (SomaDonutChart) ViewBindings.findChildViewById(viewInflate, i);
        if (somaDonutChart != null) {
            i = R.id.ICustomTabsCallback_Parcel;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
            if (linearLayout != null) {
                i = R.id.ICustomTabsService_Parcel;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    i = R.id.IPostMessageService;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView != null) {
                        return new ViewSomaWalletDonutChartErrorBinding((ConstraintLayout) viewInflate, somaDonutChart, linearLayout, somaTextView, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtils;
    }
}
