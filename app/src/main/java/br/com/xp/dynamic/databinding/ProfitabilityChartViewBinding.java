package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.chart.line.LineChartView;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPAdditionallyInformationView;
import com.robinhood.ticker.TickerView;

/* JADX INFO: loaded from: classes6.dex */
public final class ProfitabilityChartViewBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final LineChartView ColorUtils;
    public final TickerView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final XPAdditionallyInformationView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;
    public final View ToggleMessageCompanion;
    public final ViewFlipper WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private ProfitabilityChartViewBinding(ConstraintLayout constraintLayout, XPAdditionallyInformationView xPAdditionallyInformationView, ImageView imageView, LineChartView lineChartView, TextView textView, TickerView tickerView, View view, ViewFlipper viewFlipper, View view2) {
        this.ToggleMessage = constraintLayout;
        this.IsEnabledMessage = xPAdditionallyInformationView;
        this.FlutterError = imageView;
        this.ColorUtils = lineChartView;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtilsCompanion = tickerView;
        this.ToggleMessageCompanion = view;
        this.WakelockPlusApi = viewFlipper;
        this.WakelockPlusApiCompanion = view2;
    }

    public static ProfitabilityChartViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ProfitabilityChartViewBinding profitabilityChartViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = Messages_gKt + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return profitabilityChartViewBindingIsEnabledMessageCompanion;
    }

    private static ProfitabilityChartViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.WakelockPlusApiCompanion;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanion;
            z = false;
        }
        return ColorUtils(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    private static ProfitabilityChartViewBinding ColorUtils(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanion;
        XPAdditionallyInformationView xPAdditionallyInformationView = (XPAdditionallyInformationView) ViewBindings.findChildViewById(view, i4);
        if (xPAdditionallyInformationView != null) {
            i4 = R.id.IPostMessageServiceDefault;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
            if (imageView != null) {
                i4 = R.id.INotificationSideChannel;
                LineChartView lineChartView = (LineChartView) ViewBindings.findChildViewById(view, i4);
                if (lineChartView != null) {
                    i4 = R.id.MediaBrowserCompatMediaBrowserImplApi216;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                    if (textView != null) {
                        i4 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                        TickerView tickerView = (TickerView) ViewBindings.findChildViewById(view, i4);
                        if (tickerView != null) {
                            int i5 = Messages_gKt + 59;
                            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
                            Object obj = null;
                            if (i5 % 2 == 0) {
                                ViewBindings.findChildViewById(view, R.id.MediaDescriptionCompatBuilder);
                                obj.hashCode();
                                throw null;
                            }
                            i4 = R.id.MediaDescriptionCompatBuilder;
                            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
                            if (viewFindChildViewById2 != null) {
                                int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
                                Messages_gKt = i6 % 128;
                                if (i6 % 2 != 0) {
                                    obj.hashCode();
                                    throw null;
                                }
                                i4 = R.id.RatingCompatApi19Impl;
                                ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i4);
                                if (viewFlipper != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i4 = R.id.RatingCompat1))) != null) {
                                    ProfitabilityChartViewBinding profitabilityChartViewBinding = new ProfitabilityChartViewBinding((ConstraintLayout) view, xPAdditionallyInformationView, imageView, lineChartView, textView, tickerView, viewFindChildViewById2, viewFlipper, viewFindChildViewById);
                                    int i7 = Messages_gKt + 79;
                                    WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
                                    int i8 = i7 % 2;
                                    return profitabilityChartViewBinding;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 63;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i2 + 105;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
