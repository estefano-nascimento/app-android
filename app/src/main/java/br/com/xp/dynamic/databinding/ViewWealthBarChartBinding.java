package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.chart.bar.XPBarChart;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewWealthBarChartBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;
    public final LinearLayout ColorUtilsCompanion;
    public final XPBarChart FlutterError;
    public final RecyclerView IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
        return linearLayoutFlutterError;
    }

    private ViewWealthBarChartBinding(LinearLayout linearLayout, XPBarChart xPBarChart, LinearLayout linearLayout2, RecyclerView recyclerView) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.FlutterError = xPBarChart;
        this.ColorUtilsCompanion = linearLayout2;
        this.IsEnabledMessage = recyclerView;
    }

    public static ViewWealthBarChartBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewWealthBarChartBinding viewWealthBarChartBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        int i5 = ColorUtils + 19;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewWealthBarChartBindingIsEnabledMessage;
    }

    private static ViewWealthBarChartBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewWealthBarChartBinding viewWealthBarChartBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.MediaBrowserCompatMediaBrowserImplApi215, (ViewGroup) null, false));
        int i4 = ColorUtils + 109;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return viewWealthBarChartBindingFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private static ViewWealthBarChartBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessageCompanion;
        XPBarChart xPBarChart = (XPBarChart) ViewBindings.findChildViewById(view, i4);
        if (xPBarChart != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i5 = R.id.IMediaControllerCallbackDefault;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i5);
            if (recyclerView != null) {
                ViewWealthBarChartBinding viewWealthBarChartBinding = new ViewWealthBarChartBinding(linearLayout, xPBarChart, linearLayout, recyclerView);
                int i6 = ColorUtils + 95;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return viewWealthBarChartBinding;
            }
            i4 = i5;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return linearLayout;
    }
}
