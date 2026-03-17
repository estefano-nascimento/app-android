package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.chart.multipleline.MultipleLineChartView;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPDynamicChartHeader;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewProfitabilityMultipleChartBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;
    public final ConstraintLayout ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final MultipleLineChartView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final XPDynamicChartHeader ToggleMessage;
    public final XPDynamicChartHeader ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutFlutterError;
        }
        throw null;
    }

    private ViewProfitabilityMultipleChartBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, MultipleLineChartView multipleLineChartView, RecyclerView recyclerView, ConstraintLayout constraintLayout3, TextView textView, TextView textView2, TextView textView3, View view, XPDynamicChartHeader xPDynamicChartHeader, XPDynamicChartHeader xPDynamicChartHeader2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = constraintLayout;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.IsEnabledMessage = multipleLineChartView;
        this.ColorUtilsCompanion = recyclerView;
        this.ColorUtils = constraintLayout3;
        this.FlutterError = textView;
        this.WakelockPlusApi = textView2;
        this.WakelockPlusApiCompanion = textView3;
        this.Messages_gKt = view;
        this.ToggleMessage = xPDynamicChartHeader;
        this.ToggleMessageCompanion = xPDynamicChartHeader2;
    }

    public static ViewProfitabilityMultipleChartBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ViewProfitabilityMultipleChartBinding viewProfitabilityMultipleChartBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        int i5 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return viewProfitabilityMultipleChartBindingColorUtilsCompanion;
    }

    private static ViewProfitabilityMultipleChartBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCodec = i2 % 128;
        ViewProfitabilityMultipleChartBinding viewProfitabilityMultipleChartBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.MediaBrowserCompatMediaBrowserImplApi212 : R.layout.MediaBrowserCompatMediaBrowserImplApi212, (ViewGroup) null, false));
        int i3 = WakelockPlusApiCodec + 115;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return viewProfitabilityMultipleChartBindingIsEnabledMessageCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e A[PHI: r2
      0x007e: PHI (r2v11 android.widget.TextView) = (r2v10 android.widget.TextView), (r2v16 android.widget.TextView) binds: [B:20:0x007c, B:17:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab A[PHI: r0
      0x00ab: PHI (r0v5 br.com.xp.dynamic.component.XPDynamicChartHeader) = (r0v4 br.com.xp.dynamic.component.XPDynamicChartHeader), (r0v8 br.com.xp.dynamic.component.XPDynamicChartHeader) binds: [B:29:0x00a9, B:26:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding IsEnabledMessageCompanion(android.view.View r15) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding.IsEnabledMessageCompanion(android.view.View):br.com.xp.dynamic.databinding.ViewProfitabilityMultipleChartBinding");
    }

    private ConstraintLayout FlutterError() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 31;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        if (i2 % 2 != 0) {
            constraintLayout = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i4 = 1 / 0;
        } else {
            constraintLayout = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        int i5 = i3 + 9;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
